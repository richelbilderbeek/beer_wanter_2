#!/usr/bin/env python3
"""Play the browser version of the game on the 'Play' page of a built website.

Usage: test_play_page.py <URL of the play page>

Looks for the images of the beer and the hand in what the browser shows
and grabs a beer with the keyboard.
"""
import sys
import time

import cv2
import numpy
from playwright.sync_api import sync_playwright

START_TIMEOUT_SECS = 60
MAX_STEPS = 600
# How well an image is recognized, at most 1.0
MIN_MATCH = 0.6
# The number of beers is written in the top left of the game
TEXT_SIZE = (200, 40)


def main():
    url = sys.argv[1]
    # Without the ends of the can and around the hand, as these are transparent
    beer_image = cv2.imread("data/PicBeer.png")[11:91, 3:36]
    hand_image = cv2.imread("data/PicHand.png")[14:30, 10:60]
    errors = []
    with sync_playwright() as playwright:
        browser = playwright.chromium.launch()
        page = browser.new_page(viewport={"width": 1500, "height": 1100})
        page.on("pageerror", lambda error: errors.append(str(error)))
        page.on("console", lambda m: print(f"console: {m.text}"))
        page.goto(url)
        element = page.locator("iframe")
        frame = element.element_handle().content_frame()

        def screenshot():
            data = numpy.frombuffer(element.screenshot(), numpy.uint8)
            return cv2.imdecode(data, cv2.IMREAD_COLOR)

        def find(image):
            """Get the center of an image, or None if it is not there."""
            found = cv2.matchTemplate(screenshot(), image, cv2.TM_CCOEFF_NORMED)
            _, match, _, (left, top) = cv2.minMaxLoc(found)
            if match < MIN_MATCH:
                return None
            height, width = image.shape[:2]
            return left + width // 2, top + height // 2

        def get_number_image():
            """What is written in the top left of the game."""
            shot = screenshot()[:TEXT_SIZE[1], :TEXT_SIZE[0]]
            # Only the text is dark, the background changes color
            return shot.max(axis=2) < 110

        print("Waiting for the game to show up")
        deadline = time.time() + START_TIMEOUT_SECS
        while time.time() < deadline and not (find(beer_image) and find(hand_image)):
            time.sleep(0.5)
        beer = find(beer_image)
        hand = find(hand_image)
        assert beer and hand, "No beer or hand to be seen"
        print(f"The beer is at {beer}, the hand at {hand}")
        assert not errors, errors
        assert get_number_image().any(), "The number of beers must be shown"

        # From here, let the time pass step by step
        element.click(position={"x": 700, "y": 500})
        frame.evaluate("Processing.getInstanceById('game').noLoop()")

        def pass_step():
            frame.evaluate("Processing.getInstanceById('game').redraw()")

        def grab():
            page.keyboard.press("Space")
            pass_step()

        pass_step()
        no_beers = get_number_image()

        print("Grabbing when the hand is not at the beer")
        grab()
        assert find(beer_image) == beer, "The beer has moved"
        assert (get_number_image() == no_beers).all(), "Got a beer"

        print("Steering the hand to the beer")
        for key in ("ArrowRight", "ArrowDown"):
            page.keyboard.down(key)
            pass_step()
            page.keyboard.up(key)
        for _ in range(MAX_STEPS):
            hand = find(hand_image)
            assert hand, "The hand is gone"
            if abs(hand[0] - beer[0]) < 30 and abs(hand[1] - beer[1]) < 60:
                break
            pass_step()
        print(f"Grabbing with the hand at {hand}")
        grab()
        n_different = (get_number_image() != no_beers).sum()
        assert n_different > 5, "The number of beers has not changed"
        new_beer = find(beer_image)
        print(f"The beer is now at {new_beer}")
        assert new_beer != beer, "The beer has not moved"
        assert not errors, errors
        browser.close()
    print("OK: the game can be played")


if __name__ == "__main__":
    main()

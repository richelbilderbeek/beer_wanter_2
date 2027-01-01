<!-- markdownlint-disable MD013 --><!-- Tables cannot be split up over lines, hence will break 80 characters per line -->

# Requirements

These are the requirements of Beer Wanter 2.
The status of a requirement is 'Done' or 'To do'.
Its proof links to the proof that it is done, or to its GitHub issue.

## 1. Requirements

The requirements of these requirements.

| ID | Requirement | Status | Proof |
| ---- | ------------- | -------- | ------- |
| R1.1 | All requirements are kept in `docs/requirements.md`, in a table for each section | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L212) |
| R1.1.1 | A table of requirements has the columns 'ID' (such as `R1.1`), 'Requirement' (its text), 'Status' and 'Proof' | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L220) |
| R1.1.2 | The status of a requirement is 'Done' or 'To do' | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L230) |
| R1.1.3 | The 'Proof' column links to one or more pieces of proof that the requirement is done: a test in the code, a screenshot or a GitHub issue that has been closed with success | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L240) |
| R1.1.4 | The pieces of proof are numbered, e.g. '1, 2, 3' | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L259) |
| R1.1.5 | The proof for a requirement with the 'To do' status always links to a GitHub issue | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L273) |
| R1.2 | Each requirement has a number, `Ra.b`, where `a` is its section and `b` its place in the section (and `Ra.b.c` for a part of a requirement) | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L283) |
| R1.2.1 | Each requirement that is done, and can be tested by code, is tested by one minimal test, of which the documentation says which requirement it tests, such as `/// Tests R1.2: ...` | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L293) |
| R1.3 | The section headings are numbered successively, starting at 1, such as '1. Requirements'. The requirements of a section start with the number of their section, such as `R1.`, and are numbered successively, as are their parts | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L309) |
| R1.4 | When a requirement mentions another section, such as [the screen](#4-screen) or [the website](#8-website), it links to that section | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L333) |

## 2. Game

| ID | Requirement | Status | Proof |
| ---- | ------------- | -------- | ------- |
| R2.1 | Beer Wanter 2 is a game in which you have to grab a beer. It is the keyboard-friendly edition of [Beer Wanter](https://richelbilderbeek.github.io/beer_wanter/) | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L352) |
| R2.2 | The goal of the player is to get as many beers as possible: each time the hand grabs the beer gives one beer | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L359) |
| R2.3 | The game is played with the keyboard: the arrow keys steer the hand and the space bar grabs. Grabbing only gives a beer when the hand touches the beer, else it does nothing | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L372) |
| R2.4 | The goal of the game is to be simple and fun and not too serious | Done | [1](screenshots/start.png) |

## 3. Beer

| ID | Requirement | Status | Proof |
| ---- | ------------- | -------- | ------- |
| R3.1 | The game starts with a beer in the middle of [the screen](#4-screen) | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L408), [2](screenshots/start.png) |
| R3.2 | After it is grabbed, the beer moves to a random place, where it can be seen completely | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L417) |
| R3.3 | The more beers the player has gotten, the harder it becomes to grab the next one: the beer shakes. With `n` beers, it moves up to `n` pixels in each direction, in each step | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L432) |
| R3.4 | However much the beer shakes, it can always be seen completely | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L454) |
| R3.5 | Time passes in the game in steps of 1/60 second | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L475) |

## 4. Screen

| ID | Requirement | Status | Proof |
| ---- | ------------- | -------- | ------- |
| R4.1 | The game starts with the hand to the top left of the beer, standing still | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L496), [2](screenshots/start.png) |
| R4.2 | It is part of the fun that the hand is hard to steer: an arrow key changes the speed of the hand, by 1 pixel per step in each step it is pressed. The hand keeps that speed after the key is released | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L508) |
| R4.3 | The background of the game is yellow, and repeatedly changes from bright yellow to light yellow | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L537) |
| R4.4 | The screen shows how many beers the player has gotten | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L548), [2](screenshots/three_beers.png) |
| R4.5 | The desktop version uses the full screen, the browser version is 800 x 600 pixels | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L570) |
| R4.6 | The images of the beer and the hand are AI generated, to prevent copyright issues | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L588), [2](screenshots/start.png) |

## 5. Technical

| ID | Requirement | Status | Proof |
| ---- | ------------- | -------- | ------- |
| R5.1 | The code is at <https://github.com/richelbilderbeek/beer_wanter_2> | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L600) |
| R5.2 | Written in Processing 4 | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L607) |
| R5.3 | The browser version is the same code, run by Processing.js | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L615) |
| R5.4 | The game is free software, with the GPL 3.0 license | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L622) |
| R5.5 | Beer Wanter 2 has a 100% code coverage | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L629) |
| R5.6 | Each requirement that can be tested by code, must be tested by code. Such requirements provide proof by a direct link to the test with which the requirement is tested | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L643) |

## 6. Platforms and release

| ID | Requirement | Status | Proof |
| ---- | ------------- | -------- | ------- |
| R6.1 | The game is cross-platform: it runs on Linux and Windows | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L657) |
| R6.2 | The Windows version can be downloaded and runs without installing Java or Processing | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L664) |
| R6.3 | The game can be played in a web browser | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L672) |
| R6.4 | The game can be played on [itch.io](https://richelbilderbeek.itch.io/beer-wanter-2) | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L680) |
| R6.5 | Every change to the game is uploaded to itch.io automatically | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L687) |
| R6.6 | The game can be downloaded as a Debian package, for Debian 13 and Ubuntu 24.04 or newer | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L694) |

## 7. Continuous integration

| ID | Requirement | Status | Proof |
| ---- | ------------- | -------- | ------- |
| R7.1 | A CI script checks that the game builds and that its tests pass | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L703) |
| R7.2 | A CI script checks that the code coverage is 100% | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L711) |
| R7.3 | A CI script checks that the desktop versions start and keep running | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L718) |
| R7.4 | A CI script checks that the browser version works, by playing it in a browser | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L726) |
| R7.5 | A CI script checks the style of all Markdown files | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L733) |
| R7.6 | A CI script checks the spelling of all Markdown files | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L740) |
| R7.7 | A CI script checks for broken links | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L747) |
| R7.8 | A CI script checks that the Debian package installs, runs and uninstalls on clean Debian and Ubuntu systems | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L754) |
| R7.9 | The game's code coverage is displayed as a badge in the root `README.md` file | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L762) |

## 8. Website

| ID | Requirement | Status | Proof |
| ---- | ------------- | -------- | ------- |
| R8.1 | There is a Zensical website about the game, that is updated by a CI script | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L771) |
| R8.2 | The 'Play' page has the game, playable in the browser | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L778) |
| R8.3 | The 'Devlog' page has the posts of the devlog on itch.io, newest first | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L786) |
| R8.4 | The visitors of each page are counted with GoatCounter, without using cookies | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L797) |
| R8.5 | The website has a page called 'Screenshots', which shows screenshots of new features in later releases | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L805), [2](screenshots/three_beers.png) |
| R8.6 | The website of the game matches the theme of the game and uses in-game sprites as elements of that theme | Done | [1](https://github.com/richelbilderbeek/beer_wanter_2/blob/main/tests/beer_wanter_2_test.java#L823), [2](screenshots/website.png) |
| R8.7 | Upon a new release, the devlog post is posted to LinkedIn | To do | [1](https://github.com/richelbilderbeek/beer_wanter_2/issues/1) |

<!-- markdownlint-enable MD013 -->

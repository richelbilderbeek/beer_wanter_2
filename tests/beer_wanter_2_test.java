import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.junit.Test;

import processing.awt.PGraphicsJava2D;
import processing.core.PApplet;
import processing.core.PConstants;
import processing.core.PImage;

/// The test of each requirement of Beer Wanter 2, see docs/requirements.md
public class beer_wanter_2_test
{
  private static final int WIDTH = 800;
  private static final int HEIGHT = 600;
  private static final String TEST_FILE = "tests/beer_wanter_2_test.java";
  private static final String REPO_URL = "https://github.com/richelbilderbeek/beer_wanter_2";

  /// The requirements that cannot be tested by code, for example because these are
  /// a matter of taste. These have another kind of proof, such as a screenshot
  private static final Set<String> UNTESTABLE_REQUIREMENTS = Set.of("R2.4");

  /// A row in a table of requirements
  private record requirement(String id, String text, String status, String proof) {}

  // Reading files

  private static String read(final String filename) throws IOException
  {
    return Files.readString(Path.of(filename));
  }

  /// All first captures of a regular expression in a text
  private static List<String> find_all(final String text, final String pattern)
  {
    final List<String> found = new ArrayList<>();
    final Matcher matcher = Pattern.compile(pattern, Pattern.MULTILINE).matcher(text);
    while (matcher.find()) found.add(matcher.group(1));
    return found;
  }

  private static List<requirement> read_requirements() throws IOException
  {
    final List<requirement> requirements = new ArrayList<>();
    final Matcher row = Pattern.compile(
      "^\\| (R\\d\\S*) \\| (.*) \\| ([^|]*) \\| ([^|]*) \\|$", Pattern.MULTILINE
    ).matcher(read("docs/requirements.md"));
    while (row.find())
    {
      requirements.add(new requirement(row.group(1), row.group(2), row.group(3), row.group(4)));
    }
    return requirements;
  }

  /// The section headings, without '## '
  private static List<String> read_headings() throws IOException
  {
    return find_all(read("docs/requirements.md"), "^## (.*)$");
  }

  /// The number of the line at which each requirement is tested.
  private static TreeMap<String, List<Integer>> find_requirement_tests() throws IOException
  {
    final TreeMap<String, List<Integer>> tests = new TreeMap<>();
    final Pattern documentation = Pattern.compile("^ */// Tests (R[\\d.]*\\d): .*");
    int line_number = 0;
    for (final String line: read(TEST_FILE).split("\n"))
    {
      ++line_number;
      final Matcher matcher = documentation.matcher(line);
      if (matcher.matches())
      {
        tests.computeIfAbsent(matcher.group(1), id -> new ArrayList<>()).add(line_number);
      }
    }
    return tests;
  }

  private static void assert_contains(final String filename, final String... texts) throws IOException
  {
    for (final String text: texts)
    {
      assertTrue("No '" + text + "' in " + filename, read(filename).contains(text));
    }
  }

  // Playing the game

  /// Start the game, without showing it on a screen
  private static beer_wanter_2 create_game()
  {
    final beer_wanter_2 g = new beer_wanter_2();
    final PGraphicsJava2D screen = new PGraphicsJava2D();
    screen.setParent(g);
    screen.setPrimary(true);
    screen.setSize(WIDTH, HEIGHT);
    g.g = screen;
    g.width = WIDTH;
    g.height = HEIGHT;
    try
    {
      // Processing sets this when it shows a game: it has the folder 'data'
      final var folder = PApplet.class.getDeclaredField("sketchPath");
      folder.setAccessible(true);
      folder.set(g, Path.of("").toAbsolutePath().toString());
    }
    catch (final ReflectiveOperationException e)
    {
      throw new IllegalStateException(e);
    }
    screen.beginDraw();
    g.setup();
    return g;
  }

  private static void press_arrow(final beer_wanter_2 g, final int key_code)
  {
    g.key = PConstants.CODED;
    g.keyCode = key_code;
    g.keyPressed();
  }

  private static void release_arrow(final beer_wanter_2 g, final int key_code)
  {
    g.key = PConstants.CODED;
    g.keyCode = key_code;
    g.keyReleased();
  }

  private static void press_and_release(final beer_wanter_2 g, final char key)
  {
    g.key = key;
    g.keyCode = key;
    g.keyPressed();
    g.keyReleased();
  }

  private static void grab(final beer_wanter_2 g) { press_and_release(g, ' '); }

  private static Rectangle get_beer(final beer_wanter_2 g)
  {
    return new Rectangle(g.biertje_x, g.biertje_y, g.biertje.width, g.biertje.height);
  }

  private static Rectangle get_hand(final beer_wanter_2 g)
  {
    return new Rectangle(g.handje_x, g.handje_y, g.handje.width, g.handje.height);
  }

  private static void put_hand(final beer_wanter_2 g, final int x, final int y)
  {
    g.handje_x = x;
    g.handje_y = y;
  }

  private static void put_beer(final beer_wanter_2 g, final int x, final int y)
  {
    g.biertje_x = x;
    g.biertje_y = y;
  }

  /// Get beers, by putting the hand at the beer
  private static void get_beers(final beer_wanter_2 g, final int n_beers)
  {
    for (int i = 0; i != n_beers; ++i)
    {
      put_hand(g, g.biertje_x, g.biertje_y);
      grab(g);
    }
  }

  private static PImage take_screenshot(final beer_wanter_2 g)
  {
    g.draw();
    return g.g.get();
  }

  private static final Rectangle SCREEN = new Rectangle(0, 0, WIDTH, HEIGHT);

  // Tests

  @Test
  public void other_keys_do_nothing()
  {
    final beer_wanter_2 g = create_game();
    final Rectangle hand = get_hand(g);
    press_arrow(g, PConstants.SHIFT);
    release_arrow(g, PConstants.SHIFT);
    press_and_release(g, 'x');
    g.draw();
    assertEquals(hand, get_hand(g));
    assertEquals(0, g.level);
  }

  /// Tests R1.1: All requirements are kept in `docs/requirements.md`, in a table for each section
  @Test
  public void requirements_are_in_a_table_per_section() throws IOException
  {
    assertFalse(read_requirements().isEmpty());
    assertEquals(read_headings().size(), find_all(read("docs/requirements.md"), "^(\\| ID \\|.*)$").size());
  }

  /// Tests R1.1.1: A table of requirements has the columns 'ID' (such as `R1.1`), 'Requirement' (its text), 'Status' and 'Proof'
  @Test
  public void requirements_tables_have_the_same_columns() throws IOException
  {
    for (final String header: find_all(read("docs/requirements.md"), "^(\\| ID \\|.*)$"))
    {
      assertEquals("| ID | Requirement | Status | Proof |", header);
    }
  }

  /// Tests R1.1.2: The status of a requirement is 'Done' or 'To do'
  @Test
  public void requirements_have_a_valid_status() throws IOException
  {
    for (final requirement r: read_requirements())
    {
      assertTrue(r.id(), Set.of("Done", "To do").contains(r.status()));
    }
  }

  /// Tests R1.1.3: The proof is a test, a screenshot or a GitHub issue
  @Test
  public void requirements_have_valid_proof() throws IOException
  {
    final Pattern valid = Pattern.compile(
      Pattern.quote(REPO_URL) + "/(blob/main/" + Pattern.quote(TEST_FILE) + "#L\\d+|issues/\\d+)|screenshots/\\w+\\.png"
    );
    for (final requirement r: read_requirements())
    {
      final List<String> links = find_all(r.proof(), "\\[\\d+\\]\\(([^)]*)\\)");
      assertFalse(r.id(), links.isEmpty());
      for (final String link: links)
      {
        assertTrue(r.id(), valid.matcher(link).matches());
        if (link.endsWith(".png")) assertTrue(link, Files.exists(Path.of("docs", link)));
      }
    }
  }

  /// Tests R1.1.4: The pieces of proof are numbered, e.g. '1, 2, 3'
  @Test
  public void requirements_proof_is_numbered() throws IOException
  {
    for (final requirement r: read_requirements())
    {
      int expected = 0;
      for (final String number: find_all(r.proof(), "\\[([^\\]]*)\\]"))
      {
        assertEquals(r.id(), String.valueOf(++expected), number);
      }
    }
  }

  /// Tests R1.1.5: The proof for a requirement with the 'To do' status always links to a GitHub issue
  @Test
  public void requirements_to_do_have_an_issue() throws IOException
  {
    for (final requirement r: read_requirements())
    {
      assertTrue(r.id(), r.status().equals("Done") || r.proof().contains("/issues/"));
    }
  }

  /// Tests R1.2: Each requirement has a number, `Ra.b` or `Ra.b.c`
  @Test
  public void requirements_have_a_number() throws IOException
  {
    for (final requirement r: read_requirements())
    {
      assertTrue(r.id(), r.id().matches("R\\d+\\.\\d+(\\.\\d+)?"));
    }
  }

  /// Tests R1.2.1: Each requirement that is done, and can be tested by code, is tested by one test
  @Test
  public void requirements_are_tested_by_one_test() throws IOException
  {
    final TreeMap<String, List<Integer>> tests = find_requirement_tests();
    final Set<String> ids = new HashSet<>();
    for (final requirement r: read_requirements())
    {
      ids.add(r.id());
      if (!r.status().equals("Done")) continue;
      final int n_tests = UNTESTABLE_REQUIREMENTS.contains(r.id()) ? 0 : 1;
      assertEquals(r.id(), n_tests, tests.getOrDefault(r.id(), List.of()).size());
    }
    for (final String id: tests.keySet()) assertTrue(id, ids.contains(id));
  }

  /// Tests R1.3: The sections, requirements and their parts are numbered successively
  @Test
  public void requirements_are_numbered_successively() throws IOException
  {
    int section = 0;
    int place = 0;
    int part = 0;
    for (final String line: read("docs/requirements.md").split("\n"))
    {
      if (line.startsWith("## "))
      {
        ++section;
        place = 0;
        assertTrue(line, line.startsWith("## " + section + ". "));
      }
      final List<String> ids = find_all(line, "^\\| (R\\d\\S*) \\|");
      if (ids.isEmpty()) continue;
      final boolean is_part = ids.get(0).chars().filter(c -> c == '.').count() == 2;
      part = is_part ? part + 1 : 0;
      if (!is_part) ++place;
      assertEquals("R" + section + "." + place + (is_part ? "." + part : ""), ids.get(0));
    }
  }

  /// Tests R1.4: When a requirement mentions another section, it links to that section
  @Test
  public void requirements_link_to_other_sections() throws IOException
  {
    final List<String> anchors = read_headings().stream()
      .map(h -> h.toLowerCase().replaceAll("[^a-z0-9 ]", "").replace(' ', '-'))
      .collect(Collectors.toList());
    for (final requirement r: read_requirements())
    {
      for (final String anchor: find_all(r.text(), "\\]\\(#([^)]*)\\)"))
      {
        assertTrue(r.id() + ": " + anchor, anchors.contains(anchor));
      }
      final String without_links = r.text().toLowerCase().replaceAll("\\[[^\\]]*\\]\\(#[^)]*\\)", "");
      assertTrue(r.id(), r.id().startsWith("R4.") || !without_links.contains("the screen"));
      assertTrue(r.id(), r.id().startsWith("R8.") || !without_links.contains("the website"));
    }
  }

  /// Tests R2.1: Beer Wanter 2 is a game in which you have to grab a beer
  @Test
  public void game_is_about_grabbing_a_beer() throws IOException
  {
    assert_contains("docs/README.md", "Beer Wanter 2 is a game in which you have to grab a beer", "keyboard-friendly edition");
  }

  /// Tests R2.2: Each time the hand grabs the beer gives one beer
  @Test
  public void grabbing_the_beer_gives_one_beer()
  {
    final beer_wanter_2 g = create_game();
    for (int n_beers = 0; n_beers != 10; ++n_beers)
    {
      assertEquals(n_beers, g.level);
      get_beers(g, 1);
    }
    assertEquals(10, g.level);
  }

  /// Tests R2.3: The arrow keys steer the hand and the space bar grabs, only when the hand touches the beer
  @Test
  public void hand_must_touch_the_beer()
  {
    final beer_wanter_2 g = create_game();
    // Steer to the beer: down and to the right
    for (final int key_code: new int[] { PConstants.RIGHT, PConstants.DOWN })
    {
      press_arrow(g, key_code);
      g.draw();
      release_arrow(g, key_code);
    }
    for (int i = 0; i != HEIGHT && !get_hand(g).intersects(get_beer(g)); ++i)
    {
      grab(g);
      assertEquals(0, g.level);
      g.draw();
    }
    grab(g);
    assertEquals(1, g.level);

    // Everywhere around the beer
    for (int x = 300; x <= 500; ++x)
    {
      for (int y = 200; y <= 400; ++y)
      {
        put_beer(g, 400, 250);
        put_hand(g, x, y);
        final boolean must_grab = get_hand(g).intersects(get_beer(g));
        final int n_beers = g.level;
        grab(g);
        assertEquals("Hand at (" + x + ", " + y + ")", must_grab ? n_beers + 1 : n_beers, g.level);
      }
    }
  }

  /// Tests R3.1: The game starts with a beer in the middle of the screen
  @Test
  public void game_starts_with_beer_in_the_middle()
  {
    final Rectangle beer = get_beer(create_game());
    assertEquals(WIDTH / 2.0, beer.getCenterX(), 1.0);
    assertEquals(HEIGHT / 2.0, beer.getCenterY(), 1.0);
  }

  /// Tests R3.2: After it is grabbed, the beer moves to a random place, where it can be seen completely
  @Test
  public void beer_moves_to_a_random_place()
  {
    final beer_wanter_2 g = create_game();
    final Set<Rectangle> places = new HashSet<>();
    for (int i = 0; i != 1000; ++i)
    {
      get_beers(g, 1);
      assertTrue(SCREEN.contains(get_beer(g)));
      places.add(get_beer(g));
    }
    assertTrue(places.size() > 900);
  }

  /// Tests R3.3: With `n` beers, the beer moves up to `n` pixels in each direction, in each step
  @Test
  public void beer_shakes_more_with_more_beers()
  {
    final beer_wanter_2 g = create_game();
    for (int n_beers = 0; n_beers != 5; ++n_beers)
    {
      int min_shake = 0;
      int max_shake = 0;
      for (int i = 0; i != 1000; ++i)
      {
        put_beer(g, 400, 250);
        g.draw();
        min_shake = Math.min(min_shake, Math.min(g.biertje_x - 400, g.biertje_y - 250));
        max_shake = Math.max(max_shake, Math.max(g.biertje_x - 400, g.biertje_y - 250));
      }
      assertEquals(-n_beers, min_shake);
      assertEquals(n_beers, max_shake);
      get_beers(g, 1);
    }
  }

  /// Tests R3.4: However much the beer shakes, it can always be seen completely
  @Test
  public void beer_stays_on_the_screen()
  {
    final beer_wanter_2 g = create_game();
    get_beers(g, 50);
    final int right = WIDTH - g.biertje.width;
    final int bottom = HEIGHT - g.biertje.height;
    for (final int[] corner: new int[][] { {0, 0}, {right, 0}, {0, bottom}, {right, bottom} })
    {
      for (int i = 0; i != 100; ++i)
      {
        put_beer(g, corner[0], corner[1]);
        g.draw();
        assertTrue(SCREEN.contains(get_beer(g)));
        // The beer is still near that corner
        assertTrue(Math.abs(g.biertje_x - corner[0]) <= 50 && Math.abs(g.biertje_y - corner[1]) <= 50);
      }
    }
  }

  /// Tests R3.5: Time passes in the game in steps of 1/60 second
  @Test
  public void time_passes_in_steps_of_one_sixtieth_second() throws Exception
  {
    final beer_wanter_2 g = new beer_wanter_2();
    PApplet.runSketch(new String[] { "beer_wanter_2" }, g);
    final long timeout = System.nanoTime() + 60_000_000_000L;
    while (g.frameCount < 5 && System.nanoTime() < timeout) Thread.sleep(1);
    final int first_frame = g.frameCount;
    final long start = System.nanoTime();
    Thread.sleep(2000);
    final double n_steps = g.frameCount - first_frame;
    final double n_seconds = (System.nanoTime() - start) / 1.0e9;
    g.noLoop();
    g.getSurface().setVisible(false);
    // A slow computer may show fewer
    assertTrue("Steps per second: " + (n_steps / n_seconds), n_steps / n_seconds < 65.0);
    assertTrue("Steps per second: " + (n_steps / n_seconds), n_steps / n_seconds > 20.0);
    assertEquals(n_steps, g.z - first_frame, 2.0);
  }

  /// Tests R4.1: The game starts with the hand to the top left of the beer, standing still
  @Test
  public void game_starts_with_hand_at_the_top_left()
  {
    final beer_wanter_2 g = create_game();
    final Rectangle hand = get_hand(g);
    assertTrue(SCREEN.contains(hand));
    assertTrue(hand.getMaxX() < g.biertje_x && hand.getMaxY() < g.biertje_y);
    for (int i = 0; i != 100; ++i) g.draw();
    assertEquals(hand, get_hand(g));
  }

  /// Tests R4.2: An arrow key changes the speed of the hand, by 1 pixel per step in each step it is pressed
  @Test
  public void arrow_keys_change_the_speed_of_the_hand()
  {
    final int[][] keys = {
      { PConstants.UP, 0, -1 }, { PConstants.RIGHT, 1, 0 }, { PConstants.DOWN, 0, 1 }, { PConstants.LEFT, -1, 0 }
    };
    for (final int[] k: keys)
    {
      final beer_wanter_2 g = create_game();
      press_arrow(g, k[0]);
      for (int speed = 1; speed != 6; ++speed)
      {
        final Rectangle before = get_hand(g);
        g.draw();
        before.translate(k[1] * speed, k[2] * speed);
        assertEquals(before, get_hand(g));
      }
      release_arrow(g, k[0]);
      for (int i = 0; i != 10; ++i)
      {
        final Rectangle before = get_hand(g);
        g.draw();
        before.translate(k[1] * 5, k[2] * 5);
        assertEquals(before, get_hand(g));
      }
    }
  }

  /// Tests R4.3: The background is yellow, and repeatedly changes from bright yellow to light yellow
  @Test
  public void background_changes_color()
  {
    final beer_wanter_2 g = create_game();
    for (int i = 1; i != 300; ++i)
    {
      assertEquals(g.color(255, 255, i % 128), take_screenshot(g).get(WIDTH - 1, HEIGHT - 1));
    }
  }

  /// Tests R4.4: The screen shows how many beers the player has gotten
  @Test
  public void screen_shows_the_number_of_beers()
  {
    final beer_wanter_2 g = create_game();
    final List<int[]> texts = new ArrayList<>();
    for (int n_beers = 0; n_beers != 2; ++n_beers)
    {
      // Same background color, nothing in front of the text
      g.z = 0;
      put_beer(g, 400, 250);
      put_hand(g, 200, 200);
      final PImage text = take_screenshot(g).get(0, 0, 250, 40);
      text.loadPixels();
      texts.add(text.pixels);
      get_beers(g, 1);
    }
    final int black = g.color(0);
    for (final int[] pixels: texts) assertTrue(java.util.Arrays.stream(pixels).anyMatch(p -> p == black));
    assertFalse(java.util.Arrays.equals(texts.get(0), texts.get(1)));
  }

  /// Tests R4.5: The desktop version uses the full screen, the browser version is 800 x 600 pixels
  @Test
  public void game_uses_the_full_screen() throws Exception
  {
    final beer_wanter_2 g = new beer_wanter_2();
    PApplet.runSketch(new String[] { "beer_wanter_2" }, g);
    final long timeout = System.nanoTime() + 60_000_000_000L;
    while (g.frameCount < 5 && System.nanoTime() < timeout) Thread.sleep(1);
    g.noLoop();
    g.getSurface().setVisible(false);
    final Rectangle screen = GraphicsEnvironment.getLocalGraphicsEnvironment()
      .getDefaultScreenDevice().getDefaultConfiguration().getBounds();
    assertEquals(screen.getSize(), new java.awt.Dimension(g.width, g.height));

    assert_contains("scripts/create_game_html.sh", "size(800, 600);");
    assert_contains("docs/play.md", "width=\"800\" height=\"600\"");
  }

  /// Tests R4.6: The images of the beer and the hand are AI generated
  @Test
  public void images_are_ai_generated() throws IOException
  {
    // The .png files are made from these
    assert_contains("PicBeer.svg", "drawn by the AI Claude for Beer Wanter 2");
    assert_contains("PicHand.svg", "drawn by the AI Claude for Beer Wanter 2");
    final beer_wanter_2 g = create_game();
    assertEquals(new Rectangle(0, 0, 39, 102).getSize(), get_beer(g).getSize());
    assertEquals(new Rectangle(0, 0, 64, 40).getSize(), get_hand(g).getSize());
  }

  /// Tests R5.1: The code is at <https://github.com/richelbilderbeek/beer_wanter_2>
  @Test
  public void code_is_on_github() throws IOException
  {
    assert_contains("zensical.toml", "repo_url = \"" + REPO_URL + "\"");
  }

  /// Tests R5.2: Written in Processing 4
  @Test
  public void code_is_processing_4() throws IOException
  {
    assertTrue(PApplet.class.isAssignableFrom(beer_wanter_2.class));
    assert_contains("build.sh", "./processing-4.3/processing-java", "beer_wanter_2.pde");
  }

  /// Tests R5.3: The browser version is the same code, run by Processing.js
  @Test
  public void browser_version_is_the_same_code() throws IOException
  {
    assert_contains("scripts/create_game_html.sh", "processing-js@", "sed 's/fullScreen();/size(800, 600);/' beer_wanter_2.pde");
  }

  /// Tests R5.4: The game is free software, with the GPL 3.0 license
  @Test
  public void license_is_gpl3() throws IOException
  {
    assert_contains("LICENSE", "GNU GENERAL PUBLIC LICENSE", "Version 3");
  }

  /// Tests R5.5: Beer Wanter 2 has a 100% code coverage
  @Test
  public void code_coverage_is_complete() throws IOException
  {
    // This fails if the code coverage is below 100%
    assert_contains("test.sh", "java -cp \"build/tests:${jacoco}\" coverage_report", "beer_wanter_2.pde");
    assert_contains(".github/workflows/check_build.yaml", "./test.sh");
    // There is no other code to measure
    try (var files = Files.list(Path.of(".")))
    {
      assertEquals(1, files.filter(f -> f.toString().endsWith(".pde")).count());
    }
  }

  /// Tests R5.6: The proof of a requirement that is tested by code is a direct link to its test
  @Test
  public void requirements_link_to_their_test() throws IOException
  {
    final TreeMap<String, List<Integer>> tests = find_requirement_tests();
    for (final requirement r: read_requirements())
    {
      if (!r.status().equals("Done") || UNTESTABLE_REQUIREMENTS.contains(r.id())) continue;
      // If this fails, run 'scripts/update_requirements_proof.py'
      final String link = REPO_URL + "/blob/main/" + TEST_FILE + "#L" + tests.get(r.id()).get(0) + ")";
      assertTrue(r.id(), r.proof().contains(link));
    }
  }

  /// Tests R6.1: The game is cross-platform: it runs on Linux and Windows
  @Test
  public void game_runs_on_linux_and_windows() throws IOException
  {
    assert_contains(".github/workflows/build_game.yaml", "build_linux:", "build_windows:");
  }

  /// Tests R6.2: The Windows version can be downloaded and runs without installing Java or Processing
  @Test
  public void windows_version_is_self_contained() throws IOException
  {
    assert_contains("docs/README.md", "beer_wanter_2_windows.zip");
    assert_contains(".github/workflows/build_game.yaml", "keep running without Java or Processing being installed");
  }

  /// Tests R6.3: The game can be played in a web browser
  @Test
  public void game_can_be_played_in_a_browser() throws IOException
  {
    assert_contains("docs/play.md", "src=\"/beer_wanter_2/game/beer_wanter_2.html\"");
    assert_contains(".github/workflows/create_zensical_website.yaml", "./scripts/create_game_html.sh");
  }

  /// Tests R6.4: The game can be played on itch.io
  @Test
  public void game_is_on_itch() throws IOException
  {
    assert_contains("docs/README.md", "https://richelbilderbeek.itch.io/beer-wanter-2");
  }

  /// Tests R6.5: Every change to the game is uploaded to itch.io automatically
  @Test
  public void game_is_uploaded_to_itch() throws IOException
  {
    assert_contains(".github/workflows/release_itch.yaml", "- beer_wanter_2.pde", "- 'data/**'", "butler push");
  }

  /// Tests R6.6: The game can be downloaded as a Debian package
  @Test
  public void game_is_a_debian_package() throws IOException
  {
    assert_contains("docs/README.md", "https://richelbilderbeek.github.io/beer_wanter_2/beer_wanter_2.deb");
    assert_contains("debian/control", "Package: beer-wanter-2");
    assert_contains(".github/workflows/create_zensical_website.yaml", "name: beer_wanter_2_debian");
  }

  /// Tests R7.1: A CI script checks that the game builds and that its tests pass
  @Test
  public void ci_builds_and_tests() throws IOException
  {
    assert_contains(".github/workflows/check_build.yaml", "run: ./test.sh");
    assert_contains("test.sh", "./build.sh", "org.junit.runner.JUnitCore beer_wanter_2_test");
  }

  /// Tests R7.2: A CI script checks that the code coverage is 100%
  @Test
  public void ci_checks_coverage() throws IOException
  {
    assert_contains(".github/workflows/check_build.yaml", "fail if a test fails or if the code coverage is below 100%");
  }

  /// Tests R7.3: A CI script checks that the desktop versions start and keep running
  @Test
  public void ci_starts_the_desktop_versions() throws IOException
  {
    final String script = read(".github/workflows/build_game.yaml");
    assertEquals(2, find_all(script, "(The game must start and keep running)").size());
  }

  /// Tests R7.4: A CI script checks that the browser version works, by playing it in a browser
  @Test
  public void ci_plays_the_browser_version() throws IOException
  {
    assert_contains(".github/workflows/build_game.yaml", "python scripts/test_play_page.py");
  }

  /// Tests R7.5: A CI script checks the style of all Markdown files
  @Test
  public void ci_checks_markdown() throws IOException
  {
    assert_contains(".github/workflows/check_markdown.yaml", "markdownlint");
  }

  /// Tests R7.6: A CI script checks the spelling of all Markdown files
  @Test
  public void ci_checks_spelling() throws IOException
  {
    assert_contains(".github/workflows/check_spelling.yaml", "pyspelling");
  }

  /// Tests R7.7: A CI script checks for broken links
  @Test
  public void ci_checks_links() throws IOException
  {
    assert_contains(".github/workflows/check_links.yaml", "link-check");
  }

  /// Tests R7.8: A CI script checks that the Debian package installs, runs and uninstalls
  @Test
  public void ci_checks_the_debian_package() throws IOException
  {
    assert_contains(".github/workflows/build_game.yaml", "\"debian:13\"", "\"ubuntu:24.04\"",
      "The package must install", "The installed game must run on a screen", "The package must uninstall");
  }

  /// Tests R7.9: The game's code coverage is displayed as a badge in the root `README.md` file
  @Test
  public void readme_shows_code_coverage_badge() throws IOException
  {
    final String readme = read("README.md");
    assertTrue(readme.contains("codecov.io/gh/richelbilderbeek/"));
    assertTrue(readme.contains("badge.svg"));
  }

  /// Tests R8.1: There is a Zensical website about the game, that is updated by a CI script
  @Test
  public void website_is_updated_by_ci() throws IOException
  {
    assert_contains(".github/workflows/create_zensical_website.yaml", "zensical build", "actions/deploy-pages");
  }

  /// Tests R8.2: The 'Play' page has the game, playable in the browser
  @Test
  public void play_page_has_the_game() throws IOException
  {
    assert_contains("zensical.toml", "\"play.md\"");
    assert_contains("docs/play.md", "<iframe");
  }

  /// Tests R8.3: The 'Devlog' page has the posts of the devlog on itch.io, newest first
  @Test
  public void devlog_is_newest_first() throws IOException
  {
    final List<String> dates = find_all(read("docs/devlog.md"), "^(\\d{4}-\\d{2}-\\d{2})\\. ");
    assertFalse(dates.isEmpty());
    final List<String> sorted = new ArrayList<>(dates);
    sorted.sort(Collections.reverseOrder());
    assertEquals(sorted, dates);
  }

  /// Tests R8.4: The visitors of each page are counted with GoatCounter, without using cookies
  @Test
  public void visitors_are_counted() throws IOException
  {
    assert_contains("zensical.toml", "javascripts/goatcounter.js");
    assert_contains("docs/javascripts/goatcounter.js", "goatcounter.com");
  }

  /// Tests R8.5: The 'Screenshots' page shows screenshots of new features in later releases
  @Test
  public void screenshots_page_shows_new_features() throws IOException
  {
    assert_contains("zensical.toml", "{ \"Screenshots\" = \"screenshots.md\" }");
    final String page = read("docs/screenshots.md");
    assertTrue(find_all(page, "^## (Version \\d+\\.\\d+)$").size() > 1);
    // Each version says what is new and shows it
    final String[] sections = page.split("\n## ");
    for (int i = 1; i != sections.length; ++i)
    {
      assertTrue(sections[i], sections[i].contains("\nNew: "));
      final List<String> pictures = find_all(sections[i], "!\\[[^\\]]+\\]\\(([^)]+)\\)");
      assertFalse(sections[i], pictures.isEmpty());
      for (final String picture: pictures) assertTrue(picture, Files.exists(Path.of("docs", picture)));
    }
  }

  /// Tests R8.6: The website matches the theme of the game and uses in-game sprites
  @Test
  public void website_uses_in_game_sprites() throws IOException
  {
    assert_contains("zensical.toml", "\"stylesheets/beer_wanter_2.css\"");
    // From bright yellow to light yellow, as in the game
    assert_contains("docs/stylesheets/beer_wanter_2.css", "#ffff00", "#ffff7f");
    for (final String sprite: List.of("PicBeer.png", "PicHand.png"))
    {
      assert_contains("docs/stylesheets/beer_wanter_2.css", "url(\"../" + sprite + "\")");
      assertArrayEquals(Files.readAllBytes(Path.of("data", sprite)), Files.readAllBytes(Path.of("docs", sprite)));
    }
  }
}

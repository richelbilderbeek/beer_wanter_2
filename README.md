# Beer Wanter 2: The Keyboard-Friendly Edition

<!-- markdownlint-disable MD013 --><!-- Badges cannot be split up over lines, hence will break 80 characters per line -->

[![Check build](https://github.com/richelbilderbeek/beer_wanter_2/actions/workflows/check_build.yaml/badge.svg?branch=main)](https://github.com/richelbilderbeek/beer_wanter_2/actions/workflows/check_build.yaml)
[![check_links](https://github.com/richelbilderbeek/beer_wanter_2/actions/workflows/check_links.yaml/badge.svg?branch=main)](https://github.com/richelbilderbeek/beer_wanter_2/actions/workflows/check_links.yaml)
[![Check markdown](https://github.com/richelbilderbeek/beer_wanter_2/actions/workflows/check_markdown.yaml/badge.svg?branch=main)](https://github.com/richelbilderbeek/beer_wanter_2/actions/workflows/check_markdown.yaml)
[![Check spelling](https://github.com/richelbilderbeek/beer_wanter_2/actions/workflows/check_spelling.yaml/badge.svg?branch=main)](https://github.com/richelbilderbeek/beer_wanter_2/actions/workflows/check_spelling.yaml)
[![codecov](https://codecov.io/gh/richelbilderbeek/beer_wanter_2/branch/main/graph/badge.svg)](https://app.codecov.io/gh/richelbilderbeek/beer_wanter_2/tree/main)
[![Create Zensical website](https://github.com/richelbilderbeek/beer_wanter_2/actions/workflows/create_zensical_website.yaml/badge.svg?branch=main)](https://github.com/richelbilderbeek/beer_wanter_2/actions/workflows/create_zensical_website.yaml)

<!-- markdownlint-enable MD013 -->

[Go to the nicely rendered website](https://richelbilderbeek.github.io/beer_wanter_2/)
or [play the game online](https://richelbilderbeek.github.io/beer_wanter_2/play/).

Beer Wanter 2 is written in Processing.

![Beer Wanter 2, the start of the game](docs/screenshots/start.png)

## Building

On Debian or Ubuntu, build and run the game with:

```bash
sudo apt install default-jdk
./download_processing.sh
./build.sh
java -cp build/beer_wanter_2.jar:build/core.jar beer_wanter_2
```

To also run the tests and measure the code coverage:

```bash
sudo apt install junit4 libjacoco-java xauth xvfb
./test.sh
```

To build the Debian package, after building the game:

```bash
sudo apt install build-essential debhelper
dpkg-buildpackage --build=binary --no-sign
```

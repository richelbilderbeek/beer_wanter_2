#!/bin/bash
#
# Build the game, in the folder 'build'.
# Needs a JDK and Processing: run './download_processing.sh' first
#
# Usage, from the project root:
#
#   ./build.sh
#   java -cp build/beer_wanter_2.jar:build/core.jar beer_wanter_2
set -e

if [ ! -e processing-4.3 ]
then
  echo "Processing not found, run './download_processing.sh' first"
  exit 1
fi

# Processing needs the sketch in a folder with the same name
rm -rf build
mkdir -p build/sketch/beer_wanter_2
cp -r beer_wanter_2.pde data build/sketch/beer_wanter_2/
./processing-4.3/processing-java --sketch="${PWD}/build/sketch/beer_wanter_2" --output="${PWD}/build/classes" --force --build

cp processing-4.3/core/library/core.jar build/
jar --create --file build/beer_wanter_2.jar --main-class beer_wanter_2 -C build/classes beer_wanter_2.class data

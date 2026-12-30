#!/bin/sh
folder=/usr/share/beer-wanter-2
exec java -cp "${folder}/beer_wanter_2.jar:${folder}/core.jar" beer_wanter_2 "$@"

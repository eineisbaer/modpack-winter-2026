#!/bin/sh
# Baut packwiz-agent.jar (Java 21 als Ziel, läuft auch auf Java 25).
set -eu
cd "$(dirname "$0")"
rm -rf build && mkdir -p build/classes
javac --release 21 -d build/classes src/PackwizAgent.java
printf 'Premain-Class: PackwizAgent\n' > build/MANIFEST.MF
jar --create --file packwiz-agent.jar --manifest build/MANIFEST.MF -C build/classes .
rm -rf build
echo "packwiz-agent.jar gebaut."

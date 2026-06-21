#!/usr/bin/env bash
set -e
cd "$(dirname "$0")"
mkdir -p out
find src -name "*.java" > sources.txt
javac -d out @sources.txt
rm -f sources.txt
java -cp out com.wabi.amazon.swing.Main

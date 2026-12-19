#!/bin/sh
set -e

address=127.0.0.1:5005

case "$1" in
    before)
        javac -g -d out -sourcepath src src/main.java
        exec java -agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address="$address" -cp out Main
        ;;
    after)
        javac -g -cp out -d out src/hotswap/Toto.java
        printf '%s\n' 'redefine hotswap.Toto out/hotswap/Toto.class' exit | jdb -attach "$address"
        ;;
esac

#!/bin/sh
set -e

address=127.0.0.1:5005

case "$1" in
    init)
        javac -g -d out -sourcepath src src/main.java
        # -agentlib:jdwp active le débogage. La JVM écoute (server=y) en TCP (transport=dt_socket) sur $address et démarre sans attendre jdb (suspend=n).
        exec java -agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address="$address" -cp out Main
        ;;
    change)
        fichier=src/hotswap/Toto.java
        if [ "$#" -gt 1 ]; then
            : "${2:?Indique la valeur à retourner}"
            ligne=$(grep -nF -m 1 '//change' "$fichier" | cut -d: -f1)
            if [ -z "$ligne" ]; then
                echo "Marqueur //change introuvable dans $fichier" >&2
                exit 1
            fi

            sed -i "${ligne}c\\        return ${2}; //change" "$fichier"
        fi

        javac -g -cp out -d out "$fichier"
        printf '%s\n' 'redefine hotswap.Toto out/hotswap/Toto.class' exit | jdb -attach "$address"
        ;;
esac

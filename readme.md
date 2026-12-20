term 1 : `./hotswap.sh init`

modifié valeur retourné par Toto::getN() a la ligne 24
enregistré 

term 2 : `./hotswap.sh change`

le comportement a changer car la methode a changer


possible de faire `./hotswap.sh change <chiffre>`
pour pas a modifié a la min le Toto.java

et donc possible par exemple de faire : 
```
for i in $(seq 1 10); do
    ./hotswap.sh change "$(shuf -i 1-10 -n 1)" || break
    sleep 1
done
```

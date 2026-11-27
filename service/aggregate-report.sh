#!/usr/bin/env bash
 
for f in $(find . -regex "\./[^/]+/target/site"); do
 
        name=`echo $f | sed -E 's/\.\/([^\/]+)\/target\/site/\1/'`
        source=$f/*
        dest=target/site/$name
        mkdir $dest
        cp -r $source $dest
         
done
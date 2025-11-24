<?php

    $file = fopen("primos.txt", "r");

    $primes =[];
    if($file) {
        while(($line = fgets($file)) !== false) {
            $line = trim($line);

            if(preg_match('/^(\d+)\s*->\s*(\d+)$/', $line, $matches)) {
                $primes[] =(int) $matches[2];
                $index = (int) $matches[1];
                echo("Index: $index | Number: $primes[$index] <br>");

            }
        }
    }
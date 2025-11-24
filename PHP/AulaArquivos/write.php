<?php

    include("primes.php");
    echo var_export(isPrime(4));

    $file = fopen("primos.txt", "w+");
    if($file) {
        $index = 0;
        foreach(($primes=generatesPrimes(10)) as $prime) {
            fwrite($file,"$index -> $prime\n");
            $index++;
        }
    }
    fclose($file);
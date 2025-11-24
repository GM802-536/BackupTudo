<?php

    function isPrime($number){
        if($number < 2) return false;
        
        for ($i = 2; $i < $number; $i++){
            if($number % $i == 0) return false;
        }
        return true;
    }

   function generatesPrimes($count){
    $primes = [];
    $aux = 0;
    while(count($primes) < $count){
        if(isPrime($aux)) {
            $primes[] = $aux;
        }
        $aux++;
    }
    return $primes;
   }

    
<?php
    echo"Gabriel Menegati 802.536 <br> Atividade 1";
    echo "<br><br>";
    //Funcao 03
    function potencial($x, $y)
    {

        $r = 1;
        for ($i = 0; $i < $y; $i++) {
            $r = $r * $x;
        }

        return $r;

    }
    echo "Funcao 03" . ("<br>");
    $x=3; $y=2; echo "teste com $x elevado a $y >> ", potencial($x, $y) . ("<br>");
    $x=4; $y=0; echo "teste com $x elevado a $y >> ", potencial($x, $y) . ("<br> <br>");

    //Funcao 07
    function ePar($x)
    {
        if ($x % 2 == 0)
            return 1;
        else
            return 0;
    }
    echo "Funcao 07" . ("<br>");
    $x=4; echo "Teste com $x >> ", ePar($x) . ("<br>");
    $x=3; echo "Teste com $x >> ", ePar($x) . ("<br> <br>");

    //Funcao 08
    function posOrNeg($x)
    {
        if ($x == 0)
            return 0;
        else if ($x > 0)
            return 1;
        else
            return -1;
    }

    echo "Funcao 08" . ("<br>");
    $x = 5; echo "Teste com $x >> ", posOrNeg($x) . ("<br>");
    $x = 0; echo "Teste com $x >> ", posOrNeg($x) . ("<br>");
    $x =-5; echo "Teste com $x >>  ", posOrNeg($x) . ("<br> <br>");

    //Funcao 13
    function ePerfeito($x)
    {
        if (somaDivisores($x) == $x) return true;
        else return false;
    }

    function somaDivisores($x)
    {
        $divisores = acharDivisores($x);
        $r = 0;
        foreach ($divisores as $divisor) {
            $r += $divisor;
        }
        return $r;
    }

    function acharDivisores($x)
    {
        $div = [];
        for ($i = 1; $i < $x; $i++) {
            if ($x % $i == 0) {
                $div[] = $i;
            }
        }
        return $div;
    }

    $x = 6;
    echo "Funcao 13" . ("<br>");
    echo "Teste com $x: ";
    
    echo "" . implode(" + ", acharDivisores($x)) . " = " . somaDivisores($x) . " ";
    echo ePerfeito($x) ? 'true' : 'false'; echo ("<br>");
    $x = 12;
    echo "Teste com $x: ";
    echo "" . implode(" + ", acharDivisores($x)) . " = " . somaDivisores($x) . " ";
    echo ePerfeito($x) ? 'true' : 'false'; echo "<br> <br>";

    //Funcao 14
    define("MALE", 0);
    define("FEMALE",1);

    function calcPesoPerfeito($altura, $genero){
        $pesoPerfeito=0;
        if($genero = 0) 
            $pesoPerfeito = (72.7 * $altura) - 58;
        else 
            $pesoPerfeito = (62.1 * $altura) - 44.7;
        return $pesoPerfeito;
    }
    echo "Funcao 14" . "<br>";
    $x = 1.8; echo "Peso perfeito para um homem com $x m: " . calcPesoPerfeito($x, MALE) . " kg" . "<br>";
    $x = 1.75; echo "Peso perfeito para uma mulher com $x m: " . calcPesoPerfeito($x, FEMALE) . " kg" . "<br> <br>";

    //Funcao 15
    function calcFatorial($x){
        $r = $x;
        for( $i = $x-1; $i > 0; $i-- ){
            $r = $r * $i;
        }
        return $r;
    }
    
    echo "Funcao 15" . "<br>";
    $x = 5; echo "Fatorial de $x: " . calcFatorial($x);
    echo"<br>";
    $x = 3; echo "Fatorial de $x: " . calcFatorial($x);
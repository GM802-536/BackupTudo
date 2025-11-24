<?php
function verificaArquivo($file) {
    return $file !== false;
}

function carregarNoticias($file) {
    $noticias = [];

    if (verificaArquivo($file)) {
        while ($linha = fgets($file)) {
            if (preg_match('/^Notícia\s*(\d+):\s*(.+)$/u', $linha, $partes)) {
                $indice = (int)$partes[1] - 1;
                $noticias[$indice] = trim($partes[2]);
            }
        }
    }

    return $noticias;
}

function obterNoticiaAleatoria($noticias) {
    if (empty($noticias)) {
        return "Nenhuma notícia encontrada.";
    }
    return $noticias[array_rand($noticias)];
}

$file = fopen("noticias.txt", "r");
$noticias = carregarNoticias($file);

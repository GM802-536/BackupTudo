<?php
 class Produto{
    private static $ARQUIVO = __DIR__.'/../data/produtos.json';

    public static function salvar($nome, $categoria){
        $produtos = self::listar();
        $produtos[]=[
            'nome' => $nome,
            'categoria' => $categoria
        ];
        $dados = json_encode($produtos, JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE);
        file_put_contents(self::$ARQUIVO, $dados);

    }

    public static function listar(){
        $produtos = [];
        $dados = file_get_contents(self::$ARQUIVO);
        $produtos = json_decode($dados, true);
        return $produtos;
    }

    public static function buscar($nome, $categoria){
        $produtos = self::listar();
        $produtosFiltrados = array_filter($produtos, function($produto) use ($nome,$categoria){
            $matchNome = strpos($produto['nome'], $nome) !== false;
            $matchCategoria = strpos($produto['categoria'], $categoria) !== false;

            return $matchNome && $matchCategoria;
        });
        return $produtosFiltrados;
    }
 }
?>
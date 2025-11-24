<?php
    require_once __DIR__ .'/../constants/genero.php';
    require_once __DIR__ .'/../controller/PessoaController.php';
    require_once __DIR__ .'/../models/pessoa.php';

 class Pessoa{
    private $nome;
    private Genero $genero;
    private static string $arquivo = __DIR__."/../data/pessoas.json";

    public function __construct($nome, $genero){
        $this->nome = $nome;
        $this->genero = $genero;
    }

    public function getNome(): string {
        return $this->nome;
    }

    public function getGenero(): string {
        return $this->genero->name; // ou ->value se quiser M/F/O
    }

    public static function listar(){
        if(!file_exists(self::$arquivo)) {
            return [];
        }
        $dados = json_decode(file_get_contents(self::$arquivo),  true);
        
        foreach($dados as &$pessoa){
            $pessoa['genero'] = Genero::from($pessoa['genero']);
        }

        return $dados;
        
    }

    public function salvar(){
        $pessoas = self::listar();
        $pessoas[] = [
            'nome' => $this ->nome,
            'genero' => $this->genero->value
        ];
        file_put_contents(self::$arquivo, json_encode($pessoas, JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE));
    }
 }
?>
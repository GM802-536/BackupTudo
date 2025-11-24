<?php
    require_once __DIR__ .'/../constants/genero.php';
    require_once __DIR__ .'/../controller/PessoaController.php';
    require_once __DIR__ .'/../models/pessoa.php';

class PessoaController{
    private static PessoaController $instance;
    private function __construct(){}

    public static function getInstance(){
        if(!isset(self::$instance)){
            self::$instance = new PessoaController();
        }
        return self::$instance;
    }

    public function salvarPessoa($nome, $genero){
        if(empty($nome)){
            return "Erro ao salvar usuario, nome invalido";
        }
        if(!$genero instanceof Genero){
            return "Erro ao salvar usuario, genero invalido";
        }
        $pessoa = new Pessoa($nome, $genero);
        $pessoa ->salvar();
        return "Usuario salvo com sucesso";
    }

    public function listarPessoas(){
        return Pessoa::listar();
    }
}
?>
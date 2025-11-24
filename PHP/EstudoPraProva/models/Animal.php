<?php
class Animal
{
    private $nome;
    private Especies $especie;
    private static string $arquivo = __DIR__ . '/../data/animais.json';

    public function __construct($nome, $especie)
    {
        $this->nome = $nome;
        $this->especie = $especie;
    }

    public function __get($name)
    {
        if (property_exists($this, $name)) {
            return $this->$name;
        }
        return null;
    }

    public function salvar()
    {
        $animais = self::listar();
        if (!empty($this->nome) || $this->especie instanceof Especies) {
            $animais[] = [
                'nome' => $this->nome,
                'especie' => $this->especie->value
            ];
            file_put_contents(self::$arquivo, json_encode($animais, JSON_PRETTY_PRINT || JSON_UNESCAPED_UNICODE));
            return "Cadastro feito com sucesso";
        }
        return "Erro no cadastro";
    }

    public static function listar()
    {
        if (file_exists(self::$arquivo)) {
            $dados = json_decode(file_get_contents(self::$arquivo, true), JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE);
            foreach ($dados as &$animal) {
                $animal['especie'] = Especies::from($animal['especie']);
            }
            return $dados;
        }
        return [];
    }

    public static function filtrar($nomeBusca, $especieBusca){
        $animais = self::listar();
        $animaisFiltrados = array_filter($animais, function ($animal) use ($nomeBusca, $especieBusca){
            $matchNome = stripos($animal['nome'], $nomeBusca) !== false;
            $matchBusca = stripos($animal['especie']->value, $especieBusca) !== false;

            return $matchNome && $matchBusca;
        });
        return $animaisFiltrados;
    }

}
?>
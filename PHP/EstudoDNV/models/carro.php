<?php

class Carro
{
    private MarcasCarro $marca;
    private string $modelo;
    private static string $ARQUIVO = __DIR__ . '/../data/carros.json';

    public function __construct($marca, $modelo)
    {
        $this->marca = $marca;
        $this->modelo = $modelo;
    }

    public function salvar()
    {
        $carros = self::listar();
        $carros[] = [
            'marca' => $this->marca->value,
            'modelo' => $this->modelo
        ];
        file_put_contents(self::$ARQUIVO, json_encode($carros, JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE));
    }

    public static function listar()
    {
        $data = file_get_contents(self::$ARQUIVO);
        $carros = json_decode($data, true) ?? [];
        foreach ($carros as &$carro) {
            $carro['marca'] = MarcasCarro::from($carro['marca']);
        }
        return $carros;
    }

    public static function filtrarPorMarca($marca)
    {
        $carros = self::listar();
        $carrosFiltrados = array_filter($carros, function ($carro) use ($marca) {
            return stripos($carro['marca']->name, $marca) !== false;
        });
        return $carrosFiltrados;
    }

    public static function remover($modelo)
    {
        $carros = self::listar();
        foreach ($carros as $key => $carro) {
            if ($carro['modelo'] === $modelo) {
                unset($carros[$key]);
            }
        }
        $carros = array_values($carros);
        file_put_contents(self::$ARQUIVO, json_encode($carros, JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE));

    }
}
?>
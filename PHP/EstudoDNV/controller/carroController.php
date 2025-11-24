<?php
    require_once __DIR__ .'/../constants/marcasCarro.php';
    require_once __DIR__.'/../models/carro.php';
    class CarroController{
        public static function salvar($marcaValue, $modelo){
            $marca = MarcasCarro::tryFrom($marcaValue);
            if(!$marca instanceof MarcasCarro || $marca==null){
                return "Marca invalida";
            }
            else if(empty($modelo) || $modelo ==null){
                return "Modelo invalido";
            }
            
            $carro = new Carro($marca, $modelo);
            if($carro->salvar()){
                return "Carro salvo";
            }
        }

        public static function listar(){
            return Carro::listar();
        }

        public static function filtrar($marca){
            return Carro::filtrarPorMarca($marca);
        }

        public static function remover($modelo){
             Carro::remover($modelo);
        }
    }
?>
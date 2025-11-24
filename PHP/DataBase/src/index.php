<?php

include '../src/database/connect.php';
require '../src/database/database.php';
$database = new Database();
try {
    $db = Connect::getConnection();
    echo "✅ Connected successfully!";
} catch (Exception $e) {
    echo "❌ " . $e->getMessage();
}
echo '<br>';

//var_dump($database->create('usuarios', ["nome" => "Felipe Perez", "email" => "felipe1@perez.com", "idade" => "35", "cidade" => "Dourados", 'senha' => 'cudaangel']));

var_dump($database->delete("usuarios",["nome"=>"Felipe Perez"]));

echo '<br>';

var_dump($database->create("usuarios",["nome"=>"adm", "email" => "adm2@hotmail.com", "senha" => '123', "idade" => "24", "cidade" => 'Dourados']));
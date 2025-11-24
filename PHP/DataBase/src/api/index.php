<?php

//include("../../20251009/config/database.php");
include "../database/database.php"; //<-- Meu proprio diretorio

$database = new Database();

header('Content-Type: application/json; charset=utf-8');
header('Access-Control-Allow-Origin: *');
header('Access-Control-Allow-Methods: GET, POST, PUT, DELETE, OPTIONS');
header('Access-Control-Allow-Headers: Content-Type, Authorization');

if ($_SERVER["REQUEST_METHOD"] == "GET") {
    $usuarios = $database->read("usuarios");
    if ($usuarios['success'] !== false) {
        echo json_encode(['success' => true, 'data' => $usuarios, 'message' => 'Usuarios recuperados com sucesso'], JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE);
    } else {
        echo json_encode(['success' => false, 'data' => null, 'message' => 'Erro ao recuperar usuários'], JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE);
    }
} else if ($_SERVER["REQUEST_METHOD"] == "POST") {
    $input = $_POST;

    switch ($_POST['tipo']) {
        case 'insert':
            $resposta = $database->create('usuarios', ["nome" => $input["nome"], "email" => $input["email"], "senha" => $input["senha"], "idade" => $input["idade"], "cidade" => $input["cidade"]]);
            //Tirei o md5 da senha pois ocasionava em uma string muito longa pra coluna.

            if ($resposta["success"] !== false) {
                echo json_encode(["success" => true, "data" => $resposta, "message" => "Usuário inserido com sucesso"], JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE);
            } else {
                echo json_encode(["success" => false, "data" => null, "message" => $resposta["message"]], JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE);
            }
            exit();

        /* Criei um campo adicional no dashboard para informar o ID do usuário que será atualizado ou deletado.
        Sei que o banco de dados permite múltiplas condições no WHERE, 
        mas optei por utilizar apenas o ID para simplificar a lógica 
        e evitar criar vários campos adicionais no formulário. */
        case 'update':
            $resposta = $database->update('usuarios', ["nome" => $input["nome"], "email" => $input["email"], "senha" => $input["senha"], "idade" => $input["idade"], "cidade" => $input["cidade"]], ['id' => $input['id']]);
            //Tirei o md5 da senha pois ocasionava em uma string muito longa pra coluna.
            if ($resposta["success"] !== false) {
                echo json_encode(["success" => true, "data" => $resposta, "message" => $resposta['affected_rows']>0 ? 'Usuario atualizado com sucesso' : 'Nenhum usuario atualizado'], JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE);
                //Sucesso=true mesmo se nenhum usuario for encontrado com o id (por causa do próprio banco).
            } else {
                echo json_encode(["success" => false, "data" => null, "message" => $resposta["message"]], JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE);
            }
            exit();

        /*Aqui no delete eu pensei em fazer algo assim:

            $resposta = $database->delete('usuarios', ["nome" => $input["nome"] ?? '', "email" => $input["email"] ?? '' , "idade" => $input["idade"] ?? '', "cidade" => $input["cidade"]?? '', "id" => $input['id'] ?? ''])

        Só que na lógica do banco atual da aula isso literalmente procuraria strings vazias ao invéz de só ignorar os campos vazios, entao optei por excluir so pelo id.*/
        case 'delete':
            $resposta = $database->delete('usuarios', ['id' => $input['id']]);
            if ($resposta["success"] !== false) {
                echo json_encode(["success" => true, "data" => $resposta, "message" => $resposta['affected_rows']>0 ? 'Usuario deletado com sucesso' : 'Nenhum usuario deletado'], JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE);
            } else {
                echo json_encode(["success" => false, "data" => null, "message" => $resposta["message"]], JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE);
            }
            exit();
    }
}
<?php


    function carregarUsuarios($file){
        if (file_exists($file)){
            $conteudo = file_get_contents($file);
            return json_decode($conteudo,true);
        }
    }
    function salvarUsuario($usuario, $file){
        $conteudo = json_encode($usuario, JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE);
        return file_put_contents($file, $conteudo) !== false;
    }

    $file = "manos.json";
    $usuarios= carregarUsuarios($file);

    if($_SERVER["REQUEST_METHOD"] == "POST"){
        $nome = $_POST["nome"];
        $email = $_POST["email"];
        $idade = $_POST["idade"];
        
        if($nome && $email && $idade){
            $id = count ($usuarios) +1;
            $usuarios[] = ['id' => $id, 'nome' => $nome, 'email' => $email, 'idade'=> $idade];
            salvarUsuario($usuarios, $file);
        }
    }

    $usuarios_filtrados = $usuarios;

    if ($_SERVER['REQUEST_METHOD'] == 'GET'){
        $termo_busca = $_GET['busca']?? '';

        if($termo_busca){
            $usuarios_filtrados = array_filter($usuarios_filtrados, function($usuario) use ($termo_busca){
                return stripos($usuario['nome'], $termo_busca) !== false;
            });
        }
    }
?>




<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>Formulario</h1>
        </div>
        <div class="content">
            <form action="" method="POST">
                <div class="input-grp">
                    <label for="nome">nome:</label>
                    <input type="text" name="nome" id="nome">
                </div>
                <div class="input-grp">
                    <label for="email">email:</label>
                    <input type="text" name="email" id="email">
                </div>
                <div class="input-grp">
                    <label for="idade">idade:</label>
                    <input type="text" name="idade" id="idade">
                </div>
                <button type="submit" class="btn">Salvar</button>
            </form>
        </div>
        <div class="busca">
            <form action="" method="GET">
                <div class = 'input-grp'>
                    <label for="busca">Busca:</label>
                    <input type="text" name="busca" id="busca">
                </div>
                <button class="btn">Buscar</button>
            </form>
        </div>
        <table class="tabela">
            <thead>
                <tr>
                    <th>Id</th>
                    <th>Nome</th>
                    <th>Email</th>
                    <th>Idade</th>
                </tr>
            </thead>
            <tbody>
                <?php foreach ($usuarios_filtrados as $usuario): ?>
                    <tr>
                        <td><?=$usuario['id']?></td>
                        <td><?=htmlspecialchars($usuario['nome'])?></td>
                        <td><?=htmlspecialchars($usuario['email'])?></td>
                        <td><?=$usuario['idade']?></td>
                    </tr>
                <?php endforeach;?>
            </tbody>
        </table>
    </div>
</body>
</html>
<?php 

    function carregarUsuarios($arquivo){
        if(file_exists($arquivo)){
            $conteudo = file_get_contents($arquivo);
            return json_decode($conteudo,true);
        }
    }
    
    function salvarUsuarios($usuarios, $arquivo){
        $json = json_encode($usuarios, JSON_PRETTY_PRINT || JSON_UNESCAPED_UNICODE);
        return file_put_contents($arquivo, $json) !== false; 
    }

    $arquivo = 'manos.json';
    $usuarios = carregarUsuarios($arquivo);

    if($_SERVER['REQUEST_METHOD'] == 'POST'){
        $nome = $_POST['nome'] ?? '';
        $email = $_POST['email'] ?? '';
        $idade = $_POST['idade'] ?? '';

        if($nome && $email && $idade){
            $novoId = count($usuarios) + 1;
            $usuarios[] = ['id'=> $novoId,'nome'=> $nome,'email'=> $email,'idade'=> $idade];
            salvarUsuarios($usuarios, $arquivo);
        }
    }

    $termo_busca = $_GET['busca']?? '';
    $usuarios_filtrados = $usuarios;

    if($termo_busca){
        $usuarios_filtrados = array_filter($usuarios_filtrados, function($usuario) use ($termo_busca){
            return stripos($usuario['nome'], $termo_busca) !== false;
        });
    }
?>



<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pinto Gozado</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <div class="container"> 
        <div class="title">
            <h1>Formulario</h1>
        </div>
        <div class="formluario"> 
            <form action="" method="POST">
                <div class="grp">
                    <label for="nome">Nome: </label>
                    <input type="text" id="nome" name="nome">
                </div>
                <div class="grp">
                    <label for="email">Email: </label>
                    <input type="text" id="email" name="email">
                </div>
                <div class="grp">
                    <label for="idade">Idade: </label>
                    <input type="number" id="idade" name="idade">
                </div>
                <button type="submit" class="btn">Salvar</button>
            </form>
        </div>

        <div class="busca">
            <form action="" method="GET">
                <input type="text" name="busca" id="busca" value="<?= htmlspecialchars($termo_busca)?>" placeholder="Digite o nome">
                <button class="btn" type="submit">Buscar</button>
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
                <?php foreach($usuarios_filtrados as $usuario): ?>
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
<?php
session_start();
require __DIR__ . '/constants/categorias.php';
require __DIR__ .'/models/produto.php';
$categoria_add = $_COOKIE["categoria_add"] ?? "selecione";
$categoria_busca = $_COOKIE["categoria_busca"] ?? "todas";
$username = $_SESSION['username'] ??'';
$produtos = Produto::listar();

if($_SERVER['REQUEST_METHOD']== 'POST'){
    if(isset($_POST['salvarBtn'])){
        
        $categoria_add=$_POST['categoria'];
        setcookie("categoria_add", $categoria_add, time() + 3600, "/");

        $nome = $_POST['nomeProduto'];

        Produto::salvar($nome, $categoria_add);
        $produtos = Produto::listar();
    }
    if(isset($_POST['loginBtn'])){
        $username = $_POST['username'] ?? '';
        if($username){
            $_SESSION['username']=$_POST['username'];
        }
    }
    if(isset($_POST['logoutBtn'])){
        session_destroy();
        $username ='';
    }
    if(isset($_POST['searchBtn'])){
        $categoria_busca = $_POST['categoria_busca'];
        setcookie('categoria_busca', $categoria_busca, time() + 3600, '/');

        $nome = $_POST['nomeBusca'];

        $produtos = Produto::buscar($nome, $categoria_busca);
    }
    if(isset($_POST['rmvBtn'])){
        
    }
    header("Location: ".$_SERVER['PHP_SELF']);
    exit;
    
}
$produtosFiltrados = $produtos;


?>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>

<body>
    <div class="container">
        <div class="content">
            <div class="header">
                <h1>Formulario Produtos</h1>
                <?php if(empty($username)):?>
                    <div class="login">
                        <form action="" method="POST">
                            <label for="username">username</label>
                            <input type="text" name="username" id="username">
                            <button type="submit" name="loginBtn">logar</button>
                        </form>
                    </div>
                <?php else:?>
                    <p><strong>Ola <?=htmlspecialchars($username)?></strong></p>
                    <form action="" method="POST">
                        <button name="logoutBtn">Logout</button>
                    </form>
                <?php endif;?>
            </div>
            <div class="body">
                <div class="input">
                    <h2>Adicionar produto </h2>
                    <form action="" method="POST">
                        <div class="input grp">
                            <label for="nomeProduto">Nome:</label>
                            <input type="text" name="nomeProduto" id="nomeProduto">
                            <label for="categoria">Categoria</label>
                            <select name="categoria" id="categoria">
                                <option value="" <?= $categoria_add === "selecione" ? 'selected' : '' ?>>Selecione</option>
                                <?php foreach (Categorias::cases() as $categoria): ?>
                                    <option value=<?= $categoria->value ?>     <?= $categoria_add === $categoria->value ? 'selected' : '' ?>>
                                        <?= $categoria->name ?></option>
                                <?php endforeach ?>
                            </select>
                        </div>
                        <button type="submit" name="salvarBtn">Salvar</button>
                    </form>
                </div>
                <div class="search">
                    <h2>Buscar</h2>
                    <div class="input grp">
                        <form action="" method="POST">
                            <label for="nomeBusca">Nome:</label>
                            <input type="text" id="nomeBusca" name="nomeBusca">
                            <select name="categoria_busca" id="categoria_busca">
                                <option value="" <?= $categoria_busca === "todas" ? 'selected' : '' ?>>Todas categorias</option>
                                <?php foreach (Categorias::cases() as $categoria): ?>
                                    <option value=<?= $categoria->value ?>     <?= $categoria_busca === $categoria->value ? 'selected' : '' ?>>
                                        <?= $categoria->name ?></option>
                                <?php endforeach ?>
                            </select>
                            <button type="submit" name="searchBtn">buscar</button>
                        </form>                
                    </div>
                </div>
                <div class="output">
                    <h2>Produtos</h2>
                    <table>
                        <thead>
                            <tr>
                                <th>Nome</th>
                                <th>Categoria</th>
                            </tr>
                        </thead>
                        <tbody>
                            <?php foreach($produtosFiltrados as $produto):?>
                                <tr>
                                    <td><?=$produto['nome']?></td>
                                    <td><?=$produto['categoria']?></td>
                                    <form action="" method="POST">
                                        <button type="submit" name="rmvBtn"> rmv</button>
                                    </form>
                                </tr>
                            <?php endforeach?>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</body>

</html>
<?php
require __DIR__ . "/constants/especies.php";
require __DIR__ . '/models/Animal.php';
session_start();

if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    $nome = $_POST['nome'] ?? '';
    $especieValue = $_POST['especie'] ?? '';
    $especie = $especieValue ? Especies::from($especieValue) : null ;
    
    $animal = new Animal($nome, $especie);
    $_SESSION['mensagem'] = $animal->salvar();
    header("Location: " . $_SERVER['PHP_SELF']);
    exit;
}

$buscaNome = $_GET['buscaNome']?? '';
$buscaEspecie = $_GET['buscaEspecie']??'';
$animais = Animal::listar();

if($buscaNome || $buscaEspecie){
    $animais = Animal::filtrar($buscaNome, $buscaEspecie);
} 

?>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>FORMULARIO FODA</title>
    <link rel="stylesheet" href="style.css">
</head>

<body>
    <div class="container">
        <div class="header">
            <h1 class="text-primary">Salvar animal</h1>
        </div>
        <div class="mensagem">
            <?php if(!empty($_SESSION['mensagem'])):?>
                <div class="msg">
                    <?= $_SESSION['mensagem']?>
                </div>
                <?php unset($_SESSION['mensagem']);?>
            <?php endif?>
        </div>
        <div class="content">
            <form action="" method="POST">
                <div class="input">
                    <label for="nome">Nome: </label>
                    <input type="text" name="nome" id="nome">
                </div>
                <div class="input">
                    <select name="especie" id="especie">
                        <option value="">Selecione uma especie</option>
                        <?php foreach (Especies::cases() as $especie): ?>
                            <option value=<?= $especie->value ?>><?= $especie->name ?></option>
                        <?php endforeach ?>
                    </select>
                </div>
                <button class="btn btn-primary" type="submit">Salvar</button>
            </form>

            <div class="search">
                <div class="header">
                    <h1 class="primary-text">Buscar animal</h1>
                    <div class="input">
                        <form action="" method="GET">
                            <label for="buscaNome">Nome:</label>
                            <input type="text" id="buscaNome" name="buscaNome">
                            <label for="buscaEspecie">Especie:</label>
                            <select name="buscaEspecie" id="buscaEspecie">
                                <option value="">Selecione a especie</option>
                                <?php foreach(Especies::cases() as $especie):?>
                                    <option value=<?=$especie->value?>><?=$especie->name?></option>
                                <?php endforeach?>
                            </select>
                            <button class="btn btn-primary" type="submit">Buscar</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
                           
        <div class="table">
            <table>
                <thead>
                    <tr>
                        <th>Nome</th>
                        <th>Especie</th>
                    </tr>
                </thead>
                <tbody>
                    <?php foreach ($animais as $animal): ?>
                        <tr>
                            <td><?= $animal['nome'] ?></td>
                            <td><?= $animal['especie']->name ?></td>
                        </tr>
                    <?php endforeach ?>
                </tbody>
            </table>
        </div>
    </div>

    </div>
</body>

</html>
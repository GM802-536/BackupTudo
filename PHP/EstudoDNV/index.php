<?php
require_once __DIR__ . '/controller/carroController.php';
session_start();

$mensagem = '';
$carrinho = $_SESSION['carrinho'] ?? [];

if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    if (isset($_POST['addDados'])) {
        $marca = strtolower($_POST['marca']);
        $modelo = $_POST['modelo'];
        $mensagem = CarroController::salvar($marca, $modelo);
    }

    if (isset($_POST['add-cart'])) {
        $carrinho[] = [
            'marca' => $_POST['produtoMarca'],
            'modelo' => $_POST['produtoModelo']
        ];

        $_SESSION['carrinho'] = $carrinho;
    }

    if (isset($_POST['rmv-data'])) {
        CarroController::remover($_POST['produtoModelo']);
    }

}

$carrosFiltrados = CarroController::listar();

if ($_SERVER['REQUEST_METHOD'] == 'GET') {
    $carrosFiltrados = CarroController::filtrar($_GET['marcaSearch'] ?? '');
}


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
                <h1>Formulario Carro</h1>
            </div>

            <div class="body">
                <div class="input">
                    <h2>Salvar carro</h2>
                    <div class="mensagem">
                        <p> <?= $mensagem ?></p>
                    </div>
                    <form action="" method="POST" class="input form">
                        <div class="input grp">
                            <label for="marca">Marca:</label>
                            <input type="text" id="marca" name="marca" required>
                        </div>
                        <div class="input grp">
                            <label for="modelo">Modelo:</label>
                            <input type="text" id="modelo" name="modelo" required>
                        </div>
                        <button type="submit" name="addDados">salvar</button>
                    </form>
                </div>
                <div class="search">
                    <h2>Buscar carro</h2>
                    <form action="" method="GET" class="search form">
                        <div class="input grp">
                            <label for="marcaSearch">Marca:</label>
                            <input type="text" id="marcaSearch" name="marcaSearch">
                        </div>
                        <button type="submit">buscar</button>
                    </form>
                </div>
                <div class="output">
                    <table class="tbl">
                        <thead>
                            <tr>
                                <th>marca</th>
                                <th>modelo</th>
                            </tr>
                        </thead>
                        <tbody>
                            <?php foreach ($carrosFiltrados as $carro): ?>
                                <tr>
                                    <td><?= $carro['marca']->name ?></td>
                                    <td><?= $carro['modelo'] ?></td>
                                    <td>
                                        <form action="" method="POST">
                                            <input type="hidden" name="produtoMarca" value="<?= $carro['marca']->name ?>">
                                            <input type="hidden" name="produtoModelo" value="<?= $carro['modelo'] ?>">
                                            <button name="add-cart" type="submit">add</button>
                                            <button name="rmv-data" type="submit">rmv</button>
                                        </form>
                                    </td>
                                </tr>
                            <?php endforeach ?>
                        </tbody>
                    </table>
                </div>

                <div class="carrinho">
                    <h3>Itens no carrinho</h3>
                    <ul>
                        <?php foreach ($_SESSION['carrinho'] ?? [] as $item): ?>
                            <li><?= $item['marca'] ?> - <?= $item['modelo'] ?></li>
                        <?php endforeach; ?>
                    </ul>
                </div>
            </div>
        </div>
    </div>
</body>

</html>
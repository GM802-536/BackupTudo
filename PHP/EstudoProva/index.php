<?php
    require_once __DIR__ .'/constants/genero.php';
    require_once __DIR__ .'/controller/PessoaController.php';
    require_once __DIR__ .'/models/pessoa.php';

    $pessoaController = PessoaController::getInstance();
 
    
    if($_SERVER['REQUEST_METHOD'] == 'POST'){
        $nome = $_POST['nome'] ?? '';
        $generoValue = $_POST['genero'] ?? '';
        $genero = $generoValue ? Genero::from($generoValue) : null;
        $pessoaController->salvarPessoa($nome, $genero);
    }

    $pessoas = $pessoaController->listarPessoas();
?>


<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulario</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet"
        integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>

<body>
    <div class="container">
        <div class="header">
            <h1 class="text-primary">Formulario</h1>
        </div>

        <div class="content">
            <div class="form">
                <form method="POST" action="">
                    <div class="form-group">
                        <label for="nome">Nome: </label>
                        <input type="text" id="nome" name="nome">
                    </div>
                    <div class="form-group">
                        <label for="genero">Genero: </label>
                        <select name="genero" id="genero">
                            <option value=""> Selecione um gênero</option>
                            <?php foreach (Genero::cases() as $genero): ?>
                                <option value="<?= $genero->value ?>"> <?= $genero->name ?></option>
                            <?php endforeach ?>
                        </select>
                    </div>
                    <button class="btn btn-primary" type="submit">Salvar</button>
                </form>
            </div>
            <div class="table">
                <table class="table table-striped">
                    <thead>
                    <tr>
                        <th>Nome</th>
                        <th>Genero</th>
                    </tr>
                </thead>
                <tbody>
                    <?php foreach($pessoas as $pessoa): ?>
                        <tr>
                            <td><?= $pessoa['nome']?></td>
                            <td><?= $pessoa['genero']->name?></td>
                            <td><button class="btn btn-secondary" href="">editar</button></td>
                        </tr>
                    <?php endforeach?>
                </tbody>
                </table>   
            </div>
        </div>
    </div>
</body>

</html>
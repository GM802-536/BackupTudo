<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Portal de Notícias</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <?php include "noticia.php"; ?>

    <div class="conteudo">
        <h1>Notícia Aleatória</h1>
        <article class="box-noticia">
            <h2><?= obterNoticiaAleatoria($noticias) ?></h2>
        </article>
    </div>
</body>
</html>
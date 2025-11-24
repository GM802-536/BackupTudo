import 'package:flutter/material.dart';
import '../data/models/livro.dart';

class LivroTile extends StatelessWidget {
  final Livro livro;
  final VoidCallback? onDelete;

  const LivroTile({super.key, required this.livro, this.onDelete});

  @override
  Widget build(BuildContext context) {
    return ListTile(
      title: Text(livro.titulo),
      subtitle: Text(
        '${livro.autor}${livro.anoPublicacao != null ? ' — ${livro.anoPublicacao}' : ''}${livro.editora != null ? ' — ${livro.editora}' : ''}',
      ),
      trailing: IconButton(
        icon: Icon(Icons.delete_outline),
        onPressed: onDelete,
      ),
    );
  }
}

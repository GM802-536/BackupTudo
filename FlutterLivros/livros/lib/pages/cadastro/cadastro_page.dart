import 'package:flutter/material.dart';
import '../../data/models/livro.dart';

class CadastroPage extends StatefulWidget {
  const CadastroPage({super.key});

  @override
  State<CadastroPage> createState() => _CadastroPageState();
}

class _CadastroPageState extends State<CadastroPage> {
  final _formKey = GlobalKey<FormState>();
  final _tituloCtrl = TextEditingController();
  final _autorCtrl = TextEditingController();
  final _anoCtrl = TextEditingController();
  final _editoraCtrl = TextEditingController();

  @override
  void dispose() {
    _tituloCtrl.dispose();
    _autorCtrl.dispose();
    _anoCtrl.dispose();
    _editoraCtrl.dispose();
    super.dispose();
  }

  void _salvar() {
    if (_formKey.currentState?.validate() ?? false) {
      final ano = int.tryParse(_anoCtrl.text);
      final livro = Livro(
        titulo: _tituloCtrl.text.trim(),
        autor: _autorCtrl.text.trim(),
        anoPublicacao: ano,
        editora: _editoraCtrl.text.trim().isEmpty
            ? null
            : _editoraCtrl.text.trim(),
      );

      Navigator.of(context).pop(livro);
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: Text('Cadastrar livro')),
      body: Padding(
        padding: const EdgeInsets.all(16.0),
        child: Form(
          key: _formKey,
          child: Column(
            children: [
              TextFormField(
                controller: _tituloCtrl,
                decoration: InputDecoration(labelText: 'Título'),
                validator: (v) =>
                    (v == null || v.trim().isEmpty) ? 'Informe o título' : null,
              ),
              SizedBox(height: 12),
              TextFormField(
                controller: _autorCtrl,
                decoration: InputDecoration(labelText: 'Autor'),
                validator: (v) =>
                    (v == null || v.trim().isEmpty) ? 'Informe o autor' : null,
              ),
              SizedBox(height: 12),
              TextFormField(
                controller: _anoCtrl,
                decoration: InputDecoration(
                  labelText: 'Ano de publicação (opcional)',
                ),
                keyboardType: TextInputType.number,
              ),
              SizedBox(height: 12),
              TextFormField(
                controller: _editoraCtrl,
                decoration: InputDecoration(labelText: 'Editora (opcional)'),
              ),
              Spacer(),
              SizedBox(
                width: double.infinity,
                child: ElevatedButton(
                  onPressed: _salvar,
                  child: Text('Salvar'),
                ),
              ),
            ],
          ),
        ),
      ),
    );
  }
}

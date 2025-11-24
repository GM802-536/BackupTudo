import 'package:flutter/material.dart';

void main() {
  runApp(MaterialApp(home: App()));
}

class App extends StatefulWidget {
  MyApp createState() => new MyApp();
}

class MyApp extends State<App> {
  final _formKey = GlobalKey<FormState>();
  final _nomeController = TextEditingController();
  final _idadeController = TextEditingController();

  String nome = '';
  int? idade;
  List<String> nomes = [];

  String? _validarNome(String? nome) {
    if (nome == null || nome.trim().isEmpty) {
      return "Nome invalido";
    }
    return null;
  }

  String? _validarIdade(String? value) {
    if (value == null || value.trim().isEmpty) {
      return "Digite uma idade";
    }

    int? num = int.tryParse(value);
    if (num == null) {
      return "Digite apenas números";
    }

    if (num <= 0 || num > 120) {
      return "Idade inválida";
    }

    return null;
  }

  void _salvar() {
    if (_formKey.currentState!.validate()) {
      setState(() {
        nome = _nomeController.text;
        idade = int.tryParse(_idadeController.text);
        nomes.add(_nomeController.text);
      });
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text('Estudasso'),
        centerTitle: true,
        backgroundColor: Colors.yellow,
      ),
      body: Center(
        
        child: Form(
          key: _formKey,
          child: Column(
            children: [
              TextFormField(
                controller: _nomeController,
                decoration: InputDecoration(labelText: 'Nome: '),
                validator: _validarNome,
              ),
              TextFormField(
                controller: _idadeController,
                decoration: InputDecoration(labelText: 'Idade'),
                validator: _validarIdade,
              ),
              ElevatedButton(onPressed: _salvar, child: Text('Salvar')),
              ListTile(title: Text('nome: ${nome}')),
              ListTile(title: Text('idade: ${idade}')),
              Expanded(
                child: ListView.builder(
                  itemCount: nomes.length,
                  itemBuilder: (context, index) => ListTile(
                    title: Text('nome ${index} da lista: ${nomes[index]}'),
                  ),
                ),
              ),
            ],
          ),
        ),
      ),
    );
  }
}

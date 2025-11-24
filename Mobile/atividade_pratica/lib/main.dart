import 'package:flutter/material.dart';

void main() {
  runApp(App());
}

class App extends StatefulWidget {
  AppState createState() => AppState();
}

class AppState extends State<App> {
  final _formKey = GlobalKey<FormState>();

  final _nomeController = TextEditingController();
  final _emailController = TextEditingController();

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      home: Scaffold(
        appBar: AppBar(title: Text('Formulario')),
        body: Center(
          child: Form(
            key: _formKey,
            child: Column(
              children: [
                TextFormField(
                  controller: _nomeController,
                  decoration: InputDecoration(labelText: 'Nome: '),
                  validator: (value) => _validarString(value),
                ),
                ElevatedButton(onPressed: ()=> _salvar(), child: Text('Salvar'))
              ],
            ),
          ),
        ),
      ),
    );
  }

  _validarString(String? value) {
    if (value == null || value.isEmpty) {
      return 'Digite seu nome';
    }
    return null;
  }
  
  void _salvar() {
    if (_formKey.currentState!.validate()){
      
    }
  }
}

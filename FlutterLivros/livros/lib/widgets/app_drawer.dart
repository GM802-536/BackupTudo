import 'package:flutter/material.dart';

class AppDrawer extends StatelessWidget {
  const AppDrawer({super.key});

  @override
  Widget build(BuildContext context) {
    return Drawer(
      child: Column(
        children: [
          DrawerHeader(
            decoration: BoxDecoration(color: Theme.of(context).primaryColor),
            child: Align(
              alignment: Alignment.bottomLeft,
              child: Text(
                'Cadastro de Livros',
                style: TextStyle(color: Colors.white, fontSize: 20),
              ),
            ),
          ),
          ListTile(
            leading: Icon(Icons.book),
            title: Text('Meus livros'),
            onTap: () => Navigator.pop(context),
          ),
          ListTile(
            leading: Icon(Icons.info_outline),
            title: Text('Sobre'),
            onTap: () {
              showAboutDialog(
                context: context,
                applicationName: 'Cadastro de Livros',
                applicationVersion: '1.0.0',
                children: [Text('Exemplo usando Hive para persistência local')],
              );
            },
          ),
        ],
      ),
    );
  }
}

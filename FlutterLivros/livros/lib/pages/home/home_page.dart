import 'package:flutter/material.dart';
import 'package:hive_flutter/hive_flutter.dart';
import '../../data/models/livro.dart';
import '../../data/repositories/livro_repository.dart';
import '../../widgets/livro_tile.dart';
import '../../widgets/app_drawer.dart';
import '../cadastro/cadastro_page.dart';

class HomePage extends StatefulWidget {
  const HomePage({super.key});

  @override
  State<HomePage> createState() => _HomePageState();
}

class _HomePageState extends State<HomePage> {
  late Box<Livro> box;
  late LivroRepository repository;

  @override
  void initState() {
    super.initState();
    box = Hive.box<Livro>(LivroRepository.boxName);
    repository = LivroRepository(box);
  }

  Future<void> _openCadastro() async {
    final result = await Navigator.of(context).push<Livro>(
      MaterialPageRoute(builder: (_) => const CadastroPage()),
    );

    if (result != null) {
      await repository.add(result);

      setState(() {});
    }
  }

  Future<void> _deleteAt(int index) async {
    final livro = box.getAt(index);
    if (livro == null) return;

    await box.deleteAt(index);

    ScaffoldMessenger.of(context).clearSnackBars();
    ScaffoldMessenger.of(context).showSnackBar(
      SnackBar(
        content: Text('"${livro.titulo}" removido'),
        action: SnackBarAction(
          label: 'Desfazer',
          onPressed: () async {
            await box.add(livro);
          },
        ),
      ),
    );
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Meus Livros')),
      drawer: const AppDrawer(),
      body: ValueListenableBuilder<Box<Livro>>(
        valueListenable: box.listenable(),
        builder: (context, Box<Livro> b, _) {
          if (b.isEmpty) {
            return const Center(
              child: Text('Nenhum livro cadastrado.'),
            );
          }

          return ListView.separated(
            padding: const EdgeInsets.symmetric(vertical: 8),
            itemCount: b.length,
            separatorBuilder: (_, __) => const Divider(height: 1),
            itemBuilder: (context, index) {
              final livro = b.getAt(index)!;
              return Dismissible(
                key: ValueKey(b.keyAt(index)),
                direction: DismissDirection.endToStart,
                background: Container(
                  alignment: Alignment.centerRight,
                  padding: const EdgeInsets.only(right: 20),
                  color: Theme.of(context).colorScheme.error,
                  child: const Icon(Icons.delete, color: Colors.white),
                ),
                onDismissed: (_) => _deleteAt(index),
                child: LivroTile(
                  livro: livro,
                  onDelete: () => _deleteAt(index),
                ),
              );
            },
          );
        },
      ),
      floatingActionButton: FloatingActionButton(
        onPressed: _openCadastro,
        child: const Icon(Icons.add),
      ),
    );
  }
}
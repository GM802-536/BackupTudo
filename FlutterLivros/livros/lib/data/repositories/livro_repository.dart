import 'package:hive/hive.dart';
import '../models/livro.dart';

class LivroRepository {
  static const String boxName = 'livros_box';

  final Box<Livro> box;

  LivroRepository(this.box);

  List<Livro> getAll() {
    return box.values.toList();
  }

  Future<void> add(Livro livro) async {
    await box.add(livro);
  }

  Future<void> delete(int index) async {
    final key = box.keyAt(index);
    await box.delete(key);
  }

  Future<void> clearAll() async => await box.clear();
}

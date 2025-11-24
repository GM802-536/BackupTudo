import 'package:hive/hive.dart';

@HiveType(typeId: 0)
class Livro extends HiveObject {
  @HiveField(0)
  String titulo;

  @HiveField(1)
  String autor;

  @HiveField(2)
  int? anoPublicacao;

  @HiveField(3)
  String? editora;

  Livro({
    required this.titulo,
    required this.autor,
    this.anoPublicacao,
    this.editora,
  });
}

class LivroAdapter extends TypeAdapter<Livro> {
@override
final int typeId = 0;


@override
Livro read(BinaryReader reader) {
final numOfFields = reader.readByte();
final fields = <int, dynamic>{};
for (var i = 0; i < numOfFields; i++) {
final key = reader.readByte();
final value = reader.read();
fields[key] = value;
}
return Livro(
titulo: fields[0] as String,
autor: fields[1] as String,
anoPublicacao: fields[2] as int?,
editora: fields[3] as String?,
);
}


@override
void write(BinaryWriter writer, Livro obj) {
writer
..writeByte(4)
..writeByte(0)
..write(obj.titulo)
..writeByte(1)
..write(obj.autor)
..writeByte(2)
..write(obj.anoPublicacao)
..writeByte(3)
..write(obj.editora);
}
}


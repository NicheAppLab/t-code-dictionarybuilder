## T-Code-Engine 用の辞書ファイルビルダー

### Usage

`sbt run` で辞書ファイル `tcode_dict.zip` を生成します. ユーザー定義辞書(部首合
成や交ぜ書き)を作成したい場合に新規テキストファイルを作成し,
[uPickle](https://github.com/com-lihaoyi/upickle) で msgpack 形式に変換し対応す
る辞書に追加して使うことを想定しています.

辞書ファイルは `src/main/resources/` にあります.

### Credit

元辞書ファイルは [TC](https://github.com/kanchoku/tc) の辞書を使用しました.

### License

GPLv2

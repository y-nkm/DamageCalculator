# App.java

# Launcher.java

# MainController.java
- `addInputRow()`
	- `HBox`クラスの変数が何を表すか・・・名前入力欄・数値入力欄・削除ボタン同士の横の間隔を何ピクセルにするかを決める
	- `.setOnAction(e -> ...)`メソッドは、アクションが発生したときに実行するイベントハンドラを登録している
	- `.setPromptText()`メソッドは、JavaFXの`TextInputControl(TextFieldやTextAreaなど)`や`ComboBox`で使われており、入力欄が空の時に薄く表示される案内テキスト（プレースホルダー）を設定するためのもの
	- `.getChildren()`メソッドは、1つ左のものが保持している子ノードのリストを取得できる
	- `.remove()`メソッドは、()の中の変数を削除できる
- `calcTotal()`
	- `total`が`int`でなく`double`なのは、計算するときに少数が出る可能性が極めて高いため
	- `Node`を使うには`import javafx.scene.Node;`でインポートする必要がある
	- 1つ目の`if`文
	  `if(node instanceof HBox row && row.getChildren().size() >= 2)`
	  では、`node`が`HBox`であれば`row`という変数名で扱い、かつその`HBox`の中に子要素が2つ以上入っている時だけ、これ以降の処理に進むという条件チェックを行っている
	- 2つ目の`if`文
	  `if(row.getChildren().get(1) instanceof TextField valueField)`
	  では、`row(HBox)`の2番目(インデックス1)に入っている子ノードが`TextField`かどうかを確認し、そうであれば`valueField`という`TextField`型の変数として取り出し、次の処理に進むという処理を行っている
	- `String text = valueField.getText().trim();`
	  では、`valueField(TextField)`に入力された文字列を取得し、前後にある半角スペースなどの空白を取り除いたうえで`text`という`String`変数に保存する処理を行っている
		- `valueField.getText()`で`valueField(TextField)`に入力された文字列を取得できる
		- `trim()`で前後にある半角スペースなどの空白を取り除ける
	- 3つ目の`if`文
	  `if(!text.isEmpty())`
	  では、`!text.isEmpty()`で`text`が空文字("")ではなとき、つまり何かしらの文字が入っているときだけ次の処理に進むという処理を行っている
		- `text.isEmpty()`は、文字列が空かどうかを判定できる
		- `text.isEmpty`の前に!があるため文字列が空でないとき、という処理になる
	- `try`文
	     `try{total += Double.parseDouble(text);}`
		では、`text`を`double`の数値に変換し、現在の合計`total`に足す処理を、例外（変換エラー）が起きる可能性のある区間として`try`ブロックで囲んでいる
		- `text`を`double`型の数値に変換するのは、`Double.parseDouble(text)`で行える
	- `catch`文
	    `catch(NumberFormatException e){resultLabel.setText("数値エラー");return;}`
		では、`try`ブロック内で数値変換に失敗して、`NumberFormatException`が発生した時に、画面上の表示を"数値エラー"に変えて`calcTotal()`メソッドの処理を途中で終了するための例外処理を行っている
		- `NumberFormatException`が発生した時に実行するブロック文を定義する構文が
		  `catch (NumberFormatException e) { ... }`
			- `NumberFormatException`とは、Javaにおいて文字列を数値に変換しようとした時、その文字列が正しい数値の形式になっていない場合に発生する例外
		- `resultLabel.setText("数値エラー");`で、`resultLabel`の表示テキストを"数値エラー"に書き換えている
		- `return;`で、現在のメソッド`calcTotal()`を終了して呼び出し元（`calcTotal()`）へ戻る
	- `resultLabel.setText(String.valueOf(total));`
	  では、計算して求めた合計値（`double total`）を文字列に変換し、画面上の`resultLabel`に表示するという処理
		- `String.valueOf(total)`で数値を文字列に変換
		- `resultLabel.setText(...)`でresulLabelに表示する文字列を設定
- `saveResult()`
	- `if(inputContainer.getScene() == null){return;}`
	  では、`inputContainer`がまだ画面の`Scene`（JavaFXの画面ツリー）に所属していない状態（`null`）であれば、それ以降の処理をせずメソッドを抜ける処理
         - `inputContainer.getScene()`で、`inputContainer`が属している`Scene`を取得
	- `FileChooser fileChooser = new FileChooser();`
	  では、OS標準のファイル選択ダイアログ（開く/保存する画面）を表示するためのオブジェクト`FileChooser`を新しく生成し、変数`fileChooser`に代入する処理を行っている
	- `fileChooser.setTitle("計算結果の保存");`
	  では、ファイル選択ダイアログ（`fileChooser`）のウィンドウタイトルを"計算結果の保存"に設定する処理を行っている
		- `.setTitle("x")`でダイアログのタイトルを"x"に設定できる
	- `fileChooser.setInitialFileName("ダメージ計算結果");`
	  では、ファイル保存ダイアログ（`fileChooser`）が開いたときに、最初から入力欄に入っている初期ファイル名を"ダメージ計算結果"に設定する処理
		- `.setInitialFileName("x")`で、ダイアログの初期ファイル名を"x"に指定できる
	- `fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("テキストファイル(*.txt)", "*.txt"));`
	  では、ファイル選択ダイアログ（`fileChooser`）の拡張選択肢（フィルタ）に、"テキストファイル(`* .txt`)"という表示名で`* .txt`のファイルだけを対象とするルールを追加する処理
		- `fileChooser.getExtensionFilters()`で拡張子フィルタの一覧を取得できる
		- `new FileChooser.ExtensionFilter("テキストファイル(*.txt)", "*.txt")`でフィルタの選択肢（表示ラベルと対象パターン）を作成できる
		- `.add(...)`で作成したフィルタを一覧に追加できる
	- `File file = fileChooser.showSaveDialog(inputContainer.getScene().getWindow());`
	  では、`inputContainer`が属するウィンドウを親として保存ダイアログを表示し、ユーザーが選んだ保存先のファイル情報（`File`）を受け取って変数fileに格納する処理
		- `inputContainer.getScene()で`、`inputContainer`が属する`Scene`を取得できる
		- .`getWindow()`で、`Scene`が属するウィンドウ（`Window`）を取得できる
		- `fileChooser.showSaveDialog(...)`で、保存ダイアログを表示し、選択された`File`を返すことができる
		- `File file = ...;`で、取得した`File`オブジェクトを保持する変数の宣言と代入を行っている
	- if(file != null){}
	  では、変数`file`の中身が空（`null`）でない場合のみ次に進めるようにしている処理
	- `List<String> lines = new ArrayList<>();`
	  では、文字列（`String`）を順番に蓄えるための空の可変長リスト（`Arraylist`）を新しく作成し、インターフェース型`List<String>`の変数`lines`に代入する処理
		- `List<String> lines`
		  では、文字列（`String`）要素を扱うリスト型（`List`）と変数名の宣言を行っている
		- `new ArrayList<>()`
		  では、可変長リストの実装クラス`ArrayList`の新規インスタンスを生成できる
	- `lines.add("---計算結果---");`
	  では、文字列のリスト`lines`の末尾に区切り見出し用の文字列"---計算結果---"を1要素（1行分）として追加する処理
		- `.add(...)`でリストの末尾に要素を追加できる
	- `for(Node node : inputContainer.getChildren()){}`
	  では、`inputContainer`が保持している子ノード（画面上の各要素）を先頭から順番に1つずつ取り出し、`node`という変数に入れて`{...}`の中の処理を繰り返し実行する拡張for文
		- 拡張for文とは、Javaにおいて配列や`List`などのコレクションに含まれる要素を、インデックス番号（`0,1,2...`）を自分で管理せずに先頭から順番に１つずつ取り出して処理するための繰り返し構文のことをいう
		- `inputContainer.getChildren()`
		  では、`inputContainer`内の子ノード一覧（`ObservableList<Node>`）を取得できる
		- `for (Node node : inputContainer.getChildren()) { ... }`
		  は、リストの各要素に対して順番に処理を繰り返す拡張for文の構文
	- `if(node instanceof HBox row && row.getChildren().size() >= 2){}`
	  では、nodeがHBoxであればrowという変数名で扱い、かつそのHBoxの中に子要素が2つ以上入っている時だけ、これ以降の処理に進むという条件チェックを行っている
		- `node instanceof HBox row`は、`node`が`HBox`か判定し、`row`として使えるようにできる
		- `row.getChildren().size() >= 2`で、`row`の中に入っている子要素の数が2個以上か調べることができる
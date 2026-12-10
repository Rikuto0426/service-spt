### `import com.example.service_spt.Seat;`

Seat` クラスを、現在のファイルで使えるように読み込むという意味

### `import org.springframework.stereotype.Repository;`

「Spring Boot において、このクラスが『データベース操作などを担うリポジトリ（Repository）部品である』ことを示す `@Repository` アノテーションを読み込む」という意味

#### `@Repository` を付けると何ができる？

1. **SpringのDI（依存性の注入）管理対象になる**：Springがこのクラスを自動でインスタンス化（Bean登録）し、必要な場所（Serviceクラスなど）に自動で渡せるようになります。
    
2. **データアクセス例外の変換**：DB操作などで発生した例外を、Springの扱いやすい共通のデータアクセス例外に変換する仕組みが有効になります。

### ```import org.springframework.stereotype.Service;```
Spring Bootで「ビジネスロジックを担当するサービスクラス」であることを示すアノテーション（`@Service`）を使うための `import` 文
#### 主な役割
1. **SpringのDIコンテナ（Bean）として自動登録される** クラスに `@Service` を付けると、Spring が起動時にそのクラスを自動的に検出し、管理対象（Bean）として登録します。
    
2. **他のクラスから自動注入（`@Autowired` やコンストラクタ注入）できる** コントローラーなどから自動的にインスタンスを受け取って使えるようになります。
    
3. **役割（ビジネスロジック層）が明確になる** 「ここは画面やHTTPリクエストを扱う `@Controller` ではなく、業務処理・状態更新などを行うサービス層だ」とコードを読む人に伝わりやすくなります。


### ```@RestController```
Spring Bootで REST API のエンドポイント（HTTPリクエストを受け取り、JSONやXMLなどのデータを返すコントローラを作るためのアノテーションです。
- **`@Controller` + `@ResponseBody` の合成アノテーション:** 通常の `@Controller` は主にHTMLビュー名を返しますが、`@RestController` を付けると各メソッドの戻り値がHTTPレスポンスボディに直接書き込まれます。

- **自動シリアライズ（JSON化など）:** `List<Seat>` やオブジェクト、プリミティブ型などを返すと、Jackson などのライブラリによって自動的に JSON 形式へ変換されて返却されます。

### ```@RequestMapping```
Spring Boot で HTTPリクエスト（URLパスやHTTPメソッドなど）と、コントローラのクラス・メソッドを紐づけるアノテーションです。

先ほどの `SeatController` のような `@RestController`（または `@Controller`）と組み合わせて使います。
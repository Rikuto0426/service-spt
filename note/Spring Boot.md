### `import com.example.service_spt.Seat;`

Seat` クラスを、現在のファイルで使えるように読み込むという意味

### `import org.springframework.stereotype.Repository;`

「Spring Boot において、このクラスが『データベース操作などを担うリポジトリ（Repository）部品である』ことを示す `@Repository` アノテーションを読み込む」という意味

#### `@Repository` を付けると何ができる？

1. **SpringのDI（依存性の注入）管理対象になる**：Springがこのクラスを自動でインスタンス化（Bean登録）し、必要な場所（Serviceクラスなど）に自動で渡せるようになります。
    
2. **データアクセス例外の変換**：DB操作などで発生した例外を、Springの扱いやすい共通のデータアクセス例外に変換する仕組みが有効になります。

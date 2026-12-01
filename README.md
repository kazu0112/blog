# blog
# 学習ブログ

Spring Bootの学習で作成したブログアプリです。

## 機能

- 記事の一覧・詳細表示
- 記事の投稿・編集・削除（ログイン必須）
- 入力チェック
- ログイン・ログアウト
- BCryptによるパスワードのハッシュ化

## 使用技術

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- Thymeleaf
- MySQL

## 動かし方

1. MySQLを起動する
2. blogデータベースを作成する
3. application.propertiesのDB接続情報を設定する
4. BlogApplicationを実行する
5. http://localhost:8080/ にアクセスする
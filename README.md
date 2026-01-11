# RPG Dictionary System

RPGゲームのスキル管理システムを実装したJavaプロジェクトです。HashMapを使用してスキル情報やプレイヤーデータを管理する学習用プロジェクトです。

## プロジェクト構成

```
src/
├── com/javaquest/
│   ├── RPGSystem.java          # メインクラス
│   ├── manager/
│   │   └── SkillManager.java   # スキル管理クラス
│   └── model/
│       └── Skill.java          # スキルモデルクラス
└── practice/
    ├── MoneyManager.java       # 所持金管理クラス
    └── SkillLevelManager.java  # スキルレベル管理クラス
```

## 機能

### 1. スキル管理システム (com.javaquest)
- スキルの登録・検索・表示
- スキル情報（名前、威力、MPコスト）の管理

### 2. 所持金管理 (practice.MoneyManager)
- プレイヤーの所持金管理
- 全プレイヤーの所持金表示

### 3. スキルレベル管理 (practice.SkillLevelManager)
- スキルレベルの管理
- レベルアップ機能のデモンストレーション

## 実行方法

### メインシステムの実行
```bash
java com.javaquest.RPGSystem
```

### 所持金管理システムの実行
```bash
java practice.MoneyManager
```

### スキルレベル管理システムの実行
```bash
java practice.SkillLevelManager
```

## 使用技術

- Java
- HashMap (データ管理)
- Eclipse IDE

## 学習ポイント

- HashMapの基本的な使用方法
- オブジェクト指向プログラミングの実践
- パッケージ構成の理解
- Javadocによるドキュメント作成

## HashMap補足

### 基本操作
- `put(key, value)`: データの追加・更新
- `get(key)`: データの取得
- `containsKey(key)`: キーの存在確認
- `keySet()`: 全キーの取得
- `values()`: 全値の取得

### 特徴
- キーと値のペアでデータを管理
- キーは重複不可、値は重複可能
- 順序は保証されない
- null値の格納が可能
- 高速な検索・挿入・削除（O(1)）

## トラブルシューティング

### コンパイルエラー
**問題**: `パッケージが存在しません` エラー
```
解決方法:
1. srcフォルダがクラスパスに含まれているか確認
2. パッケージ構造が正しいか確認
3. Eclipse: プロジェクトをクリーンしてリビルド
```

**問題**: `シンボルを見つけられません` エラー
```
解決方法:
1. import文が正しいか確認
2. クラス名のスペルミスがないか確認
3. 必要なクラスがコンパイルされているか確認
```

### 実行時エラー
**問題**: `NullPointerException`
```
原因: HashMapから存在しないキーで値を取得
解決方法: containsKey()で事前チェック

// 悪い例
String value = map.get("存在しないキー").toString(); // NPE発生

// 良い例
if (map.containsKey("キー")) {
    String value = map.get("キー").toString();
}
```

**問題**: `ClassNotFoundException`
```
解決方法:
1. クラスパスの設定を確認
2. パッケージ名を含む完全なクラス名で実行
3. binフォルダに.classファイルが生成されているか確認
```

### Eclipse固有の問題
**問題**: 日本語が文字化けする
```
解決方法:
1. プロジェクト右クリック → Properties
2. Resource → Text file encoding
3. UTF-8に設定
```

**問題**: 実行時に「メインクラスが見つかりません」
```
解決方法:
1. Run Configuration を確認
2. Main class に正しいクラス名を設定
3. Project と Main class が一致しているか確認
```
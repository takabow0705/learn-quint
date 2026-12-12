# learn-quint
QuintやMBT,PBTを学習するためのサンドボックス

## 開発環境

Docker、VS Code、Dev Containers 拡張機能を用意し、リポジトリを開いて **Dev Containers: Reopen in Container** を実行する。
Ubuntu 24.04 / Node.js 22 / JDK 21 / Gradle 8.10.2 / Quint 0.34.0 を使用する。Codex CLI はコンテナ作成後にインストールする（利用には別途ログインが必要）。
コンテナ外でも Node.js 22、JDK 21、Gradle 8.10.2、Bash があれば実行可能。

```sh
npm install
npx quint --version
java -version
gradle --version
```

## 動作確認: 01-counter

0〜3 のカウンター。increment は上限未満のときだけ許可し、reset は常に可能とする。

```sh
# 型検査・ランダムシミュレーション
npx quint typecheck examples/01-counter/spec/counter.qnt
npx quint run examples/01-counter/spec/counter.qnt --invariant=bounded --max-samples=100 --max-steps=20

# 有限状態の網羅的モデル検査（TLC）
npx quint verify examples/01-counter/spec/counter.qnt --backend=tlc --invariant=bounded

# Kotlin のユニットテスト・PBT・MBT
# test タスクが事前に Quint の ITF トレースを生成する
gradle -p examples/01-counter/implementation test

# トレースのみ生成
bash scripts/generate-counter-traces.sh
```

モデル検査器の初回実行には追加ダウンロードが必要な場合がある。生成した ITF は Git 管理しない。再現性が必要な反例だけ別途保存する。
初回の npm install が生成する package-lock.json は Git に追加する。Gradle はコンテナと CI でバージョンを固定し、Wrapper は必要に応じて追加する。

## 構成

- examples/01-counter/spec: Quint の形式仕様
- examples/01-counter/implementation: Kotlin の実装、ユニットテスト、PBT、MBT
- scripts: テストトレース生成
- .github/workflows: CI

今後は題材ごとに examples/ 以下へ追加する。理論ノートや手書き演習は Git 管理しない。

## 学習ロードマップ

- [ ] 『ソフトウェア科学基礎』: 状態遷移、並行処理、時相論理、オートマトン
- [ ] Quint: 状態・action・非決定性・不変条件・反例
- [ ] PBT: プロパティ設計、ジェネレーター、shrinking（Kotest）
- [ ] ステートフル PBT / MBT: Kotlin の参照モデルとの比較（jqwik など）
- [ ] Quint MBT: ITF から操作列と期待状態を取得し、実装を検査
- [ ] 銀行口座・在庫・注文管理
- [ ] 並行処理・冪等性・メッセージキュー
- [ ] Transactional Outbox・Saga・分散システム

論理学は野矢茂樹『論理学』で学習済み。Lean は [learn-lean](https://github.com/takabow0705/learn-lean) で並行して学ぶ。最初のカウンター以外の演習は自分で実装する。

## 検証の保証範囲

Quint のシミュレーションはサンプリング、TLC は有限モデルの状態探索、Apalache は通常有界モデル検査。PBT/MBT は実装に対するテストであり、実装全体の数学的証明ではない。

## 参考資料

- [Quint Lessons](https://quint.sh/docs/lessons)
- [Quint CLI](https://quint.sh/docs/quint)
- [Quint Model-based Testing](https://quint.sh/docs/model-based-testing)
- [Kotest](https://kotest.io/)
- [jqwik](https://jqwik.net/docs/current/user-guide.html)
- 『ソフトウェア科学基礎』
- 『実践プロパティベーステスト』

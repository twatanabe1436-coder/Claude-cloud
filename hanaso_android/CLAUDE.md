# Hanaso 英会話 (Android) — 作業メモ

Claude Code で続きの作業をするときに読むメモです。アプリの説明は [README.md](README.md) を見てください。

## ユーザーについて

- 返事は**日本語**で書く。
- 英語を勉強中で、Epop (単語・クイズ) と併用している。Epop の対話モードの画面を参考にしてほしいと言われている。
- UI の文字は必要最低限にする (説明文を増やさない)。
- ふだんは**台本モード** (AI なし・無料) で使っている。
- 新しい版は APK で渡す (GitHub の Release に置き、ダウンロードリンクを伝える)。

## ブランチ

- 作業ブランチは `ccr-bc673e97-p715mz`。main にはマージしていない。続きもこのブランチで行う。
- PR はユーザーに頼まれたときだけ作る。

## 構成

| 場所 | 内容 |
| --- | --- |
| `core/` | Android に依存しない部分 (Kotlin/JVM の composite build)。台本・判定・AI 呼び出し・XP・リーグ・聞き間違いの修正など。`./gradlew -p core test` で手元でテストできる (JDK 17 以上)。 |
| `app/` | Android アプリ (Jetpack Compose)。ビルドには Android SDK が必要。SDK がなければ CI に任せる。 |
| `app/src/androidTest/.../SmokeTest.kt` | エミュレータで画面を操作するテスト。音声認識・読み上げ・リーグは `Fakes.kt` の偽物。**画面の文言を変えたら、ここの文字列も直す。** |
| `firebase/` | オンラインのリーグ用の Firestore ルールと準備手順。 |
| `art/` | イラスト (会話の相手 37 人 × 表情 3 種、場面 37 か所、リーグ) の元になる Python。下の「イラスト」を参照。 |
| `signing/` | 公開用の署名鍵 (`hanaso-release.p12`) と証明書の SHA-256。 |

主なファイル:

- `core/.../ScriptEngine.kt`, `Scripts.kt`: 台本モード。状態を持たず、会話の履歴から毎回いまのお題を求め直す。言い直しは 2 回まで。v0.6.0 で足した B1・B2 の 12 本の台本は `IntermediateScripts.kt`、v0.7.0 で足した科学 (高校の化学・物理) の 8 本は `ScienceScripts.kt`。
  科学の台本では、数字 (0.125 など) は音声認識で表記がぶれるので、キーワードはなるべく単位や用語 (mol*, ohm*, pressure など) にする。20 以下の整数は英単語になるので eighteen のように書ける。
  訳 (ja) には必ずひらがな・カタカナ・漢字を入れる (「15 Ω。」のような記号だけの訳はテストで落ちる)。
  台本のテスト (`ScriptsTest`) は、お手本がそのお題のキーワードを満たすこと・ミッションがすべてお題にあること・B2 以上は背景 (`contextJa`) がほぼすべてのお題にあることなどを確かめる。キーワードは短縮形を展開してから比べる (I'm → i am)。所有格の 's は展開されないので、`coffee*` のように前方一致にする。
- `core/.../Catalog.kt`: シナリオ 36 本 (A1 3・A2 3・B1 14・B2 12・C1 2・C2 2) + フリートーク 6 本と CEFR レベル (A1〜C2)。
  カテゴリ (`Category`) は日常・旅行・交流・仕事・科学。一覧の絞り込みのチップは `Category.entries` から作るので、足せば自動で出る。
- `core/.../Transcript.kt`: 音声認識の聞き間違いの修正。直すのは**いまのお題の語にとても近い語だけ**。文法の違い (語形変化・冠詞・よく使う語) は直さない。自由回答のお題では直さない。
- `core/.../Xp.kt`, `League.kt`: XP と週ごとのリーグ (Firebase の REST API。SDK は使わない)。
- `app/.../ui/talk/TalkSession.kt`, `TalkScreen.kt`: 会話画面。ふだんは「いまのやりとり」だけ表示し、ヘッダーの履歴ボタンで全体を表示する。

## イラスト

- 絵はすべて Claude が描いたオリジナル (外部の素材は使っていない)。フラットな絵柄で、人物は `art/people.py`、場面は `art/scenes.py` に図形として書いてある。
- `python art/build.py` で `app/src/main/res/drawable/art_*.xml` (VectorDrawable) と `ui/art/ArtResources.kt` (対応表) を作り直す。どちらも生成物なので手で直さない。Python 3 だけで動く。
- 確認用に `python art/build.py --preview <DIR>` で SVG の一覧 (場面は 10 か所ずつ `scenes_a.svg`, `scenes_b.svg`, …) を書ける。Windows では Edge のヘッドレス (`msedge --headless --screenshot=out.png --window-size=W,H file:///...svg`) で PNG にして見られる。
- 場面は 720x400 で、背景・人物・前景 (カウンターや机) を重ねる。人物は (230, 96) に 260x260 で置く。重ねるのは `ui/art/Illustrations.kt` の `SceneIllustration` (会話画面・一覧・振り返り) と `PartnerAvatar` (発言の横の顔)。
- 相手の表情は直前の判定で変わる: Great → 笑顔、台本モードの言い直し → 聞き返す顔、ほかはふつう。
- シナリオを足したら、`scenes.py` の `SCENES` に場面と相手を足す。足さなければ、その場面は絵文字のまま表示される。

## CI (`.github/workflows/hanaso-android.yml`)

- push のたびに、ビルド・lint・ユニットテストと、エミュレータ (API 26 と 35) での SmokeTest を行う。
- API 35 の画面のスクショは、ジョブのログに base64 で出る (`=== SHOT screenshots/<名前>.png` 〜 `=== END`)。artifact の `emulator-api35` にも入る。
  ログも artifact も GitHub にログインしないと読めない (ログインしていないと 404)。ユーザーに `https://github.com/twatanabe1436-coder/Claude-cloud/actions/runs/<run id>` の Artifacts からダウンロードしてもらい、チャットに添付してもらう。
  zip にはパスの長いテスト結果も入っていて Windows の `Expand-Archive` は途中で失敗するので、`screenshots/*.png` だけを Python の `zipfile` で新しい空のフォルダに取り出す。
- 一時的な失敗 (エミュレータの起動や依存のダウンロードのタイムアウト) は、失敗したジョブだけ再実行すればよい。

## リリースの手順

1. `app/build.gradle.kts` の `versionCode` (+1) と `versionName`、`SettingsScreen.kt` のバージョン表記 (`Hanaso v0.x.y`)、README のインストールリンク (`hanaso-v0.x.y`) を更新する。
2. push して CI が通るのを確かめる。
3. CI が通ったコミットにタグ `hanaso-v0.x.y` を付けて push する (`git tag -a hanaso-v0.x.y -m "Hanaso v0.x.y" && git push origin hanaso-v0.x.y`)。
   `gh` があればワークフローの手動実行でもよい (`gh workflow run hanaso-android.yml --ref ccr-bc673e97-p715mz -f release_version=0.x.y`)。
   ワークフローがリポジトリの既定のブランチにないので、GitHub の画面には「Run workflow」が出ないことがある。
   CI が公開用の鍵で署名し、証明書が `signing/release-cert.sha256` と一致するか確かめてから、Release `hanaso-v0.x.y` を作る。
   公開するとだれでもダウンロードできるので、タグを push する前にユーザーに確かめる。
4. リンクは `https://github.com/twatanabe1436-coder/Claude-cloud/releases/download/hanaso-v0.x.y/hanaso.apk`。
   同じリポジトリに別のアプリ (実技タイマー) があるので、Release は「最新版 (latest)」にしない (CI が `--latest=false` で作る)。

署名鍵のパスワードは GitHub の secret `HANASO_KEYSTORE_PASSWORD` にだけある。**リポジトリには絶対に書かない。** 手元で公開用の APK を作る必要はない (CI が作る)。
v0.3.1 から同じ鍵なので、ユーザーは上書きインストールできる。

## 作業する場所

- ユーザーの Windows PC では `E:\Hanaso` がこのリポジトリのルート。ここには JDK・Android SDK・`gh` がないので、ビルドとテストは CI に任せ、リリースはタグの push で行う。
  CI の結果は公開 API (`https://api.github.com/repos/twatanabe1436-coder/Claude-cloud/actions/runs?branch=<ブランチかタグ>`) で認証なしに読める。
  認証なしの API は 1 時間に 60 回までなので、CI を待つときは 1 分以上の間をあけて問い合わせる。
- ユーザーは**無料のまま**使いたい。有料のサービスやプランを勧めない。

## いまの状況 (2026-12-02)

- **v0.7.0 をリリース済み: 科学のロールプレイを 8 本追加**。カテゴリ「科学」を新設し、高校の化学・物理の内容で、B1 に中和滴定・物質量 (mol) を教える・落下 (重さと落ちる速さ)・電気回路、B2 に化学平衡 (ルシャトリエ)・レモン電池 (酸化還元)・ドップラー効果・山の上の気圧。ユーザーは物理化学系で、まずは高校レベルを希望。
- **v0.6.0 をリリース済み (B1・B2 のロールプレイを 12 本追加)**: B1 に空港のチェックイン・忘れ物・電話予約・ご近所さん・ホームステイ・同僚への頼みごと、B2 に締め切りの延長・後輩へのフィードバック・欠航の振替・カードの不正利用・騒音の相談・映画の感想。どれも台本 (5 問) と、相手と場面のイラストつき。
- **v0.5.0 (イラスト)**: 会話の相手 17 人 (表情 3 種) と場面 17 か所、リーグの表彰台を Claude が描いた。会話画面の上・ホーム・シナリオ一覧と紹介・振り返り・リーグに出る。
- **v0.4.1 (リーグを Firebase に接続)**: Firebase のプロジェクト `hanaso-league` (Spark プラン、ユーザーのアカウント) を `LeagueConfig.kt` に設定した。
  実サーバーで匿名ログイン・トークン更新・自分の分の書き込み・順位の読み込みが通り、ルールで他人の分・余計な項目・上限超えの XP・未ログインの読み込みが拒否されることを確かめた。
  確認に使ったデータは `leagues/test/players/...` にある (本物の週には書いていない)。
- それまでの版: v0.2.0 台本モード、v0.3.0 CEFR レベルとタップで確定する音声入力、v0.3.1 署名鍵の固定、v0.3.3 場面の説明とキーボードを閉じる、v0.3.5 お題をマイクの上に・訳を自動表示、v0.4.0 いまのやりとりだけの表示・聞き間違いの修正・XP とリーグ (サーバー未接続)。

## 残っている作業

1. ユーザーから新しい要望があれば、それに対応する。
2. 実機でリーグに参加したあと、順位が出るかをユーザーに確かめてもらう (エミュレータのテストはリーグを偽物に差し替えている)。

<h1 align="center">Bump用 Morpheパッチ（taniniyaフォーク）</h1>

<p align="center">ImNoammm/Noams-Morphe-Patches の Bump専用フォーク。日本語化・位置偽装・設定行修正。</p>

<p align="center">
  <a href="https://github.com/taniniya/Noams-Morphe-Patches/releases/latest"><img alt="Latest release" src="https://img.shields.io/github/v/release/taniniya/Noams-Morphe-Patches?label=release"></a>
  <img alt="Morphe patches" src="https://img.shields.io/badge/Morphe-patches-3DDC84?logo=android&logoColor=white">
  <a href="LICENSE"><img alt="GPL-3.0" src="https://img.shields.io/badge/license-GPL--3.0-lightgrey"></a>
</p>

## [このリンクを開いてMorpheに追加](https://morphe.software/add-source?github=taniniya/Noams-Morphe-Patches&name=Bump%E7%94%A8%E3%83%91%E3%83%83%E3%83%81)

## 内容

対象は **Bump 2.141.0（arm64、Android 12L以上）** のみです。Bump以外のパッチは削除しました。

- **位置偽装**: 最初からONです。地図上のなりたい場所を長押しすると、そこにいることにできます。本当の位置に戻す操作も地図長押しからできます。
- **設定行**: Bumpの設定に「パッチ設定」行を追加します（詳細な設定の上）。各スイッチはここで切り替えます。行が出ない環境向けに、画面左下にも「⚙ パッチ設定」ボタンを常時表示します。
- **ゴーストモード**: 地図のボタンで、オンライン・入力中・位置更新を友達に見せなくできます。長押しでOFF。
- その他: 見たことを隠す、通話中を隠す、バッテリー残量を偽装、rootなしで地図表示（OpenStreetMap）、プレミアム解放（端末内のみ）、隠し機能、ステッカー、強制アップデートなし、解析・トラッカー無効化など。
- 説明と設定画面は日本語化しています。

## 使い方

1. [morphe.software](https://morphe.software) から Morphe Manager を入れます。
2. 上のリンクを開くか、Morphe Manager のパッチソースに `https://github.com/taniniya/Noams-Morphe-Patches` を追加します。公式ソース（ImNoammm）は消してください。残っていると古い版でパッチされます。
3. Bump 2.141.0 の元のAPKを選び、使いたいパッチを選んでパッチします。すでにパッチ済みのアプリには重ねて当てられません。
4. 署名が変わるため、Playストア版が入っている場合は先にアンインストールが必要です。
5. rootがある場合は Root mount モードでGoogleマップのまま使えます。rootなしではOpenStreetMapになります。

## 注意点

- プレミアム解放は端末内だけです。サーバー側では未加入のままです。
- 位置偽装は友達への表示を変えるものです。利用は自己責任で、Bumpの規約を確認してください。
- バージョンが違うBumpではパッチが失敗することがあります。2.141.0を使ってください。
- 元プロジェクト: https://github.com/ImNoammm/Noams-Morphe-Patches （GPL-3.0）

package io.github.twatanabe1436.hanaso.core

// 台本モードの台本のうち、v0.7.0 で足した科学 (高校の化学・物理) のロールプレイ (書き方は Scripts.kt と同じ)。
// Scripts.all にまとめて入る。数字は音声認識で表記がぶれるので、キーワードにはなるべく単位や用語を使う。

private fun p(en: String, ja: String) = Phrase(en, ja)

internal val scienceScripts: List<Script> = listOf(
    // ---- B1 ----
    Script(
        scenarioId = "titration",
        openerJa = "さあ、今日は滴定の日だね！最初に何をするか覚えてる？",
        steps = listOf(
            ScriptStep(
                taskJa = "ビュレットに水酸化ナトリウム水溶液を入れると言おう",
                mission = "setup",
                keywords = listOf("burette|buret|sodium|hydroxide|base|fill*"),
                answers = listOf(
                    p("First, we fill the burette with sodium hydroxide.", "まずビュレットに水酸化ナトリウム水溶液を入れます。"),
                    p("We need to fill the burette with the base.", "ビュレットに塩基を入れる必要があります。"),
                    p("Let's put the sodium hydroxide in the burette.", "水酸化ナトリウム水溶液をビュレットに入れよう。"),
                ),
                tipJa = "fill A with B で「A を B で満たす」。burette (ビュレット) は最後の -ette を強く読みます。",
                reply = p(
                    "Right. And I'll measure 10 milliliters of the acid with the pipette and put it in the flask. Which indicator should we use?",
                    "そうだね。じゃあ私はピペットで酸を 10 mL はかって、フラスコに入れるね。指示薬は何を使おうか？",
                ),
            ),
            ScriptStep(
                taskJa = "フェノールフタレインを使おうと言おう",
                contextJa = "フェノールフタレインは、酸性では無色、塩基性では赤 (薄いピンク) になります。",
                mission = "setup",
                keywords = listOf("phenol*|indicator"),
                answers = listOf(
                    p("Let's use phenolphthalein.", "フェノールフタレインを使おう。"),
                    p("Phenolphthalein should work, because it turns pink in a base.", "フェノールフタレインがいいと思う。塩基性でピンクになるから。"),
                    p("How about phenolphthalein?", "フェノールフタレインはどう？"),
                ),
                tipJa = "phenolphthalein は「フィーノルサリーン」のように読みます。ph は f の音です。",
                reply = p(
                    "Good choice. Okay, I'm adding the base drop by drop now. Tell me when you see a change.",
                    "いいね。じゃあ塩基を一滴ずつ入れていくよ。変化が見えたら教えてね。",
                ),
            ),
            ScriptStep(
                taskJa = "ストップ！薄いピンク色になって消えなくなったと伝えよう",
                contextJa = "フラスコを振っても、薄いピンク色が消えなくなりました。",
                mission = "observe",
                keywords = listOf("pink|color|colour"),
                answers = listOf(
                    p("Stop! It's turned light pink, and the color isn't going away.", "ストップ！薄いピンク色になって、色が消えないよ。"),
                    p("Stop, it's pink now.", "ストップ、ピンクになった。"),
                    p("The solution has turned pale pink.", "溶液が薄いピンク色になりました。"),
                ),
                tipJa = "turn + 色 で「〜色に変わる」。isn't going away は「消えない」。",
                reply = p(
                    "Nice timing! The burette reads 12.5 milliliters. So, what's the concentration of the acid?",
                    "ナイスタイミング！ビュレットの目盛りは 12.5 mL だよ。じゃあ、酸の濃度はいくつになる？",
                ),
            ),
            ScriptStep(
                taskJa = "濃度は 0.125 mol/L だと答えよう",
                contextJa = "塩酸と水酸化ナトリウムは 1 対 1 で反応します。0.1 × 12.5 ÷ 10 = 0.125 です。",
                mission = "calculate",
                keywords = listOf("mol*|concentration"),
                answers = listOf(
                    p("It's 0.125 moles per liter.", "0.125 mol/L です。"),
                    p("The concentration is 0.125 molar.", "濃度は 0.125 mol/L です。"),
                    p("0.1 times 12.5 divided by 10, so it's 0.125 mol per liter.", "0.1 × 12.5 ÷ 10 で、0.125 mol/L です。"),
                ),
                tipJa = "小数は zero point one two five と 1 けたずつ読みます。mol/L は moles per liter または molar と言います。",
                reply = p(
                    "That matches my calculation. But one trial isn't enough. Let's do it two more times. Can you clean the burette and fill it again?",
                    "私の計算と同じだ。でも 1 回だけじゃ足りないね。あと 2 回やろう。ビュレットを洗って入れ直してくれる？",
                ),
            ),
            ScriptStep(
                taskJa = "いいよと答えて、水酸化ナトリウム水溶液ですすいでから入れると言おう",
                contextJa = "ビュレットは水で洗ったあと、これから入れる溶液で 2〜3 回すすぎます (共洗い)。",
                keywords = listOf("rinse|wash|clean*|sure|okay|ok|course"),
                answers = listOf(
                    p("Sure. I'll rinse it with the sodium hydroxide first.", "いいよ。先に水酸化ナトリウム水溶液ですすぐね。"),
                    p("Okay, I'll rinse it and fill it again.", "わかった、すすいでから入れ直すね。"),
                    p("No problem. I'll clean it right away.", "大丈夫。すぐに洗うね。"),
                ),
                tipJa = "rinse は「すすぐ」。共洗いは rinse it with the solution と言います。",
                reply = p(
                    "Perfect. You really know your lab techniques. After three trials, we'll take the average and write the report.",
                    "完璧。実験の手順をよくわかってるね。3 回やったら平均をとって、レポートを書こう。",
                ),
            ),
        ),
    ),
    Script(
        scenarioId = "mole",
        openerJa = "こんにちは！手伝ってくれてありがとう。正直、mol がまったくわからないの。そもそも mol って何？",
        steps = listOf(
            ScriptStep(
                taskJa = "mol は 1 ダースのような数のまとまりだと説明しよう",
                mission = "define",
                keywords = listOf("number|dozen|group|amount|count*|particle*"),
                answers = listOf(
                    p("A mole is just a number, like a dozen.", "mol は、ダースのような数のまとまりだよ。"),
                    p("It's a way to count particles, like a dozen eggs.", "粒子の数え方だよ。卵 1 ダースみたいなもの。"),
                    p("One mole means a fixed number of particles.", "1 mol は、決まった数の粒子のことだよ。"),
                ),
                tipJa = "a dozen は 12 個のまとまり。身近なたとえを使うと、説明がわかりやすくなります。",
                reply = p("Like a dozen? So how many are in one mole?", "ダースみたいなもの？じゃあ、1 mol には何個入ってるの？"),
            ),
            ScriptStep(
                taskJa = "約 6×10²³ 個だと答えよう",
                mission = "define",
                keywords = listOf("six|avogadro*|twenty*"),
                answers = listOf(
                    p("About six times ten to the twenty-third.", "約 6×10²³ 個だよ。"),
                    p("It's about 6 times 10 to the 23rd particles.", "約 6×10²³ 個の粒子だよ。"),
                    p("That's called Avogadro's number. It's about six times ten to the twenty-third.", "アボガドロ数というんだ。約 6×10²³ だよ。"),
                ),
                tipJa = "10²³ は ten to the twenty-third (power) と読みます。",
                reply = p("Whoa, that's a huge number! Okay, so how many grams is one mole of water?", "うわ、すごく大きい数だね！じゃあ、水 1 mol は何グラム？"),
            ),
            ScriptStep(
                taskJa = "18 g だと答えよう",
                contextJa = "水は H₂O。原子量は H = 1、O = 16 です。",
                mission = "example",
                keywords = listOf("eighteen"),
                answers = listOf(
                    p("It's 18 grams. Two hydrogens are 2, and one oxygen is 16.", "18 g だよ。水素 2 個で 2、酸素 1 個で 16。"),
                    p("About 18 grams.", "約 18 g だよ。"),
                    p("One mole of water is 18 grams.", "水 1 mol は 18 g だよ。"),
                ),
                tipJa = "計算の説明は A is 2, and B is 16. のように短く区切ると伝わりやすいです。",
                reply = p(
                    "Two plus sixteen, got it! So if I have 36 grams of water, how many moles is that?",
                    "2 たす 16 ね、わかった！じゃあ、水が 36 g あったら何 mol？",
                ),
            ),
            ScriptStep(
                taskJa = "2 mol だと答えて、36 を 18 で割るだけと言おう",
                mission = "example",
                keywords = listOf("two"),
                answers = listOf(
                    p("That's 2 moles. Just divide 36 by 18.", "2 mol だよ。36 を 18 で割るだけ。"),
                    p("Two moles.", "2 mol だよ。"),
                    p("You divide 36 by 18, so it's 2 moles.", "36 を 18 で割るから、2 mol だよ。"),
                ),
                tipJa = "divide A by B で「A を B で割る」。",
                reply = p(
                    "Two moles! That was easier than I thought. But I always panic on tests. I think I'm just bad at chemistry.",
                    "2 mol！思ったより簡単だった。でもテストになるといつもパニックになっちゃう。私、化学に向いてないのかも。",
                ),
            ),
            ScriptStep(
                taskJa = "励まそう",
                mission = "encourage",
                keywords = listOf("worry|can|good|great|fine|better|practice|smart|well"),
                answers = listOf(
                    p("Don't worry. You just solved it by yourself!", "心配しないで。いま自分の力で解けたじゃない！"),
                    p("You're not bad at chemistry. You're getting better.", "化学に向いてないなんてことないよ。上達してるよ。"),
                    p("You did great today. Just keep practicing.", "今日はよくできたよ。練習を続けよう。"),
                ),
                tipJa = "by yourself は「自分の力で」。できたことを具体的にほめると、励ましが伝わります。",
                reply = p("Thanks, that really helps. Can we try some harder problems next week?", "ありがとう、すごく元気が出た。来週はもっと難しい問題をやってもいい？"),
            ),
        ),
    ),
    Script(
        scenarioId = "freefall",
        openerJa = "ねえ、ちょっと質問！ボウリングの球とテニスボールを同時に落としたら、ボウリングの球が先に落ちるよね？ずっと重いもん！",
        steps = listOf(
            ScriptStep(
                taskJa = "実は同時に着地すると答えよう",
                mission = "answer",
                keywords = listOf("same time|together|same|at once"),
                answers = listOf(
                    p("Actually, they land at the same time.", "実は、同時に着地するんだ。"),
                    p("No, they hit the ground together.", "ううん、一緒に地面に着くよ。"),
                    p("They land at almost the same time.", "ほとんど同時に着地するよ。"),
                ),
                tipJa = "Actually は、相手の思い込みをやさしく訂正するときの前置きです。",
                reply = p(
                    "Really? But the bowling ball is so much heavier. Doesn't gravity pull it harder?",
                    "ほんと？でもボウリングの球のほうがずっと重いよ。重力が強く引っぱるんじゃないの？",
                ),
            ),
            ScriptStep(
                taskJa = "引っぱる力は強いけど、重いぶん動かしにくいので、速くなり方は同じだと説明しよう",
                contextJa = "重力の大きさは質量に比例しますが、加速のしにくさ (慣性) も質量に比例します。",
                mission = "answer",
                keywords = listOf("harder to move|accelerat*|inertia|same rate|same speed|mass"),
                answers = listOf(
                    p("Yes, but heavier things are also harder to move, so they speed up at the same rate.", "そうだけど、重い物は動かしにくくもあるから、同じように速くなるんだ。"),
                    p("Gravity pulls harder, but it also has more mass, so the acceleration is the same.", "重力は強く引くけど、質量も大きいから、加速度は同じなんだ。"),
                    p("It has more inertia, so it accelerates the same way.", "慣性が大きいから、同じように加速するんだ。"),
                ),
                tipJa = "speed up は「速くなる」。acceleration (加速度) より日常的な言い方です。",
                reply = p(
                    "Huh, so they kind of cancel out. But then why does a feather fall so slowly?",
                    "へえ、打ち消し合うってことか。でも、じゃあ羽根はどうしてあんなにゆっくり落ちるの？",
                ),
            ),
            ScriptStep(
                taskJa = "空気抵抗のせいだと答えよう",
                mission = "air",
                keywords = listOf("air|resistance|drag"),
                answers = listOf(
                    p("That's because of air resistance.", "それは空気抵抗のせいだよ。"),
                    p("The air pushes against the feather and slows it down.", "空気が羽根を押し返して、遅くするんだ。"),
                    p("It's the air. The feather is light and wide, so the air holds it back.", "空気のせいだよ。羽根は軽くて広いから、空気に支えられるんだ。"),
                ),
                tipJa = "air resistance は「空気抵抗」。slow down は「速さを落とす」。",
                reply = p(
                    "Oh, the air! So without any air, would a feather and a hammer fall together?",
                    "そっか、空気か！じゃあ空気がなかったら、羽根とハンマーは一緒に落ちるの？",
                ),
            ),
            ScriptStep(
                taskJa = "そう、月で宇宙飛行士が実際にやってみたと教えよう",
                contextJa = "1971 年、アポロ 15 号の宇宙飛行士が月面でハンマーと羽根を同時に落とし、同時に着地しました。",
                mission = "example",
                keywords = listOf("moon|astronaut*|apollo|vacuum|space"),
                answers = listOf(
                    p("Yes! An astronaut actually tried it on the moon, and they landed together.", "そう！宇宙飛行士が月で実際にやってみて、一緒に着地したんだ。"),
                    p("Exactly. There's no air on the moon, so they fall at the same speed.", "そのとおり。月には空気がないから、同じ速さで落ちるんだ。"),
                    p("Yes. In a vacuum, they fall together.", "うん。真空中では一緒に落ちるよ。"),
                ),
                tipJa = "actually tried it で「実際にやってみた」。",
                reply = p(
                    "No way! That's so cool. I'm going to look up the video tonight. One more question. How fast do things fall here on Earth?",
                    "うそ！かっこいい。今夜その動画を探してみる。もうひとつ質問。地球では物はどれくらいの速さで落ちるの？",
                ),
            ),
            ScriptStep(
                taskJa = "1 秒ごとに秒速約 10 m ずつ速くなると答えよう",
                contextJa = "重力加速度は約 9.8 m/s² です。",
                keywords = listOf("meter*|metre*|second*|faster"),
                answers = listOf(
                    p("They get about 10 meters per second faster every second.", "1 秒ごとに、秒速約 10 m ずつ速くなるよ。"),
                    p("Every second, they speed up by about 9.8 meters per second.", "1 秒ごとに、秒速約 9.8 m ずつ速くなるんだ。"),
                    p("The speed goes up by about 10 meters per second each second.", "速さは 1 秒ごとに秒速約 10 m 増えるよ。"),
                ),
                tipJa = "per second は「1 秒あたり」。9.8 は nine point eight と読みます。",
                reply = p(
                    "Wow, that adds up fast! Thanks for explaining. Physics is actually kind of fun!",
                    "わあ、どんどん速くなるんだね！説明してくれてありがとう。物理って意外とおもしろいね！",
                ),
            ),
        ),
    ),
    Script(
        scenarioId = "circuit",
        openerJa = "よし、回路は組めたよ。電圧計と電流計を読んでくれる？",
        steps = listOf(
            ScriptStep(
                taskJa = "電圧は 3 V、電流は 0.2 A だと読み上げよう",
                mission = "measure",
                keywords = listOf("volt*", "amp*"),
                answers = listOf(
                    p("The voltage is 3 volts, and the current is 0.2 amps.", "電圧は 3 V、電流は 0.2 A だよ。"),
                    p("3 volts and 0.2 amps.", "3 V と 0.2 A。"),
                    p("It says 3 volts and 0.2 amperes.", "3 V と 0.2 A を指してるよ。"),
                ),
                tipJa = "A (アンペア) は amps と略して言うことが多いです。0.2 は zero point two (point two) と読みます。",
                reply = p("Got it. So, what's the resistance of this resistor?", "了解。じゃあ、この抵抗の値はいくつ？"),
            ),
            ScriptStep(
                taskJa = "15 Ω だと答えよう",
                contextJa = "オームの法則: 抵抗 = 電圧 ÷ 電流",
                mission = "ohm",
                keywords = listOf("fifteen|ohm*"),
                answers = listOf(
                    p("It's 15 ohms. 3 divided by 0.2 is 15.", "15 Ω だよ。3 ÷ 0.2 は 15。"),
                    p("Using Ohm's law, it's 15 ohms.", "オームの法則から、15 Ω だよ。"),
                    p("Fifteen ohms.", "15 Ω だよ。"),
                ),
                tipJa = "Ω は ohm (オウム) と読みます。A divided by B で「A ÷ B」。",
                reply = p(
                    "Nice. Now let's add a second 15-ohm resistor. Should we connect it in series or in parallel to make the current bigger?",
                    "いいね。じゃあ 15 Ω の抵抗をもうひとつ足そう。電流を大きくしたいなら、直列と並列のどっちでつなぐ？",
                ),
            ),
            ScriptStep(
                taskJa = "並列につなごうと言おう",
                mission = "parallel",
                keywords = listOf("parallel"),
                answers = listOf(
                    p("In parallel. Then the total resistance gets smaller.", "並列だよ。そうすると合成抵抗が小さくなるから。"),
                    p("Let's connect it in parallel.", "並列につなごう。"),
                    p("Parallel, because the current can split into two paths.", "並列。電流が 2 つの道に分かれられるから。"),
                ),
                tipJa = "in series は「直列に」、in parallel は「並列に」。",
                reply = p(
                    "Okay, it's connected. Whoa, the ammeter jumped to 0.4 amps. Why is it exactly double?",
                    "よし、つないだよ。わっ、電流計が 0.4 A に上がった。どうしてちょうど 2 倍なの？",
                ),
            ),
            ScriptStep(
                taskJa = "合成抵抗が半分の 7.5 Ω になったからだと説明しよう",
                contextJa = "同じ抵抗を 2 つ並列につなぐと、合成抵抗は半分になります。",
                mission = "parallel",
                keywords = listOf("half|halved|two paths"),
                answers = listOf(
                    p("Because the total resistance is cut in half, to 7.5 ohms.", "合成抵抗が半分の 7.5 Ω になったからだよ。"),
                    p("The total resistance is half, so the current doubles.", "合成抵抗が半分だから、電流が 2 倍になるんだ。"),
                    p("The current has two paths now, so the resistance is halved.", "電流の通り道が 2 つになったから、抵抗が半分になったんだ。"),
                ),
                tipJa = "cut in half / halved は「半分になる」、double は「2 倍になる」。",
                reply = p("That makes sense. Is that why the lights in a house are wired in parallel?", "なるほど。だから家の電灯は並列につながってるの？"),
            ),
            ScriptStep(
                taskJa = "そう、ひとつ消えてもほかはついたままだからと答えよう",
                keywords = listOf("other*|still|stay*|each|own"),
                answers = listOf(
                    p("Right. If one light goes out, the others stay on.", "そう。ひとつ消えても、ほかはついたままなんだ。"),
                    p("Yes, so each light can work on its own.", "うん、だから電灯がそれぞれ独立して使えるんだ。"),
                    p("Yes. Each light still gets the full voltage.", "うん。どの電灯にも同じ電圧がかかるんだ。"),
                ),
                tipJa = "go out は「(明かりが) 消える」、stay on は「ついたままでいる」。",
                reply = p("Physics in my own house! Let's write all this up in our lab report.", "家の中にも物理があるんだね！今日のこと、全部レポートにまとめよう。"),
            ),
        ),
    ),
    // ---- B2 ----
    Script(
        scenarioId = "equilibrium",
        openerJa = "ねえ、ちょっと助けてくれる？昨日、教授が赤褐色の二酸化窒素の入った試験管を氷水に入れたら、色が薄くなったんだ。どうしてそうなるの？",
        steps = listOf(
            ScriptStep(
                taskJa = "右向きが発熱反応なので、冷やすと平衡が右に移ると説明しよう",
                contextJa = "2NO₂ (赤褐色) ⇄ N₂O₄ (無色)。右向きは発熱反応です。",
                mission = "principle",
                keywords = listOf("exothermic|heat|chatelier*|right|shift*"),
                answers = listOf(
                    p("Because the forward reaction is exothermic, so cooling shifts the equilibrium to the right.", "右向きの反応が発熱反応だから、冷やすと平衡が右に移るんだ。"),
                    p("It's Le Chatelier's principle. When you cool it, the system makes more heat by forming colorless N2O4.", "ルシャトリエの原理だよ。冷やすと、系は無色の N₂O₄ を作って熱を出そうとするんだ。"),
                    p("Cooling favors the exothermic direction, so more colorless gas forms.", "冷やすと発熱の向きが有利になるから、無色の気体が増えるんだ。"),
                ),
                tipJa = "exothermic は「発熱の」、endothermic は「吸熱の」。shift to the right で「右に移動する」。",
                reply = p(
                    "Oh, so the system kind of fights back against the change. Then what happens if we increase the pressure?",
                    "へえ、系が変化に逆らうような感じなんだ。じゃあ、圧力を上げたらどうなる？",
                ),
            ),
            ScriptStep(
                taskJa = "気体の分子が少ない右に移ると答えよう",
                contextJa = "左辺は気体の分子が 2 個、右辺は 1 個です。",
                mission = "predict",
                keywords = listOf("fewer|less|right|smaller|reduce*|decrease*"),
                answers = listOf(
                    p("It shifts to the right, because that side has fewer gas molecules.", "右に移るよ。右のほうが気体の分子が少ないから。"),
                    p("The equilibrium moves toward N2O4 to reduce the number of molecules.", "分子の数を減らすように、平衡が N₂O₄ のほうへ動くんだ。"),
                    p("More N2O4 forms, because it takes up less space.", "N₂O₄ が増えるよ。そのほうが場所をとらないから。"),
                ),
                tipJa = "fewer は数えられる名詞 (molecules) に、less は数えられない名詞 (space) に使います。",
                reply = p("Makes sense. So what if we add a catalyst? Would that shift it too?", "なるほど。じゃあ触媒を加えたら？それでも平衡は動く？"),
            ),
            ScriptStep(
                taskJa = "触媒は平衡を動かさず、早く平衡に達するだけだと答えよう",
                contextJa = "触媒は、正反応も逆反応も同じだけ速くします。",
                mission = "predict",
                keywords = listOf("faster|speed*|rate*|quick*|sooner"),
                answers = listOf(
                    p("No, a catalyst doesn't shift it. It just helps the reaction reach equilibrium faster.", "ううん、触媒では動かないよ。平衡に早く達するのを助けるだけ。"),
                    p("A catalyst speeds up both directions equally, so the position stays the same.", "触媒は両方向を同じだけ速くするから、平衡の位置は変わらないんだ。"),
                    p("No. It only changes how quickly we get there.", "ううん。そこにたどり着く速さが変わるだけだよ。"),
                ),
                tipJa = "reach equilibrium は「平衡に達する」。position of equilibrium (平衡の位置) とも言います。",
                reply = p(
                    "Got it. This is like the Haber process for making ammonia, right? Why do factories use such high pressure?",
                    "わかった。これって、アンモニアを作るハーバー法と同じだよね？工場ではどうしてあんなに高い圧力を使うの？",
                ),
            ),
            ScriptStep(
                taskJa = "高圧だと平衡が右に移り、アンモニアが多くできるからだと説明しよう",
                contextJa = "N₂ + 3H₂ ⇄ 2NH₃。左辺は気体の分子が 4 個、右辺は 2 個です。",
                mission = "apply",
                keywords = listOf("ammonia|yield|more|right|fewer"),
                answers = listOf(
                    p("Because high pressure shifts the equilibrium toward ammonia, which has fewer molecules.", "高圧だと、分子の少ないアンモニアのほうへ平衡が移るからだよ。"),
                    p("High pressure gives a higher yield of ammonia.", "高圧だとアンモニアの収率が上がるんだ。"),
                    p("There are fewer molecules on the right, so high pressure makes more ammonia.", "右辺は分子が少ないから、高圧ならアンモニアが多くできるんだ。"),
                ),
                tipJa = "yield は「収率 (できる量)」。higher yield で「収率が高い」。",
                reply = p(
                    "Right. But here's what confuses me. The reaction is exothermic, yet they run it at around 450 degrees. Isn't a low temperature better?",
                    "そうだね。でもここがわからないんだ。発熱反応なのに、450 ℃ くらいで反応させてるでしょ。低い温度のほうがいいんじゃないの？",
                ),
            ),
            ScriptStep(
                taskJa = "低温では反応が遅すぎるので、収率と速さの折り合いをつけていると答えよう",
                contextJa = "温度が低いほどアンモニアは多くできますが、反応がとても遅くなります。",
                mission = "apply",
                keywords = listOf("slow*|fast*|speed*|rate*|compromise|balance"),
                answers = listOf(
                    p("At low temperatures, the reaction is too slow, so it's a compromise between yield and speed.", "低温だと反応が遅すぎるから、収率と速さの折り合いなんだ。"),
                    p("It's a balance. A lower temperature gives more ammonia, but it takes too long.", "バランスだよ。低温ならアンモニアは多くできるけど、時間がかかりすぎるんだ。"),
                    p("They need a reasonable rate, so they accept a slightly lower yield.", "ほどよい反応の速さが必要だから、収率が少し下がるのは受け入れてるんだ。"),
                ),
                tipJa = "compromise は「妥協、折り合い」。a trade-off between A and B とも言えます。",
                reply = p(
                    "A compromise between yield and speed. That's a great way to put it. I think I finally get it. Thanks!",
                    "収率と速さの折り合いか。うまい言い方だね。やっとわかった気がする。ありがとう！",
                ),
            ),
        ),
    ),
    Script(
        scenarioId = "battery",
        openerJa = "わあ、このレモンで LED が本当に光ってるの？レモンがどうやって電気を作るんだい？",
        steps = listOf(
            ScriptStep(
                taskJa = "亜鉛が電子を出し、電子が導線を通って銅へ流れると説明しよう",
                contextJa = "亜鉛は銅よりイオンになりやすい金属です。",
                mission = "mechanism",
                keywords = listOf("electron*|zinc"),
                answers = listOf(
                    p("The zinc gives up electrons, and they flow through the wire to the copper.", "亜鉛が電子を出して、電子が導線を通って銅へ流れるんです。"),
                    p("Zinc loses electrons more easily than copper, so the electrons move through the wire.", "亜鉛は銅より電子を失いやすいので、電子が導線を移動するんです。"),
                    p("Electrons flow from the zinc to the copper.", "電子が亜鉛から銅へ流れるんです。"),
                ),
                tipJa = "give up は「手放す」。flow through the wire で「導線を流れる」。",
                reply = p(
                    "So the lemon itself isn't really the power source? Then what does the lemon juice do?",
                    "じゃあ、レモンそのものが電源ってわけじゃないんだね？だったら、レモン汁は何をしてるの？",
                ),
            ),
            ScriptStep(
                taskJa = "果汁は電解質で、イオンが動けるようにしていると答えよう",
                contextJa = "レモン汁は酸性で、イオンを含んでいます。",
                mission = "mechanism",
                keywords = listOf("electrolyte*|ion*|acid*|conduct*"),
                answers = listOf(
                    p("The juice is an electrolyte. It lets ions move between the two metals.", "果汁は電解質なんです。2 つの金属のあいだでイオンが動けるようにしています。"),
                    p("The acid in the juice contains ions, so it completes the circuit.", "果汁の酸にはイオンが含まれていて、それで回路がつながるんです。"),
                    p("It conducts electricity with ions.", "イオンで電気を通すんです。"),
                ),
                tipJa = "electrolyte (電解質) は「イレクトロライト」と読みます。complete the circuit で「回路をつなぐ」。",
                reply = p(
                    "Interesting. My son just learned the words oxidation and reduction at school. Which one is happening here?",
                    "おもしろいね。息子がちょうど学校で酸化と還元という言葉を習ったんだ。ここではどっちが起きてるの？",
                ),
            ),
            ScriptStep(
                taskJa = "両方で、亜鉛が酸化され、銅の表面で水素イオンが還元されると説明しよう",
                contextJa = "銅の表面では、水素イオンが電子を受け取って水素になります。",
                mission = "redox",
                keywords = listOf("oxid*", "reduc*"),
                answers = listOf(
                    p("Both. The zinc is oxidized because it loses electrons, and hydrogen ions are reduced at the copper.", "両方です。亜鉛は電子を失うので酸化され、銅のところで水素イオンが還元されます。"),
                    p("Oxidation happens at the zinc, and reduction happens at the copper.", "亜鉛で酸化が、銅で還元が起きています。"),
                    p("Both happen at the same time. Zinc is oxidized, and hydrogen ions are reduced.", "両方が同時に起きています。亜鉛が酸化され、水素イオンが還元されます。"),
                ),
                tipJa = "OIL RIG (Oxidation Is Loss, Reduction Is Gain) は英語圏の定番の覚え方です。",
                reply = p(
                    "Oxidation is loss, reduction is gain. That's easy to remember. So, could I charge my phone with lemons?",
                    "酸化は失う、還元は受け取る、か。覚えやすいね。じゃあ、レモンでスマホを充電できる？",
                ),
            ),
            ScriptStep(
                taskJa = "電圧も電流も小さすぎて、何百個も必要になると答えよう",
                contextJa = "レモン電池 1 個の電圧は約 0.9 V で、電流もごくわずかです。",
                mission = "compare",
                keywords = listOf("small|weak|low|tiny|enough|hundreds|lot*"),
                answers = listOf(
                    p("Not really. One lemon gives less than one volt, and the current is very small.", "あまり現実的ではないですね。レモン 1 個では 1 V もなくて、電流もとても小さいんです。"),
                    p("You'd need hundreds of lemons, because the current is too weak.", "電流が弱すぎるので、レモンが何百個も必要になりますよ。"),
                    p("Probably not. The voltage and current are too low.", "たぶん無理です。電圧も電流も小さすぎます。"),
                ),
                tipJa = "You'd need 〜 は「〜が必要になるでしょう」と、仮定の話をするときの言い方です。",
                reply = p("Hundreds of lemons! Ha! So how is a phone battery different?", "レモンが何百個も！ははは。じゃあ、スマホの電池は何が違うの？"),
            ),
            ScriptStep(
                taskJa = "リチウムイオン電池は、充電すると反応を逆向きに進められると説明しよう",
                contextJa = "スマホの電池はリチウムイオン電池 (二次電池) です。",
                mission = "compare",
                keywords = listOf("recharg*|charg*|reverse*|backward*|lithium"),
                answers = listOf(
                    p("A phone uses a lithium-ion battery. You can reverse the reaction by charging it.", "スマホはリチウムイオン電池を使っています。充電すると反応を逆向きに進められるんです。"),
                    p("It's rechargeable, so the reaction can run backward.", "充電できる電池なので、反応を逆に進められるんです。"),
                    p("When you charge it, the reaction goes in the opposite direction.", "充電すると、反応が反対向きに進むんです。"),
                ),
                tipJa = "rechargeable は「充電できる」。run backward で「逆向きに進む」。",
                reply = p(
                    "That's amazing. I'm going to explain all this to my son tonight. Thank you so much!",
                    "すごいね。今夜、息子に全部説明してみるよ。本当にありがとう！",
                ),
            ),
        ),
    ),
    Script(
        scenarioId = "doppler",
        openerJa = "いまの救急車、聞いた？近づいてくるときはサイレンが高く聞こえて、離れていくと低くなったよね。耳がおかしくなったのかな？",
        steps = listOf(
            ScriptStep(
                taskJa = "ドップラー効果だと言って、近づくと音の波が詰まると説明しよう",
                contextJa = "救急車が近づくと音の波の間隔が詰まり、遠ざかると広がります。",
                mission = "explain",
                keywords = listOf("doppler|wave*|squeez*|compress*|frequenc*|wavelength*"),
                answers = listOf(
                    p("No, it's the Doppler effect. When the ambulance comes closer, the sound waves get squeezed together.", "ううん、ドップラー効果だよ。救急車が近づくと、音の波が詰まるんだ。"),
                    p("It's called the Doppler effect. The waves are compressed in front of the ambulance, so the frequency goes up.", "ドップラー効果っていうんだ。救急車の前では波が詰まるから、振動数が上がるんだよ。"),
                    p("Your ears are fine. It's the Doppler effect.", "耳は大丈夫。ドップラー効果だよ。"),
                ),
                tipJa = "squeeze together は「ぎゅっと詰める」。frequency (振動数) が上がると音は高くなります。",
                reply = p(
                    "So the siren itself doesn't change, only what we hear. What about the driver? Does the driver hear the pitch change too?",
                    "じゃあ、サイレンそのものは変わってなくて、聞こえ方が変わるだけなんだ。運転手はどう？運転手にも音が変わって聞こえるの？",
                ),
            ),
            ScriptStep(
                taskJa = "運転手はサイレンと一緒に動いているので、高さは変わらないと答えよう",
                contextJa = "音源と聞く人の距離が変わらなければ、音の高さは変わりません。",
                mission = "predict",
                keywords = listOf("same|together|change*|distance"),
                answers = listOf(
                    p("No, the driver hears the same pitch, because they're moving together with the siren.", "ううん、運転手には同じ高さに聞こえるよ。サイレンと一緒に動いてるから。"),
                    p("The pitch doesn't change for the driver, since the distance between them stays the same.", "運転手には高さは変わらないよ。サイレンとの距離が変わらないからね。"),
                    p("No. The driver and the siren move together.", "ううん。運転手とサイレンは一緒に動いてるから。"),
                ),
                tipJa = "since は because と同じく理由を表します。stay the same は「変わらないままだ」。",
                reply = p(
                    "Right, that makes sense. What if the ambulance were going faster? Would the change be bigger?",
                    "そうか、なるほど。じゃあ、救急車がもっと速かったら？変化はもっと大きくなる？",
                ),
            ),
            ScriptStep(
                taskJa = "速いほど変化が大きくなると答えよう",
                contextJa = "音の速さは約 340 m/s。救急車の速さがこれに近いほど、音の高さのずれは大きくなります。",
                mission = "predict",
                keywords = listOf("faster|bigger|larger|greater|more"),
                answers = listOf(
                    p("Yes, the faster it moves, the bigger the change in pitch.", "うん、速く動くほど、音の高さの変化は大きくなるよ。"),
                    p("Yes. The shift gets larger as the speed gets closer to the speed of sound.", "うん。音速に近づくほど、ずれが大きくなるんだ。"),
                    p("Definitely. A faster source means a greater change.", "そのとおり。音源が速いほど変化は大きいよ。"),
                ),
                tipJa = "the 比較級, the 比較級 で「〜すればするほど…」。",
                reply = p(
                    "Cool. My music teacher would love this. Is the Doppler effect actually used for anything?",
                    "おもしろい。音楽の先生が喜びそう。ドップラー効果って、実際に何かに使われてるの？",
                ),
            ),
            ScriptStep(
                taskJa = "警察のスピード取り締まりや気象レーダーに使われていると答えよう",
                contextJa = "スピードガンや気象レーダーは、はね返ってきた電波の周波数のずれから速さを求めます。",
                mission = "apply",
                keywords = listOf("speed*|radar|police|weather"),
                answers = listOf(
                    p("Yes, police use it in speed guns to measure how fast cars are going.", "うん、警察がスピードガンで車の速さを測るのに使ってるよ。"),
                    p("Weather radar uses it to see how fast the rain is moving.", "気象レーダーが、雨の動く速さを調べるのに使ってるんだ。"),
                    p("Radar guns use it to catch drivers who are going too fast.", "スピードガンが、スピード違反の車を見つけるのに使ってるよ。"),
                ),
                tipJa = "measure how fast 〜 で「〜がどれくらい速いかを測る」。",
                reply = p(
                    "No way, so the police use physics to give out tickets! Does it work with light too?",
                    "うそ、警察は物理で違反切符を切ってるんだ！光でも同じことが起きるの？",
                ),
            ),
            ScriptStep(
                taskJa = "光でも起き、遠ざかる銀河の光が赤い側にずれていると答えよう",
                contextJa = "遠ざかる星や銀河の光は、波長の長い赤い側にずれます (赤方偏移)。宇宙が膨張している証拠のひとつです。",
                mission = "apply",
                keywords = listOf("red*|galax*|universe|expand*|star*"),
                answers = listOf(
                    p("Yes. Light from galaxies moving away from us is shifted toward red.", "うん。遠ざかる銀河の光は、赤い側にずれてるんだ。"),
                    p("It does. Astronomers call it redshift, and it shows that the universe is expanding.", "起きるよ。天文学者は赤方偏移と呼んでいて、宇宙が膨張している証拠なんだ。"),
                    p("Yes. Stars moving away look a little redder.", "うん。遠ざかる星は少し赤く見えるんだ。"),
                ),
                tipJa = "shift toward red で「赤い側にずれる」。redshift (赤方偏移) は一語で言います。",
                reply = p(
                    "The universe is expanding, and we know it from the same thing as an ambulance siren. That's mind-blowing. Thanks for explaining!",
                    "宇宙が膨張していることを、救急車のサイレンと同じしくみで知ったなんて。びっくりだよ。説明してくれてありがとう！",
                ),
            ),
        ),
    ),
    Script(
        scenarioId = "pressure",
        openerJa = "ねえ、見て、ポテトチップスの袋！風船みたいにパンパンだよ。まだ本格的に登り始めてもいないのに。どうなってるの？",
        steps = listOf(
            ScriptStep(
                taskJa = "外の気圧が低いので、袋の中の空気が膨らんだと説明しよう",
                contextJa = "袋は、気圧の高い地上で閉じられています。",
                mission = "explain",
                keywords = listOf("pressure"),
                answers = listOf(
                    p("The air pressure is lower up here, so the air inside the bag expands.", "ここは気圧が低いから、袋の中の空気が膨らむんだ。"),
                    p("There's less pressure outside, so the gas in the bag pushes the bag out.", "外の気圧が低いから、袋の中の気体が袋を押し広げるんだ。"),
                    p("It's because of the low air pressure.", "気圧が低いせいだよ。"),
                ),
                tipJa = "up here は「(高い) ここでは」。expand は「膨張する」。",
                reply = p(
                    "Oh, so the bag is the same, but the air outside is pushing less. Is that why my ears feel weird too?",
                    "そうか、袋は同じで、外の空気が押す力が弱くなってるんだね。耳が変な感じなのもそのせい？",
                ),
            ),
            ScriptStep(
                taskJa = "そう、耳の中の空気も同じだと答えよう",
                contextJa = "鼓膜の内側には空気があり、外の気圧が変わると押される力に差ができます。",
                mission = "explain",
                keywords = listOf("same|ear*|inside"),
                answers = listOf(
                    p("Yes, the same thing is happening to the air inside your ears.", "うん、耳の中の空気にも同じことが起きてるんだ。"),
                    p("Exactly. There's air inside your ears, so you can feel the pressure change.", "そのとおり。耳の中にも空気があるから、気圧の変化を感じるんだ。"),
                    p("Yes. Try swallowing. It helps your ears adjust.", "うん。つばを飲み込んでみて。耳が慣れるよ。"),
                ),
                tipJa = "the same thing is happening で「同じことが起きている」。swallow は「飲み込む」。",
                reply = p(
                    "Gotcha. By the way, I heard you can't cook noodles properly at the summit. Is that true?",
                    "なるほどね。ところで、山頂ではちゃんと麺がゆでられないって聞いたんだけど、本当？",
                ),
            ),
            ScriptStep(
                taskJa = "頂上では水が約 88 ℃ で沸騰するので、うまくゆでられないと答えよう",
                contextJa = "山頂の気圧は地上の約 3 分の 2 で、水は約 88 ℃ で沸騰します。",
                mission = "boil",
                keywords = listOf("boil*"),
                answers = listOf(
                    p("It's true. Water boils at about 88 degrees at the top, so the noodles don't cook well.", "本当だよ。頂上では水が約 88 ℃ で沸騰するから、麺がうまくゆだらないんだ。"),
                    p("Yes. Because the pressure is low, water boils at a lower temperature.", "うん。気圧が低いから、水が低い温度で沸騰するんだ。"),
                    p("That's right. The boiling point is lower up there.", "そうなんだ。上では沸点が低いんだよ。"),
                ),
                tipJa = "boiling point は「沸点」。Celsius (摂氏) は省いて degrees だけで言うことが多いです。",
                reply = p(
                    "Wait, so the water is boiling, but it's not hot enough? That's so strange. Okay, what happens if I close an empty plastic bottle up here and take it back down?",
                    "待って、沸騰してるのに、熱さが足りないってこと？不思議だなあ。じゃあ、ここで空のペットボトルのふたを閉めて、下まで持って帰ったらどうなる？",
                ),
            ),
            ScriptStep(
                taskJa = "下に戻るとボトルがつぶれると予測しよう",
                contextJa = "ふたを閉めると、中の空気は五合目の低い気圧のままです。",
                mission = "predict",
                keywords = listOf("crush*|squash*|collapse*|dent*|shrink*|smaller|squeez*"),
                answers = listOf(
                    p("It would get crushed, because the air pressure outside is higher down there.", "つぶれるよ。下のほうが外の気圧が高いから。"),
                    p("The bottle would shrink as we go down.", "下りるにつれて、ボトルが縮むよ。"),
                    p("It'll get squeezed by the higher pressure at the bottom.", "ふもとの高い気圧に押しつぶされるよ。"),
                ),
                tipJa = "would は「(もしそうしたら) 〜だろう」と予測を表します。get crushed は「つぶれる」。",
                reply = p(
                    "Let's try it! I'll keep my bottle. Hey, does temperature matter too? It's getting really cold up here.",
                    "やってみよう！ボトルをとっておくね。ねえ、温度も関係あるの？ここ、すごく寒くなってきたよ。",
                ),
            ),
            ScriptStep(
                taskJa = "温度が下がると、気体の体積も小さくなると答えよう",
                contextJa = "圧力が同じなら、気体の体積は絶対温度に比例します (シャルルの法則)。",
                mission = "predict",
                keywords = listOf("smaller|shrink*|less|decrease*|contract*|volume"),
                answers = listOf(
                    p("Yes. When the temperature drops, the gas takes up less space.", "うん。温度が下がると、気体の体積は小さくなるんだ。"),
                    p("Cold air contracts, so the volume gets smaller.", "冷たい空気は縮むから、体積が小さくなるよ。"),
                    p("It does. Gas shrinks when it gets cold.", "関係あるよ。気体は冷えると縮むんだ。"),
                ),
                tipJa = "take up space で「場所をとる」。contract は「縮む」(expand の反対)。",
                reply = p(
                    "Pressure and temperature both matter. I'm learning more physics on this hike than I did in high school!",
                    "圧力も温度も関係あるんだね。高校のときより、この登山のほうが物理を学んでる気がするよ！",
                ),
            ),
        ),
    ),
)

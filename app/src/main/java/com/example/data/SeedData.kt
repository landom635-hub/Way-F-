package com.example.data

import com.example.R
import com.example.ui.theme.CoralContainer
import com.example.ui.theme.CoralFox
import com.example.ui.theme.LavenderLight
import com.example.ui.theme.LavenderStar
import com.example.ui.theme.MintContainer
import com.example.ui.theme.MintTurtle
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkyBlueContainer
import com.example.ui.theme.SunnyYellow
import com.example.ui.theme.SunnyYellowBright

object SeedData {

    val officialPalette: List<PaletteSwatch> = listOf(
        PaletteSwatch("Azul-Céu", "#5FB4F2", ColorHex.sky, "Léo & céus suaves"),
        PaletteSwatch("Amarelo-Sol", "#FFD14D", SunnyYellowBright, "Colete, estrelas e luz"),
        PaletteSwatch("Coral Suave", "#F07A60", CoralFox, "Nina & botões"),
        PaletteSwatch("Verde-Menta", "#4BC79D", MintTurtle, "Tico & cachecol"),
        PaletteSwatch("Violeta Claro", "#B39DF5", LavenderLight, "Magia & noite calma")
    )

    val characters: List<CharacterProfile> = listOf(
        CharacterProfile(
            id = "leo",
            name = "Léo",
            species = "Coelho Azul",
            role = "Curioso e animado",
            summary = "Orelhas longas que abanam com o ritmo da música e despertam a curiosidade dos pequenos em cada cena.",
            accessoryLock = "Colete amarelo de feltro com botão de estrela em madeira (sempre no centro do peito).",
            movementStyle = "Dois saltinhos no compasso, inclina a cabeça para ouvir sons e aponta com alegria.",
            hexPalette = listOf("#7EC4F0", "#FFD14D", "#C89B6E"),
            accentColor = SkyBlue,
            containerColor = SkyBlueContainer,
            imageRes = R.drawable.img_char_leo,
            modelSheetPrompt = "Character turnaround model sheet, 3 views side by side (front view, side profile view, back view) on a clean neutral light gray background #ECEEF1, consistent scale guide line. Small cute 3D tactile felt and clay blue bunny named Leo, long floppy pastel blue ears, wide expressive dark eyes, wearing a sunny yellow felt vest with a single wooden star button on the chest. Matte soft-toy texture, rounded proportions, even studio lighting, no text, no watermark."
        ),
        CharacterProfile(
            id = "nina",
            name = "Nina",
            species = "Raposa Coral",
            role = "Expressiva e inventiva",
            summary = "Adora resolver pequenos impasses apontando pistas visuais e chamando as crianças para cantar junto.",
            accessoryLock = "Cachecol tricotado listrado em verde-menta e creme com pontas curtas.",
            movementStyle = "Gira abrindo os braços no refrão, bate palmas leves e balança a cauda fofa.",
            hexPalette = listOf("#F07A60", "#8ED8BE", "#FFF1E6"),
            accentColor = CoralFox,
            containerColor = CoralContainer,
            imageRes = R.drawable.img_char_nina,
            modelSheetPrompt = "Character turnaround model sheet, 3 views side by side (front view, side profile view, back view) on a clean neutral light gray background #ECEEF1, consistent scale guide line. Cheerful cute 3D tactile felt and clay coral-orange baby fox named Nina, fluffy cream-tipped tail, expressive big eyes, wearing a cozy mint green and cream striped knitted scarf. Matte soft-toy texture, rounded proportions, even studio lighting, no text, no watermark."
        ),
        CharacterProfile(
            id = "tico",
            name = "Tico",
            species = "Tartaruga Verde",
            role = "Calmo e rítmico",
            summary = "Marca o tempo da música com tranquilidade, ideal para momentos de contagem, respiração e pausa.",
            accessoryLock = "Casco em mosaico de blocos de encaixar de madeira fosca (azul, amarelo, coral e menta).",
            movementStyle = "Balança o corpo no compasso 105–118 BPM e dá batidinhas suaves no casco.",
            hexPalette = listOf("#6FB07B", "#5FB4F2", "#FFD14D"),
            accentColor = MintTurtle,
            containerColor = MintContainer,
            imageRes = R.drawable.img_char_tico,
            modelSheetPrompt = "Character turnaround model sheet, 3 views side by side (front view, side profile view, back view) on a clean neutral light gray background #ECEEF1, consistent scale guide line. Gentle cute 3D tactile felt and clay green baby turtle named Tico, warm smile, rounded shell crafted from colorful matte wooden mosaic puzzle blocks in pastel sky blue, sunny yellow, coral and mint. Matte soft-toy texture, even studio lighting, no text, no watermark."
        )
    )

    val episodes: List<Episode> = listOf(
        Episode(
            number = 1,
            title = "A Dança das Cores",
            centralLearning = "Cores primárias e secundárias",
            protagonist = "Trio (Léo, Nina e Tico)",
            settingName = "Vale dos Blocos",
            scenarioKit = ScenarioKit.VALE_DOS_BLOCOS,
            musicalHook = "\"Pula no amarelo, gira no azul, tudo vira festa!\"",
            bpm = 112,
            accentColor = SunnyYellow,
            containerColor = ColorHex.yellowBg,
            clips = listOf(
                ClipPlan(
                    episodeNumber = 1,
                    clipNumber = 1,
                    durationSeconds = 12,
                    flowDurationSeconds = 8,
                    narrativeRole = "Abertura e apresentação",
                    visualHook = "Léo, Nina e Tico entram pulando no Vale dos Blocos; refrão inicial.",
                    cameraDirection = "Tracking frontal suave, recuando levemente para enquadrar os três personagens no centro.",
                    actionSummary = "Léo salta duas vezes no compasso, Nina gira e estende os braços, Tico balança o corpo no tempo. Ao final, arco-íris de espuma surge atrás deles.",
                    beatTimeline = listOf(
                        "0–2 s: Entrada de câmera em tracking frontal suave sobre o Vale dos Blocos.",
                        "2–6 s: Léo dá dois saltos no compasso, Nina gira abrindo os braços, Tico balança no ritmo.",
                        "6–8 s: Arco-íris de espuma acende atrás deles e o plano trava num loop limpo para autoplay."
                    ),
                    seedancePrompt = "3D children's animation, soft tactile toy and felt textures, pastel sky blue, sunny yellow, mint green and coral palette. Three original characters in a sunlit valley of rounded wooden blocks: a small blue bunny wearing a yellow vest, a cheerful coral fox with a mint scarf, and a green turtle with a mosaic block shell. Joyful bounce dance in sync with a gentle xylophone beat, wide expressive eyes, smooth camera pull-back, rainbow mist forming behind them, crisp 4K lighting, no text clutter.",
                    googleFlowPrompt = "3D children's animation, soft tactile clay, felt and matte toy textures, pastel sky blue, sunny yellow, mint green and coral palette. In a sunlit valley of rounded wooden blocks, three cute 3D characters dance in sync: a small blue bunny wearing a yellow vest with a star button, a cheerful coral fox with a mint striped scarf, and a green turtle with a mosaic block shell. Smooth front tracking camera pulling back slightly. At 2s the bunny hops twice, the fox spins with arms out, and the turtle sways; by 6s a soft rainbow mist glows behind them. Clean rounded logo \"Mundo dos Pequeninos\" centered at top, no subtitles, no clutter. Audio: gentle xylophone and marimba beat, soft handclaps, happy kids' chorus singing \"Pula no amarelo, gira no azul!\""
                ),
                ClipPlan(
                    episodeNumber = 1,
                    clipNumber = 2,
                    durationSeconds = 14,
                    flowDurationSeconds = 8,
                    narrativeRole = "Lição 1 (Cores)",
                    visualHook = "Chuva de bolhas pinta o tronco de amarelo e o céu de menta.",
                    cameraDirection = "Plano médio panorâmico acompanhando bolhas translúcidas de sabão fosco.",
                    actionSummary = "Nina aponta para bolhas amarelas e verde-menta que tocam os blocos de madeira e mudam suas cores suavemente.",
                    beatTimeline = listOf(
                        "0–2 s: Bolhas pastel descem devagar sobre o Vale dos Blocos.",
                        "2–6 s: Nina aponta uma bolha amarela que pinta um bloco de sol; Léo aplaude.",
                        "6–8 s: Brilho menta colore o céu pastel com risos suaves."
                    ),
                    seedancePrompt = "3D children's tactile clay and felt animation, pastel palette. In the sunlit valley of rounded wooden blocks, matte soap bubbles float gently down. The coral fox with a mint striped scarf points excitedly as yellow bubbles tint a wooden tree trunk sunny yellow and mint bubbles glow in the pastel sky. The blue bunny in a yellow vest claps happily beside the green turtle with a mosaic shell. Soft diffused lighting, smooth slow pan, no text clutter.",
                    googleFlowPrompt = "3D tactile felt and clay kids animation, pastel sky blue, sunny yellow and mint palette. Starting from the Vale dos Blocos, soft matte bubbles drift down. Coral fox with mint striped scarf points up; a yellow bubble gently paints a rounded wooden block sunny yellow, while mint light washes the sky. Blue bunny in yellow vest claps happily. Audio: bright marimba notes climbing up, gentle bubble pops, clear child vocal naming \"Amarelo! Menta!\"."
                ),
                ClipPlan(
                    episodeNumber = 1,
                    clipNumber = 3,
                    durationSeconds = 12,
                    flowDurationSeconds = 8,
                    narrativeRole = "Lição 2 (Contagem e ritmo)",
                    visualHook = "Tico bate 1-2-3 no casco; crianças repetem o gesto.",
                    cameraDirection = "Close suave inclinado em Tico, com Léo e Nina em segundo plano batendo palmas.",
                    actionSummary = "Tico dá três batidinhas ritmadas nos blocos do casco colorido; cada bloco acende em pastel 1, 2, 3.",
                    beatTimeline = listOf(
                        "0–2 s: Câmera aproxima suavemente do casco em mosaico de Tico.",
                        "2–6 s: Três batidinhas (1-2-3) acendem blocos azul, amarelo e coral no tempo.",
                        "6–8 s: Pausa musical curta com aceno convidando a criança a repetir."
                    ),
                    seedancePrompt = "3D tactile toy animation, soft felt and matte wood textures. Close-up medium shot of a gentle green baby turtle whose shell is made of colorful mosaic wooden blocks. On a steady 112 BPM xylophone beat, the turtle taps 1-2-3 on its shell; sky blue, sunny yellow, and coral blocks glow softly in sequence. In the softly blurred background, the blue bunny in a yellow vest and coral fox with mint scarf clap along. Warm morning light, no subtitles.",
                    googleFlowPrompt = "3D clay and felt children's animation, warm pastel tones. Medium close-up of a cute green turtle with a mosaic wooden-block shell in Vale dos Blocos. It taps softly three times in rhythm; blue, yellow, and coral blocks light up 1-2-3. Behind it, blue bunny in yellow vest and coral fox in mint scarf clap. Audio: gentle wooden block taps, xylophone 1-2-3 melody, soft kids' chorus counting \"Um, dois, três!\"."
                ),
                ClipPlan(
                    episodeNumber = 1,
                    clipNumber = 4,
                    durationSeconds = 14,
                    flowDurationSeconds = 8,
                    narrativeRole = "Fechamento e replay",
                    visualHook = "Abraço em roda, arco-íris acende, loop suave para autoplay.",
                    cameraDirection = "Plano aberto recuando devagar para cima em enquadramento harmonioso.",
                    actionSummary = "Os três dão as mãos em círculo, dão um abraço quentinho e acenam enquanto o arco-íris pastel brilha suave.",
                    beatTimeline = listOf(
                        "0–2 s: Léo, Nina e Tico aproximam-se em roda no caminho colorido.",
                        "2–6 s: Abraço alegre e pulinho sincronizado final.",
                        "6–8 s: Aceno carinhoso com arco-íris brilhando em loop suave."
                    ),
                    seedancePrompt = "3D soft felt and clay children's animation, pastel rainbow glow. In the sunlit wooden block valley, the blue bunny in a yellow vest, coral fox with mint striped scarf, and green turtle with mosaic block shell hold hands in a small circle, share a warm group hug, then wave happily toward the camera. A soft pastel rainbow mist lights the sky behind them for a seamless gentle loop. Crisp warm studio lighting, no text clutter.",
                    googleFlowPrompt = "3D tactile toy animation, pastel colors, gentle loop ending. In the wooden block valley, blue bunny in yellow vest, coral fox with mint striped scarf, and green turtle with mosaic shell hug warmly in a circle, then wave cheerfully to the camera as a soft rainbow glows behind them. Slow subtle pull-back. Audio: uplifting xylophone and marimba finale, soft handclaps, kids' chorus \"Tudo vira festa!\"."
                )
            )
        ),
        buildStandardEpisode(
            number = 2,
            title = "Conta Comigo, Tico!",
            centralLearning = "Contagem de 1 a 5",
            protagonist = "Tico (Tartaruga Verde)",
            settingName = "Lagoa das Pedras",
            kit = ScenarioKit.BOSQUINHO_MAGICO,
            hook = "\"Um, dois, três, quatro, cinco — bate no casco devagarinho!\"",
            bpm = 108,
            accent = MintTurtle,
            container = MintContainer,
            englishSetting = "a peaceful pastel felt pond with five smooth rounded colorful stepping stones",
            englishHook = "counting gently from 1 to 5 on pastel stepping stones and tapping Tico's mosaic shell",
            englishChorus = "Um, dois, três, quatro, cinco!"
        ),
        buildStandardEpisode(
            number = 3,
            title = "O Som dos Bichos",
            centralLearning = "Onomatopeias e animais",
            protagonist = "Nina (Raposa Coral)",
            settingName = "Bosquinho Mágico",
            kit = ScenarioKit.BOSQUINHO_MAGICO,
            hook = "\"Muu, miau, au-au, piu-piu — quem cantou aqui?\"",
            bpm = 114,
            accent = CoralFox,
            container = CoralContainer,
            englishSetting = "a cozy magic felt woodland with rounded wooden trees and peeking toy animal silhouettes",
            englishHook = "listening curiously with cupped hands as friendly wooden toy animals make gentle sounds",
            englishChorus = "Muu, miau, au-au, piu-piu!"
        ),
        buildStandardEpisode(
            number = 4,
            title = "Escovar os Dentinhos",
            centralLearning = "Higiene bucal divertida",
            protagonist = "Léo (Coelho Azul)",
            settingName = "Casinha de Espuma",
            kit = ScenarioKit.CASINHA_QUARTO,
            hook = "\"Cima, baixo, redondinho — dente limpo é mais fofinho!\"",
            bpm = 116,
            accent = SkyBlue,
            container = SkyBlueContainer,
            englishSetting = "a cheerful pastel toy bathroom house filled with soft cotton foam bubbles and a rounded wooden mirror",
            englishHook = "doing playful circular brushing motions with oversized soft pastel toothbrushes and sparkling bubbles",
            englishChorus = "Cima, baixo, redondinho!"
        ),
        buildStandardEpisode(
            number = 5,
            title = "Grande e Pequeno",
            centralLearning = "Noções de tamanho e opostos",
            protagonist = "Léo & Tico",
            settingName = "Praça das Almofadas",
            kit = ScenarioKit.CASINHA_QUARTO,
            hook = "\"Estica bem grande, encolhe pequenininho!\"",
            bpm = 110,
            accent = LavenderStar,
            container = ColorHex.lavenderBg,
            englishSetting = "a soft sunlit plaza of giant fluffy felt cushions and tiny rounded wooden blocks",
            englishHook = "stretching tall next to a giant pastel cushion then crouching small next to a tiny block",
            englishChorus = "Estica grande, encolhe pequenininho!"
        ),
        buildStandardEpisode(
            number = 6,
            title = "As Formas do Parque",
            centralLearning = "Círculo, quadrado e triângulo",
            protagonist = "Nina (Raposa Coral)",
            settingName = "Parque dos Brinquedos",
            kit = ScenarioKit.VALE_DOS_BLOCOS,
            hook = "\"Roda a bola, empilha o bloco, sobe o telhadinho!\"",
            bpm = 115,
            accent = CoralFox,
            container = CoralContainer,
            englishSetting = "a joyful toy playground built from pastel wooden spheres, cubes, and triangle roofs",
            englishHook = "rolling a round ball, stacking a square cube block, and placing a triangle roof on top",
            englishChorus = "Roda a bola, empilha o bloco!"
        ),
        buildStandardEpisode(
            number = 7,
            title = "Frutas do Arco-Íris",
            centralLearning = "Alimentação saudável",
            protagonist = "Trio (Léo, Nina e Tico)",
            settingName = "Pomar de Pano",
            kit = ScenarioKit.BOSQUINHO_MAGICO,
            hook = "\"Doce, fresquinha, de toda cor — dá energia e muito sabor!\"",
            bpm = 113,
            accent = SunnyYellow,
            container = ColorHex.yellowBg,
            englishSetting = "a charming felt orchard with knitted toy fruit baskets holding strawberries, bananas, and green apples",
            englishHook = "picking colorful felt fruits and placing them gently into a sunny rainbow picnic basket",
            englishChorus = "Doce, fresquinha, de toda cor!"
        ),
        buildStandardEpisode(
            number = 8,
            title = "Por Favor e Obrigado",
            centralLearning = "Boas maneiras e empatia",
            protagonist = "Léo & Nina",
            settingName = "Ponte de Madeira",
            kit = ScenarioKit.BOSQUINHO_MAGICO,
            hook = "\"A palavra mágica abre a porta do sorriso!\"",
            bpm = 109,
            accent = SkyBlue,
            container = SkyBlueContainer,
            englishSetting = "a cozy rounded wooden bridge over a pastel mint felt stream with tiny star flowers",
            englishHook = "sharing a shiny wooden star block kindly and bowing politely with big warm smiles",
            englishChorus = "Por favor e obrigado!"
        ),
        buildStandardEpisode(
            number = 9,
            title = "Hora de Guardar",
            centralLearning = "Organização após brincar",
            protagonist = "Tico (Tartaruga Verde)",
            settingName = "Quarto dos Blocos",
            kit = ScenarioKit.CASINHA_QUARTO,
            hook = "\"Cada brinquedo tem sua casinha pra dormir!\"",
            bpm = 111,
            accent = MintTurtle,
            container = MintContainer,
            englishSetting = "a sunlit cozy playroom made of rounded wooden shelves and pastel felt storage bins",
            englishHook = "tidying up soft blocks into matching color bins to a bouncy rhythmic clean-up beat",
            englishChorus = "Cada brinquedo na sua casinha!"
        ),
        buildStandardEpisode(
            number = 10,
            title = "Canção do Boa Noite",
            centralLearning = "Rotina de sono e calma",
            protagonist = "Trio (Léo, Nina e Tico)",
            settingName = "Jardim das Estrelas",
            kit = ScenarioKit.CASINHA_QUARTO,
            hook = "\"Respira fundo, fecha o olhinho — amanhã tem mais carinho.\"",
            bpm = 105,
            accent = LavenderStar,
            container = ColorHex.lavenderBg,
            englishSetting = "a serene pastel twilight garden filled with softly glowing felt stars, a crescent moon cushion, and warm lantern light",
            englishHook = "breathing slowly, yawning softly together, and tucking into cozy pastel clouds under glowing stars",
            englishChorus = "Respira fundo, boa noite!"
        )
    )

    val freeAiTools: List<AiToolGuide> = listOf(
        AiToolGuide(
            id = "google_flow",
            name = "Google Flow (Veo 3.1)",
            freeQuota = "50 créditos por dia (renova diariamente)",
            strength = "~5 clipes de 4–8 s/dia em 720p (Veo 3.1 Lite) com áudio nativo e ótima consistência visual.",
            limitation = "Limite de 720p no plano grátis; pode exibir marca d'água conforme a região.",
            badge = "Recomendado diário",
            renewsCredits = true,
            noWatermark = false,
            isReal3dPipeline = false,
            accentColor = SkyBlue
        ),
        AiToolGuide(
            id = "dreamina",
            name = "Dreamina (Seedance 2.0)",
            freeQuota = "Créditos diários (varia por região; ex.: 120/dia)",
            strength = "App oficial da ByteDance para rodar Seedance 2.0 (Mini, Fast e Pro) grátis — ótimo para dança e ritmo.",
            limitation = "Downloads com marca d'água e restrições para uso comercial no plano grátis.",
            badge = "Melhor ritmo 3D",
            renewsCredits = true,
            noWatermark = false,
            isReal3dPipeline = false,
            accentColor = CoralFox
        ),
        AiToolGuide(
            id = "pika",
            name = "Pika AI",
            freeQuota = "80 créditos por mês",
            strength = "Muito forte em movimento estilizado 3D/cartoon, efeitos sonoros e lip-sync para músicas.",
            limitation = "Poucos créditos mensais; ideal para cenas curtas ou testes de refrão.",
            badge = "Ótimo lip-sync",
            renewsCredits = true,
            noWatermark = false,
            isReal3dPipeline = false,
            accentColor = LavenderStar
        ),
        AiToolGuide(
            id = "hailuo",
            name = "Hailuo AI (MiniMax)",
            freeQuota = "Pacote único de boas-vindas",
            strength = "Ótima física de movimento e animações fluidas de personagens fofos.",
            limitation = "Créditos expiram em 3 dias e vídeos saem com marca d'água.",
            badge = "Física fluida",
            renewsCredits = false,
            noWatermark = false,
            isReal3dPipeline = false,
            accentColor = SunnyYellow
        ),
        AiToolGuide(
            id = "runway",
            name = "Runway (Gen-3)",
            freeQuota = "125 créditos únicos (na criação da conta)",
            strength = "Controle fino de câmera e image-to-video para animar seu model sheet.",
            limitation = "Depósito único (não renova todo mês).",
            badge = "Controle de câmera",
            renewsCredits = false,
            noWatermark = false,
            isReal3dPipeline = false,
            accentColor = SkyBlue
        ),
        AiToolGuide(
            id = "ltx",
            name = "LTX Studio",
            freeQuota = "800 créditos únicos",
            strength = "Permite estruturar storyboard, enquadramentos e transições em linha do tempo.",
            limitation = "Licença apenas para uso pessoal no plano gratuito.",
            badge = "Storyboard completo",
            renewsCredits = false,
            noWatermark = false,
            isReal3dPipeline = false,
            accentColor = CoralFox
        ),
        AiToolGuide(
            id = "meshy",
            name = "Meshy (3D Real)",
            freeQuota = "100 créditos por mês",
            strength = "Transforma texto ou imagem em modelo 3D real (.FBX/.GLB) com rigging automático e animações.",
            limitation = "Uso comercial exige atribuição de crédito (CC BY 4.0).",
            badge = "Modelo 3D real",
            renewsCredits = true,
            noWatermark = true,
            isReal3dPipeline = true,
            accentColor = MintTurtle
        ),
        AiToolGuide(
            id = "blender",
            name = "Blender (Open-Source)",
            freeQuota = "100% gratuito e ilimitado",
            strength = "Importe Léo, Nina e Tico do Meshy, monte o Vale dos Blocos uma vez e renderize MP4 sem marca d'água.",
            limitation = "Curva inicial de aprendizado maior que geradores diretos de vídeo.",
            badge = "Sem marca d'água",
            renewsCredits = true,
            noWatermark = true,
            isReal3dPipeline = true,
            accentColor = MintTurtle
        )
    )

    val blenderPipelineSteps: List<PipelineStep> = listOf(
        PipelineStep(
            stepNumber = 1,
            toolName = "Model Sheet 3 Vistas",
            quota = "Pré-requisito",
            description = "Gere frente, perfil e costas de Léo, Nina e Tico em fundo cinza neutro para manter colete, cachecol e casco idênticos.",
            tip = "Copie o prompt pronto na ficha de cada personagem na aba Início."
        ),
        PipelineStep(
            stepNumber = 2,
            toolName = "Meshy (Plano Grátis)",
            quota = "100 créditos/mês",
            description = "Envie o model sheet para gerar modelos 3D reais (.FBX/.GLB) com rigging automático e biblioteca de animações.",
            tip = "Permite uso comercial com atribuição de crédito (CC BY 4.0)."
        ),
        PipelineStep(
            stepNumber = 3,
            toolName = "Blender (Open-Source)",
            quota = "Ilimitado · Sem marca",
            description = "Monte os 3 kits de cenário (Vale dos Blocos, Bosquinho Mágico e Casinha/Quarto) e renderize em MP4 na resolução que desejar.",
            tip = "Ideal para publicar no YouTube sem marca d'água e escalar toda a temporada."
        )
    )

    val preProductionChecklist: List<PreProdCheck> = listOf(
        PreProdCheck(
            id = "chk_modelsheet",
            title = "Gerar Model Sheet de 3 vistas",
            subtitle = "Frente, perfil e costas de Léo, Nina e Tico em fundo neutro cinza-claro."
        ),
        PreProdCheck(
            id = "chk_kits",
            title = "Travar os 3 kits modulares de cenário",
            subtitle = "Vale dos Blocos, Bosquinho Mágico e Casinha/Quarto para reutilizar luz e adereços."
        ),
        PreProdCheck(
            id = "chk_audio",
            title = "Definir guia musical (105–118 BPM)",
            subtitle = "Xilofone, marimba, palmas suaves e pausas curtas para repetição (2–5 anos)."
        ),
        PreProdCheck(
            id = "chk_logo",
            title = "Logo arredondado seguro para Shorts",
            subtitle = "Apenas \"Mundo dos Pequeninos\" no topo, sem legendas densas nem poluição visual."
        ),
        PreProdCheck(
            id = "chk_continuity",
            title = "Usar último frame como start frame",
            subtitle = "No Google Flow, congele o final do Clipe 01 para iniciar o Clipe 02 sem saltos."
        ),
        PreProdCheck(
            id = "chk_watermark",
            title = "Testar fluxo Meshy + Blender (sem marca)",
            subtitle = "Quando for monetizar no YouTube, migre os 3 personagens para modelos .GLB/.FBX."
        )
    )

    private fun buildStandardEpisode(
        number: Int,
        title: String,
        centralLearning: String,
        protagonist: String,
        settingName: String,
        kit: ScenarioKit,
        hook: String,
        bpm: Int,
        accent: androidx.compose.ui.graphics.Color,
        container: androidx.compose.ui.graphics.Color,
        englishSetting: String,
        englishHook: String,
        englishChorus: String
    ): Episode {
        val stylePrefix = "3D children's animation, soft tactile clay, felt and matte wooden toy textures, pastel sky blue, sunny yellow, mint green, lavender and soft coral palette."
        val castBrief = "Cute original characters: small blue bunny in yellow vest with star button (Leo), cheerful coral fox with mint striped scarf (Nina), gentle green turtle with mosaic block shell (Tico)."
        return Episode(
            number = number,
            title = title,
            centralLearning = centralLearning,
            protagonist = protagonist,
            settingName = settingName,
            scenarioKit = kit,
            musicalHook = hook,
            bpm = bpm,
            accentColor = accent,
            containerColor = container,
            clips = listOf(
                ClipPlan(
                    episodeNumber = number,
                    clipNumber = 1,
                    durationSeconds = 12,
                    flowDurationSeconds = 8,
                    narrativeRole = "Vinheta de abertura",
                    visualHook = "Apresentação de $settingName com gancho visual e refrão.",
                    cameraDirection = "Tracking frontal suave enquadrando $protagonist.",
                    actionSummary = "Entrada saltitante ao som de xilofone e marimba ($bpm BPM) revelando o tema \"$centralLearning\".",
                    beatTimeline = listOf(
                        "0–2 s: Câmera apresenta $settingName com luz quente e textura tátil.",
                        "2–6 s: $protagonist entra dançando no compasso de $bpm BPM.",
                        "6–8 s: Pose alegre e transição limpa para o Clipe 02."
                    ),
                    seedancePrompt = "$stylePrefix $castBrief Focus on $protagonist inside $englishSetting. Smooth front tracking shot introducing the theme, gentle bounce dance synced to $bpm BPM xylophone beat, crisp soft lighting, no text clutter.",
                    googleFlowPrompt = "$stylePrefix Inside $englishSetting, $castBrief Spotlight on $protagonist hopping cheerfully. Smooth front tracking shot. Clean rounded logo \"Mundo dos Pequeninos\" at top, no subtitles. Audio: $bpm BPM gentle xylophone and marimba, soft handclaps, kids' chorus singing \"$englishChorus\"."
                ),
                ClipPlan(
                    episodeNumber = number,
                    clipNumber = 2,
                    durationSeconds = 14,
                    flowDurationSeconds = 8,
                    narrativeRole = "Conceito principal",
                    visualHook = "Repetição simples para fixar: $centralLearning.",
                    cameraDirection = "Plano médio estável com leve aproximação nos objetos educativos.",
                    actionSummary = "Demonstração lúdica e pausada do aprendizado central com gestos bem legíveis em tela pequena.",
                    beatTimeline = listOf(
                        "0–2 s: Continua do último frame do Clipe 01.",
                        "2–6 s: Ação clara ensinando $centralLearning com contraste suave.",
                        "6–8 s: Pausa visual curta para a criança observar e repetir."
                    ),
                    seedancePrompt = "$stylePrefix $castBrief Inside $englishSetting, $englishHook. Medium camera framing for small screens, clear expressive eyes and slow readable educational gestures, warm diffused light, no subtitles.",
                    googleFlowPrompt = "$stylePrefix Inside $englishSetting, $castBrief $englishHook. Medium steady shot with gentle zoom. No subtitles, no clutter. Audio: clear playful Portuguese child voice introducing \"$centralLearning\" over soft marimba chords at $bpm BPM."
                ),
                ClipPlan(
                    episodeNumber = number,
                    clipNumber = 3,
                    durationSeconds = 12,
                    flowDurationSeconds = 8,
                    narrativeRole = "Interação física",
                    visualHook = "Convite para bater palmas, pular ou apontar junto com a música.",
                    cameraDirection = "Enquadramento amplo frontal convidando o público infantil a imitar.",
                    actionSummary = "Movimentos rítmicos repetitivos em sincronia com palmas leves e pausas de resposta.",
                    beatTimeline = listOf(
                        "0–2 s: Personagens olham diretamente para a câmera com sorriso acolhedor.",
                        "2–6 s: Sequência interativa de palmas e passos no ritmo $bpm BPM.",
                        "6–8 s: Reação comemorativa com estrelinhas pastel suaves."
                    ),
                    seedancePrompt = "$stylePrefix $castBrief Inside $englishSetting, characters look warmly toward the camera inviting toddlers to clap, jump, and mimic motions in sync with a playful $bpm BPM beat. Soft felt sparkle particles, bright even lighting, no text clutter.",
                    googleFlowPrompt = "$stylePrefix Inside $englishSetting, $castBrief Characters face camera smiling, leading toddlers in clapping and gentle jumping to a $bpm BPM beat. Audio: cheerful handclaps, marimba rhythm, kids' chorus chanting \"$englishChorus\"."
                ),
                ClipPlan(
                    episodeNumber = number,
                    clipNumber = 4,
                    durationSeconds = 14,
                    flowDurationSeconds = 8,
                    narrativeRole = "Celebração + loop suave",
                    visualHook = "Abraço, sorriso final e encerramento em loop para autoplay.",
                    cameraDirection = "Recuo suave de câmera com composição central equilibrada.",
                    actionSummary = "Léo, Nina e Tico celebram juntos o episódio \"$title\" e acenam em loop suave.",
                    beatTimeline = listOf(
                        "0–2 s: Trio reúne-se no centro de $settingName.",
                        "2–6 s: Abraço fofo e aceno sincronizado para a câmera.",
                        "6–8 s: Luz suave pastel estabiliza o frame final para autoplay."
                    ),
                    seedancePrompt = "$stylePrefix $castBrief Inside $englishSetting, the three friends gather for a warm group hug and wave cheerfully toward the camera for a seamless gentle autoplay loop. Soft glowing pastel atmosphere, warm studio light, no text clutter.",
                    googleFlowPrompt = "$stylePrefix Inside $englishSetting, $castBrief All three share a cozy joyful hug and wave goodbye gently in a clean loopable frame. Slow subtle pull-back. Audio: warm $bpm BPM xylophone resolution and gentle giggles."
                )
            )
        )
    }
}

private object ColorHex {
    val sky = androidx.compose.ui.graphics.Color(0xFF5FB4F2)
    val yellowBg = androidx.compose.ui.graphics.Color(0xFFFFF4CC)
    val lavenderBg = androidx.compose.ui.graphics.Color(0xFFF0EBFF)
}

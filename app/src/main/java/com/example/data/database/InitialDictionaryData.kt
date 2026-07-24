package com.example.data.database

import com.example.data.model.DictionaryEntry

object InitialDictionaryData {
    fun getInitialEntries(): List<DictionaryEntry> = listOf(
        // Greetings & Basic Expressions
        DictionaryEntry(
            korean = "안녕하세요",
            romanization = "Annyeonghaseyo",
            sinhala = "ආයුබෝවන් / සුභ දවසක්",
            pos = "Greeting",
            category = "Greetings",
            level = "Beginner",
            exampleKorean = "안녕하세요! 반갑습니다.",
            exampleRomanization = "Annyeonghaseyo! Bangabseubnida.",
            exampleSinhala = "ආයුබෝවන්! හමුවීම ගැන සතුටුයි."
        ),
        DictionaryEntry(
            korean = "감사합니다",
            romanization = "Gamsahabnida",
            sinhala = "බොහෝම ස්තූතියි",
            pos = "Expression",
            category = "Greetings",
            level = "Beginner",
            exampleKorean = "도와주셔서 감사합니다.",
            exampleRomanization = "Dowajusyeoseo gamsahabnida.",
            exampleSinhala = "උදව් කළාට බොහෝම ස්තූතියි."
        ),
        DictionaryEntry(
            korean = "고맙습니다",
            romanization = "Gomabseubnida",
            sinhala = "ස්තූතියි",
            pos = "Expression",
            category = "Greetings",
            level = "Beginner",
            exampleKorean = "정말 고맙습니다.",
            exampleRomanization = "Jeongmal gomabseubnida.",
            exampleSinhala = "ගොඩක් ස්තූතියි."
        ),
        DictionaryEntry(
            korean = "죄송합니다",
            romanization = "Joesonghabnida",
            sinhala = "කණගාටුයි / සමාවෙන්න",
            pos = "Expression",
            category = "Greetings",
            level = "Beginner",
            exampleKorean = "늦어서 죄송합니다.",
            exampleRomanization = "Neujeoseo joesonghabnida.",
            exampleSinhala = "ප්‍රමාද වූවාට සමාවෙන්න."
        ),
        DictionaryEntry(
            korean = "미안합니다",
            romanization = "Mianhabnida",
            sinhala = "සමාවෙන්න",
            pos = "Expression",
            category = "Greetings",
            level = "Beginner",
            exampleKorean = "실수해서 미안합니다.",
            exampleRomanization = "Silsuhaeseo mianhabnida.",
            exampleSinhala = "වැරදීම ගැන සමාවෙන්න."
        ),
        DictionaryEntry(
            korean = "네",
            romanization = "Ne",
            sinhala = "ඔව්",
            pos = "Particle",
            category = "Greetings",
            level = "Beginner",
            exampleKorean = "네, 알겠습니다.",
            exampleRomanization = "Ne, algeosseubnida.",
            exampleSinhala = "ඔව්, තේරුණා."
        ),
        DictionaryEntry(
            korean = "아니요",
            romanization = "Aniyo",
            sinhala = "නැත / නෑ",
            pos = "Particle",
            category = "Greetings",
            level = "Beginner",
            exampleKorean = "아니요, 괜찮습니다.",
            exampleRomanization = "Aniyo, gwaenchansneuda.",
            exampleSinhala = "නැත, කමක් නෑ."
        ),
        DictionaryEntry(
            korean = "만나서 반갑습니다",
            romanization = "Mannaseo bangabseubnida",
            sinhala = "ඔබව හමුවීම ගැන සතුටුයි",
            pos = "Greeting",
            category = "Greetings",
            level = "Beginner",
            exampleKorean = "처음 뵙겠습니다. 만나서 반갑습니다.",
            exampleRomanization = "Cheoeum boebgesseubnida. Mannaseo bangabseubnida.",
            exampleSinhala = "මුල්වරට හමුවන්නේ. ඔබව හමුවීම ගැන සතුටුයි."
        ),
        DictionaryEntry(
            korean = "안녕히 계세요",
            romanization = "Annyeonghi gyeseyo",
            sinhala = "ගිහින් එන්නම් (රඳී සිටින අයට)",
            pos = "Greeting",
            category = "Greetings",
            level = "Beginner",
            exampleKorean = "선생님, 안녕히 계세요.",
            exampleRomanization = "Seonsaengnim, annyeonghi gyeseyo.",
            exampleSinhala = "ගුරුවරයනි, ගිහින් එන්නම්."
        ),
        DictionaryEntry(
            korean = "안녕히 가세요",
            romanization = "Annyeonghi gaseyo",
            sinhala = "සුභ ගමනක් (නික්ම යන අයට)",
            pos = "Greeting",
            category = "Greetings",
            level = "Beginner",
            exampleKorean = "조심히 가세요! 안녕히 가세요.",
            exampleRomanization = "Josimhi gaseyo! Annyeonghi gaseyo.",
            exampleSinhala = "පරිස්සමින් යන්න! සුභ ගමනක්."
        ),
        DictionaryEntry(
            korean = "괜찮아요",
            romanization = "Gwaenchanayo",
            sinhala = "කමක් නෑ / ප්‍රශ්නයක් නෑ",
            pos = "Expression",
            category = "Greetings",
            level = "Beginner",
            exampleKorean = "몸은 괜찮아요?",
            exampleRomanization = "Momeun gwaenchanayo?",
            exampleSinhala = "ඇඟට සනීපද? කමක් නැද්ද?"
        ),
        DictionaryEntry(
            korean = "도와주세요",
            romanization = "Dowajuseyo",
            sinhala = "අනේ මට උදව් කරන්න",
            pos = "Expression",
            category = "Survival",
            level = "Beginner",
            exampleKorean = "여기 좀 도와주세요!",
            exampleRomanization = "Yeogi jom dowajuseyo!",
            exampleSinhala = "මෙහෙට පොඩ්ඩක් උදව් කරන්න!"
        ),

        // Work & EPS-TOPIK Essentials
        DictionaryEntry(
            korean = "공장",
            romanization = "Gongjang",
            sinhala = "කර්මාන්ත ශාලාව / ෆැක්ටරිය",
            pos = "Noun",
            category = "Work",
            level = "Beginner",
            exampleKorean = "저는 전자 공장에서 일합니다.",
            exampleRomanization = "Jeoneun jeonja gongjang-eseo ilhabnida.",
            exampleSinhala = "මම විද්‍යුත් කර්මාන්ත ශාලාවක වැඩ කරනවා."
        ),
        DictionaryEntry(
            korean = "회사",
            romanization = "Hoesa",
            sinhala = "ආයතනය / සමාගම",
            pos = "Noun",
            category = "Work",
            level = "Beginner",
            exampleKorean = "회사가 몇 시에 끝나요?",
            exampleRomanization = "Hoesaga myeot sie kkeutnayo?",
            exampleSinhala = "ආයතනය කීයටද ඉවර වෙන්නේ?"
        ),
        DictionaryEntry(
            korean = "월급",
            romanization = "Wolgeub",
            sinhala = "මාසික පඩිය / වේතනය",
            pos = "Noun",
            category = "Work",
            level = "Beginner",
            exampleKorean = "내일 월급날입니다.",
            exampleRomanization = "Naeil wolgeubnal-ibnida.",
            exampleSinhala = "හෙට පඩි ලැබෙන දවසයි."
        ),
        DictionaryEntry(
            korean = "기숙사",
            romanization = "Gisuksa",
            sinhala = "නේවාසිකාගාරය / හොස්ටල්",
            pos = "Noun",
            category = "Work",
            level = "Beginner",
            exampleKorean = "기숙사가 깨끗해요.",
            exampleRomanization = "Gisuksaga kkaekkeuthaeyo.",
            exampleSinhala = "නේවාසිකාගාරය පිරිසිදුයි."
        ),
        DictionaryEntry(
            korean = "사장님",
            romanization = "Sajangnim",
            sinhala = "අයිතිකාරයා / බොස් (Boss)",
            pos = "Noun",
            category = "Work",
            level = "Beginner",
            exampleKorean = "사장님, 질문이 있습니다.",
            exampleRomanization = "Sajangnim, jilmun-i isseubnida.",
            exampleSinhala = "බොස්, මට ප්‍රශ්නයක් තියෙනවා."
        ),
        DictionaryEntry(
            korean = "반장님",
            romanization = "Banjangnim",
            sinhala = "සුපර්වයිසර් / නායකයා",
            pos = "Noun",
            category = "Work",
            level = "Beginner",
            exampleKorean = "반장님이 도와주셨어요.",
            exampleRomanization = "Banjangnimi dowajusyeosseoyo.",
            exampleSinhala = "සුපර්වයිසර් මහතා උදව් කළා."
        ),
        DictionaryEntry(
            korean = "안전",
            romanization = "Anjeon",
            sinhala = "ආරක්ෂාව / සුරක්ෂිතතාව",
            pos = "Noun",
            category = "Work",
            level = "Beginner",
            exampleKorean = "공장에서는 안전이 제일 중요합니다.",
            exampleRomanization = "Gongjang-eseoneun anjeon-i jeil jungyohabnida.",
            exampleSinhala = "කර්මාන්ත ශාලාවේදී ආරක්ෂාව ඉතාම වැදගත්."
        ),
        DictionaryEntry(
            korean = "장갑",
            romanization = "Janggab",
            sinhala = "අත්වැසුම් (Gloves)",
            pos = "Noun",
            category = "Work",
            level = "Beginner",
            exampleKorean = "작업할 때 장갑을 끼세요.",
            exampleRomanization = "Jageobhal ttae janggabeul kkiseyo.",
            exampleSinhala = "වැඩ කරද්දී අත්වැසුම් පළඳින්න."
        ),
        DictionaryEntry(
            korean = "잔업",
            romanization = "Janeob",
            sinhala = "අතිකාල වැඩ (OT / Overtime)",
            pos = "Noun",
            category = "Work",
            level = "Intermediate",
            exampleKorean = "오늘 잔업이 있습니까?",
            exampleRomanization = "Oneul janeob-i isseubnikka?",
            exampleSinhala = "අද OT වැඩ තියෙනවාද?"
        ),

        // Places & Travel
        DictionaryEntry(
            korean = "한국",
            romanization = "Hanguk",
            sinhala = "කොරියාව",
            pos = "Noun",
            category = "Travel",
            level = "Beginner",
            exampleKorean = "저는 한국에 가고 싶어요.",
            exampleRomanization = "Jeoneun hangug-e gago sipeoyo.",
            exampleSinhala = "මම කොරියාවට යන්න ආසයි."
        ),
        DictionaryEntry(
            korean = "스리랑카",
            romanization = "Seurirangka",
            sinhala = "ශ්‍රී ලංකාව",
            pos = "Noun",
            category = "Travel",
            level = "Beginner",
            exampleKorean = "저는 스리랑카 사람입니다.",
            exampleRomanization = "Jeoneun seurirangka saram-ibnida.",
            exampleSinhala = "මම ශ්‍රී ලාංකිකයෙක්."
        ),
        DictionaryEntry(
            korean = "공항",
            romanization = "Gonghang",
            sinhala = "ගුවන් තොටුපළ",
            pos = "Noun",
            category = "Travel",
            level = "Beginner",
            exampleKorean = "인천 공항에 도착했습니다.",
            exampleRomanization = "Incheon gonghang-e dochakhaesseubnida.",
            exampleSinhala = "ඉන්චොන් ගුවන්තොටුපළට ළඟා වුණා."
        ),
        DictionaryEntry(
            korean = "병원",
            romanization = "Byeongwon",
            sinhala = "රෝහල",
            pos = "Noun",
            category = "Survival",
            level = "Beginner",
            exampleKorean = "배가 아파서 병원에 갑니다.",
            exampleRomanization = "Baega apaseo byeongwon-e gabnida.",
            exampleSinhala = "බඩ රිදෙන නිසා රෝහලට යනවා."
        ),
        DictionaryEntry(
            korean = "약국",
            romanization = "Yakguk",
            sinhala = "ෆාමසිය / ඖෂධ සැල",
            pos = "Noun",
            category = "Survival",
            level = "Beginner",
            exampleKorean = "약국에서 감기약을 샀어요.",
            exampleRomanization = "Yakguk-eseo gamgiyageul sassaeoyo.",
            exampleSinhala = "ෆාමසියෙන් හෙම්බිරිස්සාවට බෙහෙත් ගත්තා."
        ),
        DictionaryEntry(
            korean = "식당",
            romanization = "Sikdang",
            sinhala = "ආපනශාලාව / රෙස්ටෝරන්ට්",
            pos = "Noun",
            category = "Food",
            level = "Beginner",
            exampleKorean = "근처에 좋은 식당이 있어요.",
            exampleRomanization = "Geuncheo-e joheun sikdang-i isseoyo.",
            exampleSinhala = "ළඟ හොඳ රෙස්ටෝරන්ට් එකක් තියෙනවා."
        ),
        DictionaryEntry(
            korean = "화장실",
            romanization = "Hwajangsil",
            sinhala = "වැසිකිළිය / Restroom",
            pos = "Noun",
            category = "Survival",
            level = "Beginner",
            exampleKorean = "화장실이 어디에 있어요?",
            exampleRomanization = "Hwajangsil-i eodie isseoyo?",
            exampleSinhala = "වැසිකිළිය කොහෙද තියෙන්නේ?"
        ),
        DictionaryEntry(
            korean = "버스",
            romanization = "Beoseu",
            sinhala = "බස් රථය",
            pos = "Noun",
            category = "Travel",
            level = "Beginner",
            exampleKorean = "버스를 타요.",
            exampleRomanization = "Beoseureul tayo.",
            exampleSinhala = "බස් එකේ යනවා."
        ),
        DictionaryEntry(
            korean = "지하철",
            romanization = "Jihacheol",
            sinhala = "විදුලි දුම්රිය (Subway)",
            pos = "Noun",
            category = "Travel",
            level = "Beginner",
            exampleKorean = "지하철역이 빠릅니다.",
            exampleRomanization = "Jihacheol-yeogi ppareubnida.",
            exampleSinhala = "විදුලි දුම්රිය වේගවත්."
        ),
        DictionaryEntry(
            korean = "택시",
            romanization = "Taeksi",
            sinhala = "ටැක්සි රථය",
            pos = "Noun",
            category = "Travel",
            level = "Beginner",
            exampleKorean = "택시를 부르세요.",
            exampleRomanization = "Taeksireul bureuseyo.",
            exampleSinhala = "ටැක්සියක් කතා කරන්න."
        ),

        // Food & Shopping
        DictionaryEntry(
            korean = "물",
            romanization = "Mul",
            sinhala = "වතුර",
            pos = "Noun",
            category = "Food",
            level = "Beginner",
            exampleKorean = "시원한 물 좀 주세요.",
            exampleRomanization = "Siwonhan mul jom juseyo.",
            exampleSinhala = "සිසිල් වතුර ටිකක් දෙන්න."
        ),
        DictionaryEntry(
            korean = "밥",
            romanization = "Bab",
            sinhala = "බත් / කෑම",
            pos = "Noun",
            category = "Food",
            level = "Beginner",
            exampleKorean = "밥 먹었어요?",
            exampleRomanization = "Bab meogeosseoyo?",
            exampleSinhala = "කෑම කෑවාද?"
        ),
        DictionaryEntry(
            korean = "김치",
            romanization = "Gimchi",
            sinhala = "කිම්චි (කොරියානු සාම්ප්‍රදායික කෑමක්)",
            pos = "Noun",
            category = "Food",
            level = "Beginner",
            exampleKorean = "김치가 조금 매워요.",
            exampleRomanization = "Gimchiga jogeum maewoyo.",
            exampleSinhala = "කිම්චි ටිකක් සැරයි."
        ),
        DictionaryEntry(
            korean = "고기",
            romanization = "Gogi",
            sinhala = "මස්",
            pos = "Noun",
            category = "Food",
            level = "Beginner",
            exampleKorean = "저는 불고기를 좋아해요.",
            exampleRomanization = "Jeoneun bulgogireul joahaeyo.",
            exampleSinhala = "මම බුල්ගොගි මස් කෑමට ආසයි."
        ),
        DictionaryEntry(
            korean = "돈",
            romanization = "Don",
            sinhala = "මුදල් / සල්ලි",
            pos = "Noun",
            category = "Daily",
            level = "Beginner",
            exampleKorean = "돈이 얼마 있어요?",
            exampleRomanization = "Don-i eolma isseoyo?",
            exampleSinhala = "සල්ලි කීයක් තියෙනවාද?"
        ),
        DictionaryEntry(
            korean = "가격",
            romanization = "Gagyeok",
            sinhala = "මිල / ගණන",
            pos = "Noun",
            category = "Daily",
            level = "Beginner",
            exampleKorean = "이 옷은 가격이 얼마입니까?",
            exampleRomanization = "I os-eun gagyeok-i eolma-ibnikka?",
            exampleSinhala = "මේ ඇඳුමේ මිල කීයද?"
        ),
        DictionaryEntry(
            korean = "얼마예요?",
            romanization = "Eolmayeyo?",
            sinhala = "මේක කීයද?",
            pos = "Expression",
            category = "Daily",
            level = "Beginner",
            exampleKorean = "이것 모두 얼마예요?",
            exampleRomanization = "Igeot modu eolmayeyo?",
            exampleSinhala = "මේ ඔක්කොම කීයද?"
        ),
        DictionaryEntry(
            korean = "깎아 주세요",
            romanization = "Kkak-a juseyo",
            sinhala = "ගණන් ටිකක් අඩු කරන්න",
            pos = "Expression",
            category = "Daily",
            level = "Beginner",
            exampleKorean = "너무 비싸요. 좀 깎아 주세요.",
            exampleRomanization = "Neomu bissayo. Jom kkak-a juseyo.",
            exampleSinhala = "ගොඩක් ගණන්. ටිකක් අඩු කරන්නකෝ."
        ),

        // Verbs
        DictionaryEntry(
            korean = "가다",
            romanization = "Gada",
            sinhala = "යනවා",
            pos = "Verb",
            category = "TOPIK 1",
            level = "Beginner",
            exampleKorean = "지금 집에 가요.",
            exampleRomanization = "Jigeum jib-e gayo.",
            exampleSinhala = "දැන් ගෙදර යනවා."
        ),
        DictionaryEntry(
            korean = "오다",
            romanization = "Oda",
            sinhala = "එනවා",
            pos = "Verb",
            category = "TOPIK 1",
            level = "Beginner",
            exampleKorean = "친구들이 오고 있어요.",
            exampleRomanization = "Chingudeul-i ogo isseoyo.",
            exampleSinhala = "යහළුවන් එමින් ඉන්නවා."
        ),
        DictionaryEntry(
            korean = "먹다",
            romanization = "Meokda",
            sinhala = "කනවා",
            pos = "Verb",
            category = "TOPIK 1",
            level = "Beginner",
            exampleKorean = "점심을 맛있게 먹었어요.",
            exampleRomanization = "Jeomsim-eul mas-issge meogeosseoyo.",
            exampleSinhala = "දවල්ට රසට කෑවා."
        ),
        DictionaryEntry(
            korean = "마시다",
            romanization = "Masida",
            sinhala = "බොනවා",
            pos = "Verb",
            category = "TOPIK 1",
            level = "Beginner",
            exampleKorean = "커피 한 잔 마셔요.",
            exampleRomanization = "Keopi han jan masyeoyo.",
            exampleSinhala = "කෝපි එකක් බොනවා."
        ),
        DictionaryEntry(
            korean = "자다",
            romanization = "Jada",
            sinhala = "නිදාගන්නවා",
            pos = "Verb",
            category = "TOPIK 1",
            level = "Beginner",
            exampleKorean = "일찍 자야 해요.",
            exampleRomanization = "Iljjeik jaya haeyo.",
            exampleSinhala = "කලින් නිදාගන්න ඕනේ."
        ),
        DictionaryEntry(
            korean = "일하다",
            romanization = "Ilhada",
            sinhala = "වැඩ කරනවා",
            pos = "Verb",
            category = "Work",
            level = "Beginner",
            exampleKorean = "열심히 일하겠습니다.",
            exampleRomanization = "Yeolsimhi ilhagesseubnida.",
            exampleSinhala = "මම මහන්සි වී වැඩ කරන්නම්."
        ),
        DictionaryEntry(
            korean = "공부하다",
            romanization = "Gongbuhada",
            sinhala = "පාඩම් කරනවා / ඉගෙනගන්නවා",
            pos = "Verb",
            category = "TOPIK 1",
            level = "Beginner",
            exampleKorean = "매일 한국어를 공부해요.",
            exampleRomanization = "Maeil hangugeo-reul gongbuhaeyo.",
            exampleSinhala = "හැමදාම කොරියානු භාෂාව ඉගෙනගන්නවා."
        ),
        DictionaryEntry(
            korean = "사다",
            romanization = "Sada",
            sinhala = "මිලදී ගන්නවා",
            pos = "Verb",
            category = "TOPIK 1",
            level = "Beginner",
            exampleKorean = "시장에서 과일을 샀어요.",
            exampleRomanization = "Sijang-eseo gwail-eul sassaeoyo.",
            exampleSinhala = "වෙළඳපොළෙන් පළතුරු ගත්තා."
        ),
        DictionaryEntry(
            korean = "보다",
            romanization = "Boda",
            sinhala = "බලනවා / නරඹනවා",
            pos = "Verb",
            category = "TOPIK 1",
            level = "Beginner",
            exampleKorean = "영화 보는 것을 좋아해요.",
            exampleRomanization = "Yeonghwa boneun geos-eul joahaeyo.",
            exampleSinhala = "චිත්‍රපට බලන්න ආසයි."
        ),
        DictionaryEntry(
            korean = "말하다",
            romanization = "Malhada",
            sinhala = "කතා කරනවා / පවසනවා",
            pos = "Verb",
            category = "TOPIK 1",
            level = "Beginner",
            exampleKorean = "천천히 말해 주세요.",
            exampleRomanization = "Cheoncheonhi malhae juseyo.",
            exampleSinhala = "හෙමින් කතා කරන්නකෝ."
        ),
        DictionaryEntry(
            korean = "듣다",
            romanization = "Deutda",
            sinhala = "අහනවා / සවන්දෙනවා",
            pos = "Verb",
            category = "TOPIK 1",
            level = "Beginner",
            exampleKorean = "음악을 자주 듣습니다.",
            exampleRomanization = "Eum-ag-eul jaju deutseubnida.",
            exampleSinhala = "නිතරම සගීතයට සවන්දෙනවා."
        ),

        // Adjectives
        DictionaryEntry(
            korean = "좋다",
            romanization = "Johda",
            sinhala = "හොඳයි",
            pos = "Adjective",
            category = "TOPIK 1",
            level = "Beginner",
            exampleKorean = "오늘 날씨가 참 좋아요.",
            exampleRomanization = "Oneul nalssiga cham joh-ayo.",
            exampleSinhala = "අද කාලගුණය ගොඩක් හොඳයි."
        ),
        DictionaryEntry(
            korean = "나쁘다",
            romanization = "Nappeuda",
            sinhala = "නරකයි",
            pos = "Adjective",
            category = "TOPIK 1",
            level = "Beginner",
            exampleKorean = "건강에 나쁜 습관입니다.",
            exampleRomanization = "Geongang-e nappeun seubgwan-ibnida.",
            exampleSinhala = "සෞඛ්‍යයට නරක පුරුද්දක්."
        ),
        DictionaryEntry(
            korean = "크다",
            romanization = "Keuda",
            sinhala = "ලොකුයි / විශාලයි",
            pos = "Adjective",
            category = "TOPIK 1",
            level = "Beginner",
            exampleKorean = "방이 넓고 큽니다.",
            exampleRomanization = "Bang-i neolbgo keubnida.",
            exampleSinhala = "කාමරය පළල්, විශාලයි."
        ),
        DictionaryEntry(
            korean = "작다",
            romanization = "Jakda",
            sinhala = "කුඩායි / පොඩියි",
            pos = "Adjective",
            category = "TOPIK 1",
            level = "Beginner",
            exampleKorean = "신발이 조금 작아요.",
            exampleRomanization = "Sinbal-i jogeum jag-ayo.",
            exampleSinhala = "සපත්තු ටිකක් පොඩියි."
        ),
        DictionaryEntry(
            korean = "어렵다",
            romanization = "Eoryeobda",
            sinhala = "අමාරුයි / අපහසුයි",
            pos = "Adjective",
            category = "TOPIK 1",
            level = "Beginner",
            exampleKorean = "시험이 어렵지 않았어요.",
            exampleRomanization = "Siheom-i eoryeobji an-ass-eoyo.",
            exampleSinhala = "විභාගය අමාරු වුණේ නැත."
        ),
        DictionaryEntry(
            korean = "쉬우다",
            romanization = "Swiwuda",
            sinhala = "පහසුයි / ලේසියි",
            pos = "Adjective",
            category = "TOPIK 1",
            level = "Beginner",
            exampleKorean = "이 문제는 쉬워요.",
            exampleRomanization = "I munjeneun swiwoyo.",
            exampleSinhala = "මේ ප්‍රශ්නය ලේසියි."
        ),
        DictionaryEntry(
            korean = "비싸다",
            romanization = "Bissada",
            sinhala = "මිල අධිකයි / ගණන් වැඩියි",
            pos = "Adjective",
            category = "Daily",
            level = "Beginner",
            exampleKorean = "택시비가 너무 비싸요.",
            exampleRomanization = "Taeksibiga neomu bissayo.",
            exampleSinhala = "ටැක්සි ගාස්තුව ගොඩක් වැඩියි."
        ),
        DictionaryEntry(
            korean = "싸다",
            romanization = "Ssada",
            sinhala = "මිල අඩුයි / ලාභයි",
            pos = "Adjective",
            category = "Daily",
            level = "Beginner",
            exampleKorean = "이 가게는 물건이 싸요.",
            exampleRomanization = "I gageneun mulgeon-i ssayo.",
            exampleSinhala = "මේ කඩේ බඩු ගණන් අඩුයි."
        ),
        DictionaryEntry(
            korean = "바쁘다",
            romanization = "Bappeuda",
            sinhala = "කාර්යබහුලයි / වැඩ වැඩියි",
            pos = "Adjective",
            category = "Work",
            level = "Beginner",
            exampleKorean = "요즘 일이 많아서 바쁩니다.",
            exampleRomanization = "Yojeum il-i manhasaeo bappeubnida.",
            exampleSinhala = "මේ දවස්වල වැඩ වැඩි නිසා කාර්යබහුලයි."
        ),
        DictionaryEntry(
            korean = "아프다",
            romanization = "Apeuda",
            sinhala = "රිදෙනවා / අසනීපයි",
            pos = "Adjective",
            category = "Survival",
            level = "Beginner",
            exampleKorean = "머리가 많이 아파요.",
            exampleRomanization = "Meoriga mani apayo.",
            exampleSinhala = "ඔළුව ගොඩක් රිදෙනවා."
        ),

        // Grammar & Connectors
        DictionaryEntry(
            korean = "은 / 는",
            romanization = "Eun / Neun",
            sinhala = "මාතෘකා ප්‍රත්‍යය (Topic Marker)",
            pos = "Grammar",
            category = "Grammar",
            level = "Beginner",
            exampleKorean = "저는 학생입니다.",
            exampleRomanization = "Jeoneun hagsaeng-ibnida.",
            exampleSinhala = "මම නම් ශිෂ්‍යයෙක්."
        ),
        DictionaryEntry(
            korean = "이 / 가",
            romanization = "I / Ga",
            sinhala = "උක්ත ප්‍රත්‍යය (Subject Marker)",
            pos = "Grammar",
            category = "Grammar",
            level = "Beginner",
            exampleKorean = "비가 내립니다.",
            exampleRomanization = "Biga naeribnida.",
            exampleSinhala = "වැස්ස වහිනවා."
        ),
        DictionaryEntry(
            korean = "을 / 를",
            romanization = "Eul / Reul",
            sinhala = "කර්ම ප්‍රත්‍යය (Object Marker)",
            pos = "Grammar",
            category = "Grammar",
            level = "Beginner",
            exampleKorean = "사과를 먹어요.",
            exampleRomanization = "Sagwareul meogeoyo.",
            exampleSinhala = "ඇපල් කනවා."
        ),
        DictionaryEntry(
            korean = "에",
            romanization = "E",
            sinhala = "ස්ථාන/කාල ප්‍රත්‍යය (...ට / ...දී)",
            pos = "Grammar",
            category = "Grammar",
            level = "Beginner",
            exampleKorean = "학교에 갑니다.",
            exampleRomanization = "Hakgyo-e gabnida.",
            exampleSinhala = "පාසලට යනවා."
        ),
        DictionaryEntry(
            korean = "에서",
            romanization = "Eseo",
            sinhala = "ස්ථාන ප්‍රත්‍යය (...සිට / ...හිදී)",
            pos = "Grammar",
            category = "Grammar",
            level = "Beginner",
            exampleKorean = "도서관에서 공부해요.",
            exampleRomanization = "Doseogwan-eseo gongbuhaeyo.",
            exampleSinhala = "පුස්තකාලයේදී පාඩම් කරනවා."
        ),
        DictionaryEntry(
            korean = "그리고",
            romanization = "Geurigo",
            sinhala = "සහ / තවද (And)",
            pos = "Grammar",
            category = "Grammar",
            level = "Beginner",
            exampleKorean = "밥을 먹었어요. 그리고 커피도 마셨어요.",
            exampleRomanization = "Babeul meogeosseoyo. Geurigo keopi-do masyeosseoyo.",
            exampleSinhala = "කෑම කෑවා. සහ කෝපිත් බිව්වා."
        ),
        DictionaryEntry(
            korean = "하지만",
            romanization = "Hajiman",
            sinhala = "නමුත් / එහෙත් (But)",
            pos = "Grammar",
            category = "Grammar",
            level = "Beginner",
            exampleKorean = "어렵습니다. 하지만 재밌습니다.",
            exampleRomanization = "Eoryeobseubnida. Hajiman jaemiss-seubnida.",
            exampleSinhala = "අමාරුයි. නමුත් ආසයි."
        ),

        // Numbers
        DictionaryEntry(
            korean = "하나 / 일",
            romanization = "Hana / Il",
            sinhala = "එක (1)",
            pos = "Number",
            category = "Numbers",
            level = "Beginner",
            exampleKorean = "한 개 주세요.",
            exampleRomanization = "Han gae juseyo.",
            exampleSinhala = "එකක් දෙන්න."
        ),
        DictionaryEntry(
            korean = "둘 / 이",
            romanization = "Dul / I",
            sinhala = "දෙක (2)",
            pos = "Number",
            category = "Numbers",
            level = "Beginner",
            exampleKorean = "두 명 있습니다.",
            exampleRomanization = "Du myeong isseubnida.",
            exampleSinhala = "දෙදෙනෙක් ඉන්නවා."
        ),
        DictionaryEntry(
            korean = "셋 / 삼",
            romanization = "Set / Sam",
            sinhala = "තුන (3)",
            pos = "Number",
            category = "Numbers",
            level = "Beginner",
            exampleKorean = "삼 월에 시작해요.",
            exampleRomanization = "Sam wol-e sijakhaeyo.",
            exampleSinhala = "තුන්වෙනි මාසේ පටන් ගන්නවා."
        ),
        DictionaryEntry(
            korean = "열 / 십",
            romanization = "Yeol / Sib",
            sinhala = "දහය (10)",
            pos = "Number",
            category = "Numbers",
            level = "Beginner",
            exampleKorean = "십 분 기다리세요.",
            exampleRomanization = "Sib bun gidariseyo.",
            exampleSinhala = "මිනිත්තු දහයක් ඉන්න."
        ),
        DictionaryEntry(
            korean = "백",
            romanization = "Baek",
            sinhala = "සියය (100)",
            pos = "Number",
            category = "Numbers",
            level = "Beginner",
            exampleKorean = "백 원입니다.",
            exampleRomanization = "Baek won-ibnida.",
            exampleSinhala = "වොන් සියයයි."
        ),
        DictionaryEntry(
            korean = "천",
            romanization = "Cheon",
            sinhala = "දහස (1000)",
            pos = "Number",
            category = "Numbers",
            level = "Beginner",
            exampleKorean = "천 원입니다.",
            exampleRomanization = "Cheon won-ibnida.",
            exampleSinhala = "වොන් දහසයි."
        )
    )
}

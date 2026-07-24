package com.example.data.model

data class Phrase(
    val id: Int,
    val category: String,
    val korean: String,
    val romanization: String,
    val sinhala: String,
    val contextNote: String = ""
)

object PhrasebookData {
    val categories = listOf("All", "Emergency", "Greetings", "Work & Factory", "Restaurant & Food", "Shopping & Money", "Transport & Directions")

    val phrases = listOf(
        // Emergency & Survival
        Phrase(
            id = 1,
            category = "Emergency",
            korean = "도와주세요!",
            romanization = "Dowajuseyo!",
            sinhala = "අනේ මට උදව් කරන්න!",
            contextNote = "Urgent help request"
        ),
        Phrase(
            id = 2,
            category = "Emergency",
            korean = "배가 너무 아파요.",
            romanization = "Baega neomu apayo.",
            sinhala = "බඩ ගොඩක් රිදෙනවා.",
            contextNote = "At hospital or clinic"
        ),
        Phrase(
            id = 3,
            category = "Emergency",
            korean = "다쳤어요.",
            romanization = "Dachyeosseoyo.",
            sinhala = "තවාල වුණා / ඛාදනය වුණා.",
            contextNote = "Injury report at workplace"
        ),
        Phrase(
            id = 4,
            category = "Emergency",
            korean = "경찰을 불러주세요.",
            romanization = "Gyeongchareul bulleojuseyo.",
            sinhala = "පොලීසියට කතා කරන්න.",
            contextNote = "Police assistance"
        ),

        // Greetings
        Phrase(
            id = 5,
            category = "Greetings",
            korean = "안녕하세요, 처음 뵙겠습니다.",
            romanization = "Annyeonghaseyo, cheoeum boebgesseubnida.",
            sinhala = "ආයුබෝවන්, පළමු වරට හමුවීම.",
            contextNote = "Formal introduction"
        ),
        Phrase(
            id = 6,
            category = "Greetings",
            korean = "오늘 하루도 수고하셨습니다.",
            romanization = "Oneul harudo sugohasyeosseubnida.",
            sinhala = "අද දවසේ මහන්සි වී වැඩ කළාට ස්තූතියි.",
            contextNote = "Said to coworkers after work"
        ),
        Phrase(
            id = 7,
            category = "Greetings",
            korean = "잘 부탁드립니다.",
            romanization = "Jal 부탁deuribnida.",
            sinhala = "කරුණාවෙන් සහයෝගය දෙන්න.",
            contextNote = "When starting new job or meeting team"
        ),

        // Work & Factory
        Phrase(
            id = 8,
            category = "Work & Factory",
            korean = "사장님, 이것은 어떻게 하나요?",
            romanization = "Sajangnim, igeoseun eotteohge hanayo?",
            sinhala = "බොස්, මේක කරන්නේ කොහොමද?",
            contextNote = "Asking instruction at work"
        ),
        Phrase(
            id = 9,
            category = "Work & Factory",
            korean = "기계가 고장 났습니다.",
            romanization = "Gigyega gojang nassseubnida.",
            sinhala = "මැෂින් එක කැඩිලා / ක්‍රියා කරන්නේ නෑ.",
            contextNote = "Reporting broken equipment"
        ),
        Phrase(
            id = 10,
            category = "Work & Factory",
            korean = "오늘 야근 있습니까?",
            romanization = "Oneul yageun isseubnikka?",
            sinhala = "අද රෑ වැඩ (OT) තියෙනවාද?",
            contextNote = "Asking about overtime shift"
        ),
        Phrase(
            id = 11,
            category = "Work & Factory",
            korean = "잠시 휴식 시간입니다.",
            romanization = "Jamsi hyusik sigan-ibnida.",
            sinhala = "පොඩි විවේක වේලාවයි.",
            contextNote = "Tea / Rest break"
        ),

        // Restaurant & Food
        Phrase(
            id = 12,
            category = "Restaurant & Food",
            korean = "메뉴판 좀 보여주세요.",
            romanization = "Meyupan jom boyeojuseyo.",
            sinhala = "කෑම ලැයිස්තුව (Menu) පොඩ්ඩක් පෙන්වන්න.",
            contextNote = "At restaurant"
        ),
        Phrase(
            id = 13,
            category = "Restaurant & Food",
            korean = "돼지고기 안 먹어요.",
            romanization = "Dwaejigogi an meogeoyo.",
            sinhala = "මම ඌරු මස් කන්නේ නෑ.",
            contextNote = "Dietary preference / Halal"
        ),
        Phrase(
            id = 14,
            category = "Restaurant & Food",
            korean = "매우지 않게 해주세요.",
            romanization = "Maeuji anhge haejuseyo.",
            sinhala = "සැර නැතුව සාදා දෙන්න.",
            contextNote = "Asking for non-spicy food"
        ),
        Phrase(
            id = 15,
            category = "Restaurant & Food",
            korean = "잘 먹겠습니다!",
            romanization = "Jal meoggesseubnida!",
            sinhala = "මම රසකර කන්නම්!",
            contextNote = "Before eating meal"
        ),

        // Shopping & Money
        Phrase(
            id = 16,
            category = "Shopping & Money",
            korean = "이거 얼마예요?",
            romanization = "Igeo eolmayeyo?",
            sinhala = "මේක කීයද?",
            contextNote = "Asking price"
        ),
        Phrase(
            id = 17,
            category = "Shopping & Money",
            korean = "카드 돼요?",
            romanization = "Kadeu dwaeyo?",
            sinhala = "කාඩ් පතෙන් ගෙවන්න පුළුවන්ද?",
            contextNote = "Card payment check"
        ),
        Phrase(
            id = 18,
            category = "Shopping & Money",
            korean = "영수증 주세요.",
            romanization = "Yeongsujeung juseyo.",
            sinhala = "ලැබීම් පත (Receipt) දෙන්න.",
            contextNote = "Asking receipt"
        ),

        // Transport & Directions
        Phrase(
            id = 19,
            category = "Transport & Directions",
            korean = "지하철역이 어디예요?",
            romanization = "Jihacheol-yeogi eodiyeyo?",
            sinhala = "විදුලි දුම්රිය ස්ථානය කොහෙද තියෙන්නේ?",
            contextNote = "Finding subway station"
        ),
        Phrase(
            id = 20,
            category = "Transport & Directions",
            korean = "서울역까지 얼마나 걸려요?",
            romanization = "Seoul-yeokkkaji eolmana geollyeoyo?",
            sinhala = "සෝල් ස්ටේෂන් එකට කොච්චර වෙලාවක් යනවාද?",
            contextNote = "Asking travel duration"
        )
    )
}

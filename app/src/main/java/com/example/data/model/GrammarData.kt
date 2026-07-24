package com.example.data.model

object GrammarData {
    val categories = listOf(
        "All",
        "Sentence Order",
        "Particles (නිපාත)",
        "Verb Tenses (කාල)",
        "EPS-TOPIK Key Rules",
        "Honorifics & Politeness"
    )

    val rules: List<GrammarRule> = listOf(
        GrammarRule(
            id = "sov_structure",
            pattern = "Subject + Object + Verb (SOV)",
            romanization = "Ju-eo + Mok-jeok-eo + Seos-ul-eo",
            category = "Sentence Order",
            sinhalaTitle = "මූලික වාක්‍ය රටාව (SOV)",
            englishMeaning = "Korean Sentence Order: Subject + Object + Verb",
            level = "Beginner",
            formationRule = "Subject + Object + Verb",
            formationSinhala = "කර්තෘ + කර්මය + ක්‍රියාව (සිංහල වාක්‍ය රටාවට සමාන වේ)",
            explanation = "Unlike English (SVO), Korean uses Subject-Object-Verb word order, which is identical to Sinhala (SOV). For instance, 'I eat rice' is 'මම බත් කනවා' in Sinhala and '저는 밥을 먹습니다' in Korean.",
            examples = listOf(
                GrammarExample(
                    korean = "저는 밥을 먹습니다.",
                    romanization = "Jeo-neun bab-eul meok-seumb-ni-da.",
                    sinhala = "මම බත් කනවා.",
                    english = "I eat rice."
                ),
                GrammarExample(
                    korean = "민수 씨가 한국어를 공부합니다.",
                    romanization = "Min-su ssi-ga han-guk-eo-reul gong-bu-ham-ni-da.",
                    sinhala = "මින්සු මහතා කොරියානු භාෂාව ඉගෙන ගන්නවා.",
                    english = "Minsu studies Korean."
                )
            )
        ),
        GrammarRule(
            id = "topic_markers",
            pattern = "-은 / -는",
            romanization = "eun / neun",
            category = "Particles (නිපාත)",
            sinhalaTitle = "මාතෘකා නිපාත පදය (නම් / ගැන කියනවා නම්)",
            englishMeaning = "Topic Marker (As for..., Speaking of...)",
            level = "Beginner",
            formationRule = "Consonant ending + 은 / Vowel ending + 는",
            formationSinhala = "ව්‍යංජනයකින් අවසන් වේ නම් 은 / ස්වරයකින් අවසන් වේ නම් 는",
            explanation = "Used to state the main topic of a sentence or emphasize contrast. Similar to 'නම්' or 'ගැන' in Sinhala.",
            examples = listOf(
                GrammarExample(
                    korean = "저는 스리랑카 사람입니다.",
                    romanization = "Jeo-neun seu-ri-rang-ka sa-ram-im-ni-da.",
                    sinhala = "මම (නම්) ශ්‍රී ලාංකිකයෙක් වෙමි.",
                    english = "I am a Sri Lankan."
                ),
                GrammarExample(
                    korean = "이것은 책입니다.",
                    romanization = "I-geos-eun chaek-im-ni-da.",
                    sinhala = "මෙය නම් පොතක් වේ.",
                    english = "This (as for it) is a book."
                )
            )
        ),
        GrammarRule(
            id = "subject_markers",
            pattern = "-이 / -가",
            romanization = "i / ga",
            category = "Particles (නිපාත)",
            sinhalaTitle = "උක්ත/කර්තෘ නිපාත පදය (විශේෂිත කෙනා හෝ දේ)",
            englishMeaning = "Subject Marker (Identifies the primary subject)",
            level = "Beginner",
            formationRule = "Consonant ending + 이 / Vowel ending + 가",
            formationSinhala = "ව්‍යංජනයකින් අවසන් නම් 이 / ස්වරයකින් අවසන් නම් 가",
            explanation = "Attaches to a noun to indicate that it is the subject performing the action or being described.",
            examples = listOf(
                GrammarExample(
                    korean = "비가 옵니다.",
                    romanization = "Bi-ga om-ni-da.",
                    sinhala = "වැස්ස වහිනවා.",
                    english = "It is raining (Rain comes)."
                ),
                GrammarExample(
                    korean = "선생님이 오십니다.",
                    romanization = "Seon-saeng-nim-i o-sib-ni-da.",
                    sinhala = "ගුරුතුමා එනවා.",
                    english = "The teacher is coming."
                )
            )
        ),
        GrammarRule(
            id = "object_markers",
            pattern = "-을 / -를",
            romanization = "eul / reul",
            category = "Particles (නිපාත)",
            sinhalaTitle = "කර්ම නිපාත පදය (...ව / ...එක)",
            englishMeaning = "Object Marker (Indicates direct object)",
            level = "Beginner",
            formationRule = "Consonant ending + 을 / Vowel ending + 를",
            formationSinhala = "ව්‍යංජනයකින් අවසන් නම් 을 / ස්වරයකින් අවසන් නම් 를",
            explanation = "Identifies the direct object of a transitive verb. Similar to adding '-ව' or 'එක' in Sinhala.",
            examples = listOf(
                GrammarExample(
                    korean = "물에 사과를 씻습니다.",
                    romanization = "Mul-e sa-gwa-reul ssiss-seumb-ni-da.",
                    sinhala = "වතුරෙන් ඇපල් ගෙඩිය සෝදනවා.",
                    english = "Washing the apple with water."
                ),
                GrammarExample(
                    korean = "한국어를 공부해요.",
                    romanization = "Han-guk-eo-reul gong-bu-hae-yo.",
                    sinhala = "කොරියානු භාෂාව ඉගෙන ගන්නවා.",
                    english = "Studying Korean language."
                )
            )
        ),
        GrammarRule(
            id = "location_time_particle",
            pattern = "-에",
            romanization = "e",
            category = "Particles (නිපාත)",
            sinhalaTitle = "ස්ථාන/කාල නිපාත පදය (...ට / ...දී / ...වේලාවට)",
            englishMeaning = "Static Location & Time Particle (at, to, in, on)",
            level = "Beginner",
            formationRule = "Noun + 에",
            formationSinhala = "නාම පදය + 에",
            explanation = "Indicates a specific time, destination (with going/coming verbs), or static location where something exists.",
            examples = listOf(
                GrammarExample(
                    korean = "내일 공장에 가요.",
                    romanization = "Nae-il gong-jang-e ga-yo.",
                    sinhala = "හෙට කර්මාන්තශාලාවට යනවා.",
                    english = "I am going to the factory tomorrow."
                ),
                GrammarExample(
                    korean = "8시에 출근해요.",
                    romanization = "Yeo-deol-si-e chul-geun-hae-yo.",
                    sinhala = "8 ට වැඩට යනවා.",
                    english = "I go to work at 8 o'clock."
                )
            )
        ),
        GrammarRule(
            id = "dynamic_location_particle",
            pattern = "-에서",
            romanization = "e-seo",
            category = "Particles (නිපාත)",
            sinhalaTitle = "ක්‍රියාකාරී ස්ථාන නිපාත පදය (...දී / ...ගෙන්)",
            englishMeaning = "Dynamic Location / Origin Particle (at, from)",
            level = "Beginner",
            formationRule = "Place Noun + 에서",
            formationSinhala = "ස්ථාන නාමය + 에서",
            explanation = "Indicates the location where an action takes place, or the starting location/origin ('from').",
            examples = listOf(
                GrammarExample(
                    korean = "식당에서 점심을 먹어요.",
                    romanization = "Sik-dang-e-seo jeom-sim-eul meok-eo-yo.",
                    sinhala = "ආපනශාලාවේදී දහවල් ආහාරය කනවා.",
                    english = "Eating lunch at the restaurant."
                ),
                GrammarExample(
                    korean = "스리랑카에서 왔습니다.",
                    romanization = "Seu-ri-rang-ka-e-seo wass-seumb-ni-da.",
                    sinhala = "ශ්‍රී ලංකාවෙන් ආවා.",
                    english = "I came from Sri Lanka."
                )
            )
        ),
        GrammarRule(
            id = "formal_present_tense",
            pattern = "-습니다 / -ㅂ니다",
            romanization = "seumb-ni-da / b-ni-da",
            category = "Verb Tenses (කාල)",
            sinhalaTitle = "ගෞරවාන්විත වර්තමාන කාලය (-නවා / -මි / -මු)",
            englishMeaning = "Formal Polite Present Tense",
            level = "EPS-TOPIK",
            formationRule = "Consonant ending stem + 습니다 / Vowel ending stem + ㅂ니다",
            formationSinhala = "ධාතුව ව්‍යංජනයෙන් අවසන් නම් 습니다 / ස්වරයෙන් අවසන් නම් ㅂ니다",
            explanation = "Standard formal sentence ending used in official contexts, workplace settings, and EPS-TOPIK exams.",
            examples = listOf(
                GrammarExample(
                    korean = "기계를 점검합니다.",
                    romanization = "Gi-gye-reul jeom-geom-ham-ni-da.",
                    sinhala = "යන්ත්‍රය පරීක්ෂා කරනවා.",
                    english = "Checking the machinery."
                ),
                GrammarExample(
                    korean = "작업을 시작합니다.",
                    romanization = "Jak-eob-eul si-jak-ham-ni-da.",
                    sinhala = "වැඩ ආරම්භ කරනවා.",
                    english = "Starting the work."
                )
            )
        ),
        GrammarRule(
            id = "past_tense",
            pattern = "-았습니다 / -었습니다 / -했어요",
            romanization = "ass-seumb-ni-da / eoss-seumb-ni-da / hae-yo",
            category = "Verb Tenses (කාල)",
            sinhalaTitle = "අතීත කාලය (-නා / -ලා තිබුණා / කළා)",
            englishMeaning = "Past Tense",
            level = "Beginner",
            formationRule = "Stem with 'ㅏ, ㅗ' + 았습니다 / Other vowels + 었습니다 / 하다 -> 했습니다",
            formationSinhala = "ධාතුවේ ස්වරය ㅏ, ㅗ නම් 았습니다 / වෙනත් ස්වර නම් 었습니다 / 하다 යන්න 했습니다 වේ",
            explanation = "Used to describe completed events in the past.",
            examples = listOf(
                GrammarExample(
                    korean = "어제 한국에 왔습니다.",
                    romanization = "Eo-je han-guk-e wass-seumb-ni-da.",
                    sinhala = "ඊයේ කොරියාවට ආවා.",
                    english = "I came to Korea yesterday."
                ),
                GrammarExample(
                    korean = "청소를 다 했습니다.",
                    romanization = "Cheong-so-reul da haess-seumb-ni-da.",
                    sinhala = "පිරිසිදු කිරීම ඔක්කොම කළා.",
                    english = "Finished doing all the cleaning."
                )
            )
        ),
        GrammarRule(
            id = "want_to_do",
            pattern = "-고 싶다",
            romanization = "go sip-da",
            category = "EPS-TOPIK Key Rules",
            sinhalaTitle = "අභිලාෂය / කැමැත්ත (... කරන්න ඕනේ / ආසයි)",
            englishMeaning = "Expressing Desire (Want to do something)",
            level = "EPS-TOPIK",
            formationRule = "Verb Stem + 고 싶다 (싶어요 / 싶습니다)",
            formationSinhala = "ක්‍රියා ධාතුව + 고 싶다",
            explanation = "Attaches to verb stems to express what the speaker wants to do. Equivalent to '... කරන්න ඕනේ' or 'ආසයි' in Sinhala.",
            examples = listOf(
                GrammarExample(
                    korean = "한국에서 일하고 싶어요.",
                    romanization = "Han-guk-e-seo il-ha-go sip-eo-yo.",
                    sinhala = "කොරියාවේ වැඩ කරන්න ඕනේ.",
                    english = "I want to work in Korea."
                ),
                GrammarExample(
                    korean = "고향에 돌아가고 싶습니다.",
                    romanization = "Go-hyang-e do-ra-ga-go sib-seumb-ni-da.",
                    sinhala = "ගමට ආපසු යන්න ආසයි.",
                    english = "I want to return to my hometown."
                )
            )
        ),
        GrammarRule(
            id = "can_cannot",
            pattern = "-(으)ㄹ 수 있다 / 없다",
            romanization = "(eul) su iss-da / eob-da",
            category = "EPS-TOPIK Key Rules",
            sinhalaTitle = "හැකියාව සහ නොහැකියාව (... කරන්න පුළුවන් / බෑ)",
            englishMeaning = "Ability and Inability (Can / Cannot do)",
            level = "EPS-TOPIK",
            formationRule = "Consonant stem + 을 수 있다 / Vowel stem + ㄹ 수 있다 (Negative: 없다)",
            formationSinhala = "ව්‍යංජන ධාතුව + 을 수 있다 / ස්වර ධාතුව + ㄹ 수 있다 (බැරි නම් 없다)",
            explanation = "Expresses whether someone has the capability or possibility to perform an action. Very frequent in workplace instructions.",
            examples = listOf(
                GrammarExample(
                    korean = "지게차를 운전할 수 있어요.",
                    romanization = "Ji-ge-cha-reul un-jeon-hal su iss-eo-yo.",
                    sinhala = "ෆෝක්ලිෆ්ට් එක පදවන්න පුළුවන්.",
                    english = "I can drive a forklift."
                ),
                GrammarExample(
                    korean = "지금은 통화할 수 없습니다.",
                    romanization = "Ji-geum-eun tong-hwa-hal su eobs-seumb-ni-da.",
                    sinhala = "දැන් දුරකථනයෙන් කථා කරන්න බෑ.",
                    english = "I cannot speak on the phone right now."
                )
            )
        ),
        GrammarRule(
            id = "must_have_to",
            pattern = "-아야/어야 하다 (되다)",
            romanization = "a-ya/eo-ya ha-da (doe-da)",
            category = "EPS-TOPIK Key Rules",
            sinhalaTitle = "අවශ්‍යතාවය සහ බැඳීම (... කළ යුතුයි / කරන්න ඕනේ)",
            englishMeaning = "Obligation & Necessity (Must / Have to)",
            level = "EPS-TOPIK",
            formationRule = "Stem ending in ㅏ/ㅗ + 아야 하다 / Others + 어야 하다 / 하다 -> 해야 하다",
            formationSinhala = "ㅏ/ㅗ ධාතුව + 아야 하다 / වෙනත් + 어야 하다 / 하다 -> 해야 하다",
            explanation = "Essential safety and rule grammar expressing mandatory actions in workplaces and safety guidelines.",
            examples = listOf(
                GrammarExample(
                    korean = "안전모를 착용해야 합니다.",
                    romanization = "An-jeon-mo-reul chak-yong-hae-ya ham-ni-da.",
                    sinhala = "ආරක්ෂිත හිස්වැසුම් පැළඳිය යුතුයි.",
                    english = "Must wear a safety helmet."
                ),
                GrammarExample(
                    korean = "약속 시간을 지켜야 해요.",
                    romanization = "Yak-sok si-gan-eul ji-kyeo-ya hae-yo.",
                    sinhala = "පොරොන්දු වූ වේලාව සුරැකිය යුතුයි.",
                    english = "Must keep the appointment time."
                )
            )
        ),
        GrammarRule(
            id = "polite_request",
            pattern = "-아/어 주세요",
            romanization = "a/eo ju-se-yo",
            category = "EPS-TOPIK Key Rules",
            sinhalaTitle = "ගෞරවාන්විත ඉල්ලීම (... කරලා දෙන්න / කරලා දෙන්නකෝ)",
            englishMeaning = "Polite Request (Please do something for me)",
            level = "EPS-TOPIK",
            formationRule = "Verb Stem + 아/어 주세요",
            formationSinhala = "ක්‍රියා ධාතුව + 아/어 주세요",
            explanation = "Used when asking someone politely to do something for you in daily communication or at work.",
            examples = listOf(
                GrammarExample(
                    korean = "문문을 좀 열어 주세요.",
                    romanization = "Mun-eul jom yeol-eo ju-se-yo.",
                    sinhala = "කරුණාකර දොර පොඩ්ඩක් ඇරලා දෙන්න.",
                    english = "Please open the door for me."
                ),
                GrammarExample(
                    korean = "천천히 다시 설명해 주세요.",
                    romanization = "Cheon-cheon-hi da-si seol-myeong-hae ju-se-yo.",
                    sinhala = "කරුණාකර හිමින් නැවත විස්තර කරලා දෙන්න.",
                    english = "Please explain slowly again."
                )
            )
        ),
        GrammarRule(
            id = "prohibition_dont",
            pattern = "-지 마세요",
            romanization = "ji ma-se-yo",
            category = "EPS-TOPIK Key Rules",
            sinhalaTitle = "තහනම් කිරීම (... කරන්න එපා)",
            englishMeaning = "Prohibition (Please do not do)",
            level = "EPS-TOPIK",
            formationRule = "Verb Stem + 지 마세요",
            formationSinhala = "ක්‍රියා ධාතුව + 지 마세요",
            explanation = "Used in safety warnings and rules to prohibit an action.",
            examples = listOf(
                GrammarExample(
                    korean = "여기서 사진을 찍지 마세요.",
                    romanization = "Yeo-gi-seo sa-jin-eul jjig-ji ma-se-yo.",
                    sinhala = "මෙතැනින් ඡායාරූප ගන්න එපා.",
                    english = "Please do not take photos here."
                ),
                GrammarExample(
                    korean = "손을 대지 마세요.",
                    romanization = "Son-eul dae-ji ma-se-yo.",
                    sinhala = "අත තබන්න එපා (අල්ලන්න එපා).",
                    english = "Please do not touch."
                )
            )
        ),
        GrammarRule(
            id = "shall_we_suggestion",
            pattern = "-(으)ㄹ까요?",
            romanization = "(eul) kka-yo?",
            category = "EPS-TOPIK Key Rules",
            sinhalaTitle = "යෝජනාව / අදහස් විමසීම (... කරමුද? / යමුද?)",
            englishMeaning = "Suggestion / Inquiry (Shall we...? / Should I...?)",
            level = "EPS-TOPIK",
            formationRule = "Consonant stem + 을까요? / Vowel stem + ㄹ까요?",
            formationSinhala = "ව්‍යංජන ධාතුව + 을까요? / ස්වර ධාතුව + ㄹ까요?",
            explanation = "Politely proposing an action together or asking for the listener's opinion.",
            examples = listOf(
                GrammarExample(
                    korean = "오늘 저녁을 같이 먹을까요?",
                    romanization = "O-neul jeo-nyeok-eul ga-ti meok-eul-kka-yo?",
                    sinhala = "අද රාත්‍රී ආහාරය එකට කමුද?",
                    english = "Shall we eat dinner together today?"
                ),
                GrammarExample(
                    korean = "제가 도와드릴까요?",
                    romanization = "Je-ga do-wa-deu-ril-kka-yo?",
                    sinhala = "මම උදව් කරන්නද?",
                    english = "Shall I help you?"
                )
            )
        ),
        GrammarRule(
            id = "reason_because",
            pattern = "-아서 / -어서 (아/어서)",
            romanization = "a-seo / eo-seo",
            category = "EPS-TOPIK Key Rules",
            sinhalaTitle = "හේතුව / පසුබිම (... නිසා / හින්දා)",
            englishMeaning = "Reason & Cause (Because / So)",
            level = "EPS-TOPIK",
            formationRule = "Stem with ㅏ/ㅗ + 아서 / Others + 어서 / 하다 -> 해서",
            formationSinhala = "ㅏ/ㅗ ධාතුව + 아서 / වෙනත් + 어서 / 하다 -> 해서",
            explanation = "Connects two clauses showing that the first action/condition is the cause or sequence for the second.",
            examples = listOf(
                GrammarExample(
                    korean = "배가 아파서 병원에 갔어요.",
                    romanization = "Bae-ga a-pa-seo byeong-won-e gass-eo-yo.",
                    sinhala = "බඩ රිදෙන නිසා රෝහලට ගියා.",
                    english = "I went to the hospital because my stomach hurt."
                ),
                GrammarExample(
                    korean = "날씨가 좋아서 산책해요.",
                    romanization = "Nal-ssi-ga jo-a-seo san-chaek-hae-yo.",
                    sinhala = "කාලගුණය හොඳ නිසා ඇවිදින්න යනවා.",
                    english = "Taking a walk because the weather is nice."
                )
            )
        ),
        GrammarRule(
            id = "purpose_in_order_to",
            pattern = "-(으)러 가다/오다",
            romanization = "(eu)reo ga-da / o-da",
            category = "EPS-TOPIK Key Rules",
            sinhalaTitle = "අරමුණ (... කරන්න යනවා/එනවා)",
            englishMeaning = "Purpose of Motion (In order to go/come)",
            level = "EPS-TOPIK",
            formationRule = "Consonant stem + 으러 가다 / Vowel stem + 러 가다",
            formationSinhala = "ව්‍යංජන ධාතුව + 으러 가다 / ස්වර ධාතුව + 러 가다",
            explanation = "Attaches to verbs to express the purpose of going or coming somewhere.",
            examples = listOf(
                GrammarExample(
                    korean = "월급을 찾으러 은행에 가요.",
                    romanization = "Wol-geub-eul chaj-eu-reo eun-haeng-e ga-yo.",
                    sinhala = "පඩිය ලබා ගන්න බැංකුවට යනවා.",
                    english = "I am going to the bank to withdraw my salary."
                ),
                GrammarExample(
                    korean = "친구를 만나러 왔어요.",
                    romanization = "Chin-gu-reul man-na-reo wass-eo-yo.",
                    sinhala = "යහළුවා හමුවෙන්න ආවා.",
                    english = "I came to meet my friend."
                )
            )
        ),
        GrammarRule(
            id = "simultaneous_action",
            pattern = "-(으)면서",
            romanization = "(eu)myeon-seo",
            category = "EPS-TOPIK Key Rules",
            sinhalaTitle = "සමගාමී ක්‍රියාව (... කරන අතරතුර)",
            englishMeaning = "Simultaneous Action (While doing)",
            level = "EPS-TOPIK",
            formationRule = "Consonant stem + 으면서 / Vowel stem + 면서",
            formationSinhala = "ව්‍යංජන ධාතුව + 으면서 / ස්වර ධාතුව + 면서",
            explanation = "Used when the subject performs two actions simultaneously at the exact same time.",
            examples = listOf(
                GrammarExample(
                    korean = "라디오를 들으면서 일해요.",
                    romanization = "Ra-di-o-reul deul-eu-myeon-seo il-hae-yo.",
                    sinhala = "රේඩියෝවට සවන් දෙන අතරතුර වැඩ කරනවා.",
                    english = "I work while listening to the radio."
                ),
                GrammarExample(
                    korean = "밥을 먹으면서 이야기해요.",
                    romanization = "Bab-eul meok-eu-myeon-seo i-ya-gi-hae-yo.",
                    sinhala = "කෑම කන අතරතුර කථා කරනවා.",
                    english = "Talking while eating food."
                )
            )
        ),
        GrammarRule(
            id = "honorific_sufix",
            pattern = "-(으)시- / -(으)시나요?",
            romanization = "(eu)si-",
            category = "Honorifics & Politeness",
            sinhalaTitle = "උසස් ගෞරවාභිධානය (වැඩිහිටියන්ට/ප්‍රධානීන්ට කථා කිරීම)",
            englishMeaning = "Honorific Suffix (Showing respect to subject)",
            level = "Intermediate",
            formationRule = "Consonant stem + 으시다 / Vowel stem + 시다",
            formationSinhala = "ව්‍යංජන ධාතුව + 으시다 / ස්වර ධාතුව + 시다",
            explanation = "Inserted into verbs/adjectives when speaking about elders, managers, or customers out of high respect.",
            examples = listOf(
                GrammarExample(
                    korean = "사장님이 지금 진료 중이십니다.",
                    romanization = "Sa-jang-nim-i ji-geum jin-ryo jung-i-sib-ni-da.",
                    sinhala = "අධ්‍යක්ෂතුමා දැන් පරීක්ෂණයේ යෙදී සිටී.",
                    english = "The boss is currently in consultation."
                ),
                GrammarExample(
                    korean = "어디에 가십니까?",
                    romanization = "Eo-di-e ga-sib-ni-kka?",
                    sinhala = "කොහෙද වඩින්නේ (යන්නේ)?",
                    english = "Where are you going, sir?"
                )
            )
        )
    )
}

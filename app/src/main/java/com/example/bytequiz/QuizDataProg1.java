package com.example.bytequiz;

import java.util.ArrayList;
import java.util.List;

/** ByteQuiz: dasturlash asoslari, Java va Python bo‘yicha 50 ta savol. */
final class QuizDataProg1 {

    private QuizDataProg1() {
    }

    static List<Question> questions() {
        List<Question> list = new ArrayList<>(50);

        // Dasturlash asoslari: 20 ta savol (10 boshlang‘ich, 7 o‘rta, 3 yuqori)
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "O‘zgaruvchilar",
                QuizData.DIFF_EASY,
                "Dasturlashda o‘zgaruvchi qanday vazifani bajaradi?",
                0,
                "O‘zgaruvchi xotirada nomlangan joy bo‘lib, unga qiymat yozish va keyinchalik shu nom orqali murojaat qilish imkonini beradi. U kodni kompilyatsiya qilmaydi va tarmoqqa ulanish bilan bog‘liq emas.",
                "Xotirada qiymatni saqlash va unga nom orqali murojaat qilish imkonini beradi",
                "Dastur kodini mashina kodiga to‘liq aylantiradi",
                "Faqat grafik tasvirlarni chizish bilan shug‘ullanadi",
                "Kompyuterni internet tarmog‘iga ulaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Ma’lumot turlari",
                QuizData.DIFF_EASY,
                "Quyidagi turlardan qaysi biri butun sonlarni saqlash uchun mo‘ljallangan?",
                2,
                "int butun sonlarni saqlaydi, double esa haqiqiy (kasrli) sonlar uchun ishlatiladi. boolean faqat true yoki false qiymatini oladi, String esa belgilar ketma-ketligidir.",
                "double",
                "boolean",
                "int",
                "String"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Operatorlar",
                QuizData.DIFF_EASY,
                "Ko‘p dasturlash tillarida 17 % 5 ifodasining natijasi nechaga teng?",
                1,
                "% operatori butun bo‘lishdan qolgan qoldiqni hisoblaydi: 17 ni 5 ga bo‘lganda 3 ta butun qism va 2 qoldiq hosil bo‘ladi.",
                "3",
                "2",
                "3.4",
                "0"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Shartlar",
                QuizData.DIFF_EASY,
                "if sharti false (yolg‘on) bo‘lganda, odatda qaysi blokdagi kod bajariladi?",
                3,
                "if bloki faqat shart true bo‘lganda bajariladi; shart bajarilmasa, boshqaruv else blokiga o‘tadi. else mavjud bo‘lmasa, bu holda hech narsa bajarilmaydi.",
                "if bloki",
                "for sikli tanasi",
                "switch operatori",
                "else bloki"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Sikllar",
                QuizData.DIFF_EASY,
                "Takrorlanishlar soni oldindan ma’lum bo‘lganda qaysi sikl turidan foydalanish odatda qulayroq?",
                1,
                "for sikli boshlang‘ich qiymat, shart va qadamni bitta qatorda berish imkonini beradi, shuning uchun takrorlanishlar soni aniq bo‘lganda qulay. if va switch tanlov operatorlari bo‘lib, takrorlash uchun xizmat qilmaydi.",
                "Faqat if operatoridan",
                "for siklidan",
                "Funksiya e’lonidan",
                "switch operatoridan"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Funksiyalar",
                QuizData.DIFF_EASY,
                "Funksiyaning asosiy vazifasi nimadan iborat?",
                2,
                "Funksiya kodni qayta ishlatish, uni mantiqiy bo‘laklarga ajratish va dasturni o‘qishni osonlashtirish uchun xizmat qiladi. U bir nechta amallarni bajarishi va turli natijalar qaytarishi mumkin.",
                "Dasturni ishga tushirishdan oldin barcha xatolarni avtomatik tuzatish",
                "Faqat ikkita sonni qo‘shish bilan cheklanish",
                "Kodning ma’lum qismini nom ostida guruhlab, uni qayta-qayta chaqirish imkonini berish",
                "Kompyuter xotirasini butunlay bo‘shatish"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Massivlar",
                QuizData.DIFF_EASY,
                "Massiv (array) deb nimaga aytiladi?",
                1,
                "Massiv bitta nom ostida bir turdagi elementlarni saqlaydi va har bir elementga indeks orqali murojaat qilinadi. Odatda indekslash 0 dan boshlanadi.",
                "Turli tillarda yozilgan dasturlar to‘plamiga",
                "Bir turdagi bir nechta elementni tartiblangan holda saqlovchi tuzilmaga",
                "Faqat matnli fayllarni saqlash uchun mo‘ljallangan papkaga",
                "Internetdagi veb-sahifalar manzili ro‘yxatiga"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Satrlar",
                QuizData.DIFF_EASY,
                "Satr (string) odatda nimalardan tashkil topgan bo‘ladi?",
                3,
                "Satr — bu harflar, raqamlar, tinish belgilari va boshqa belgilardan tuzilgan ketma-ketlikdir. Masalan, salom va 2026 matnlari ham satr hisoblanadi.",
                "Faqat butun sonlardan",
                "Faqat mantiqiy true va false qiymatlaridan",
                "Faqat haqiqiy sonlardan",
                "Belgilar ketma-ketligidan"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Mantiqiy operatorlar",
                QuizData.DIFF_EASY,
                "Mantiqiy VA (AND) operatori qachon true qiymatini qaytaradi?",
                0,
                "AND operatori uchun ikkala shart ham bajarilishi zarur; agar bittasi false bo‘lsa, natija false bo‘ladi. Kamida bitta operand true bo‘lganda true qaytaradigan operator esa OR deb ataladi.",
                "Ikkala operand ham true bo‘lganda",
                "Kamida bitta operand true bo‘lganda",
                "Ikkala operand ham false bo‘lganda",
                "Operandlardan kamida bittasi false bo‘lganda"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Sonlar sistemalari",
                QuizData.DIFF_EASY,
                "Ikkilik sanoq sistemasidagi 1011 soni o‘nlik sanoq sistemasida nechaga teng?",
                2,
                "1011 bitlarini o‘ngdan chapga hisoblasak: 1×1 + 1×2 + 0×4 + 1×8 = 1 + 2 + 0 + 8 = 11. Shuning uchun 1011 ikkilik soni o‘nlikda 11 ga teng.",
                "9",
                "10",
                "11",
                "13"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Sikllar",
                QuizData.DIFF_MEDIUM,
                "Quyidagi kod bajarilganda s o‘zgaruvchisining qiymati nechaga teng bo‘ladi: int s = 0; for (int i = 1; i <= 4; i++) { s += i; }?",
                2,
                "Sikl i ning 1, 2, 3 va 4 qiymatlarida bajariladi va s ga shu sonlar qo‘shiladi: 1 + 2 + 3 + 4 = 10. 24 esa sonlarning ko‘paytmasi bo‘lardi, lekin kodda qo‘shish amali ishlatilgan.",
                "6",
                "4",
                "10",
                "24"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Xatolar",
                QuizData.DIFF_MEDIUM,
                "Sintaktik xato (syntax error) nimani anglatadi?",
                0,
                "Sintaktik xato kodni tahlil qilish yoki kompilyatsiya bosqichida aniqlanadi, chunki dastur til grammatikasiga mos emas. Mantiqiy xato esa dastur ishlaydi, ammo kutilmagan natija beradi.",
                "Til qoidalarining buzilishini, masalan, yetishmayotgan qavs yoki noto‘g‘ri yozilgan kalit so‘zni",
                "Dastur to‘g‘ri ishlaydi, lekin noto‘g‘ri natija beradi",
                "Xotira yetishmasligi sababli dasturning to‘xtab qolishini",
                "Sonni nolga bo‘lish natijasida yuzaga keladigan xatoni"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Kompilyatsiya va interpretatsiya",
                QuizData.DIFF_MEDIUM,
                "Kompilyatsiya qilinadigan tilning interpretatsiya qilinadigan tildan asosiy farqi nimada?",
                3,
                "Kompilyator butun dasturni oldindan tekshirib, mashina kodiga (yoki oraliq kodga) aylantiradi va keyin bajariladi. Interpretator esa ko‘pincha dastur qatorlarini bajarish jarayonida tarjima qilib boradi.",
                "Kod har bir qatorda bajarilishdan oldin alohida tarjima qilinadi",
                "Bunday tillarda sintaktik xatolar umuman uchramaydi",
                "Dasturlar faqat brauzer ichida ishlay oladi",
                "Kod avval butunlay mashina kodiga aylantiriladi, so‘ngra bajariladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Funksiyalar",
                QuizData.DIFF_MEDIUM,
                "Funksiya parametrlari va argumentlari orasidagi farqni to‘g‘ri ko‘rsating.",
                1,
                "Funksiya e’lonida yozilgan nomlar parametrlar deb ataladi va ular qiymat qabul qiluvchi joy sifatida xizmat qiladi. Funksiya chaqirilayotganda uzatilgan aniq qiymatlar esa argumentlar deb ataladi.",
                "Parametrlar va argumentlar bir xil narsa, ular orasida farq yo‘q",
                "Parametrlar funksiya e’lonidagi o‘zgaruvchilar, argumentlar esa chaqiruvda uzatiladigan aniq qiymatlardir",
                "Parametrlar faqat sonlar, argumentlar esa faqat satrlar bo‘ladi",
                "Argumentlar funksiya ichida, parametrlar esa faqat tashqarida yaratiladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Rekursiya",
                QuizData.DIFF_MEDIUM,
                "Rekursiv funksiyada to‘xtash sharti (bazaviy holat) bo‘lmasa nima sodir bo‘ladi?",
                2,
                "Har bir rekursiv chaqiruv stack da yangi ramka egallaydi; bazaviy holat bo‘lmasa, chaqiruvlar to‘xtamaydi va stack overflow (to‘lib ketish) xatosi yuz beradi. Shu sababli rekursiv funksiyada to‘xtash sharti albatta bo‘lishi kerak.",
                "Funksiya avtomatik ravishda iterativ siklga aylanadi",
                "Dastur bitta qo‘shimcha qadam bilan to‘g‘ri natija qaytaradi",
                "Chaqiruvlar cheksiz davom etib, stack to‘lib ketishi va dastur uzilishi mumkin",
                "Kompilyator bunday funksiyani umuman qabul qilmaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Xotira",
                QuizData.DIFF_MEDIUM,
                "Stack va heap xotira sohalari haqida qaysi fikr to‘g‘ri?",
                3,
                "Stack LIFO tartibida funksiya ramkalarini va lokal o‘zgaruvchilarni saqlaydi, funksiya tugagach ular avtomatik bo‘shatiladi. Heap esa new yoki malloc kabi dinamik ajratishlar uchun ishlatiladi va obyektlar u yerdan garbage collector yoki qo‘lda bo‘shatish orqali olib tashlanadi.",
                "Stack diskda, heap esa protsessorda joylashadi",
                "Heap har doim stack dan tezroq ishlaydi va lokal o‘zgaruvchilar aynan shu yerda saqlanadi",
                "Stack faqat satrlarni, heap esa faqat sonlarni saqlaydi",
                "Stack da odatda lokal o‘zgaruvchilar va funksiya chaqiruvlari, heap da esa dinamik ajratilgan obyektlar saqlanadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "OOP asoslari",
                QuizData.DIFF_MEDIUM,
                "Obyektga yo‘naltirilgan dasturlashda inkapsulyatsiya nimani anglatadi?",
                1,
                "Inkapsulyatsiya ma’lumotlarni yopiq (masalan, private) qilib, ularga faqat belgilangan metodlar orqali kirishni ta’minlaydi. Meros olish, polimorfizm va abstraksiya OOP ning boshqa asosiy tamoyillaridir.",
                "Bir klassdan boshqa klassni meros qilib olish",
                "Ma’lumotlar va ular bilan ishlovchi metodlarni bir joyga jamlab, ichki holatni tashqi aralashuvdan himoyalash",
                "Bir xil nomli metodning turli parametrlar bilan ishlashi",
                "Dasturni bir nechta oqimda parallel ravishda bajarish"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Sonlar sistemalari",
                QuizData.DIFF_HARD,
                "Sakkizlik sanoq sistemasidagi 157 soni o‘nlik sanoq sistemasida nechaga teng?",
                0,
                "Har bir raqamni 8 ning darajalariga ko‘paytiramiz: 1×64 + 5×8 + 7×1 = 64 + 40 + 7 = 111. Shuning uchun sakkizlik 157 soni o‘nlikda 111 ga teng.",
                "111",
                "119",
                "127",
                "93"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Operatorlar",
                QuizData.DIFF_HARD,
                "Ko‘p dasturlash tillarida int a = 7 / 2; double b = 7 / 2; yozilsa, 7 va 2 butun sonlar bo‘lganda a va b qanday qiymat oladi?",
                2,
                "Ikkala operand ham butun son bo‘lsa, bo‘lish amali butun qismni qoldiradi, shuning uchun 7 / 2 natijasi 3 bo‘ladi. Bu natija double turiga tayinlanganda 3.0 ga aylanadi; haqiqiy 3.5 ni olish uchun kamida bitta operandni haqiqiy son qilib yozish kerak, masalan 7.0 / 2.",
                "a = 3.5, b = 3.5",
                "a = 3, b = 3.5",
                "a = 3, b = 3.0",
                "a = 4, b = 4.0"));
        list.add(QuizData.q(
                QuizData.CATEGORY_BASICS,
                "Mantiqiy operatorlar",
                QuizData.DIFF_HARD,
                "Qisqa tutashuv (short-circuit) hisoblashni nazarda tutganda, false && (10 / 0 == 1) ifodasi bajarilganda nima sodir bo‘ladi?",
                3,
                "&& operatori avval chap operandni tekshiradi; u false bo‘lsa, natija allaqachon ma’lum bo‘lgani uchun o‘ng tomon umuman hisoblanmaydi va nolga bo‘lish xatosi yuz bermaydi. Ikkala tomonni ham hisoblaydigan & operatorida esa xato yuz bergan bo‘lardi.",
                "Nolga bo‘lish xatosi yuz beradi, chunki o‘ng tomon har doim hisoblanadi",
                "Natija true bo‘ladi, chunki && operatori xatolarni e’tiborsiz qoldiradi",
                "Ifoda kompilyatsiya bosqichida rad etiladi",
                "Natija darhol false bo‘ladi va o‘ng tomon hisoblanmaydi, shuning uchun xato yuz bermaydi"));

        // Java: 15 ta savol (5 boshlang‘ich, 6 o‘rta, 4 yuqori)
        list.add(QuizData.q(
                QuizData.CATEGORY_JAVA,
                "JVM, JRE va JDK",
                QuizData.DIFF_EASY,
                "Java dasturining kompilyatsiya qilingan bytecode ini bevosita qaysi komponent bajaradi?",
                0,
                "JVM bytecode ni bajariladigan mashina kodiga aylantirib ishga tushiradi. JRE o‘z ichiga JVM va standart kutubxonalarni oladi, JDK esa ishlab chiqish vositalarini ham qo‘shadi.",
                "JVM (Java Virtual Machine)",
                "JDK (Java Development Kit)",
                "JRE (Java Runtime Environment)",
                "Garbage Collector"));
        list.add(QuizData.q(
                QuizData.CATEGORY_JAVA,
                "main metodi",
                QuizData.DIFF_EASY,
                "Java dasturining kirish nuqtasi bo‘lgan metod qaysi?",
                3,
                "JVM dasturni aynan public static void main(String[] args) imzosiga ega metoddan boshlaydi. U public, static va void bo‘lishi hamda String massivini qabul qilishi kerak.",
                "static void run()",
                "public void main()",
                "void main(String args)",
                "public static void main(String[] args)"));
        list.add(QuizData.q(
                QuizData.CATEGORY_JAVA,
                "Primitiv turlar",
                QuizData.DIFF_EASY,
                "Quyidagilardan qaysi biri Java primitiv turi emas?",
                2,
                "int, boolean va char primitiv turlarga kiradi va ular to‘g‘ridan-to‘g‘ri qiymat saqlaydi. String esa klas (referens tur) bo‘lib, obyekt sifatida yaratiladi.",
                "int",
                "boolean",
                "String",
                "char"));
        list.add(QuizData.q(
                QuizData.CATEGORY_JAVA,
                "String immutable",
                QuizData.DIFF_EASY,
                "Java da String obyektlari immutable, ya’ni o‘zgarmas hisoblanadi. Bu nimani anglatadi?",
                1,
                "String ichidagi belgilarni yaratilgandan keyin bevosita o‘zgartirib bo‘lmaydi; concat yoki replace kabi amallar yangi obyekt qaytaradi. Eski obyektlar foydalanilmay qolgach, garbage collector tomonidan tozalanadi.",
                "String obyektining belgilarini indeks orqali bevosita o‘zgartirish mumkin",
                "String qiymati yaratilgandan keyin o‘zgarmaydi, har bir o‘zgartirish yangi obyekt hosil qiladi",
                "String faqat primitiv turlar bilan ishlay oladi",
                "String obyektlari xotiraning faqat stack qismida saqlanadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_JAVA,
                "== va equals()",
                QuizData.DIFF_EASY,
                "Ikki String ning matn mazmunini solishtirish uchun qaysi usuldan foydalanish to‘g‘ri?",
                3,
                "== operatori ikkala havola aynan bir xil obyektga ko‘rsatayotganini tekshiradi. equals() metodi esa String larda belgilar ketma-ketligini, ya’ni mazmunni taqqoslaydi.",
                "== operatori",
                "hashCode() metodi",
                "toString() metodi",
                "equals() metodi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_JAVA,
                "Massivlar",
                QuizData.DIFF_MEDIUM,
                "Java da int[] numbers = new int[5]; yozilsa, massiv elementlari sukut bo‘yicha qanday qiymat oladi?",
                0,
                "Java primitiv turdagi massiv elementlarini sukut bo‘yicha nol bilan to‘ldiradi, shuning uchun barcha beshta element 0 ga teng bo‘ladi. Referens turlaridan iborat massiv elementlari esa null bo‘ladi.",
                "Barcha elementlar 0 ga teng bo‘ladi",
                "Barcha elementlar null bo‘ladi",
                "Elementlar tasodifiy sonlar bilan to‘ladi",
                "Elementlar 1 dan 5 gacha bo‘lgan sonlar bilan to‘ladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_JAVA,
                "ArrayList",
                QuizData.DIFF_MEDIUM,
                "Java da ArrayList ning oddiy massivdan asosiy afzalligi nimada?",
                2,
                "ArrayList ichki massivdan foydalanadi va joy yetmasa uni avtomatik kattalashtiradi, bu esa element qo‘shish va o‘chirishni qulaylashtiradi. U indeks orqali murojaatni ham saqlab qoladi, lekin primitiv turlar o‘rniga wrapper klaslarni saqlaydi.",
                "U faqat primitiv turlarni saqlay oladi",
                "Uning o‘lchami yaratilgandan keyin umuman o‘zgarmaydi",
                "U dinamik ravishda kengayadi va element qo‘shish hamda o‘chirishni qulaylashtiradi",
                "U elementlarga indeks orqali murojaat qilishni qo‘llamaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_JAVA,
                "final",
                QuizData.DIFF_MEDIUM,
                "Java da final kalit so‘zi o‘zgaruvchiga nisbatan qanday ma’no bildiradi?",
                1,
                "final o‘zgaruvchiga faqat bir marta qiymat berish mumkin, keyin uni qayta tayinlab bo‘lmaydi. Agar final referens obyektga ishora qilsa, referensni almashtirish mumkin emas, lekin obyektning ichki maydonlari o‘zgarishi mumkin.",
                "O‘zgaruvchi faqat static kontekstda ishlatiladi",
                "O‘zgaruvchiga faqat bir marta qiymat berish mumkin, keyin uni qayta tayinlab bo‘lmaydi",
                "O‘zgaruvchi avtomatik ravishda null ga teng bo‘ladi",
                "O‘zgaruvchini faqat konstruktor ichida o‘qish mumkin"));
        list.add(QuizData.q(
                QuizData.CATEGORY_JAVA,
                "Meros",
                QuizData.DIFF_MEDIUM,
                "Java da bir klass boshqa klassdan meros olishi uchun qaysi kalit so‘zdan foydalaniladi?",
                0,
                "extends kalit so‘zi sinf merosini bildiradi va ota sinfning ochiq hamda protected a’zolarini meros qilib olish imkonini beradi. implements esa interfeyslarni amalga oshirishda ishlatiladi.",
                "extends",
                "implements",
                "inherits",
                "super"));
        list.add(QuizData.q(
                QuizData.CATEGORY_JAVA,
                "Istisnolar",
                QuizData.DIFF_MEDIUM,
                "Java da istisnoni ushlab olish va unga javob berish uchun qaysi konstruksiya ishlatiladi?",
                3,
                "try blokidagi xavfli kod bajariladi, catch esa mos turdagi istisno yuz berganda uni ushlab, kerakli ishlovni bajaradi. finally bloki istisno yuz bergan yoki bermagan holatda ham bajariladi.",
                "if-else",
                "switch-case",
                "synchronized",
                "try-catch"));
        list.add(QuizData.q(
                QuizData.CATEGORY_JAVA,
                "HashMap",
                QuizData.DIFF_MEDIUM,
                "Java dagi HashMap haqida qaysi fikr to‘g‘ri?",
                2,
                "HashMap xesh-jadval asosida ishlaydi, shuning uchun kalitlar noyob bo‘lishi kerak va kalitlar tartibi saqlanmaydi. Bir xil kalit bilan yangi qiymat qo‘shilsa, eski qiymat almashtiriladi; tartibni saqlash uchun LinkedHashMap ishlatiladi.",
                "Kalitlar takrorlanishi mumkin, lekin qiymatlar noyob bo‘lishi shart",
                "U kalitlarni qo‘shilish tartibida saqlaydi",
                "Kalitlar noyob bo‘lishi kerak, kalitlar tartibi saqlanmaydi va o‘rtacha O(1) vaqtda qidiruv beradi",
                "U faqat butun sonlarni kalit sifatida qabul qiladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_JAVA,
                "Interfeys va abstrakt klass",
                QuizData.DIFF_HARD,
                "Java da interfeys va abstrakt klass orasidagi farqni to‘g‘ri ko‘rsating.",
                1,
                "Abstrakt klass maydonlar va konstruktorga ega bo‘lishi mumkin, lekin undan faqat bitta klass meros olishi mumkin. Interfeys esa bir nechta interfeys tomonidan amalga oshirilishi mumkin va Java 8 dan boshlab default hamda static metodlarni ham saqlashi mumkin.",
                "Interfeysdan faqat bitta meros olinadi, abstrakt klassdan esa bir nechtasidan meros olish mumkin",
                "Abstrakt klass konstruktor va maydonlarga ega bo‘la oladi va faqat bittasidan meros olinadi; interfeys esa bir nechta amalga oshirilishi mumkin",
                "Interfeysda hech qachon metod bo‘lmaydi, abstrakt klassda esa barcha metodlar tayyor bo‘ladi",
                "Ikkalasi orasida hech qanday farq yo‘q, ular faqat nomi bilan ajraladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_JAVA,
                "StringBuilder",
                QuizData.DIFF_HARD,
                "Sikl ichida satrni ko‘p marta o‘zgartirish uchun nega StringBuilder ishlatish afzal?",
                0,
                "String immutable bo‘lgani uchun har bir o‘zgartirish yangi obyekt yaratadi va ortiqcha xotira sarflaydi. StringBuilder esa o‘zgaruvchan bufer ustida ishlaydi; ko‘p oqimli muhit uchun esa StringBuffer mo‘ljallangan.",
                "Chunki StringBuilder o‘zgaruvchan bo‘lib, yangi obyekt yaratmasdan buferni o‘zgartiradi va xotira sarfini kamaytiradi",
                "Chunki StringBuilder immutable bo‘lib, har bir o‘zgarishda yangi obyekt yaratadi",
                "Chunki StringBuilder faqat sonlar bilan ishlay oladi",
                "Chunki StringBuilder avtomatik ravishda ko‘p oqimli (thread-safe) ishlaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_JAVA,
                "Streams va lambda",
                QuizData.DIFF_HARD,
                "Java da lambda ifodasi va stream API haqida qaysi fikr to‘g‘ri?",
                2,
                "Lambda qisqa funksional interfeys nusxasini yaratadi, stream lar esa kolleksiyalarni deklarativ usulda qayta ishlashga imkon beradi. filter, map va collect kabi oraliq hamda yakuniy amallar yangi natija hosil qiladi, asl kolleksiyani esa o‘zgartirmaydi.",
                "Lambda faqat o‘zgaruvchilarni e’lon qilish uchun ishlatiladi, stream esa faqat fayllarni o‘qiydi",
                "Stream har doim asl kolleksiyani bevosita o‘zgartiradi va lambda bilan ishlamaydi",
                "Lambda qisqa funksional interfeys nusxasi bo‘lib, stream lar bilan birgalikda kolleksiyalarni deklarativ qayta ishlashga imkon beradi",
                "Lambda faqat abstrakt klasslarni meros qilib olish uchun kerak"));
        list.add(QuizData.q(
                QuizData.CATEGORY_JAVA,
                "static",
                QuizData.DIFF_HARD,
                "Java da static kalit so‘zi bilan belgilangan metod yoki maydon haqida qaysi fikr to‘g‘ri?",
                3,
                "static a’zolar alohida obyektga emas, klassning o‘ziga tegishli bo‘lib, obyekt yaratmasdan ham klass nomi orqali murojaat qilinadi. Ular barcha nusxalar uchun umumiy bo‘ladi va static metod ichida this hamda oddiy instans maydonlariga bevosita murojaat qilib bo‘lmaydi.",
                "U faqat bitta obyektga tegishli bo‘lib, har bir nusxada alohida saqlanadi",
                "U faqat konstruktor ichidan chaqirilishi mumkin",
                "U dastur tugagach avtomatik ravishda o‘chiriladi",
                "U klassga tegishli bo‘lib, obyekt yaratmasdan ham klass nomi orqali murojaat qilinadi va barcha nusxalar uchun umumiy bo‘ladi"));

        // Python: 15 ta savol (5 boshlang‘ich, 6 o‘rta, 4 yuqori)
        list.add(QuizData.q(
                QuizData.CATEGORY_PYTHON,
                "Sintaksis va indentatsiya",
                QuizData.DIFF_EASY,
                "Python da kod bloklari (masalan, if yoki for tanasi) qanday ajratiladi?",
                1,
                "Python da kod bloklari chekinish orqali ajratiladi, shuning uchun bir blokdagi qatorlar bir xil darajada chekinishi shart. Figurali qavslar ko‘pincha C yoki Java kabi tillarda ishlatiladi.",
                "Figurali qavslar bilan",
                "Bo‘shliqlar yoki tablar bilan chekinish (indentatsiya) orqali",
                "begin va end kalit so‘zlari bilan",
                "Nuqtali vergul bilan"));
        list.add(QuizData.q(
                QuizData.CATEGORY_PYTHON,
                "len funksiyasi",
                QuizData.DIFF_EASY,
                "Python da len([10, 20, 30, 40]) ifodasining natijasi nima?",
                2,
                "len() ro‘yxatdagi elementlar sonini qaytaradi; bu ro‘yxatda 4 ta element bor. Shu sababli natija 4 bo‘ladi, 40 esa ro‘yxatdagi eng katta element sifatida faqat chalg‘itish uchun berilgan.",
                "3",
                "40",
                "4",
                "5"));
        list.add(QuizData.q(
                QuizData.CATEGORY_PYTHON,
                "list, tuple, dict, set",
                QuizData.DIFF_EASY,
                "Python da kalit-qiymat juftliklarini saqlash uchun qaysi ma’lumot turi ishlatiladi?",
                2,
                "dict kalit-qiymat juftliklarini saqlaydi va kalit orqali qiymatga tez murojaat qilish imkonini beradi. list tartiblangan o‘zgaruvchan ketma-ketlik, tuple o‘zgarmas ketma-ketlik, set esa noyob elementlar to‘plamidir.",
                "list",
                "tuple",
                "dict",
                "set"));
        list.add(QuizData.q(
                QuizData.CATEGORY_PYTHON,
                "range",
                QuizData.DIFF_EASY,
                "Python da list(range(1, 5)) ifodasining natijasi qanday bo‘ladi?",
                1,
                "range(1, 5) 1 dan boshlanadi, lekin yakuniy 5 ni o‘z ichiga olmaydi, shuning uchun 1, 2, 3 va 4 sonlari hosil bo‘ladi. O‘sish qadami sukut bo‘yicha 1 ga teng.",
                "[1, 2, 3, 4, 5]",
                "[1, 2, 3, 4]",
                "[0, 1, 2, 3, 4]",
                "[2, 3, 4, 5]"));
        list.add(QuizData.q(
                QuizData.CATEGORY_PYTHON,
                "String metodlari",
                QuizData.DIFF_EASY,
                "Python da salom matniga upper() metodi qo‘llanganda qanday natija olinadi?",
                0,
                "upper() metodi satrdagi barcha harflarni katta harflarga aylantiradi va SALOM natijasini qaytaradi. Asl satr o‘zgarmaydi, chunki satrlar Python da immutable hisoblanadi.",
                "SALOM",
                "salom",
                "Salom",
                "salom!"));
        list.add(QuizData.q(
                QuizData.CATEGORY_PYTHON,
                "Slicing",
                QuizData.DIFF_MEDIUM,
                "Python da s = [0, 1, 2, 3, 4, 5] ro‘yxati uchun s[1:4] ifodasining natijasi qanday bo‘ladi?",
                2,
                "Slicing da boshlang‘ich indeks natijaga kiradi, yakuniy indeks esa kirmaydi. Shuning uchun 1, 2 va 3 indekslaridagi elementlar olinib, [1, 2, 3] ro‘yxati hosil bo‘ladi.",
                "[1, 2, 3, 4]",
                "[0, 1, 2, 3]",
                "[1, 2, 3]",
                "[2, 3, 4]"));
        list.add(QuizData.q(
                QuizData.CATEGORY_PYTHON,
                "Funksiyalar va lambda",
                QuizData.DIFF_MEDIUM,
                "Python da lambda funksiyasining asosiy cheklovi nimada?",
                3,
                "lambda kichik anonim funksiya bo‘lib, bitta ifodaning qiymatini qaytaradi. Unda return, bir nechta qator yoki sikllar kabi operatorlarni yozish mumkin emas; murakkab mantiq uchun oddiy def funksiyasi ishlatiladi.",
                "U hech qanday argument qabul qila olmaydi",
                "U faqat sonlar bilan ishlay oladi",
                "U bir vaqtning o‘zida bir nechta qiymat qaytara olmaydi",
                "U faqat bitta ifodadan iborat bo‘lishi mumkin, unda bir nechta operator yoki sikl yozib bo‘lmaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_PYTHON,
                "Comprehension",
                QuizData.DIFF_MEDIUM,
                "Python da [x * x for x in range(4)] ifodasining natijasi nima?",
                0,
                "range(4) 0, 1, 2 va 3 sonlarini beradi, comprehension esa har birini kvadratga oshiradi: 0, 1, 4 va 9. Natijada [0, 1, 4, 9] ro‘yxati hosil bo‘ladi.",
                "[0, 1, 4, 9]",
                "[1, 4, 9, 16]",
                "[0, 1, 2, 3]",
                "[0, 2, 4, 6]"));
        list.add(QuizData.q(
                QuizData.CATEGORY_PYTHON,
                "Istisnolar",
                QuizData.DIFF_MEDIUM,
                "Python da istisnolarni ushlab olish uchun qaysi konstruksiya ishlatiladi?",
                1,
                "Python da try blokidagi xato except tomonidan ushlanadi, finally bloki esa xato yuz bergan yoki bermagan holatda ham bajariladi. catch kalit so‘zi Java va boshqa ba’zi tillarda ishlatiladi.",
                "try-catch",
                "try-except",
                "catch-finally",
                "if-error"));
        list.add(QuizData.q(
                QuizData.CATEGORY_PYTHON,
                "Import",
                QuizData.DIFF_MEDIUM,
                "Python da math modulidan faqat sqrt funksiyasini import qilish uchun qaysi sintaksis to‘g‘ri?",
                2,
                "from modul import nom shakli kerakli funksiyani to‘g‘ridan-to‘g‘ri joriy nomlar maydoniga olib keladi va uni sqrt deb chaqirish mumkin. import math sqrt kabi yozuv esa sintaktik xato hisoblanadi.",
                "import sqrt from math",
                "include math.sqrt",
                "from math import sqrt",
                "using math.sqrt"));
        list.add(QuizData.q(
                QuizData.CATEGORY_PYTHON,
                "while sikli",
                QuizData.DIFF_MEDIUM,
                "Quyidagi Python kodi bajarilganda x ning qiymati nechaga teng bo‘ladi: avval x = 0 qatori, so‘ngra while x < 3: x += 1 sikli bajariladi?",
                1,
                "Sikl x = 0, 1 va 2 bo‘lganda bajarilib, har safar x ni 1 ga oshiradi. x = 3 bo‘lganda x < 3 sharti false bo‘ladi va sikl to‘xtaydi.",
                "2",
                "3",
                "4",
                "0"));
        list.add(QuizData.q(
                QuizData.CATEGORY_PYTHON,
                "Mutable default argument",
                QuizData.DIFF_HARD,
                "Python da def add(item, items=[]): items.append(item); return items funksiyasi nega xavfli hisoblanadi?",
                1,
                "Standart argumentlar funksiya e’lon qilinganda bir marta hisoblanadi, shuning uchun items=[] har bir chaqiruvda emas, balki bir marta yaratiladi va oldingi elementlar keyingi chaqiruvlarga ham qolib ketadi. Buning oldini olish uchun items=None qo‘yib, funksiya ichida yangi ro‘yxat yaratish tavsiya etiladi.",
                "Chunki Python da ro‘yxatlar funksiya argumenti bo‘la olmaydi",
                "Chunki standart qiymat ro‘yxati funksiya aniqlanganda bir marta yaratiladi va chaqiruvlar orasida umumiy bo‘lib qoladi",
                "Chunki append metodi ro‘yxatni o‘zgartirmaydi",
                "Chunki funksiya faqat bitta argument qabul qila oladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_PYTHON,
                "is va == operatorlari",
                QuizData.DIFF_HARD,
                "Python da is operatori va == operatori orasidagi farq nimada?",
                2,
                "is operatori identifikatsiyani, ya’ni ikkala nom bir xil obyektga ishora qilayotganini tekshiradi; == esa qiymatlarni taqqoslaydi. Kichik butun sonlar va intern qilingan satrlar keshlanishi mumkin, shuning uchun qiymatni solishtirishda doim == ishlatiladi.",
                "Ikkalasi bir xil, faqat is sonlar uchun ishlatiladi",
                "is qiymatlarni, == esa obyektlarning xotiradagi manzillarini solishtiradi",
                "== qiymatlarning tengligini tekshiradi, is esa ikkala havola aynan bir xil obyektga ko‘rsatayotganini tekshiradi",
                "is faqat satrlar uchun, == esa faqat ro‘yxatlar uchun ishlatiladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_PYTHON,
                "Generator va yield",
                QuizData.DIFF_HARD,
                "Python da generator funksiyasida yield kalit so‘zi ishlatilganda nima sodir bo‘ladi?",
                3,
                "yield generator obyektini qaytaradi; har bir next() chaqiruvida funksiya to‘xtagan joyidan davom etib, keyingi qiymatni beradi. Bu katta ma’lumotlar ketma-ketligini qayta ishlashda xotirani tejaydi, chunki barcha elementlar bir vaqtda saqlanmaydi.",
                "Funksiya darhol to‘xtaydi va hech qachon qiymat qaytarmaydi",
                "yield ro‘yxatni to‘liq xotiraga yuklab, keyin uni qaytaradi",
                "yield faqat while sikli ichida ishlatilishi mumkin",
                "Funksiya barcha qiymatlarni birdaniga qaytarmasdan, ularni so‘ralganda birin-ketin hosil qiladi va o‘z holatini eslab qoladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_PYTHON,
                "*args va **kwargs",
                QuizData.DIFF_HARD,
                "Python da funksiya parametrlarida *args va **kwargs nimani anglatadi?",
                3,
                "Bitta yulduzcha bilan boshlangan args ixtiyoriy pozitsion argumentlarni tuple ga, ikkita yulduzcha bilan boshlangan kwargs esa kalit so‘z bilan uzatilgan argumentlarni dict ga yig‘adi. Bu usul funksiyaga oldindan noma’lum miqdordagi argumentlarni uzatish imkonini beradi.",
                "*args nomlangan argumentlarni lug‘atga, **kwargs esa pozitsion argumentlarni ro‘yxatga yig‘adi",
                "*args faqat bitta argumentni, **kwargs esa faqat ikkita argumentni qabul qiladi",
                "Ular faqat sinflar ichida ishlatiladi va oddiy funksiyalarda qo‘llanilmaydi",
                "*args ixtiyoriy miqdordagi pozitsion argumentlarni tuple sifatida, **kwargs esa nomlangan argumentlarni dict sifatida yig‘adi"));

        return list;
    }
}

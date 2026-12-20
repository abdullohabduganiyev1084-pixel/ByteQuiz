package com.example.bytequiz;

import java.util.ArrayList;
import java.util.List;

/** ByteQuiz: algoritmlar, veb dasturlash va ma’lumotlar bazasi bo‘yicha 50 ta savol. */
final class QuizDataProg2 {

    private QuizDataProg2() {
    }

    static List<Question> questions() {
        List<Question> list = new ArrayList<>(50);

        // Algoritmlar: 15 ta savol (4 boshlang‘ich, 6 o‘rta, 5 yuqori)
        list.add(QuizData.q(
                QuizData.CATEGORY_ALGO,
                "Algoritm xossalari",
                QuizData.DIFF_EASY,
                "Algoritmning muhim xossalaridan biri — diskretlik. Bu nimani anglatadi?",
                1,
                "Diskretlik algoritmning chekli sondagi aniq va ketma-ket qadamlardan iborat ekanligini bildiradi. Cheklilik xossasi esa algoritm chekli qadamdan keyin albatta tugashini talab qiladi.",
                "Algoritm har doim eng qisqa kod bilan yozilishi kerak",
                "Algoritm chekli sondagi aniq qadamlardan iborat bo‘lishi kerak",
                "Algoritm faqat sonlar bilan ishlashi kerak",
                "Algoritm bir nechta muallif tomonidan yozilishi kerak"));
        list.add(QuizData.q(
                QuizData.CATEGORY_ALGO,
                "Stack",
                QuizData.DIFF_EASY,
                "Stack (stek) ma’lumotlar tuzilmasi qaysi tartibda ishlaydi?",
                2,
                "Stack ga elementlar oxiridan qo‘shiladi va yana oxiridan olinadi, ya’ni oxirgi kirgan element birinchi chiqadi (LIFO). Birinchi kirgan — birinchi chiqadi (FIFO) tartibi esa queue (navbat) uchun xosdir.",
                "Birinchi kirgan — birinchi chiqadi (FIFO)",
                "Tasodifiy tartibda",
                "Oxirgi kirgan — birinchi chiqadi (LIFO)",
                "Kalit bo‘yicha saralangan tartibda"));
        list.add(QuizData.q(
                QuizData.CATEGORY_ALGO,
                "Chiziqli qidiruv",
                QuizData.DIFF_EASY,
                "Chiziqli qidiruv (linear search) qanday ishlaydi?",
                0,
                "Chiziqli qidiruv elementlarni boshidan oxirigacha birma-bir tekshiradi va eng yomon holatda O(n) vaqt oladi. U saralanmagan massivda ham ishlay oladi, binar qidiruv esa faqat saralangan massivda qo‘llaniladi.",
                "Elementlarni boshidan oxirigacha birma-bir tekshiradi",
                "Massivni ikkiga bo‘lib, faqat o‘rtasini tekshiradi",
                "Elementlarni saralab, keyin indeks bo‘yicha oladi",
                "Faqat saralangan massivda ishlay oladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_ALGO,
                "Big-O murakkablik",
                QuizData.DIFF_EASY,
                "Algoritm murakkabligi O(1) bo‘lsa, bu nimani anglatadi?",
                3,
                "O(1) doimiy vaqtni bildiradi: bajarilish vaqti kirish ma’lumotlari hajmiga bog‘liq bo‘lmaydi. Massivdan indeks orqali element olish yoki hash-jadvaldan o‘rtacha qiymat olish shunga misol bo‘ladi.",
                "Algoritm bir sutka ichida bajarilishi shart",
                "Algoritm faqat bitta element bilan ishlay oladi",
                "Algoritm hech qanday xotira talab qilmaydi",
                "Bajarilish vaqti kirish hajmidan qat’i nazar doimiy bo‘ladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_ALGO,
                "Binar qidiruv",
                QuizData.DIFF_MEDIUM,
                "Binar qidiruvdan foydalanish uchun massivga qanday talab qo‘yiladi?",
                1,
                "Binar qidiruv har qadamda o‘rtadagi element bilan solishtirib, keraksiz yarimni tashlab yuboradi; bu faqat saralangan massivda to‘g‘ri ishlaydi. Natijada qidiruv O(log n) vaqt oladi.",
                "Massivda faqat musbat sonlar bo‘lishi kerak",
                "Massiv saralangan bo‘lishi kerak",
                "Massiv uzunligi 2 ning darajasi bo‘lishi kerak",
                "Massivda takrorlanuvchi elementlar bo‘lmasligi shart"));
        list.add(QuizData.q(
                QuizData.CATEGORY_ALGO,
                "Queue",
                QuizData.DIFF_MEDIUM,
                "Queue (navbat) tuzilmasiga qaysi amallar xos?",
                3,
                "Navbat FIFO tamoyilida ishlaydi: birinchi qo‘shilgan element birinchi bo‘lib chiqadi, shuning uchun qo‘shish oxirida (enqueue), olish esa boshida (dequeue) bajariladi. Push va pop esa stack amallari hisoblanadi.",
                "Push — oxiriga qo‘shish, pop — oxiridan olish (LIFO)",
                "Faqat qidiruv va saralash amallari",
                "Insert — o‘rtasiga qo‘shish, delete — o‘rtasidan o‘chirish",
                "Enqueue — oxiriga qo‘shish, dequeue — boshidan olish (FIFO)"));
        list.add(QuizData.q(
                QuizData.CATEGORY_ALGO,
                "Bog‘langan ro‘yxat",
                QuizData.DIFF_MEDIUM,
                "Bog‘langan ro‘yxat (linked list) ning oddiy massivdan asosiy farqi nimada?",
                0,
                "Bog‘langan ro‘yxat tugunlardan iborat bo‘lib, har bir tugun keyingi tugunga havolani saqlaydi va ular xotiraning turli joylarida yotishi mumkin. Shu sababli indeks bo‘yicha murojaat O(n) vaqt oladi, lekin ma’lum tugundan keyin yangi element qo‘shish oson bajariladi.",
                "Elementlar xotiraning turli joylarida saqlanib, bir-biri bilan havolalar orqali bog‘lanadi",
                "Elementlarga har doim indeks orqali O(1) vaqtda murojaat qilinadi",
                "Unda element qo‘shish umuman mumkin emas",
                "U faqat sonlarni saqlay oladi, satrlarni emas"));
        list.add(QuizData.q(
                QuizData.CATEGORY_ALGO,
                "Binar qidiruv daraxti",
                QuizData.DIFF_MEDIUM,
                "Binar qidiruv daraxti (BST) uchun qaysi qoida to‘g‘ri?",
                2,
                "BST da har bir tugunning chap qismidagi barcha qiymatlar undan kichik, o‘ng qismidagilar esa undan katta bo‘ladi. Bu xossa qidiruv, qo‘shish va o‘chirishni o‘rtacha O(log n) vaqtda bajarish imkonini beradi.",
                "Har bir tugunning faqat bitta bolasi bo‘lishi mumkin",
                "Chap va o‘ng bolalar qiymati har doim teng bo‘lishi kerak",
                "Har bir tugunning chap qismidagi barcha qiymatlar undan kichik, o‘ng qismidagilar esa undan katta bo‘ladi",
                "Daraxtdagi barcha tugunlar bir xil qiymatga ega bo‘lishi kerak"));
        list.add(QuizData.q(
                QuizData.CATEGORY_ALGO,
                "Bubble sort",
                QuizData.DIFF_MEDIUM,
                "Bubble sort algoritmi haqida qaysi fikr to‘g‘ri?",
                1,
                "Bubble sort qo‘shni elementlarni solishtirib, ularni o‘rin almashtiradi va har bir to‘liq o‘tishda eng katta element massiv oxiriga suriladi. Uning o‘rtacha va eng yomon holatdagi murakkabligi O(n^2) bo‘lib, qo‘shimcha xotira talab qilmaydi.",
                "U massivni har doim O(n log n) vaqtda saralaydi",
                "U qo‘shni elementlarni solishtirib, o‘rin almashtiradi va har bir to‘liq o‘tishda eng katta element oxiriga suriladi",
                "U faqat bitta elementli massivlarni saralay oladi",
                "U saralash uchun qo‘shimcha O(n) xotira talab qiladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_ALGO,
                "Hash-jadval",
                QuizData.DIFF_MEDIUM,
                "Hash-jadval (hash table) da o‘rtacha holatda qidiruv, qo‘shish va o‘chirish amallarining murakkabligi qanday?",
                3,
                "Xesh-funksiya kalitni to‘g‘ridan-to‘g‘ri massiv indeksiga aylantiradi, shuning uchun o‘rtacha holatda bu amallar O(1) vaqt oladi. To‘qnashuvlar (collision) ko‘payib ketsa, eng yomon holatda vaqt O(n) gacha yomonlashishi mumkin.",
                "O(n)",
                "O(log n)",
                "O(n log n)",
                "O(1)"));
        list.add(QuizData.q(
                QuizData.CATEGORY_ALGO,
                "Merge sort va quick sort",
                QuizData.DIFF_HARD,
                "Merge sort va quick sort algoritmlarining o‘rtacha murakkabligi qanday?",
                2,
                "Merge sort massivni doim teng ikkiga bo‘lib, har doim O(n log n) vaqt kafolatlaydi, ammo qo‘shimcha O(n) xotira talab qiladi. Quick sort ham o‘rtacha O(n log n) vaqtda ishlaydi, lekin notekis bo‘linishlarda eng yomon holatda O(n^2) ga tushishi mumkin.",
                "Ikkalasi ham O(n^2)",
                "Merge sort O(n), quick sort O(log n)",
                "Ikkalasi ham o‘rtacha O(n log n)",
                "Merge sort O(n log n), quick sort har doim O(n)"));
        list.add(QuizData.q(
                QuizData.CATEGORY_ALGO,
                "Quick sort",
                QuizData.DIFF_HARD,
                "Quick sort qaysi holatda eng yomon O(n^2) murakkablikka tushib qoladi?",
                0,
                "Quick sort da bo‘linish sifati tayanch (pivot) tanloviga bog‘liq: agar pivot har safar eng kichik yoki eng katta element bo‘lib qolsa, bo‘linishlar juda notekis bo‘ladi va rekursiya chuqurligi n ga yetadi. Teng (masalan, o‘rtacha) bo‘linishlarda esa murakkablik O(n log n) bo‘lib qoladi.",
                "Tayanch (pivot) element har safar massivning eng kichik yoki eng katta elementi bo‘lib qolganda",
                "Massivda barcha elementlar har xil bo‘lganda",
                "Qo‘shimcha xotira umuman ajratilmaganda",
                "Har bir bo‘linishda massiv teng ikkiga bo‘linganda"));
        list.add(QuizData.q(
                QuizData.CATEGORY_ALGO,
                "Graf: BFS va DFS",
                QuizData.DIFF_HARD,
                "Grafda BFS (kenglik bo‘yicha qidiruv) va DFS (chuqurlik bo‘yicha qidiruv) orasidagi farq nimada?",
                1,
                "BFS navbat (queue) yordamida boshlang‘ich tugundan uzoqlik bo‘yicha qatlamma-qatlam kezadi va vaznsiz grafdagi eng qisqa yo‘lni topadi. DFS esa stack yoki rekursiya yordamida imkon qadar chuqurroq borib, keyin orqaga qaytadi.",
                "BFS faqat yo‘naltirilgan grafda, DFS esa faqat yo‘naltirilmagan grafda ishlaydi",
                "BFS navbat (queue) yordamida qatlamma-qatlam, DFS esa stack yoki rekursiya yordamida imkon qadar chuqurroq yuradi",
                "BFS vaznsiz grafda eng qisqa yo‘lni topa olmaydi, DFS esa har doim topadi",
                "Ikkalasi bir xil tartibda ishlaydi, faqat nomi farq qiladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_ALGO,
                "Dinamik dasturlash",
                QuizData.DIFF_HARD,
                "Dinamik dasturlashni ochko‘z (greedy) algoritmlardan ajratib turuvchi asosiy xususiyat nima?",
                2,
                "Dinamik dasturlash masalani kichik qism masalalarga bo‘lib, ularning yechimlarini jadvalda yoki memolash orqali saqlaydi va qayta ishlatadi; bu odatda global optimal yechimni kafolatlaydi. Ochko‘z algoritm esa har qadamda faqat mahalliy eng yaxshi tanlovni qiladi.",
                "U har qadamda faqat mahalliy eng yaxshi tanlovni amalga oshiradi",
                "U hech qachon rekursiya yoki jadvallashdan foydalanmaydi",
                "U kichik qism masalalar yechimlarini saqlab, ularni qayta ishlatadi va odatda optimal yechimni kafolatlaydi",
                "U faqat saralash masalalarida qo‘llaniladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_ALGO,
                "Ochko‘z algoritmlar",
                QuizData.DIFF_HARD,
                "Ochko‘z (greedy) algoritm haqida qaysi fikr to‘g‘ri?",
                3,
                "Ochko‘z algoritm har qadamda mahalliy jihatdan eng foydali variantni tanlaydi va odatda tez ishlaydi. Biroq bu tanlov har doim global optimal yechimga olib kelavermaydi, shuning uchun uning to‘g‘riligi har bir masala uchun alohida isbotlanadi.",
                "U barcha variantlarni to‘liq ko‘rib chiqib, kafolatlangan optimal yechim topadi",
                "U faqat rekursiv masalalarni yechish uchun mo‘ljallangan",
                "U har doim O(1) vaqtda ishlaydi",
                "U har qadamda mahalliy eng foydali variantni tanlaydi, lekin bu har doim global optimal yechimga olib kelmasligi mumkin"));

        // Veb dasturlash: 15 ta savol (5 boshlang‘ich, 6 o‘rta, 4 yuqori)
        list.add(QuizData.q(
                QuizData.CATEGORY_WEB,
                "HTML teglari va atributlari",
                QuizData.DIFF_EASY,
                "HTML da boshqa sahifaga yoki manzilga havola yaratish uchun qaysi teg va atribut ishlatiladi?",
                0,
                "a tegining href atributi havola manzilini belgilaydi va foydalanuvchi shu elementni bosganda yangi manzilga o‘tadi. img tegi rasmni joylashtirish uchun, link tegi esa odatda tashqi CSS fayllarni ulash uchun xizmat qiladi.",
                "a tegi va href atributi",
                "img tegi va src atributi",
                "link tegi va rel atributi",
                "p tegi va id atributi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_WEB,
                "Semantik HTML",
                QuizData.DIFF_EASY,
                "Quyidagi teglardan qaysi biri semantik HTML ga misol bo‘ladi?",
                2,
                "header tegi sahifa yoki bo‘limning sarlavha qismini ifodalab, uning ma’nosini brauzer va qidiruv tizimlariga tushuntiradi. div va span semantik ma’no bermaydigan umumiy konteynerlar, b esa faqat matnni qalinlashtiradi.",
                "div",
                "span",
                "header",
                "b"));
        list.add(QuizData.q(
                QuizData.CATEGORY_WEB,
                "CSS selektorlari",
                QuizData.DIFF_EASY,
                "CSS da id atributi bilan belgilangan elementni tanlash uchun qaysi selektor ishlatiladi?",
                1,
                "# belgisi id selektorini bildiradi va bir xil id sahifada faqat bir marta ishlatilishi kerak. Nuqta bilan boshlanadigan selektor esa class atributiga mos elementlarni tanlaydi.",
                ".belgi",
                "#belgi",
                "belgi",
                "*belgi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_WEB,
                "JavaScript: let va const",
                QuizData.DIFF_EASY,
                "JavaScript da qiymati keyinchalik qayta tayinlanmaydigan o‘zgaruvchi qaysi kalit so‘z bilan e’lon qilinadi?",
                3,
                "const bilan e’lon qilingan o‘zgaruvchiga qayta qiymat berib bo‘lmaydi, garchi u obyekt yoki massiv bo‘lsa, ichki tarkibini o‘zgartirish mumkin. let va var esa qayta tayinlashga ruxsat beradi.",
                "var",
                "let",
                "static",
                "const"));
        list.add(QuizData.q(
                QuizData.CATEGORY_WEB,
                "HTTP status kodlari",
                QuizData.DIFF_EASY,
                "HTTP 404 status kodi nimani anglatadi?",
                1,
                "4xx kodlari mijoz tomonidagi xatolarni bildiradi; 404 esa aynan so‘ralgan resurs topilmaganini anglatadi. 500 kodi serverdagi ichki xatolikni, 403 esa kirish taqiqlanganini bildiradi.",
                "So‘rov muvaffaqiyatli bajarildi",
                "So‘ralgan resurs serverda topilmadi",
                "Serverda ichki xatolik yuz berdi",
                "Resursga kirish taqiqlangan"));
        list.add(QuizData.q(
                QuizData.CATEGORY_WEB,
                "CSS box model",
                QuizData.DIFF_MEDIUM,
                "CSS box model qaysi qismlardan iborat (markazdan tashqariga qarab)?",
                2,
                "Box model markazda kontent (content), undan keyin ichki bo‘shliq (padding), chegara (border) va eng tashqarida tashqi bo‘shliq (margin) dan iborat. Shu qatlamlar elementning umumiy o‘lchamini aniqlaydi.",
                "margin, border, padding, content",
                "width, height, color, font",
                "content, padding, border, margin",
                "header, main, footer, aside"));
        list.add(QuizData.q(
                QuizData.CATEGORY_WEB,
                "Flexbox",
                QuizData.DIFF_MEDIUM,
                "CSS Flexbox da elementlarni asosiy o‘q bo‘ylab tekislash uchun qaysi xossa ishlatiladi?",
                0,
                "justify-content elementlarni asosiy o‘q bo‘ylab taqsimlaydi va tekislaydi; flex-direction gorizontal bo‘lsa, bu o‘q gorizontal bo‘ladi. align-items esa ko‘ndalang o‘q bo‘ylab tekislash uchun ishlatiladi.",
                "justify-content",
                "align-items",
                "flex-direction",
                "flex-wrap"));
        list.add(QuizData.q(
                QuizData.CATEGORY_WEB,
                "JavaScript va DOM",
                QuizData.DIFF_MEDIUM,
                "JavaScript da tugma bosilganda ishlaydigan hodisani (event) qanday ulash mumkin?",
                3,
                "addEventListener hodisa nomini (masalan, click) va u yuz berganda chaqiriladigan funksiyani qabul qiladi. querySelector faqat elementni topadi, lekin unga hodisa ishlovchisini ulamaydi.",
                "document.createElement orqali",
                "JSON.parse orqali",
                "querySelector orqali",
                "addEventListener metodidan foydalanib"));
        list.add(QuizData.q(
                QuizData.CATEGORY_WEB,
                "HTTP metodlari va REST",
                QuizData.DIFF_MEDIUM,
                "REST API da mavjud resursni to‘liq yangilash uchun odatda qaysi HTTP metodi ishlatiladi?",
                1,
                "REST da GET ma’lumot o‘qish, POST yangi resurs yaratish, PUT resursni to‘liq yangilash yoki almashtirish, PATCH qisman yangilash va DELETE o‘chirish uchun ishlatiladi.",
                "GET",
                "PUT",
                "DELETE",
                "HEAD"));
        list.add(QuizData.q(
                QuizData.CATEGORY_WEB,
                "JSON",
                QuizData.DIFF_MEDIUM,
                "JSON formati haqida qaysi fikr to‘g‘ri?",
                2,
                "JSON yengil matnli almashinuv formati bo‘lib, obyektlar, massivlar, satrlar, sonlar, mantiqiy qiymatlar va null dan foydalanadi. Kalitlar ikkilamchi qo‘shtirnoq ichida yoziladi, izohlar esa standart JSON da qo‘llab-quvvatlanmaydi.",
                "JSON da izohlar (comment) yozish standart tomonidan to‘liq qo‘llab-quvvatlanadi",
                "JSON kalitlari har doim bir qo‘shtirnoq ichida yozilishi shart",
                "JSON kalit-qiymat juftliklari, massivlar, satrlar, sonlar, true, false va null qiymatlarini qo‘llab-quvvatlaydi",
                "JSON faqat binar ma’lumotlarni uzatish uchun ishlatiladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_WEB,
                "Responsive dizayn",
                QuizData.DIFF_MEDIUM,
                "Veb sahifani turli ekran o‘lchamlariga moslashuvchan qilish uchun HTML da qaysi meta teg ishlatiladi?",
                1,
                "viewport meta tegi sahifa kengligini qurilma ekraniga moslashtiradi va mobil brauzerlarga to‘g‘ri masshtablash imkonini beradi. U media so‘rovlar bilan birgalikda responsive dizaynning asosini tashkil qiladi.",
                "charset meta tegi",
                "viewport meta tegi",
                "description meta tegi",
                "refresh meta tegi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_WEB,
                "CSS specificity",
                QuizData.DIFF_HARD,
                "Quyidagi CSS selektorlaridan qaysi biri eng yuqori specificity (ustuvorlik) ga ega?",
                1,
                "Specificity id, class (yoki atribut hamda psevdo-klass) va element selektorlari soni bo‘yicha hisoblanadi. #main .card bitta id va bitta class ga ega, qolgan variantlarda esa id yo‘q, shuning uchun u ustun turadi.",
                "div.card",
                "#main .card",
                ".card.active",
                "div p"));
        list.add(QuizData.q(
                QuizData.CATEGORY_WEB,
                "Cookie va session",
                QuizData.DIFF_HARD,
                "Cookie va server session orasidagi farqni to‘g‘ri ko‘rsating.",
                2,
                "Cookie brauzerda kichik hajmda (odatda 4 KB gacha) saqlanadi va har bir so‘rovda serverga yuboriladi. Session ma’lumotlari serverda saqlanib, mijozga faqat session identifikatori uzatiladi, bu esa maxfiy ma’lumotlarni brauzerga chiqarmaslikka yordam beradi.",
                "Cookie ma’lumotlari faqat server xotirasida saqlanadi, session esa faqat brauzerda",
                "Session ma’lumotlari brauzerda saqlanadi va har so‘rovda serverga yuboriladi, cookie esa serverda qoladi",
                "Cookie brauzerda saqlanadi va har so‘rovda serverga yuboriladi; session ma’lumotlari esa asosan serverda saqlanib, brauzerda faqat session identifikatori (cookie) saqlanadi",
                "Cookie va session bir xil narsa, ularning yagona farqi nomida"));
        list.add(QuizData.q(
                QuizData.CATEGORY_WEB,
                "CORS",
                QuizData.DIFF_HARD,
                "CORS (Cross-Origin Resource Sharing) nima maqsadda ishlatiladi?",
                3,
                "Brauzerlar xavfsizlik maqsadida same-origin siyosatini qo‘llaydi va boshqa domenga so‘rovlarni cheklaydi. CORS serverning maxsus HTTP sarlavhalari orqali qaysi domenlarga ruxsat berilganini bildiradi.",
                "Saytni qidiruv tizimlarida yuqoriroq chiqarish uchun",
                "Brauzerdagi cookie larni butunlay o‘chirish uchun",
                "CSS uslublarini boshqa fayldan yuklashni taqiqlash uchun",
                "Bir domendagi sahifaga boshqa domendagi resurslarga xavfsiz so‘rov yuborishga ruxsat berish yoki uni cheklash uchun"));
        list.add(QuizData.q(
                QuizData.CATEGORY_WEB,
                "Frontend va backend",
                QuizData.DIFF_HARD,
                "Frontend va backend orasidagi farqni eng to‘g‘ri tavsiflang.",
                0,
                "Frontend mijoz (brauzer) tomonida ishlaydi va foydalanuvchi interfeysini taqdim etadi. Backend serverda ishlab, biznes-mantiq, ma’lumotlarni saqlash va API larni boshqaradi; ular odatda HTTP so‘rovlari orqali bog‘lanadi.",
                "Frontend foydalanuvchi ko‘radigan va o‘zaro aloqada bo‘ladigan qism (HTML, CSS, JavaScript), backend esa server tomondagi mantiq, ma’lumotlar bazasi va API larni boshqaradi",
                "Frontend faqat ma’lumotlar bazasi bilan ishlaydi, backend esa faqat dizayn bilan",
                "Frontend serverda, backend esa brauzerda bajariladi",
                "Frontend va backend bir xil narsa, ular faqat turli kompaniyalarda ishlatiladi"));

        // Ma’lumotlar bazasi: 20 ta savol (5 boshlang‘ich, 9 o‘rta, 6 yuqori)
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "Relyatsion model",
                QuizData.DIFF_EASY,
                "Relyatsion ma’lumotlar bazasida ma’lumotlar qanday saqlanadi?",
                1,
                "Relyatsion modelda ma’lumotlar jadvallar (munosabatlar) ko‘rinishida saqlanadi: qatorlar yozuvlarga, ustunlar esa atributlarga mos keladi. Jadvallar o‘zaro kalitlar orqali bog‘lanishi mumkin.",
                "Faqat matnli fayllar ko‘rinishida",
                "Jadvallar (munosabatlar) ko‘rinishida, qatorlar va ustunlardan iborat",
                "Daraxt ko‘rinishidagi tugunlarda",
                "Faqat kalit-qiymat juftliklarida"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "PRIMARY KEY",
                QuizData.DIFF_EASY,
                "Jadvaldagi PRIMARY KEY (asosiy kalit) ning asosiy vazifasi nima?",
                2,
                "Asosiy kalit har bir qatorni yagona tarzda aniqlaydi, uning qiymati takrorlanmaydi va NULL bo‘lmaydi. U bir yoki bir nechta ustundan tashkil topishi mumkin.",
                "Jadvaldagi barcha ustunlarni bitta ustunga birlashtirish",
                "Faqat takrorlanuvchi qiymatlarni saqlash",
                "Har bir qatorni noyob tarzda aniqlash va NULL qiymatga yo‘l qo‘ymaslik",
                "Jadvalni avtomatik ravishda o‘chirib tashlash"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "SELECT va FROM",
                QuizData.DIFF_EASY,
                "Jadvaldan barcha ustunlar va qatorlarni tanlash uchun qaysi SQL so‘rovi ishlatiladi?",
                0,
                "SELECT ustunlarni tanlaydi, * belgisi barcha ustunlarni bildiradi, FROM esa manba jadvalni ko‘rsatadi. Faqat ayrim ustunlarni olish uchun * o‘rniga ularning nomlari yoziladi.",
                "SELECT * FROM jadval",
                "GET ALL FROM jadval",
                "SHOW * IN jadval",
                "FETCH jadval ALL"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "CREATE TABLE",
                QuizData.DIFF_EASY,
                "SQL da yangi jadval yaratish uchun qaysi buyruq ishlatiladi?",
                3,
                "CREATE TABLE buyrug‘i ustunlar nomi va turlarini ko‘rsatgan holda yangi jadval hosil qiladi. INSERT esa jadvalga yangi qator qo‘shish uchun ishlatiladi.",
                "MAKE TABLE",
                "INSERT TABLE",
                "NEW TABLE",
                "CREATE TABLE"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "Agregat funksiyalar",
                QuizData.DIFF_EASY,
                "SQL da jadvaldagi yozuvlar sonini sanash uchun qaysi agregat funksiya ishlatiladi?",
                2,
                "COUNT() yozuvlar yoki NULL bo‘lmagan qiymatlar sonini qaytaradi. SUM() yig‘indini, AVG() o‘rtacha qiymatni, MAX() esa eng katta qiymatni hisoblaydi.",
                "SUM()",
                "AVG()",
                "COUNT()",
                "MAX()"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "WHERE",
                QuizData.DIFF_MEDIUM,
                "SQL so‘rovida qatorlarni ma’lum shart bo‘yicha filtrlash uchun qaysi band ishlatiladi?",
                1,
                "WHERE sharti har bir qatorga qo‘llaniladi va faqat shartni qanoatlantirgan qatorlar natijaga kiradi. ORDER BY esa natijani saralaydi, GROUP BY esa qatorlarni guruhlarga birlashtiradi.",
                "ORDER BY",
                "WHERE",
                "GROUP BY",
                "LIMIT"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "ORDER BY",
                QuizData.DIFF_MEDIUM,
                "SELECT * FROM mahsulotlar ORDER BY narx DESC so‘rovi natijani qanday tartibda qaytaradi?",
                3,
                "ORDER BY ustun qiymati bo‘yicha saralaydi, DESC esa kamayish tartibini bildiradi. O‘sish tartibi uchun ASC yoziladi yoki yo‘nalish umuman ko‘rsatilmaydi, chunki u sukut bo‘yicha qo‘llaniladi.",
                "Narx bo‘yicha o‘sish tartibida (arzonidan qimmatiga)",
                "Mahsulot nomi bo‘yicha alifbo tartibida",
                "Tasodifiy tartibda",
                "Narx bo‘yicha kamayish tartibida (eng qimmatidan arzoniga)"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "INSERT",
                QuizData.DIFF_MEDIUM,
                "Jadvalga yangi qator qo‘shish uchun qaysi SQL buyrug‘i ishlatiladi?",
                0,
                "INSERT INTO buyrug‘i jadval nomi, ustunlar va ularga mos qiymatlarni ko‘rsatish orqali yangi yozuv qo‘shadi. UPDATE mavjud yozuvlarni o‘zgartiradi, DELETE esa ularni o‘chiradi.",
                "INSERT INTO",
                "UPDATE",
                "ALTER TABLE",
                "ADD ROW"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "UPDATE",
                QuizData.DIFF_MEDIUM,
                "Jadvaldagi mavjud yozuvlarni o‘zgartirish uchun qaysi buyruq ishlatiladi va WHERE bandi nega muhim?",
                2,
                "UPDATE jadval SET ustun = qiymat WHERE shart ko‘rinishida ishlatiladi. WHERE sharti tushirib qoldirilsa, jadvaldagi barcha yozuvlarga yangi qiymat yozib chiqiladi.",
                "DELETE; WHERE bo‘lmasa hech narsa o‘zgarmaydi",
                "INSERT; WHERE yangi qatorning o‘rnini belgilaydi",
                "UPDATE; WHERE bo‘lmasa jadvaldagi barcha qatorlar o‘zgarib ketadi",
                "SELECT; WHERE faqat saralash uchun kerak bo‘ladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "NULL",
                QuizData.DIFF_MEDIUM,
                "SQL da NULL qiymati nimani anglatadi?",
                1,
                "NULL qiymat yo‘qligini yoki noma’lumligini bildiradi va u 0 yoki bo‘sh satrga teng emas. NULL bilan solishtirishda = o‘rniga IS NULL yoki IS NOT NULL operatorlari ishlatiladi.",
                "Bo‘sh satrni yoki nol sonini",
                "Noma’lum yoki mavjud bo‘lmagan qiymatni (bo‘shliq emas)",
                "Jadvaldagi barcha ustunlar yig‘indisini",
                "Xatolik yuz berganda qaytariladigan kodni"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "UNIQUE",
                QuizData.DIFF_MEDIUM,
                "SQL da UNIQUE cheklovi nimani ta’minlaydi?",
                3,
                "UNIQUE ustundagi yoki ustunlar guruhidagi barcha qiymatlarning takrorlanmasligini ta’minlaydi. PRIMARY KEY dan farqli ravishda u odatda NULL qiymatlarga ruxsat beradi, shuning uchun NULL ni taqiqlash uchun NOT NULL ham qo‘shiladi.",
                "Ustundagi barcha qiymatlar musbat son bo‘lishini",
                "Har bir qator uchun yangi birlamchi kalit yaratilishini",
                "Ustundagi qiymatlar hech qachon NULL bo‘lmasligini",
                "Ustundagi (yoki ustunlar guruhidagi) barcha qiymatlar takrorlanmasligini, biroq NULL qiymatlarga ruxsat berilishini"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "INNER JOIN va LEFT JOIN",
                QuizData.DIFF_MEDIUM,
                "INNER JOIN va LEFT JOIN orasidagi farq nimada?",
                2,
                "INNER JOIN faqat ikkala jadvalda mos yozuvlar mavjud bo‘lgan juftliklarni qaytaradi. LEFT JOIN esa chap jadvalning barcha qatorlarini saqlab qoladi va o‘ng jadvalda moslik topilmasa, uning ustunlari uchun NULL qo‘yadi.",
                "INNER JOIN chap jadvalning barcha qatorlarini qaytaradi, LEFT JOIN esa faqat mos kelganlarini",
                "Ikkalasi bir xil natija beradi, faqat sintaksisi farq qiladi",
                "INNER JOIN faqat ikkala jadvalda mos yozuvlarni qaytaradi; LEFT JOIN chap jadvalning barcha qatorlarini, o‘ngdan moslik bo‘lmasa NULL bilan qaytaradi",
                "LEFT JOIN faqat o‘ng jadvaldagi barcha qatorlarni qaytaradi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "GROUP BY va HAVING",
                QuizData.DIFF_MEDIUM,
                "SQL da GROUP BY bilan birgalikda guruhlarni filtrlash uchun qaysi band ishlatiladi?",
                1,
                "WHERE guruhlashdan oldin alohida qatorlarni filtrlaydi, HAVING esa guruhlashdan keyin hosil bo‘lgan guruhlarga shart qo‘yadi. Masalan, HAVING COUNT(*) > 5 kabi yozuv faqat beshdan ortiq yozuvi bor guruhlarni qoldiradi.",
                "WHERE",
                "HAVING",
                "ORDER BY",
                "LIMIT"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "Subquery",
                QuizData.DIFF_MEDIUM,
                "SQL da ichki (subquery) so‘rov nima?",
                0,
                "Subquery boshqa SQL so‘rovi ichida qavslar ichida yoziladigan so‘rovdir. Uning natijasi tashqi so‘rovda bitta qiymat yoki qiymatlar to‘plami sifatida IN, EXISTS yoki taqqoslash operatorlari bilan ishlatiladi.",
                "Boshqa SQL so‘rovi ichida joylashgan va odatda WHERE yoki FROM bandida ishlatiladigan so‘rov",
                "Faqat CREATE TABLE buyrug‘i bilan yaratiladigan yangi jadval",
                "Jadval ustunlarini qayta nomlaydigan buyruq",
                "Bir vaqtning o‘zida bir nechta foydalanuvchini yaratadigan so‘rov"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "FOREIGN KEY",
                QuizData.DIFF_HARD,
                "FOREIGN KEY (tashqi kalit) ning vazifasi nima?",
                2,
                "Tashqi kalit bir jadvaldagi ustun yoki ustunlar guruhini boshqa jadvalning birlamchi kalitiga bog‘laydi va referensial yaxlitlikni ta’minlaydi. U bog‘langan jadvalda mavjud bo‘lmagan qiymat kiritilishiga yo‘l qo‘ymaydi.",
                "U jadvaldagi barcha matnli ustunlarni avtomatik indekslaydi",
                "U har bir so‘rov natijasini saralab beradi",
                "U bir jadvaldagi yozuvni boshqa jadvalning birlamchi kalitiga bog‘lab, referensial yaxlitlikni ta’minlaydi",
                "U jadvaldagi takroriy qatorlarni avtomatik o‘chirib tashlaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "Normalizatsiya (3NF)",
                QuizData.DIFF_HARD,
                "Uchinchi normal forma (3NF) ga o‘tish uchun qaysi shart bajarilishi kerak?",
                1,
                "1NF atomik qiymatlarni va takrorlanuvchi guruhlarning yo‘qligini talab qiladi, 2NF esa kalit bo‘lmagan ustunlarning butun kalitga to‘liq bog‘liqligini ta’minlaydi. 3NF da esa tranzitiv bog‘liqliklar, ya’ni kalit bo‘lmagan ustunning boshqa kalit bo‘lmagan ustunga bog‘liqligi bartaraf etiladi.",
                "Jadvalda takrorlanuvchi guruhlar bo‘lmasligi va har bir katakda bitta atomik qiymat saqlanishi",
                "Jadval 2NF da bo‘lishi va kalit bo‘lmagan har bir ustun faqat kalitga bog‘liq bo‘lib, boshqa kalit bo‘lmagan ustunga bog‘liq bo‘lmasligi",
                "Jadvalning barcha ustunlari birlamchi kalit tarkibiga kirishi",
                "Jadvalda hech qanday tashqi kalit bo‘lmasligi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "Indekslar",
                QuizData.DIFF_HARD,
                "Ma’lumotlar bazasida indeks (index) qo‘shishning asosiy foydasi va narxi nimada?",
                3,
                "Indeks odatda B-daraxt ko‘rinishida quriladi va qidiruv hamda saralashni sezilarli tezlashtiradi. Biroq u qo‘shimcha disk xotirasini egallaydi va har bir INSERT, UPDATE hamda DELETE amalida indeksni ham yangilash kerak bo‘lgani uchun yozish amallarini sekinlashtiradi.",
                "Barcha so‘rovlarni O(1) vaqtga tezlashtiradi va xotira sarflamaydi",
                "Jadvaldagi ma’lumotlarni siqib, uning hajmini kamaytiradi",
                "Faqat NULL qiymatlarni saqlash uchun ishlatiladi",
                "Qidiruv va saralashni tezlashtiradi, lekin qo‘shimcha xotira talab qiladi va yozish amallarini sekinlashtiradi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "Tranzaksiyalar va ACID",
                QuizData.DIFF_HARD,
                "Tranzaksiyaning ACID xossalaridan biri — izolyatsiyalanganlik (Isolation). Bu nimani anglatadi?",
                0,
                "Isolation bir vaqtda bajarilayotgan tranzaksiyalar bir-birining oraliq va tasdiqlanmagan natijalarini ko‘rmasligini ta’minlaydi. Atomicity tranzaksiyaning hammasi yoki hech narsa bajarilmasligini, Durability esa tasdiqlangan o‘zgarishlar doimiy saqlanishini bildiradi.",
                "Bir vaqtda bajarilayotgan tranzaksiyalar bir-birining oraliq natijalarini ko‘rmasligi va natijalar chalkashmasligi",
                "Tranzaksiya muvaffaqiyatli tugagach, o‘zgarishlar doimiy saqlanib qolishi",
                "Tranzaksiya yoki to‘liq bajarilishi yoki umuman bajarilmasligi",
                "Tranzaksiya faqat jadval cheklovlariga mos ma’lumotlarni yozishi va buzilgan cheklovlarni rad etishi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "VIEW",
                QuizData.DIFF_HARD,
                "SQL da VIEW (ko‘rinish) nima va u qanday afzallik beradi?",
                2,
                "VIEW saqlangan SELECT so‘roviga asoslangan virtual jadval bo‘lib, uning natijasi odatda alohida saqlanmaydi va har murojaatda so‘rov qayta bajariladi. U murakkab JOIN larni soddalashtiradi hamda foydalanuvchiga faqat ruxsat etilgan ustunlarni ko‘rsatish imkonini beradi.",
                "U ma’lumotlarni mustaqil ravishda diskda saqlovchi alohida jismoniy jadval",
                "U faqat birlamchi kalit ustunlarini ko‘rsatish uchun ishlatiladigan kalit turi",
                "U saqlangan SELECT so‘roviga asoslangan virtual jadval bo‘lib, murakkab so‘rovlarni soddalashtiradi va ayrim ustunlarni yashirish imkonini beradi",
                "U tranzaksiyalarni avtomatik ravishda bekor qiluvchi himoya mexanizmi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_DB,
                "NoSQL va relyatsion SUBD",
                QuizData.DIFF_HARD,
                "NoSQL ma’lumotlar bazalarining relyatsion SUBD lardan asosiy farqi nimada?",
                3,
                "Relyatsion SUBD lar qat’iy sxema, jadvallar va JOIN larga tayanadi. NoSQL tizimlari esa moslashuvchan yoki sxemasiz modeldan (hujjat, kalit-qiymat, ustunli, graf) foydalanadi va gorizontal masshtablashga yaxshi moslashadi; ko‘p tizimlar tranzaksiyalarni qisman bo‘lsa ham qo‘llab-quvvatlaydi.",
                "Ular SQL tilini majburiy qo‘llaydi va faqat jadvallarda ma’lumot saqlaydi",
                "Ularda tranzaksiya va replikatsiya umuman qo‘llab-quvvatlanmaydi",
                "Ular faqat kichik hajmdagi bir foydalanuvchili tizimlar uchun mo‘ljallangan",
                "Ular ko‘pincha qat’iy jadval sxemasini talab qilmaydi, gorizontal masshtablashga moslashadi va hujjat, kalit-qiymat, ustunli yoki graf kabi modellardan foydalanadi"));

        return list;
    }
}

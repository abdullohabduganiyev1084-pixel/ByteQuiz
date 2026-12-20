package com.example.bytequiz;

import java.util.ArrayList;
import java.util.List;

/** Linux asoslari bo‘limi uchun 50 ta savol: buyruqlar, fayl tizimi, ruxsatlar va shell asoslari. */
final class QuizDataLinux1 {

    private QuizDataLinux1() {
    }

    static List<Question> questions() {
        List<Question> list = new ArrayList<>(50);

        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Linux tarixi",
                QuizData.DIFF_EASY,
                "Linux yadrosi (kernel) ning asosiy vazifasi nima?",
                1,
                "Yadro apparat bilan bevosita ishlaydi: protsessor vaqti, xotira, qurilmalar va jarayonlarni boshqaradi.",
                "Foydalanuvchi uchun grafik interfeys yaratish",
                "Apparat resurslarini boshqarish va dasturlarga xizmat ko‘rsatish",
                "Faqat veb-sahifalarni ko‘rsatish",
                "Matnli hujjatlarni tahrirlash"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Ochiq kod",
                QuizData.DIFF_EASY,
                "Linux ochiq kodli tizim degani nimani anglatadi?",
                2,
                "Ochiq kodli litsenziya manba kodini ko‘rish, o‘zgartirish va tarqatish imkonini beradi.",
                "Manba kodi yopiq va faqat ishlab chiqaruvchiga ma’lum",
                "Tizim faqat pullik litsenziya bilan sotiladi",
                "Manba kodi ochiq, uni o‘rganish va o‘zgartirish mumkin",
                "Tizim faqat serverlarda ishlaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Asosiy buyruqlar",
                QuizData.DIFF_EASY,
                "pwd buyrug‘i nima qiladi?",
                0,
                "pwd joriy ish katalogining to‘liq yo‘lini chiqaradi, shuning uchun yo‘lni yo‘qotib qo‘yish qiyin.",
                "Joriy katalogning to‘liq yo‘lini chiqaradi",
                "Yangi katalog yaratadi",
                "Faylni o‘chiradi",
                "Tizimni qayta yuklaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Navigatsiya",
                QuizData.DIFF_EASY,
                "cd / buyrug‘i qayerga olib boradi?",
                1,
                "Yolg‘iz slash belgisi fayl tizimining eng yuqori nuqtasi bo‘lgan ildiz katalogini bildiradi.",
                "Foydalanuvchining uy katalogiga",
                "Tizimning ildiz katalogiga",
                "Oxirgi kirilgan katalogga",
                "Vaqtinchalik fayllar katalogiga"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Yashirin fayllar",
                QuizData.DIFF_EASY,
                "ls -a buyrug‘ining oddiy ls dan farqi nimada?",
                2,
                "ls -a nuqta bilan boshlanadigan yashirin fayl va kataloglarni ham ro‘yxatga qo‘shadi.",
                "Fayllarni hajmi bilan ko‘rsatadi",
                "Faqat kataloglarni ko‘rsatadi",
                "Nuqta bilan boshlanadigan yashirin fayllarni ham ko‘rsatadi",
                "Fayllarni o‘chiradi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Kataloglar",
                QuizData.DIFF_EASY,
                "mkdir hisobot buyrug‘i nima yaratadi?",
                1,
                "mkdir katalog yaratadi; oddiy fayl yaratish uchun touch yoki boshqa vosita kerak bo‘ladi.",
                "hisobot nomli oddiy fayl",
                "hisobot nomli katalog",
                "hisobot nomli foydalanuvchi",
                "hisobot nomli arxiv"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Fayllar bilan ishlash",
                QuizData.DIFF_EASY,
                "cp a.txt b.txt buyrug‘i nima qiladi?",
                0,
                "cp manba faylni nusxalaydi; bu yerda a.txt ning mazmuni b.txt nomli yangi faylga ko‘chiriladi.",
                "a.txt ni b.txt nomi bilan nusxalaydi",
                "b.txt ni a.txt ustiga ko‘chiradi",
                "ikkala faylni o‘chiradi",
                "a.txt mazmunini ekranga chiqaradi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Fayllar bilan ishlash",
                QuizData.DIFF_EASY,
                "mv eski.txt yangi.txt buyrug‘i nima qiladi?",
                2,
                "mv faylni boshqa joyga ko‘chiradi yoki shu katalogda nomini o‘zgartiradi; bu yerda nom o‘zgaradi.",
                "yangi.txt dan nusxa oladi",
                "eski.txt ni o‘chiradi",
                "eski.txt ni yangi.txt nomiga o‘zgartiradi",
                "ikkala faylni birlashtiradi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Fayllar bilan ishlash",
                QuizData.DIFF_EASY,
                "rm ortiqcha.txt buyrug‘i nima qiladi?",
                3,
                "rm faylni o‘chiradi; o‘chirilgan fayl odatda savatga tushmaydi, shuning uchun ehtiyot bo‘lish kerak.",
                "ortiqcha.txt ni ochadi",
                "ortiqcha.txt dan nusxa yaratadi",
                "ortiqcha.txt hajmini ko‘rsatadi",
                "ortiqcha.txt ni o‘chiradi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Fayllar bilan ishlash",
                QuizData.DIFF_EASY,
                "touch eslatma.txt buyrug‘i odatda nima uchun ishlatiladi?",
                1,
                "touch mavjud bo‘lmagan faylni bo‘sh holda yaratadi yoki mavjud faylning o‘zgartirilgan vaqtini yangilaydi.",
                "Fayl mazmunini tahrirlash uchun",
                "Bo‘sh fayl yaratish yoki mavjud fayl vaqtini yangilash uchun",
                "Faylni siqish uchun",
                "Faylni boshqa katalogga ko‘chirish uchun"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Matn bilan ishlash",
                QuizData.DIFF_EASY,
                "cat hisobot.txt buyrug‘i nima qiladi?",
                3,
                "cat fayl mazmunini standart chiqishga, ya’ni odatda ekranga chiqaradi.",
                "Faylni tahrirlash rejimida ochadi",
                "Faylni o‘chiradi",
                "Faylni gzip bilan siqadi",
                "Faylning mazmunini ekranga chiqaradi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Foydalanuvchilar",
                QuizData.DIFF_EASY,
                "whoami buyrug‘i nimani ko‘rsatadi?",
                1,
                "whoami joriy sessiyada buyruqlarni bajarayotgan foydalanuvchining nomini chiqaradi.",
                "Tizimdagi barcha foydalanuvchilar ro‘yxatini",
                "Joriy foydalanuvchining nomini",
                "Faqat guruhlar ro‘yxatini",
                "Tizimning ishlash vaqtini"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Huquqlar",
                QuizData.DIFF_EASY,
                "sudo buyrug‘ining vazifasi nima?",
                0,
                "sudo buyruqni sudoers sozlamalariga muvofiq superuser yoki boshqa foydalanuvchi huquqi bilan bajaradi.",
                "Buyruqni superuser yoki boshqa foydalanuvchi huquqi bilan bajaradi",
                "Faylni faqat o‘qish uchun ochadi",
                "Tizimni o‘chiradi",
                "Yangi foydalanuvchi yaratadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Yordam",
                QuizData.DIFF_EASY,
                "man ls buyrug‘i nima qiladi?",
                3,
                "man qo‘llanma tizimidan ls buyrug‘ining tavsifi, variantlari va misollarini ko‘rsatadi.",
                "ls nomli katalog yaratadi",
                "ls buyrug‘ini tizimdan o‘chiradi",
                "ls buyrug‘ining bajarilish tarixini ko‘rsatadi",
                "ls buyrug‘i uchun qo‘llanma sahifasini ochadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Yo‘llar",
                QuizData.DIFF_EASY,
                "Qaysi yo‘l mutlaq (absolute) hisoblanadi?",
                2,
                "Mutlaq yo‘l ildiz katalogidan boshlanadi, nisbiy yo‘l esa joriy katalogga bog‘liq bo‘ladi.",
                "hujjatlar/hisobot.txt",
                "../rasmlar/logo.png",
                "/home/ali/hujjatlar/hisobot.txt",
                "./skript.sh"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Yo‘llar",
                QuizData.DIFF_EASY,
                "Shell ichida ~ belgisi nimani bildiradi?",
                1,
                "Tilde joriy foydalanuvchining uy katalogiga almashadi, masalan /home/ali kabi.",
                "Ildiz katalogini",
                "Joriy foydalanuvchining uy katalogini",
                "Oldingi buyruqni",
                "Tizim jurnallari katalogini"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Shell tarixi",
                QuizData.DIFF_EASY,
                "history buyrug‘i nimani ko‘rsatadi?",
                0,
                "history joriy shell sessiyasida va tarix faylida saqlangan oldingi buyruqlar ro‘yxatini chiqaradi.",
                "Oldin bajarilgan buyruqlar ro‘yxatini",
                "Fayllar tarixini",
                "Tizimga kirgan foydalanuvchilarni",
                "Diskdagi bo‘sh joyni"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Yo‘naltirish",
                QuizData.DIFF_EASY,
                "buyruq > natija.txt yozuvi nimani anglatadi?",
                1,
                "Bitta > belgisi standart chiqishni faylga yo‘naltiradi va faylning eski mazmunini o‘chirib yuboradi.",
                "Buyruq chiqishini natija.txt oxiriga qo‘shadi",
                "Buyruq chiqishini natija.txt ga yozadi va eski mazmunni o‘chiradi",
                "natija.txt ni buyruqqa kiritadi",
                "Buyruq xatolarini alohida faylga yozadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Yo‘naltirish",
                QuizData.DIFF_EASY,
                "buyruq >> jurnal.txt yozuvi qanday ishlaydi?",
                3,
                "Ikkita > belgisi faylni tozalamaydi, balki chiqishni uning oxiriga qo‘shib boradi.",
                "jurnal.txt eski mazmunini o‘chirib, yangisini yozadi",
                "jurnal.txt ni faqat o‘qish uchun ochadi",
                "Buyruqni fon rejimida ishga tushiradi",
                "Buyruq chiqishini jurnal.txt oxiriga qo‘shadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Quvurlar",
                QuizData.DIFF_EASY,
                "ls | wc -l kabi quvur (|) nimani ta’minlaydi?",
                0,
                "Quvur birinchi buyruqning standart chiqishini ikkinchi buyruqning standart kiritishiga ulaydi.",
                "Birinchi buyruq chiqishini ikkinchi buyruq kiritishiga uzatadi",
                "Ikkala buyruqni parallel ishga tushiradi",
                "Birinchi buyruqni bekor qiladi",
                "Natijani faylga yozadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Globbing",
                QuizData.DIFF_EASY,
                "Fayl nomlarida * belgisi nimani anglatadi?",
                2,
                "Yulduzcha glob belgisi sifatida nol yoki undan ortiq belgidan iborat har qanday ketma-ketlikka mos keladi.",
                "Faqat bitta belgini",
                "Faqat raqamlarni",
                "Nol yoki undan ortiq belgilarni",
                "Faqat yashirin fayllarni"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Matn bilan ishlash",
                QuizData.DIFF_EASY,
                "head buyrug‘i faylning qaysi qismini ko‘rsatadi?",
                1,
                "head standart holatda faylning boshidagi 10 qatorni chiqaradi; qatorlar sonini -n bilan o‘zgartirish mumkin.",
                "Oxirgi 10 qatorini",
                "Boshidagi 10 qatorini (standart holatda)",
                "Faqat birinchi so‘zini",
                "Faylning barcha qatorlarini"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Fayl tizimi ierarxiyasi",
                QuizData.DIFF_MEDIUM,
                "/etc katalogida odatda nima saqlanadi?",
                1,
                "Fayl tizimi standartiga ko‘ra /etc tizim va dasturlarning konfiguratsiya fayllari uchun ajratilgan.",
                "Foydalanuvchilarning shaxsiy fayllari",
                "Tizim va dasturlarning konfiguratsiya fayllari",
                "Vaqtinchalik fayllar",
                "Faqat bajariladigan dasturlar"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Fayl tizimi ierarxiyasi",
                QuizData.DIFF_MEDIUM,
                "/home katalogining vazifasi nima?",
                3,
                "/home ichida har bir foydalanuvchining shaxsiy katalogi joylashadi, masalan /home/ali.",
                "Tizim jurnallarini saqlash",
                "Qurilma fayllarini saqlash",
                "Yadro modullarini saqlash",
                "Foydalanuvchilarning shaxsiy kataloglarini saqlash"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Fayl tizimi ierarxiyasi",
                QuizData.DIFF_MEDIUM,
                "/var katalogida odatda qanday ma’lumotlar joylashadi?",
                2,
                "Jurnallar, navbatlar, keshlar va boshqa vaqt o‘tishi bilan o‘zgaradigan ma’lumotlar /var ichida saqlanadi.",
                "Faqat o‘zgarmas tizim fayllari",
                "Faqat foydalanuvchi hujjatlari",
                "O‘zgaruvchan ma’lumotlar, jumladan jurnallar va navbatlar",
                "Faqat o‘rnatilgan dasturlar"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Fayl tizimi ierarxiyasi",
                QuizData.DIFF_MEDIUM,
                "/tmp katalogining xususiyati nimada?",
                1,
                "Vaqtinchalik fayllar /tmp da saqlanadi va ular muntazam yoki tizim qayta yuklanganda tozalanishi mumkin.",
                "Unda faqat root yozadi",
                "Vaqtinchalik fayllar uchun bo‘lib, muntazam yoki qayta yuklashda tozalanishi mumkin",
                "U yadro modullari uchun ajratilgan",
                "U faqat o‘qish uchun ochiq"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Fayl tizimi ierarxiyasi",
                QuizData.DIFF_MEDIUM,
                "/proc katalogi nima uchun xizmat qiladi?",
                2,
                "/proc diskdagi oddiy katalog emas, u jarayonlar va yadro holatini aks ettiruvchi virtual fayl tizimidir.",
                "U diskdagi foydalanuvchi fayllarini saqlaydi",
                "U o‘rnatilgan paketlarni saqlaydi",
                "U jarayonlar va yadro holati haqidagi virtual ma’lumotlarni ko‘rsatadi",
                "U faqat zaxira nusxalar uchun ishlatiladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Ruxsatlar",
                QuizData.DIFF_MEDIUM,
                "chmod 644 fayl.txt buyrug‘i qanday ruxsatlar beradi?",
                0,
                "6 egasiga o‘qish va yozishni, 4 guruhga o‘qishni, oxirgi 4 boshqalarga o‘qishni beradi.",
                "Egasi o‘qiydi va yozadi, guruh va boshqalar faqat o‘qiydi",
                "Hamma to‘liq o‘qish, yozish va bajarish huquqini oladi",
                "Egasi faqat bajaradi, qolganlar hech narsa qilmaydi",
                "Fayl faqat root uchun ochiq bo‘ladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Ruxsatlar",
                QuizData.DIFF_MEDIUM,
                "chmod +x skript.sh buyrug‘i nima qiladi?",
                3,
                "plus x belgisi faylga bajarish huquqini qo‘shadi, shundan keyin skriptni buyruq sifatida ishga tushirish mumkin.",
                "Faylni o‘chirib yuboradi",
                "Skriptni faqat o‘qish uchun qoldiradi",
                "Fayl egasini o‘zgartiradi",
                "Skriptga bajarish (execute) huquqini qo‘shadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Ruxsatlar",
                QuizData.DIFF_MEDIUM,
                "chown ali hisobot.txt buyrug‘i nima qiladi?",
                0,
                "chown fayl egasini o‘zgartiradi; bu yerda hisobot.txt faylining egasi ali bo‘ladi.",
                "hisobot.txt faylining egasini ali ga o‘zgartiradi",
                "Faylni ali foydalanuvchisidan o‘chiradi",
                "Faylga faqat ali o‘qiy oladigan ruxsat beradi",
                "Faylni ali ning uy katalogiga ko‘chiradi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Matn qidirish",
                QuizData.DIFF_MEDIUM,
                "grep xato server.log buyrug‘i nima qiladi?",
                2,
                "grep har bir qatorni tekshirib, xato so‘zi uchraydigan qatorlarni chiqaradi.",
                "server.log dagi barcha xatolarni o‘chiradi",
                "server.log ni xato nomli faylga nusxalaydi",
                "server.log dan xato so‘zi uchraydigan qatorlarni chiqaradi",
                "server.log hajmini hisoblaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Fayl qidirish",
                QuizData.DIFF_MEDIUM,
                "find /home -name hisobot.txt buyrug‘i nima qiladi?",
                0,
                "find katalog daraxtini aylanib chiqib, nomi berilgan shartga mos fayllarni topadi.",
                "/home ichidan hisobot.txt nomli fayllarni qidiradi",
                "hisobot.txt faylini /home ga nusxalaydi",
                "/home dagi barcha fayllarni o‘chiradi",
                "hisobot.txt mazmunini ekranga chiqaradi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Matn bilan ishlash",
                QuizData.DIFF_MEDIUM,
                "wc -l fayl.txt buyrug‘i nimani hisoblaydi?",
                1,
                "wc -l faqat qatorlar sonini sanaydi; boshqa variantlar so‘z yoki baytlar sonini beradi.",
                "Fayldagi so‘zlar sonini",
                "Fayldagi qatorlar sonini",
                "Fayl hajmini baytlarda",
                "Fayldagi belgilar sonini"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Matn bilan ishlash",
                QuizData.DIFF_MEDIUM,
                "sort ismlar.txt buyrug‘i nima qiladi?",
                2,
                "sort fayl qatorlarini standart tartibda, odatda alifbo yoki lug‘at tartibida saralaydi.",
                "Fayldan takroriy qatorlarni o‘chiradi",
                "Faylni teskari tartibda saqlaydi",
                "Fayldagi qatorlarni tartib bo‘yicha saralaydi",
                "Faylni siqadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Matn bilan ishlash",
                QuizData.DIFF_MEDIUM,
                "uniq buyrug‘i takroriy qatorlarni qanday sharoitda to‘g‘ri aniqlaydi?",
                0,
                "uniq faqat qo‘shni bir xil qatorlarni birlashtiradi, shuning uchun avval sort bilan tartiblash kerak.",
                "Qatorlar avval sort bilan tartiblangan bo‘lishi kerak",
                "Fayl avval gzip bilan siqilgan bo‘lishi kerak",
                "Fayl faqat root tomonidan ochilgan bo‘lishi kerak",
                "Qatorlar teskari tartibda yozilgan bo‘lishi kerak"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Matn bilan ishlash",
                QuizData.DIFF_MEDIUM,
                "tail -f /var/log/syslog buyrug‘i nima qiladi?",
                1,
                "tail oxirgi qatorlarni ko‘rsatadi, -f esa faylni kuzatib, yangi yozilgan qatorlarni darhol chiqaradi.",
                "Faylning boshidagi qatorlarni ko‘rsatadi",
                "Fayl oxirini ko‘rsatadi va yangi qatorlarni kuzatib boradi",
                "Faylni butunlay o‘chiradi",
                "Faylni faqat bir marta o‘qib chiqadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Muhit o‘zgaruvchilari",
                QuizData.DIFF_MEDIUM,
                "PATH muhit o‘zgaruvchisi nima uchun kerak?",
                3,
                "Shell buyruq nomini qidirganda PATH ichidagi kataloglarni ketma-ket ko‘rib chiqadi, shuning uchun to‘liq yo‘l yozish shart emas.",
                "Foydalanuvchi parolini saqlaydi",
                "Tizim vaqtini belgilaydi",
                "Faqat disk hajmini ko‘rsatadi",
                "Shell buyruqlarni qaysi kataloglardan qidirishini belgilaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Muhit o‘zgaruvchilari",
                QuizData.DIFF_MEDIUM,
                "export MYVAR=salom buyrug‘ining ta’siri nima?",
                1,
                "export o‘zgaruvchini muhitga qo‘shadi va undan keyin ishga tushgan child jarayonlarga meros bo‘lib o‘tadi; doimiy qilish uchun uni .bashrc kabi faylga yozish kerak.",
                "O‘zgaruvchini faqat joriy qatorda ko‘rinadigan qiladi",
                "O‘zgaruvchini joriy shell va undan boshlangan child jarayonlarga uzatadi",
                "O‘zgaruvchini butun tizim uchun doimiy saqlaydi",
                "O‘zgaruvchini o‘chiradi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Foydalanuvchilar",
                QuizData.DIFF_MEDIUM,
                "id buyrug‘i qanday ma’lumot beradi?",
                0,
                "id joriy yoki ko‘rsatilgan foydalanuvchining UID, asosiy GID va a’zolik guruhlarini chiqaradi.",
                "Joriy foydalanuvchining UID, GID va guruhlarini",
                "Faqat tizimning IP manzilini",
                "Diskdagi bo‘sh joyni",
                "Faqat ishlab turgan jarayonlarni"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Jarayonlar",
                QuizData.DIFF_MEDIUM,
                "ps buyrug‘i nima uchun ishlatiladi?",
                3,
                "ps ishlab turgan jarayonlar ro‘yxatini, ularning PID, holati va resurs sarfi kabi ma’lumotlarini ko‘rsatadi.",
                "Yangi foydalanuvchi yaratish uchun",
                "Fayl ruxsatlarini o‘zgartirish uchun",
                "Tarmoqni sozlash uchun",
                "Ishlab turgan jarayonlar haqida ma’lumot ko‘rish uchun"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Jarayonlar",
                QuizData.DIFF_MEDIUM,
                "kill 1234 buyrug‘i standart holatda nima qiladi?",
                2,
                "kill standart bo‘yicha SIGTERM signalini yuboradi; jarayon uni qayta ishlab, xavfsiz yakunlanishi mumkin.",
                "1234 PID li jarayonni darhol yo‘q qiladi",
                "1234 nomli faylni o‘chiradi",
                "1234 PID li jarayonga tugatish (TERM) signalini yuboradi",
                "1234 portini yopadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Arxivlash",
                QuizData.DIFF_MEDIUM,
                "tar -czf zaxira.tar.gz hujjatlar buyrug‘i nima qiladi?",
                0,
                "c yangi arxiv yaratadi, z gzip bilan siqadi, f esa arxiv fayl nomini ko‘rsatadi.",
                "hujjatlar katalogini gzip bilan siqilgan tar arxivga joylaydi",
                "zaxira.tar.gz ni ochadi",
                "hujjatlar katalogini o‘chiradi",
                "arxivni faqat ko‘rish uchun ochadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Yo‘naltirish",
                QuizData.DIFF_HARD,
                "buyruq 2> xatolar.txt yozuvida 2 nimani bildiradi?",
                1,
                "Fayl deskriptorlarida 0 — stdin, 1 — stdout, 2 — stderr; shu sababli 2> faqat xatolik oqimini yo‘naltiradi.",
                "Standart chiqishni (stdout)",
                "Standart xatolik oqimini (stderr)",
                "Standart kiritishni (stdin)",
                "Faylning ikkinchi qatorini"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Shell",
                QuizData.DIFF_HARD,
                "Oldingi buyruq muvaffaqiyatli bajarilganini qanday aniqlash mumkin?",
                0,
                "Shell oxirgi buyruqning chiqish kodini $? ichida saqlaydi; 0 muvaffaqiyatni, noldan boshqa qiymat xatoni bildiradi.",
                "$? qiymati 0 ga teng bo‘lsa",
                "$? qiymati 1 ga teng bo‘lsa",
                "$$ qiymati 0 ga teng bo‘lsa",
                "$# qiymati 0 ga teng bo‘lsa"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Yo‘naltirish",
                QuizData.DIFF_HARD,
                "buyruq > natija.txt 2>&1 yozuvi nimani ta’minlaydi?",
                2,
                "Avval stdout natija.txt ga yo‘naltiriladi, so‘ng 2>&1 stderr ni stdout ning joriy manziliga, ya’ni o‘sha faylga ko‘chiradi.",
                "Faqat stdout ni faylga yozadi",
                "Faqat stderr ni ekranga chiqaradi",
                "stdout va stderr ikkalasini ham natija.txt ga yozadi",
                "Buyruqni fon rejimida ishga tushiradi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Arxivlash",
                QuizData.DIFF_HARD,
                "tar -xzf arxiv.tar.gz buyrug‘idagi x harfi nimani bildiradi?",
                1,
                "tar flaglarida x — extract, ya’ni arxivdan fayllarni chiqarish; c esa yaratish, t esa ro‘yxatni ko‘rish.",
                "Arxiv yaratishni",
                "Arxivdan fayllarni chiqarishni (extract)",
                "Fayllarni o‘chirishni",
                "Arxivni tekshirishni"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Havolalar",
                QuizData.DIFF_HARD,
                "Qattiq havola (hardlink) haqidagi qaysi gap to‘g‘ri?",
                3,
                "Hardlink asl fayl bilan bir xil inode ga ega bo‘lib, unga yana bitta nom beradi; shuning uchun ikkala nom bir xil ma’lumotga ishora qiladi.",
                "U har doim boshqa fayl tizimiga havola qiladi",
                "U faqat kataloglar uchun yaratiladi",
                "U asl fayl o‘chirilganda avtomatik yo‘qoladi",
                "U asl fayl bilan bir xil inode ga ega bo‘ladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Ruxsatlar",
                QuizData.DIFF_HARD,
                "chmod 750 skript.sh buyrug‘i qanday ruxsatlar beradi?",
                0,
                "Sakkizlik 7 egasiga rwx, 5 guruhga r-x, 0 esa boshqalarga hech qanday ruxsat bermaydi.",
                "rwxr-x---",
                "rwxrwxrwx",
                "rw-r--r--",
                "r-xr-xr-x"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Matn qidirish",
                QuizData.DIFF_HARD,
                "grep -r xato /var/log buyrug‘i nima qiladi?",
                2,
                "-r (yoki -R) grep ni rekursiv rejimga o‘tkazadi va kichik kataloglar ichidagi fayllarni ham qidiradi.",
                "Faqat /var/log katalogining nomini o‘zgartiradi",
                "/var/log dagi barcha fayllarni o‘chiradi",
                "/var/log ichidagi fayllarni rekursiv ko‘rib, xato uchraydigan qatorlarni chiqaradi",
                "xato so‘zini tizim lug‘atiga qo‘shadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_BASICS,
                "Fayl qidirish",
                QuizData.DIFF_HARD,
                "find /var/log -type f buyrug‘i nimani topadi?",
                3,
                "-type f filtri faqat oddiy fayllarni tanlaydi; kataloglar uchun d, ramziy havolalar uchun l ishlatiladi.",
                "Faqat kataloglarni",
                "Faqat ramziy havolalarni",
                "Faqat qurilma fayllarini",
                "Faqat oddiy fayllarni"));
        return list;
    }
}

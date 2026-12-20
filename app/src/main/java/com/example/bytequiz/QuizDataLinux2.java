package com.example.bytequiz;

import java.util.ArrayList;
import java.util.List;

/** Linux boshqaruv bo‘limi uchun 50 ta savol: foydalanuvchilar, xizmatlar, tarmoq, xavfsizlik va zaxiralash. */
final class QuizDataLinux2 {

    private QuizDataLinux2() {
    }

    static List<Question> questions() {
        List<Question> list = new ArrayList<>(50);

        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Disk va fayl tizimlari",
                QuizData.DIFF_EASY,
                "df -h buyrug‘i nimani ko‘rsatadi?",
                1,
                "df disk bo‘sh joyini fayl tizimlari bo‘yicha ko‘rsatadi, -h esa hajmlarni K, M, G kabi birliklarda chiqaradi.",
                "Har bir katalogdagi fayllar sonini",
                "Fayl tizimlarining band va bo‘sh joyini o‘qish uchun qulay birliklarda",
                "Faqat jarayonlar ro‘yxatini",
                "Tarmoq interfeyslari manzillarini"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Disk va fayl tizimlari",
                QuizData.DIFF_EASY,
                "du -sh /home/ali buyrug‘i nima qiladi?",
                2,
                "du katalog daraxti bo‘yicha joy sarfini hisoblaydi, -s umumiy yakunni, -h esa o‘qish uchun qulay birliklarni beradi.",
                "Katalogni o‘chiradi",
                "Katalogdagi fayllar sonini ko‘rsatadi",
                "Katalogning umumiy hajmini qisqa va qulay ko‘rinishda chiqaradi",
                "Katalogni arxivlaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Tarmoq",
                QuizData.DIFF_EASY,
                "ping example.com buyrug‘i nima uchun ishlatiladi?",
                1,
                "ping ICMP echo so‘rovlari yuborib, javob vaqti va paket yo‘qotilishini ko‘rsatadi.",
                "Veb-saytning HTML kodini yuklab olish uchun",
                "Hostga tarmoq orqali yetib borish mumkinligini tekshirish uchun",
                "Domen nomini ro‘yxatdan o‘tkazish uchun",
                "Faylni masofaviy serverga nusxalash uchun"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Tarmoq",
                QuizData.DIFF_EASY,
                "ssh ali@server buyrug‘i nima qiladi?",
                3,
                "ssh shifrlangan kanal orqali masofaviy shell sessiyasini ochadi va uzatilayotgan ma’lumotlarni himoya qiladi.",
                "server dagi fayllarni o‘chiradi",
                "server ga HTTP so‘rov yuboradi",
                "server ning vaqtini o‘zgartiradi",
                "server ga ali foydalanuvchisi sifatida shifrlangan masofaviy ulanish ochadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Tarmoq",
                QuizData.DIFF_EASY,
                "ip addr buyrug‘i nimani ko‘rsatadi?",
                1,
                "ip addr tarmoq interfeyslari holatini, MAC va IP manzillarni ko‘rsatadi; u ifconfig ning zamonaviy o‘rnini bosuvchisi.",
                "Disk bo‘limlarini",
                "Tarmoq interfeyslari va ularning IP manzillarini",
                "Foydalanuvchilar ro‘yxatini",
                "Ishlayotgan xizmatlarni"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Paketlarni boshqarish",
                QuizData.DIFF_EASY,
                "apt update buyrug‘i nima qiladi?",
                1,
                "apt update faqat mavjud paketlar haqidagi ro‘yxatni yangilaydi; paketlarni ko‘tarish uchun apt upgrade ishlatiladi.",
                "O‘rnatilgan paketlarni yangilaydi",
                "Paketlar ro‘yxatini repozitoriylardan yangilaydi",
                "Tizimni qayta yuklaydi",
                "Barcha paketlarni o‘chiradi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Paketlarni boshqarish",
                QuizData.DIFF_EASY,
                "apt upgrade buyrug‘i nima qiladi?",
                2,
                "apt upgrade ro‘yxatdagi yangi versiyalarni o‘rnatadi; oldin apt update bajarish tavsiya etiladi.",
                "Paketlar ro‘yxatini yangilaydi",
                "Yangi foydalanuvchi yaratadi",
                "O‘rnatilgan paketlarni mavjud yangiroq versiyalarga ko‘taradi",
                "Faqat diskni tozalaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Jarayonlarni boshqarish",
                QuizData.DIFF_EASY,
                "systemctl status nginx buyrug‘i nima qiladi?",
                3,
                "systemctl status xizmatning faol yoki nofaol ekanini, oxirgi jurnal yozuvlarini va PID ni ko‘rsatadi.",
                "nginx ni o‘rnatadi",
                "nginx konfiguratsiyasini o‘chiradi",
                "nginx portini o‘zgartiradi",
                "nginx xizmatining joriy holatini ko‘rsatadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Cron",
                QuizData.DIFF_EASY,
                "crontab -e buyrug‘i nima qiladi?",
                0,
                "crontab -e joriy foydalanuvchi uchun rejalashtirilgan vazifalar faylini tahrirlash imkonini beradi.",
                "Joriy foydalanuvchining cron jadvalini tahrirlash uchun ochadi",
                "Barcha cron vazifalarini o‘chiradi",
                "Tizim soatini o‘zgartiradi",
                "Cron xizmatini to‘xtatadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Foydalanuvchilarni boshqarish",
                QuizData.DIFF_EASY,
                "passwd buyrug‘i nima uchun ishlatiladi?",
                0,
                "passwd joriy foydalanuvchi parolini o‘zgartiradi; root boshqa foydalanuvchining parolini ham yangilashi mumkin.",
                "Foydalanuvchi parolini o‘zgartirish uchun",
                "Foydalanuvchini o‘chirish uchun",
                "Guruh yaratish uchun",
                "Diskni formatlash uchun"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Foydalanuvchilarni boshqarish",
                QuizData.DIFF_MEDIUM,
                "useradd aziza buyrug‘i nima qiladi?",
                2,
                "useradd yangi hisob yozuvini yaratadi; parolni keyin passwd buyrug‘i bilan belgilash kerak.",
                "aziza foydalanuvchisini o‘chiradi",
                "aziza ga root huquqini beradi",
                "aziza nomli yangi foydalanuvchi hisobini yaratadi",
                "aziza parolini o‘zgartiradi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Foydalanuvchilarni boshqarish",
                QuizData.DIFF_MEDIUM,
                "usermod -aG docker ali buyrug‘i nima qiladi?",
                1,
                "a qo‘shishni, G esa qo‘shimcha guruhlarni bildiradi; -a bo‘lmasa eski guruhlar almashtirilib yuboriladi.",
                "ali ni docker guruhidan chiqaradi",
                "ali ni docker guruhiga qo‘shadi va boshqa guruhlarini saqlab qoladi",
                "docker guruhini o‘chiradi",
                "ali ning parolini o‘zgartiradi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Foydalanuvchilarni boshqarish",
                QuizData.DIFF_MEDIUM,
                "/etc/passwd faylida odatda nima saqlanadi?",
                0,
                "Zamonaviy tizimlarda parol xeshi /etc/shadow da saqlanadi, /etc/passwd da esa hisob nomi, UID, GID va shell ko‘rsatiladi.",
                "Foydalanuvchi hisoblari haqidagi asosiy ma’lumotlar, parol xeshi emas",
                "Foydalanuvchi parollarining xeshlari",
                "Tizim jurnallari",
                "Tarmoq sozlamalari"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Foydalanuvchilarni boshqarish",
                QuizData.DIFF_MEDIUM,
                "/etc/shadow faylining asosiy xususiyati nimada?",
                2,
                "shadow fayli parol xeshlarini himoyalangan holda saqlaydi, shuning uchun unga faqat imtiyozli foydalanuvchilar kira oladi.",
                "U hamma foydalanuvchilar uchun ochiq",
                "U faqat guruhlar ro‘yxatini saqlaydi",
                "Unda parol xeshlari saqlanadi va odatda faqat root o‘qiy oladi",
                "U vaqtinchalik fayllar uchun ishlatiladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Foydalanuvchilarni boshqarish",
                QuizData.DIFF_MEDIUM,
                "groupadd developers buyrug‘i nima qiladi?",
                3,
                "groupadd tizimda yangi guruh yozuvini yaratadi; foydalanuvchilarni unga usermod yoki gpasswd bilan qo‘shish mumkin.",
                "developers guruhini o‘chiradi",
                "developers nomli foydalanuvchi yaratadi",
                "developers ga sudo huquqini beradi",
                "developers nomli yangi guruh yaratadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Sudo va ruxsatlar",
                QuizData.DIFF_MEDIUM,
                "sudo huquqlarini xavfsiz tahrirlash uchun qaysi buyruq ishlatiladi?",
                1,
                "visudo faylni saqlashdan oldin sintaksisni tekshiradi va xato konfiguratsiya tufayli sudo ishlamay qolishining oldini oladi.",
                "nano /etc/sudoers to‘g‘ridan-to‘g‘ri",
                "visudo",
                "chmod 777 /etc/sudoers",
                "chown ali /etc/sudoers"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Sudo va ruxsatlar",
                QuizData.DIFF_MEDIUM,
                "umask qiymati 022 bo‘lganda yangi oddiy fayl odatda qanday ruxsat oladi?",
                2,
                "Fayllar uchun boshlang‘ich 666 dan umask ayiriladi: 666 - 022 = 644. Kataloglar uchun esa 777 - 022 = 755.",
                "777",
                "755",
                "644",
                "600"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Jarayonlarni boshqarish",
                QuizData.DIFF_MEDIUM,
                "ps aux buyrug‘i nimani ko‘rsatadi?",
                3,
                "ps aux barcha jarayonlarni foydalanuvchi, PID, CPU va xotira sarfi bilan birga ko‘rsatadi.",
                "Faqat joriy foydalanuvchining uy katalogini",
                "Faqat tarmoq portlarini",
                "Faqat disk bo‘limlarini",
                "Tizimdagi barcha foydalanuvchilarning jarayonlarini batafsil"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Jarayonlarni boshqarish",
                QuizData.DIFF_MEDIUM,
                "kill -9 PID buyrug‘i qanday signal yuboradi?",
                3,
                "9 raqami SIGKILL signalini bildiradi; jarayon uni ushlab qololmaydi va darhol yakunlanadi.",
                "SIGTERM",
                "SIGHUP",
                "SIGINT",
                "SIGKILL"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Jarayonlarni boshqarish",
                QuizData.DIFF_MEDIUM,
                "nice buyrug‘i nima uchun ishlatiladi?",
                0,
                "nice jarayonni belgilangan ustuvorlik bilan ishga tushiradi; musbat qiymat prioritetni pasaytiradi.",
                "Jarayonni ishga tushirishda uning rejalashtirish prioritetini belgilash uchun",
                "Jarayonga nom berish uchun",
                "Jarayonning egasini o‘zgartirish uchun",
                "Jarayonni to‘xtatish uchun"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Jarayonlarni boshqarish",
                QuizData.DIFF_MEDIUM,
                "nohup buyrug‘i bilan ishga tushirilgan jarayon nimadan himoyalanadi?",
                1,
                "nohup SIGHUP signalini e’tiborsiz qoldiradi, shuning uchun terminal yopilsa ham jarayon ishlashda davom etadi.",
                "Disk to‘lishidan",
                "Terminal yopilganda yuboriladigan SIGHUP signalidan",
                "Tarmoq uzilishidan",
                "Foydalanuvchi paroli o‘zgarishidan"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Disk va fayl tizimlari",
                QuizData.DIFF_MEDIUM,
                "umount /mnt/usb buyrug‘i nima qiladi?",
                2,
                "umount ulangan fayl tizimini xavfsiz ajratadi; bu ma’lumotlarni buferdan diskka yozib bo‘lish uchun muhim.",
                "/mnt/usb katalogini o‘chiradi",
                "/mnt/usb ni formatlaydi",
                "/mnt/usb nuqtasidagi fayl tizimini ajratadi",
                "USB qurilmasini yoqadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Disk va fayl tizimlari",
                QuizData.DIFF_MEDIUM,
                "lsblk buyrug‘i nimani ko‘rsatadi?",
                0,
                "lsblk disk, bo‘lim va mount nuqtalari haqida qulay daraxt ko‘rinishidagi ma’lumot beradi.",
                "Blok qurilmalar va ularning bo‘limlarini daraxt ko‘rinishida",
                "Faqat foydalanuvchilarni",
                "Faqat tarmoq ulanishlarini",
                "Faqat ochiq fayllarni"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Disk va fayl tizimlari",
                QuizData.DIFF_MEDIUM,
                "/etc/fstab faylining vazifasi nima?",
                1,
                "fstab yozuvlari mount qilish uchun ishlatiladi; xato yozuv tizim yuklanishida muammoga olib kelishi mumkin.",
                "Foydalanuvchi parollarini saqlaydi",
                "Tizim yuklanishida qaysi fayl tizimlari qayerga ulanishini belgilaydi",
                "Tarmoq paketlarini filtrlaydi",
                "Cron vazifalarini saqlaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Disk va fayl tizimlari",
                QuizData.DIFF_MEDIUM,
                "fsck buyrug‘i nima uchun ishlatiladi?",
                3,
                "fsck fayl tizimi metama’lumotlarini tekshiradi; uni odatda ajratilgan yoki nosoz fayl tizimida ishlatish kerak.",
                "Fayllarni siqish uchun",
                "Foydalanuvchi yaratish uchun",
                "Tarmoqni sozlash uchun",
                "Fayl tizimining butunligini tekshirish va xatolarni tuzatish uchun"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Tarmoq",
                QuizData.DIFF_MEDIUM,
                "ss -tulpn buyrug‘i nimani ko‘rsatadi?",
                2,
                "t TCP, u UDP, l tinglash, p jarayon va n raqamli ko‘rinishni bildiradi; natijada ochiq portlar jarayonlar bilan ko‘rinadi.",
                "Faqat disk bo‘limlarini",
                "Faqat tizim jurnallarini",
                "Tinglayotgan TCP va UDP portlarni jarayonlar bilan birga",
                "Faqat foydalanuvchilar ro‘yxatini"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Tarmoq",
                QuizData.DIFF_MEDIUM,
                "/etc/hosts fayli nima uchun ishlatiladi?",
                1,
                "hosts fayli DNS dan oldin tekshiriladi va kichik statik nom manzil mosliklarini beradi.",
                "Tizim vaqtini sinxronlash uchun",
                "Domen nomlarini IP manzillarga mahalliy tarzda bog‘lash uchun",
                "Foydalanuvchi guruhlarini saqlash uchun",
                "Disk kvotalarini belgilash uchun"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Firewall",
                QuizData.DIFF_MEDIUM,
                "ufw allow 22/tcp buyrug‘i nima qiladi?",
                1,
                "ufw allow qoida qo‘shib, ko‘rsatilgan port va protokol bo‘yicha kiruvchi ulanishlarga ruxsat beradi.",
                "22-portdagi TCP ulanishlarini bloklaydi",
                "22-portdagi TCP ulanishlariga ruxsat beradi",
                "22-portni butunlay o‘chiradi",
                "22 ta foydalanuvchi yaratadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Logging",
                QuizData.DIFF_MEDIUM,
                "journalctl -u nginx buyrug‘i nimani ko‘rsatadi?",
                0,
                "-u filtri jurnalni faqat ko‘rsatilgan systemd unit bilan cheklaydi.",
                "nginx xizmatiga tegishli systemd jurnal yozuvlarini",
                "nginx konfiguratsiya faylini",
                "nginx paketining versiyasini",
                "nginx portidagi ulanishlarni"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "SSH kalitlari",
                QuizData.DIFF_MEDIUM,
                "ssh-keygen buyrug‘i odatda nima yaratadi?",
                3,
                "ssh-keygen ochiq kalit va maxfiy kalit juftini yaratadi; ochiq kalit masofaviy serverga joylashtiriladi.",
                "Yangi foydalanuvchi hisobini",
                "Tarmoq interfeysini",
                "Disk bo‘limini",
                "SSH ochiq va maxfiy kalitlar juftini"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Zaxiralash",
                QuizData.DIFF_MEDIUM,
                "rsync -av /manba /nusxa buyrug‘i nima qiladi?",
                2,
                "rsync faqat o‘zgargan qismlarni ko‘chirib, nusxani yangilaydi; -a atributlarni saqlaydi, -v batafsil chiqaradi.",
                "Manba katalogini o‘chiradi",
                "Faqat fayllar sonini sanaydi",
                "Fayllarni manbadan nusxa katalogiga sinxronlaydi",
                "Manbani arxivga siqadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Skriptlar",
                QuizData.DIFF_MEDIUM,
                "Skriptning birinchi qatoridagi shebang nima uchun kerak?",
                0,
                "Masalan, #!/bin/bash qatori tizimga skriptni bash orqali ishga tushirishni bildiradi.",
                "Skript qaysi interpretator bilan bajarilishini belgilaydi",
                "Skriptga parol qo‘yadi",
                "Skriptni avtomatik o‘chiradi",
                "Skriptning rangini o‘zgartiradi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Ruxsatlar",
                QuizData.DIFF_HARD,
                "SUID biti o‘rnatilgan bajariladigan fayl qanday ishlaydi?",
                1,
                "SUID jarayonni fayl egasining huquqlari bilan ishga tushiradi; shu sababli passwd kabi dasturlar oddiy foydalanuvchiga parolni yangilash imkonini beradi.",
                "U har doim root tomonidan bajariladi",
                "U fayl egasining huquqlari bilan bajariladi",
                "U faqat o‘qish uchun ochiladi",
                "U faqat katalogda ishlaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Ruxsatlar",
                QuizData.DIFF_HARD,
                "Katalogda SGID biti yoqilganda yangi fayllar qanday guruh oladi?",
                2,
                "SGID katalogda yaratilgan fayl va pastki kataloglar katalogning guruhini meros oladi, bu umumiy loyiha kataloglarida qulay.",
                "Har doim root guruhini",
                "Foydalanuvchining asosiy guruhini",
                "Katalogning guruhini",
                "Hech qanday guruh olmaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Ruxsatlar",
                QuizData.DIFF_HARD,
                "/tmp katalogida sticky bit nimani ta’minlaydi?",
                3,
                "Sticky bit qo‘yilgan katalogda faylni faqat uning egasi, katalog egasi yoki root o‘chirishi va nomini o‘zgartirishi mumkin.",
                "Barcha fayllar faqat o‘qish uchun bo‘ladi",
                "Fayllar avtomatik siqiladi",
                "Katalog faqat root uchun ochiq bo‘ladi",
                "Har bir foydalanuvchi faqat o‘z fayllarini o‘chira oladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Systemd",
                QuizData.DIFF_HARD,
                "systemd timer ning cron ga nisbatan asosiy afzalligi nimada?",
                1,
                "Timer lar unit bog‘liqliklari, jurnal integratsiyasi va kalendar yoki monoton vaqt asosidagi jadvalni qo‘llab-quvvatlaydi.",
                "U faqat qo‘lda ishga tushiriladi",
                "U systemd jurnal integratsiyasi, bog‘liqliklar va aniqroq vaqt boshqaruvidan foydalanadi",
                "U tarmoqni sozlaydi",
                "U faqat bir marta ishlaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Logging",
                QuizData.DIFF_HARD,
                "journalctl -b buyrug‘i nimani ko‘rsatadi?",
                2,
                "-b joriy boot identifikatoriga mos yozuvlarni tanlaydi; oldingi yuklanishlar uchun -b -1 ishlatiladi.",
                "Faqat oldingi oy jurnallarini",
                "Faqat xato fayllarini",
                "Joriy yuklanish (boot) davomidagi jurnal yozuvlarini",
                "Faqat foydalanuvchi buyruqlarini"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Logging",
                QuizData.DIFF_HARD,
                "logrotate dasturining vazifasi nima?",
                0,
                "logrotate jurnal fayllari cheksiz o‘sib ketmasligi uchun ularni rotatsiya qiladi va saqlash siyosatini qo‘llaydi.",
                "Jurnal fayllarini vaqti-vaqti bilan aylantirish, siqish va eskirganlarini o‘chirish",
                "Tarmoq portlarini ochish",
                "Foydalanuvchi parollarini yangilash",
                "Diskni formatlash"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Firewall",
                QuizData.DIFF_HARD,
                "iptables qoidalari qanday tartibda qo‘llanadi?",
                2,
                "Paket zanjir bo‘ylab yuqoridan pastga tekshiriladi va birinchi mos qoida bo‘yicha qaror qabul qilinadi.",
                "Tasodifiy tartibda",
                "Alifbo tartibida",
                "Zanjirda birinchi mos kelgan qoida bo‘yicha, yuqoridan pastga",
                "Faqat oxirgi qoida bo‘yicha"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Firewall",
                QuizData.DIFF_HARD,
                "ufw default deny incoming buyrug‘i nimani belgilaydi?",
                0,
                "Standart siyosat aniq ruxsat berilmagan kiruvchi ulanishlarni rad etadi, bu xavfsizlik uchun tavsiya etiladi.",
                "Kiruvchi ulanishlar standart holatda bloklanadi",
                "Chiquvchi ulanishlar standart holatda bloklanadi",
                "Barcha portlar ochiladi",
                "Firewall butunlay o‘chiriladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "SSH kalitlari",
                QuizData.DIFF_HARD,
                "SSH maxfiy kaliti uchun tavsiya etiladigan ruxsat qanday bo‘lishi kerak?",
                3,
                "Maxfiy kalitni faqat egasi o‘qiy olishi kerak; ssh 600 dan kengroq ruxsatlarni xavfli deb hisoblaydi.",
                "777",
                "644",
                "755",
                "600"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Zaxiralash",
                QuizData.DIFF_HARD,
                "rsync -av --delete manba/ nusxa/ buyrug‘i nimani qo‘shimcha qiladi?",
                0,
                "--delete nusxani manbaga aynan moslashtiradi; bu parametrni ehtiyotkorlik bilan ishlatish kerak.",
                "Manbadan o‘chirilgan fayllarni nusxadan ham o‘chiradi",
                "Nusxadagi barcha fayllarni saqlab qoladi",
                "Manba katalogini o‘chiradi",
                "Faqat bo‘sh kataloglarni ko‘chiradi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Cron",
                QuizData.DIFF_HARD,
                "Standart cron yozuvida nechta vaqt maydoni bor va ular qanday tartibda?",
                1,
                "cron maydonlari daqiqa, soat, oyning kuni, oy va hafta kunini bildiradi; keyin bajariladigan buyruq yoziladi.",
                "3 ta: soat, daqiqa, kun",
                "5 ta: daqiqa, soat, kun, oy, hafta kuni",
                "6 ta: yil, oy, kun, soat, daqiqa, soniya",
                "4 ta: soat, kun, oy, hafta"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Paketlarni boshqarish",
                QuizData.DIFF_HARD,
                "dpkg -i paket.deb buyrug‘ining cheklovi nimada?",
                2,
                "dpkg past darajadagi vosita bo‘lib, yetishmayotgan bog‘liqliklarni o‘zi topmaydi; ularni apt yoki apt-get bilan to‘ldirish qulay.",
                "U paketni faqat yuklab oladi",
                "U paketni o‘chiradi",
                "U paketni o‘rnatadi, lekin bog‘liqliklarni avtomatik hal qilmaydi",
                "U paketni repozitoriyga yuklaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Paketlarni boshqarish",
                QuizData.DIFF_HARD,
                "rpm -qa buyrug‘i nima qiladi?",
                0,
                "q so‘rov, a esa barcha o‘rnatilgan paketlarni bildiradi.",
                "O‘rnatilgan barcha RPM paketlarini ro‘yxatlaydi",
                "Barcha paketlarni o‘chiradi",
                "Yangi repozitoriy qo‘shadi",
                "Faqat yadro versiyasini ko‘rsatadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Konteynerlar",
                QuizData.DIFF_HARD,
                "Docker konteyneri va obrazi o‘rtasidagi farq nimada?",
                1,
                "Obraz o‘zgarmas shablon, konteyner esa shu shablon asosida ishlayotgan izolyatsiyalangan jarayondir.",
                "Obraz — ishga tushirilgan muhit, konteyner — uning fayli",
                "Obraz — konteyner yaratish uchun shablon, konteyner — undan ishga tushirilgan nusxa",
                "Ikkalasi bir xil narsa",
                "Konteyner faqat Windows da ishlaydi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Xavfsizlik",
                QuizData.DIFF_HARD,
                "SELinux enforcing rejimida ishlayotganda nima bo‘ladi?",
                3,
                "Enforcing rejimida SELinux siyosatni qat’iy qo‘llaydi, rad etilgan amallar audit jurnalida qayd etiladi.",
                "Barcha cheklovlar o‘chiriladi",
                "Faqat ogohlantirish beriladi, amal bajariladi",
                "Faqat tarmoq bloklanadi",
                "Siyosatga mos kelmaydigan amallar bloklanadi va jurnalga yoziladi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Xavfsizlik",
                QuizData.DIFF_HARD,
                "AppArmor ning asosiy ishlash tamoyili nimada?",
                0,
                "AppArmor dasturlarni profil ichida cheklaydi va ruxsatlarni fayl yo‘llari hamda amallar asosida belgilaydi.",
                "Har bir dastur uchun yo‘lga asoslangan xavfsizlik profillarini qo‘llash",
                "Fayl tizimini to‘liq shifrlash",
                "Foydalanuvchi parollarini almashtirish",
                "Disk bo‘limlarini birlashtirish"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Yadro modullari",
                QuizData.DIFF_HARD,
                "modprobe nls_cp437 buyrug‘i nima qiladi?",
                1,
                "modprobe kerakli modulni va unga bog‘liq modullarni depmod ma’lumotlari asosida yuklaydi.",
                "Foydalanuvchini o‘chiradi",
                "nls_cp437 yadro modulini bog‘liq modullari bilan birga yuklaydi",
                "Tarmoq portini ochadi",
                "Faylni siqadi"));
        list.add(QuizData.q(
                QuizData.CATEGORY_LINUX_ADMIN,
                "Matn bilan ishlash",
                QuizData.DIFF_HARD,
                "awk dasturida $1 nimani bildiradi?",
                2,
                "awk qatorni bo‘sh joy yoki belgilangan ajratgich bo‘yicha maydonlarga bo‘ladi va $1 birinchi maydonni bildiradi.",
                "Butun qatorni",
                "Faylning birinchi qatorini",
                "Birinchi maydonni",
                "Joriy jarayon ID sini"));
        return list;
    }
}

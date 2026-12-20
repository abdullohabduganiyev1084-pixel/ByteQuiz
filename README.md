# ByteQuiz — Dasturlash va Linux testlari

**ByteQuiz** — dasturlash va Linux asoslari bo‘yicha 200 ta savol, 8 ta yo‘nalish, 15 soniyalik taymer, natija tahlili va qurilma pasportini o‘z ichiga olgan o‘quv ilovasi. Loyiha ikki ko‘rinishda mavjud:

| Ko‘rinish | Havola |
| --- | --- |
| 🌐 Veb-ilova (PWA, ilova kabi o‘rnatiladi) | **https://abdullohabduganiyev1084-pixel.github.io/ByteQuiz/** |
| 📱 Android APK (debug) | [ByteQuiz.apk — oxirgi reliz](https://github.com/abdullohabduganiyev1084-pixel/ByteQuiz/releases/latest/download/ByteQuiz.apk) |
| 💻 Manba kodi (GitHub) | https://github.com/abdullohabduganiyev1084-pixel/ByteQuiz |

---

## Imkoniyatlar

- **200 ta savol, 8 ta yo‘nalish:** Dasturlash asoslari (20), Java (15), Python (15), Algoritmlar (15), Veb dasturlash (15), Ma’lumotlar bazasi (20), Linux asoslari (50), Linux boshqaruv (50). Har bir savolda 4 ta variant, to‘g‘ri javob, izoh va mavzu.

- **Viktorina:** har savolga 15 soniya, to‘g‘ri javob uchun 100 ball + vaqt bonusi (har soniyaga 5 ball), ketma-ketlik (seriya) hisoblanadi. “Aralash test” — barcha yo‘nalishlardan 20 ta tasodifiy savol.

- **NATIJA:** halqa shaklidagi natija foizi, daraja (Junior / Middle / Senior / Tech Lead), 4 ta statistika, rekord, oxirgi 20 ta urinish tarixi, xatolar tahlili, faqat xato savollarni qayta ishlash va qaytadan urinish.

- **PROFILE:** ism, familiya va yoshni tekshirish bilan saqlash; profil rasmini tanlash/almashtirish/o‘chirish; mavzuni almashtirish (Midnight / Toza oq); “Ilovani o‘rnatish” (PWA); natijalarni tozalash.

- **Qurilma pasporti:** HOME bo‘limida 8 ta karta (Qurilma, Operativ xotira, Doimiy xotira, Batareya, Protsessor, Ekran, Tarmoq, Tizim va til) avtomatik aniqlanadi. **“Barchasi”** tugmasi barcha maydonlarni bir joyda ko‘rsatadi:
  - **Android:** 7 guruh, 40 qator — `DeviceInfo` ning barcha 38 ta maydoni (batareya sog‘ligi va texnologiyasi ham), “Yangilash” tugmasi bilan.
  - **Veb:** brauzer API’lari orqali aniqlangan barcha parametrlar (qurilma, xotira, batareya, protsessor, ekran, tarmoq, tizim, brauzer va qurilma imkoniyatlari), nusxalash va yangilash tugmalari bilan. Brauzer bermaydigan maydonlar (masalan, batareya harorati yoki aniq RAM) halol tarzda “—” deb belgilanadi.

- **Dizayn:** splash, 3 qadamli onboarding (4-qadam — tanishuv), suvli shisha kartalar, suriladigan (swipe) tablar va navigatsiya, mavzu almashtirish, oflayn rejim (veb).

---

## Android

- **Til va texnologiya:** Java + XML, bitta `MainActivity`, tashqi kutubxonalarsiz (faqat AndroidX / Material komponentlari), `minSdk 24`, `compileSdk/targetSdk 37`.
- **Interfeys:** to‘liq o‘zbek tilida (lotin yozuvi, `‘` apostrofi), barcha matnlar `11sp` dan kichik emas.
- **Qurilma ma’lumotlari:** `DeviceInfo.java` — qurilma nomi, ishlab chiqaruvchi, model, kodlar, Android versiyasi, RAM, doimiy xotira, batareya (foiz, holat, sog‘liq, harorat, kuchlanish, texnologiya), protsessor, ekran, tarmoq/VPN, til, mintaqa, vaqt zonasi va xavfsizlik patchi.

### APK yig‘ish

```powershell
$env:JAVA_HOME = 'C:\Program Files\Android\Android Studio\jbr'
.\gradlew.bat assembleDebug --offline --console=plain
```

Tayyor APK: `app\build\outputs\apk\debug\app-debug.apk` (shuningdek reliz va ZIP arxivda `ByteQuiz.apk` nomi bilan).

---

## Veb-ilova (PWA)

`docs/` papkasidagi statik sayt — GitHub Pages’da **main / docs** dan joylashtiriladi:

**https://abdullohabduganiyev1084-pixel.github.io/ByteQuiz/**

- Sof HTML + CSS + JavaScript, tashqi kutubxonalarsiz, barcha yo‘llar nisbiy.
- `manifest.webmanifest` + ikonkalar (192, 512, maskable, apple-touch, favicon) — telefonda “Bosh ekranga qo‘shish” yoki “Ilovani o‘rnatish” orqali ilova kabi ishlaydi.
- `sw.js` (service worker, `bytequiz-v3`) — keshdan tez yuklaydi va internet bo‘lmaganda ham ishlaydi.
- `js/data.js` — 200 ta savol, `js/device.js` — qurilma ma’lumotlarini aniqlash, `js/app.js` — ilova mantig‘i.

Lokal ko‘rish:

```powershell
python -m http.server 8791 --directory docs
# brauzerda: http://localhost:8791/
```

> GitHub Pages’ni yoqish: repository → **Settings → Pages → Build and deployment → Deploy from a branch → main / docs**.

---

## Loyiha tuzilishi

```
ByteQuiz/
├─ app/                       # Android ilova (Java + XML)
│  └─ src/main/
│     ├─ java/com/example/bytequiz/
│     │  ├─ MainActivity.java # barcha ekranlar, viktorina, profil, dialoglar
│     │  ├─ DeviceInfo.java   # qurilma ma’lumotlarini yig‘ish
│     │  └─ QuizData.java, Question.java, AttemptStore.java ...
│     └─ res/                 # layout, drawable, values (strings/colors/themes)
├─ docs/                      # Veb-ilova (GitHub Pages manbasi)
│  ├─ index.html
│  ├─ css/style.css
│  ├─ js/{data,icons,device,app}.js
│  ├─ icons/                  # PWA ikonkalari va favicon
│  ├─ manifest.webmanifest
│  └─ sw.js
├─ gradle/                    # Gradle wrapper
├─ build.gradle.kts
├─ settings.gradle.kts
└─ README.md
```

---

## Litsenziya

O‘quv va shaxsiy foydalanish uchun ochiq loyiha.

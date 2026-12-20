/* ==========================================================================
   ByteQuiz Web — qurilma pasporti (brauzer imkoniyatlari asosida)
   Brauzerlar xavfsizlik sabab to‘liq apparat ma’lumotlarini bermaydi:
   mavjud bo‘lgan hamma narsani aniqlaymiz, qolganini halol “mavjud emas” deb
   ko‘rsatamiz. Barcha aniqlashlar faqat foydalanuvchi ruxsatisiz ishlaydi.
   ========================================================================== */
(function () {
    'use strict';

    const NA = 'Brauzerda mavjud emas';
    const UNK = 'Aniqlanmadi';

    function safe(fn, fallback) {
        try {
            const v = fn();
            return (v === undefined || v === null) ? fallback : v;
        } catch (e) {
            return fallback;
        }
    }

    function withTimeout(promise, ms) {
        return new Promise(function (resolve) {
            let done = false;
            const timer = setTimeout(function () { if (!done) { done = true; resolve(null); } }, ms || 800);
            Promise.resolve(promise).then(function (v) {
                if (!done) { done = true; clearTimeout(timer); resolve(v); }
            }, function () {
                if (!done) { done = true; clearTimeout(timer); resolve(null); }
            });
        });
    }

    function formatBytes(bytes) {
        if (bytes === null || bytes === undefined || isNaN(bytes) || bytes < 0) return UNK;
        if (bytes < 1024) return Math.round(bytes) + ' B';
        const units = ['KB', 'MB', 'GB', 'TB', 'PB'];
        let v = bytes / 1024;
        let i = 0;
        while (v >= 1024 && i < units.length - 1) { v /= 1024; i++; }
        const digits = v >= 100 ? 0 : (v >= 10 ? 1 : 2);
        return v.toFixed(digits).replace(/\.0+$/, '') + ' ' + units[i];
    }

    function formatDuration(seconds) {
        if (seconds === null || seconds === undefined || !isFinite(seconds) || seconds <= 0) return null;
        const s = Math.round(seconds);
        if (s < 60) return s + ' soniya';
        const m = Math.floor(s / 60);
        const sec = s % 60;
        if (m < 60) return m + ' daqiqa' + (sec ? ' ' + sec + ' soniya' : '');
        const h = Math.floor(m / 60);
        const mm = m % 60;
        return h + ' soat' + (mm ? ' ' + mm + ' daqiqa' : '');
    }

    function capitalize(s) {
        if (!s) return s;
        return s.charAt(0).toUpperCase() + s.slice(1);
    }

    // ---------------------------------------------------------------------
    // User-Agent tahlili
    // ---------------------------------------------------------------------

    function parseUA(ua) {
        const out = {
            browser: UNK, browserVersion: '', engine: UNK,
            osName: '', osVersion: '', mobile: false, tablet: false,
            modelHint: '', kind: 'desktop'
        };
        ua = String(ua || '');

        // OS
        let m;
        if ((m = ua.match(/Android\s+([\d.]+)/i))) {
            out.osName = 'Android'; out.osVersion = m[1]; out.mobile = true; out.kind = 'mobile';
            const seg = ua.match(/Android\s+[\d.]+\s*;\s*([^;)]+?)(?:\s+Build\/|\))/i);
            if (seg) {
                let model = seg[1].trim().replace(/^wv$/i, '').trim();
                if (model && !/^K$/i.test(model) && !/^U$/i.test(model) && !/^Linux/i.test(model)) out.modelHint = model;
            }
        } else if ((m = ua.match(/(?:iPhone|CPU) OS\s+([\d_]+)/i))) {
            out.osName = 'iOS'; out.osVersion = m[1].replace(/_/g, '.'); out.mobile = true; out.kind = 'mobile';
            out.modelHint = /iPad/i.test(ua) ? 'iPad' : (/iPod/i.test(ua) ? 'iPod touch' : 'iPhone');
        } else if (/iPad/i.test(ua)) {
            out.osName = 'iPadOS'; out.osVersion = ''; out.tablet = true; out.kind = 'tablet'; out.modelHint = 'iPad';
        } else if ((m = ua.match(/Windows NT\s+([\d.]+)/i))) {
            const map = { '10.0': '10/11', '6.3': '8.1', '6.2': '8', '6.1': '7' };
            out.osName = 'Windows'; out.osVersion = map[m[1]] || m[1]; out.kind = 'desktop';
        } else if ((m = ua.match(/Mac OS X\s+([\d_.]+)/i))) {
            out.osName = 'macOS'; out.osVersion = m[1].replace(/_/g, '.'); out.kind = 'desktop';
        } else if (/CrOS/i.test(ua)) {
            out.osName = 'ChromeOS'; out.osVersion = ''; out.kind = 'desktop';
        } else if (/Linux/i.test(ua)) {
            out.osName = 'Linux'; out.osVersion = ''; out.kind = 'desktop';
        } else {
            out.osName = 'Noma’lum OS'; out.kind = 'desktop';
        }

        // Brauzer
        if ((m = ua.match(/Edg(?:A|iOS)?\/([\d.]+)/))) { out.browser = 'Microsoft Edge'; out.browserVersion = m[1]; out.engine = 'Blink'; }
        else if ((m = ua.match(/OPR\/([\d.]+)/)) || (m = ua.match(/Opera\/([\d.]+)/))) { out.browser = 'Opera'; out.browserVersion = m[1]; out.engine = 'Blink'; }
        else if ((m = ua.match(/SamsungBrowser\/([\d.]+)/))) { out.browser = 'Samsung Internet'; out.browserVersion = m[1]; out.engine = 'Blink'; }
        else if ((m = ua.match(/YaBrowser\/([\d.]+)/))) { out.browser = 'Yandex Browser'; out.browserVersion = m[1]; out.engine = 'Blink'; }
        else if ((m = ua.match(/UCBrowser\/([\d.]+)/))) { out.browser = 'UC Browser'; out.browserVersion = m[1]; out.engine = 'Blink'; }
        else if ((m = ua.match(/HuaweiBrowser\/([\d.]+)/))) { out.browser = 'Huawei Browser'; out.browserVersion = m[1]; out.engine = 'Blink'; }
        else if ((m = ua.match(/(?:Firefox|FxiOS)\/([\d.]+)/))) { out.browser = 'Mozilla Firefox'; out.browserVersion = m[1]; out.engine = 'Gecko'; }
        else if ((m = ua.match(/(?:Chrome|CriOS)\/([\d.]+)/))) { out.browser = 'Google Chrome'; out.browserVersion = m[1]; out.engine = 'Blink'; }
        else if ((m = ua.match(/Version\/([\d.]+).*Safari/))) { out.browser = 'Safari'; out.browserVersion = m[1]; out.engine = 'WebKit'; }
        else if (/Safari\//.test(ua)) { out.browser = 'Safari'; out.engine = 'WebKit'; }

        if (/Edg\//.test(ua)) out.browser = 'Microsoft Edge';
        if (/CriOS/.test(ua)) out.browser = 'Chrome iOS';
        if (/FxiOS/.test(ua)) out.browser = 'Firefox iOS';

        return out;
    }

    function manufacturerFromModel(model) {
        if (!model) return '';
        const s = String(model);
        const rules = [
            [/^SM-|^Samsung|^GT-|^SCH-|^SGH-|^Galaxy/i, 'Samsung'],
            [/^Pixel/i, 'Google'],
            [/^(Redmi|POCO|Xiaomi|Mi\s|MI\s|MIX|Note\s?\d)/i, 'Xiaomi'],
            [/^(CPH\d|OPPO|Find\s|Reno)/i, 'OPPO'],
            [/^vivo/i, 'vivo'],
            [/^(RMX\d|Realme)/i, 'realme'],
            [/^(HUAWEI|HONOR|Nova|Mate|ANE-|ELS-|NOH-|NTH-|ALN-|BRA-|CLT-|ELE-|LIO-|VOG-|SEA-|MAR-)/i, 'Huawei / HONOR'],
            [/^(moto|XT\d|Motorola)/i, 'Motorola'],
            [/Nokia/i, 'HMD / Nokia'],
            [/Sony|Xperia/i, 'Sony'],
            [/^(LG|LM-)/i, 'LG'],
            [/TECNO|Infinix|itel/i, 'Transsion'],
            [/^(ASUS|ZS\d|ROG)/i, 'ASUS'],
            [/OnePlus/i, 'OnePlus'],
            [/^(ZTE|nubia)/i, 'ZTE'],
            [/Meizu/i, 'Meizu'],
            [/Lenovo/i, 'Lenovo'],
            [/HTC/i, 'HTC'],
            [/TCL/i, 'TCL'],
            [/Nothing|^A0\d{2}/i, 'Nothing'],
            [/iPhone/i, 'Apple'],
            [/iPad/i, 'Apple']
        ];
        for (let i = 0; i < rules.length; i++) {
            if (rules[i][0].test(s)) return rules[i][1];
        }
        return '';
    }

    // ---------------------------------------------------------------------
    // WebGL / GPU
    // ---------------------------------------------------------------------

    function getGL() {
        try {
            const canvas = document.createElement('canvas');
            const gl = canvas.getContext('webgl2') || canvas.getContext('webgl') || canvas.getContext('experimental-webgl');
            if (!gl) return null;
            const dbg = gl.getExtension('WEBGL_debug_renderer_info');
            const vendor = dbg ? gl.getParameter(dbg.UNMASKED_VENDOR_WEBGL) : gl.getParameter(gl.VENDOR);
            const renderer = dbg ? gl.getParameter(dbg.UNMASKED_RENDERER_WEBGL) : gl.getParameter(gl.RENDERER);
            const version = gl.getParameter(gl.VERSION);
            const shading = gl.getParameter(gl.SHADING_LANGUAGE_VERSION);
            try {
                const lose = gl.getExtension('WEBGL_lose_context');
                if (lose) lose.loseContext();
            } catch (ignored) { /* muhim emas */ }
            return {
                vendor: String(vendor || '').trim(),
                renderer: String(renderer || '').trim(),
                version: String(version || '').trim(),
                shading: String(shading || '').trim(),
                webgl2: typeof WebGL2RenderingContext !== 'undefined' && gl instanceof WebGL2RenderingContext
            };
        } catch (e) {
            return null;
        }
    }

    function shortGpu(renderer) {
        if (!renderer) return '';
        let s = String(renderer);
        // "ANGLE (NVIDIA, NVIDIA GeForce RTX 3060 Direct3D11 vs_5_0 ps_5_0, D3D11)" -> "NVIDIA GeForce RTX 3060"
        const angle = s.match(/^ANGLE\s*\(([^)]*)\)/i);
        if (angle) {
            const parts = angle[1].split(',').map(function (p) { return p.trim(); });
            s = parts.length >= 2 ? parts[1] : parts[0];
        }
        s = s.replace(/\s*(Direct3D\d*|vs_\d+_\d+|ps_\d+_\d+|OpenGL.*|Metal.*|Vulkan.*|\(0x[0-9A-Fa-f]+\))$/i, '').trim();
        s = s.replace(/\(TM\)|\(R\)|\(C\)/gi, '').replace(/\s{2,}/g, ' ').trim();
        if (/swiftshader/i.test(s)) return 'SwiftShader (dasturiy render)';
        return s;
    }

    // ---------------------------------------------------------------------
    // Ekran yangilanish tezligi (rAF bilan baholanadi)
    // ---------------------------------------------------------------------

    function estimateRefreshRate() {
        return new Promise(function (resolve) {
            let settled = false;
            function finish(v) { if (!settled) { settled = true; resolve(v); } }
            if (document.hidden || typeof requestAnimationFrame !== 'function') { finish(null); return; }
            const samples = [];
            let last = performance.now();
            const start = last;
            let rafId = 0;
            const guard = setTimeout(function () {
                cancelAnimationFrame(rafId);
                finish(compute());
            }, 900);
            function compute() {
                if (!samples.length) return null;
                const sorted = samples.slice().sort(function (a, b) { return a - b; });
                const med = sorted[Math.floor(sorted.length / 2)];
                if (!med || med <= 0) return null;
                let hz = 1000 / med;
                const common = [60, 75, 90, 120, 144, 165, 240, 360];
                for (let i = 0; i < common.length; i++) {
                    if (Math.abs(hz - common[i]) / common[i] < 0.07) { hz = common[i]; break; }
                }
                return Math.round(hz);
            }
            function tick(now) {
                if (settled) return;
                const dt = now - last;
                last = now;
                if (dt > 2 && dt < 80) samples.push(dt);
                if (now - start < 480) {
                    rafId = requestAnimationFrame(tick);
                } else {
                    clearTimeout(guard);
                    finish(compute());
                }
            }
            rafId = requestAnimationFrame(tick);
        });
    }

    // ---------------------------------------------------------------------
    // Asinxron ma’lumot manbalari
    // ---------------------------------------------------------------------

    function getHighEntropyUA() {
        const uad = navigator.userAgentData;
        if (!uad || typeof uad.getHighEntropyValues !== 'function') return Promise.resolve(null);
        return withTimeout(uad.getHighEntropyValues([
            'architecture', 'bitness', 'model', 'platform', 'platformVersion',
            'fullVersionList', 'uaFullVersion', 'wow64', 'formFactors'
        ]), 900);
    }

    function getBattery() {
        if (typeof navigator.getBattery !== 'function') return Promise.resolve(null);
        return withTimeout(navigator.getBattery(), 900);
    }

    function getStorage() {
        const s = navigator.storage;
        if (!s || typeof s.estimate !== 'function') return Promise.resolve(null);
        return withTimeout(Promise.all([
            s.estimate().catch(function () { return null; }),
            (typeof s.persisted === 'function' ? s.persisted().catch(function () { return null; }) : Promise.resolve(null))
        ]), 1400);
    }

    function getMediaInfo() {
        return new Promise(function (resolve) {
            try {
                if (!navigator.mediaDevices || typeof navigator.mediaDevices.enumerateDevices !== 'function') {
                    resolve(null); return;
                }
                withTimeout(navigator.mediaDevices.enumerateDevices(), 700).then(function (list) {
                    if (!list) { resolve(null); return; }
                    const counts = { audioinput: 0, videoinput: 0, audiooutput: 0 };
                    for (let i = 0; i < list.length; i++) {
                        const k = list[i].kind;
                        if (counts[k] !== undefined) counts[k]++;
                    }
                    resolve(counts);
                });
            } catch (e) { resolve(null); }
        });
    }

    function getPerformanceMemory() {
        try {
            const pm = performance.memory;
            if (!pm) return null;
            const limit = pm.jsHeapSizeLimit;
            const used = pm.usedJSHeapSize;
            const total = pm.totalJSHeapSize;
            if (!limit || !used) return null;
            return { limit: limit, used: used, total: total || used, percent: Math.max(0, Math.min(100, Math.round(used * 100 / limit))) };
        } catch (e) { return null; }
    }

    // ---------------------------------------------------------------------
    // Lokal / til / vaqt
    // ---------------------------------------------------------------------

    function localeInfo() {
        const navLang = safe(function () { return navigator.language; }, '') || 'uz';
        const resolved = safe(function () { return Intl.DateTimeFormat().resolvedOptions(); }, {}) || {};
        const locale = resolved.locale || navLang;
        const parts = locale.split('-');
        const langCode = parts[0] || 'uz';
        let regionCode = '';
        for (let i = 1; i < parts.length; i++) {
            if (/^[A-Za-z]{2}$/.test(parts[i]) || /^\d{3}$/.test(parts[i])) { regionCode = parts[i].toUpperCase(); break; }
        }
        if (!regionCode) {
            const m = locale.match(/[-_]([A-Z]{2})(?:[-_]|$)/);
            if (m) regionCode = m[1];
        }
        const langDisp = safe(function () {
            return new Intl.DisplayNames(['uz-Latn', 'uz'], { type: 'language' }).of(langCode);
        }, '') || langCode;
        const regionDisp = regionCode ? (safe(function () {
            return new Intl.DisplayNames(['uz-Latn', 'uz'], { type: 'region' }).of(regionCode);
        }, '') || regionCode) : '';
        const languageName = capitalize(String(langDisp));
        const regionName = regionDisp ? capitalize(String(regionDisp)) : '';
        const localeDisplay = languageName + (regionName ? ' (' + regionName + ')' : '');
        const tz = resolved.timeZone || safe(function () { return Intl.DateTimeFormat().resolvedOptions().timeZone; }, '') || '';
        const offsetMin = -new Date().getTimezoneOffset();
        const sign = offsetMin >= 0 ? '+' : '-';
        const abs = Math.abs(offsetMin);
        const utcOffset = 'UTC' + sign + String(Math.floor(abs / 60)).padStart(2, '0') + ':' + String(abs % 60).padStart(2, '0');
        const calendarMap = { gregory: 'Grigorian', iso8601: 'ISO 8601', islamic: 'Hijriy', buddhist: 'Buddist', chinese: 'Xitoy', hebrew: 'Ibroniy', japanese: 'Yapon', persian: 'Fors' };
        const numberMap = { latn: 'Lotin raqamlari', arab: 'Arab-Hind raqamlari', arabext: 'Arab-Hind raqamlari', hanidec: 'Xitoy raqamlari', deva: 'Devanagari' };
        const calendarRaw = resolved.calendar || '';
        const calendar = calendarMap[calendarRaw.toLowerCase()] || calendarRaw || 'Grigorian';
        const numberRaw = resolved.numberingSystem || '';
        const numbering = numberMap[numberRaw.toLowerCase()] || numberRaw || 'Lotin raqamlari';
        const hour12 = safe(function () {
            const opt = new Intl.DateTimeFormat(locale, { hour: 'numeric' }).resolvedOptions();
            return opt.hour12;
        }, undefined);
        const hourCycle = hour12 === true ? '12 soatlik' : (hour12 === false ? '24 soatlik' : '');
        const languages = safe(function () { return Array.prototype.slice.call(navigator.languages || [navigator.language]).join(', '); }, navLang);
        return {
            navLang: navLang, locale: locale, langCode: langCode, regionCode: regionCode,
            languageName: languageName, regionName: regionName, localeDisplay: localeDisplay,
            timeZone: tz || UNK, utcOffset: utcOffset, calendar: calendar, numbering: numbering,
            hourCycle: hourCycle || UNK, languages: languages || navLang,
            resolved: resolved
        };
    }

    function orientationLabel() {
        const o = safe(function () { return screen.orientation; }, null);
        if (o && o.type) {
            const map = {
                'portrait-primary': 'Portret (asosiy)', 'portrait-secondary': 'Portret (teskari)',
                'landscape-primary': 'Landshaft (asosiy)', 'landscape-secondary': 'Landshaft (teskari)'
            };
            return map[o.type] || o.type;
        }
        return window.innerHeight >= window.innerWidth ? 'Portret' : 'Landshaft';
    }

    function matchMediaSafe(q) {
        return safe(function () { return window.matchMedia(q).matches; }, false);
    }

    // ---------------------------------------------------------------------
    // To‘liq profil
    // ---------------------------------------------------------------------

    async function detect() {
        const ua = safe(function () { return navigator.userAgent; }, '');
        const parsed = parseUA(ua);
        const uad = safe(function () { return navigator.userAgentData; }, null);

        const results = await Promise.all([
            getHighEntropyUA(),
            getBattery(),
            getStorage(),
            estimateRefreshRate(),
            getMediaInfo()
        ]);
        const high = results[0];
        const battery = results[1];
        const storageRes = results[2];
        const hz = results[3];
        const media = results[4];
        const storage = storageRes && storageRes[0] ? storageRes[0] : null;
        const persisted = storageRes ? storageRes[1] : null;

        let platform = parsed.osName || '';
        let osVersion = parsed.osVersion || '';
        if (high) {
            if (high.platform) platform = high.platform === 'Chrome OS' ? 'ChromeOS' : high.platform;
            if (high.platformVersion) osVersion = high.platformVersion.replace(/\.0$/, '');
        }
        // iPadOS (MacIntel + sensorli ekran) aniqlash
        const isIPadDesktopUA = platform === 'macOS' && navigator.maxTouchPoints > 1 && /Macintosh/.test(ua);
        if (isIPadDesktopUA) { platform = 'iPadOS'; parsed.kind = 'tablet'; parsed.tablet = true; parsed.mobile = false; }
        else if (platform === 'iOS' || platform === 'iPadOS') { parsed.kind = /iPad/.test(ua) || platform === 'iPadOS' ? 'tablet' : 'mobile'; }
        else if (platform === 'Android') { parsed.kind = parsed.tablet ? 'tablet' : 'mobile'; parsed.mobile = true; }
        else if (platform === 'Windows' || platform === 'macOS' || platform === 'Linux' || platform === 'ChromeOS') { parsed.kind = 'desktop'; parsed.mobile = false; parsed.tablet = false; }
        if (platform === 'Android' && high && high.model && !parsed.modelHint) parsed.modelHint = high.model;

        // Qurilma nomi / ishlab chiqaruvchi / model
        let deviceName = '';
        let model = '';
        let manufacturer = '';
        const kind = parsed.kind;
        if (platform === 'Android') {
            model = (high && high.model && high.model !== 'K') ? high.model : (parsed.modelHint || '');
            manufacturer = manufacturerFromModel(model) || 'Android';
            deviceName = model || 'Android qurilma';
            if (!model) model = 'Android qurilma';
        } else if (platform === 'iOS' || platform === 'iPadOS') {
            manufacturer = 'Apple';
            model = platform === 'iPadOS' ? 'iPad' : (parsed.modelHint || 'iPhone');
            const touchMac = platform === 'macOS' && navigator.maxTouchPoints > 1;
            if (touchMac || platform === 'iPadOS') { model = 'iPad'; deviceName = 'iPad'; }
            else if (/iPad/.test(parsed.modelHint)) { model = 'iPad'; deviceName = 'iPad'; }
            else { deviceName = parsed.modelHint || 'iPhone'; model = deviceName; }
        } else if (platform === 'Windows') {
            manufacturer = 'Microsoft'; model = 'Kompyuter'; deviceName = 'Windows kompyuter';
        } else if (platform === 'macOS') {
            manufacturer = 'Apple'; model = 'Mac'; deviceName = 'Mac';
        } else if (platform === 'ChromeOS') {
            manufacturer = 'Google'; model = 'Chromebook'; deviceName = 'Chromebook';
        } else if (platform === 'Linux') {
            manufacturer = 'Linux'; model = 'Kompyuter'; deviceName = 'Linux kompyuter';
        } else {
            manufacturer = 'Noma’lum'; model = 'Qurilma'; deviceName = 'Brauzer qurilmasi';
        }

        const osLabel = platform + (osVersion ? ' ' + osVersion : '');
        const browserLabel = (parsed.browser || 'Brauzer') + (parsed.browserVersion ? ' ' + parsed.browserVersion.split('.')[0] : '');
        const kindLabel = kind === 'mobile' ? 'Mobil telefon' : (kind === 'tablet' ? 'Planshet' : 'Kompyuter / noutbuk');

        // Brauzer brendlari
        let brandsList = [];
        if (high && high.fullVersionList && high.fullVersionList.length) brandsList = high.fullVersionList;
        else if (uad && uad.brands) brandsList = Array.prototype.slice.call(uad.brands);
        const brandsText = brandsList.filter(function (b) {
            return b && b.brand && !/Not.?A.?Brand/i.test(b.brand);
        }).map(function (b) {
            return b.brand + (b.version ? ' ' + b.version : '');
        }).join(', ');

        // Protsessor
        const cores = safe(function () { return navigator.hardwareConcurrency; }, 0) || 0;
        const archRaw = (high && high.architecture) ? high.architecture : '';
        const archMap = { arm: 'ARM', x86: 'x86', ia32: 'x86 (32-bit)' };
        const arch = archRaw ? (archMap[archRaw.toLowerCase()] || archRaw) : '';
        const bitness = (high && high.bitness) ? high.bitness : '';
        const navPlatform = safe(function () { return navigator.platform; }, '') || UNK;
        if (arch && bitness) { /* tayyor */ }

        // GPU
        const gl = getGL();
        const gpu = gl ? shortGpu(gl.renderer) : '';

        // Xotira
        const devMem = safe(function () { return navigator.deviceMemory; }, undefined);
        const perfMem = getPerformanceMemory();

        // Batareya
        let bat = null;
        if (battery) {
            const lvl = Math.max(0, Math.min(100, Math.round((battery.level != null ? battery.level : 0) * 100)));
            bat = {
                level: lvl,
                charging: !!battery.charging,
                chargingTime: battery.chargingTime,
                dischargingTime: battery.dischargingTime
            };
            if (bat.charging && bat.chargingTime === 0) bat.chargingTime = 0; // allaqachon to‘lgan
        }

        // Saqlash
        let quota = null, usage = null, usePct = null;
        if (storage && typeof storage.quota === 'number' && storage.quota > 0) {
            quota = storage.quota;
            usage = (typeof storage.usage === 'number' && storage.usage >= 0) ? storage.usage : 0;
            usePct = Math.max(0, Math.min(100, Math.round(usage * 100 / quota)));
        }

        // Ekran
        const sw = safe(function () { return screen.width; }, 0) || 0;
        const sh = safe(function () { return screen.height; }, 0) || 0;
        const aw = safe(function () { return screen.availWidth; }, sw) || sw;
        const ah = safe(function () { return screen.availHeight; }, sh) || sh;
        const dpr = safe(function () { return window.devicePixelRatio; }, 1) || 1;
        const physW = Math.round(sw * dpr);
        const physH = Math.round(sh * dpr);
        const colorDepth = safe(function () { return screen.colorDepth; }, 24) || 24;
        const touchPoints = safe(function () { return navigator.maxTouchPoints; }, 0) || 0;
        const innerW = safe(function () { return window.innerWidth; }, 0) || 0;
        const innerH = safe(function () { return window.innerHeight; }, 0) || 0;

        // Tarmoq
        const online = safe(function () { return navigator.onLine; }, true);
        const conn = safe(function () { return navigator.connection || navigator.mozConnection || navigator.webkitConnection; }, null);
        const connTypeMap = {
            wifi: 'Wi-Fi', cellular: 'Mobil tarmoq', ethernet: 'Ethernet', bluetooth: 'Bluetooth',
            wimax: 'WiMAX', none: 'Oflayn', other: 'Boshqa', unknown: 'Noma’lum', vpn: 'VPN'
        };
        const connTypeRaw = conn && conn.type ? String(conn.type) : '';
        const connType = connTypeRaw ? (connTypeMap[connTypeRaw.toLowerCase()] || capitalize(connTypeRaw)) : '';
        const effRaw = conn && conn.effectiveType ? String(conn.effectiveType) : '';
        const effMap = { 'slow-2g': '2G (juda sekin)', '2g': '2G', '3g': '3G', '4g': '4G' };
        const effType = effRaw ? (effMap[effRaw.toLowerCase()] || effRaw.toUpperCase()) : '';
        const downlink = conn && typeof conn.downlink === 'number' ? conn.downlink : null;
        const rtt = conn && typeof conn.rtt === 'number' ? conn.rtt : null;
        const saveData = conn && typeof conn.saveData === 'boolean' ? conn.saveData : null;

        // Til / lokal
        const li = localeInfo();
        const standalone = matchMediaSafe('(display-mode: standalone)') || matchMediaSafe('(display-mode: fullscreen)') || matchMediaSafe('(display-mode: minimal-ui)') || safe(function () { return navigator.standalone === true; }, false);
        const modeLabel = standalone ? 'O‘rnatilgan ilova (PWA)' : 'Brauzer yorlig‘i';

        // Imkoniyatlar
        const hasTouch = ('ontouchstart' in window) || touchPoints > 0 || matchMediaSafe('(pointer: coarse)');
        const features = [
            ['Service Worker (oflayn rejim)', 'serviceWorker' in navigator],
            ['WebGL (3D grafika)', !!gl || (typeof WebGLRenderingContext !== 'undefined')],
            ['WebGPU', 'gpu' in navigator],
            ['WebAssembly', typeof WebAssembly !== 'undefined'],
            ['Bluetooth', 'bluetooth' in navigator],
            ['USB (WebUSB)', 'usb' in navigator],
            ['NFC', typeof window.NDEFReader !== 'undefined'],
            ['Geolocation', 'geolocation' in navigator],
            ['Bildirishnomalar', typeof window.Notification !== 'undefined'],
            ['Vibratsiya', typeof navigator.vibrate === 'function'],
            ['Clipboard (bufer)', !!(navigator.clipboard)],
            ['WebXR (AR/VR)', 'xr' in navigator],
            ['Speech Synthesis (ovoz)', typeof window.speechSynthesis !== 'undefined'],
            ['Sensorli ekran', hasTouch],
            ['PWA o‘rnatilgan rejim', standalone],
            ['To‘liq ekran API', !!(document.documentElement && document.documentElement.requestFullscreen)]
        ];

        // ------------------------------------------------------------------
        // 8 ta karta
        // ------------------------------------------------------------------

        const naRow = function (k, v) { return { k: k, v: v || NA, na: true }; };
        const row = function (k, v) { return { k: k, v: (v === '' || v === null || v === undefined) ? UNK : String(v) }; };

        // 1. Qurilma
        const cardDevice = {
            id: 'device', label: 'QURILMA', icon: 'ic_3d_device', orb: 'rgba(62,107,224,.24)',
            value: deviceName,
            compact: deviceName.length > 16,
            sub: manufacturer + '  •  ' + model,
            chip: osLabel,
            rows: [
                row('OS versiyasi', osLabel),
                row('Qurilma kodi', model),
                row('Brauzer', browserLabel)
            ]
        };

        // 2. Operativ xotira
        const cardRam = {
            id: 'ram', label: 'OPERATIV XOTIRA', icon: 'ic_3d_ram', orb: 'rgba(139,92,246,.24)',
            value: (typeof devMem === 'number' && devMem > 0) ? ('≈ ' + devMem + ' GB') : UNK,
            compact: false,
            sub: perfMem
                ? (perfMem.percent + '% band  •  ' + formatBytes(perfMem.used) + ' JS heap')
                : ((typeof devMem === 'number' && devMem > 0) ? 'Brauzer taxminiy bahosi' : 'Brauzer bu ma’lumotni bermadi'),
            chip: '',
            progress: perfMem ? perfMem.percent : null,
            progressClass: perfMem ? (perfMem.percent >= 85 ? 'bad' : (perfMem.percent >= 65 ? 'warn' : 'ok')) : '',
            rows: [
                (typeof devMem === 'number' && devMem > 0) ? row('Umumiy xotira', '≈ ' + devMem + ' GB (baho)') : naRow('Umumiy xotira', 'Brauzer kirmaydi'),
                perfMem ? row('JS xotira limiti', formatBytes(perfMem.limit)) : naRow('JS xotira limiti', 'Brauzer kirmaydi'),
                perfMem ? row('Ishlatilgan (heap)', formatBytes(perfMem.used)) : naRow('Ishlatilgan (heap)', 'Brauzer kirmaydi')
            ]
        };

        // 3. Doimiy xotira
        const cardStorage = {
            id: 'storage', label: 'DOIMIY XOTIRA', icon: 'ic_3d_storage', orb: 'rgba(20,184,166,.24)',
            value: quota !== null ? formatBytes(quota) : UNK,
            compact: false,
            sub: quota !== null
                ? ('Brauzer kvotasi  •  ' + usePct + '% band')
                : 'Brauzer bu ma’lumotni bermadi',
            chip: (persisted === true ? 'Doimiy saqlash yoqilgan' : (persisted === false ? 'Doimiy saqlash o‘chirilgan' : '')),
            progress: usePct,
            progressClass: usePct !== null ? (usePct >= 85 ? 'bad' : 'ok') : '',
            rows: [
                quota !== null ? row('Kvota (maksimal)', formatBytes(quota)) : naRow('Kvota', 'Brauzer kirmaydi'),
                quota !== null ? row('Band', formatBytes(usage)) : naRow('Band', 'Brauzer kirmaydi'),
                quota !== null ? row('Bo‘sh', formatBytes(quota - usage)) : naRow('Bo‘sh joy', 'Brauzer kirmaydi')
            ]
        };

        // 4. Batareya
        let batterySub, batteryValue, batteryChip = '', batteryRows, batteryProgress = null, batteryClass = '';
        if (bat) {
            batteryValue = bat.level + '%';
            batteryProgress = bat.level;
            batteryClass = bat.level <= 20 && !bat.charging ? 'bad' : (bat.charging ? 'ok' : '');
            batteryChip = bat.charging ? 'Quvvatlanmoqda' : 'Batareyada';
            if (bat.charging) {
                const t = formatDuration(bat.chargingTime);
                batterySub = 'Quvvatlanmoqda  •  ' + (bat.chargingTime === 0 ? 'to‘lgan' : (t ? t + ' ichida to‘ladi' : 'vaqt hisoblanmoqda'));
            } else {
                const t = formatDuration(bat.dischargingTime);
                batterySub = 'Batareyada  •  ' + (t ? t + ' quvvat qoldi' : 'vaqt hisoblanmoqda');
            }
            batteryRows = [
                row('Holat', bat.charging ? 'Quvvatlanmoqda' : 'Batareyada'),
                bat.charging ? row('To‘liq quvvatlanish', bat.chargingTime === 0 ? 'To‘lgan' : (formatDuration(bat.chargingTime) || 'Hisoblanmoqda…')) : row('To‘liq quvvatlanish', '—'),
                row('Quvvat tugash vaqti', !bat.charging ? (formatDuration(bat.dischargingTime) || 'Hisoblanmoqda…') : '—')
            ];
        } else {
            batteryValue = UNK;
            batterySub = 'Batareya API bu brauzerda mavjud emas';
            batteryRows = [
                naRow('Holat', 'Mavjud emas'),
                naRow('To‘liq quvvatlanish', 'Mavjud emas'),
                naRow('Quvvat tugash vaqti', 'Mavjud emas')
            ];
        }
        const cardBattery = {
            id: 'battery', label: 'BATAREYA', icon: 'ic_3d_battery', orb: 'rgba(34,197,94,.22)',
            value: batteryValue, compact: false, sub: batterySub, chip: batteryChip,
            progress: batteryProgress, progressClass: batteryClass, rows: batteryRows
        };

        // 5. Protsessor
        const cardCpu = {
            id: 'cpu', label: 'PROTSESSOR', icon: 'ic_3d_cpu', orb: 'rgba(249,115,22,.22)',
            value: cores > 0 ? (cores + ' yadro') : UNK,
            compact: false,
            sub: (gpu || 'GPU aniqlanmadi') + '  •  ' + platform,
            chip: arch ? (arch + (bitness ? '  •  ' + bitness + '-bit' : '')) : (platform + ' platformasi'),
            rows: [
                arch || bitness ? row('Arxitektura', (arch || UNK) + (bitness ? '  •  ' + bitness + '-bit' : '')) : naRow('Arxitektura', 'Brauzer kirmaydi'),
                gpu ? row('Grafik protsessor', gpu) : naRow('Grafik protsessor', 'Aniqlanmadi'),
                row('Platforma', navPlatform)
            ]
        };

        // 6. Ekran
        const cardDisplay = {
            id: 'display', label: 'EKRAN', icon: 'ic_3d_display', orb: 'rgba(6,182,212,.22)',
            value: physW + ' × ' + physH,
            compact: physW > 99999,
            sub: 'CSS: ' + sw + ' × ' + sh + ' px  •  ' + dpr + 'x',
            chip: hz ? ('≈ ' + hz + ' Hz yangilanish') : 'Yangilanish tezligi aniqlanmadi',
            rows: [
                row('Piksel nisbati', dpr + 'x  •  ' + colorDepth + '-bit'),
                row('Sensorli nuqtalar', String(touchPoints)),
                row('Yo‘nalish', orientationLabel())
            ]
        };

        // 7. Tarmoq
        const netValue = !online ? 'Oflayn' : (connType || (effType ? effType : 'Onlayn'));
        const cardNetwork = {
            id: 'network', label: 'TARMOQ', icon: 'ic_3d_network', orb: 'rgba(99,102,241,.24)',
            value: netValue, compact: netValue.length > 10,
            sub: online
                ? ('Internet mavjud' + (downlink !== null ? '  •  ≈' + downlink + ' Mbit/s' : '') + (effType && connType ? '  •  ' + effType : ''))
                : 'Internetga ulanmagan',
            chip: saveData === true ? 'Save-Data yoqilgan' : (online ? 'Ulanish faol' : 'Oflayn'),
            rows: [
                connType ? row('Ulanish turi', connType) : naRow('Ulanish turi', 'Brauzer ko‘rsatmaydi'),
                rtt !== null ? row('Kechikish (RTT)', rtt + ' ms (baho)') : naRow('Kechikish (RTT)', 'Brauzer ko‘rsatmaydi'),
                { k: 'VPN', v: 'Brauzer aniqlay olmaydi', na: true }
            ]
        };

        // 8. Tizim va til
        const cardSystem = {
            id: 'system', label: 'TIZIM VA TIL', icon: 'ic_3d_system', orb: 'rgba(100,116,139,.26)',
            value: li.languageName,
            compact: li.languageName.length > 14,
            sub: li.localeDisplay + '  •  ' + li.timeZone,
            chip: li.utcOffset + '  •  ' + li.calendar + ' kalendar',
            rows: [
                row('Mintaqa', li.regionName ? li.regionName + (li.regionCode ? ' (' + li.regionCode + ')' : '') : UNK),
                row('Vaqt zonasi', li.timeZone),
                row('Raqamlash', li.numbering)
            ]
        };

        const cards = [cardDevice, cardRam, cardStorage, cardBattery, cardCpu, cardDisplay, cardNetwork, cardSystem];

        // ------------------------------------------------------------------
        // To‘liq ro‘yxat (guruhlar)
        // ------------------------------------------------------------------

        const item = function (k, v, missing) {
            return { k: k, v: (v === '' || v === null || v === undefined || v === UNK) ? (missing ? NA : UNK) : String(v), missing: !!missing };
        };
        const miss = function (k, note) { return { k: k, v: note || NA, missing: true }; };

        const glVendor = gl ? gl.vendor : '';
        const glRenderer = gl ? gl.renderer : '';
        const glVersion = gl ? gl.version : '';
        const glShading = gl ? gl.shading : '';
        const webgpu = 'gpu' in navigator;
        const batterySupported = typeof navigator.getBattery === 'function';
        const netInfoSupported = !!conn;
        const devMemText = (typeof devMem === 'number' && devMem > 0) ? '≈ ' + devMem + ' GB (brauzer bahosi)' : NA;

        const groups = [
            {
                title: 'Qurilma', icon: 'ic_3d_device', items: [
                    item('Qurilma nomi', deviceName),
                    item('Ishlab chiqaruvchi', manufacturer),
                    item('Model', model),
                    item('Qurilma turi', kindLabel),
                    item('Platforma', platform || UNK),
                    item('OS versiyasi', osLabel),
                    item('Ish rejimi', modeLabel),
                    item('Sensorli ekran', hasTouch ? 'Ha (' + touchPoints + ' nuqta)' : 'Yo‘q')
                ]
            },
            {
                title: 'Xotira', icon: 'ic_3d_ram', items: [
                    (typeof devMem === 'number' && devMem > 0) ? item('Operativ xotira (baho)', '≈ ' + devMem + ' GB') : miss('Operativ xotira', 'Brauzer aniq RAM bermaydi'),
                    perfMem ? item('JS xotira limiti', formatBytes(perfMem.limit)) : miss('JS xotira limiti', 'Brauzer kirmaydi'),
                    perfMem ? item('JS xotira ishlatilgan', formatBytes(perfMem.used) + '  (' + perfMem.percent + '%)') : miss('JS xotira ishlatilgan', 'Brauzer kirmaydi'),
                    perfMem ? item('JS xotira jami', formatBytes(perfMem.total)) : miss('JS xotira jami', 'Brauzer kirmaydi'),
                    quota !== null ? item('Saqlash kvotasi (brauzer)', formatBytes(quota)) : miss('Saqlash kvotasi', 'Brauzer kirmaydi'),
                    quota !== null ? item('Saqlash band', formatBytes(usage) + '  (' + usePct + '%)') : miss('Saqlash band', 'Brauzer kirmaydi'),
                    quota !== null ? item('Saqlash bo‘sh', formatBytes(quota - usage)) : miss('Saqlash bo‘sh', 'Brauzer kirmaydi'),
                    (persisted === true || persisted === false) ? item('Doimiy saqlash (persisted)', persisted ? 'Ha' : 'Yo‘q') : miss('Doimiy saqlash', 'Brauzer kirmaydi')
                ]
            },
            {
                title: 'Batareya', icon: 'ic_3d_battery', items: [
                    bat ? item('Quvvat darajasi', bat.level + '%') : miss('Quvvat darajasi', 'Batareya API mavjud emas'),
                    bat ? item('Holat', bat.charging ? 'Quvvatlanmoqda' : 'Batareyada') : miss('Holat', 'Batareya API mavjud emas'),
                    bat && bat.charging ? item('To‘liq quvvatlanish vaqti', bat.chargingTime === 0 ? 'To‘lgan' : (formatDuration(bat.chargingTime) || 'Hisoblanmoqda…')) : miss('To‘liq quvvatlanish vaqti', bat ? 'Quvvatlanmoqda emas' : 'Batareya API mavjud emas'),
                    bat && !bat.charging ? item('Quvvat tugash vaqti', formatDuration(bat.dischargingTime) || 'Hisoblanmoqda…') : miss('Quvvat tugash vaqti', bat ? 'Quvvatlanmoqda' : 'Batareya API mavjud emas'),
                    miss('Harorat', 'Brauzerda mavjud emas'),
                    miss('Kuchlanish', 'Brauzerda mavjud emas'),
                    miss('Texnologiya (Li-ion va h.k.)', 'Brauzerda mavjud emas'),
                    miss('Batareya salomatligi', 'Brauzerda mavjud emas'),
                    item('Batareya API', batterySupported ? 'Mavjud' : 'Mavjud emas')
                ]
            },
            {
                title: 'Protsessor va grafika', icon: 'ic_3d_cpu', items: [
                    item('Mantiqiy yadrolar', cores > 0 ? String(cores) : UNK),
                    arch ? item('Arxitektura', arch) : miss('Arxitektura', 'Brauzer kirmaydi'),
                    bitness ? item('Bitligi', bitness + '-bit') : miss('Bitligi', 'Brauzer kirmaydi'),
                    item('Platforma (navigator.platform)', navPlatform),
                    glVendor ? item('GPU ishlab chiqaruvchi', glVendor) : miss('GPU ishlab chiqaruvchi', 'WebGL mavjud emas'),
                    glRenderer ? item('GPU renderer', glRenderer) : miss('GPU renderer', 'WebGL mavjud emas'),
                    glVersion ? item('WebGL versiyasi', glVersion + (gl && gl.webgl2 ? ' (WebGL 2)' : '')) : miss('WebGL versiyasi', 'WebGL mavjud emas'),
                    glShading ? item('GLSL versiyasi', glShading) : miss('GLSL versiyasi', 'WebGL mavjud emas'),
                    item('WebGPU', webgpu ? 'Mavjud' : 'Mavjud emas')
                ]
            },
            {
                title: 'Ekran', icon: 'ic_3d_display', items: [
                    item('Jismoniy o‘lcham (taxminiy)', physW + ' × ' + physH + ' px'),
                    item('Ekran (CSS px)', sw + ' × ' + sh + ' px'),
                    item('Mavjud maydon', aw + ' × ' + ah + ' px'),
                    item('Oyna o‘lchami', innerW + ' × ' + innerH + ' px'),
                    item('Qurilma piksel nisbati', dpr + 'x'),
                    item('Rang chuqurligi', colorDepth + '-bit'),
                    item('Yo‘nalish', orientationLabel() + (safe(function () { return screen.orientation && screen.orientation.angle; }, null) !== null ? '  •  ' + screen.orientation.angle + '°' : '')),
                    hz ? item('Yangilanish tezligi', '≈ ' + hz + ' Hz (rAF bilan baholangan)') : miss('Yangilanish tezligi', 'Aniqlanmadi'),
                    item('Sensorli nuqtalar', String(touchPoints)),
                    item('Keng rang gamuti (P3)', matchMediaSafe('(color-gamut: p3)') ? 'Ha' : 'Yo‘q'),
                    item('HDR ekran', matchMediaSafe('(dynamic-range: high)') ? 'Ha' : 'Yo‘q'),
                    item('Qurilma formati', matchMediaSafe('(pointer: coarse)') ? 'Sensorli (coarse)' : 'Aniq ko‘rsatkich (fine)')
                ]
            },
            {
                title: 'Tarmoq', icon: 'ic_3d_network', items: [
                    item('Holat', online ? 'Onlayn' : 'Oflayn'),
                    connType ? item('Ulanish turi', connType) : miss('Ulanish turi', 'Brauzer ko‘rsatmaydi'),
                    effType ? item('Samarali tur (effectiveType)', effType) : miss('Samarali tur', 'Brauzer ko‘rsatmaydi'),
                    downlink !== null ? item('Downlink (tezlik bahosi)', downlink + ' Mbit/s') : miss('Downlink', 'Brauzer ko‘rsatmaydi'),
                    rtt !== null ? item('RTT (kechikish bahosi)', rtt + ' ms') : miss('RTT', 'Brauzer ko‘rsatmaydi'),
                    saveData !== null ? item('Save-Data', saveData ? 'Yoqilgan' : 'O‘chirilgan') : miss('Save-Data', 'Brauzer ko‘rsatmaydi'),
                    miss('VPN', 'Brauzer aniqlay olmaydi'),
                    item('Network Information API', netInfoSupported ? 'Mavjud' : 'Mavjud emas')
                ]
            },
            {
                title: 'Tizim, til va vaqt', icon: 'ic_3d_system', items: [
                    item('Til', li.languageName),
                    item('Asosiy lokal', li.navLang),
                    item('Tillar ro‘yxati', li.languages),
                    item('Mintaqa', li.regionName ? li.regionName + (li.regionCode ? ' (' + li.regionCode + ')' : '') : UNK),
                    item('To‘liq lokal', li.localeDisplay),
                    item('Vaqt zonasi', li.timeZone),
                    item('UTC farqi', li.utcOffset),
                    item('Kalendar', li.calendar),
                    item('Raqamlash tizimi', li.numbering),
                    item('Soat formati', li.hourCycle),
                    item('Cookies', safe(function () { return navigator.cookieEnabled; }, false) ? 'Yoqilgan' : 'O‘chirilgan'),
                    item('Do Not Track', (function () { const d = navigator.doNotTrack; return d === '1' ? 'Yoqilgan' : (d === '0' ? 'O‘chirilgan' : 'Ko‘rsatilmagan'); })()),
                    item('Tizim mavzusi', matchMediaSafe('(prefers-color-scheme: dark)') ? 'Qorong‘i' : 'Yorug‘'),
                    item('Harakatni kamaytirish', matchMediaSafe('(prefers-reduced-motion: reduce)') ? 'Yoqilgan' : 'O‘chirilgan'),
                    media ? item('Media qurilmalar', 'Kamera: ' + media.videoinput + '  •  Mikrofon: ' + media.audioinput + '  •  Dinamik: ' + media.audiooutput) : miss('Media qurilmalar', 'Brauzer ko‘rsatmaydi')
                ]
            },
            {
                title: 'Brauzer va muhit', icon: 'ic_globe', items: [
                    item('Brauzer', parsed.browser + (parsed.browserVersion ? ' ' + parsed.browserVersion : '')),
                    item('Dvigatel', parsed.engine),
                    brandsText ? item('Brendlar', brandsText) : miss('Brendlar', 'Brauzer ko‘rsatmaydi'),
                    item('Ishlab chiqaruvchi (vendor)', safe(function () { return navigator.vendor; }, '') || UNK),
                    item('Platforma', platform || UNK),
                    item('User-Agent', ua || UNK),
                    item('Kodlash', safe(function () { return document.characterSet; }, '') || UNK),
                    item('JavaScript', 'Yoqilgan'),
                    item('Xavfsiz kontekst (HTTPS)', window.isSecureContext ? 'Ha' : 'Yo‘q'),
                    item('Til (HTTP)', safe(function () { return navigator.language; }, '') || UNK),
                    item('Onlayn holat', online ? 'Ha' : 'Yo‘q')
                ]
            },
            {
                title: 'Qurilma imkoniyatlari', icon: 'ic_layers', items: features.map(function (f) {
                    return { k: f[0], v: f[1] ? 'Mavjud' : 'Mavjud emas', missing: !f[1] ? false : false, off: !f[1] };
                })
            }
        ];

        // Eski brauzerlarda qo‘shimcha tekshiruv
        if (!uad) groups[7].items.unshift(miss('User-Agent Client Hints', 'Brauzer qo‘llab-quvvatlamaydi'));

        const profile = {
            detectedAt: Date.now(),
            deviceName: deviceName,
            manufacturer: manufacturer,
            model: model,
            platform: platform,
            osVersion: osVersion,
            osLabel: osLabel,
            kind: kind,
            browserName: parsed.browser,
            browserVersion: parsed.browserVersion,
            modeLabel: modeLabel,
            cards: cards,
            groups: groups
        };
        return profile;
    }

    // ---------------------------------------------------------------------
    // Matn ko‘rinishi (nusxalash uchun)
    // ---------------------------------------------------------------------

    function toText(profile) {
        const lines = [];
        lines.push('ByteQuiz — Qurilma pasporti');
        lines.push('Sana: ' + new Date(profile.detectedAt).toLocaleString('uz-UZ'));
        lines.push('Qurilma: ' + profile.deviceName + ' (' + profile.manufacturer + ')');
        lines.push('');
        for (let g = 0; g < profile.groups.length; g++) {
            const grp = profile.groups[g];
            lines.push('■ ' + grp.title.toUpperCase());
            for (let i = 0; i < grp.items.length; i++) {
                const it = grp.items[i];
                lines.push('  ' + it.k + ': ' + it.v);
            }
            lines.push('');
        }
        return lines.join('\n').trim();
    }

    window.BQDevice = {
        detect: detect,
        toText: toText,
        formatBytes: formatBytes,
        formatDuration: formatDuration
    };
})();

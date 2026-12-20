/* ==========================================================================
   ByteQuiz Web — ilova mantig‘i
   Android ilovadagi oqim va qoidalar asosida (splash → onboarding → 4 tab →
   viktorina → natija → profil), qurilma pasporti va PWA bilan.
   ========================================================================== */
(function () {
    'use strict';

    // ---------------------------------------------------------------------
    //  Doimiylar
    // ---------------------------------------------------------------------

    var KEYS = {
        theme: 'bq_theme',
        profile: 'bq_profile',
        photo: 'bq_photo',
        stats: 'bq_stats',
        history: 'bq_history',
        last: 'bq_last',
        onboarded: 'bq_onboarded'
    };

    var HISTORY_LIMIT = 20;
    var MIXED_QUESTION_COUNT = 20;
    var QUESTION_TIME_MS = 15000;
    var BASE_POINTS = 100;
    var TIME_BONUS_PER_SECOND = 5;
    var OPTION_LETTERS = ['A', 'B', 'C', 'D'];
    var SPLASH_MS = 2480;

    var HINTS = [
        'Chapga suring — operativ xotira kartasi ochiladi',
        'Chapga suring — doimiy xotira kartasi ochiladi',
        'Chapga suring — batareya kartasi ochiladi',
        'Chapga suring — protsessor kartasi ochiladi',
        'Chapga suring — ekran kartasi ochiladi',
        'Chapga suring — tarmoq kartasi ochiladi',
        'Chapga suring — tizim va til kartasi ochiladi',
        'Boshiga qaytish uchun o‘ngga suring'
    ];

    var ONB_STEPS = [
        {
            kicker: '1-QADAM  •  BILIM SINOVI',
            title: '200 ta test. Bitta maqsad.',
            desc: 'Dasturlash va Linux bo‘yicha 200 ta savol — boshlang‘ichdan professional darajagacha. Har bir javobdan so‘ng izoh va daraja ko‘rsatiladi.'
        },
        {
            kicker: '2-QADAM  •  QURILMA PASPORTI',
            title: 'Telefoningiz — o‘quv laboratoriyangiz.',
            desc: 'Qurilma nomi, operativ xotira, doimiy xotira, batareya, protsessor, ekran, tarmoq va til avtomatik aniqlanadi. HOME bo‘limida 8 ta suvli shisha kartani chapga surib ko‘ring.'
        },
        {
            kicker: '3-QADAM  •  NATIJA VA DARAJA',
            title: 'Xatolaringiz — eng yaxshi ustoz.',
            desc: 'Har testdan so‘ng to‘g‘ri javoblar soni, foiz, daraja va xatolar tahlili ko‘rsatiladi. Xatolarni qayta ishlab, Senior yoki Tech Lead darajasiga chiqing.'
        }
    ];

    var RANKS = [
        { name: 'Junior', desc: 'Asoslar mustahkamlanmoqda. Har bir xato — yangi bilim!', color: 'var(--text-secondary)' },
        { name: 'Middle', desc: 'Yaxshi natija! Yana bir oz mashq bilan Senior darajasiga chiqasiz.', color: 'var(--text-primary)' },
        { name: 'Senior', desc: 'Ajoyib! Siz yuqori darajadagi mutaxassissiz.', color: 'var(--correct)' },
        { name: 'Tech Lead', desc: 'Zo‘r! Haqiqiy texnik yetakchi darajasidasiz.', color: 'var(--warning)' }
    ];

    var CATEGORY_ICONS = [
        'ic_fav_basics', 'ic_fav_java', 'ic_fav_python', 'ic_fav_algo',
        'ic_fav_web', 'ic_fav_db', 'ic_fav_linux_basics', 'ic_fav_linux_admin'
    ];

    // ---------------------------------------------------------------------
    //  Yordamchilar
    // ---------------------------------------------------------------------

    function $(id) { return document.getElementById(id); }

    function esc(value) {
        return String(value === null || value === undefined ? '' : value).replace(/[&<>"']/g, function (ch) {
            switch (ch) {
                case '&': return '&amp;';
                case '<': return '&lt;';
                case '>': return '&gt;';
                case '"': return '&quot;';
                default: return '&#39;';
            }
        });
    }

    function pad2(n) { return n < 10 ? '0' + n : String(n); }

    function fmtDate(ts) {
        if (!ts) return '';
        var d = new Date(ts);
        return pad2(d.getDate()) + '.' + pad2(d.getMonth() + 1) + '.' + d.getFullYear() +
            '  •  ' + pad2(d.getHours()) + ':' + pad2(d.getMinutes());
    }

    function fmtDateTime(ts) {
        if (!ts) return '';
        var d = new Date(ts);
        return pad2(d.getDate()) + '.' + pad2(d.getMonth() + 1) + '.' + d.getFullYear() +
            '  •  ' + pad2(d.getHours()) + ':' + pad2(d.getMinutes()) + ':' + pad2(d.getSeconds());
    }

    function shuffle(arr) {
        var a = arr.slice();
        for (var i = a.length - 1; i > 0; i--) {
            var j = Math.floor(Math.random() * (i + 1));
            var t = a[i];
            a[i] = a[j];
            a[j] = t;
        }
        return a;
    }

    function reducedMotion() {
        try {
            return !!(window.matchMedia && window.matchMedia('(prefers-reduced-motion: reduce)').matches);
        } catch (e) {
            return false;
        }
    }

    function buzz(ms) {
        try {
            if (navigator.userActivation && !navigator.userActivation.hasBeenActive) return;
            if (typeof navigator.vibrate === 'function') navigator.vibrate(ms);
        } catch (e) { /* muhim emas */ }
    }

    function categoryIcon(cat) {
        var cats = window.BQ_CATEGORIES || [];
        var i = cats.indexOf(cat);
        if (i >= 0 && CATEGORY_ICONS[i]) return CATEGORY_ICONS[i];
        return 'ic_fav_mixed';
    }

    function isMixedLabel(label) {
        return label === 'Aralash test';
    }

    function isStandalone() {
        try {
            return !!(window.matchMedia('(display-mode: standalone)').matches ||
                window.matchMedia('(display-mode: fullscreen)').matches ||
                window.matchMedia('(display-mode: minimal-ui)').matches ||
                navigator.standalone === true);
        } catch (e) {
            return false;
        }
    }

    // ---------------------------------------------------------------------
    //  Xotira
    // ---------------------------------------------------------------------

    var store = {
        get: function (key, fallback) {
            try {
                var v = localStorage.getItem(key);
                return v === null ? fallback : v;
            } catch (e) {
                return fallback;
            }
        },
        set: function (key, value) {
            try {
                localStorage.setItem(key, value);
                return true;
            } catch (e) {
                return false;
            }
        },
        remove: function (key) {
            try { localStorage.removeItem(key); } catch (e) { /* muhim emas */ }
        },
        getJSON: function (key, fallback) {
            var raw = this.get(key, null);
            if (!raw) return fallback;
            try { return JSON.parse(raw); } catch (e) { return fallback; }
        },
        setJSON: function (key, value) {
            try {
                return this.set(key, JSON.stringify(value));
            } catch (e) {
                return false;
            }
        }
    };

    function normalizeProfile(raw) {
        var p = (raw && typeof raw === 'object') ? raw : {};
        var age = parseInt(p.age, 10);
        return {
            first: typeof p.first === 'string' ? p.first.slice(0, 30) : '',
            last: typeof p.last === 'string' ? p.last.slice(0, 30) : '',
            age: (isFinite(age) && age >= 5 && age <= 120) ? age : null
        };
    }

    function normalizeStats(raw) {
        var s = (raw && typeof raw === 'object') ? raw : {};
        var attempts = Math.max(0, parseInt(s.attempts, 10) || 0);
        var best = parseInt(s.bestPercent, 10);
        return {
            attempts: attempts,
            totalCorrect: Math.max(0, parseInt(s.totalCorrect, 10) || 0),
            sumPercent: Math.max(0, parseInt(s.sumPercent, 10) || 0),
            bestPercent: (isFinite(best) && best >= 0) ? Math.min(100, best) : -1,
            bestScore: Math.max(0, parseInt(s.bestScore, 10) || 0)
        };
    }

    function normalizeHistory(raw) {
        if (!Array.isArray(raw)) return [];
        var out = [];
        for (var i = 0; i < raw.length && out.length < HISTORY_LIMIT; i++) {
            var a = raw[i];
            if (!a || typeof a !== 'object') continue;
            var total = parseInt(a.total, 10) || 0;
            if (total <= 0) continue;
            out.push({
                category: typeof a.category === 'string' ? a.category : 'Aralash test',
                total: total,
                correct: Math.max(0, parseInt(a.correct, 10) || 0),
                wrong: Math.max(0, parseInt(a.wrong, 10) || 0),
                score: Math.max(0, parseInt(a.score, 10) || 0),
                percent: Math.max(0, Math.min(100, parseInt(a.percent, 10) || 0)),
                maxStreak: Math.max(0, parseInt(a.maxStreak, 10) || 0),
                time: parseInt(a.time, 10) || 0,
                newRecord: !!a.newRecord,
                firstRecord: !!a.firstRecord,
                bestPercent: parseInt(a.bestPercent, 10),
                bestScore: Math.max(0, parseInt(a.bestScore, 10) || 0)
            });
        }
        return out;
    }

    function normalizeLast(raw) {
        if (!raw || typeof raw !== 'object') return null;
        var total = parseInt(raw.total, 10) || 0;
        if (total <= 0) return null;
        var wrongItems = [];
        if (Array.isArray(raw.wrongItems)) {
            for (var i = 0; i < raw.wrongItems.length; i++) {
                var w = raw.wrongItems[i];
                if (!w || typeof w !== 'object') continue;
                wrongItems.push({
                    question: typeof w.question === 'string' ? w.question : '',
                    topic: typeof w.topic === 'string' ? w.topic : '',
                    yourLetter: typeof w.yourLetter === 'string' ? w.yourLetter : '',
                    yourText: typeof w.yourText === 'string' ? w.yourText : '',
                    correctLetter: typeof w.correctLetter === 'string' ? w.correctLetter : '',
                    correctText: typeof w.correctText === 'string' ? w.correctText : '',
                    explanation: typeof w.explanation === 'string' ? w.explanation : ''
                });
            }
        }
        return {
            category: typeof raw.category === 'string' ? raw.category : 'Aralash test',
            total: total,
            correct: Math.max(0, parseInt(raw.correct, 10) || 0),
            wrong: Math.max(0, parseInt(raw.wrong, 10) || 0),
            score: Math.max(0, parseInt(raw.score, 10) || 0),
            percent: Math.max(0, Math.min(100, parseInt(raw.percent, 10) || 0)),
            maxStreak: Math.max(0, parseInt(raw.maxStreak, 10) || 0),
            time: parseInt(raw.time, 10) || 0,
            newRecord: !!raw.newRecord,
            firstRecord: !!raw.firstRecord,
            bestPercent: parseInt(raw.bestPercent, 10),
            bestScore: Math.max(0, parseInt(raw.bestScore, 10) || 0),
            wrongItems: wrongItems
        };
    }

    // ---------------------------------------------------------------------
    //  Holat
    // ---------------------------------------------------------------------

    var state = {
        screen: 'splash',
        tab: 0,
        onboarded: store.get(KEYS.onboarded, '0') === '1',
        profile: normalizeProfile(store.getJSON(KEYS.profile, null)),
        photo: store.get(KEYS.photo, '') || '',
        stats: normalizeStats(store.getJSON(KEYS.stats, null)),
        history: normalizeHistory(store.getJSON(KEYS.history, null)),
        lastAttempt: normalizeLast(store.getJSON(KEYS.last, null)),
        device: null,
        pagerIndex: 0,
        onbStep: 0,
        quiz: null,
        sheetOpen: false,
        sheetOpener: null,
        modalOpen: false,
        modalOpts: null,
        modalReturnFocus: null,
        natijaAnimate: false,
        deferredInstall: null,
        pagerJustDragged: false
    };

    var toastTimer = 0;

    // ---------------------------------------------------------------------
    //  Toast
    // ---------------------------------------------------------------------

    function toast(message) {
        var el = $('toast');
        if (!el) return;
        el.textContent = message;
        el.classList.add('show');
        clearTimeout(toastTimer);
        toastTimer = setTimeout(function () {
            el.classList.remove('show');
        }, 2300);
    }

    // ---------------------------------------------------------------------
    //  Modal
    // ---------------------------------------------------------------------

    function openModal(opts) {
        if (state.modalOpen) closeModal(false);
        var root = $('modalRoot');
        var o = opts || {};
        state.modalOpen = true;
        state.modalOpts = o;
        state.modalReturnFocus = document.activeElement;
        var cancelHtml = o.hideCancel ? '' : (
            '<button class="btn btn-secondary" type="button" data-modal-cancel="1">' +
            esc(o.cancelLabel || 'Bekor qilish') + '</button>'
        );
        var confirmClass = o.danger ? 'btn-danger-solid' : 'btn-primary';
        root.innerHTML =
            '<div class="modal-backdrop" data-modal-close="1"></div>' +
            '<div class="modal-card" role="dialog" aria-modal="true" aria-labelledby="modalTitle">' +
            '<h3 id="modalTitle">' + esc(o.title || '') + '</h3>' +
            '<p>' + esc(o.message || '') + '</p>' +
            '<div class="modal-actions">' + cancelHtml +
            '<button class="btn ' + confirmClass + '" type="button" data-modal-confirm="1">' +
            esc(o.confirmLabel || 'OK') + '</button>' +
            '</div></div>';
        root.hidden = false;
        root.onclick = function (e) {
            var target = e.target && e.target.closest ? e.target.closest('[data-modal-confirm],[data-modal-cancel],[data-modal-close]') : null;
            if (!target) return;
            if (target.hasAttribute('data-modal-confirm')) {
                var fn = o.onConfirm;
                closeModal(true);
                if (typeof fn === 'function') fn();
            } else {
                closeModal(false);
            }
        };
        var confirm = root.querySelector('[data-modal-confirm]');
        if (confirm) {
            try { confirm.focus({ preventScroll: true }); } catch (e) { confirm.focus(); }
        }
        if (typeof o.onOpen === 'function') o.onOpen();
    }

    function closeModal(confirmed) {
        if (!state.modalOpen) return;
        var opts = state.modalOpts || {};
        var root = $('modalRoot');
        state.modalOpen = false;
        state.modalOpts = null;
        root.hidden = true;
        root.innerHTML = '';
        root.onclick = null;
        var back = state.modalReturnFocus;
        state.modalReturnFocus = null;
        if (back && typeof back.focus === 'function' && document.contains(back)) {
            try { back.focus({ preventScroll: true }); } catch (e) { /* muhim emas */ }
        }
        if (typeof opts.onClose === 'function') opts.onClose(!!confirmed);
    }

    // ---------------------------------------------------------------------
    //  Mavzu
    // ---------------------------------------------------------------------

    function currentTheme() {
        return document.documentElement.getAttribute('data-theme') === 'dark' ? 'dark' : 'light';
    }

    function updateThemeLabels() {
        var dark = currentTheme() === 'dark';
        var value = $('themeValue');
        var chip = $('themeChip');
        if (value) value.textContent = dark ? 'Qorong‘i rejim  •  Midnight' : 'Yorug‘ rejim  •  Toza oq';
        if (chip) chip.textContent = dark ? 'Oq rejim' : 'Midnight';
    }

    function applyTheme(theme) {
        document.documentElement.setAttribute('data-theme', theme);
        var meta = document.querySelector('meta[name="theme-color"]');
        if (meta) meta.setAttribute('content', theme === 'dark' ? '#0A0E15' : '#FFFFFF');
        store.set(KEYS.theme, theme);
        updateThemeLabels();
    }

    function toggleTheme(source, event) {
        var next = currentTheme() === 'dark' ? 'light' : 'dark';
        var x = window.innerWidth / 2;
        var y = window.innerHeight / 2;
        if (event && (event.clientX || event.clientY)) {
            x = event.clientX;
            y = event.clientY;
        } else if (source && source.getBoundingClientRect) {
            var r = source.getBoundingClientRect();
            x = r.left + r.width / 2;
            y = r.top + r.height / 2;
        }
        var radius = Math.hypot(Math.max(x, window.innerWidth - x), Math.max(y, window.innerHeight - y));
        if (document.startViewTransition && !reducedMotion()) {
            var transition = document.startViewTransition(function () { applyTheme(next); });
            transition.ready.then(function () {
                document.documentElement.animate(
                    { clipPath: ['circle(0px at ' + x + 'px ' + y + 'px)', 'circle(' + radius + 'px at ' + x + 'px ' + y + 'px)'] },
                    { duration: 560, easing: 'cubic-bezier(.2, .8, .2, 1)', pseudoElement: '::view-transition-new(root)' }
                );
            }).catch(function () { /* muhim emas */ });
        } else {
            applyTheme(next);
            if (!reducedMotion()) {
                var wave = document.createElement('span');
                wave.className = 'ripple-wave';
                wave.style.left = (x - radius) + 'px';
                wave.style.top = (y - radius) + 'px';
                wave.style.width = (radius * 2) + 'px';
                wave.style.height = (radius * 2) + 'px';
                wave.style.background = next === 'dark' ? '#0A0E15' : '#FFFFFF';
                var root = $('rippleRoot');
                if (root) {
                    root.appendChild(wave);
                    setTimeout(function () { if (wave.parentNode) wave.parentNode.removeChild(wave); }, 700);
                }
            }
        }
    }

    // ---------------------------------------------------------------------
    //  Ekranlar
    // ---------------------------------------------------------------------

    function showScreen(name) {
        state.screen = name;
        var map = {
            splash: 'screen-splash',
            onboarding: 'screen-onboarding',
            main: 'screen-main',
            quiz: 'screen-quiz'
        };
        Object.keys(map).forEach(function (key) {
            var el = $(map[key]);
            if (!el) return;
            el.hidden = key !== name;
        });
        var shell = $('shell');
        if (shell) shell.setAttribute('data-screen', name);
        if (name === 'main') {
            requestAnimationFrame(function () {
                layoutPager();
                scrollToPage(state.pagerIndex, false);
                positionNavIndicator(state.tab, false);
            });
        }
    }

    // ---------------------------------------------------------------------
    //  Splash
    // ---------------------------------------------------------------------

    function buildSplash() {
        var brand = $('splashBrand');
        if (!brand) return;
        brand.innerHTML = '';
        var letters = 'ByteQuiz';
        for (var i = 0; i < letters.length; i++) {
            var span = document.createElement('span');
            span.className = 'splash-letter';
            span.style.setProperty('--i', String(i));
            span.textContent = letters.charAt(i);
            brand.appendChild(span);
        }
    }

    function afterSplash() {
        var splash = $('screen-splash');
        if (!splash) return;
        splash.classList.add('is-leaving');
        setTimeout(function () {
            splash.hidden = true;
            splash.classList.remove('is-leaving');
        }, 360);
        if (state.onboarded) {
            showScreen('main');
            var initialTab = tabFromHash();
            refreshProfile();
            renderNatija();
            setTab(initialTab, { instant: true });
        } else {
            showScreen('onboarding');
            showOnbStep(0, true);
        }
    }

    function tabFromHash() {
        var hash = String(location.hash || '').replace('#', '').toLowerCase();
        if (hash === 'testlar' || hash === 'tests') return 1;
        if (hash === 'natija' || hash === 'result') return 2;
        if (hash === 'profil' || hash === 'profile') return 3;
        return 0;
    }

    // ---------------------------------------------------------------------
    //  Onboarding
    // ---------------------------------------------------------------------

    function showOnbStep(step, instant) {
        var i = Math.max(0, Math.min(ONB_STEPS.length - 1, step));
        state.onbStep = i;
        var stages = document.querySelectorAll('#onbHero .hero-stage');
        for (var s = 0; s < stages.length; s++) {
            stages[s].classList.toggle('is-active', parseInt(stages[s].getAttribute('data-step'), 10) === i);
        }
        var data = ONB_STEPS[i];
        var kicker = $('onbKicker');
        var title = $('onbTitle');
        var desc = $('onbDesc');
        if (kicker) kicker.textContent = data.kicker;
        if (title) title.textContent = data.title;
        if (desc) desc.textContent = data.desc;
        var label = $('onbNextLabel');
        if (label) label.textContent = i === ONB_STEPS.length - 1 ? 'Boshlash' : 'Keyingi';
        var dots = $('onbDots');
        if (dots) {
            var spans = dots.querySelectorAll('span');
            for (var d = 0; d < spans.length; d++) spans[d].classList.toggle('active', d === i);
        }
        if (!instant) {
            var text = document.querySelector('.onb-text');
            if (text) {
                text.classList.remove('swap');
                void text.offsetWidth;
                text.classList.add('swap');
            }
        }
    }

    function openOnbDetails() {
        var details = $('onbDetails');
        if (!details) return;
        var top = document.querySelector('.screen-onboarding > .onb-top');
        var body = $('onbBody');
        var footer = $('onbFooter');
        if (top) top.hidden = true;
        if (body) body.hidden = true;
        if (footer) footer.hidden = true;
        details.hidden = false;
        var err = $('onbDetailsError');
        if (err) { err.hidden = true; err.textContent = ''; }
        ['onbFirst', 'onbLast', 'onbAge'].forEach(function (id) {
            var el = $(id);
            if (el) el.classList.remove('invalid');
        });
        var p = state.profile;
        if ($('onbFirst')) $('onbFirst').value = p.first || '';
        if ($('onbLast')) $('onbLast').value = p.last || '';
        if ($('onbAge')) $('onbAge').value = p.age ? String(p.age) : '';
        refreshAvatars();
        setTimeout(function () {
            if ($('onbFirst')) {
                try { $('onbFirst').focus({ preventScroll: true }); } catch (e) { $('onbFirst').focus(); }
            }
        }, 120);
    }

    function closeOnbDetails() {
        var details = $('onbDetails');
        if (!details) return;
        details.hidden = true;
        var top = document.querySelector('.screen-onboarding > .onb-top');
        var body = $('onbBody');
        var footer = $('onbFooter');
        if (top) top.hidden = false;
        if (body) body.hidden = false;
        if (footer) footer.hidden = false;
        var err = $('onbDetailsError');
        if (err) { err.hidden = true; err.textContent = ''; }
    }

    function validateName(raw, label) {
        var value = String(raw || '').trim().replace(/\s+/g, ' ');
        if (value.length < 2) {
            return { ok: false, value: value, message: label + 'ni kiriting (kamida 2 ta harf)' };
        }
        if (value.length > 30) {
            return { ok: false, value: value, message: label + ' 30 ta harfdan oshmasligi kerak' };
        }
        if (!/^[\p{L}\p{M}][\p{L}\p{M}ʻʼ‘’' -]*$/u.test(value)) {
            return { ok: false, value: value, message: label + 'da faqat harflar bo‘lishi mumkin' };
        }
        return { ok: true, value: value };
    }

    function validateAge(raw) {
        var value = String(raw || '').trim();
        if (!/^\d{1,3}$/.test(value)) {
            return { ok: false, message: 'Yoshni 5 dan 120 gacha kiriting' };
        }
        var age = parseInt(value, 10);
        if (age < 5 || age > 120) {
            return { ok: false, message: 'Yoshni 5 dan 120 gacha kiriting' };
        }
        return { ok: true, value: age };
    }

    function markField(id, invalid) {
        var el = $(id);
        if (!el) return;
        el.classList.toggle('invalid', !!invalid);
        el.setAttribute('aria-invalid', invalid ? 'true' : 'false');
    }

    function saveOnbDetails() {
        var first = validateName($('onbFirst') ? $('onbFirst').value : '', 'Ism');
        var last = validateName($('onbLast') ? $('onbLast').value : '', 'Familiya');
        var age = validateAge($('onbAge') ? $('onbAge').value : '');
        markField('onbFirst', !first.ok);
        markField('onbLast', !last.ok);
        markField('onbAge', !age.ok);
        var err = $('onbDetailsError');
        if (!first.ok || !last.ok || !age.ok) {
            if (err) {
                err.textContent = !first.ok ? first.message : (!last.ok ? last.message : age.message);
                err.hidden = false;
            }
            var focusId = !first.ok ? 'onbFirst' : (!last.ok ? 'onbLast' : 'onbAge');
            if ($(focusId)) {
                try { $(focusId).focus({ preventScroll: true }); } catch (e) { $(focusId).focus(); }
            }
            return;
        }
        if (err) { err.hidden = true; err.textContent = ''; }
        state.profile = { first: first.value, last: last.value, age: age.value };
        store.setJSON(KEYS.profile, state.profile);
        completeOnboarding();
        toast('Ma’lumotlar saqlandi');
    }

    function completeOnboarding() {
        state.onboarded = true;
        store.set(KEYS.onboarded, '1');
        closeOnbDetails();
        refreshProfile();
        updateGreeting();
        showScreen('main');
        setTab(0, { instant: true });
    }

    // ---------------------------------------------------------------------
    //  Navigatsiya va tablar
    // ---------------------------------------------------------------------

    var TAB_HASHES = ['home', 'testlar', 'natija', 'profil'];

    function positionNavIndicator(index, animate) {
        var row = $('navRow');
        var ind = $('navIndicator');
        if (!row || !ind) return;
        var width = row.clientWidth / 4;
        if (width <= 0) return;
        ind.style.width = width + 'px';
        ind.classList.toggle('animate', !!animate);
        ind.style.transform = 'translateX(' + (index * width) + 'px)';
    }

    function setTab(index, opts) {
        var o = opts || {};
        var next = Math.max(0, Math.min(3, index));
        var prev = state.tab;
        var changed = prev !== next || !!o.force;
        state.tab = next;

        var pages = [$('tab-home'), $('tab-tests'), $('tab-natija'), $('tab-profile')];
        pages.forEach(function (page, i) {
            if (!page) return;
            if (i === next) {
                page.hidden = false;
                if (changed && !o.instant && !o.scrub) {
                    page.classList.remove('tab-enter-right', 'tab-enter-left');
                    void page.offsetWidth;
                    page.classList.add(next > prev ? 'tab-enter-right' : 'tab-enter-left');
                }
            } else {
                page.hidden = true;
                page.classList.remove('tab-enter-right', 'tab-enter-left');
            }
        });

        var items = $('navRow') ? $('navRow').querySelectorAll('.nav-item') : [];
        for (var i = 0; i < items.length; i++) {
            var active = i === next;
            items[i].classList.toggle('active', active);
            items[i].setAttribute('aria-selected', active ? 'true' : 'false');
            items[i].tabIndex = active ? 0 : -1;
        }
        positionNavIndicator(next, !o.instant && !o.scrub);

        if (changed) {
            var content = $('tabContent');
            if (content) content.scrollTop = 0;
            if (next === 2) {
                renderNatija();
            } else if (next === 3) {
                refreshProfile();
            } else if (next === 0) {
                updateGreeting();
                requestAnimationFrame(function () {
                    layoutPager();
                    scrollToPage(state.pagerIndex, false);
                });
            }
            try {
                history.replaceState(null, '', '#' + TAB_HASHES[next]);
            } catch (e) { /* muhim emas */ }
        }
    }

    function initNav() {
        var nav = $('bottomNav');
        var row = $('navRow');
        if (!nav || !row) return;

        function indexFromX(clientX) {
            var r = row.getBoundingClientRect();
            if (r.width <= 0) return 0;
            var rel = (clientX - r.left) / r.width;
            return Math.max(0, Math.min(3, Math.floor(rel * 4)));
        }

        var scrubbing = false;
        var pointerId = null;
        var startX = 0;
        var moved = false;

        nav.addEventListener('pointerdown', function (e) {
            if (e.button !== undefined && e.button !== 0) return;
            scrubbing = true;
            pointerId = e.pointerId;
            startX = e.clientX;
            moved = false;
            nav.classList.add('is-scrubbing');
            try { nav.setPointerCapture(e.pointerId); } catch (err) { /* muhim emas */ }
            var idx = indexFromX(e.clientX);
            if (idx !== state.tab) setTab(idx, { scrub: true });
        });

        nav.addEventListener('pointermove', function (e) {
            if (!scrubbing || e.pointerId !== pointerId) return;
            if (Math.abs(e.clientX - startX) > 6) moved = true;
            var idx = indexFromX(e.clientX);
            if (idx !== state.tab) setTab(idx, { scrub: true });
        });

        function endScrub(e) {
            if (!scrubbing || (e && e.pointerId !== pointerId)) return;
            scrubbing = false;
            pointerId = null;
            nav.classList.remove('is-scrubbing');
            var idx = e ? indexFromX(e.clientX) : state.tab;
            setTab(idx, { instant: false });
            if (moved) {
                // Tugma bosilishi bilan tab almashinuvi ikki marta ishlamasin
                setTimeout(function () { moved = false; }, 0);
            }
        }

        nav.addEventListener('pointerup', endScrub);
        nav.addEventListener('pointercancel', function () {
            scrubbing = false;
            pointerId = null;
            nav.classList.remove('is-scrubbing');
            positionNavIndicator(state.tab, true);
        });

        row.addEventListener('click', function (e) {
            var btn = e.target && e.target.closest ? e.target.closest('.nav-item') : null;
            if (!btn) return;
            var idx = parseInt(btn.getAttribute('data-tab'), 10);
            if (isFinite(idx)) setTab(idx);
        });

        row.addEventListener('keydown', function (e) {
            if (e.key !== 'ArrowRight' && e.key !== 'ArrowLeft' && e.key !== 'Home' && e.key !== 'End') return;
            var idx = state.tab;
            if (e.key === 'ArrowRight') idx = Math.min(3, idx + 1);
            else if (e.key === 'ArrowLeft') idx = Math.max(0, idx - 1);
            else if (e.key === 'Home') idx = 0;
            else idx = 3;
            setTab(idx);
            var buttons = row.querySelectorAll('.nav-item');
            if (buttons[idx]) buttons[idx].focus();
            e.preventDefault();
        });
    }

    // ---------------------------------------------------------------------
    //  Home: qurilma kartalari va pager
    // ---------------------------------------------------------------------

    function pagerStep() {
        var pager = $('homePager');
        var card = document.querySelector('#pagerTrack .info-card');
        if (!pager || !card) return 0;
        var gap = 12;
        return card.getBoundingClientRect().width + gap;
    }

    function layoutPager() {
        var pager = $('homePager');
        if (!pager) return;
        if (!pager.clientWidth) return;
        var width = Math.max(200, pager.clientWidth - 60);
        pager.style.setProperty('--card-w', width + 'px');
    }

    var pagerAnim = 0;

    function cancelPagerAnim() {
        if (pagerAnim) {
            cancelAnimationFrame(pagerAnim);
            pagerAnim = 0;
        }
        var p = $('homePager');
        if (p) p.style.scrollSnapType = '';
    }

    function scrollToPage(index, smooth) {
        var pager = $('homePager');
        if (!pager) return;
        var step = pagerStep();
        if (step <= 0) return;
        var count = state.device && state.device.cards ? state.device.cards.length : 8;
        var idx = Math.max(0, Math.min(count - 1, index));
        var target = idx * step;
        cancelPagerAnim();
        if (!smooth || reducedMotion()) {
            try {
                pager.scrollTo({ left: target, behavior: 'auto' });
            } catch (e) {
                pager.scrollLeft = target;
            }
            return;
        }
        var from = pager.scrollLeft;
        var delta = target - from;
        if (Math.abs(delta) < 1) return;
        var duration = Math.max(240, Math.min(460, 220 + Math.abs(delta) / step * 140));
        var startTime = 0;
        pager.style.scrollSnapType = 'none';
        state.pagerIndex = idx;
        updatePagerUi();
        function frame(now) {
            if (!startTime) startTime = now;
            var t = Math.min(1, (now - startTime) / duration);
            var eased = 1 - Math.pow(1 - t, 3);
            var p = $('homePager');
            if (!p) { pagerAnim = 0; return; }
            p.scrollLeft = from + delta * eased;
            if (t < 1) {
                pagerAnim = requestAnimationFrame(frame);
            } else {
                pagerAnim = 0;
                p.style.scrollSnapType = '';
                p.scrollLeft = target;
                state.pagerIndex = idx;
                updatePagerUi();
            }
        }
        pagerAnim = requestAnimationFrame(frame);
    }

    function updatePagerUi() {
        var count = state.device && state.device.cards ? state.device.cards.length : 8;
        var idx = Math.max(0, Math.min(count - 1, state.pagerIndex));
        var counter = $('pagerCount');
        if (counter) counter.textContent = (idx + 1) + ' / ' + count;
        var dots = $('pagerDots');
        if (dots) {
            var list = dots.querySelectorAll('.pager-dot');
            for (var i = 0; i < list.length; i++) {
                list[i].classList.toggle('active', i === idx);
                list[i].setAttribute('aria-selected', i === idx ? 'true' : 'false');
            }
        }
        var prev = $('pagerPrev');
        var next = $('pagerNext');
        if (prev) prev.disabled = idx <= 0;
        if (next) next.disabled = idx >= count - 1;
        var hint = $('pagerHint');
        if (hint) hint.textContent = HINTS[Math.min(idx, HINTS.length - 1)];
    }

    function renderHomeCards() {
        var track = $('pagerTrack');
        if (!track) return;
        var d = state.device;
        if (!d || !d.cards || !d.cards.length) {
            track.innerHTML = '';
            return;
        }
        layoutPager();
        track.innerHTML = d.cards.map(function (card, i) {
            var rows = (card.rows || []).map(function (r) {
                return '<div class="info-row"><span class="k">' + esc(r.k) + '</span>' +
                    '<span class="v' + (r.na ? ' na' : '') + '">' + esc(r.v) + '</span></div>';
            }).join('');
            var chip = card.chip ? '<span class="info-chip">' + esc(card.chip) + '</span>' : '';
            var progress = (typeof card.progress === 'number' && isFinite(card.progress)) ?
                '<div class="progress info-progress"><div class="progress-fill ' + esc(card.progressClass || '') +
                '" style="width:' + Math.max(0, Math.min(100, card.progress)) + '%"></div></div>' : '';
            return '<article class="info-card" data-card="' + esc(card.id) + '" data-index="' + i + '"' +
                ' role="button" tabindex="0" aria-label="' + esc(card.label) + ' kartasi. Barcha ma’lumotlarni ko‘rish"' +
                ' style="--orb:' + esc(card.orb || 'rgba(62,107,224,.24)') + '">' +
                '<div class="info-top">' +
                '<span class="info-icon"><svg class="ic" aria-hidden="true"><use href="#i-' + esc(card.icon) + '"/></svg></span>' +
                '<div class="info-headings"><p class="info-label">' + esc(card.label) + '</p></div>' +
                '<span class="info-index">' + pad2(i + 1) + ' / ' + pad2(d.cards.length) + '</span>' +
                '</div>' +
                '<h3 class="info-value' + (card.compact ? ' compact' : '') + '">' + esc(card.value) + '</h3>' +
                '<p class="info-sub">' + esc(card.sub) + '</p>' + chip + progress +
                '<div class="info-rows">' + rows + '</div>' +
                '</article>';
        }).join('');
        var dots = $('pagerDots');
        if (dots) {
            dots.innerHTML = d.cards.map(function (card, i) {
                return '<button class="pager-dot' + (i === state.pagerIndex ? ' active' : '') +
                    '" type="button" role="tab" data-index="' + i + '" aria-label="' +
                    (i + 1) + '-karta: ' + esc(card.label) + '" aria-selected="' +
                    (i === state.pagerIndex ? 'true' : 'false') + '"></button>';
            }).join('');
        }
        updatePagerUi();
        requestAnimationFrame(function () { layoutPager(); scrollToPage(state.pagerIndex, false); });
    }

    function updateGreeting() {
        var el = $('homeGreeting');
        if (!el) return;
        var name = (state.profile.first || '').trim();
        el.textContent = 'Salom, ' + (name || 'foydalanuvchi');
    }

    function initHome() {
        var pager = $('homePager');
        if (pager) {
            pager.addEventListener('scroll', function () {
                if (pagerAnim) return;
                if (pager._raf) return;
                pager._raf = requestAnimationFrame(function () {
                    pager._raf = 0;
                    var step = pagerStep();
                    if (step <= 0) return;
                    var count = state.device && state.device.cards ? state.device.cards.length : 8;
                    var idx = Math.max(0, Math.min(count - 1, Math.round(pager.scrollLeft / step)));
                    if (idx !== state.pagerIndex) {
                        state.pagerIndex = idx;
                        updatePagerUi();
                    }
                });
            }, { passive: true });

            pager.addEventListener('keydown', function (e) {
                if (e.key === 'ArrowRight') {
                    scrollToPage(state.pagerIndex + 1, true);
                    e.preventDefault();
                } else if (e.key === 'ArrowLeft') {
                    scrollToPage(state.pagerIndex - 1, true);
                    e.preventDefault();
                }
            });

            // Kompyuterda sichqoncha bilan surg‘ish
            var drag = null;
            pager.addEventListener('wheel', function () { cancelPagerAnim(); }, { passive: true });
            pager.addEventListener('pointerdown', function (e) {
                cancelPagerAnim();
                if (e.pointerType !== 'mouse' || e.button !== 0) return;
                drag = { id: e.pointerId, startX: e.clientX, startLeft: pager.scrollLeft, moved: false };
            });
            window.addEventListener('pointermove', function (e) {
                if (!drag || e.pointerId !== drag.id) return;
                var dx = e.clientX - drag.startX;
                if (!drag.moved && Math.abs(dx) > 5) {
                    drag.moved = true;
                    pager.classList.add('dragging');
                    try { pager.setPointerCapture(e.pointerId); } catch (err) { /* muhim emas */ }
                }
                if (drag.moved) {
                    pager.scrollLeft = drag.startLeft - dx;
                    e.preventDefault();
                }
            });
            window.addEventListener('pointerup', function (e) {
                if (!drag || e.pointerId !== drag.id) return;
                var moved = drag.moved;
                drag = null;
                if (!moved) return;
                var step = pagerStep();
                var count = state.device && state.device.cards ? state.device.cards.length : 8;
                var idx = step > 0 ? Math.max(0, Math.min(count - 1, Math.round(pager.scrollLeft / step))) : 0;
                state.pagerIndex = idx;
                pager.classList.remove('dragging');
                updatePagerUi();
                scrollToPage(idx, true);
                state.pagerJustDragged = true;
                setTimeout(function () { state.pagerJustDragged = false; }, 140);
            });
            window.addEventListener('pointercancel', function (e) {
                if (!drag || e.pointerId !== drag.id) return;
                drag = null;
                pager.classList.remove('dragging');
            });

            // Sensorli ekranda surish paytida kartaning bosilishi oldini olish
            var touchStart = null;
            pager.addEventListener('touchstart', function (e) {
                cancelPagerAnim();
                if (e.touches && e.touches.length === 1) {
                    touchStart = { x: e.touches[0].clientX, y: e.touches[0].clientY };
                }
            }, { passive: true });
            pager.addEventListener('touchmove', function (e) {
                if (!touchStart || !e.touches || !e.touches.length) return;
                var dx = Math.abs(e.touches[0].clientX - touchStart.x);
                var dy = Math.abs(e.touches[0].clientY - touchStart.y);
                if (dx > 8 && dx > dy) state.pagerJustDragged = true;
            }, { passive: true });
            pager.addEventListener('touchend', function () {
                touchStart = null;
                setTimeout(function () { state.pagerJustDragged = false; }, 160);
            }, { passive: true });

            pager.addEventListener('click', function (e) {
                if (state.pagerJustDragged) return;
                var card = e.target && e.target.closest ? e.target.closest('.info-card') : null;
                if (!card) return;
                openDeviceSheet(card);
            });

            pager.addEventListener('keydown', function (e) {
                if (e.key !== 'Enter' && e.key !== ' ') return;
                var card = e.target && e.target.closest ? e.target.closest('.info-card') : null;
                if (!card) return;
                e.preventDefault();
                openDeviceSheet(card);
            });
        }

        var dots = $('pagerDots');
        if (dots) {
            dots.addEventListener('click', function (e) {
                var dot = e.target && e.target.closest ? e.target.closest('.pager-dot') : null;
                if (!dot) return;
                var idx = parseInt(dot.getAttribute('data-index'), 10);
                if (!isFinite(idx)) return;
                state.pagerIndex = idx;
                updatePagerUi();
                scrollToPage(idx, true);
            });
        }

        var prev = $('pagerPrev');
        var next = $('pagerNext');
        if (prev) prev.addEventListener('click', function () {
            state.pagerIndex = Math.max(0, state.pagerIndex - 1);
            updatePagerUi();
            scrollToPage(state.pagerIndex, true);
        });
        if (next) next.addEventListener('click', function () {
            var count = state.device && state.device.cards ? state.device.cards.length : 8;
            state.pagerIndex = Math.min(count - 1, state.pagerIndex + 1);
            updatePagerUi();
            scrollToPage(state.pagerIndex, true);
        });

        var all = $('btnAllDevice');
        if (all) all.addEventListener('click', function () { openDeviceSheet(all); });
        var start = $('btnHomeStart');
        if (start) start.addEventListener('click', function () { setTab(1); });
    }

    function refreshDevice(notify) {
        if (!window.BQDevice || typeof window.BQDevice.detect !== 'function') {
            if (notify) toast('Qurilma ma’lumotlari mavjud emas');
            return Promise.resolve();
        }
        return window.BQDevice.detect().then(function (profile) {
            state.device = profile;
            renderHomeCards();
            if (state.sheetOpen) renderSheet();
            if (notify) toast('Qurilma ma’lumotlari yangilandi');
        }).catch(function () {
            if (notify) toast('Ma’lumotlarni yangilab bo‘lmadi');
        });
    }

    // ---------------------------------------------------------------------
    //  Testlar ro‘yxati
    // ---------------------------------------------------------------------

    function renderTests() {
        var list = $('testsList');
        if (!list) return;
        var qs = window.BQ_QUESTIONS || [];
        var cats = window.BQ_CATEGORIES || [];
        var pill = $('testsTotalPill');
        if (pill) pill.textContent = cats.length + ' yo‘nalish  •  ' + qs.length + ' savol';

        list.innerHTML = cats.map(function (cat) {
            var sub = qs.filter(function (q) { return q.c === cat; });
            var counts = { 'Boshlang‘ich': 0, 'O‘rta': 0, 'Yuqori': 0 };
            var topics = [];
            sub.forEach(function (q) {
                if (counts[q.d] !== undefined) counts[q.d]++;
                if (topics.indexOf(q.t) < 0) topics.push(q.t);
            });
            var meta = 'Boshlang‘ich ' + counts['Boshlang‘ich'] + '  •  O‘rta ' + counts['O‘rta'] +
                '  •  Yuqori ' + counts['Yuqori'];
            var topicsText = topics.join('  •  ');
            return '<button class="test-item" type="button" data-cat="' + esc(cat) +
                '" aria-label="' + esc(cat) + ' testini boshlash">' +
                '<span class="test-icon"><svg class="ic" aria-hidden="true"><use href="#i-' + categoryIcon(cat) + '"/></svg></span>' +
                '<span class="test-body">' +
                '<span class="test-name-row"><span class="test-name">' + esc(cat) + '</span>' +
                '<span class="test-count">' + sub.length + ' savol</span></span>' +
                '<span class="test-meta">' + esc(meta) + '</span>' +
                '<span class="test-topics">' + esc(topicsText) + '</span>' +
                '</span>' +
                '<svg class="ic ic-18 test-arrow" aria-hidden="true"><use href="#i-ic_chevron_right"/></svg>' +
                '</button>';
        }).join('');
    }

    function initTests() {
        renderTests();
        var mixed = $('btnMixed');
        if (mixed) mixed.addEventListener('click', function () { startQuiz(null); });
        var list = $('testsList');
        if (list) {
            list.addEventListener('click', function (e) {
                var item = e.target && e.target.closest ? e.target.closest('.test-item') : null;
                if (!item) return;
                var cat = item.getAttribute('data-cat');
                if (cat) startQuiz(cat);
            });
        }
    }

    // ---------------------------------------------------------------------
    //  Viktorina
    // ---------------------------------------------------------------------

    function startQuiz(category, customList, customLabel) {
        var all = (window.BQ_QUESTIONS || []).slice();
        var list;
        var label;
        if (customList && customList.length) {
            list = customList.slice();
            label = customLabel || category || 'Aralash test';
        } else if (category) {
            list = shuffle(all.filter(function (q) { return q.c === category; }));
            label = category;
        } else {
            list = shuffle(all).slice(0, MIXED_QUESTION_COUNT);
            label = 'Aralash test';
        }
        if (!list.length) {
            toast('Savollar topilmadi');
            return;
        }
        stopTimer();
        state.quiz = {
            questions: list,
            index: 0,
            score: 0,
            correct: 0,
            streak: 0,
            maxStreak: 0,
            wrongItems: [],
            category: label,
            answered: false,
            paused: false,
            remainingMs: QUESTION_TIME_MS,
            deadline: 0
        };
        state.natijaAnimate = false;
        showScreen('quiz');
        var scroll = $('quizScroll');
        if (scroll) scroll.scrollTop = 0;
        renderQuestion();
    }

    function currentQuestion() {
        var g = state.quiz;
        if (!g || g.index < 0 || g.index >= g.questions.length) return null;
        return g.questions[g.index];
    }

    function paintTimer(remainingMs) {
        var fill = $('quizTimerFill');
        var badge = $('quizTimerBadge');
        var label = $('quizTimer');
        var display = Math.max(0, Math.min(15, Math.ceil(remainingMs / 1000)));
        if (label) label.textContent = display + 's';
        var pct = Math.max(0, Math.min(100, remainingMs / QUESTION_TIME_MS * 100));
        if (fill) fill.style.width = pct + '%';
        var danger = remainingMs <= 5000;
        if (fill) fill.classList.toggle('danger', danger);
        if (badge) badge.classList.toggle('danger', danger);
    }

    function stopTimer() {
        if (state.quiz && state.quiz._raf) {
            cancelAnimationFrame(state.quiz._raf);
            state.quiz._raf = 0;
        }
    }

    function startTimer(remainingMs) {
        stopTimer();
        var g = state.quiz;
        if (!g) return;
        var rem = (typeof remainingMs === 'number') ? Math.max(0, remainingMs) : QUESTION_TIME_MS;
        g.remainingMs = rem;
        g.deadline = performance.now() + rem;
        g.paused = false;
        paintTimer(rem);
        if (rem <= 0) {
            handleTimeout();
            return;
        }
        function frame(now) {
            var g2 = state.quiz;
            if (!g2 || g2 !== g || g2.answered) return;
            if (g2.paused) return;
            var left = Math.max(0, g2.deadline - now);
            g2.remainingMs = left;
            paintTimer(left);
            if (left <= 0) {
                handleTimeout();
                return;
            }
            g2._raf = requestAnimationFrame(frame);
        }
        g._raf = requestAnimationFrame(frame);
    }

    function pauseQuizTimer() {
        var g = state.quiz;
        if (!g || g.answered || g.paused) return;
        g.remainingMs = Math.max(0, g.deadline - performance.now());
        g.paused = true;
        stopTimer();
    }

    function resumeQuizTimer() {
        var g = state.quiz;
        if (!g || g.answered || !g.paused) return;
        if (state.modalOpen) return;
        if (g.remainingMs <= 0) {
            g.paused = false;
            handleTimeout();
        } else {
            startTimer(g.remainingMs);
        }
    }

    function updateQuizHud() {
        var g = state.quiz;
        if (!g) return;
        if ($('quizCounter')) $('quizCounter').textContent = (g.index + 1) + ' / ' + g.questions.length;
        if ($('quizScore')) $('quizScore').textContent = String(g.score);
        if ($('quizStreak')) {
            $('quizStreak').textContent = String(g.streak);
            $('quizStreak').style.color = g.streak > 0 ? 'var(--warning)' : '';
        }
    }

    function setQuizProgress(percent) {
        var bar = $('quizProgress');
        if (bar) bar.style.width = Math.max(0, Math.min(100, percent)) + '%';
    }

    function renderQuestion() {
        var g = state.quiz;
        var q = currentQuestion();
        if (!g || !q) return;
        g.answered = false;
        g.paused = false;
        g.remainingMs = QUESTION_TIME_MS;

        if ($('quizTitle')) $('quizTitle').textContent = g.category;
        if ($('quizSub')) $('quizSub').textContent = '15 soniya  •  har savol';
        var icon = categoryIcon(q.c);
        var badgeIcon = $('quizBadgeIcon');
        if (badgeIcon) badgeIcon.setAttribute('href', '#i-' + icon);
        if ($('quizBadgeText')) $('quizBadgeText').textContent = q.c + '  •  ' + q.t + '  •  ' + q.d;
        if ($('quizQuestion')) $('quizQuestion').textContent = q.q;

        var options = $('quizOptions');
        if (options) {
            options.innerHTML = q.o.map(function (text, i) {
                return '<button class="option" type="button" data-opt="' + i + '">' +
                    '<span class="option-letter">' + OPTION_LETTERS[i] + '</span>' +
                    '<span class="option-text">' + esc(text) + '</span>' +
                    '<svg class="ic option-mark mark-correct" aria-hidden="true"><use href="#i-ic_check"/></svg>' +
                    '<svg class="ic option-mark mark-wrong" aria-hidden="true"><use href="#i-ic_close"/></svg>' +
                    '</button>';
            }).join('');
        }

        var explanation = $('quizExplanation');
        if (explanation) explanation.hidden = true;
        var fbTitle = $('feedbackTitle');
        if (fbTitle) fbTitle.style.color = '';
        var points = $('pointsEarned');
        if (points) points.style.color = '';

        paintTimer(QUESTION_TIME_MS);
        updateQuizHud();
        setQuizProgress(g.index / g.questions.length * 100);

        var scroll = $('quizScroll');
        if (scroll) scroll.scrollTop = 0;

        if (!reducedMotion()) {
            var card = $('quizCard');
            if (card && card.animate) {
                card.animate(
                    [{ opacity: 0, transform: 'translateY(12px)' }, { opacity: 1, transform: 'translateY(0)' }],
                    { duration: 240, easing: 'cubic-bezier(.2,.8,.2,1)' }
                );
            }
        }
        startTimer(QUESTION_TIME_MS);
    }

    function revealAnswer(selectedIndex, correctIndex, isCorrect, timedOut, gained) {
        var g = state.quiz;
        var q = currentQuestion();
        if (!g || !q) return;
        var options = $('quizOptions');
        if (options) {
            var buttons = options.querySelectorAll('.option');
            for (var i = 0; i < buttons.length; i++) {
                buttons[i].disabled = true;
                if (i === correctIndex) buttons[i].classList.add('correct');
                else if (i === selectedIndex) buttons[i].classList.add('wrong');
                else buttons[i].classList.add('muted');
            }
        }

        if (!isCorrect) {
            g.wrongItems.push({
                question: q.q,
                topic: q.c + '  •  ' + q.t,
                yourLetter: selectedIndex >= 0 ? OPTION_LETTERS[selectedIndex] : '',
                yourText: selectedIndex >= 0 ? q.o[selectedIndex] : '',
                correctLetter: OPTION_LETTERS[correctIndex],
                correctText: q.o[correctIndex],
                explanation: q.e
            });
        }

        var icon = $('feedbackIcon');
        var use = $('feedbackIconUse');
        var title = $('feedbackTitle');
        var points = $('pointsEarned');
        var accent;
        if (timedOut) {
            if (use) use.setAttribute('href', '#i-ic_hourglass');
            if (title) title.textContent = 'Vaqt tugadi!';
            if (points) points.textContent = '+0 ball';
            accent = 'var(--warning)';
            if (icon) { icon.classList.remove('ok', 'bad'); icon.classList.add('warn'); }
        } else if (isCorrect) {
            if (use) use.setAttribute('href', '#i-ic_check');
            if (title) title.textContent = 'To‘g‘ri javob!';
            if (points) points.textContent = '+' + gained + ' ball';
            accent = 'var(--correct)';
            if (icon) { icon.classList.remove('bad', 'warn'); icon.classList.add('ok'); }
        } else {
            if (use) use.setAttribute('href', '#i-ic_close');
            if (title) title.textContent = 'Noto‘g‘ri javob';
            if (points) points.textContent = '+0 ball';
            accent = 'var(--wrong)';
            if (icon) { icon.classList.remove('ok', 'warn'); icon.classList.add('bad'); }
        }
        if (title) title.style.color = accent;
        if (points) points.style.color = accent;

        var hint = $('correctAnswerHint');
        if (hint) {
            if (isCorrect) {
                hint.hidden = true;
            } else {
                hint.hidden = false;
                hint.textContent = 'To‘g‘ri javob: ' + OPTION_LETTERS[correctIndex];
            }
        }

        var explain = $('explainText');
        if (explain) explain.textContent = q.e;

        var isLast = g.index >= g.questions.length - 1;
        var nextLabel = $('btnQuizNextLabel');
        if (nextLabel) nextLabel.textContent = isLast ? 'Natijani ko‘rish' : 'Keyingi savol';

        var panel = $('quizExplanation');
        if (panel) {
            panel.hidden = false;
            if (!reducedMotion()) {
                panel.style.animation = 'none';
                void panel.offsetWidth;
                panel.style.animation = '';
            }
        }

        updateQuizHud();
        setQuizProgress((g.index + 1) / g.questions.length * 100);

        setTimeout(function () {
            if (state.screen !== 'quiz' || state.quiz !== g) return;
            var scroller = $('quizScroll');
            var target = $('quizExplanation');
            if (!scroller || !target || target.hidden) return;
            var sr = scroller.getBoundingClientRect();
            var tr = target.getBoundingClientRect();
            var top = scroller.scrollTop + (tr.top - sr.top) - 12;
            try {
                scroller.scrollTo({ top: Math.max(0, top), behavior: 'smooth' });
            } catch (e) {
                scroller.scrollTop = Math.max(0, top);
            }
        }, 220);
    }

    function answerQuestion(selectedIndex) {
        var g = state.quiz;
        if (!g || g.answered) return;
        var q = currentQuestion();
        if (!q) return;
        g.answered = true;
        var timeAtAnswer = Math.max(0, Math.min(QUESTION_TIME_MS, g.remainingMs));
        stopTimer();
        var isCorrect = selectedIndex === q.a;
        var gained = 0;
        if (isCorrect) {
            var secondsLeft = Math.max(0, Math.min(15, Math.floor(timeAtAnswer / 1000)));
            gained = BASE_POINTS + secondsLeft * TIME_BONUS_PER_SECOND;
            g.score += gained;
            g.correct++;
            g.streak++;
            g.maxStreak = Math.max(g.maxStreak, g.streak);
            buzz(16);
        } else {
            g.streak = 0;
            buzz(24);
        }
        revealAnswer(selectedIndex, q.a, isCorrect, false, gained);
    }

    function handleTimeout() {
        var g = state.quiz;
        if (!g || g.answered) return;
        var q = currentQuestion();
        if (!q) return;
        g.answered = true;
        g.remainingMs = 0;
        g.streak = 0;
        paintTimer(0);
        updateQuizHud();
        revealAnswer(-1, q.a, false, true, 0);
    }

    function nextQuestion() {
        var g = state.quiz;
        if (!g || !g.answered) return;
        if (g.index >= g.questions.length - 1) {
            finishQuiz();
            return;
        }
        g.index++;
        renderQuestion();
    }

    function finishQuiz() {
        var g = state.quiz;
        if (!g) return;
        stopTimer();
        var total = g.questions.length;
        var percent = Math.round(g.correct * 100 / total);
        var prevBest = state.stats.bestPercent;
        var prevBestScore = state.stats.bestScore;
        var firstRecord = prevBest < 0;
        var newRecord = percent > prevBest || (percent === prevBest && g.score > prevBestScore);
        if (newRecord) {
            state.stats.bestPercent = percent;
            state.stats.bestScore = g.score;
        }
        state.stats.attempts += 1;
        state.stats.totalCorrect += g.correct;
        state.stats.sumPercent += percent;

        var attempt = {
            category: g.category,
            total: total,
            correct: g.correct,
            wrong: total - g.correct,
            score: g.score,
            percent: percent,
            maxStreak: g.maxStreak,
            time: Date.now(),
            newRecord: newRecord,
            firstRecord: firstRecord,
            bestPercent: state.stats.bestPercent,
            bestScore: state.stats.bestScore,
            wrongItems: g.wrongItems.slice()
        };
        state.lastAttempt = attempt;
        state.history.unshift({
            category: attempt.category,
            total: attempt.total,
            correct: attempt.correct,
            wrong: attempt.wrong,
            score: attempt.score,
            percent: attempt.percent,
            maxStreak: attempt.maxStreak,
            time: attempt.time,
            newRecord: attempt.newRecord,
            firstRecord: attempt.firstRecord,
            bestPercent: attempt.bestPercent,
            bestScore: attempt.bestScore
        });
        if (state.history.length > HISTORY_LIMIT) state.history.length = HISTORY_LIMIT;

        store.setJSON(KEYS.stats, state.stats);
        store.setJSON(KEYS.history, state.history);
        store.setJSON(KEYS.last, state.lastAttempt);

        state.quiz = null;
        state.natijaAnimate = true;
        showScreen('main');
        setTab(2, { instant: true });
        refreshProfile();
    }

    function requestExitQuiz() {
        if (!state.quiz) return;
        openModal({
            title: 'Viktorinadan chiqish?',
            message: 'Javoblaringiz saqlanmaydi. Rostdan ham chiqishni xohlaysizmi?',
            confirmLabel: 'Chiqish',
            cancelLabel: 'Davom etish',
            danger: true,
            onOpen: pauseQuizTimer,
            onClose: function (confirmed) {
                if (!confirmed) resumeQuizTimer();
            },
            onConfirm: function () {
                stopTimer();
                state.quiz = null;
                showScreen('main');
                setTab(state.tab, { instant: true });
            }
        });
    }

    function initQuiz() {
        var options = $('quizOptions');
        if (options) {
            options.addEventListener('click', function (e) {
                var btn = e.target && e.target.closest ? e.target.closest('.option') : null;
                if (!btn || btn.disabled) return;
                var idx = parseInt(btn.getAttribute('data-opt'), 10);
                if (isFinite(idx)) answerQuestion(idx);
            });
        }
        var next = $('btnQuizNext');
        if (next) next.addEventListener('click', nextQuestion);
        var close = $('quizClose');
        if (close) close.addEventListener('click', requestExitQuiz);
    }

    // ---------------------------------------------------------------------
    //  NATIJA
    // ---------------------------------------------------------------------

    function rankIndexFor(percent) {
        if (percent >= 90) return 3;
        if (percent >= 75) return 2;
        if (percent >= 50) return 1;
        return 0;
    }

    function animateResultRing(percent, animate) {
        var ring = $('ringFg');
        var value = $('ringValue');
        if (!ring || !value) return;
        var circumference = 414.69;
        var targetOffset = circumference * (1 - percent / 100);
        ring.style.strokeDashoffset = String(circumference);
        if (!animate || reducedMotion()) {
            ring.style.strokeDashoffset = String(targetOffset);
            value.textContent = percent + '%';
            return;
        }
        requestAnimationFrame(function () {
            requestAnimationFrame(function () {
                ring.style.strokeDashoffset = String(targetOffset);
            });
        });
        var started = performance.now();
        function tick(now) {
            var t = Math.min(1, (now - started) / 900);
            var eased = 1 - Math.pow(1 - t, 3);
            value.textContent = Math.round(percent * eased) + '%';
            if (t < 1) requestAnimationFrame(tick);
        }
        requestAnimationFrame(tick);
    }

    function resultHeroHtml(a) {
        var rank = rankIndexFor(a.percent);
        var rankData = RANKS[rank];
        var wrongItems = a.wrongItems || [];
        var rankPills = RANKS.map(function (r, i) {
            return '<span class="rank-pill' + (i === rank ? ' active' : '') + '">' + esc(r.name) + '</span>';
        }).join('');
        var recordMessage;
        if (a.newRecord) {
            recordMessage = a.firstRecord
                ? 'Birinchi natijangiz rekord sifatida saqlandi!'
                : 'Yangi shaxsiy rekord o‘rnatildi!';
        } else {
            recordMessage = 'Eng yaxshi natija: ' + a.bestPercent + '%  •  ' + a.bestScore + ' ball';
        }
        var retryDisabled = wrongItems.length ? '' : ' disabled aria-disabled="true"';
        return '<div class="result-hero" style="--rank-color:' + rankData.color + '">' +
            '<div class="result-top">' +
            '<span class="result-date">' + esc(fmtDate(a.time)) + '</span>' +
            (a.newRecord ? '<span class="record-pill">YANGI REKORD</span>' :
                '<span class="record-pill plain">SHAXSIY NATIJA</span>') +
            '</div>' +
            '<div class="ring-wrap">' +
            '<svg class="ring-svg" viewBox="0 0 168 168" aria-hidden="true">' +
            '<circle class="ring-bg" cx="84" cy="84" r="66"/>' +
            '<circle class="ring-fg" id="ringFg" cx="84" cy="84" r="66"/>' +
            '</svg>' +
            '<div class="ring-center"><span class="ring-value" id="ringValue">0%</span>' +
            '<span class="ring-label">aniqlik</span></div>' +
            '</div>' +
            '<div class="rank-box">' +
            '<span class="rank-kicker">SIZNING DARAJANGIZ</span>' +
            '<h2 class="rank-title">' + esc(rankData.name) + '</h2>' +
            '<p class="rank-desc">' + esc(rankData.desc) + '</p>' +
            '<div class="rank-pills">' + rankPills + '</div>' +
            '</div>' +
            '<p class="result-summary">' + a.total + ' ta savoldan ' + a.correct + ' tasiga to‘g‘ri javob berdingiz.</p>' +
            '<div class="result-stats">' +
            '<div class="stat-tile"><span>YAKUNIY BALL</span><strong>' + a.score + '</strong><small>bonuslar bilan</small></div>' +
            '<div class="stat-tile"><span>TO‘G‘RI JAVOB</span><strong>' + a.correct + ' ta</strong><small>to‘g‘ri javob</small></div>' +
            '<div class="stat-tile"><span>XATO JAVOB</span><strong>' + a.wrong + ' ta</strong><small>xato / javobsiz</small></div>' +
            '<div class="stat-tile"><span>MAKSIMAL SERIYA</span><strong>' + a.maxStreak + ' ta</strong><small>ketma-ket to‘g‘ri</small></div>' +
            '</div>' +
            '<div class="record-card">' +
            '<svg class="ic ic-20" aria-hidden="true"><use href="#i-ic_trophy"/></svg>' +
            '<div class="record-text"><strong>SHAXSIY REKORD</strong><span>' + esc(recordMessage) + '</span></div>' +
            '<span class="record-value">' + (a.bestPercent >= 0 ? a.bestPercent + '%' : '—') + '</span>' +
            '</div>' +
            '<div class="result-actions-col">' +
            '<button class="btn btn-secondary" type="button" data-action="review">' +
            '<svg class="ic ic-18" aria-hidden="true"><use href="#i-ic_eye"/></svg> Xatolarni ko‘rish</button>' +
            '<button class="btn btn-primary" type="button" data-action="retry-wrong"' + retryDisabled + '>' +
            '<svg class="ic ic-18" aria-hidden="true"><use href="#i-ic_refresh"/></svg> Xatolarni qayta ishlash</button>' +
            '<button class="btn btn-secondary" type="button" data-action="restart">' +
            '<svg class="ic ic-18" aria-hidden="true"><use href="#i-ic_play"/></svg> ' +
            (isMixedLabel(a.category) ? 'Yana aralash test' : 'Yana bir bor urinish') + '</button>' +
            '</div>' +
            '</div>' +
            '<div class="section-row" id="reviewSection">' +
            '<h2 class="section-title">Xatolar tahlili</h2>' +
            '<span class="pill pill-soft">' + wrongItems.length + ' ta xato</span>' +
            '</div>' +
            (wrongItems.length ? '<div class="review-list">' + wrongItems.map(function (w, i) {
                var your = w.yourLetter
                    ? 'Sizning javobingiz: ' + w.yourLetter + ' — ' + w.yourText
                    : 'Sizning javobingiz: javob berilmadi (vaqt tugadi)';
                return '<article class="review-card">' +
                    '<span class="review-index">' + (i + 1) + '-SAVOL  •  ' + esc(w.topic) + '</span>' +
                    '<p class="review-q">' + esc(w.question) + '</p>' +
                    '<div class="review-line bad"><svg class="ic ic-16" aria-hidden="true"><use href="#i-ic_close"/></svg>' +
                    '<span>' + esc(your) + '</span></div>' +
                    '<div class="review-line ok"><svg class="ic ic-16" aria-hidden="true"><use href="#i-ic_check"/></svg>' +
                    '<span>To‘g‘ri javob: ' + esc(w.correctLetter) + ' — ' + esc(w.correctText) + '</span></div>' +
                    '<p class="review-explain">' + esc(w.explanation) + '</p>' +
                    '</article>';
            }).join('') + '</div>' : '<div class="card review-ok"><strong>Xatolar yo‘q</strong><p>Barcha savollarga to‘g‘ri javob berdingiz. Ajoyib natija!</p></div>');
    }

    function historyHtml() {
        if (!state.history.length) return '';
        return '<div class="section-row"><h2 class="section-title">Urinishlar tarixi</h2>' +
            '<span class="pill pill-soft">' + state.history.length + ' ta urinish</span></div>' +
            '<div class="history-list">' + state.history.map(function (a) {
                return '<div class="history-row">' +
                    '<div class="history-main">' +
                    '<span class="history-title">' + esc(a.category) + '  •  ' + a.correct + '/' + a.total + '</span>' +
                    '<span class="history-meta">' + esc(fmtDate(a.time)) + '  •  ' + a.score + ' ball  •  ' + a.maxStreak + ' seriya</span>' +
                    '</div>' +
                    '<span class="history-percent">' + a.percent + '%</span>' +
                    '</div>';
            }).join('') + '</div>';
    }

    function renderNatija() {
        var body = $('natijaBody');
        if (!body) return;
        var a = state.lastAttempt;
        if (!a) {
            body.innerHTML = '<div class="empty-card">' +
                '<span class="empty-icon"><svg class="ic" aria-hidden="true"><use href="#i-ic_trophy"/></svg></span>' +
                '<h2>Hali natija yo‘q</h2>' +
                '<p>Birinchi testingizni topshiring — natijangiz, darajangiz va xatolar tahlili shu yerda paydo bo‘ladi.</p>' +
                '<button class="btn btn-primary" type="button" data-action="start-empty">' +
                '<svg class="ic ic-18" aria-hidden="true"><use href="#i-ic_play"/></svg> Testni boshlash</button>' +
                '</div>';
            return;
        }
        var animate = state.natijaAnimate;
        state.natijaAnimate = false;
        body.innerHTML = resultHeroHtml(a) + historyHtml();
        animateResultRing(a.percent, animate);
    }

    function retryWrong() {
        var a = state.lastAttempt;
        if (!a || !a.wrongItems || !a.wrongItems.length) {
            toast('Xatolar yo‘q — barcha savollarga to‘g‘ri javob berdingiz!');
            return;
        }
        var byText = {};
        (window.BQ_QUESTIONS || []).forEach(function (q) { byText[q.q] = q; });
        var list = [];
        var seen = {};
        a.wrongItems.forEach(function (w) {
            var q = byText[w.question];
            if (q && !seen[q.q]) {
                seen[q.q] = true;
                list.push(q);
            }
        });
        if (!list.length) {
            toast('Savollarni tiklab bo‘lmadi');
            return;
        }
        startQuiz(null, list, a.category);
    }

    function restartLastCategory() {
        var a = state.lastAttempt;
        if (!a) return;
        if (isMixedLabel(a.category)) {
            startQuiz(null);
            return;
        }
        var exists = (window.BQ_QUESTIONS || []).some(function (q) { return q.c === a.category; });
        if (exists) startQuiz(a.category);
        else startQuiz(null);
    }

    function initNatija() {
        var body = $('natijaBody');
        if (!body) return;
        body.addEventListener('click', function (e) {
            var btn = e.target && e.target.closest ? e.target.closest('[data-action]') : null;
            if (!btn || btn.disabled) return;
            var action = btn.getAttribute('data-action');
            if (action === 'start-empty') {
                setTab(1);
            } else if (action === 'review') {
                var a = state.lastAttempt;
                if (!a || !a.wrongItems || !a.wrongItems.length) {
                    toast('Xatolar yo‘q — barcha savollarga to‘g‘ri javob berdingiz!');
                    return;
                }
                var section = $('reviewSection');
                if (section) {
                    var content = $('tabContent');
                    if (content) {
                        var cr = content.getBoundingClientRect();
                        var sr = section.getBoundingClientRect();
                        content.scrollTo({ top: content.scrollTop + (sr.top - cr.top) - 10, behavior: 'smooth' });
                    }
                }
            } else if (action === 'retry-wrong') {
                retryWrong();
            } else if (action === 'restart') {
                restartLastCategory();
            }
        });
    }

    // ---------------------------------------------------------------------
    //  PROFIL
    // ---------------------------------------------------------------------

    function refreshAvatars() {
        var initial = (state.profile.first || '').trim().charAt(0).toUpperCase() || 'F';
        var photo = state.photo || '';

        function setAvatar(span, img) {
            if (span) {
                span.textContent = initial;
                span.hidden = !!photo;
            }
            if (img) {
                if (photo) {
                    img.src = photo;
                    img.hidden = false;
                } else {
                    img.removeAttribute('src');
                    img.hidden = true;
                }
            }
        }

        setAvatar($('profileInitial'), $('profileAvatarImg'));
        setAvatar($('formInitial'), $('formAvatarImg'));
        var onbSpan = document.querySelector('#onbAvatar > span');
        setAvatar(onbSpan, $('onbAvatarImg'));

        var pickLabel = $('btnPhotoPickLabel');
        if (pickLabel) pickLabel.textContent = photo ? 'Rasmni almashtirish' : 'Rasm tanlash';
        var onbPickLabel = $('onbPhotoPickLabel');
        if (onbPickLabel) onbPickLabel.textContent = photo ? 'Profil rasmini almashtirish' : 'Profil rasmini tanlash';
        var remove = $('btnPhotoRemove');
        if (remove) remove.hidden = !photo;
        var onbRemove = $('onbPhotoRemove');
        if (onbRemove) onbRemove.hidden = !photo;
    }

    function refreshProfile() {
        var p = state.profile;
        var full = ((p.first || '') + ' ' + (p.last || '')).trim();
        if ($('profileName')) $('profileName').textContent = full || 'Foydalanuvchi';
        if ($('profileAge')) $('profileAge').textContent = p.age ? p.age + ' yosh' : 'Yosh ko‘rsatilmagan';

        if ($('statAttempts')) $('statAttempts').textContent = String(state.stats.attempts);
        if ($('statBest')) $('statBest').textContent = state.stats.bestPercent >= 0 ? state.stats.bestPercent + '%' : '—';
        if ($('statCorrect')) $('statCorrect').textContent = String(state.stats.totalCorrect);
        if ($('statAverage')) {
            $('statAverage').textContent = state.stats.attempts > 0
                ? Math.round(state.stats.sumPercent / state.stats.attempts) + '%'
                : '—';
        }

        if ($('inpFirst')) $('inpFirst').value = p.first || '';
        if ($('inpLast')) $('inpLast').value = p.last || '';
        if ($('inpAge')) $('inpAge').value = p.age ? String(p.age) : '';
        var err = $('profileError');
        if (err) { err.hidden = true; err.textContent = ''; }
        ['inpFirst', 'inpLast', 'inpAge'].forEach(function (id) {
            if ($(id)) {
                $(id).classList.remove('invalid');
                $(id).setAttribute('aria-invalid', 'false');
            }
        });

        refreshAvatars();
        updateThemeLabels();
        updateGreeting();
    }

    function saveProfile() {
        var first = validateName($('inpFirst') ? $('inpFirst').value : '', 'Ism');
        var last = validateName($('inpLast') ? $('inpLast').value : '', 'Familiya');
        var age = validateAge($('inpAge') ? $('inpAge').value : '');
        markField('inpFirst', !first.ok);
        markField('inpLast', !last.ok);
        markField('inpAge', !age.ok);
        var err = $('profileError');
        if (!first.ok || !last.ok || !age.ok) {
            if (err) {
                err.textContent = !first.ok ? first.message : (!last.ok ? last.message : age.message);
                err.hidden = false;
            }
            var focusId = !first.ok ? 'inpFirst' : (!last.ok ? 'inpLast' : 'inpAge');
            if ($(focusId)) {
                try { $(focusId).focus({ preventScroll: true }); } catch (e) { $(focusId).focus(); }
            }
            return;
        }
        state.profile = { first: first.value, last: last.value, age: age.value };
        store.setJSON(KEYS.profile, state.profile);
        if (err) { err.hidden = true; err.textContent = ''; }
        refreshProfile();
        toast('Ma’lumotlar saqlandi');
    }

    function handlePhotoFile(file, done) {
        if (!file || !/^image\//.test(file.type)) {
            toast('Rasmni yuklab bo‘lmadi. Boshqa rasm tanlab ko‘ring.');
            return;
        }
        if (file.size > 12 * 1024 * 1024) {
            toast('Rasm juda katta. 12 MB dan kichik rasm tanlang.');
            return;
        }
        var reader = new FileReader();
        reader.onerror = function () {
            toast('Rasmni yuklab bo‘lmadi. Boshqa rasm tanlab ko‘ring.');
        };
        reader.onload = function () {
            var img = new Image();
            img.onerror = function () {
                toast('Rasmni yuklab bo‘lmadi. Boshqa rasm tanlab ko‘ring.');
            };
            img.onload = function () {
                try {
                    var max = 360;
                    var scale = Math.min(1, max / Math.max(img.width || max, img.height || max));
                    var w = Math.max(1, Math.round((img.width || max) * scale));
                    var h = Math.max(1, Math.round((img.height || max) * scale));
                    var canvas = document.createElement('canvas');
                    canvas.width = w;
                    canvas.height = h;
                    var ctx = canvas.getContext('2d');
                    ctx.drawImage(img, 0, 0, w, h);
                    var data = canvas.toDataURL('image/jpeg', 0.82);
                    if (!store.set(KEYS.photo, data)) {
                        toast('Xotirada joy yetarli emas');
                        return;
                    }
                    state.photo = data;
                    refreshAvatars();
                    toast('Profil rasmi yangilandi');
                    if (typeof done === 'function') done();
                } catch (e) {
                    toast('Rasmni yuklab bo‘lmadi. Boshqa rasm tanlab ko‘ring.');
                }
            };
            img.src = reader.result;
        };
        reader.readAsDataURL(file);
    }

    function removePhoto() {
        state.photo = '';
        store.remove(KEYS.photo);
        refreshAvatars();
        toast('Profil rasmi o‘chirildi');
    }

    function confirmReset() {
        openModal({
            title: 'Natijalarni tozalash',
            message: 'Barcha natijalar, urinishlar tarixi va xatolar tahlili o‘chiriladi. Davom etasizmi?',
            confirmLabel: 'Tozalash',
            cancelLabel: 'Bekor qilish',
            danger: true,
            onConfirm: function () {
                state.stats = { attempts: 0, totalCorrect: 0, sumPercent: 0, bestPercent: -1, bestScore: 0 };
                state.history = [];
                state.lastAttempt = null;
                store.remove(KEYS.stats);
                store.remove(KEYS.history);
                store.remove(KEYS.last);
                refreshProfile();
                renderNatija();
                toast('Barcha natijalar tozalandi');
            }
        });
    }

    function installApp() {
        var ev = state.deferredInstall;
        if (ev && typeof ev.prompt === 'function') {
            state.deferredInstall = null;
            try {
                ev.prompt();
                ev.userChoice.then(function (choice) {
                    if (choice && choice.outcome === 'accepted') toast('Ilova o‘rnatilmoqda…');
                }).catch(function () { /* muhim emas */ });
            } catch (e) {
                toast('Ilovani o‘rnatib bo‘lmadi');
            }
            return;
        }
        if (isStandalone()) {
            toast('Ilova allaqachon o‘rnatilgan');
            return;
        }
        openModal({
            title: 'Ilovani o‘rnatish',
            message: 'Brauzer menyusidan «Ilovani o‘rnatish» yoki «Bosh ekranga qo‘shish» bandini tanlang. Chrome va Edge manzil satridagi o‘rnatish belgisidan ham foydalanish mumkin. iPhone’da Safari’dagi «Ulashish» → «Bosh ekranga qo‘shish».',
            confirmLabel: 'Tushunarli',
            hideCancel: true
        });
    }

    function initProfile() {
        var save = $('btnProfileSave');
        if (save) save.addEventListener('click', saveProfile);

        ['inpFirst', 'inpLast', 'inpAge'].forEach(function (id) {
            var el = $(id);
            if (!el) return;
            el.addEventListener('input', function () {
                el.classList.remove('invalid');
                el.setAttribute('aria-invalid', 'false');
                var err = $('profileError');
                if (err) err.hidden = true;
            });
        });

        var pick = $('btnPhotoPick');
        var input = $('profilePhotoInput');
        if (pick && input) {
            pick.addEventListener('click', function () { input.click(); });
            input.addEventListener('change', function () {
                var file = input.files && input.files[0];
                input.value = '';
                if (file) handlePhotoFile(file);
            });
        }
        var remove = $('btnPhotoRemove');
        if (remove) remove.addEventListener('click', removePhoto);

        var themeRow = $('rowTheme');
        if (themeRow) themeRow.addEventListener('click', function (e) { toggleTheme(themeRow, e); });
        var deviceRow = $('rowDeviceInfo');
        if (deviceRow) deviceRow.addEventListener('click', function () { openDeviceSheet(deviceRow); });
        var installRow = $('rowInstall');
        if (installRow) installRow.addEventListener('click', installApp);
        var resetRow = $('rowReset');
        if (resetRow) resetRow.addEventListener('click', confirmReset);

        var onbPick = $('onbPhotoPick');
        var onbInput = $('onbPhotoInput');
        if (onbPick && onbInput) {
            onbPick.addEventListener('click', function () { onbInput.click(); });
            onbInput.addEventListener('change', function () {
                var file = onbInput.files && onbInput.files[0];
                onbInput.value = '';
                if (file) handlePhotoFile(file);
            });
        }
        var onbRemove = $('onbPhotoRemove');
        if (onbRemove) onbRemove.addEventListener('click', removePhoto);
    }

    // ---------------------------------------------------------------------
    //  Onboarding hodisalari
    // ---------------------------------------------------------------------

    function initOnboarding() {
        var next = $('onbNext');
        if (next) next.addEventListener('click', function () {
            if (state.onbStep >= ONB_STEPS.length - 1) openOnbDetails();
            else showOnbStep(state.onbStep + 1);
        });
        var back = $('onbDetailsBack');
        if (back) back.addEventListener('click', closeOnbDetails);
        var back2 = $('onbDetailsBack2');
        if (back2) back2.addEventListener('click', closeOnbDetails);
        var save = $('onbDetailsSave');
        if (save) save.addEventListener('click', saveOnbDetails);
        var skip = $('onbDetailsSkip');
        if (skip) skip.addEventListener('click', function () {
            completeOnboarding();
            toast('Ma’lumotlarni keyinroq PROFIL bo‘limida to‘ldirishingiz mumkin');
        });

        ['onbFirst', 'onbLast', 'onbAge'].forEach(function (id) {
            var el = $(id);
            if (!el) return;
            el.addEventListener('input', function () {
                el.classList.remove('invalid');
                el.setAttribute('aria-invalid', 'false');
                var err = $('onbDetailsError');
                if (err) err.hidden = true;
            });
            el.addEventListener('keydown', function (e) {
                if (e.key === 'Enter') {
                    e.preventDefault();
                    saveOnbDetails();
                }
            });
        });

        // Chapga/o‘ngga surish
        var screen = $('screen-onboarding');
        if (screen) {
            var startX = 0;
            var startY = 0;
            var tracking = false;
            screen.addEventListener('touchstart', function (e) {
                if ($('onbDetails') && !$('onbDetails').hidden) { tracking = false; return; }
                if (!e.touches || e.touches.length !== 1) return;
                tracking = true;
                startX = e.touches[0].clientX;
                startY = e.touches[0].clientY;
            }, { passive: true });
            screen.addEventListener('touchend', function (e) {
                if (!tracking) return;
                tracking = false;
                if (!e.changedTouches || !e.changedTouches.length) return;
                var dx = e.changedTouches[0].clientX - startX;
                var dy = e.changedTouches[0].clientY - startY;
                if (Math.abs(dx) < 52 || Math.abs(dx) < Math.abs(dy) * 1.25) return;
                if (dx < 0) {
                    if (state.onbStep < ONB_STEPS.length - 1) showOnbStep(state.onbStep + 1);
                    else openOnbDetails();
                } else if (state.onbStep > 0) {
                    showOnbStep(state.onbStep - 1);
                }
            }, { passive: true });
        }
    }

    // ---------------------------------------------------------------------
    //  Qurilma ma’lumotlari sheet
    // ---------------------------------------------------------------------

    function renderSheet() {
        var body = $('sheetBody');
        if (!body) return;
        var d = state.device;
        if (!d) {
            body.innerHTML = '<div class="sheet-loading"><span class="spinner"></span>' +
                '<span>Qurilma ma’lumotlari aniqlanmoqda…</span></div>';
            return;
        }
        var total = 0;
        var groupsHtml = (d.groups || []).map(function (g) {
            total += (g.items || []).length;
            var rows = (g.items || []).map(function (it) {
                return '<div class="detail-row' + (it.missing ? ' missing' : '') + '">' +
                    '<span class="k">' + esc(it.k) + '</span>' +
                    '<span class="v">' + esc(it.v) + '</span></div>';
            }).join('');
            return '<section class="detail-group">' +
                '<div class="detail-group-head">' +
                '<svg class="ic" aria-hidden="true"><use href="#i-' + esc(g.icon) + '"/></svg>' +
                '<strong>' + esc(g.title) + '</strong>' +
                '<span class="count">' + (g.items || []).length + '</span>' +
                '</div>' + rows + '</section>';
        }).join('');
        body.innerHTML = '<p class="sheet-note"><svg class="ic ic-16" aria-hidden="true"><use href="#i-ic_shield"/></svg>' +
            '<span>Brauzer faqat ruxsat etilgan ma’lumotlarni ko‘rsatadi. Mavjud bo‘lmagan maydonlar «Brauzerda mavjud emas» deb belgilangan. ' +
            'Jami ' + total + ' ta ko‘rsatkich  •  ' + esc(fmtDateTime(d.detectedAt)) + '</span></p>' + groupsHtml;
    }

    function openDeviceSheet(opener) {
        if (state.sheetOpen) return;
        state.sheetOpen = true;
        state.sheetOpener = opener || document.activeElement;
        var sheet = $('sheet-device');
        if (!sheet) return;
        sheet.hidden = false;
        renderSheet();
        var close = $('sheetClose');
        if (close) {
            try { close.focus({ preventScroll: true }); } catch (e) { close.focus(); }
        }
    }

    function closeDeviceSheet() {
        if (!state.sheetOpen) return;
        state.sheetOpen = false;
        var sheet = $('sheet-device');
        if (sheet) sheet.hidden = true;
        var opener = state.sheetOpener;
        state.sheetOpener = null;
        if (opener && typeof opener.focus === 'function' && document.contains(opener)) {
            try { opener.focus({ preventScroll: true }); } catch (e) { /* muhim emas */ }
        }
    }

    function legacyCopy(text) {
        return new Promise(function (resolve, reject) {
            try {
                var area = document.createElement('textarea');
                area.value = text;
                area.setAttribute('readonly', '');
                area.style.cssText = 'position:fixed;left:-9999px;top:0;opacity:0';
                document.body.appendChild(area);
                area.select();
                area.setSelectionRange(0, text.length);
                var ok = document.execCommand('copy');
                document.body.removeChild(area);
                if (ok) resolve();
                else reject(new Error('copy failed'));
            } catch (e) {
                reject(e);
            }
        });
    }

    function copyText(text) {
        if (navigator.clipboard && window.isSecureContext && typeof navigator.clipboard.writeText === 'function') {
            return navigator.clipboard.writeText(text).catch(function () {
                return legacyCopy(text);
            });
        }
        return legacyCopy(text);
    }

    function initSheet() {
        var close = $('sheetClose');
        if (close) close.addEventListener('click', closeDeviceSheet);
        var backdrop = document.querySelector('#sheet-device [data-close-sheet]');
        if (backdrop) backdrop.addEventListener('click', closeDeviceSheet);

        var refresh = $('sheetRefresh');
        if (refresh) refresh.addEventListener('click', function () {
            if (refresh.disabled) return;
            refresh.disabled = true;
            var body = $('sheetBody');
            if (body) body.innerHTML = '<div class="sheet-loading"><span class="spinner"></span><span>Yangilanmoqda…</span></div>';
            refreshDevice(false).then(function () {
                renderSheet();
                refresh.disabled = false;
                toast('Qurilma ma’lumotlari yangilandi');
            });
        });

        var copy = $('sheetCopy');
        if (copy) copy.addEventListener('click', function () {
            if (!state.device) {
                toast('Ma’lumotlar hali tayyor emas');
                return;
            }
            copyText(window.BQDevice.toText(state.device)).then(function () {
                toast('Barcha ma’lumotlar nusxalandi');
            }, function () {
                toast('Nusxalab bo‘lmadi');
            });
        });
    }

    // ---------------------------------------------------------------------
    //  Umumiy hodisalar va ishga tushirish
    // ---------------------------------------------------------------------

    function initGlobal() {
        document.querySelectorAll('[data-theme-toggle]').forEach(function (btn) {
            btn.addEventListener('click', function (e) { toggleTheme(btn, e); });
        });

        document.addEventListener('keydown', function (e) {
            if (e.key !== 'Escape') return;
            if (state.modalOpen) {
                closeModal(false);
                e.preventDefault();
                return;
            }
            if (state.sheetOpen) {
                closeDeviceSheet();
                e.preventDefault();
            }
        });

        var resizeRaf = 0;
        window.addEventListener('resize', function () {
            if (resizeRaf) return;
            resizeRaf = requestAnimationFrame(function () {
                resizeRaf = 0;
                layoutPager();
                positionNavIndicator(state.tab, false);
                scrollToPage(state.pagerIndex, false);
            });
        });

        document.addEventListener('visibilitychange', function () {
            var g = state.quiz;
            if (!g || g.answered || state.screen !== 'quiz') return;
            if (document.hidden) {
                pauseQuizTimer();
            } else if (!state.modalOpen) {
                resumeQuizTimer();
            }
        });

        window.addEventListener('beforeinstallprompt', function (e) {
            e.preventDefault();
            state.deferredInstall = e;
        });

        if ('serviceWorker' in navigator && /^https?:$/.test(location.protocol)) {
            window.addEventListener('load', function () {
                navigator.serviceWorker.register('sw.js').catch(function () { /* oflayn rejim mavjud emas */ });
            });
        }
    }

    function init() {
        buildSplash();
        updateThemeLabels();
        initOnboarding();
        initNav();
        initHome();
        initTests();
        initQuiz();
        initNatija();
        initProfile();
        initSheet();
        initGlobal();
        updateGreeting();
        refreshProfile();
        renderNatija();
        layoutPager();

        if (window.BQDevice && typeof window.BQDevice.detect === 'function') {
            window.BQDevice.detect().then(function (profile) {
                state.device = profile;
                renderHomeCards();
                if (state.sheetOpen) renderSheet();
            }).catch(function () {
                /* qurilma ma’lumotlari mavjud bo‘lmasa ham ilova ishlaydi */
            });
        }

        setTimeout(afterSplash, SPLASH_MS);
    }

    if (document.readyState === 'loading') {
        document.addEventListener('DOMContentLoaded', init);
    } else {
        init();
    }
})();

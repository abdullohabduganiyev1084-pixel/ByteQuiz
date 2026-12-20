/* ByteQuiz Service Worker — PWA uchun oflayn rejim va tezkor yuklash.
   Strategiya: kesh + tarmoq poygasi. Tarmoq 2.2 soniyada javob bersa — yangi
   nusxa (va kesh yangilanadi); aks holda keshdan darhol qaytaramiz. */
var CACHE_NAME = 'bytequiz-v3';
var NETWORK_TIMEOUT_MS = 2200;
var ASSETS = [
    './',
    './index.html',
    './css/style.css',
    './js/icons.js',
    './js/data.js',
    './js/device.js',
    './js/app.js',
    './manifest.webmanifest',
    './icons/favicon.svg',
    './icons/favicon.ico',
    './icons/icon-192.png',
    './icons/icon-512.png',
    './icons/icon-maskable-512.png',
    './icons/apple-touch-icon.png'
];

self.addEventListener('install', function (event) {
    event.waitUntil(
        caches.open(CACHE_NAME)
            .then(function (cache) { return cache.addAll(ASSETS); })
            .then(function () { return self.skipWaiting(); })
    );
});

self.addEventListener('activate', function (event) {
    event.waitUntil(
        caches.keys()
            .then(function (keys) {
                return Promise.all(keys.filter(function (key) {
                    return key !== CACHE_NAME;
                }).map(function (key) {
                    return caches.delete(key);
                }));
            })
            .then(function () { return self.clients.claim(); })
    );
});

function storeResponse(request, response) {
    if (!response || !response.ok || response.type !== 'basic') return;
    var copy = response.clone();
    caches.open(CACHE_NAME).then(function (cache) {
        cache.put(request, copy);
    }).catch(function () { /* muhim emas */ });
}

function offlineFallback(request) {
    if (request.mode === 'navigate') {
        return caches.match('./index.html').then(function (cached) {
            return cached || new Response(
                '<!DOCTYPE html><html lang="uz"><meta charset="utf-8"><title>ByteQuiz</title>' +
                '<body style="font-family:sans-serif;padding:32px;text-align:center">' +
                '<h1>ByteQuiz</h1><p>Internet aloqasi yo‘q va kesh topilmadi. Sahifani onlayn holatda bir marta oching.</p></body></html>',
                { status: 503, headers: { 'Content-Type': 'text/html; charset=utf-8' } }
            );
        });
    }
    return Promise.resolve(new Response('', { status: 504, statusText: 'Oflayn' }));
}

self.addEventListener('fetch', function (event) {
    var request = event.request;
    if (request.method !== 'GET') return;
    var url;
    try { url = new URL(request.url); } catch (e) { return; }
    if (url.origin !== self.location.origin) return;

    event.respondWith(
        caches.match(request, { ignoreSearch: request.mode === 'navigate' }).then(function (cached) {
            var network = fetch(request).then(function (response) {
                storeResponse(request, response);
                return response;
            });

            if (!cached) {
                return network.catch(function () {
                    return offlineFallback(request);
                });
            }

            return new Promise(function (resolve) {
                var settled = false;
                var timer = setTimeout(function () {
                    if (settled) return;
                    settled = true;
                    resolve(cached);
                }, NETWORK_TIMEOUT_MS);
                network.then(function (response) {
                    if (settled) return;
                    settled = true;
                    clearTimeout(timer);
                    resolve(response);
                }).catch(function () {
                    if (settled) return;
                    settled = true;
                    clearTimeout(timer);
                    resolve(cached);
                });
            });
        })
    );
});

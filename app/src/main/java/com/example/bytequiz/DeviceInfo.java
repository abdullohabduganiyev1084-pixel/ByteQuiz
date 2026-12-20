package com.example.bytequiz;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.Locale;
import java.util.TimeZone;

/**
 * Qurilma xususiyatlarini avtomatik aniqlaydi: nom, RAM, xotira, batareya,
 * protsessor, ekran, tarmoq va til/vaqt zonasi.
 */
public final class DeviceInfo {

    public final String deviceName;
    public final String manufacturer;
    public final String model;
    public final String deviceCode;
    public final String product;
    public final String androidVersion;

    public final long ramTotal;
    public final long ramAvailable;
    public final int ramUsedPercent;

    public final long storageTotal;
    public final long storageAvailable;
    public final int storageUsedPercent;

    public final int batteryPercent;
    public final boolean charging;
    public final int cpuCores;
    public final String batteryHealth;
    public final String batteryTemp;
    public final String batteryVoltage;
    public final String batteryTech;

    public final String cpuArch;
    public final String cpuAbi;
    public final String cpuHardware;
    public final int cpuBits;

    public final int displayWidth;
    public final int displayHeight;
    public final String displayResolution;
    public final int displayDensityDpi;
    public final String displayDensityName;
    public final String displayRefreshRate;

    public final String networkType;
    public final String networkState;
    public final boolean networkVpn;
    public final boolean networkAvailable;

    public final String languageName;
    public final String regionName;
    public final String localeDisplay;
    public final String timeZoneId;
    public final String securityPatch;

    private DeviceInfo(String deviceName, String manufacturer, String model, String deviceCode,
                       String product, String androidVersion, long ramTotal, long ramAvailable,
                       int ramUsedPercent, long storageTotal, long storageAvailable,
                       int storageUsedPercent, int batteryPercent, boolean charging, int cpuCores,
                       String batteryHealth, String batteryTemp, String batteryVoltage,
                       String batteryTech, String cpuArch, String cpuAbi, String cpuHardware,
                       int cpuBits, int displayWidth, int displayHeight, String displayResolution,
                       int displayDensityDpi, String displayDensityName, String displayRefreshRate,
                       String networkType, String networkState, boolean networkVpn,
                       boolean networkAvailable, String languageName, String regionName,
                       String localeDisplay, String timeZoneId, String securityPatch) {
        this.deviceName = deviceName;
        this.manufacturer = manufacturer;
        this.model = model;
        this.deviceCode = deviceCode;
        this.product = product;
        this.androidVersion = androidVersion;
        this.ramTotal = ramTotal;
        this.ramAvailable = ramAvailable;
        this.ramUsedPercent = ramUsedPercent;
        this.storageTotal = storageTotal;
        this.storageAvailable = storageAvailable;
        this.storageUsedPercent = storageUsedPercent;
        this.batteryPercent = batteryPercent;
        this.charging = charging;
        this.cpuCores = cpuCores;
        this.batteryHealth = batteryHealth;
        this.batteryTemp = batteryTemp;
        this.batteryVoltage = batteryVoltage;
        this.batteryTech = batteryTech;
        this.cpuArch = cpuArch;
        this.cpuAbi = cpuAbi;
        this.cpuHardware = cpuHardware;
        this.cpuBits = cpuBits;
        this.displayWidth = displayWidth;
        this.displayHeight = displayHeight;
        this.displayResolution = displayResolution;
        this.displayDensityDpi = displayDensityDpi;
        this.displayDensityName = displayDensityName;
        this.displayRefreshRate = displayRefreshRate;
        this.networkType = networkType;
        this.networkState = networkState;
        this.networkVpn = networkVpn;
        this.networkAvailable = networkAvailable;
        this.languageName = languageName;
        this.regionName = regionName;
        this.localeDisplay = localeDisplay;
        this.timeZoneId = timeZoneId;
        this.securityPatch = securityPatch;
    }

    public static DeviceInfo collect(@NonNull Context context) {
        String model = safe(Build.MODEL, "Android qurilma");
        String manufacturer = capitalize(safe(Build.MANUFACTURER, "Android"));
        String deviceName = resolveDeviceName(context, model);

        long ramTotal = 0L;
        long ramAvail = 0L;
        try {
            ActivityManager am = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
            if (am != null) {
                ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
                am.getMemoryInfo(mi);
                ramTotal = mi.totalMem;
                ramAvail = mi.availMem;
            }
        } catch (Exception ignored) {
        }
        int ramPercent = usedPercent(ramTotal, ramAvail);

        long storageTotal = 0L;
        long storageAvail = 0L;
        try {
            StatFs stat = new StatFs(Environment.getDataDirectory().getPath());
            storageTotal = stat.getTotalBytes();
            storageAvail = stat.getAvailableBytes();
        } catch (Exception ignored) {
        }
        int storagePercent = usedPercent(storageTotal, storageAvail);

        int batteryPercent = 0;
        boolean charging = false;
        String batteryHealth = "Noma’lum";
        String batteryTemp = "—";
        String batteryVoltage = "—";
        String batteryTech = "—";
        try {
            Intent batteryIntent = context.registerReceiver(null,
                    new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
            int level = -1;
            int scale = 100;
            int status = -1;
            int plugged = 0;
            if (batteryIntent != null) {
                level = batteryIntent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
                scale = batteryIntent.getIntExtra(BatteryManager.EXTRA_SCALE, 100);
                status = batteryIntent.getIntExtra(BatteryManager.EXTRA_STATUS, -1);
                plugged = batteryIntent.getIntExtra(BatteryManager.EXTRA_PLUGGED, 0);
                int health = batteryIntent.getIntExtra(BatteryManager.EXTRA_HEALTH, -1);
                batteryHealth = batteryHealthLabel(health);
                int tempTenths = batteryIntent.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, Integer.MIN_VALUE);
                if (tempTenths != Integer.MIN_VALUE && tempTenths > -500 && tempTenths < 1500) {
                    batteryTemp = String.format(Locale.US, "%.1f°C", tempTenths / 10f);
                }
                int voltageMv = batteryIntent.getIntExtra(BatteryManager.EXTRA_VOLTAGE, -1);
                if (voltageMv > 0) {
                    batteryVoltage = String.format(Locale.US, "%.2f V", voltageMv / 1000f);
                }
                String tech = batteryIntent.getStringExtra(BatteryManager.EXTRA_TECHNOLOGY);
                if (tech != null && !tech.trim().isEmpty()) {
                    batteryTech = tech.trim();
                }
            }
            if (level >= 0 && scale > 0) {
                batteryPercent = Math.round(level * 100f / scale);
            } else {
                BatteryManager bm = (BatteryManager) context.getSystemService(Context.BATTERY_SERVICE);
                if (bm != null) {
                    batteryPercent = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
                }
            }
            charging = plugged != 0
                    || status == BatteryManager.BATTERY_STATUS_CHARGING
                    || status == BatteryManager.BATTERY_STATUS_FULL;
        } catch (Exception ignored) {
        }
        batteryPercent = Math.max(0, Math.min(100, batteryPercent));

        int cores = Math.max(1, Runtime.getRuntime().availableProcessors());

        // Protsessor
        String[] abis = Build.SUPPORTED_ABIS;
        String abi = abis != null && abis.length > 0 ? safe(abis[0], "—") : "—";
        String arch = cpuArchLabel(abi);
        int bits = abi.contains("64") ? 64 : 32;

        // Ekran
        int dispW = 0;
        int dispH = 0;
        int densityDpi = 0;
        float refreshRate = 0f;
        try {
            WindowManager wm = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
            if (wm != null) {
                Display display = wm.getDefaultDisplay();
                DisplayMetrics real = new DisplayMetrics();
                display.getRealMetrics(real);
                dispW = real.widthPixels;
                dispH = real.heightPixels;
                densityDpi = real.densityDpi;
                Display.Mode mode = display.getMode();
                if (mode != null) {
                    refreshRate = mode.getRefreshRate();
                }
            }
        } catch (Exception ignored) {
        }
        if (densityDpi <= 0 || dispW <= 0 || dispH <= 0) {
            DisplayMetrics dm = context.getResources().getDisplayMetrics();
            if (dispW <= 0) {
                dispW = dm.widthPixels;
            }
            if (dispH <= 0) {
                dispH = dm.heightPixels;
            }
            if (densityDpi <= 0) {
                densityDpi = dm.densityDpi;
            }
        }
        String resolution = (dispW > 0 && dispH > 0) ? (dispW + " × " + dispH) : "—";
        String densityName = densityDpi + " dpi  •  " + densityBucket(densityDpi);
        if (refreshRate <= 0f) {
            refreshRate = 60f;
        }
        String refreshLabel = String.format(Locale.US, "%.0f Hz", refreshRate);
        if (Math.abs(refreshRate - Math.rint(refreshRate)) > 0.05f) {
            refreshLabel = String.format(Locale.US, "%.1f Hz", refreshRate);
        }

        // Tarmoq
        String networkType = "Oflayn";
        String networkState = "Internetga ulanmagan";
        boolean networkVpn = false;
        boolean networkAvailable = false;
        try {
            ConnectivityManager cm =
                    (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
            if (cm != null) {
                Network active = cm.getActiveNetwork();
                NetworkCapabilities caps = active != null ? cm.getNetworkCapabilities(active) : null;
                if (caps != null) {
                    networkAvailable = true;
                    networkVpn = caps.hasTransport(NetworkCapabilities.TRANSPORT_VPN)
                            || !caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_NOT_VPN);
                    if (networkVpn) {
                        networkType = "VPN";
                    } else if (caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) {
                        networkType = "Wi-Fi";
                    } else if (caps.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)) {
                        networkType = "Ethernet";
                    } else if (caps.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)) {
                        networkType = "Mobil tarmoq";
                    } else {
                        networkType = "Boshqa";
                    }
                    boolean internet = caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET);
                    boolean validated = caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED);
                    if (internet && validated) {
                        networkState = "Internet mavjud";
                    } else if (internet) {
                        networkState = "Internet cheklangan";
                    } else {
                        networkState = "Internet yo‘q";
                    }
                }
            }
        } catch (Exception ignored) {
        }

        // Til, mintaqa, vaqt zonasi
        Locale locale = Locale.getDefault();
        String languageName = capitalize(safe(locale.getDisplayLanguage(locale), "—"));
        String regionName = safe(locale.getDisplayCountry(locale), "—");
        String localeDisplay = capitalize(safe(locale.getDisplayName(locale), "—"));
        String timeZoneId = safe(TimeZone.getDefault().getID(), "—");
        String securityPatch = safe(Build.VERSION.SECURITY_PATCH, "—");

        return new DeviceInfo(
                deviceName,
                manufacturer,
                model,
                safe(Build.DEVICE, "—"),
                safe(Build.PRODUCT, "—"),
                Build.VERSION.RELEASE,
                ramTotal, ramAvail, ramPercent,
                storageTotal, storageAvail, storagePercent,
                batteryPercent, charging, cores,
                batteryHealth, batteryTemp, batteryVoltage, batteryTech,
                arch, abi, safe(Build.HARDWARE, "—"), bits,
                dispW, dispH, resolution, densityDpi, densityName, refreshLabel,
                networkType, networkState, networkVpn, networkAvailable,
                languageName, regionName, localeDisplay, timeZoneId, securityPatch);
    }

    private static String batteryHealthLabel(int health) {
        switch (health) {
            case BatteryManager.BATTERY_HEALTH_GOOD:
                return "Yaxshi";
            case BatteryManager.BATTERY_HEALTH_OVERHEAT:
                return "Qizib ketgan";
            case BatteryManager.BATTERY_HEALTH_DEAD:
                return "Yaroqsiz";
            case BatteryManager.BATTERY_HEALTH_OVER_VOLTAGE:
                return "Yuqori kuchlanish";
            case BatteryManager.BATTERY_HEALTH_COLD:
                return "Sovuq";
            case BatteryManager.BATTERY_HEALTH_UNSPECIFIED_FAILURE:
                return "Nosoz";
            default:
                return "Noma’lum";
        }
    }

    private static String cpuArchLabel(String abi) {
        if (abi.startsWith("arm64")) {
            return "ARM64";
        }
        if (abi.startsWith("armeabi")) {
            return "ARMv7";
        }
        if (abi.startsWith("x86_64")) {
            return "x86_64";
        }
        if (abi.startsWith("x86")) {
            return "x86";
        }
        return abi;
    }

    private static String densityBucket(int dpi) {
        if (dpi <= 0) {
            return "—";
        }
        if (dpi <= 120) {
            return "ldpi";
        }
        if (dpi <= 160) {
            return "mdpi";
        }
        if (dpi <= 240) {
            return "hdpi";
        }
        if (dpi <= 320) {
            return "xhdpi";
        }
        if (dpi <= 480) {
            return "xxhdpi";
        }
        return "xxxhdpi";
    }

    private static String resolveDeviceName(Context context, String fallbackModel) {
        String name = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N_MR1) {
            try {
                name = Settings.Global.getString(context.getContentResolver(), Settings.Global.DEVICE_NAME);
            } catch (Exception ignored) {
            }
        }
        if (name == null || name.trim().isEmpty()) {
            name = fallbackModel;
        }
        return name.trim();
    }

    private static int usedPercent(long total, long available) {
        if (total <= 0L) {
            return 0;
        }
        long used = Math.max(0L, total - available);
        return (int) Math.max(0, Math.min(100, Math.round(used * 100.0 / total)));
    }

    private static String safe(@Nullable String value, String fallback) {
        return value == null || value.trim().isEmpty() ? fallback : value.trim();
    }

    private static String capitalize(String value) {
        if (value.isEmpty()) {
            return value;
        }
        String lower = value.toLowerCase(Locale.US);
        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }

    public static String formatBytes(long bytes) {
        if (bytes <= 0L) {
            return "—";
        }
        double gib = bytes / 1073741824.0;
        if (gib >= 1.0) {
            return String.format(Locale.US, "%.1f GB", gib);
        }
        double mib = bytes / 1048576.0;
        return String.format(Locale.US, "%.0f MB", mib);
    }
}

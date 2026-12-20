package com.example.bytequiz;

import android.animation.ValueAnimator;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.textfield.TextInputLayout;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * ByteQuiz — bitta Activity ichida splash, 3 qadamli onboarding, 4 tabli asosiy ekran
 * (HOME, TESTS, NATIJA, PROFILE) va viktorina ekranini boshqaradi.
 */
public class MainActivity extends AppCompatActivity {

    // Ekranlar
    private static final int SCREEN_SPLASH = 0;
    private static final int SCREEN_ONBOARDING = 1;
    private static final int SCREEN_MAIN = 2;
    private static final int SCREEN_QUIZ = 3;

    // Tablar
    private static final int TAB_HOME = 0;
    private static final int TAB_TESTS = 1;
    private static final int TAB_NATIJA = 2;
    private static final int TAB_PROFILE = 3;
    private static final int TAB_COUNT = 4;

    private static final int ONB_STEP_COUNT = 3;
    private static final int PAGE_COUNT = 8;
    private static final int MIXED_QUESTION_COUNT = 20;
    private static final int HISTORY_LIMIT = 20;

    private static final long SPLASH_DURATION_MS = 2480L;
    private static final long QUESTION_TIME_MS = 15_000L;
    private static final int BASE_POINTS = 100;
    private static final int TIME_BONUS_PER_SECOND = 5;

    private static final String[] OPTION_LETTERS = {"A", "B", "C", "D"};

    // SharedPreferences
    private static final String PREFS_NAME = "bytequiz_prefs";
    private static final String KEY_DARK = "dark";
    private static final String KEY_ONBOARDING_DONE = "onboarding_done";
    private static final String KEY_BEST_PERCENT = "best_percent";
    private static final String KEY_BEST_SCORE = "best_score";
    private static final String KEY_LAST_RESULT = "last_result";
    private static final String KEY_HISTORY = "history";
    private static final String KEY_RESTORE_PENDING = "restore_pending";
    private static final String KEY_RESTORE_SCREEN = "restore_screen";
    private static final String KEY_RESTORE_TAB = "restore_tab";
    private static final String KEY_RESTORE_STEP = "restore_step";
    private static final String KEY_RESTORE_REPLAY = "restore_replay";
    private static final String KEY_RESTORE_RETURN_TAB = "restore_return_tab";
    private static final String KEY_RESTORE_PAGE = "restore_page";
    private static final String KEY_RESTORE_DETAILS = "restore_details";
    private static final String KEY_FIRST_NAME = "first_name";
    private static final String KEY_LAST_NAME = "last_name";
    private static final String KEY_AGE = "age";

    // Saqlanadigan holat
    private static final String STATE_SCREEN = "state_screen";
    private static final String STATE_TAB = "state_tab";
    private static final String STATE_ONB_STEP = "state_onb_step";
    private static final String STATE_ONB_REPLAY = "state_onb_replay";
    private static final String STATE_RETURN_TAB = "state_return_tab";
    private static final String STATE_PAGER_PAGE = "state_pager_page";
    private static final String STATE_ONB_DETAILS = "state_onb_details";

    // Profil
    private static final String PROFILE_PHOTO_NAME = "profile_photo.jpg";
    private static final String PROFILE_PHOTO_TMP = "profile_photo.tmp";
    private static final int AVATAR_SIZE = 512;
    private static final int NAME_MIN_LENGTH = 2;
    private static final int NAME_MAX_LENGTH = 30;
    private static final int AGE_MIN = 5;
    private static final int AGE_MAX = 120;

    private static final int[] ONB_KICKERS = {
            R.string.onb_kicker_1, R.string.onb_kicker_2, R.string.onb_kicker_3
    };
    private static final int[] ONB_TITLES = {
            R.string.onb_title_1, R.string.onb_title_2, R.string.onb_title_3
    };
    private static final int[] ONB_DESCS = {
            R.string.onb_desc_1, R.string.onb_desc_2, R.string.onb_desc_3
    };
    private static final int[] PAGER_HINT_RES = {
            R.string.pager_hint_0, R.string.pager_hint_1, R.string.pager_hint_2,
            R.string.pager_hint_3, R.string.pager_hint_4, R.string.pager_hint_5,
            R.string.pager_hint_6, R.string.pager_hint_7
    };

    private SharedPreferences prefs;
    private boolean isDark;
    private Context uiContext;
    private RevealOverlayView revealOverlay;
    private ValueAnimator splashLettersAnimator;

    // ---------- Splash ----------
    private View screenSplash;
    private LogoDrawView splashLogo;
    private TextView tvSplashBrand;
    private TextView tvSplashTagline;
    private TextView tvSplashFooter;
    private final Runnable splashNavigateRunnable = new Runnable() {
        @Override
        public void run() {
            if (currentScreen != SCREEN_SPLASH) {
                return;
            }
            if (prefs.getBoolean(KEY_ONBOARDING_DONE, false)) {
                if (hasProfile()) {
                    showMain(TAB_HOME, true);
                } else {
                    // Birinchi ishga tushirishda ma’lumotlar bosqichi yarim qolgan bo‘lsa.
                    showOnboardingDetails(false, true);
                }
            } else {
                showOnboarding(0, false, true);
            }
        }
    };

    // ---------- Onboarding ----------
    private ScrollView screenOnboarding;
    private View onboardingThemeToggle;
    private ImageView onbSun;
    private ImageView onbMoon;
    private LinearLayout onbStepsContainer;
    private LinearLayout onbDetailsContainer;
    private View onbHero1;
    private View onbHero2;
    private View onbHero3;
    private Logo3DView onbLogo3d;
    private TextView tvOnbKicker;
    private TextView tvOnbTitle;
    private TextView tvOnbDesc;
    private View onbDot1;
    private View onbDot2;
    private View onbDot3;
    private LinearLayout btnOnbBack;
    private LinearLayout btnOnbNext;
    private TextView tvOnbNextLabel;
    private TextView btnOnbSkip;
    private ShapeableImageView ivOnbAvatar;
    private View btnOnbPickPhoto;
    private TextView tvOnbPickPhotoLabel;
    private TextInputLayout tilOnbFirstName;
    private TextInputLayout tilOnbLastName;
    private TextInputLayout tilOnbAge;
    private EditText etOnbFirstName;
    private EditText etOnbLastName;
    private EditText etOnbAge;
    private View btnOnbDetailsBack;
    private View btnOnbDetailsSubmit;
    private int onboardingStep = 0;
    private boolean onboardingReplay = false;
    private boolean onboardingDetailsMode = false;
    private int onboardingReturnTab = TAB_HOME;

    // ---------- Main / nav ----------
    private View screenMain;
    private SwipeTabHost tabHost;
    private View bottomNav;
    private View navIndicator;
    private View[] tabs;
    private View[] navItems;
    private int navTouchSlop;
    private boolean navScrubActive = false;
    private float navDownRawX;
    private float navDownRawY;
    private float navScrubStartPos;
    private float navScrubPosition;
    private int navLockedTarget = -1;
    private VelocityTracker navVelocityTracker;
    private View btnHomeTheme;
    private View btnHomeStartTest;
    private View btnHomeAllDevice;
    private HorizontalScrollView devicePager;
    private LinearLayout pagerContainer;
    private MaterialCardView[] pagerCards;
    private View[] pagerDots;
    private TextView tvPagerCount;
    private TextView tvPagerHint;
    private ImageView btnPagerPrev;
    private ImageView btnPagerNext;
    private int pagerStep = 0;
    private int pagerViewport = 0;
    private int currentPage = 0;
    private boolean snapping = false;

    // ---------- HOME: qurilma ----------
    private TextView tvHomeGreeting;
    private TextView tvDeviceName;
    private TextView tvDeviceManufacturer;
    private TextView tvDeviceChip;
    private TextView tvDeviceAndroidRow;
    private TextView tvDeviceCodeRow;
    private TextView tvDeviceProductRow;
    private TextView tvRamTotal;
    private TextView tvRamSub;
    private ProgressBar pbRam;
    private TextView tvRamTotalRow;
    private TextView tvRamAvailRow;
    private TextView tvRamUsedRow;
    private TextView tvStorageTotal;
    private TextView tvStorageSub;
    private ProgressBar pbStorage;
    private TextView tvStorageTotalRow;
    private TextView tvStorageAvailRow;
    private TextView tvStorageUsedRow;
    private TextView tvBatteryLevel;
    private TextView tvBatterySub;
    private ProgressBar pbBattery;
    private TextView tvBatteryStatusRow;
    private TextView tvBatteryTempRow;
    private TextView tvBatteryVoltageRow;
    private TextView tvCpuCores;
    private TextView tvCpuSub;
    private TextView tvCpuChip;
    private TextView tvCpuArchRow;
    private TextView tvCpuHardwareRow;
    private TextView tvCpuAbiRow;
    private TextView tvDisplayRes;
    private TextView tvDisplaySub;
    private TextView tvDisplayRefreshChip;
    private TextView tvDisplayWidthRow;
    private TextView tvDisplayHeightRow;
    private TextView tvDisplayDensityRow;
    private TextView tvNetworkType;
    private TextView tvNetworkSub;
    private TextView tvNetworkChip;
    private TextView tvNetworkTypeRow;
    private TextView tvNetworkInternetRow;
    private TextView tvNetworkVpnRow;
    private TextView tvSystemLanguage;
    private TextView tvSystemSub;
    private TextView tvSystemPatchChip;
    private TextView tvSystemLangRow;
    private TextView tvSystemRegionRow;
    private TextView tvSystemTimezoneRow;
    private DeviceInfo deviceInfo;

    // ---------- TESTS ----------
    private ScrollView tabTests;
    private MaterialCardView cardQuickMix;
    private LinearLayout testsList;

    // ---------- NATIJA ----------
    private ScrollView tabNatija;
    private TextView tvNatijaDate;
    private MaterialCardView natijaEmpty;
    private LinearLayout natijaContent;
    private LinearLayout btnEmptyStart;
    private CircularProgressIndicator resultProgress;
    private TextView tvResultPercent;
    private ImageView ivRankIcon;
    private TextView tvRankTitle;
    private TextView tvRankDescription;
    private TextView tvResultSummary;
    private TextView tvRecordValue;
    private TextView tvRecordMessage;
    private TextView tvFinalScore;
    private TextView tvCorrectCount;
    private TextView tvWrongCount;
    private TextView tvMaxStreak;
    private final TextView[] rankPills = new TextView[4];
    private LinearLayout btnReviewWrong;
    private LinearLayout btnRetryWrong;
    private LinearLayout btnRestartCategory;
    private TextView tvRestartLabel;
    private LinearLayout historySection;
    private LinearLayout historyList;
    private TextView tvHistoryCount;

    // ---------- PROFILE ----------
    private ScrollView tabProfile;
    private ShapeableImageView ivProfileAvatar;
    private TextView tvProfileName;
    private TextView tvProfileAge;
    private View btnProfilePickPhoto;
    private TextView tvProfilePhotoAction;
    private TextView btnProfileRemovePhoto;
    private TextInputLayout tilProfileFirstName;
    private TextInputLayout tilProfileLastName;
    private TextInputLayout tilProfileAge;
    private EditText etProfileFirstName;
    private EditText etProfileLastName;
    private EditText etProfileAge;
    private View btnProfileSave;
    private TextView tvProfileAttempts;
    private TextView tvProfileBest;
    private TextView tvProfileCorrect;
    private TextView tvProfileAverage;
    private LinearLayout rowProfileTheme;
    private ImageView ivProfileTheme;
    private TextView tvProfileThemeValue;
    private TextView tvProfileThemeAction;
    private LinearLayout rowProfileOnboarding;
    private LinearLayout rowProfileReset;

    // Profil rasmi
    private Bitmap profileBitmap;
    private boolean profileBitmapLoaded = false;
    private boolean photoLoading = false;
    private ExecutorService photoExecutor;

    private final ActivityResultLauncher<String[]> photoPickerLauncher =
            registerForActivityResult(new ActivityResultContracts.OpenDocument(), this::onPhotoPicked);

    // ---------- Quiz ----------
    private ScrollView screenQuiz;
    private LinearLayout linearQuiz;
    private LinearLayout btnBack;
    private LinearLayout timerBadge;
    private ImageView ivTimerIcon;
    private TextView tvTimer;
    private TextView tvQuestionCounter;
    private TextView tvScore;
    private TextView tvStreak;
    private ProgressBar progressBar;
    private TextView tvCategoryBadge;
    private MaterialCardView questionCard;
    private TextView tvQuestion;
    private LinearLayout optionsContainer;
    private final MaterialCardView[] optionCards = new MaterialCardView[4];
    private final TextView[] optionLetters = new TextView[4];
    private final TextView[] optionTexts = new TextView[4];
    private LinearLayout explanationCard;
    private View feedbackIconWrap;
    private ImageView ivFeedbackIcon;
    private TextView tvFeedbackTitle;
    private TextView tvCorrectAnswerHint;
    private TextView tvPointsEarned;
    private TextView tvExplanation;
    private LinearLayout btnNext;
    private TextView tvNextLabel;

    // ---------- Holat ----------
    private int currentScreen = SCREEN_SPLASH;
    private int currentTab = TAB_HOME;
    private boolean animateResultOnRefresh = false;

    private List<Question> quizQuestions;
    private String quizCategoryLabel;
    private int currentQuestionIndex;
    private int score;
    private int correctCount;
    private int currentStreak;
    private int maxStreak;
    private boolean answered;
    private final List<WrongItem> wrongItems = new ArrayList<>();

    private CountDownTimer countDownTimer;
    private long remainingMs = QUESTION_TIME_MS;
    private boolean timerDanger;
    private boolean exitDialogOpen = false;

    private ValueAnimator resultAnimator;
    private Attempt lastAttempt;

    private final Runnable scrollToExplanationRunnable = new Runnable() {
        @Override
        public void run() {
            if (currentScreen == SCREEN_QUIZ && screenQuiz.getChildCount() > 0) {
                screenQuiz.smoothScrollTo(0, screenQuiz.getChildAt(0).getHeight());
            }
        }
    };

    private final BroadcastReceiver batteryReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            refreshDeviceInfo();
        }
    };

    private final Runnable snapRunnable = new Runnable() {
        @Override
        public void run() {
            if (pagerStep <= 0 || currentScreen != SCREEN_MAIN || snapping) {
                return;
            }
            int page = Math.max(0, Math.min(PAGE_COUNT - 1,
                    Math.round(devicePager.getScrollX() / (float) pagerStep)));
            smoothScrollToPage(page);
        }
    };

    private final Runnable settleRunnable = new Runnable() {
        @Override
        public void run() {
            snapping = false;
            if (pagerStep <= 0) {
                return;
            }
            int page = Math.max(0, Math.min(PAGE_COUNT - 1,
                    Math.round(devicePager.getScrollX() / (float) pagerStep)));
            int targetX = page * pagerStep;
            if (devicePager.getScrollX() != targetX) {
                snapping = true;
                devicePager.scrollTo(targetX, 0);
                snapping = false;
            }
            updatePagerUi(page, true);
        }
    };

    // =====================================================================
    //  Lifecycle
    // =====================================================================

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        isDark = prefs.getBoolean(KEY_DARK, false);
        // Dastlabki ishga tushirishda tizim resurslarini ham tanlangan rejimga moslaymiz;
        // keyingi almashtirishlar Activity'ni qayta yaratmasdan, joyida animatsiya bilan bo‘ladi.
        AppCompatDelegate.setDefaultNightMode(isDark
                ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            setRecentsScreenshotEnabled(false);
        }

        WindowCompat.enableEdgeToEdge(getWindow());
        uiContext = createThemedContext(isDark);
        applyWindowBackground();
        installUi();

        setupBackNavigation();

        boolean restorePending = prefs.getBoolean(KEY_RESTORE_PENDING, false);
        if (restorePending) {
            prefs.edit().putBoolean(KEY_RESTORE_PENDING, false).apply();
        }

        if (savedInstanceState != null) {
            restoreFromState(
                    savedInstanceState.getInt(STATE_SCREEN, SCREEN_SPLASH),
                    savedInstanceState.getInt(STATE_TAB, TAB_HOME),
                    savedInstanceState.getInt(STATE_ONB_STEP, 0),
                    savedInstanceState.getBoolean(STATE_ONB_REPLAY, false),
                    savedInstanceState.getInt(STATE_RETURN_TAB, TAB_HOME),
                    savedInstanceState.getInt(STATE_PAGER_PAGE, 0),
                    savedInstanceState.getBoolean(STATE_ONB_DETAILS, false));
        } else if (restorePending) {
            restoreFromState(
                    prefs.getInt(KEY_RESTORE_SCREEN, SCREEN_SPLASH),
                    prefs.getInt(KEY_RESTORE_TAB, TAB_HOME),
                    prefs.getInt(KEY_RESTORE_STEP, 0),
                    prefs.getBoolean(KEY_RESTORE_REPLAY, false),
                    prefs.getInt(KEY_RESTORE_RETURN_TAB, TAB_HOME),
                    prefs.getInt(KEY_RESTORE_PAGE, 0),
                    prefs.getBoolean(KEY_RESTORE_DETAILS, false));
        } else {
            startSplash();
        }
        applyThemeUi();
    }

    /** Tanlangan rejimga mos resurs konfiguratsiyasi va mavzuli Context yaratadi. */
    private Context createThemedContext(boolean dark) {
        Configuration override = new Configuration(getResources().getConfiguration());
        int night = dark ? Configuration.UI_MODE_NIGHT_YES : Configuration.UI_MODE_NIGHT_NO;
        override.uiMode = (override.uiMode & ~Configuration.UI_MODE_NIGHT_MASK) | night;
        // Baza — Activity'ning o‘zi: shunda dialoglar va oynalar uchun token saqlanadi.
        ContextThemeWrapper wrapper = new ContextThemeWrapper(this, R.style.Theme_ByteQuiz);
        wrapper.applyOverrideConfiguration(override);
        return wrapper;
    }

    private void applyWindowBackground() {
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(color(R.color.app_bg)));
        }
    }

    /** Joriy uiContext bilan butun interfeysni yangidan yuklaydi (tema almashganda ham). */
    private void installUi() {
        navLockedTarget = -1;
        LayoutInflater inflater = LayoutInflater.from(uiContext);
        View root = inflater.inflate(R.layout.activity_main, null);
        setContentView(root);
        setupInsetsAndBars();
        bindViews();
        bindActions();
        loadLastAttempt();
        buildTestsList();
        configurePager();
        devicePager.addOnLayoutChangeListener((v, left, top, right, bottom,
                                               oldLeft, oldTop, oldRight, oldBottom) -> {
            int newWidth = right - left;
            if (newWidth > 0 && newWidth != pagerViewport) {
                configurePager();
                if (currentScreen == SCREEN_MAIN) {
                    setPagerPageImmediate(currentPage);
                }
            }
        });
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(STATE_SCREEN, currentScreen);
        outState.putInt(STATE_TAB, currentTab);
        outState.putInt(STATE_ONB_STEP, onboardingStep);
        outState.putBoolean(STATE_ONB_REPLAY, onboardingReplay);
        outState.putInt(STATE_RETURN_TAB, onboardingReturnTab);
        outState.putInt(STATE_PAGER_PAGE, currentPage);
        outState.putBoolean(STATE_ONB_DETAILS, onboardingDetailsMode);
    }

    @Override
    protected void onStart() {
        super.onStart();
        registerBatteryReceiver();
        refreshDeviceInfo();
        if (currentScreen == SCREEN_QUIZ && !answered && !exitDialogOpen
                && quizQuestions != null && countDownTimer == null) {
            if (remainingMs > 0) {
                startTimer(remainingMs);
            } else {
                handleTimeout();
            }
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        unregisterBatteryReceiver();
        if (currentScreen == SCREEN_QUIZ && !answered && countDownTimer != null) {
            countDownTimer.cancel();
            countDownTimer = null;
            stopTimerPulse();
        }
    }

    @Override
    protected void onDestroy() {
        cancelTimer();
        if (resultAnimator != null) {
            resultAnimator.cancel();
            resultAnimator = null;
        }
        if (screenSplash != null) {
            screenSplash.removeCallbacks(splashNavigateRunnable);
        }
        if (devicePager != null) {
            devicePager.removeCallbacks(snapRunnable);
            devicePager.removeCallbacks(settleRunnable);
        }
        if (screenQuiz != null) {
            screenQuiz.removeCallbacks(scrollToExplanationRunnable);
        }
        if (splashLettersAnimator != null) {
            splashLettersAnimator.cancel();
            splashLettersAnimator = null;
        }
        recycleNavVelocity();
        if (photoExecutor != null) {
            photoExecutor.shutdownNow();
            photoExecutor = null;
        }
        super.onDestroy();
    }

    @Override
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        configurePager();
        if (currentScreen == SCREEN_MAIN && pagerStep > 0) {
            setPagerPageImmediate(currentPage);
        }
    }

    // =====================================================================
    //  Insets, tizim barlari va tema
    // =====================================================================

    private void setupInsetsAndBars() {
        Window window = getWindow();
        int bg = color(R.color.app_bg);
        window.setStatusBarColor(bg);
        int navColor = bg;
        if (!isDark && Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            navColor = Color.BLACK;
        }
        window.setNavigationBarColor(navColor);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            window.setNavigationBarContrastEnforced(false);
            window.setStatusBarContrastEnforced(false);
        }
        WindowInsetsControllerCompat controller =
                WindowCompat.getInsetsController(window, window.getDecorView());
        controller.setAppearanceLightStatusBars(!isDark);
        controller.setAppearanceLightNavigationBars(!isDark);

        View root = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout());
            Insets ime = insets.getInsets(WindowInsetsCompat.Type.ime());
            v.setPadding(bars.left, bars.top, bars.right, Math.max(bars.bottom, ime.bottom));
            return insets;
        });
        ViewCompat.requestApplyInsets(root);
    }

    private void toggleTheme(View anchor) {
        setDarkMode(!isDark, anchor);
    }

    /**
     * Rejimni Activity'ni qayta yaratmasdan (qora ekransiz) almashtiradi: eski ekran
     * surati ustidan bosilgan nuqtadan aylana "revel" animatsiyasi bilan yangi rejim ochiladi.
     */
    private void setDarkMode(boolean dark, View anchor) {
        if (dark == isDark || currentScreen == SCREEN_QUIZ) {
            return;
        }
        View content = findViewById(android.R.id.content);
        float pivotX = 0f;
        float pivotY = 0f;
        if (content != null && anchor != null) {
            int[] anchorLoc = new int[2];
            int[] contentLoc = new int[2];
            anchor.getLocationInWindow(anchorLoc);
            content.getLocationInWindow(contentLoc);
            pivotX = anchorLoc[0] - contentLoc[0] + anchor.getWidth() * 0.5f;
            pivotY = anchorLoc[1] - contentLoc[1] + anchor.getHeight() * 0.5f;
        } else if (content != null) {
            pivotX = content.getWidth() * 0.88f;
            pivotY = content.getHeight() * 0.09f;
        }

        Bitmap snapshot = null;
        if (content != null && content.getWidth() > 0 && content.getHeight() > 0) {
            try {
                snapshot = Bitmap.createBitmap(content.getWidth(), content.getHeight(),
                        Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(snapshot);
                content.draw(canvas);
            } catch (Exception e) {
                if (snapshot != null) {
                    snapshot.recycle();
                }
                snapshot = null;
            }
        }

        // Saqlanmagan tahrir matnlarini eslab qolamiz.
        String onbFirst = textOf(etOnbFirstName);
        String onbLast = textOf(etOnbLastName);
        String onbAge = textOf(etOnbAge);
        String profFirst = textOf(etProfileFirstName);
        String profLast = textOf(etProfileLastName);
        String profAge = textOf(etProfileAge);
        int previousScreen = currentScreen;
        boolean wasDetails = onboardingDetailsMode;
        // Bo‘limlarning aylantirish holatini ham eslab qolamiz.
        final int[] tabScroll = new int[tabs.length];
        for (int i = 0; i < tabs.length; i++) {
            tabScroll[i] = tabs[i] != null ? tabs[i].getScrollY() : 0;
        }
        final int onbScroll = screenOnboarding != null ? screenOnboarding.getScrollY() : 0;

        isDark = dark;
        prefs.edit().putBoolean(KEY_DARK, dark).apply();

        uiContext = createThemedContext(isDark);
        applyWindowBackground();
        installUi();

        if (previousScreen == SCREEN_ONBOARDING) {
            if (wasDetails) {
                showOnboardingDetails(onboardingReplay, false);
                setTextIfChanged(etOnbFirstName, onbFirst);
                setTextIfChanged(etOnbLastName, onbLast);
                setTextIfChanged(etOnbAge, onbAge);
                clearOnbErrors();
            } else {
                showOnboarding(onboardingStep, false, false);
            }
        } else if (previousScreen == SCREEN_MAIN) {
            showMain(currentTab, false);
            refreshDeviceInfo();
            setPagerPageImmediate(currentPage);
            if (currentTab == TAB_PROFILE) {
                setTextIfChanged(etProfileFirstName, profFirst);
                setTextIfChanged(etProfileLastName, profLast);
                setTextIfChanged(etProfileAge, profAge);
            }
        } else {
            startSplash();
        }
        if (previousScreen == SCREEN_ONBOARDING && onbScroll > 0 && screenOnboarding != null) {
            final View onbView = screenOnboarding;
            final int y = onbScroll;
            onbView.post(() -> onbView.scrollTo(0, y));
        }
        for (int i = 0; i < tabScroll.length && i < tabs.length; i++) {
            final View tabView = tabs[i];
            final int y = tabScroll[i];
            if (y > 0 && tabView != null) {
                tabView.post(() -> tabView.scrollTo(0, y));
            }
        }
        applyThemeUi();

        if (snapshot != null) {
            ViewGroup contentRoot = findViewById(android.R.id.content);
            if (contentRoot != null) {
                if (revealOverlay != null && revealOverlay.getParent() instanceof ViewGroup) {
                    ((ViewGroup) revealOverlay.getParent()).removeView(revealOverlay);
                }
                final RevealOverlayView overlay = new RevealOverlayView(this);
                overlay.setSnapshot(snapshot, pivotX, pivotY);
                contentRoot.addView(overlay, new ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
                revealOverlay = overlay;
                overlay.startReveal(() -> {
                    if (overlay.getParent() instanceof ViewGroup) {
                        ((ViewGroup) overlay.getParent()).removeView(overlay);
                    }
                    if (revealOverlay == overlay) {
                        revealOverlay = null;
                    }
                });
            } else {
                snapshot.recycle();
            }
        }
    }

    private void applyThemeUi() {
        onbSun.setSelected(!isDark);
        onbMoon.setSelected(isDark);
        ((ImageView) btnHomeTheme).setImageResource(isDark ? R.drawable.ic_sun : R.drawable.ic_moon);
        ivProfileTheme.setImageResource(isDark ? R.drawable.ic_sun : R.drawable.ic_moon);
        tvProfileThemeValue.setText(isDark ? R.string.theme_dark_value : R.string.theme_light_value);
        tvProfileThemeAction.setText(isDark ? R.string.theme_action_to_light : R.string.theme_action_to_dark);
    }

    private void restoreFromState(int screen, int tab, int step, boolean replay,
                                  int returnTab, int pagerPage, boolean detailsMode) {
        onboardingReturnTab = returnTab;
        if (screen == SCREEN_ONBOARDING) {
            if (detailsMode) {
                showOnboardingDetails(replay, false);
            } else {
                showOnboarding(step, replay, false);
            }
        } else if (screen == SCREEN_MAIN || screen == SCREEN_QUIZ) {
            int safeTab = screen == SCREEN_QUIZ ? TAB_TESTS : tab;
            if (safeTab < 0 || safeTab >= TAB_COUNT) {
                safeTab = TAB_HOME;
            }
            showMain(safeTab, false);
            setPagerPageImmediate(pagerPage);
        } else {
            // Splash paytida jarayon o‘chib qayta tiklansa — splashni takrorlamaymiz.
            if (prefs.getBoolean(KEY_ONBOARDING_DONE, false)) {
                if (hasProfile()) {
                    showMain(TAB_HOME, false);
                } else {
                    showOnboardingDetails(false, false);
                }
            } else {
                showOnboarding(0, false, false);
            }
        }
    }

    // =====================================================================
    //  Viewlarni bog‘lash
    // =====================================================================

    private void bindViews() {
        // Splash
        screenSplash = findViewById(R.id.screenSplash);
        splashLogo = findViewById(R.id.splashLogo);
        tvSplashBrand = findViewById(R.id.tvSplashBrand);
        tvSplashTagline = findViewById(R.id.tvSplashTagline);
        tvSplashFooter = findViewById(R.id.tvSplashFooter);

        // Onboarding
        screenOnboarding = findViewById(R.id.screenOnboarding);
        onboardingThemeToggle = findViewById(R.id.onboardingThemeToggle);
        onbSun = findViewById(R.id.onbSun);
        onbMoon = findViewById(R.id.onbMoon);
        onbStepsContainer = findViewById(R.id.onbStepsContainer);
        onbDetailsContainer = findViewById(R.id.onbDetailsContainer);
        onbHero1 = findViewById(R.id.onbHero1);
        onbHero2 = findViewById(R.id.onbHero2);
        onbHero3 = findViewById(R.id.onbHero3);
        onbLogo3d = findViewById(R.id.onbLogo3d);
        tvOnbKicker = findViewById(R.id.tvOnbKicker);
        tvOnbTitle = findViewById(R.id.tvOnbTitle);
        tvOnbDesc = findViewById(R.id.tvOnbDesc);
        onbDot1 = findViewById(R.id.onbDot1);
        onbDot2 = findViewById(R.id.onbDot2);
        onbDot3 = findViewById(R.id.onbDot3);
        btnOnbBack = findViewById(R.id.btnOnbBack);
        btnOnbNext = findViewById(R.id.btnOnbNext);
        tvOnbNextLabel = findViewById(R.id.tvOnbNextLabel);
        btnOnbSkip = findViewById(R.id.btnOnbSkip);
        ivOnbAvatar = findViewById(R.id.ivOnbAvatar);
        btnOnbPickPhoto = findViewById(R.id.btnOnbPickPhoto);
        tvOnbPickPhotoLabel = findViewById(R.id.tvOnbPickPhotoLabel);
        tilOnbFirstName = findViewById(R.id.tilOnbFirstName);
        tilOnbLastName = findViewById(R.id.tilOnbLastName);
        tilOnbAge = findViewById(R.id.tilOnbAge);
        etOnbFirstName = findViewById(R.id.etOnbFirstName);
        etOnbLastName = findViewById(R.id.etOnbLastName);
        etOnbAge = findViewById(R.id.etOnbAge);
        btnOnbDetailsBack = findViewById(R.id.btnOnbDetailsBack);
        btnOnbDetailsSubmit = findViewById(R.id.btnOnbDetailsSubmit);

        // Main
        screenMain = findViewById(R.id.screenMain);
        tabHost = findViewById(R.id.tabHost);
        bottomNav = findViewById(R.id.bottomNav);
        navIndicator = findViewById(R.id.navIndicator);
        tabs = new View[]{
                findViewById(R.id.tabHome), findViewById(R.id.tabTests),
                findViewById(R.id.tabNatija), findViewById(R.id.tabProfile)
        };
        navItems = new View[]{
                findViewById(R.id.navHome), findViewById(R.id.navTests),
                findViewById(R.id.navNatija), findViewById(R.id.navProfile)
        };
        navTouchSlop = ViewConfiguration.get(this).getScaledTouchSlop();
        tabHost.setPages(tabs, currentTab);
        btnHomeTheme = findViewById(R.id.btnHomeTheme);
        btnHomeStartTest = findViewById(R.id.btnHomeStartTest);
        btnHomeAllDevice = findViewById(R.id.btnHomeAllDevice);
        devicePager = findViewById(R.id.devicePager);
        pagerContainer = findViewById(R.id.pagerContainer);
        pagerCards = new MaterialCardView[]{
                findViewById(R.id.cardDevice), findViewById(R.id.cardRam),
                findViewById(R.id.cardStorage), findViewById(R.id.cardBattery),
                findViewById(R.id.cardCpu), findViewById(R.id.cardDisplay),
                findViewById(R.id.cardNetwork), findViewById(R.id.cardSystem)
        };
        pagerDots = new View[]{
                findViewById(R.id.pagerDot0), findViewById(R.id.pagerDot1),
                findViewById(R.id.pagerDot2), findViewById(R.id.pagerDot3),
                findViewById(R.id.pagerDot4), findViewById(R.id.pagerDot5),
                findViewById(R.id.pagerDot6), findViewById(R.id.pagerDot7)
        };
        tvPagerCount = findViewById(R.id.tvPagerCount);
        tvPagerHint = findViewById(R.id.tvPagerHint);
        btnPagerPrev = findViewById(R.id.btnPagerPrev);
        btnPagerNext = findViewById(R.id.btnPagerNext);
        tabHost.setExcludedHorizontalChild(devicePager);

        // HOME qurilma kartalari
        tvHomeGreeting = findViewById(R.id.tvHomeGreeting);
        tvDeviceName = findViewById(R.id.tvDeviceName);
        tvDeviceManufacturer = findViewById(R.id.tvDeviceManufacturer);
        tvDeviceChip = findViewById(R.id.tvDeviceChip);
        tvDeviceAndroidRow = findViewById(R.id.tvDeviceAndroidRow);
        tvDeviceCodeRow = findViewById(R.id.tvDeviceCodeRow);
        tvDeviceProductRow = findViewById(R.id.tvDeviceProductRow);
        tvRamTotal = findViewById(R.id.tvRamTotal);
        tvRamSub = findViewById(R.id.tvRamSub);
        pbRam = findViewById(R.id.pbRam);
        tvRamTotalRow = findViewById(R.id.tvRamTotalRow);
        tvRamAvailRow = findViewById(R.id.tvRamAvailRow);
        tvRamUsedRow = findViewById(R.id.tvRamUsedRow);
        tvStorageTotal = findViewById(R.id.tvStorageTotal);
        tvStorageSub = findViewById(R.id.tvStorageSub);
        pbStorage = findViewById(R.id.pbStorage);
        tvStorageTotalRow = findViewById(R.id.tvStorageTotalRow);
        tvStorageAvailRow = findViewById(R.id.tvStorageAvailRow);
        tvStorageUsedRow = findViewById(R.id.tvStorageUsedRow);
        tvBatteryLevel = findViewById(R.id.tvBatteryLevel);
        tvBatterySub = findViewById(R.id.tvBatterySub);
        pbBattery = findViewById(R.id.pbBattery);
        tvBatteryStatusRow = findViewById(R.id.tvBatteryStatusRow);
        tvBatteryTempRow = findViewById(R.id.tvBatteryTempRow);
        tvBatteryVoltageRow = findViewById(R.id.tvBatteryVoltageRow);
        tvCpuCores = findViewById(R.id.tvCpuCores);
        tvCpuSub = findViewById(R.id.tvCpuSub);
        tvCpuChip = findViewById(R.id.tvCpuChip);
        tvCpuArchRow = findViewById(R.id.tvCpuArchRow);
        tvCpuHardwareRow = findViewById(R.id.tvCpuHardwareRow);
        tvCpuAbiRow = findViewById(R.id.tvCpuAbiRow);
        tvDisplayRes = findViewById(R.id.tvDisplayRes);
        tvDisplaySub = findViewById(R.id.tvDisplaySub);
        tvDisplayRefreshChip = findViewById(R.id.tvDisplayRefreshChip);
        tvDisplayWidthRow = findViewById(R.id.tvDisplayWidthRow);
        tvDisplayHeightRow = findViewById(R.id.tvDisplayHeightRow);
        tvDisplayDensityRow = findViewById(R.id.tvDisplayDensityRow);
        tvNetworkType = findViewById(R.id.tvNetworkType);
        tvNetworkSub = findViewById(R.id.tvNetworkSub);
        tvNetworkChip = findViewById(R.id.tvNetworkChip);
        tvNetworkTypeRow = findViewById(R.id.tvNetworkTypeRow);
        tvNetworkInternetRow = findViewById(R.id.tvNetworkInternetRow);
        tvNetworkVpnRow = findViewById(R.id.tvNetworkVpnRow);
        tvSystemLanguage = findViewById(R.id.tvSystemLanguage);
        tvSystemSub = findViewById(R.id.tvSystemSub);
        tvSystemPatchChip = findViewById(R.id.tvSystemPatchChip);
        tvSystemLangRow = findViewById(R.id.tvSystemLangRow);
        tvSystemRegionRow = findViewById(R.id.tvSystemRegionRow);
        tvSystemTimezoneRow = findViewById(R.id.tvSystemTimezoneRow);

        // TESTS
        tabTests = findViewById(R.id.tabTests);
        cardQuickMix = findViewById(R.id.cardQuickMix);
        testsList = findViewById(R.id.testsList);

        // NATIJA
        tabNatija = findViewById(R.id.tabNatija);
        tvNatijaDate = findViewById(R.id.tvNatijaDate);
        natijaEmpty = findViewById(R.id.natijaEmpty);
        natijaContent = findViewById(R.id.natijaContent);
        btnEmptyStart = findViewById(R.id.btnEmptyStart);
        resultProgress = findViewById(R.id.resultProgress);
        tvResultPercent = findViewById(R.id.tvResultPercent);
        ivRankIcon = findViewById(R.id.ivRankIcon);
        tvRankTitle = findViewById(R.id.tvRankTitle);
        tvRankDescription = findViewById(R.id.tvRankDescription);
        tvResultSummary = findViewById(R.id.tvResultSummary);
        tvRecordValue = findViewById(R.id.tvRecordValue);
        tvRecordMessage = findViewById(R.id.tvRecordMessage);
        tvFinalScore = findViewById(R.id.tvFinalScore);
        tvCorrectCount = findViewById(R.id.tvCorrectCount);
        tvWrongCount = findViewById(R.id.tvWrongCount);
        tvMaxStreak = findViewById(R.id.tvMaxStreak);
        rankPills[0] = findViewById(R.id.rankPillJunior);
        rankPills[1] = findViewById(R.id.rankPillMiddle);
        rankPills[2] = findViewById(R.id.rankPillSenior);
        rankPills[3] = findViewById(R.id.rankPillTechLead);
        btnReviewWrong = findViewById(R.id.btnReviewWrong);
        btnRetryWrong = findViewById(R.id.btnRetryWrong);
        btnRestartCategory = findViewById(R.id.btnRestartCategory);
        tvRestartLabel = findViewById(R.id.tvRestartLabel);
        historySection = findViewById(R.id.historySection);
        historyList = findViewById(R.id.historyList);
        tvHistoryCount = findViewById(R.id.tvHistoryCount);

        // PROFILE
        tabProfile = findViewById(R.id.tabProfile);
        ivProfileAvatar = findViewById(R.id.ivProfileAvatar);
        tvProfileName = findViewById(R.id.tvProfileName);
        tvProfileAge = findViewById(R.id.tvProfileAge);
        btnProfilePickPhoto = findViewById(R.id.btnProfilePickPhoto);
        tvProfilePhotoAction = findViewById(R.id.tvProfilePhotoAction);
        btnProfileRemovePhoto = findViewById(R.id.btnProfileRemovePhoto);
        tilProfileFirstName = findViewById(R.id.tilProfileFirstName);
        tilProfileLastName = findViewById(R.id.tilProfileLastName);
        tilProfileAge = findViewById(R.id.tilProfileAge);
        etProfileFirstName = findViewById(R.id.etProfileFirstName);
        etProfileLastName = findViewById(R.id.etProfileLastName);
        etProfileAge = findViewById(R.id.etProfileAge);
        btnProfileSave = findViewById(R.id.btnProfileSave);
        tvProfileAttempts = findViewById(R.id.tvProfileAttempts);
        tvProfileBest = findViewById(R.id.tvProfileBest);
        tvProfileCorrect = findViewById(R.id.tvProfileCorrect);
        tvProfileAverage = findViewById(R.id.tvProfileAverage);
        rowProfileTheme = findViewById(R.id.rowProfileTheme);
        ivProfileTheme = findViewById(R.id.ivProfileTheme);
        tvProfileThemeValue = findViewById(R.id.tvProfileThemeValue);
        tvProfileThemeAction = findViewById(R.id.tvProfileThemeAction);
        rowProfileOnboarding = findViewById(R.id.rowProfileOnboarding);
        rowProfileReset = findViewById(R.id.rowProfileReset);

        // Quiz
        screenQuiz = findViewById(R.id.screenQuiz);
        linearQuiz = findViewById(R.id.linearQuiz);
        btnBack = findViewById(R.id.btnBack);
        timerBadge = findViewById(R.id.timerBadge);
        ivTimerIcon = findViewById(R.id.ivTimerIcon);
        tvTimer = findViewById(R.id.tvTimer);
        tvQuestionCounter = findViewById(R.id.tvQuestionCounter);
        tvScore = findViewById(R.id.tvScore);
        tvStreak = findViewById(R.id.tvStreak);
        progressBar = findViewById(R.id.progressBar);
        tvCategoryBadge = findViewById(R.id.tvCategoryBadge);
        questionCard = findViewById(R.id.questionCard);
        tvQuestion = findViewById(R.id.tvQuestion);
        optionsContainer = findViewById(R.id.optionsContainer);
        optionCards[0] = findViewById(R.id.optionA);
        optionCards[1] = findViewById(R.id.optionB);
        optionCards[2] = findViewById(R.id.optionC);
        optionCards[3] = findViewById(R.id.optionD);
        optionLetters[0] = findViewById(R.id.optionLetterA);
        optionLetters[1] = findViewById(R.id.optionLetterB);
        optionLetters[2] = findViewById(R.id.optionLetterC);
        optionLetters[3] = findViewById(R.id.optionLetterD);
        optionTexts[0] = findViewById(R.id.optionTextA);
        optionTexts[1] = findViewById(R.id.optionTextB);
        optionTexts[2] = findViewById(R.id.optionTextC);
        optionTexts[3] = findViewById(R.id.optionTextD);
        explanationCard = findViewById(R.id.explanationCard);
        feedbackIconWrap = findViewById(R.id.feedbackIconWrap);
        ivFeedbackIcon = findViewById(R.id.ivFeedbackIcon);
        tvFeedbackTitle = findViewById(R.id.tvFeedbackTitle);
        tvCorrectAnswerHint = findViewById(R.id.tvCorrectAnswerHint);
        tvPointsEarned = findViewById(R.id.tvPointsEarned);
        tvExplanation = findViewById(R.id.tvExplanation);
        btnNext = findViewById(R.id.btnNext);
        tvNextLabel = findViewById(R.id.tvNextLabel);
    }

    private void bindActions() {
        // Onboarding
        onboardingThemeToggle.setOnClickListener(v -> toggleTheme(v));
        onbSun.setOnClickListener(v -> setDarkMode(false, v));
        onbMoon.setOnClickListener(v -> setDarkMode(true, v));
        btnOnbNext.setOnClickListener(v -> {
            if (onboardingStep < ONB_STEP_COUNT - 1) {
                setOnboardingStep(onboardingStep + 1, true);
                screenOnboarding.post(() -> screenOnboarding.smoothScrollTo(0, 0));
            } else {
                finishOnboarding();
            }
        });
        btnOnbBack.setOnClickListener(v -> {
            if (onboardingStep > 0) {
                setOnboardingStep(onboardingStep - 1, true);
                screenOnboarding.post(() -> screenOnboarding.smoothScrollTo(0, 0));
            }
        });
        btnOnbSkip.setOnClickListener(v -> finishOnboarding());

        // Onboarding: shaxsiy ma’lumotlar bosqichi
        btnOnbPickPhoto.setOnClickListener(v -> pickProfilePhoto());
        btnOnbDetailsBack.setOnClickListener(v -> {
            hideKeyboard();
            if (onboardingReplay) {
                showMain(onboardingReturnTab, true);
            } else {
                showOnboarding(ONB_STEP_COUNT - 1, false, true);
            }
        });
        btnOnbDetailsSubmit.setOnClickListener(v -> submitOnboardingDetails());
        etOnbAge.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                submitOnboardingDetails();
                return true;
            }
            return false;
        });

        // Navigatsiya / swipe
        tabHost.setListener(new SwipeTabHost.Listener() {
            @Override
            public void onTabPositionChanged(float position) {
                if (navLockedTarget >= 0) {
                    // Nav paneldan tanlangan bo‘lim allaqachon ko‘rsatilgan; kontent o‘zi animatsiya bilan o‘tadi.
                    return;
                }
                updateNavVisual(position);
            }

            @Override
            public void onTabDragStarted() {
                // Sudrash boshlandi: indikator allaqachon pozitsiyaga ergashadi.
            }

            @Override
            public void onTabSettled(int tab) {
                onHostTabSettled(tab);
            }
        });
        bottomNav.addOnLayoutChangeListener((v, left, top, right, bottom,
                                            oldLeft, oldTop, oldRight, oldBottom) -> {
            if (currentScreen == SCREEN_MAIN && !navScrubActive && navLockedTarget < 0) {
                updateNavVisual(tabHost.getTabPosition());
            }
        });
        for (int i = 0; i < TAB_COUNT; i++) {
            final int tab = i;
            navItems[i].setOnClickListener(v -> {
                if (currentScreen != SCREEN_MAIN) {
                    return;
                }
                if (tab == currentTab && Math.abs(tabHost.getTabPosition() - tab) < 0.0005f) {
                    return;
                }
                if (navLockedTarget >= 0) {
                    // Oldingi nav tanlovi animatsiyasi davom etayotgan bo‘lsa, endi indikatorni
                    // kontent harakati boshqaradi.
                    navLockedTarget = -1;
                    if (navIndicator != null) {
                        navIndicator.animate().cancel();
                    }
                }
                selectTab(tab, true);
            });
            navItems[i].setOnTouchListener((v, ev) -> handleNavTouch(v, ev));
        }

        // HOME
        btnHomeTheme.setOnClickListener(v -> toggleTheme(v));
        btnHomeStartTest.setOnClickListener(v -> selectTab(TAB_TESTS, true));
        btnHomeAllDevice.setOnClickListener(v -> showAllDeviceInfoDialog());
        btnPagerPrev.setOnClickListener(v -> {
            if (currentPage > 0) {
                smoothScrollToPage(currentPage - 1);
            }
        });
        btnPagerNext.setOnClickListener(v -> {
            if (currentPage < PAGE_COUNT - 1) {
                smoothScrollToPage(currentPage + 1);
            }
        });

        // TESTS
        cardQuickMix.setOnClickListener(v -> startMixedQuiz());

        // NATIJA
        btnEmptyStart.setOnClickListener(v -> selectTab(TAB_TESTS, true));
        btnReviewWrong.setOnClickListener(v -> showReviewDialog());
        btnRetryWrong.setOnClickListener(v -> retryWrong());
        btnRestartCategory.setOnClickListener(v -> restartLastCategory());

        // PROFILE
        btnProfilePickPhoto.setOnClickListener(v -> pickProfilePhoto());
        btnProfileRemovePhoto.setOnClickListener(v -> removeProfilePhoto());
        btnProfileSave.setOnClickListener(v -> saveProfileFromForm());
        etProfileAge.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                saveProfileFromForm();
                return true;
            }
            return false;
        });
        rowProfileTheme.setOnClickListener(v -> toggleTheme(v));
        rowProfileOnboarding.setOnClickListener(v -> {
            onboardingReturnTab = TAB_PROFILE;
            showOnboarding(0, true, true);
        });
        rowProfileReset.setOnClickListener(v -> confirmReset());

        // Quiz
        btnBack.setOnClickListener(v -> confirmExitQuiz());
        for (int i = 0; i < optionCards.length; i++) {
            final int index = i;
            optionCards[i].setOnClickListener(v -> onOptionSelected(index));
        }
        btnNext.setOnClickListener(v -> {
            if (!answered || currentScreen != SCREEN_QUIZ || quizQuestions == null) {
                return;
            }
            if (currentQuestionIndex >= quizQuestions.size() - 1) {
                finishQuiz();
            } else {
                currentQuestionIndex++;
                loadQuestion();
            }
        });
    }

    private void setupBackNavigation() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (currentScreen == SCREEN_SPLASH) {
                    return;
                }
                if (currentScreen == SCREEN_ONBOARDING) {
                    if (onboardingDetailsMode) {
                        hideKeyboard();
                        if (onboardingReplay) {
                            showMain(onboardingReturnTab, true);
                        } else {
                            showOnboarding(ONB_STEP_COUNT - 1, false, true);
                        }
                        return;
                    }
                    if (onboardingStep > 0) {
                        setOnboardingStep(onboardingStep - 1, true);
                        screenOnboarding.post(() -> screenOnboarding.smoothScrollTo(0, 0));
                    } else if (onboardingReplay) {
                        showMain(onboardingReturnTab, true);
                    } else {
                        finish();
                    }
                    return;
                }
                if (currentScreen == SCREEN_QUIZ) {
                    confirmExitQuiz();
                    return;
                }
                if (currentTab != TAB_HOME) {
                    selectTab(TAB_HOME, true);
                } else {
                    finish();
                }
            }
        });
    }

    // =====================================================================
    //  Splash
    // =====================================================================

    private void startSplash() {
        currentScreen = SCREEN_SPLASH;
        screenSplash.setVisibility(View.VISIBLE);
        screenOnboarding.setVisibility(View.GONE);
        screenMain.setVisibility(View.GONE);
        screenQuiz.setVisibility(View.GONE);

        splashLogo.startDraw();

        tvSplashBrand.animate().cancel();
        tvSplashTagline.animate().cancel();
        tvSplashFooter.animate().cancel();
        if (splashLettersAnimator != null) {
            splashLettersAnimator.cancel();
            splashLettersAnimator = null;
        }

        View line = screenSplash.findViewById(R.id.splashLine);
        if (line != null) {
            line.animate().cancel();
            line.setScaleX(0f);
            line.setAlpha(1f);
            line.animate().scaleX(1f)
                    .setStartDelay(700).setDuration(560)
                    .setInterpolator(new DecelerateInterpolator()).start();
        }

        // Brend nomi: kattalashib, harflar orasi siqilib, pastdan ko‘tarilib chiqadi.
        tvSplashBrand.setAlpha(0f);
        tvSplashBrand.setTranslationY(dp(22));
        tvSplashBrand.setScaleX(0.9f);
        tvSplashBrand.setScaleY(0.9f);
        tvSplashBrand.setLetterSpacing(0.18f);
        tvSplashBrand.animate()
                .alpha(1f).translationY(0f).scaleX(1f).scaleY(1f)
                .setStartDelay(430).setDuration(680)
                .setInterpolator(new DecelerateInterpolator(1.6f)).start();

        // Shior: harflar orasi kengdan ixchamga yig‘iladi.
        tvSplashTagline.setAlpha(0f);
        tvSplashTagline.setTranslationY(dp(12));
        tvSplashTagline.setLetterSpacing(0.4f);
        tvSplashTagline.animate()
                .alpha(1f).translationY(0f)
                .setStartDelay(760).setDuration(600)
                .setInterpolator(new DecelerateInterpolator(1.6f)).start();

        // Pastki yozuv: yumshoq siljib paydo bo‘ladi.
        tvSplashFooter.setAlpha(0f);
        tvSplashFooter.setTranslationY(dp(10));
        tvSplashFooter.animate()
                .alpha(1f).translationY(0f)
                .setStartDelay(1140).setDuration(520)
                .setInterpolator(new DecelerateInterpolator()).start();

        splashLettersAnimator = ValueAnimator.ofFloat(0f, 1f);
        splashLettersAnimator.setStartDelay(430);
        splashLettersAnimator.setDuration(860);
        splashLettersAnimator.setInterpolator(new DecelerateInterpolator(1.6f));
        splashLettersAnimator.addUpdateListener(a -> {
            float p = (float) a.getAnimatedValue();
            if (tvSplashBrand != null) {
                tvSplashBrand.setLetterSpacing(0.18f + (0.01f - 0.18f) * p);
            }
            if (tvSplashTagline != null) {
                float tp = Math.max(0f, Math.min(1f, (p - 0.3f) / 0.7f));
                tvSplashTagline.setLetterSpacing(0.4f + (0.16f - 0.4f) * tp);
            }
        });
        splashLettersAnimator.start();

        screenSplash.removeCallbacks(splashNavigateRunnable);
        screenSplash.postDelayed(splashNavigateRunnable, SPLASH_DURATION_MS);
    }

    // =====================================================================
    //  Onboarding
    // =====================================================================

    private void showOnboarding(int step, boolean replay, boolean animate) {
        cancelTimer();
        boolean alreadyOnboarding = currentScreen == SCREEN_ONBOARDING;
        screenSplash.removeCallbacks(splashNavigateRunnable);
        screenSplash.setVisibility(View.GONE);
        screenMain.setVisibility(View.GONE);
        screenQuiz.setVisibility(View.GONE);
        screenOnboarding.setVisibility(View.VISIBLE);
        currentScreen = SCREEN_ONBOARDING;
        onboardingReplay = replay;
        onboardingDetailsMode = false;

        onbDetailsContainer.animate().cancel();
        onbDetailsContainer.setAlpha(1f);
        onbDetailsContainer.setTranslationY(0f);
        onbDetailsContainer.setVisibility(View.GONE);
        onbStepsContainer.animate().cancel();
        onbStepsContainer.setAlpha(1f);
        onbStepsContainer.setTranslationY(0f);
        onbStepsContainer.setVisibility(View.VISIBLE);

        screenOnboarding.animate().cancel();
        if (animate && !alreadyOnboarding) {
            screenOnboarding.setAlpha(0f);
            screenOnboarding.animate().alpha(1f).setDuration(240).start();
        } else {
            screenOnboarding.setAlpha(1f);
        }
        screenOnboarding.scrollTo(0, 0);

        setOnboardingStep(step, animate);
    }

    /** «Get Started» dan keyingi shaxsiy ma’lumotlar bosqichini ko‘rsatadi. */
    private void showOnboardingDetails(boolean replay, boolean animate) {
        cancelTimer();
        boolean alreadyOnboarding = currentScreen == SCREEN_ONBOARDING;
        screenSplash.removeCallbacks(splashNavigateRunnable);
        screenSplash.setVisibility(View.GONE);
        screenMain.setVisibility(View.GONE);
        screenQuiz.setVisibility(View.GONE);
        screenOnboarding.setVisibility(View.VISIBLE);
        currentScreen = SCREEN_ONBOARDING;
        onboardingReplay = replay;
        onboardingDetailsMode = true;

        onbLogo3d.setAnimated(false);
        onbStepsContainer.animate().cancel();
        onbStepsContainer.setVisibility(View.GONE);
        onbDetailsContainer.animate().cancel();
        onbDetailsContainer.setVisibility(View.VISIBLE);
        onbDetailsContainer.setAlpha(1f);
        onbDetailsContainer.setTranslationY(0f);

        if (animate) {
            if (!alreadyOnboarding) {
                screenOnboarding.setAlpha(0f);
                screenOnboarding.animate().alpha(1f).setDuration(240).start();
            } else {
                screenOnboarding.setAlpha(1f);
            }
            onbDetailsContainer.setAlpha(0f);
            onbDetailsContainer.setTranslationY(dp(14));
            onbDetailsContainer.animate().alpha(1f).translationY(0f)
                    .setDuration(260).start();
        } else {
            screenOnboarding.setAlpha(1f);
        }
        screenOnboarding.scrollTo(0, 0);

        prefillOnbDetailsFields();
        clearOnbErrors();
        refreshAvatarViews();
        tvOnbPickPhotoLabel.setText(R.string.onb_details_photo_pick);
    }

    private void setOnboardingStep(int step, boolean animate) {
        onboardingStep = Math.max(0, Math.min(ONB_STEP_COUNT - 1, step));

        tvOnbKicker.setText(ONB_KICKERS[onboardingStep]);
        tvOnbTitle.setText(ONB_TITLES[onboardingStep]);
        tvOnbDesc.setText(ONB_DESCS[onboardingStep]);

        View[] heroes = {onbHero1, onbHero2, onbHero3};
        for (int i = 0; i < heroes.length; i++) {
            View hero = heroes[i];
            hero.animate().cancel();
            if (i == onboardingStep) {
                hero.setVisibility(View.VISIBLE);
                if (animate) {
                    hero.setAlpha(0f);
                    hero.setTranslationY(dp(16));
                    hero.animate().alpha(1f).translationY(0f).setDuration(280).start();
                } else {
                    hero.setAlpha(1f);
                    hero.setTranslationY(0f);
                }
            } else {
                hero.setVisibility(View.GONE);
            }
        }

        View[] dots = {onbDot1, onbDot2, onbDot3};
        for (int i = 0; i < dots.length; i++) {
            dots[i].setSelected(i == onboardingStep);
        }

        boolean last = onboardingStep == ONB_STEP_COUNT - 1;
        tvOnbNextLabel.setText(last ? R.string.onb_start : R.string.onb_next);
        btnOnbBack.setVisibility(onboardingStep > 0 ? View.VISIBLE : View.GONE);
        btnOnbSkip.setVisibility(last ? View.GONE : View.VISIBLE);

        if (animate) {
            animateTextIn(tvOnbKicker, 0);
            animateTextIn(tvOnbTitle, 30);
            animateTextIn(tvOnbDesc, 60);
        } else {
            resetTextAnimation(tvOnbKicker);
            resetTextAnimation(tvOnbTitle);
            resetTextAnimation(tvOnbDesc);
        }

        onbLogo3d.setAnimated(onboardingStep == 0 && currentScreen == SCREEN_ONBOARDING);
    }

    private void animateTextIn(View v, int delay) {
        v.animate().cancel();
        v.setAlpha(0f);
        v.setTranslationY(dp(10));
        v.animate().alpha(1f).translationY(0f)
                .setStartDelay(delay).setDuration(230).start();
    }

    private void resetTextAnimation(View v) {
        v.animate().cancel();
        v.setAlpha(1f);
        v.setTranslationY(0f);
    }

    private void finishOnboarding() {
        prefs.edit().putBoolean(KEY_ONBOARDING_DONE, true).apply();
        if (onboardingReplay) {
            int target = onboardingReturnTab;
            onboardingReplay = false;
            showMain(target, true);
        } else if (!hasProfile()) {
            // «Get Started» tugagach, birinchi ishga tushirishda ism, familiya va yosh so‘raladi.
            showOnboardingDetails(false, true);
        } else {
            showMain(TAB_HOME, true);
        }
    }

    private void prefillOnbDetailsFields() {
        setTextIfChanged(etOnbFirstName, prefs.getString(KEY_FIRST_NAME, ""));
        setTextIfChanged(etOnbLastName, prefs.getString(KEY_LAST_NAME, ""));
        int age = prefs.getInt(KEY_AGE, -1);
        setTextIfChanged(etOnbAge, age >= AGE_MIN ? String.valueOf(age) : "");
    }

    private void clearOnbErrors() {
        tilOnbFirstName.setError(null);
        tilOnbLastName.setError(null);
        tilOnbAge.setError(null);
    }

    private void submitOnboardingDetails() {
        String first = normalizeName(textOf(etOnbFirstName));
        String last = normalizeName(textOf(etOnbLastName));
        int age = parseAge(textOf(etOnbAge));
        if (!validateProfileFields(tilOnbFirstName, tilOnbLastName, tilOnbAge, first, last, age)) {
            return;
        }
        saveProfilePrefs(first, last, age);
        hideKeyboard();
        onboardingDetailsMode = false;
        onboardingReplay = false;
        updateProfileFields();
        updateProfileHeader();
        updateHomeGreeting();
        showMain(TAB_HOME, true);
    }

    // ------------------------------------------------------------------
    //  Shaxsiy ma’lumotlarni tekshirish va saqlash
    // ------------------------------------------------------------------

    private boolean validateProfileFields(TextInputLayout firstTil, TextInputLayout lastTil,
                                          TextInputLayout ageTil, String first, String last, int age) {
        firstTil.setError(null);
        lastTil.setError(null);
        ageTil.setError(null);
        boolean ok = true;
        if (first.isEmpty() || first.length() < NAME_MIN_LENGTH) {
            firstTil.setError(getString(R.string.err_first_name_empty));
            ok = false;
        } else if (first.length() > NAME_MAX_LENGTH || !isValidNameChars(first)) {
            firstTil.setError(getString(R.string.err_first_name_chars));
            ok = false;
        }
        if (last.isEmpty() || last.length() < NAME_MIN_LENGTH) {
            lastTil.setError(getString(R.string.err_last_name_empty));
            ok = false;
        } else if (last.length() > NAME_MAX_LENGTH || !isValidNameChars(last)) {
            lastTil.setError(getString(R.string.err_last_name_chars));
            ok = false;
        }
        if (age < AGE_MIN || age > AGE_MAX) {
            ageTil.setError(getString(R.string.err_age_invalid));
            ok = false;
        }
        return ok;
    }

    private void saveProfilePrefs(String first, String last, int age) {
        prefs.edit()
                .putString(KEY_FIRST_NAME, first)
                .putString(KEY_LAST_NAME, last)
                .putInt(KEY_AGE, age)
                .apply();
    }

    private boolean hasProfile() {
        String first = normalizeName(prefs.getString(KEY_FIRST_NAME, ""));
        String last = normalizeName(prefs.getString(KEY_LAST_NAME, ""));
        int age = prefs.getInt(KEY_AGE, -1);
        return first.length() >= NAME_MIN_LENGTH && first.length() <= NAME_MAX_LENGTH
                && isValidNameChars(first)
                && last.length() >= NAME_MIN_LENGTH && last.length() <= NAME_MAX_LENGTH
                && isValidNameChars(last)
                && age >= AGE_MIN && age <= AGE_MAX;
    }

    private String normalizeName(String raw) {
        if (raw == null) {
            return "";
        }
        return raw.trim().replaceAll("\\s+", " ");
    }

    private boolean isValidNameChars(String value) {
        if (value == null || value.isEmpty()) {
            return false;
        }
        boolean hasLetter = false;
        for (int i = 0; i < value.length(); ) {
            int cp = value.codePointAt(i);
            i += Character.charCount(cp);
            if (Character.isLetter(cp)) {
                hasLetter = true;
            } else if (cp == ' ' || cp == '\'' || cp == '‘' || cp == '’'
                    || cp == '-' || cp == 'ʻ' || cp == 'ʼ') {
                // Ruxsat etilgan ajratgichlar.
            } else {
                return false;
            }
        }
        return hasLetter;
    }

    private int parseAge(String raw) {
        if (raw == null) {
            return -1;
        }
        String s = raw.trim();
        if (s.isEmpty() || s.length() > 3) {
            return -1;
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                return -1;
            }
        }
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private String textOf(EditText editText) {
        if (editText == null || editText.getText() == null) {
            return "";
        }
        return editText.getText().toString();
    }

    private void setTextIfChanged(EditText editText, String value) {
        if (editText == null) {
            return;
        }
        String safe = value == null ? "" : value;
        if (!textOf(editText).equals(safe)) {
            editText.setText(safe);
            editText.setSelection(safe.length());
        }
    }

    private void hideKeyboard() {
        View focus = getCurrentFocus();
        if (focus != null) {
            InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.hideSoftInputFromWindow(focus.getWindowToken(), 0);
            }
            focus.clearFocus();
        }
    }

    // =====================================================================
    //  Asosiy ekran va tablar
    // =====================================================================

    private void showMain(int tab, boolean animate) {
        cancelTimer();
        if (screenQuiz != null) {
            screenQuiz.animate().cancel();
        }
        screenSplash.removeCallbacks(splashNavigateRunnable);
        screenSplash.setVisibility(View.GONE);
        screenOnboarding.setVisibility(View.GONE);
        screenQuiz.setVisibility(View.GONE);
        screenMain.setVisibility(View.VISIBLE);
        currentScreen = SCREEN_MAIN;
        onboardingReplay = false;
        onboardingDetailsMode = false;
        if (onbLogo3d != null) {
            onbLogo3d.setAnimated(false);
        }

        // Birinchi ochilishda sahifalar joyida almashadi; ekran o‘zi yumshoq paydo bo‘ladi.
        editTab(tab, false);

        screenMain.animate().cancel();
        if (animate) {
            screenMain.setAlpha(0f);
            screenMain.setTranslationY(dp(14));
            screenMain.animate().alpha(1f).translationY(0f).setDuration(260).start();
        } else {
            screenMain.setAlpha(1f);
            screenMain.setTranslationY(0f);
        }
    }

    /** Tabni tanlaydi (allaqachon SCREEN_MAIN ko‘rinayotgan bo‘lishi kerak). */
    private void selectTab(int tab, boolean animate) {
        if (currentScreen != SCREEN_MAIN) {
            return;
        }
        editTab(tab, animate);
    }

    private void editTab(int tab, boolean animate) {
        if (tab < 0 || tab >= TAB_COUNT) {
            tab = TAB_HOME;
        }
        currentTab = tab;
        if (tabHost.getPageCount() == 0) {
            return;
        }
        boolean shouldAnimate = animate && tabHost.getWidth() > 0
                && Math.abs(tabHost.getTabPosition() - tab) > 0.0005f;
        tabHost.selectTab(tab, shouldAnimate);
        if (!shouldAnimate) {
            updateNavVisual(tab);
        }
    }

    /** SwipeTabHost yangi tabga qat’iy o‘rnashganda chaqiriladi. */
    private void onHostTabSettled(int tab) {
        if (tab < 0 || tab >= TAB_COUNT) {
            tab = TAB_HOME;
        }
        navLockedTarget = -1;
        currentTab = tab;
        for (int i = 0; i < TAB_COUNT; i++) {
            boolean selected = i == tab;
            if (navItems[i].isSelected() != selected) {
                navItems[i].setSelected(selected);
            }
        }
        syncNavIndicator(tab);
        if (currentScreen == SCREEN_MAIN) {
            if (tab == TAB_NATIJA) {
                refreshNatija();
            } else if (tab == TAB_PROFILE) {
                refreshProfile();
            }
        }
    }

    private float navSlotWidth() {
        float available = bottomNav.getWidth() - bottomNav.getPaddingLeft() - bottomNav.getPaddingRight();
        if (available <= 0f) {
            return Math.max(1f, dp(72));
        }
        return available / TAB_COUNT;
    }

    private void syncNavIndicator(float position) {
        if (navIndicator == null) {
            return;
        }
        navIndicator.animate().cancel();
        float slot = navSlotWidth();
        int width = Math.round(slot);
        ViewGroup.LayoutParams lp = navIndicator.getLayoutParams();
        if (lp != null && lp.width != width) {
            lp.width = width;
            navIndicator.setLayoutParams(lp);
        }
        navIndicator.setTranslationX(position * slot);
    }

    /** Barmoqni pastki menyu bo‘ylab sudraganda indikator va tanlangan bandni yangilaydi. */
    private void updateNavVisual(float position) {
        if (currentScreen == SCREEN_MAIN) {
            int nearest = Math.max(0, Math.min(TAB_COUNT - 1, Math.round(position)));
            for (int i = 0; i < TAB_COUNT; i++) {
                boolean selected = i == nearest;
                if (navItems[i].isSelected() != selected) {
                    navItems[i].setSelected(selected);
                }
            }
        }
        syncNavIndicator(position);
    }

    /** Pastki menyu indikatorini joriy tanlangan bo‘limga ravon qaytaradi. */
    private void settleNavToCurrent() {
        if (currentScreen != SCREEN_MAIN || navIndicator == null) {
            return;
        }
        for (int i = 0; i < TAB_COUNT; i++) {
            navItems[i].setSelected(i == currentTab);
        }
        navIndicator.animate().cancel();
        float slot = navSlotWidth();
        int width = Math.round(slot);
        ViewGroup.LayoutParams lp = navIndicator.getLayoutParams();
        if (lp != null && lp.width != width) {
            lp.width = width;
            navIndicator.setLayoutParams(lp);
        }
        navIndicator.animate()
                .translationX(currentTab * slot)
                .setDuration(220)
                .setInterpolator(new DecelerateInterpolator())
                .start();
    }

    /**
     * Pastki menyu bandini bosib ushlab chapga/o‘ngga surish (iOS uslubi): faqat
     * indikator va bo‘lim yorliqlari barmoqni kuzatadi, tepadagi kontent joyida
     * qotib turadi. Qo‘yib yuborilganda tanlangan bo‘limga o‘tiladi va kontent
     * bir marta animatsiya bilan almashadi; boshqa bo‘limga o‘tilmasa indikator
     * joriy bo‘limga qaytadi.
     */
    private boolean handleNavTouch(View v, MotionEvent ev) {
        if (currentScreen != SCREEN_MAIN) {
            return false;
        }
        switch (ev.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
                navDownRawX = ev.getRawX();
                navDownRawY = ev.getRawY();
                navScrubActive = false;
                navScrubStartPos = currentTab;
                navScrubPosition = currentTab;
                recycleNavVelocity();
                navVelocityTracker = VelocityTracker.obtain();
                navVelocityTracker.addMovement(ev);
                return false;

            case MotionEvent.ACTION_MOVE: {
                if (navVelocityTracker != null) {
                    navVelocityTracker.addMovement(ev);
                }
                float dx = ev.getRawX() - navDownRawX;
                float dy = ev.getRawY() - navDownRawY;
                if (!navScrubActive) {
                    if (Math.abs(dx) > navTouchSlop && Math.abs(dx) > Math.abs(dy) * 1.1f) {
                        navScrubActive = true;
                        navLockedTarget = -1;
                        navScrubStartPos = currentTab;
                        v.setPressed(false);
                        if (navIndicator != null) {
                            navIndicator.animate().cancel();
                        }
                        if (v.getParent() != null) {
                            v.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                    } else {
                        return false;
                    }
                }
                float slot = navSlotWidth();
                navScrubPosition = Math.max(0f, Math.min(TAB_COUNT - 1f,
                        navScrubStartPos + dx / slot));
                // Faqat navbar ko‘rinishi yangilanadi — kontent joyida qoladi.
                updateNavVisual(navScrubPosition);
                return true;
            }

            case MotionEvent.ACTION_UP:
                if (navScrubActive) {
                    float velocityX = 0f;
                    if (navVelocityTracker != null) {
                        navVelocityTracker.addMovement(ev);
                        navVelocityTracker.computeCurrentVelocity(1000);
                        velocityX = navVelocityTracker.getXVelocity();
                    }
                    navScrubActive = false;
                    recycleNavVelocity();
                    v.setPressed(false);
                    if (v.getParent() != null) {
                        v.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    float slot = Math.max(1f, navSlotWidth());
                    float projected = navScrubPosition + (velocityX / slot) * 0.055f;
                    int target = Math.max(0, Math.min(TAB_COUNT - 1, Math.round(projected)));
                    if (target != currentTab) {
                        // Navbar tanlangan bo‘limni darhol ko‘rsatadi, kontent esa animatsiya bilan o‘tadi.
                        navLockedTarget = target;
                        for (int i = 0; i < TAB_COUNT; i++) {
                            navItems[i].setSelected(i == target);
                        }
                        if (navIndicator != null) {
                            navIndicator.animate().cancel();
                            navIndicator.animate()
                                    .translationX(target * slot)
                                    .setDuration(190)
                                    .setInterpolator(new DecelerateInterpolator())
                                    .start();
                        }
                        selectTab(target, true);
                    } else {
                        settleNavToCurrent();
                    }
                    return true;
                }
                recycleNavVelocity();
                return false;

            case MotionEvent.ACTION_CANCEL:
                if (navScrubActive) {
                    navScrubActive = false;
                    recycleNavVelocity();
                    v.setPressed(false);
                    if (v.getParent() != null) {
                        v.getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    settleNavToCurrent();
                    return true;
                }
                recycleNavVelocity();
                return false;

            default:
                return false;
        }
    }

    private void recycleNavVelocity() {
        if (navVelocityTracker != null) {
            navVelocityTracker.recycle();
            navVelocityTracker = null;
        }
    }

    // =====================================================================
    //  HOME: qurilma pasporti
    // =====================================================================

    private void registerBatteryReceiver() {
        try {
            ContextCompat.registerReceiver(this, batteryReceiver,
                    new IntentFilter(Intent.ACTION_BATTERY_CHANGED),
                    ContextCompat.RECEIVER_NOT_EXPORTED);
        } catch (Exception ignored) {
        }
    }

    private void unregisterBatteryReceiver() {
        try {
            unregisterReceiver(batteryReceiver);
        } catch (Exception ignored) {
        }
    }

    private void refreshDeviceInfo() {
        DeviceInfo info = DeviceInfo.collect(this);
        deviceInfo = info;

        tvHomeGreeting.setText(getString(R.string.home_greeting, greetingName(info.deviceName)));
        tvDeviceName.setText(info.deviceName);
        tvDeviceManufacturer.setText(getString(R.string.device_manufacturer,
                info.manufacturer, info.model));
        tvDeviceChip.setText(getString(R.string.device_android_chip, info.androidVersion));
        tvDeviceAndroidRow.setText(getString(R.string.device_android_row, info.androidVersion));
        tvDeviceCodeRow.setText(info.deviceCode);
        tvDeviceProductRow.setText(info.product);

        // Operativ xotira
        tvRamTotal.setText(DeviceInfo.formatBytes(info.ramTotal));
        tvRamSub.setText(getString(R.string.usage_sub, info.ramUsedPercent,
                DeviceInfo.formatBytes(info.ramAvailable)));
        pbRam.setProgress(info.ramUsedPercent, true);
        tvRamTotalRow.setText(DeviceInfo.formatBytes(info.ramTotal));
        tvRamAvailRow.setText(DeviceInfo.formatBytes(info.ramAvailable));
        tvRamUsedRow.setText(DeviceInfo.formatBytes(
                Math.max(0L, info.ramTotal - info.ramAvailable)));

        // Doimiy xotira
        tvStorageTotal.setText(DeviceInfo.formatBytes(info.storageTotal));
        tvStorageSub.setText(getString(R.string.usage_sub, info.storageUsedPercent,
                DeviceInfo.formatBytes(info.storageAvailable)));
        pbStorage.setProgress(info.storageUsedPercent, true);
        tvStorageTotalRow.setText(DeviceInfo.formatBytes(info.storageTotal));
        tvStorageAvailRow.setText(DeviceInfo.formatBytes(info.storageAvailable));
        tvStorageUsedRow.setText(DeviceInfo.formatBytes(
                Math.max(0L, info.storageTotal - info.storageAvailable)));

        // Batareya
        tvBatteryLevel.setText(info.batteryPercent + "%");
        tvBatterySub.setText(getString(info.charging
                        ? R.string.battery_sub_charging : R.string.battery_sub_discharging,
                info.cpuCores));
        pbBattery.setProgress(info.batteryPercent, true);
        tvBatteryStatusRow.setText(info.charging
                ? R.string.battery_status_charging : R.string.battery_status_discharging);
        tvBatteryTempRow.setText(info.batteryTemp);
        tvBatteryVoltageRow.setText(info.batteryVoltage);

        // Protsessor
        tvCpuCores.setText(getString(R.string.cpu_cores_value, info.cpuCores));
        tvCpuSub.setText(getString(R.string.cpu_sub, info.cpuArch, info.cpuBits, info.cpuCores));
        tvCpuChip.setText(info.cpuAbi);
        tvCpuArchRow.setText(info.cpuArch);
        tvCpuHardwareRow.setText(info.cpuHardware);
        tvCpuAbiRow.setText(info.cpuAbi);

        // Ekran
        tvDisplayRes.setText(info.displayResolution);
        tvDisplaySub.setText(info.displayDensityName);
        tvDisplayRefreshChip.setText(info.displayRefreshRate);
        tvDisplayWidthRow.setText(getString(R.string.px_value, info.displayWidth));
        tvDisplayHeightRow.setText(getString(R.string.px_value, info.displayHeight));
        tvDisplayDensityRow.setText(getString(R.string.dpi_value, info.displayDensityDpi));

        // Tarmoq
        tvNetworkType.setText(info.networkType);
        tvNetworkSub.setText(info.networkState);
        tvNetworkChip.setText(info.networkVpn
                ? R.string.network_vpn_on
                : (info.networkAvailable ? R.string.network_active : R.string.network_offline));
        tvNetworkTypeRow.setText(info.networkType);
        tvNetworkInternetRow.setText(info.networkState);
        tvNetworkVpnRow.setText(info.networkVpn
                ? R.string.network_vpn_on_row : R.string.network_vpn_off_row);

        // Tizim va til
        tvSystemLanguage.setText(info.languageName);
        tvSystemSub.setText(getString(R.string.system_sub, info.localeDisplay, info.timeZoneId));
        tvSystemPatchChip.setText(getString(R.string.system_patch_chip, info.securityPatch));
        tvSystemLangRow.setText(info.localeDisplay);
        tvSystemRegionRow.setText(info.regionName);
        tvSystemTimezoneRow.setText(info.timeZoneId);
    }

    // ---------- Barcha qurilma ma'lumotlari dialogi ----------

    private void showAllDeviceInfoDialog() {
        final LinearLayout container = new LinearLayout(uiContext);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(dp(20), dp(2), dp(20), dp(10));
        bindAllDeviceInfo(container, deviceInfo != null ? deviceInfo : DeviceInfo.collect(this));

        final ScrollView scroll = new ScrollView(uiContext);
        scroll.setClipToPadding(false);
        scroll.setVerticalScrollBarEnabled(true);
        int screenHeight = getResources().getDisplayMetrics().heightPixels;
        int scrollHeight = Math.max(dp(220),
                Math.min(dp(440), Math.round(screenHeight * 0.55f)));
        scroll.setLayoutParams(new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, scrollHeight));
        scroll.addView(container, new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        final AlertDialog dialog = new MaterialAlertDialogBuilder(uiContext)
                .setTitle(R.string.all_device_title)
                .setView(scroll)
                .setNegativeButton(R.string.all_device_refresh, null)
                .setPositiveButton(R.string.close, null)
                .show();

        Button btnRefresh = dialog.getButton(DialogInterface.BUTTON_NEGATIVE);
        if (btnRefresh != null) {
            btnRefresh.setOnClickListener(v -> {
                refreshDeviceInfo();
                DeviceInfo fresh = deviceInfo != null ? deviceInfo : DeviceInfo.collect(this);
                container.removeAllViews();
                bindAllDeviceInfo(container, fresh);
                scroll.scrollTo(0, 0);
                Toast.makeText(this, R.string.all_device_refreshed, Toast.LENGTH_SHORT).show();
            });
        }
    }

    private void bindAllDeviceInfo(LinearLayout container, DeviceInfo info) {
        TextView subtitle = new TextView(uiContext);
        subtitle.setText(R.string.all_device_subtitle);
        subtitle.setTextColor(color(R.color.text_secondary));
        subtitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        subtitle.setPadding(0, 0, 0, dp(2));
        container.addView(subtitle);

        TextView updated = new TextView(uiContext);
        updated.setText(getString(R.string.all_device_updated,
                new SimpleDateFormat("dd.MM.yyyy  •  HH:mm:ss", Locale.getDefault()).format(new Date())));
        updated.setTextColor(color(R.color.text_muted));
        updated.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        updated.setPadding(0, 0, 0, dp(2));
        container.addView(updated);

        // Qurilma
        addDeviceGroup(container, R.string.ad_group_device);
        addDeviceRow(container, R.string.ad_device_name, info.deviceName);
        addDeviceRow(container, R.string.ad_manufacturer, info.manufacturer);
        addDeviceRow(container, R.string.ad_model, info.model);
        addDeviceRow(container, R.string.ad_device_code, info.deviceCode);
        addDeviceRow(container, R.string.ad_product, info.product);
        addDeviceRow(container, R.string.ad_android_version,
                getString(R.string.device_android_row, info.androidVersion));

        // Xotira
        addDeviceGroup(container, R.string.ad_group_memory);
        addDeviceRow(container, R.string.ad_ram_total, DeviceInfo.formatBytes(info.ramTotal));
        addDeviceRow(container, R.string.ad_ram_available, DeviceInfo.formatBytes(info.ramAvailable));
        addDeviceRow(container, R.string.ad_ram_used,
                DeviceInfo.formatBytes(Math.max(0L, info.ramTotal - info.ramAvailable)));
        addDeviceRow(container, R.string.ad_ram_percent,
                getString(R.string.ad_percent_value, info.ramUsedPercent));
        addDeviceRow(container, R.string.ad_storage_total, DeviceInfo.formatBytes(info.storageTotal));
        addDeviceRow(container, R.string.ad_storage_available,
                DeviceInfo.formatBytes(info.storageAvailable));
        addDeviceRow(container, R.string.ad_storage_used,
                DeviceInfo.formatBytes(Math.max(0L, info.storageTotal - info.storageAvailable)));
        addDeviceRow(container, R.string.ad_storage_percent,
                getString(R.string.ad_percent_value, info.storageUsedPercent));

        // Batareya
        addDeviceGroup(container, R.string.ad_group_battery);
        addDeviceRow(container, R.string.ad_battery_level,
                getString(R.string.ad_percent_value, info.batteryPercent));
        addDeviceRow(container, R.string.ad_battery_status,
                getString(info.charging ? R.string.battery_status_charging
                        : R.string.battery_status_discharging));
        addDeviceRow(container, R.string.ad_battery_health, info.batteryHealth);
        addDeviceRow(container, R.string.ad_battery_temp, info.batteryTemp);
        addDeviceRow(container, R.string.ad_battery_voltage, info.batteryVoltage);
        addDeviceRow(container, R.string.ad_battery_tech, info.batteryTech);

        // Protsessor
        addDeviceGroup(container, R.string.ad_group_cpu);
        addDeviceRow(container, R.string.ad_cpu_cores,
                getString(R.string.cpu_cores_value, info.cpuCores));
        addDeviceRow(container, R.string.ad_cpu_arch, info.cpuArch);
        addDeviceRow(container, R.string.ad_cpu_abi, info.cpuAbi);
        addDeviceRow(container, R.string.ad_cpu_hardware, info.cpuHardware);
        addDeviceRow(container, R.string.ad_cpu_bits,
                getString(R.string.ad_bits_value, info.cpuBits));

        // Ekran
        addDeviceGroup(container, R.string.ad_group_display);
        addDeviceRow(container, R.string.ad_display_resolution, info.displayResolution);
        addDeviceRow(container, R.string.ad_display_width,
                getString(R.string.px_value, info.displayWidth));
        addDeviceRow(container, R.string.ad_display_height,
                getString(R.string.px_value, info.displayHeight));
        addDeviceRow(container, R.string.ad_display_density,
                getString(R.string.dpi_value, info.displayDensityDpi));
        addDeviceRow(container, R.string.ad_display_density_name, info.displayDensityName);
        addDeviceRow(container, R.string.ad_display_refresh, info.displayRefreshRate);

        // Tarmoq
        addDeviceGroup(container, R.string.ad_group_network);
        addDeviceRow(container, R.string.ad_network_type, info.networkType);
        addDeviceRow(container, R.string.ad_network_state, info.networkState);
        addDeviceRow(container, R.string.ad_network_vpn,
                getString(info.networkVpn ? R.string.network_vpn_on_row
                        : R.string.network_vpn_off_row));
        addDeviceRow(container, R.string.ad_network_available,
                getString(info.networkAvailable ? R.string.ad_available : R.string.ad_unavailable));

        // Tizim, til va vaqt
        addDeviceGroup(container, R.string.ad_group_system);
        addDeviceRow(container, R.string.ad_language, info.languageName);
        addDeviceRow(container, R.string.ad_region, info.regionName);
        addDeviceRow(container, R.string.ad_locale, info.localeDisplay);
        addDeviceRow(container, R.string.ad_timezone, info.timeZoneId);
        addDeviceRow(container, R.string.ad_security_patch, info.securityPatch);

        TextView note = new TextView(uiContext);
        note.setText(R.string.all_device_note);
        note.setTextColor(color(R.color.text_muted));
        note.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        note.setLineSpacing(dp(2), 1f);
        note.setPadding(0, dp(14), 0, dp(4));
        container.addView(note);
    }

    private void addDeviceGroup(LinearLayout container, int titleRes) {
        TextView title = new TextView(uiContext);
        title.setText(titleRes);
        title.setTextColor(color(R.color.text_primary));
        title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        title.setLetterSpacing(0.09f);
        title.setTypeface(Typeface.create("sans-serif-bold", Typeface.BOLD));
        title.setPadding(0, dp(16), 0, dp(4));
        container.addView(title);
    }

    private void addDeviceRow(LinearLayout container, int labelRes, String value) {
        LinearLayout row = new LinearLayout(uiContext);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, dp(7), 0, dp(7));

        TextView label = new TextView(uiContext);
        label.setText(labelRes);
        label.setTextColor(color(R.color.text_secondary));
        label.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        label.setLineSpacing(dp(1), 1f);
        LinearLayout.LayoutParams labelLp = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        labelLp.setMarginEnd(dp(12));
        row.addView(label, labelLp);

        TextView tvValue = new TextView(uiContext);
        String clean = value == null ? "" : value.trim();
        if (clean.isEmpty()) {
            clean = getString(R.string.ad_empty);
        }
        tvValue.setText(clean);
        tvValue.setTextColor(color(R.color.text_primary));
        tvValue.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        tvValue.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        tvValue.setGravity(Gravity.END);
        tvValue.setLineSpacing(dp(1), 1f);
        tvValue.setMaxWidth(dp(150));
        row.addView(tvValue, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        container.addView(row);

        View line = new View(uiContext);
        line.setBackgroundColor(color(R.color.stroke_light));
        LinearLayout.LayoutParams lineLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, Math.max(1, dp(1)));
        container.addView(line, lineLp);
    }

    // ---------- Gorizontal pager ----------

    private void configurePager() {
        int viewport = devicePager.getWidth();
        if (viewport <= 0) {
            // Layoutdan oldin: ekran kengligidan 20dp+20dp ichki chekinishni ayiramiz.
            viewport = Math.max(1, getResources().getDisplayMetrics().widthPixels - dp(40));
        }
        pagerViewport = viewport;
        int gap = dp(12);
        // Ixcham karta: keyingi karta chetidan bir oz ko‘rinib turadi.
        int cardWidth = Math.max(dp(220), Math.min(viewport - dp(44), dp(410)));
        pagerStep = cardWidth + gap;

        pagerContainer.setPadding(0, 0, dp(6), 0);
        for (MaterialCardView card : pagerCards) {
            ViewGroup.LayoutParams lp = card.getLayoutParams();
            lp.width = cardWidth;
            if (lp instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) lp).setMarginEnd(gap);
            }
            card.setLayoutParams(lp);
        }

        devicePager.setOnScrollChangeListener((v, scrollX, scrollY, oldScrollX, oldScrollY) -> {
            if (pagerStep <= 0 || scrollX == oldScrollX) {
                return;
            }
            if (snapping) {
                // Programmatic smooth scroll davom etayotgan bo‘lsa, to‘xtashini kutamiz.
                devicePager.removeCallbacks(settleRunnable);
                devicePager.postDelayed(settleRunnable, 130);
                return;
            }
            int nearest = Math.max(0, Math.min(PAGE_COUNT - 1,
                    Math.round(scrollX / (float) pagerStep)));
            if (nearest != currentPage) {
                updatePagerUi(nearest, true);
            }
            devicePager.removeCallbacks(snapRunnable);
            devicePager.postDelayed(snapRunnable, 140);
        });

        devicePager.setOnTouchListener((v, event) -> {
            if (event.getActionMasked() == MotionEvent.ACTION_DOWN) {
                snapping = false;
                devicePager.removeCallbacks(snapRunnable);
                devicePager.removeCallbacks(settleRunnable);
            }
            return false;
        });

        if (currentPage < 0 || currentPage >= PAGE_COUNT) {
            currentPage = 0;
        }
        updatePagerUi(currentPage, false);
    }

    private void updatePagerUi(int page, boolean animate) {
        currentPage = Math.max(0, Math.min(PAGE_COUNT - 1, page));
        for (int i = 0; i < pagerDots.length; i++) {
            boolean selected = i == currentPage;
            pagerDots[i].setSelected(selected);
            pagerDots[i].animate().cancel();
            if (animate) {
                pagerDots[i].animate()
                        .scaleX(selected ? 1.35f : 1f)
                        .scaleY(selected ? 1.35f : 1f)
                        .setDuration(160).start();
            } else {
                pagerDots[i].setScaleX(selected ? 1.35f : 1f);
                pagerDots[i].setScaleY(selected ? 1.35f : 1f);
            }
        }
        tvPagerCount.setText(getString(R.string.pager_count, currentPage + 1));
        tvPagerHint.setText(PAGER_HINT_RES[currentPage]);
        btnPagerPrev.setAlpha(currentPage > 0 ? 1f : 0.35f);
        btnPagerNext.setAlpha(currentPage < PAGE_COUNT - 1 ? 1f : 0.35f);
    }

    private void setPagerPageImmediate(int page) {
        if (pagerStep <= 0) {
            return;
        }
        page = Math.max(0, Math.min(PAGE_COUNT - 1, page));
        snapping = true;
        devicePager.removeCallbacks(snapRunnable);
        devicePager.removeCallbacks(settleRunnable);
        devicePager.scrollTo(page * pagerStep, 0);
        updatePagerUi(page, false);
        snapping = false;
    }

    private void smoothScrollToPage(int page) {
        if (pagerStep <= 0) {
            return;
        }
        page = Math.max(0, Math.min(PAGE_COUNT - 1, page));
        snapping = true;
        updatePagerUi(page, true);
        devicePager.removeCallbacks(snapRunnable);
        devicePager.removeCallbacks(settleRunnable);
        int targetX = page * pagerStep;
        if (devicePager.getScrollX() != targetX) {
            devicePager.smoothScrollTo(targetX, 0);
            // Xavfsizlik uchun zaxira taymer: harakat to‘xtashi bilan qayta rejalashtiriladi.
            devicePager.postDelayed(settleRunnable, 900);
        } else {
            snapping = false;
        }
    }

    // =====================================================================
    //  TESTS
    // =====================================================================

    private void buildTestsList() {
        testsList.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(uiContext);
        for (String category : QuizData.CATEGORIES) {
            View row = inflater.inflate(R.layout.item_test_category, testsList, false);
            ImageView icon = row.findViewById(R.id.ivCatIcon);
            TextView name = row.findViewById(R.id.tvCatName);
            TextView meta = row.findViewById(R.id.tvCatMeta);
            TextView topics = row.findViewById(R.id.tvCatTopics);
            TextView count = row.findViewById(R.id.tvCatCount);

            List<Question> categoryQuestions = QuizData.getQuestionsByCategory(category);
            int easy = 0;
            int medium = 0;
            int hard = 0;
            LinkedHashSet<String> topicSet = new LinkedHashSet<>();
            for (Question q : categoryQuestions) {
                topicSet.add(q.getTopic());
                if (QuizData.DIFF_EASY.equals(q.getDifficulty())) {
                    easy++;
                } else if (QuizData.DIFF_MEDIUM.equals(q.getDifficulty())) {
                    medium++;
                } else {
                    hard++;
                }
            }

            icon.setImageResource(categoryIcon(category));
            name.setText(category);
            meta.setText(getString(R.string.cat_meta, easy, medium, hard));

            StringBuilder sb = new StringBuilder();
            int shown = 0;
            for (String topic : topicSet) {
                if (shown >= 3) {
                    break;
                }
                if (shown > 0) {
                    sb.append("  •  ");
                }
                sb.append(topic);
                shown++;
            }
            if (topicSet.size() > 3) {
                sb.append("  …");
            }
            topics.setText(sb.toString());

            count.setText(getString(R.string.cat_count_pill, categoryQuestions.size()));
            row.setContentDescription(category + ", " + categoryQuestions.size() + " savol");
            row.setOnClickListener(v ->
                    startQuiz(QuizData.getQuestionsByCategory(category), category, true));
            testsList.addView(row);
        }
    }

    private void startMixedQuiz() {
        List<Question> all = QuizData.getAllQuestions();
        Collections.shuffle(all);
        int take = Math.min(MIXED_QUESTION_COUNT, all.size());
        if (take <= 0) {
            return;
        }
        List<Question> picked = new ArrayList<>(all.subList(0, take));
        startQuiz(picked, getString(R.string.mixed_test_title), true);
    }

    private boolean isMixedLabel(String label) {
        return getString(R.string.mixed_test_title).equals(label)
                || QuizData.CATEGORY_ALL.equals(label);
    }

    private int categoryIcon(String category) {
        if (QuizData.CATEGORY_JAVA.equals(category)) {
            return R.drawable.ic_fav_java;
        }
        if (QuizData.CATEGORY_PYTHON.equals(category)) {
            return R.drawable.ic_fav_python;
        }
        if (QuizData.CATEGORY_ALGO.equals(category)) {
            return R.drawable.ic_fav_algo;
        }
        if (QuizData.CATEGORY_WEB.equals(category)) {
            return R.drawable.ic_fav_web;
        }
        if (QuizData.CATEGORY_DB.equals(category)) {
            return R.drawable.ic_fav_db;
        }
        if (QuizData.CATEGORY_LINUX_BASICS.equals(category)) {
            return R.drawable.ic_fav_linux_basics;
        }
        if (QuizData.CATEGORY_LINUX_ADMIN.equals(category)) {
            return R.drawable.ic_fav_linux_admin;
        }
        if (QuizData.CATEGORY_ALL.equals(category)) {
            return R.drawable.ic_fav_mixed;
        }
        return R.drawable.ic_fav_basics;
    }

    // =====================================================================
    //  Viktorina
    // =====================================================================

    private void startQuiz(List<Question> source, String categoryLabel, boolean shuffle) {
        if (source == null || source.isEmpty()) {
            return;
        }
        if (resultAnimator != null) {
            resultAnimator.cancel();
            resultAnimator = null;
        }
        quizQuestions = new ArrayList<>(source);
        if (shuffle) {
            Collections.shuffle(quizQuestions);
        }
        quizCategoryLabel = categoryLabel;

        currentQuestionIndex = 0;
        score = 0;
        correctCount = 0;
        currentStreak = 0;
        maxStreak = 0;
        answered = false;
        wrongItems.clear();
        animateResultOnRefresh = false;

        cancelTimer();

        screenSplash.setVisibility(View.GONE);
        screenOnboarding.setVisibility(View.GONE);
        screenMain.setVisibility(View.GONE);
        screenQuiz.setVisibility(View.VISIBLE);
        currentScreen = SCREEN_QUIZ;
        onboardingReplay = false;
        onbLogo3d.setAnimated(false);

        screenQuiz.animate().cancel();
        screenQuiz.setAlpha(0f);
        screenQuiz.setTranslationY(dp(16));
        screenQuiz.animate().alpha(1f).translationY(0f).setDuration(240).start();
        screenQuiz.scrollTo(0, 0);

        loadQuestion();
    }

    private void loadQuestion() {
        cancelTimer();
        Question question = currentQuestion();
        if (question == null) {
            return;
        }

        answered = false;
        remainingMs = QUESTION_TIME_MS;

        // Taymer holatini har savolda toza holatga qaytaramiz (oldingi savoldan qizil rang qolmasin).
        timerDanger = false;
        stopTimerPulse();
        timerBadge.setBackgroundResource(R.drawable.bg_timer_badge);
        tvTimer.setTextColor(color(R.color.text_primary));
        ivTimerIcon.setImageTintList(ColorStateList.valueOf(color(R.color.text_primary)));

        tvQuestionCounter.setText(getString(R.string.question_counter,
                currentQuestionIndex + 1, quizQuestions.size()));
        progressBar.setMax(quizQuestions.size());
        progressBar.setProgress(currentQuestionIndex + 1, true);

        tvCategoryBadge.setText(question.getCategory() + "  •  " + question.getTopic()
                + "  •  " + question.getDifficulty());
        tvCategoryBadge.setCompoundDrawablesWithIntrinsicBounds(
                categoryIcon(question.getCategory()), 0, 0, 0);
        tvCategoryBadge.setCompoundDrawablePadding(dp(6));
        tvCategoryBadge.setCompoundDrawableTintList(
                ColorStateList.valueOf(color(R.color.text_secondary)));
        tvQuestion.setText(question.getText());

        for (int i = 0; i < optionCards.length; i++) {
            optionTexts[i].setText(question.getOption(i));
            optionCards[i].setContentDescription(OPTION_LETTERS[i] + ". " + question.getOption(i));
            resetOption(i);
        }

        screenQuiz.removeCallbacks(scrollToExplanationRunnable);
        explanationCard.setVisibility(View.GONE);
        btnNext.setVisibility(View.GONE);
        btnNext.setAlpha(1f);
        btnNext.setTranslationY(0f);
        tvCorrectAnswerHint.setVisibility(View.GONE);

        updateHud();
        screenQuiz.smoothScrollTo(0, 0);
        animateQuestionIn();
        startTimer(QUESTION_TIME_MS);
    }

    private void animateQuestionIn() {
        questionCard.animate().cancel();
        optionsContainer.animate().cancel();

        questionCard.setAlpha(0f);
        questionCard.setTranslationY(dp(12));
        questionCard.animate().alpha(1f).translationY(0f).setDuration(220).start();

        optionsContainer.setAlpha(0f);
        optionsContainer.setTranslationY(dp(18));
        optionsContainer.animate().alpha(1f).translationY(0f).setDuration(280).start();
    }

    private Question currentQuestion() {
        if (quizQuestions == null || currentQuestionIndex < 0
                || currentQuestionIndex >= quizQuestions.size()) {
            return null;
        }
        return quizQuestions.get(currentQuestionIndex);
    }

    private void updateHud() {
        tvQuestionCounter.setText(getString(R.string.question_counter,
                currentQuestionIndex + 1,
                quizQuestions == null ? 0 : quizQuestions.size()));
        tvScore.setText(String.valueOf(score));
        tvStreak.setText(String.valueOf(currentStreak));
        tvStreak.setTextColor(currentStreak > 0 ? color(R.color.warning) : color(R.color.text_primary));
    }

    private void onOptionSelected(int selectedIndex) {
        if (answered || currentScreen != SCREEN_QUIZ) {
            return;
        }
        Question question = currentQuestion();
        if (question == null) {
            return;
        }

        answered = true;
        long timeAtAnswer = remainingMs;
        cancelTimer();

        boolean isCorrect = selectedIndex == question.getCorrectIndex();
        int gained = 0;
        if (isCorrect) {
            int secondsLeft = (int) Math.floor(timeAtAnswer / 1000.0);
            secondsLeft = Math.max(0, Math.min(15, secondsLeft));
            gained = BASE_POINTS + secondsLeft * TIME_BONUS_PER_SECOND;
            score += gained;
            correctCount++;
            currentStreak++;
            maxStreak = Math.max(maxStreak, currentStreak);
            vibrateCorrect();
        } else {
            currentStreak = 0;
        }

        updateHud();
        revealAnswer(selectedIndex, question.getCorrectIndex(), isCorrect, false, gained);
    }

    private void handleTimeout() {
        if (answered || currentScreen != SCREEN_QUIZ) {
            return;
        }
        Question question = currentQuestion();
        if (question == null) {
            return;
        }
        answered = true;
        remainingMs = 0;
        currentStreak = 0;
        updateHud();
        revealAnswer(-1, question.getCorrectIndex(), false, true, 0);
    }

    private void revealAnswer(int selectedIndex, int correctIndex, boolean isCorrect,
                              boolean timedOut, int gained) {
        for (int i = 0; i < optionCards.length; i++) {
            if (i == correctIndex) {
                applyOptionCorrect(i);
            } else if (i == selectedIndex) {
                applyOptionWrong(i);
            } else {
                applyOptionMuted(i);
            }
            optionCards[i].setClickable(false);
            optionCards[i].setFocusable(false);
        }

        Question question = currentQuestion();
        if (question != null) {
            tvExplanation.setText(question.getExplanation());
        }

        if (!isCorrect && question != null) {
            WrongItem w = new WrongItem();
            w.question = question.getText();
            w.topic = question.getCategory() + "  •  " + question.getTopic();
            w.yourLetter = selectedIndex >= 0 ? OPTION_LETTERS[selectedIndex] : "";
            w.yourText = selectedIndex >= 0 ? question.getOption(selectedIndex) : "";
            w.correctLetter = OPTION_LETTERS[correctIndex];
            w.correctText = question.getOption(correctIndex);
            w.explanation = question.getExplanation();
            wrongItems.add(w);
        }

        int accentColor;
        if (timedOut) {
            ivFeedbackIcon.setImageResource(R.drawable.ic_hourglass);
            tvFeedbackTitle.setText(R.string.feedback_timeout);
            accentColor = color(R.color.warning);
            tvPointsEarned.setText(R.string.points_zero);
        } else if (isCorrect) {
            ivFeedbackIcon.setImageResource(R.drawable.ic_check);
            tvFeedbackTitle.setText(R.string.feedback_correct);
            accentColor = color(R.color.correct);
            tvPointsEarned.setText(getString(R.string.points_earned, gained));
        } else {
            ivFeedbackIcon.setImageResource(R.drawable.ic_close);
            tvFeedbackTitle.setText(R.string.feedback_wrong);
            accentColor = color(R.color.wrong);
            tvPointsEarned.setText(R.string.points_zero);
        }
        ivFeedbackIcon.setImageTintList(ColorStateList.valueOf(accentColor));
        tvFeedbackTitle.setTextColor(accentColor);
        tvPointsEarned.setTextColor(accentColor);

        if (isCorrect) {
            tvCorrectAnswerHint.setVisibility(View.GONE);
        } else {
            tvCorrectAnswerHint.setVisibility(View.VISIBLE);
            tvCorrectAnswerHint.setText(getString(R.string.correct_answer_is,
                    OPTION_LETTERS[correctIndex]));
            tvCorrectAnswerHint.setTextColor(color(R.color.correct));
        }

        boolean isLast = quizQuestions != null
                && currentQuestionIndex >= quizQuestions.size() - 1;
        tvNextLabel.setText(isLast ? R.string.btn_show_result : R.string.btn_next);

        explanationCard.animate().cancel();
        explanationCard.setVisibility(View.VISIBLE);
        explanationCard.setAlpha(0f);
        explanationCard.setTranslationY(dp(12));
        explanationCard.animate().alpha(1f).translationY(0f).setDuration(230).start();

        btnNext.animate().cancel();
        btnNext.setVisibility(View.VISIBLE);
        btnNext.setAlpha(0f);
        btnNext.setTranslationY(dp(10));
        btnNext.animate().alpha(1f).translationY(0f)
                .setDuration(250).setStartDelay(80).start();

        screenQuiz.removeCallbacks(scrollToExplanationRunnable);
        screenQuiz.postDelayed(scrollToExplanationRunnable, 260);
    }

    private void resetOption(int index) {
        MaterialCardView card = optionCards[index];
        card.setCardBackgroundColor(color(R.color.card_bg));
        card.setStrokeColor(color(R.color.stroke));
        card.setStrokeWidth(dp(1));
        card.setAlpha(1f);
        card.setClickable(true);
        card.setFocusable(true);

        optionLetters[index].setBackgroundResource(R.drawable.bg_option_letter_default);
        optionLetters[index].setTextColor(color(R.color.text_primary));
        optionTexts[index].setTextColor(color(R.color.text_primary));
    }

    private void applyOptionCorrect(int index) {
        MaterialCardView card = optionCards[index];
        card.setCardBackgroundColor(color(R.color.correct_soft));
        card.setStrokeColor(color(R.color.correct_stroke));
        card.setStrokeWidth(dp(1));
        card.setAlpha(1f);

        optionLetters[index].setBackgroundResource(R.drawable.bg_option_letter_correct);
        optionLetters[index].setTextColor(color(R.color.correct));
        optionTexts[index].setTextColor(color(R.color.text_primary));
    }

    private void applyOptionWrong(int index) {
        MaterialCardView card = optionCards[index];
        card.setCardBackgroundColor(color(R.color.wrong_soft));
        card.setStrokeColor(color(R.color.wrong_stroke));
        card.setStrokeWidth(dp(1));
        card.setAlpha(1f);

        optionLetters[index].setBackgroundResource(R.drawable.bg_option_letter_wrong);
        optionLetters[index].setTextColor(color(R.color.wrong));
        optionTexts[index].setTextColor(color(R.color.text_primary));
    }

    private void applyOptionMuted(int index) {
        MaterialCardView card = optionCards[index];
        card.setCardBackgroundColor(color(R.color.card_bg_muted));
        card.setStrokeColor(color(R.color.stroke));
        card.setStrokeWidth(dp(1));
        card.setAlpha(0.55f);

        optionLetters[index].setBackgroundResource(R.drawable.bg_option_letter_muted);
        optionLetters[index].setTextColor(color(R.color.text_muted));
        optionTexts[index].setTextColor(color(R.color.text_muted));
    }

    private void startTimer(long millis) {
        cancelTimer();
        if (answered || millis <= 0) {
            return;
        }
        remainingMs = millis;
        updateTimerUi(millis);
        countDownTimer = new CountDownTimer(millis, 50) {
            @Override
            public void onTick(long millisUntilFinished) {
                remainingMs = millisUntilFinished;
                updateTimerUi(millisUntilFinished);
            }

            @Override
            public void onFinish() {
                remainingMs = 0;
                countDownTimer = null;
                updateTimerUi(0);
                handleTimeout();
            }
        }.start();
    }

    private void cancelTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
            countDownTimer = null;
        }
        stopTimerPulse();
    }

    private void updateTimerUi(long millis) {
        int seconds = (int) Math.ceil(millis / 1000.0);
        seconds = Math.max(0, Math.min(15, seconds));
        tvTimer.setText(getString(R.string.timer_format, seconds));

        boolean danger = seconds <= 5;
        if (danger != timerDanger) {
            timerDanger = danger;
            timerBadge.setBackgroundResource(danger
                    ? R.drawable.bg_timer_badge_danger : R.drawable.bg_timer_badge);
            int tint = color(danger ? R.color.wrong : R.color.text_primary);
            tvTimer.setTextColor(tint);
            ivTimerIcon.setImageTintList(ColorStateList.valueOf(tint));
            if (danger) {
                startTimerPulse();
            } else {
                stopTimerPulse();
            }
        }
    }

    private void startTimerPulse() {
        timerBadge.animate().cancel();
        timerBadge.animate().scaleX(1.05f).scaleY(1.05f).setDuration(280)
                .withEndAction(() -> timerBadge.animate().scaleX(1f).scaleY(1f)
                        .setDuration(280).start()).start();
    }

    private void stopTimerPulse() {
        if (timerBadge == null) {
            return;
        }
        timerBadge.animate().cancel();
        timerBadge.setScaleX(1f);
        timerBadge.setScaleY(1f);
    }

    private void confirmExitQuiz() {
        if (currentScreen != SCREEN_QUIZ || exitDialogOpen) {
            return;
        }
        exitDialogOpen = true;
        if (!answered) {
            cancelTimer();
        }
        new MaterialAlertDialogBuilder(uiContext)
                .setTitle(R.string.exit_quiz_title)
                .setMessage(R.string.exit_quiz_message)
                .setNegativeButton(R.string.exit_quiz_stay, (d, w) -> {
                    exitDialogOpen = false;
                    resumeQuizTimer();
                })
                .setPositiveButton(R.string.exit_quiz_confirm, (d, w) -> {
                    exitDialogOpen = false;
                    exitQuizToTests();
                })
                .setOnCancelListener(d -> {
                    exitDialogOpen = false;
                    resumeQuizTimer();
                })
                .show();
    }

    private void resumeQuizTimer() {
        if (currentScreen != SCREEN_QUIZ || answered || quizQuestions == null) {
            return;
        }
        if (remainingMs > 0) {
            startTimer(remainingMs);
        } else {
            handleTimeout();
        }
    }

    private void exitQuizToTests() {
        cancelTimer();
        exitDialogOpen = false;
        screenQuiz.removeCallbacks(scrollToExplanationRunnable);
        quizQuestions = null;
        answered = false;
        wrongItems.clear();
        showMain(TAB_TESTS, true);
    }

    private void finishQuiz() {
        if (quizQuestions == null || quizQuestions.isEmpty()) {
            return;
        }
        cancelTimer();
        int total = quizQuestions.size();

        Attempt a = new Attempt();
        a.category = quizCategoryLabel != null ? quizCategoryLabel : QuizData.CATEGORY_ALL;
        a.total = total;
        a.correct = correctCount;
        a.wrong = total - correctCount;
        a.score = score;
        a.percent = Math.round(correctCount * 100f / total);
        a.maxStreak = maxStreak;
        a.time = System.currentTimeMillis();
        a.wrongItems = new ArrayList<>(wrongItems);

        int prevBest = prefs.getInt(KEY_BEST_PERCENT, -1);
        int prevBestScore = prefs.getInt(KEY_BEST_SCORE, 0);
        a.firstRecord = prevBest < 0;
        a.newRecord = a.percent > prevBest
                || (a.percent == prevBest && a.score > prevBestScore);
        if (a.newRecord) {
            prefs.edit()
                    .putInt(KEY_BEST_PERCENT, a.percent)
                    .putInt(KEY_BEST_SCORE, a.score)
                    .apply();
        }
        a.bestPercent = prefs.getInt(KEY_BEST_PERCENT, -1);
        a.bestScore = prefs.getInt(KEY_BEST_SCORE, 0);

        persistAttempt(a);
        lastAttempt = a;

        quizQuestions = null;
        answered = false;
        wrongItems.clear();
        animateResultOnRefresh = true;
        showMain(TAB_NATIJA, true);
    }

    // =====================================================================
    //  NATIJA
    // =====================================================================

    private void loadLastAttempt() {
        String json = prefs.getString(KEY_LAST_RESULT, null);
        if (json == null) {
            lastAttempt = null;
            return;
        }
        try {
            lastAttempt = attemptFromJson(new JSONObject(json));
        } catch (JSONException e) {
            lastAttempt = null;
        }
    }

    private List<Attempt> readHistory() {
        List<Attempt> list = new ArrayList<>();
        String raw = prefs.getString(KEY_HISTORY, null);
        if (raw == null) {
            return list;
        }
        try {
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                Attempt a = attemptFromJson(arr.optJSONObject(i));
                if (a != null) {
                    list.add(a);
                }
            }
        } catch (JSONException ignored) {
        }
        return list;
    }

    private void persistAttempt(Attempt a) {
        try {
            prefs.edit()
                    .putString(KEY_LAST_RESULT, attemptToJson(a, true).toString())
                    .apply();

            List<Attempt> oldHistory = readHistory();
            JSONArray arr = new JSONArray();
            arr.put(attemptToJson(a, false));
            for (int i = 0; i < oldHistory.size() && arr.length() < HISTORY_LIMIT; i++) {
                arr.put(attemptToJson(oldHistory.get(i), false));
            }
            prefs.edit().putString(KEY_HISTORY, arr.toString()).apply();
        } catch (JSONException ignored) {
        }
    }

    private static JSONObject attemptToJson(Attempt a, boolean includeWrong) throws JSONException {
        JSONObject o = new JSONObject();
        o.put("category", a.category);
        o.put("total", a.total);
        o.put("correct", a.correct);
        o.put("wrong", a.wrong);
        o.put("score", a.score);
        o.put("percent", a.percent);
        o.put("maxStreak", a.maxStreak);
        o.put("time", a.time);
        o.put("newRecord", a.newRecord);
        o.put("firstRecord", a.firstRecord);
        o.put("bestPercent", a.bestPercent);
        o.put("bestScore", a.bestScore);
        if (includeWrong) {
            JSONArray arr = new JSONArray();
            for (WrongItem w : a.wrongItems) {
                JSONObject wo = new JSONObject();
                wo.put("question", w.question);
                wo.put("topic", w.topic);
                wo.put("yourLetter", w.yourLetter == null ? "" : w.yourLetter);
                wo.put("yourText", w.yourText == null ? "" : w.yourText);
                wo.put("correctLetter", w.correctLetter);
                wo.put("correctText", w.correctText);
                wo.put("explanation", w.explanation);
                arr.put(wo);
            }
            o.put("wrongItems", arr);
        }
        return o;
    }

    private static Attempt attemptFromJson(JSONObject o) {
        if (o == null) {
            return null;
        }
        Attempt a = new Attempt();
        a.category = o.optString("category", QuizData.CATEGORY_ALL);
        a.total = o.optInt("total", 0);
        a.correct = o.optInt("correct", 0);
        a.wrong = o.optInt("wrong", 0);
        a.score = o.optInt("score", 0);
        a.percent = o.optInt("percent", 0);
        a.maxStreak = o.optInt("maxStreak", 0);
        a.time = o.optLong("time", 0L);
        a.newRecord = o.optBoolean("newRecord", false);
        a.firstRecord = o.optBoolean("firstRecord", false);
        a.bestPercent = o.optInt("bestPercent", -1);
        a.bestScore = o.optInt("bestScore", 0);
        a.wrongItems = new ArrayList<>();
        JSONArray arr = o.optJSONArray("wrongItems");
        if (arr != null) {
            for (int i = 0; i < arr.length(); i++) {
                JSONObject wo = arr.optJSONObject(i);
                if (wo == null) {
                    continue;
                }
                WrongItem w = new WrongItem();
                w.question = wo.optString("question", "");
                w.topic = wo.optString("topic", "");
                w.yourLetter = wo.optString("yourLetter", "");
                w.yourText = wo.optString("yourText", "");
                w.correctLetter = wo.optString("correctLetter", "");
                w.correctText = wo.optString("correctText", "");
                w.explanation = wo.optString("explanation", "");
                a.wrongItems.add(w);
            }
        }
        return a;
    }

    private void refreshNatija() {
        boolean animate = animateResultOnRefresh;
        animateResultOnRefresh = false;

        if (lastAttempt == null) {
            if (resultAnimator != null) {
                resultAnimator.cancel();
                resultAnimator = null;
            }
            natijaEmpty.setVisibility(View.VISIBLE);
            natijaContent.setVisibility(View.GONE);
            tvNatijaDate.setVisibility(View.GONE);
        } else {
            bindResult(lastAttempt, animate);
            natijaEmpty.setVisibility(View.GONE);
            natijaContent.setVisibility(View.VISIBLE);
            tvNatijaDate.setVisibility(View.VISIBLE);
        }
        refreshHistory();
    }

    private void bindResult(Attempt a, boolean animate) {
        SimpleDateFormat fmt = new SimpleDateFormat("dd.MM.yyyy  •  HH:mm", Locale.getDefault());
        tvNatijaDate.setText(fmt.format(new Date(a.time)));

        int rank = rankIndexForPercent(a.percent);
        int rankColor = rankColor(rank);
        tvRankTitle.setText(rankNameRes(rank));
        tvRankTitle.setTextColor(rankColor);
        tvRankDescription.setText(rankDescriptionRes(rank));
        ivRankIcon.setImageTintList(ColorStateList.valueOf(rankColor));

        rankPills[0].setTextColor(color(R.color.text_muted));
        rankPills[1].setTextColor(color(R.color.text_muted));
        rankPills[2].setTextColor(color(R.color.text_muted));
        rankPills[3].setTextColor(color(R.color.text_muted));
        for (TextView pill : rankPills) {
            pill.setBackgroundResource(R.drawable.bg_rank_pill);
        }
        rankPills[rank].setBackgroundResource(R.drawable.bg_rank_pill_active);
        rankPills[rank].setTextColor(color(R.color.text_on_accent));

        tvResultSummary.setText(getString(R.string.result_summary, a.total, a.correct));
        tvFinalScore.setText(String.valueOf(a.score));
        tvCorrectCount.setText(getString(R.string.count_ta, a.correct));
        tvWrongCount.setText(getString(R.string.count_ta, a.wrong));
        tvMaxStreak.setText(getString(R.string.count_ta, a.maxStreak));

        tvRecordValue.setText(a.bestPercent >= 0
                ? a.bestPercent + "%" : getString(R.string.best_empty));
        if (a.newRecord) {
            tvRecordMessage.setText(a.firstRecord
                    ? R.string.record_new_first : R.string.record_new);
        } else {
            tvRecordMessage.setText(getString(R.string.record_details,
                    a.bestPercent, a.bestScore));
        }

        boolean canRetry = !a.wrongItems.isEmpty();
        btnRetryWrong.setAlpha(canRetry ? 1f : 0.4f);
        btnRetryWrong.setClickable(canRetry);
        btnRetryWrong.setFocusable(canRetry);

        tvRestartLabel.setText(isMixedLabel(a.category)
                ? R.string.restart_mixed : R.string.restart_category);

        animatePercent(a.percent, animate);
    }

    private void animatePercent(int targetPercent, boolean animate) {
        if (resultAnimator != null) {
            resultAnimator.cancel();
            resultAnimator = null;
        }
        if (!animate) {
            resultProgress.setProgressCompat(targetPercent, false);
            tvResultPercent.setText(targetPercent + "%");
            return;
        }
        resultProgress.setProgressCompat(0, false);
        tvResultPercent.setText("0%");
        resultAnimator = ValueAnimator.ofInt(0, targetPercent);
        resultAnimator.setDuration(900);
        resultAnimator.addUpdateListener(animation -> {
            int value = (int) animation.getAnimatedValue();
            resultProgress.setProgressCompat(value, false);
            tvResultPercent.setText(value + "%");
        });
        resultAnimator.start();
    }

    private void refreshHistory() {
        List<Attempt> history = readHistory();
        historyList.removeAllViews();
        if (history.isEmpty()) {
            historySection.setVisibility(View.GONE);
            return;
        }
        historySection.setVisibility(View.VISIBLE);
        tvHistoryCount.setText(getString(R.string.history_count, history.size()));

        LayoutInflater inflater = LayoutInflater.from(uiContext);
        SimpleDateFormat fmt = new SimpleDateFormat("dd.MM.yyyy  •  HH:mm", Locale.getDefault());
        for (Attempt a : history) {
            View row = inflater.inflate(R.layout.item_history, historyList, false);
            ((TextView) row.findViewById(R.id.tvHistTitle)).setText(
                    getString(R.string.history_title, a.category, a.correct, a.total));
            ((TextView) row.findViewById(R.id.tvHistMeta)).setText(
                    getString(R.string.history_meta, fmt.format(new Date(a.time)),
                            a.score, a.maxStreak));
            ((TextView) row.findViewById(R.id.tvHistPercent)).setText(a.percent + "%");
            historyList.addView(row);
        }
    }

    private void showReviewDialog() {
        if (lastAttempt == null) {
            return;
        }
        if (lastAttempt.wrongItems.isEmpty()) {
            new MaterialAlertDialogBuilder(uiContext)
                    .setTitle(R.string.review_none_title)
                    .setMessage(R.string.review_none_message)
                    .setPositiveButton(R.string.close, null)
                    .show();
            return;
        }

        ScrollView scroll = new ScrollView(uiContext);
        LinearLayout container = new LinearLayout(uiContext);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(dp(20), dp(8), dp(20), dp(4));
        LayoutInflater inflater = LayoutInflater.from(uiContext);
        int index = 0;
        for (WrongItem w : lastAttempt.wrongItems) {
            index++;
            View item = inflater.inflate(R.layout.item_review_wrong, container, false);
            ((TextView) item.findViewById(R.id.tvReviewIndex)).setText(
                    getString(R.string.review_index, index, w.topic));
            ((TextView) item.findViewById(R.id.tvReviewQuestion)).setText(w.question);
            TextView tvYour = item.findViewById(R.id.tvReviewYour);
            if (w.yourLetter == null || w.yourLetter.isEmpty()) {
                tvYour.setText(R.string.review_your_timeout);
            } else {
                tvYour.setText(getString(R.string.review_your, w.yourLetter, w.yourText));
            }
            ((TextView) item.findViewById(R.id.tvReviewCorrect)).setText(
                    getString(R.string.review_correct, w.correctLetter, w.correctText));
            ((TextView) item.findViewById(R.id.tvReviewExplanation)).setText(w.explanation);
            container.addView(item);
        }
        scroll.addView(container);

        new MaterialAlertDialogBuilder(uiContext)
                .setTitle(R.string.review_title)
                .setView(scroll)
                .setPositiveButton(R.string.close, null)
                .show();
    }

    private void retryWrong() {
        if (lastAttempt == null || lastAttempt.wrongItems.isEmpty()) {
            return;
        }
        String label = lastAttempt.category;
        List<Question> questions = new ArrayList<>();
        for (WrongItem w : lastAttempt.wrongItems) {
            Question q = QuizData.findByText(w.question);
            if (q != null) {
                questions.add(q);
            }
        }
        if (questions.isEmpty()) {
            return;
        }
        startQuiz(questions, label, true);
    }

    private void restartLastCategory() {
        if (lastAttempt == null) {
            return;
        }
        String label = lastAttempt.category;
        if (isMixedLabel(label)) {
            startMixedQuiz();
            return;
        }
        List<Question> questions = QuizData.getQuestionsByCategory(label);
        if (questions.isEmpty()) {
            startMixedQuiz();
            return;
        }
        startQuiz(questions, label, true);
    }

    private int rankIndexForPercent(int percent) {
        if (percent >= 90) {
            return 3;
        }
        if (percent >= 75) {
            return 2;
        }
        if (percent >= 50) {
            return 1;
        }
        return 0;
    }

    private int rankNameRes(int rank) {
        switch (rank) {
            case 3:
                return R.string.rank_tech_lead;
            case 2:
                return R.string.rank_senior;
            case 1:
                return R.string.rank_middle;
            default:
                return R.string.rank_junior;
        }
    }

    private int rankDescriptionRes(int rank) {
        switch (rank) {
            case 3:
                return R.string.rank_tech_lead_desc;
            case 2:
                return R.string.rank_senior_desc;
            case 1:
                return R.string.rank_middle_desc;
            default:
                return R.string.rank_junior_desc;
        }
    }

    private int rankColor(int rank) {
        switch (rank) {
            case 3:
                return color(R.color.warning);
            case 2:
                return color(R.color.correct);
            case 1:
                return color(R.color.text_primary);
            default:
                return color(R.color.text_secondary);
        }
    }

    // =====================================================================
    //  PROFILE
    // =====================================================================

    private void refreshProfile() {
        List<Attempt> history = readHistory();
        int attempts = history.size();
        int totalCorrect = 0;
        int sumPercent = 0;
        for (Attempt a : history) {
            totalCorrect += a.correct;
            sumPercent += a.percent;
        }
        int bestPercent = prefs.getInt(KEY_BEST_PERCENT, -1);

        tvProfileAttempts.setText(String.valueOf(attempts));
        tvProfileBest.setText(bestPercent >= 0
                ? bestPercent + "%" : getString(R.string.best_empty));
        tvProfileCorrect.setText(String.valueOf(totalCorrect));
        tvProfileAverage.setText(attempts > 0
                ? Math.round(sumPercent / (float) attempts) + "%"
                : getString(R.string.best_empty));

        applyThemeUi();
        updateProfileFields();
        updateProfileHeader();
        refreshAvatarViews();
    }

    private void updateProfileFields() {
        if (etProfileFirstName == null) {
            return;
        }
        setTextIfChanged(etProfileFirstName, prefs.getString(KEY_FIRST_NAME, ""));
        setTextIfChanged(etProfileLastName, prefs.getString(KEY_LAST_NAME, ""));
        int age = prefs.getInt(KEY_AGE, -1);
        setTextIfChanged(etProfileAge, age >= AGE_MIN ? String.valueOf(age) : "");
        tilProfileFirstName.setError(null);
        tilProfileLastName.setError(null);
        tilProfileAge.setError(null);
    }

    private void updateProfileHeader() {
        if (tvProfileName == null) {
            return;
        }
        String first = prefs.getString(KEY_FIRST_NAME, "");
        String last = prefs.getString(KEY_LAST_NAME, "");
        String full = (first + " " + last).trim();
        tvProfileName.setText(full.isEmpty() ? getString(R.string.profile_default_name) : full);
        int age = prefs.getInt(KEY_AGE, -1);
        tvProfileAge.setText(age >= AGE_MIN && age <= AGE_MAX
                ? getString(R.string.profile_age_value, age)
                : getString(R.string.profile_age_empty));
    }

    private String greetingName(String fallback) {
        String first = prefs.getString(KEY_FIRST_NAME, "");
        if (first != null && !first.trim().isEmpty()) {
            return first.trim();
        }
        return fallback == null ? "" : fallback;
    }

    private void updateHomeGreeting() {
        if (tvHomeGreeting == null) {
            return;
        }
        String fallback = deviceInfo != null ? deviceInfo.deviceName : "";
        String name = greetingName(fallback);
        if (!name.isEmpty()) {
            tvHomeGreeting.setText(getString(R.string.home_greeting, name));
        }
    }

    private void saveProfileFromForm() {
        String first = normalizeName(textOf(etProfileFirstName));
        String last = normalizeName(textOf(etProfileLastName));
        int age = parseAge(textOf(etProfileAge));
        if (!validateProfileFields(tilProfileFirstName, tilProfileLastName, tilProfileAge,
                first, last, age)) {
            return;
        }
        saveProfilePrefs(first, last, age);
        hideKeyboard();
        updateHomeGreeting();
        refreshProfile();
        Toast.makeText(this, R.string.profile_saved, Toast.LENGTH_SHORT).show();
    }

    // ------------------------------------------------------------------
    //  Profil rasmi: faqat ilovaning xususiy xotirasida saqlanadi
    // ------------------------------------------------------------------

    private File profilePhotoFile() {
        return new File(getFilesDir(), PROFILE_PHOTO_NAME);
    }

    private void pickProfilePhoto() {
        if (photoLoading) {
            Toast.makeText(this, R.string.profile_photo_busy, Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            photoPickerLauncher.launch(new String[]{"image/*"});
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, R.string.profile_photo_error, Toast.LENGTH_SHORT).show();
        }
    }

    private void onPhotoPicked(Uri uri) {
        if (uri == null || photoLoading) {
            return;
        }
        photoLoading = true;
        Toast.makeText(this, R.string.profile_photo_busy, Toast.LENGTH_SHORT).show();
        final Context appContext = getApplicationContext();
        if (photoExecutor == null) {
            photoExecutor = Executors.newSingleThreadExecutor();
        }
        try {
            photoExecutor.execute(() -> {
                final boolean ok = savePickedPhoto(appContext, uri);
                runOnUiThread(() -> {
                    photoLoading = false;
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }
                    if (ok) {
                        profileBitmap = null;
                        profileBitmapLoaded = false;
                        refreshAvatarViews();
                        Toast.makeText(this, R.string.profile_photo_updated, Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, R.string.profile_photo_error, Toast.LENGTH_SHORT).show();
                    }
                });
            });
        } catch (Exception e) {
            photoLoading = false;
            Toast.makeText(this, R.string.profile_photo_error, Toast.LENGTH_SHORT).show();
        }
    }

    /** Tanlangan rasmni xavfsiz o‘qib, markazdan kvadrat qirqib, 512px JPEG qilib saqlaydi. */
    private static boolean savePickedPhoto(Context context, Uri uri) {
        InputStream in = null;
        Bitmap decoded = null;
        Bitmap squared = null;
        Bitmap scaled = null;
        File tmp = new File(context.getFilesDir(), PROFILE_PHOTO_TMP);
        try {
            ContentResolver resolver = context.getContentResolver();

            BitmapFactory.Options bounds = new BitmapFactory.Options();
            bounds.inJustDecodeBounds = true;
            in = resolver.openInputStream(uri);
            if (in == null) {
                return false;
            }
            BitmapFactory.decodeStream(in, null, bounds);
            closeQuietly(in);
            in = null;

            int width = bounds.outWidth;
            int height = bounds.outHeight;
            if (width <= 0 || height <= 0 || width > 24000 || height > 24000) {
                return false;
            }
            int sample = 1;
            int maxSide = AVATAR_SIZE * 2;
            while ((width / sample) > maxSide || (height / sample) > maxSide) {
                sample *= 2;
            }

            BitmapFactory.Options opts = new BitmapFactory.Options();
            opts.inSampleSize = sample;
            opts.inPreferredConfig = Bitmap.Config.ARGB_8888;
            in = resolver.openInputStream(uri);
            if (in == null) {
                return false;
            }
            decoded = BitmapFactory.decodeStream(in, null, opts);
            if (decoded == null) {
                return false;
            }

            int side = Math.min(decoded.getWidth(), decoded.getHeight());
            if (side <= 0) {
                return false;
            }
            int offsetX = (decoded.getWidth() - side) / 2;
            int offsetY = (decoded.getHeight() - side) / 2;
            squared = Bitmap.createBitmap(decoded, offsetX, offsetY, side, side);
            if (squared == null) {
                return false;
            }
            if (squared.getWidth() != AVATAR_SIZE || squared.getHeight() != AVATAR_SIZE) {
                scaled = Bitmap.createScaledBitmap(squared, AVATAR_SIZE, AVATAR_SIZE, true);
            } else {
                scaled = squared;
            }
            if (scaled == null) {
                return false;
            }

            FileOutputStream out = null;
            boolean compressed;
            try {
                out = new FileOutputStream(tmp);
                compressed = scaled.compress(Bitmap.CompressFormat.JPEG, 88, out);
                out.flush();
            } finally {
                closeQuietly(out);
            }
            if (!compressed) {
                //noinspection ResultOfMethodCallIgnored
                tmp.delete();
                return false;
            }

            File dst = new File(context.getFilesDir(), PROFILE_PHOTO_NAME);
            if (dst.exists() && !dst.delete()) {
                //noinspection ResultOfMethodCallIgnored
                tmp.delete();
                return false;
            }
            if (!tmp.renameTo(dst)) {
                //noinspection ResultOfMethodCallIgnored
                tmp.delete();
                return false;
            }
            return true;
        } catch (Exception | OutOfMemoryError e) {
            //noinspection ResultOfMethodCallIgnored
            tmp.delete();
            return false;
        } finally {
            closeQuietly(in);
            if (scaled != null && scaled != squared) {
                scaled.recycle();
            }
            if (squared != null && squared != decoded) {
                squared.recycle();
            }
            if (decoded != null) {
                decoded.recycle();
            }
        }
    }

    private static void closeQuietly(java.io.Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception ignored) {
            }
        }
    }

    private void ensureProfileBitmap() {
        if (profileBitmapLoaded) {
            return;
        }
        profileBitmapLoaded = true;
        File file = profilePhotoFile();
        if (!file.exists()) {
            profileBitmap = null;
            return;
        }
        try {
            BitmapFactory.Options bounds = new BitmapFactory.Options();
            bounds.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(file.getAbsolutePath(), bounds);
            int maxSide = AVATAR_SIZE * 2;
            int sample = 1;
            while (bounds.outWidth > 0 && bounds.outHeight > 0
                    && ((bounds.outWidth / sample) > maxSide || (bounds.outHeight / sample) > maxSide)) {
                sample *= 2;
            }
            BitmapFactory.Options opts = new BitmapFactory.Options();
            opts.inSampleSize = sample;
            opts.inPreferredConfig = Bitmap.Config.ARGB_8888;
            profileBitmap = BitmapFactory.decodeFile(file.getAbsolutePath(), opts);
        } catch (OutOfMemoryError e) {
            profileBitmap = null;
        }
        if (profileBitmap == null) {
            // Buzilgan yoki o‘qib bo‘lmaydigan faylni tozalaymiz.
            //noinspection ResultOfMethodCallIgnored
            file.delete();
        }
    }

    private void refreshAvatarViews() {
        ensureProfileBitmap();
        boolean hasPhoto = profileBitmap != null;
        if (ivOnbAvatar != null) {
            if (hasPhoto) {
                ivOnbAvatar.setImageBitmap(profileBitmap);
            } else {
                ivOnbAvatar.setImageResource(R.drawable.ic_logo_full);
            }
        }
        if (ivProfileAvatar != null) {
            if (hasPhoto) {
                ivProfileAvatar.setImageBitmap(profileBitmap);
            } else {
                ivProfileAvatar.setImageResource(R.drawable.ic_logo_full);
            }
        }
        if (tvProfilePhotoAction != null) {
            tvProfilePhotoAction.setText(hasPhoto
                    ? R.string.profile_photo_change : R.string.profile_photo_pick);
        }
        if (btnProfileRemovePhoto != null) {
            btnProfileRemovePhoto.setVisibility(hasPhoto ? View.VISIBLE : View.GONE);
        }
    }

    private void removeProfilePhoto() {
        File file = profilePhotoFile();
        if (file.exists() && !file.delete()) {
            Toast.makeText(this, R.string.profile_photo_error, Toast.LENGTH_SHORT).show();
            return;
        }
        File tmp = new File(getFilesDir(), PROFILE_PHOTO_TMP);
        if (tmp.exists()) {
            //noinspection ResultOfMethodCallIgnored
            tmp.delete();
        }
        profileBitmap = null;
        profileBitmapLoaded = true;
        refreshAvatarViews();
        Toast.makeText(this, R.string.profile_photo_removed, Toast.LENGTH_SHORT).show();
    }

    private void confirmReset() {
        new MaterialAlertDialogBuilder(uiContext)
                .setTitle(R.string.reset_title)
                .setMessage(R.string.reset_message)
                .setNegativeButton(R.string.cancel, null)
                .setPositiveButton(R.string.reset_confirm, (d, w) -> resetAllResults())
                .show();
    }

    private void resetAllResults() {
        prefs.edit()
                .remove(KEY_BEST_PERCENT)
                .remove(KEY_BEST_SCORE)
                .remove(KEY_LAST_RESULT)
                .remove(KEY_HISTORY)
                .apply();
        lastAttempt = null;
        if (resultAnimator != null) {
            resultAnimator.cancel();
            resultAnimator = null;
        }
        refreshProfile();
        Toast.makeText(this, R.string.reset_done, Toast.LENGTH_SHORT).show();
    }

    // =====================================================================
    //  Yordamchilar
    // =====================================================================

    private void vibrateCorrect() {
        try {
            Vibrator vibrator;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                VibratorManager manager =
                        (VibratorManager) getSystemService(Context.VIBRATOR_MANAGER_SERVICE);
                vibrator = manager != null ? manager.getDefaultVibrator() : null;
            } else {
                vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
            }
            if (vibrator != null && vibrator.hasVibrator()) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    vibrator.vibrate(VibrationEffect.createOneShot(
                            35, VibrationEffect.DEFAULT_AMPLITUDE));
                } else {
                    vibrator.vibrate(35);
                }
            }
        } catch (Exception ignored) {
        }
    }

    private int color(int resourceId) {
        return ContextCompat.getColor(uiContext != null ? uiContext : this, resourceId);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    // =====================================================================
    //  Modellar
    // =====================================================================

    private static class WrongItem {
        String question;
        String topic;
        String yourLetter;
        String yourText;
        String correctLetter;
        String correctText;
        String explanation;
    }

    private static class Attempt {
        String category;
        int total;
        int correct;
        int wrong;
        int score;
        int percent;
        int maxStreak;
        long time;
        boolean newRecord;
        boolean firstRecord;
        int bestPercent = -1;
        int bestScore;
        List<WrongItem> wrongItems = new ArrayList<>();
    }
}

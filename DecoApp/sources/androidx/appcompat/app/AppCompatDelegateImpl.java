package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.CallSuper;
import androidx.annotation.DoNotInline;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.app.a;
import androidx.appcompat.view.b;
import androidx.appcompat.view.g;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a0;
import androidx.appcompat.widget.e1;
import androidx.appcompat.widget.k0;
import androidx.appcompat.widget.p1;
import androidx.core.app.y;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.h;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.f0;
import androidx.core.view.g0;
import androidx.core.view.o1;
import androidx.core.view.p3;
import androidx.core.view.q3;
import androidx.core.view.r3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;
import d.a;
import java.lang.Thread;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

@RestrictTo({RestrictTo.Scope.LIBRARY})
class AppCompatDelegateImpl extends AppCompatDelegate implements f.a, LayoutInflater.Factory2 {

    /* renamed from: ad  reason: collision with root package name */
    private static final boolean f291ad = (!"robolectric".equals(Build.FINGERPRINT));

    /* renamed from: cc  reason: collision with root package name */
    private static final androidx.collection.l<String, Integer> f292cc = new androidx.collection.l<>();

    /* renamed from: dc  reason: collision with root package name */
    private static final boolean f293dc = false;

    /* renamed from: ed  reason: collision with root package name */
    private static final boolean f294ed = true;

    /* renamed from: fd  reason: collision with root package name */
    private static boolean f295fd = false;

    /* renamed from: gd  reason: collision with root package name */
    static final String f296gd = ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.";

    /* renamed from: pc  reason: collision with root package name */
    private static final int[] f297pc = {16842836};
    ActionBar A;
    MenuInflater B;
    private CharSequence C;
    private a0 D;
    private j E;
    private s E3;
    boolean E4;
    private w F;
    androidx.appcompat.view.b G;
    private boolean G5;
    private Rect G6;
    ActionBarContextView H;
    PopupWindow I;
    Runnable J;
    p3 K;
    private boolean L;
    private boolean M;
    private s M3;
    int M4;
    private Rect M5;
    private int O2;
    ViewGroup P;
    private l P7;
    private OnBackInvokedDispatcher P9;
    private TextView Q;
    private View S;
    private final Runnable S4;
    private o S7;
    private PanelFeatureState V1;
    private int V2;
    private boolean W;
    private boolean X;
    boolean Y;
    boolean Z;

    /* renamed from: b1  reason: collision with root package name */
    boolean f298b1;

    /* renamed from: b2  reason: collision with root package name */
    private boolean f299b2;

    /* renamed from: i1  reason: collision with root package name */
    boolean f300i1;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f301i2;

    /* renamed from: sa  reason: collision with root package name */
    private OnBackInvokedCallback f302sa;

    /* renamed from: v  reason: collision with root package name */
    final Object f303v;

    /* renamed from: v1  reason: collision with root package name */
    boolean f304v1;

    /* renamed from: v2  reason: collision with root package name */
    private boolean f305v2;

    /* renamed from: w  reason: collision with root package name */
    final Context f306w;

    /* renamed from: w2  reason: collision with root package name */
    boolean f307w2;

    /* renamed from: w3  reason: collision with root package name */
    private boolean f308w3;

    /* renamed from: x  reason: collision with root package name */
    Window f309x;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f310x1;

    /* renamed from: x2  reason: collision with root package name */
    private Configuration f311x2;

    /* renamed from: y  reason: collision with root package name */
    private q f312y;

    /* renamed from: y1  reason: collision with root package name */
    private PanelFeatureState[] f313y1;

    /* renamed from: y2  reason: collision with root package name */
    private int f314y2;

    /* renamed from: z  reason: collision with root package name */
    final d f315z;

    protected static final class PanelFeatureState {

        /* renamed from: a  reason: collision with root package name */
        int f316a;

        /* renamed from: b  reason: collision with root package name */
        int f317b;

        /* renamed from: c  reason: collision with root package name */
        int f318c;

        /* renamed from: d  reason: collision with root package name */
        int f319d;

        /* renamed from: e  reason: collision with root package name */
        int f320e;

        /* renamed from: f  reason: collision with root package name */
        int f321f;

        /* renamed from: g  reason: collision with root package name */
        ViewGroup f322g;

        /* renamed from: h  reason: collision with root package name */
        View f323h;

        /* renamed from: i  reason: collision with root package name */
        View f324i;

        /* renamed from: j  reason: collision with root package name */
        androidx.appcompat.view.menu.f f325j;

        /* renamed from: k  reason: collision with root package name */
        androidx.appcompat.view.menu.d f326k;

        /* renamed from: l  reason: collision with root package name */
        Context f327l;

        /* renamed from: m  reason: collision with root package name */
        boolean f328m;

        /* renamed from: n  reason: collision with root package name */
        boolean f329n;

        /* renamed from: o  reason: collision with root package name */
        boolean f330o;

        /* renamed from: p  reason: collision with root package name */
        public boolean f331p;

        /* renamed from: q  reason: collision with root package name */
        boolean f332q = false;

        /* renamed from: r  reason: collision with root package name */
        boolean f333r;

        /* renamed from: s  reason: collision with root package name */
        boolean f334s;

        /* renamed from: t  reason: collision with root package name */
        Bundle f335t;

        /* renamed from: u  reason: collision with root package name */
        Bundle f336u;

        @SuppressLint({"BanParcelableUsage"})
        private static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new a();

            /* renamed from: a  reason: collision with root package name */
            int f337a;

            /* renamed from: b  reason: collision with root package name */
            boolean f338b;

            /* renamed from: c  reason: collision with root package name */
            Bundle f339c;

            class a implements Parcelable.ClassLoaderCreator<SavedState> {
                a() {
                }

                /* renamed from: a */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.b(parcel, (ClassLoader) null);
                }

                /* renamed from: b */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.b(parcel, classLoader);
                }

                /* renamed from: c */
                public SavedState[] newArray(int i10) {
                    return new SavedState[i10];
                }
            }

            SavedState() {
            }

            static SavedState b(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.f337a = parcel.readInt();
                boolean z10 = true;
                if (parcel.readInt() != 1) {
                    z10 = false;
                }
                savedState.f338b = z10;
                if (z10) {
                    savedState.f339c = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            public int describeContents() {
                return 0;
            }

            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f337a);
                parcel.writeInt(this.f338b ? 1 : 0);
                if (this.f338b) {
                    parcel.writeBundle(this.f339c);
                }
            }
        }

        PanelFeatureState(int i10) {
            this.f316a = i10;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            Bundle bundle;
            androidx.appcompat.view.menu.f fVar = this.f325j;
            if (fVar != null && (bundle = this.f335t) != null) {
                fVar.U(bundle);
                this.f335t = null;
            }
        }

        public void b() {
            androidx.appcompat.view.menu.f fVar = this.f325j;
            if (fVar != null) {
                fVar.S(this.f326k);
            }
            this.f326k = null;
        }

        /* access modifiers changed from: package-private */
        public androidx.appcompat.view.menu.n c(m.a aVar) {
            if (this.f325j == null) {
                return null;
            }
            if (this.f326k == null) {
                androidx.appcompat.view.menu.d dVar = new androidx.appcompat.view.menu.d(this.f327l, a.j.abc_list_menu_item_layout);
                this.f326k = dVar;
                dVar.d(aVar);
                this.f325j.b(this.f326k);
            }
            return this.f326k.g(this.f322g);
        }

        public boolean d() {
            if (this.f323h == null) {
                return false;
            }
            if (this.f324i != null) {
                return true;
            }
            return this.f326k.a().getCount() > 0;
        }

        /* access modifiers changed from: package-private */
        public void e(Parcelable parcelable) {
            SavedState savedState = (SavedState) parcelable;
            this.f316a = savedState.f337a;
            this.f334s = savedState.f338b;
            this.f335t = savedState.f339c;
            this.f323h = null;
            this.f322g = null;
        }

        /* access modifiers changed from: package-private */
        public Parcelable f() {
            SavedState savedState = new SavedState();
            savedState.f337a = this.f316a;
            savedState.f338b = this.f330o;
            if (this.f325j != null) {
                Bundle bundle = new Bundle();
                savedState.f339c = bundle;
                this.f325j.W(bundle);
            }
            return savedState;
        }

        /* access modifiers changed from: package-private */
        public void g(androidx.appcompat.view.menu.f fVar) {
            androidx.appcompat.view.menu.d dVar;
            androidx.appcompat.view.menu.f fVar2 = this.f325j;
            if (fVar != fVar2) {
                if (fVar2 != null) {
                    fVar2.S(this.f326k);
                }
                this.f325j = fVar;
                if (fVar != null && (dVar = this.f326k) != null) {
                    fVar.b(dVar);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void h(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = context.getResources().newTheme();
            newTheme.setTo(context.getTheme());
            newTheme.resolveAttribute(a.b.actionBarPopupTheme, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                newTheme.applyStyle(i10, true);
            }
            newTheme.resolveAttribute(a.b.panelMenuListTheme, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 == 0) {
                i11 = a.l.Theme_AppCompat_CompactMenu;
            }
            newTheme.applyStyle(i11, true);
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(newTheme);
            this.f327l = dVar;
            TypedArray obtainStyledAttributes = dVar.obtainStyledAttributes(a.m.AppCompatTheme);
            this.f317b = obtainStyledAttributes.getResourceId(a.m.AppCompatTheme_panelBackground, 0);
            this.f321f = obtainStyledAttributes.getResourceId(a.m.AppCompatTheme_android_windowAnimationStyle, 0);
            obtainStyledAttributes.recycle();
        }
    }

    class a implements Thread.UncaughtExceptionHandler {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Thread.UncaughtExceptionHandler f340a;

        a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f340a = uncaughtExceptionHandler;
        }

        private boolean a(Throwable th2) {
            String message;
            if (!(th2 instanceof Resources.NotFoundException) || (message = th2.getMessage()) == null) {
                return false;
            }
            return message.contains("drawable") || message.contains("Drawable");
        }

        public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th2) {
            if (a(th2)) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException(th2.getMessage() + AppCompatDelegateImpl.f296gd);
                notFoundException.initCause(th2.getCause());
                notFoundException.setStackTrace(th2.getStackTrace());
                this.f340a.uncaughtException(thread, notFoundException);
                return;
            }
            this.f340a.uncaughtException(thread, th2);
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.M4 & 1) != 0) {
                appCompatDelegateImpl.B0(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.M4 & 4096) != 0) {
                appCompatDelegateImpl2.B0(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.E4 = false;
            appCompatDelegateImpl3.M4 = 0;
        }
    }

    class c implements o1 {
        c() {
        }

        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
            int r10 = windowInsetsCompat.r();
            int y12 = AppCompatDelegateImpl.this.y1(windowInsetsCompat, (Rect) null);
            if (r10 != y12) {
                windowInsetsCompat = windowInsetsCompat.D(windowInsetsCompat.p(), y12, windowInsetsCompat.q(), windowInsetsCompat.o());
            }
            return ViewCompat.g1(view, windowInsetsCompat);
        }
    }

    class d implements k0.a {
        d() {
        }

        public void a(Rect rect) {
            rect.top = AppCompatDelegateImpl.this.y1((WindowInsetsCompat) null, rect);
        }
    }

    class e implements ContentFrameLayout.a {
        e() {
        }

        public void a() {
        }

        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.z0();
        }
    }

    class f implements Runnable {

        class a extends r3 {
            a() {
            }

            public void b(View view) {
                AppCompatDelegateImpl.this.H.setAlpha(1.0f);
                AppCompatDelegateImpl.this.K.u((q3) null);
                AppCompatDelegateImpl.this.K = null;
            }

            public void c(View view) {
                AppCompatDelegateImpl.this.H.setVisibility(0);
            }
        }

        f() {
        }

        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.I.showAtLocation(appCompatDelegateImpl.H, 55, 0, 0);
            AppCompatDelegateImpl.this.C0();
            if (AppCompatDelegateImpl.this.o1()) {
                AppCompatDelegateImpl.this.H.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.K = ViewCompat.g(appCompatDelegateImpl2.H).b(1.0f);
                AppCompatDelegateImpl.this.K.u(new a());
                return;
            }
            AppCompatDelegateImpl.this.H.setAlpha(1.0f);
            AppCompatDelegateImpl.this.H.setVisibility(0);
        }
    }

    class g extends r3 {
        g() {
        }

        public void b(View view) {
            AppCompatDelegateImpl.this.H.setAlpha(1.0f);
            AppCompatDelegateImpl.this.K.u((q3) null);
            AppCompatDelegateImpl.this.K = null;
        }

        public void c(View view) {
            AppCompatDelegateImpl.this.H.setVisibility(0);
            if (AppCompatDelegateImpl.this.H.getParent() instanceof View) {
                ViewCompat.v1((View) AppCompatDelegateImpl.this.H.getParent());
            }
        }
    }

    private class h implements a.b {
        h() {
        }

        public void a(Drawable drawable, int i10) {
            ActionBar C = AppCompatDelegateImpl.this.C();
            if (C != null) {
                C.l0(drawable);
                C.i0(i10);
            }
        }

        public Drawable b() {
            e1 F = e1.F(d(), (AttributeSet) null, new int[]{a.b.homeAsUpIndicator});
            Drawable h10 = F.h(0);
            F.I();
            return h10;
        }

        public void c(int i10) {
            ActionBar C = AppCompatDelegateImpl.this.C();
            if (C != null) {
                C.i0(i10);
            }
        }

        public Context d() {
            return AppCompatDelegateImpl.this.H0();
        }

        public boolean e() {
            ActionBar C = AppCompatDelegateImpl.this.C();
            return (C == null || (C.p() & 4) == 0) ? false : true;
        }
    }

    interface i {
        boolean a(int i10);

        @Nullable
        View onCreatePanelView(int i10);
    }

    private final class j implements m.a {
        j() {
        }

        public void b(@NonNull androidx.appcompat.view.menu.f fVar, boolean z10) {
            AppCompatDelegateImpl.this.t0(fVar);
        }

        public boolean c(@NonNull androidx.appcompat.view.menu.f fVar) {
            Window.Callback Q0 = AppCompatDelegateImpl.this.Q0();
            if (Q0 == null) {
                return true;
            }
            Q0.onMenuOpened(108, fVar);
            return true;
        }
    }

    class k implements b.a {

        /* renamed from: a  reason: collision with root package name */
        private b.a f350a;

        class a extends r3 {
            a() {
            }

            public void b(View view) {
                AppCompatDelegateImpl.this.H.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.I;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.H.getParent() instanceof View) {
                    ViewCompat.v1((View) AppCompatDelegateImpl.this.H.getParent());
                }
                AppCompatDelegateImpl.this.H.t();
                AppCompatDelegateImpl.this.K.u((q3) null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.K = null;
                ViewCompat.v1(appCompatDelegateImpl2.P);
            }
        }

        public k(b.a aVar) {
            this.f350a = aVar;
        }

        public void a(androidx.appcompat.view.b bVar) {
            this.f350a.a(bVar);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.I != null) {
                appCompatDelegateImpl.f309x.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.J);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.H != null) {
                appCompatDelegateImpl2.C0();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.K = ViewCompat.g(appCompatDelegateImpl3.H).b(0.0f);
                AppCompatDelegateImpl.this.K.u(new a());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            d dVar = appCompatDelegateImpl4.f315z;
            if (dVar != null) {
                dVar.O(appCompatDelegateImpl4.G);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.G = null;
            ViewCompat.v1(appCompatDelegateImpl5.P);
            AppCompatDelegateImpl.this.w1();
        }

        public boolean b(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f350a.b(bVar, menu);
        }

        public boolean c(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f350a.c(bVar, menuItem);
        }

        public boolean d(androidx.appcompat.view.b bVar, Menu menu) {
            ViewCompat.v1(AppCompatDelegateImpl.this.P);
            return this.f350a.d(bVar, menu);
        }
    }

    @RequiresApi(17)
    static class l {
        private l() {
        }

        static Context a(@NonNull Context context, @NonNull Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        static void b(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            int i10 = configuration.densityDpi;
            int i11 = configuration2.densityDpi;
            if (i10 != i11) {
                configuration3.densityDpi = i11;
            }
        }

        @DoNotInline
        static void c(Configuration configuration, Locale locale) {
            configuration.setLayoutDirection(locale);
        }

        @DoNotInline
        static void d(Configuration configuration, Locale locale) {
            configuration.setLocale(locale);
        }
    }

    @RequiresApi(21)
    static class m {
        private m() {
        }

        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        @DoNotInline
        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    @RequiresApi(24)
    static class n {
        private n() {
        }

        @DoNotInline
        static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (!locales.equals(locales2)) {
                configuration3.setLocales(locales2);
                configuration3.locale = configuration2.locale;
            }
        }

        @DoNotInline
        static androidx.core.os.m b(Configuration configuration) {
            return androidx.core.os.m.c(configuration.getLocales().toLanguageTags());
        }

        @DoNotInline
        public static void c(androidx.core.os.m mVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(mVar.m()));
        }

        @DoNotInline
        static void d(Configuration configuration, androidx.core.os.m mVar) {
            configuration.setLocales(LocaleList.forLanguageTags(mVar.m()));
        }
    }

    @RequiresApi(26)
    static class o {
        private o() {
        }

        static void a(@NonNull Configuration configuration, @NonNull Configuration configuration2, @NonNull Configuration configuration3) {
            if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                configuration3.colorMode = configuration3.colorMode | (configuration2.colorMode & 3);
            }
            if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                configuration3.colorMode = configuration3.colorMode | (configuration2.colorMode & 12);
            }
        }
    }

    @RequiresApi(33)
    static class p {
        private p() {
        }

        @DoNotInline
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        @DoNotInline
        static OnBackInvokedCallback b(Object obj, AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            i iVar = new i(appCompatDelegateImpl);
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(kotlin.time.f.f92937a, iVar);
            return iVar;
        }

        @DoNotInline
        static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    class q extends androidx.appcompat.view.j {

        /* renamed from: b  reason: collision with root package name */
        private i f353b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f354c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f355d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f356e;

        q(Window.Callback callback) {
            super(callback);
        }

        /* JADX INFO: finally extract failed */
        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f355d = true;
                boolean dispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                this.f355d = false;
                return dispatchKeyEvent;
            } catch (Throwable th2) {
                this.f355d = false;
                throw th2;
            }
        }

        /* JADX INFO: finally extract failed */
        public void c(Window.Callback callback) {
            try {
                this.f354c = true;
                callback.onContentChanged();
                this.f354c = false;
            } catch (Throwable th2) {
                this.f354c = false;
                throw th2;
            }
        }

        /* JADX INFO: finally extract failed */
        public void d(Window.Callback callback, int i10, Menu menu) {
            try {
                this.f356e = true;
                callback.onPanelClosed(i10, menu);
                this.f356e = false;
            } catch (Throwable th2) {
                this.f356e = false;
                throw th2;
            }
        }

        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return this.f355d ? a().dispatchKeyEvent(keyEvent) : AppCompatDelegateImpl.this.A0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.a1(keyEvent.getKeyCode(), keyEvent);
        }

        /* access modifiers changed from: package-private */
        public void e(@Nullable i iVar) {
            this.f353b = iVar;
        }

        /* access modifiers changed from: package-private */
        public final ActionMode f(ActionMode.Callback callback) {
            g.a aVar = new g.a(AppCompatDelegateImpl.this.f306w, callback);
            androidx.appcompat.view.b k02 = AppCompatDelegateImpl.this.k0(aVar);
            if (k02 != null) {
                return aVar.e(k02);
            }
            return null;
        }

        public void onContentChanged() {
            if (this.f354c) {
                a().onContentChanged();
            }
        }

        public boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof androidx.appcompat.view.menu.f)) {
                return super.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
            r0 = r0.onCreatePanelView(r2);
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public android.view.View onCreatePanelView(int r2) {
            /*
                r1 = this;
                androidx.appcompat.app.AppCompatDelegateImpl$i r0 = r1.f353b
                if (r0 == 0) goto L_0x000b
                android.view.View r0 = r0.onCreatePanelView(r2)
                if (r0 == 0) goto L_0x000b
                return r0
            L_0x000b:
                android.view.View r2 = super.onCreatePanelView(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.q.onCreatePanelView(int):android.view.View");
        }

        public boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            AppCompatDelegateImpl.this.d1(i10);
            return true;
        }

        public void onPanelClosed(int i10, Menu menu) {
            if (this.f356e) {
                a().onPanelClosed(i10, menu);
                return;
            }
            super.onPanelClosed(i10, menu);
            AppCompatDelegateImpl.this.e1(i10);
        }

        public boolean onPreparePanel(int i10, View view, Menu menu) {
            androidx.appcompat.view.menu.f fVar = menu instanceof androidx.appcompat.view.menu.f ? (androidx.appcompat.view.menu.f) menu : null;
            if (i10 == 0 && fVar == null) {
                return false;
            }
            boolean z10 = true;
            if (fVar != null) {
                fVar.i0(true);
            }
            i iVar = this.f353b;
            if (iVar == null || !iVar.a(i10)) {
                z10 = false;
            }
            if (!z10) {
                z10 = super.onPreparePanel(i10, view, menu);
            }
            if (fVar != null) {
                fVar.i0(false);
            }
            return z10;
        }

        @RequiresApi(24)
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i10) {
            androidx.appcompat.view.menu.f fVar;
            PanelFeatureState N0 = AppCompatDelegateImpl.this.N0(0, true);
            if (N0 == null || (fVar = N0.f325j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, fVar, i10);
            }
        }

        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @RequiresApi(23)
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            return (!AppCompatDelegateImpl.this.I() || i10 != 0) ? super.onWindowStartingActionMode(callback, i10) : f(callback);
        }
    }

    private class r extends s {

        /* renamed from: c  reason: collision with root package name */
        private final PowerManager f358c;

        r(@NonNull Context context) {
            super();
            this.f358c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        /* access modifiers changed from: package-private */
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        public int c() {
            return m.a(this.f358c) ? 2 : 1;
        }

        public void e() {
            AppCompatDelegateImpl.this.h();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @VisibleForTesting
    abstract class s {

        /* renamed from: a  reason: collision with root package name */
        private BroadcastReceiver f360a;

        class a extends BroadcastReceiver {
            a() {
            }

            public void onReceive(Context context, Intent intent) {
                s.this.e();
            }
        }

        s() {
        }

        /* access modifiers changed from: package-private */
        public void a() {
            BroadcastReceiver broadcastReceiver = this.f360a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.f306w.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f360a = null;
            }
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public abstract IntentFilter b();

        /* access modifiers changed from: package-private */
        public abstract int c();

        /* access modifiers changed from: package-private */
        public boolean d() {
            return this.f360a != null;
        }

        /* access modifiers changed from: package-private */
        public abstract void e();

        /* access modifiers changed from: package-private */
        public void f() {
            a();
            IntentFilter b10 = b();
            if (b10 != null && b10.countActions() != 0) {
                if (this.f360a == null) {
                    this.f360a = new a();
                }
                AppCompatDelegateImpl.this.f306w.registerReceiver(this.f360a, b10);
            }
        }
    }

    private class t extends s {

        /* renamed from: c  reason: collision with root package name */
        private final w f363c;

        t(@NonNull w wVar) {
            super();
            this.f363c = wVar;
        }

        /* access modifiers changed from: package-private */
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        public int c() {
            return this.f363c.d() ? 2 : 1;
        }

        public void e() {
            AppCompatDelegateImpl.this.h();
        }
    }

    @RequiresApi(17)
    private static class u {
        private u() {
        }

        static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    private class v extends ContentFrameLayout {
        public v(Context context) {
            super(context);
        }

        private boolean b(int i10, int i11) {
            return i10 < -5 || i11 < -5 || i10 > getWidth() + 5 || i11 > getHeight() + 5;
        }

        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.A0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.v0(0);
            return true;
        }

        public void setBackgroundResource(int i10) {
            setBackgroundDrawable(e.a.b(getContext(), i10));
        }
    }

    private final class w implements m.a {
        w() {
        }

        public void b(@NonNull androidx.appcompat.view.menu.f fVar, boolean z10) {
            androidx.appcompat.view.menu.f G = fVar.G();
            boolean z11 = G != fVar;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z11) {
                fVar = G;
            }
            PanelFeatureState F0 = appCompatDelegateImpl.F0(fVar);
            if (F0 == null) {
                return;
            }
            if (z11) {
                AppCompatDelegateImpl.this.s0(F0.f316a, F0, G);
                AppCompatDelegateImpl.this.w0(F0, true);
                return;
            }
            AppCompatDelegateImpl.this.w0(F0, z10);
        }

        public boolean c(@NonNull androidx.appcompat.view.menu.f fVar) {
            Window.Callback Q0;
            if (fVar != fVar.G()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.Y || (Q0 = appCompatDelegateImpl.Q0()) == null || AppCompatDelegateImpl.this.f307w2) {
                return true;
            }
            Q0.onMenuOpened(108, fVar);
            return true;
        }
    }

    AppCompatDelegateImpl(Activity activity, d dVar) {
        this(activity, (Window) null, dVar, activity);
    }

    AppCompatDelegateImpl(Dialog dialog, d dVar) {
        this(dialog.getContext(), dialog.getWindow(), dVar, dialog);
    }

    AppCompatDelegateImpl(Context context, Activity activity, d dVar) {
        this(context, (Window) null, dVar, activity);
    }

    AppCompatDelegateImpl(Context context, Window window, d dVar) {
        this(context, window, dVar, context);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0036, code lost:
        r3 = f292cc;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private AppCompatDelegateImpl(android.content.Context r3, android.view.Window r4, androidx.appcompat.app.d r5, java.lang.Object r6) {
        /*
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.K = r0
            r0 = 1
            r2.L = r0
            r0 = -100
            r2.f314y2 = r0
            androidx.appcompat.app.AppCompatDelegateImpl$b r1 = new androidx.appcompat.app.AppCompatDelegateImpl$b
            r1.<init>()
            r2.S4 = r1
            r2.f306w = r3
            r2.f315z = r5
            r2.f303v = r6
            int r3 = r2.f314y2
            if (r3 != r0) goto L_0x0032
            boolean r3 = r6 instanceof android.app.Dialog
            if (r3 == 0) goto L_0x0032
            androidx.appcompat.app.AppCompatActivity r3 = r2.t1()
            if (r3 == 0) goto L_0x0032
            androidx.appcompat.app.AppCompatDelegate r3 = r3.V0()
            int r3 = r3.x()
            r2.f314y2 = r3
        L_0x0032:
            int r3 = r2.f314y2
            if (r3 != r0) goto L_0x0059
            androidx.collection.l<java.lang.String, java.lang.Integer> r3 = f292cc
            java.lang.Class r5 = r6.getClass()
            java.lang.String r5 = r5.getName()
            java.lang.Object r5 = r3.get(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L_0x0059
            int r5 = r5.intValue()
            r2.f314y2 = r5
            java.lang.Class r5 = r6.getClass()
            java.lang.String r5 = r5.getName()
            r3.remove(r5)
        L_0x0059:
            if (r4 == 0) goto L_0x005e
            r2.p0(r4)
        L_0x005e:
            androidx.appcompat.widget.g.i()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.<init>(android.content.Context, android.view.Window, androidx.appcompat.app.d, java.lang.Object):void");
    }

    private void D0() {
        if (!this.M) {
            this.P = y0();
            CharSequence P0 = P0();
            if (!TextUtils.isEmpty(P0)) {
                a0 a0Var = this.D;
                if (a0Var != null) {
                    a0Var.setWindowTitle(P0);
                } else if (h1() != null) {
                    h1().B0(P0);
                } else {
                    TextView textView = this.Q;
                    if (textView != null) {
                        textView.setText(P0);
                    }
                }
            }
            o0();
            f1(this.P);
            this.M = true;
            PanelFeatureState N0 = N0(0, false);
            if (this.f307w2) {
                return;
            }
            if (N0 == null || N0.f325j == null) {
                V0(108);
            }
        }
    }

    private void E0() {
        if (this.f309x == null) {
            Object obj = this.f303v;
            if (obj instanceof Activity) {
                p0(((Activity) obj).getWindow());
            }
        }
        if (this.f309x == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    @NonNull
    private static Configuration G0(@NonNull Configuration configuration, @Nullable Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (!(configuration2 == null || configuration.diff(configuration2) == 0)) {
            float f10 = configuration.fontScale;
            float f11 = configuration2.fontScale;
            if (f10 != f11) {
                configuration3.fontScale = f11;
            }
            int i10 = configuration.mcc;
            int i11 = configuration2.mcc;
            if (i10 != i11) {
                configuration3.mcc = i11;
            }
            int i12 = configuration.mnc;
            int i13 = configuration2.mnc;
            if (i12 != i13) {
                configuration3.mnc = i13;
            }
            int i14 = Build.VERSION.SDK_INT;
            n.a(configuration, configuration2, configuration3);
            int i15 = configuration.touchscreen;
            int i16 = configuration2.touchscreen;
            if (i15 != i16) {
                configuration3.touchscreen = i16;
            }
            int i17 = configuration.keyboard;
            int i18 = configuration2.keyboard;
            if (i17 != i18) {
                configuration3.keyboard = i18;
            }
            int i19 = configuration.keyboardHidden;
            int i20 = configuration2.keyboardHidden;
            if (i19 != i20) {
                configuration3.keyboardHidden = i20;
            }
            int i21 = configuration.navigation;
            int i22 = configuration2.navigation;
            if (i21 != i22) {
                configuration3.navigation = i22;
            }
            int i23 = configuration.navigationHidden;
            int i24 = configuration2.navigationHidden;
            if (i23 != i24) {
                configuration3.navigationHidden = i24;
            }
            int i25 = configuration.orientation;
            int i26 = configuration2.orientation;
            if (i25 != i26) {
                configuration3.orientation = i26;
            }
            int i27 = configuration.screenLayout & 15;
            int i28 = configuration2.screenLayout;
            if (i27 != (i28 & 15)) {
                configuration3.screenLayout |= i28 & 15;
            }
            int i29 = configuration.screenLayout & 192;
            int i30 = configuration2.screenLayout;
            if (i29 != (i30 & 192)) {
                configuration3.screenLayout |= i30 & 192;
            }
            int i31 = configuration.screenLayout & 48;
            int i32 = configuration2.screenLayout;
            if (i31 != (i32 & 48)) {
                configuration3.screenLayout |= i32 & 48;
            }
            int i33 = configuration.screenLayout & 768;
            int i34 = configuration2.screenLayout;
            if (i33 != (i34 & 768)) {
                configuration3.screenLayout |= i34 & 768;
            }
            if (i14 >= 26) {
                o.a(configuration, configuration2, configuration3);
            }
            int i35 = configuration.uiMode & 15;
            int i36 = configuration2.uiMode;
            if (i35 != (i36 & 15)) {
                configuration3.uiMode |= i36 & 15;
            }
            int i37 = configuration.uiMode & 48;
            int i38 = configuration2.uiMode;
            if (i37 != (i38 & 48)) {
                configuration3.uiMode |= i38 & 48;
            }
            int i39 = configuration.screenWidthDp;
            int i40 = configuration2.screenWidthDp;
            if (i39 != i40) {
                configuration3.screenWidthDp = i40;
            }
            int i41 = configuration.screenHeightDp;
            int i42 = configuration2.screenHeightDp;
            if (i41 != i42) {
                configuration3.screenHeightDp = i42;
            }
            int i43 = configuration.smallestScreenWidthDp;
            int i44 = configuration2.smallestScreenWidthDp;
            if (i43 != i44) {
                configuration3.smallestScreenWidthDp = i44;
            }
            l.b(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    private int I0(Context context) {
        if (!this.f308w3 && (this.f303v instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f303v.getClass()), Build.VERSION.SDK_INT >= 29 ? 269221888 : 786432);
                if (activityInfo != null) {
                    this.V2 = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e10);
                this.V2 = 0;
            }
        }
        this.f308w3 = true;
        return this.V2;
    }

    private s J0(@NonNull Context context) {
        if (this.M3 == null) {
            this.M3 = new r(context);
        }
        return this.M3;
    }

    private s L0(@NonNull Context context) {
        if (this.E3 == null) {
            this.E3 = new t(w.a(context));
        }
        return this.E3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void R0() {
        /*
            r3 = this;
            r3.D0()
            boolean r0 = r3.Y
            if (r0 == 0) goto L_0x0037
            androidx.appcompat.app.ActionBar r0 = r3.A
            if (r0 == 0) goto L_0x000c
            goto L_0x0037
        L_0x000c:
            java.lang.Object r0 = r3.f303v
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L_0x0020
            androidx.appcompat.app.x r0 = new androidx.appcompat.app.x
            java.lang.Object r1 = r3.f303v
            android.app.Activity r1 = (android.app.Activity) r1
            boolean r2 = r3.Z
            r0.<init>(r1, r2)
        L_0x001d:
            r3.A = r0
            goto L_0x002e
        L_0x0020:
            boolean r0 = r0 instanceof android.app.Dialog
            if (r0 == 0) goto L_0x002e
            androidx.appcompat.app.x r0 = new androidx.appcompat.app.x
            java.lang.Object r1 = r3.f303v
            android.app.Dialog r1 = (android.app.Dialog) r1
            r0.<init>((android.app.Dialog) r1)
            goto L_0x001d
        L_0x002e:
            androidx.appcompat.app.ActionBar r0 = r3.A
            if (r0 == 0) goto L_0x0037
            boolean r1 = r3.G5
            r0.X(r1)
        L_0x0037:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.R0():void");
    }

    private boolean S0(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.f324i;
        if (view != null) {
            panelFeatureState.f323h = view;
            return true;
        } else if (panelFeatureState.f325j == null) {
            return false;
        } else {
            if (this.F == null) {
                this.F = new w();
            }
            View view2 = (View) panelFeatureState.c(this.F);
            panelFeatureState.f323h = view2;
            return view2 != null;
        }
    }

    private boolean T0(PanelFeatureState panelFeatureState) {
        panelFeatureState.h(H0());
        panelFeatureState.f322g = new v(panelFeatureState.f327l);
        panelFeatureState.f318c = 81;
        return true;
    }

    private boolean U0(PanelFeatureState panelFeatureState) {
        Resources.Theme theme;
        Context context = this.f306w;
        int i10 = panelFeatureState.f316a;
        if ((i10 == 0 || i10 == 108) && this.D != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme2 = context.getTheme();
            theme2.resolveAttribute(a.b.actionBarTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                theme = context.getResources().newTheme();
                theme.setTo(theme2);
                theme.applyStyle(typedValue.resourceId, true);
                theme.resolveAttribute(a.b.actionBarWidgetTheme, typedValue, true);
            } else {
                theme2.resolveAttribute(a.b.actionBarWidgetTheme, typedValue, true);
                theme = null;
            }
            if (typedValue.resourceId != 0) {
                if (theme == null) {
                    theme = context.getResources().newTheme();
                    theme.setTo(theme2);
                }
                theme.applyStyle(typedValue.resourceId, true);
            }
            if (theme != null) {
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(theme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.f fVar = new androidx.appcompat.view.menu.f(context);
        fVar.X(this);
        panelFeatureState.g(fVar);
        return true;
    }

    private void V0(int i10) {
        this.M4 = (1 << i10) | this.M4;
        if (!this.E4) {
            ViewCompat.p1(this.f309x.getDecorView(), this.S4);
            this.E4 = true;
        }
    }

    private boolean Z0(int i10, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState N0 = N0(i10, true);
        if (!N0.f330o) {
            return j1(N0, keyEvent);
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x006a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean c1(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            androidx.appcompat.view.b r0 = r4.G
            r1 = 0
            if (r0 == 0) goto L_0x0006
            return r1
        L_0x0006:
            r0 = 1
            androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState r2 = r4.N0(r5, r0)
            if (r5 != 0) goto L_0x0043
            androidx.appcompat.widget.a0 r5 = r4.D
            if (r5 == 0) goto L_0x0043
            boolean r5 = r5.c()
            if (r5 == 0) goto L_0x0043
            android.content.Context r5 = r4.f306w
            android.view.ViewConfiguration r5 = android.view.ViewConfiguration.get(r5)
            boolean r5 = r5.hasPermanentMenuKey()
            if (r5 != 0) goto L_0x0043
            androidx.appcompat.widget.a0 r5 = r4.D
            boolean r5 = r5.f()
            if (r5 != 0) goto L_0x003c
            boolean r5 = r4.f307w2
            if (r5 != 0) goto L_0x0062
            boolean r5 = r4.j1(r2, r6)
            if (r5 == 0) goto L_0x0062
            androidx.appcompat.widget.a0 r5 = r4.D
            boolean r0 = r5.e()
            goto L_0x0068
        L_0x003c:
            androidx.appcompat.widget.a0 r5 = r4.D
            boolean r0 = r5.d()
            goto L_0x0068
        L_0x0043:
            boolean r5 = r2.f330o
            if (r5 != 0) goto L_0x0064
            boolean r3 = r2.f329n
            if (r3 == 0) goto L_0x004c
            goto L_0x0064
        L_0x004c:
            boolean r5 = r2.f328m
            if (r5 == 0) goto L_0x0062
            boolean r5 = r2.f333r
            if (r5 == 0) goto L_0x005b
            r2.f328m = r1
            boolean r5 = r4.j1(r2, r6)
            goto L_0x005c
        L_0x005b:
            r5 = r0
        L_0x005c:
            if (r5 == 0) goto L_0x0062
            r4.g1(r2, r6)
            goto L_0x0068
        L_0x0062:
            r0 = r1
            goto L_0x0068
        L_0x0064:
            r4.w0(r2, r0)
            r0 = r5
        L_0x0068:
            if (r0 == 0) goto L_0x0085
            android.content.Context r5 = r4.f306w
            android.content.Context r5 = r5.getApplicationContext()
            java.lang.String r6 = "audio"
            java.lang.Object r5 = r5.getSystemService(r6)
            android.media.AudioManager r5 = (android.media.AudioManager) r5
            if (r5 == 0) goto L_0x007e
            r5.playSoundEffect(r1)
            goto L_0x0085
        L_0x007e:
            java.lang.String r5 = "AppCompatDelegate"
            java.lang.String r6 = "Couldn't get audio manager"
            android.util.Log.w(r5, r6)
        L_0x0085:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.c1(int, android.view.KeyEvent):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:61:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void g1(androidx.appcompat.app.AppCompatDelegateImpl.PanelFeatureState r13, android.view.KeyEvent r14) {
        /*
            r12 = this;
            boolean r0 = r13.f330o
            if (r0 != 0) goto L_0x00f8
            boolean r0 = r12.f307w2
            if (r0 == 0) goto L_0x000a
            goto L_0x00f8
        L_0x000a:
            int r0 = r13.f316a
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x0027
            android.content.Context r0 = r12.f306w
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.screenLayout
            r0 = r0 & 15
            r3 = 4
            if (r0 != r3) goto L_0x0023
            r0 = r2
            goto L_0x0024
        L_0x0023:
            r0 = r1
        L_0x0024:
            if (r0 == 0) goto L_0x0027
            return
        L_0x0027:
            android.view.Window$Callback r0 = r12.Q0()
            if (r0 == 0) goto L_0x003b
            int r3 = r13.f316a
            androidx.appcompat.view.menu.f r4 = r13.f325j
            boolean r0 = r0.onMenuOpened(r3, r4)
            if (r0 != 0) goto L_0x003b
            r12.w0(r13, r2)
            return
        L_0x003b:
            android.content.Context r0 = r12.f306w
            java.lang.String r3 = "window"
            java.lang.Object r0 = r0.getSystemService(r3)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            if (r0 != 0) goto L_0x0048
            return
        L_0x0048:
            boolean r14 = r12.j1(r13, r14)
            if (r14 != 0) goto L_0x004f
            return
        L_0x004f:
            android.view.ViewGroup r14 = r13.f322g
            r3 = -2
            if (r14 == 0) goto L_0x006a
            boolean r4 = r13.f332q
            if (r4 == 0) goto L_0x0059
            goto L_0x006a
        L_0x0059:
            android.view.View r14 = r13.f324i
            if (r14 == 0) goto L_0x00cc
            android.view.ViewGroup$LayoutParams r14 = r14.getLayoutParams()
            if (r14 == 0) goto L_0x00cc
            int r14 = r14.width
            r4 = -1
            if (r14 != r4) goto L_0x00cc
            r5 = r4
            goto L_0x00cd
        L_0x006a:
            if (r14 != 0) goto L_0x0077
            boolean r14 = r12.T0(r13)
            if (r14 == 0) goto L_0x0076
            android.view.ViewGroup r14 = r13.f322g
            if (r14 != 0) goto L_0x0086
        L_0x0076:
            return
        L_0x0077:
            boolean r4 = r13.f332q
            if (r4 == 0) goto L_0x0086
            int r14 = r14.getChildCount()
            if (r14 <= 0) goto L_0x0086
            android.view.ViewGroup r14 = r13.f322g
            r14.removeAllViews()
        L_0x0086:
            boolean r14 = r12.S0(r13)
            if (r14 == 0) goto L_0x00f6
            boolean r14 = r13.d()
            if (r14 != 0) goto L_0x0093
            goto L_0x00f6
        L_0x0093:
            android.view.View r14 = r13.f323h
            android.view.ViewGroup$LayoutParams r14 = r14.getLayoutParams()
            if (r14 != 0) goto L_0x00a0
            android.view.ViewGroup$LayoutParams r14 = new android.view.ViewGroup$LayoutParams
            r14.<init>(r3, r3)
        L_0x00a0:
            int r4 = r13.f317b
            android.view.ViewGroup r5 = r13.f322g
            r5.setBackgroundResource(r4)
            android.view.View r4 = r13.f323h
            android.view.ViewParent r4 = r4.getParent()
            boolean r5 = r4 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x00b8
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            android.view.View r5 = r13.f323h
            r4.removeView(r5)
        L_0x00b8:
            android.view.ViewGroup r4 = r13.f322g
            android.view.View r5 = r13.f323h
            r4.addView(r5, r14)
            android.view.View r14 = r13.f323h
            boolean r14 = r14.hasFocus()
            if (r14 != 0) goto L_0x00cc
            android.view.View r14 = r13.f323h
            r14.requestFocus()
        L_0x00cc:
            r5 = r3
        L_0x00cd:
            r13.f329n = r1
            android.view.WindowManager$LayoutParams r14 = new android.view.WindowManager$LayoutParams
            r6 = -2
            int r7 = r13.f319d
            int r8 = r13.f320e
            r9 = 1002(0x3ea, float:1.404E-42)
            r10 = 8519680(0x820000, float:1.1938615E-38)
            r11 = -3
            r4 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            int r1 = r13.f318c
            r14.gravity = r1
            int r1 = r13.f321f
            r14.windowAnimations = r1
            android.view.ViewGroup r1 = r13.f322g
            r0.addView(r1, r14)
            r13.f330o = r2
            int r13 = r13.f316a
            if (r13 != 0) goto L_0x00f5
            r12.w1()
        L_0x00f5:
            return
        L_0x00f6:
            r13.f332q = r2
        L_0x00f8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.g1(androidx.appcompat.app.AppCompatDelegateImpl$PanelFeatureState, android.view.KeyEvent):void");
    }

    private boolean i1(PanelFeatureState panelFeatureState, int i10, KeyEvent keyEvent, int i11) {
        androidx.appcompat.view.menu.f fVar;
        boolean z10 = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.f328m || j1(panelFeatureState, keyEvent)) && (fVar = panelFeatureState.f325j) != null) {
            z10 = fVar.performShortcut(i10, keyEvent, i11);
        }
        if (z10 && (i11 & 1) == 0 && this.D == null) {
            w0(panelFeatureState, true);
        }
        return z10;
    }

    private boolean j1(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        a0 a0Var;
        a0 a0Var2;
        a0 a0Var3;
        if (this.f307w2) {
            return false;
        }
        if (panelFeatureState.f328m) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.V1;
        if (!(panelFeatureState2 == null || panelFeatureState2 == panelFeatureState)) {
            w0(panelFeatureState2, false);
        }
        Window.Callback Q0 = Q0();
        if (Q0 != null) {
            panelFeatureState.f324i = Q0.onCreatePanelView(panelFeatureState.f316a);
        }
        int i10 = panelFeatureState.f316a;
        boolean z10 = i10 == 0 || i10 == 108;
        if (z10 && (a0Var3 = this.D) != null) {
            a0Var3.setMenuPrepared();
        }
        if (panelFeatureState.f324i == null && (!z10 || !(h1() instanceof u))) {
            androidx.appcompat.view.menu.f fVar = panelFeatureState.f325j;
            if (fVar == null || panelFeatureState.f333r) {
                if (fVar == null && (!U0(panelFeatureState) || panelFeatureState.f325j == null)) {
                    return false;
                }
                if (z10 && this.D != null) {
                    if (this.E == null) {
                        this.E = new j();
                    }
                    this.D.setMenu(panelFeatureState.f325j, this.E);
                }
                panelFeatureState.f325j.m0();
                if (!Q0.onCreatePanelMenu(panelFeatureState.f316a, panelFeatureState.f325j)) {
                    panelFeatureState.g((androidx.appcompat.view.menu.f) null);
                    if (z10 && (a0Var2 = this.D) != null) {
                        a0Var2.setMenu((Menu) null, this.E);
                    }
                    return false;
                }
                panelFeatureState.f333r = false;
            }
            panelFeatureState.f325j.m0();
            Bundle bundle = panelFeatureState.f336u;
            if (bundle != null) {
                panelFeatureState.f325j.T(bundle);
                panelFeatureState.f336u = null;
            }
            if (!Q0.onPreparePanel(0, panelFeatureState.f324i, panelFeatureState.f325j)) {
                if (z10 && (a0Var = this.D) != null) {
                    a0Var.setMenu((Menu) null, this.E);
                }
                panelFeatureState.f325j.l0();
                return false;
            }
            boolean z11 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.f331p = z11;
            panelFeatureState.f325j.setQwertyMode(z11);
            panelFeatureState.f325j.l0();
        }
        panelFeatureState.f328m = true;
        panelFeatureState.f329n = false;
        this.V1 = panelFeatureState;
        return true;
    }

    private void k1(boolean z10) {
        a0 a0Var = this.D;
        if (a0Var == null || !a0Var.c() || (ViewConfiguration.get(this.f306w).hasPermanentMenuKey() && !this.D.h())) {
            PanelFeatureState N0 = N0(0, true);
            N0.f332q = true;
            w0(N0, false);
            g1(N0, (KeyEvent) null);
            return;
        }
        Window.Callback Q0 = Q0();
        if (this.D.f() && z10) {
            this.D.d();
            if (!this.f307w2) {
                Q0.onPanelClosed(108, N0(0, true).f325j);
            }
        } else if (Q0 != null && !this.f307w2) {
            if (this.E4 && (this.M4 & 1) != 0) {
                this.f309x.getDecorView().removeCallbacks(this.S4);
                this.S4.run();
            }
            PanelFeatureState N02 = N0(0, true);
            androidx.appcompat.view.menu.f fVar = N02.f325j;
            if (fVar != null && !N02.f333r && Q0.onPreparePanel(0, N02.f324i, fVar)) {
                Q0.onMenuOpened(108, N02.f325j);
                this.D.e();
            }
        }
    }

    private int l1(int i10) {
        if (i10 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        } else if (i10 != 9) {
            return i10;
        } else {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            return 109;
        }
    }

    private boolean m0(boolean z10) {
        return n0(z10, true);
    }

    private boolean n0(boolean z10, boolean z11) {
        if (this.f307w2) {
            return false;
        }
        int r02 = r0();
        int W0 = W0(this.f306w, r02);
        androidx.core.os.m q02 = Build.VERSION.SDK_INT < 33 ? q0(this.f306w) : null;
        if (!z11 && q02 != null) {
            q02 = M0(this.f306w.getResources().getConfiguration());
        }
        boolean v12 = v1(W0, q02, z10);
        if (r02 == 0) {
            L0(this.f306w).f();
        } else {
            s sVar = this.E3;
            if (sVar != null) {
                sVar.a();
            }
        }
        if (r02 == 3) {
            J0(this.f306w).f();
        } else {
            s sVar2 = this.M3;
            if (sVar2 != null) {
                sVar2.a();
            }
        }
        return v12;
    }

    private void o0() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.P.findViewById(16908290);
        View decorView = this.f309x.getDecorView();
        contentFrameLayout.setDecorPadding(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray obtainStyledAttributes = this.f306w.obtainStyledAttributes(a.m.AppCompatTheme);
        obtainStyledAttributes.getValue(a.m.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        obtainStyledAttributes.getValue(a.m.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        int i10 = a.m.AppCompatTheme_windowFixedWidthMajor;
        if (obtainStyledAttributes.hasValue(i10)) {
            obtainStyledAttributes.getValue(i10, contentFrameLayout.getFixedWidthMajor());
        }
        int i11 = a.m.AppCompatTheme_windowFixedWidthMinor;
        if (obtainStyledAttributes.hasValue(i11)) {
            obtainStyledAttributes.getValue(i11, contentFrameLayout.getFixedWidthMinor());
        }
        int i12 = a.m.AppCompatTheme_windowFixedHeightMajor;
        if (obtainStyledAttributes.hasValue(i12)) {
            obtainStyledAttributes.getValue(i12, contentFrameLayout.getFixedHeightMajor());
        }
        int i13 = a.m.AppCompatTheme_windowFixedHeightMinor;
        if (obtainStyledAttributes.hasValue(i13)) {
            obtainStyledAttributes.getValue(i13, contentFrameLayout.getFixedHeightMinor());
        }
        obtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void p0(@NonNull Window window) {
        if (this.f309x == null) {
            Window.Callback callback = window.getCallback();
            if (!(callback instanceof q)) {
                q qVar = new q(callback);
                this.f312y = qVar;
                window.setCallback(qVar);
                e1 F2 = e1.F(this.f306w, (AttributeSet) null, f297pc);
                Drawable i10 = F2.i(0);
                if (i10 != null) {
                    window.setBackgroundDrawable(i10);
                }
                F2.I();
                this.f309x = window;
                if (Build.VERSION.SDK_INT >= 33 && this.P9 == null) {
                    g0((OnBackInvokedDispatcher) null);
                    return;
                }
                return;
            }
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        throw new IllegalStateException("AppCompat has already installed itself into the Window");
    }

    private boolean p1(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f309x.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ViewCompat.O0((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int r0() {
        int i10 = this.f314y2;
        return i10 != -100 ? i10 : AppCompatDelegate.v();
    }

    private void s1() {
        if (this.M) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    @Nullable
    private AppCompatActivity t1() {
        Context context = this.f306w;
        while (context != null) {
            if (!(context instanceof AppCompatActivity)) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                return (AppCompatActivity) context;
            }
        }
        return null;
    }

    private void u0() {
        s sVar = this.E3;
        if (sVar != null) {
            sVar.a();
        }
        s sVar2 = this.M3;
        if (sVar2 != null) {
            sVar2.a();
        }
    }

    private void u1(Configuration configuration) {
        Activity activity = (Activity) this.f303v;
        if (activity instanceof x) {
            if (!((x) activity).getLifecycle().b().isAtLeast(Lifecycle.State.CREATED)) {
                return;
            }
        } else if (!this.f305v2 || this.f307w2) {
            return;
        }
        activity.onConfigurationChanged(configuration);
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x0082  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean v1(int r9, @androidx.annotation.Nullable androidx.core.os.m r10, boolean r11) {
        /*
            r8 = this;
            android.content.Context r1 = r8.f306w
            r4 = 0
            r5 = 0
            r0 = r8
            r2 = r9
            r3 = r10
            android.content.res.Configuration r0 = r0.x0(r1, r2, r3, r4, r5)
            android.content.Context r1 = r8.f306w
            int r1 = r8.I0(r1)
            android.content.res.Configuration r2 = r8.f311x2
            if (r2 != 0) goto L_0x001f
            android.content.Context r2 = r8.f306w
            android.content.res.Resources r2 = r2.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
        L_0x001f:
            int r3 = r2.uiMode
            r3 = r3 & 48
            int r4 = r0.uiMode
            r4 = r4 & 48
            androidx.core.os.m r2 = r8.M0(r2)
            r5 = 0
            if (r10 != 0) goto L_0x0030
            r0 = r5
            goto L_0x0034
        L_0x0030:
            androidx.core.os.m r0 = r8.M0(r0)
        L_0x0034:
            r6 = 0
            if (r3 == r4) goto L_0x003a
            r3 = 512(0x200, float:7.175E-43)
            goto L_0x003b
        L_0x003a:
            r3 = r6
        L_0x003b:
            if (r0 == 0) goto L_0x0047
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0047
            r2 = r3 | 4
            r3 = r2 | 8192(0x2000, float:1.14794E-41)
        L_0x0047:
            int r2 = ~r1
            r2 = r2 & r3
            r7 = 1
            if (r2 == 0) goto L_0x0071
            if (r11 == 0) goto L_0x0071
            boolean r11 = r8.f301i2
            if (r11 == 0) goto L_0x0071
            boolean r11 = f291ad
            if (r11 != 0) goto L_0x005a
            boolean r11 = r8.f305v2
            if (r11 == 0) goto L_0x0071
        L_0x005a:
            java.lang.Object r11 = r8.f303v
            boolean r2 = r11 instanceof android.app.Activity
            if (r2 == 0) goto L_0x0071
            android.app.Activity r11 = (android.app.Activity) r11
            boolean r11 = r11.isChild()
            if (r11 != 0) goto L_0x0071
            java.lang.Object r11 = r8.f303v
            android.app.Activity r11 = (android.app.Activity) r11
            androidx.core.app.b.j(r11)
            r11 = r7
            goto L_0x0072
        L_0x0071:
            r11 = r6
        L_0x0072:
            if (r11 != 0) goto L_0x007f
            if (r3 == 0) goto L_0x007f
            r11 = r3 & r1
            if (r11 != r3) goto L_0x007b
            r6 = r7
        L_0x007b:
            r8.x1(r4, r0, r6, r5)
            goto L_0x0080
        L_0x007f:
            r7 = r11
        L_0x0080:
            if (r7 == 0) goto L_0x009c
            java.lang.Object r11 = r8.f303v
            boolean r1 = r11 instanceof androidx.appcompat.app.AppCompatActivity
            if (r1 == 0) goto L_0x009c
            r1 = r3 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0091
            androidx.appcompat.app.AppCompatActivity r11 = (androidx.appcompat.app.AppCompatActivity) r11
            r11.a1(r9)
        L_0x0091:
            r9 = r3 & 4
            if (r9 == 0) goto L_0x009c
            java.lang.Object r9 = r8.f303v
            androidx.appcompat.app.AppCompatActivity r9 = (androidx.appcompat.app.AppCompatActivity) r9
            r9.Z0(r10)
        L_0x009c:
            if (r7 == 0) goto L_0x00b1
            if (r0 == 0) goto L_0x00b1
            android.content.Context r9 = r8.f306w
            android.content.res.Resources r9 = r9.getResources()
            android.content.res.Configuration r9 = r9.getConfiguration()
            androidx.core.os.m r9 = r8.M0(r9)
            r8.n1(r9)
        L_0x00b1:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.v1(int, androidx.core.os.m, boolean):boolean");
    }

    @NonNull
    private Configuration x0(@NonNull Context context, int i10, @Nullable androidx.core.os.m mVar, @Nullable Configuration configuration, boolean z10) {
        int i11 = i10 != 1 ? i10 != 2 ? z10 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & -49);
        if (mVar != null) {
            m1(configuration2, mVar);
        }
        return configuration2;
    }

    private void x1(int i10, @Nullable androidx.core.os.m mVar, boolean z10, @Nullable Configuration configuration) {
        Resources resources = this.f306w.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i10 | (resources.getConfiguration().uiMode & -49);
        if (mVar != null) {
            m1(configuration2, mVar);
        }
        resources.updateConfiguration(configuration2, (DisplayMetrics) null);
        if (Build.VERSION.SDK_INT < 26) {
            r.a(resources);
        }
        int i11 = this.O2;
        if (i11 != 0) {
            this.f306w.setTheme(i11);
            this.f306w.getTheme().applyStyle(this.O2, true);
        }
        if (z10 && (this.f303v instanceof Activity)) {
            u1(configuration2);
        }
    }

    private ViewGroup y0() {
        ViewGroup viewGroup;
        TypedArray obtainStyledAttributes = this.f306w.obtainStyledAttributes(a.m.AppCompatTheme);
        int i10 = a.m.AppCompatTheme_windowActionBar;
        if (obtainStyledAttributes.hasValue(i10)) {
            if (obtainStyledAttributes.getBoolean(a.m.AppCompatTheme_windowNoTitle, false)) {
                V(1);
            } else if (obtainStyledAttributes.getBoolean(i10, false)) {
                V(108);
            }
            if (obtainStyledAttributes.getBoolean(a.m.AppCompatTheme_windowActionBarOverlay, false)) {
                V(109);
            }
            if (obtainStyledAttributes.getBoolean(a.m.AppCompatTheme_windowActionModeOverlay, false)) {
                V(10);
            }
            this.f300i1 = obtainStyledAttributes.getBoolean(a.m.AppCompatTheme_android_windowIsFloating, false);
            obtainStyledAttributes.recycle();
            E0();
            this.f309x.getDecorView();
            LayoutInflater from = LayoutInflater.from(this.f306w);
            if (this.f304v1) {
                viewGroup = (ViewGroup) from.inflate(this.f298b1 ? a.j.abc_screen_simple_overlay_action_mode : a.j.abc_screen_simple, (ViewGroup) null);
            } else if (this.f300i1) {
                viewGroup = (ViewGroup) from.inflate(a.j.abc_dialog_title_material, (ViewGroup) null);
                this.Z = false;
                this.Y = false;
            } else if (this.Y) {
                TypedValue typedValue = new TypedValue();
                this.f306w.getTheme().resolveAttribute(a.b.actionBarTheme, typedValue, true);
                viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f306w, typedValue.resourceId) : this.f306w).inflate(a.j.abc_screen_toolbar, (ViewGroup) null);
                a0 a0Var = (a0) viewGroup.findViewById(a.g.decor_content_parent);
                this.D = a0Var;
                a0Var.setWindowCallback(Q0());
                if (this.Z) {
                    this.D.j(109);
                }
                if (this.W) {
                    this.D.j(2);
                }
                if (this.X) {
                    this.D.j(5);
                }
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                ViewCompat.a2(viewGroup, new c());
                if (this.D == null) {
                    this.Q = (TextView) viewGroup.findViewById(a.g.title);
                }
                p1.c(viewGroup);
                ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(a.g.action_bar_activity_content);
                ViewGroup viewGroup2 = (ViewGroup) this.f309x.findViewById(16908290);
                if (viewGroup2 != null) {
                    while (viewGroup2.getChildCount() > 0) {
                        View childAt = viewGroup2.getChildAt(0);
                        viewGroup2.removeViewAt(0);
                        contentFrameLayout.addView(childAt);
                    }
                    viewGroup2.setId(-1);
                    contentFrameLayout.setId(16908290);
                    if (viewGroup2 instanceof FrameLayout) {
                        ((FrameLayout) viewGroup2).setForeground((Drawable) null);
                    }
                }
                this.f309x.setContentView(viewGroup);
                contentFrameLayout.setAttachListener(new e());
                return viewGroup;
            }
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.Y + ", windowActionBarOverlay: " + this.Z + ", android:windowIsFloating: " + this.f300i1 + ", windowActionModeOverlay: " + this.f298b1 + ", windowNoTitle: " + this.f304v1 + " }");
        }
        obtainStyledAttributes.recycle();
        throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
    }

    private void z1(View view) {
        int i10;
        Context context;
        if ((ViewCompat.C0(view) & 8192) != 0) {
            context = this.f306w;
            i10 = a.d.abc_decor_view_status_guard_light;
        } else {
            context = this.f306w;
            i10 = a.d.abc_decor_view_status_guard;
        }
        view.setBackgroundColor(ContextCompat.getColor(context, i10));
    }

    /* access modifiers changed from: package-private */
    public boolean A0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f303v;
        boolean z10 = true;
        if (((obj instanceof f0.a) || (obj instanceof k)) && (decorView = this.f309x.getDecorView()) != null && f0.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f312y.b(this.f309x.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() != 0) {
            z10 = false;
        }
        return z10 ? Y0(keyCode, keyEvent) : b1(keyCode, keyEvent);
    }

    /* access modifiers changed from: package-private */
    public void B0(int i10) {
        PanelFeatureState N0;
        PanelFeatureState N02 = N0(i10, true);
        if (N02.f325j != null) {
            Bundle bundle = new Bundle();
            N02.f325j.V(bundle);
            if (bundle.size() > 0) {
                N02.f336u = bundle;
            }
            N02.f325j.m0();
            N02.f325j.clear();
        }
        N02.f333r = true;
        N02.f332q = true;
        if ((i10 == 108 || i10 == 0) && this.D != null && (N0 = N0(0, false)) != null) {
            N0.f328m = false;
            j1(N0, (KeyEvent) null);
        }
    }

    public ActionBar C() {
        R0();
        return this.A;
    }

    /* access modifiers changed from: package-private */
    public void C0() {
        p3 p3Var = this.K;
        if (p3Var != null) {
            p3Var.d();
        }
    }

    public boolean D(int i10) {
        int l12 = l1(i10);
        return (l12 != 1 ? l12 != 2 ? l12 != 5 ? l12 != 10 ? l12 != 108 ? l12 != 109 ? false : this.Z : this.Y : this.f298b1 : this.X : this.W : this.f304v1) || this.f309x.hasFeature(i10);
    }

    public void E() {
        LayoutInflater from = LayoutInflater.from(this.f306w);
        if (from.getFactory() == null) {
            g0.d(from, this);
        } else if (!(from.getFactory2() instanceof AppCompatDelegateImpl)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    public void F() {
        if (h1() != null && !C().D()) {
            V0(0);
        }
    }

    /* access modifiers changed from: package-private */
    public PanelFeatureState F0(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.f313y1;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i10 = 0; i10 < length; i10++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i10];
            if (panelFeatureState != null && panelFeatureState.f325j == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public final Context H0() {
        ActionBar C2 = C();
        Context A2 = C2 != null ? C2.A() : null;
        return A2 == null ? this.f306w : A2;
    }

    public boolean I() {
        return this.L;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final s K0() {
        return L0(this.f306w);
    }

    public void L(Configuration configuration) {
        ActionBar C2;
        if (this.Y && this.M && (C2 = C()) != null) {
            C2.I(configuration);
        }
        androidx.appcompat.widget.g.b().g(this.f306w);
        this.f311x2 = new Configuration(this.f306w.getResources().getConfiguration());
        n0(false, false);
    }

    public void M(Bundle bundle) {
        String str;
        this.f301i2 = true;
        m0(false);
        E0();
        Object obj = this.f303v;
        if (obj instanceof Activity) {
            try {
                str = y.d((Activity) obj);
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                ActionBar h12 = h1();
                if (h12 == null) {
                    this.G5 = true;
                } else {
                    h12.X(true);
                }
            }
            AppCompatDelegate.e(this);
        }
        this.f311x2 = new Configuration(this.f306w.getResources().getConfiguration());
        this.f305v2 = true;
    }

    /* access modifiers changed from: package-private */
    public androidx.core.os.m M0(Configuration configuration) {
        return n.b(configuration);
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0058  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void N() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f303v
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L_0x0009
            androidx.appcompat.app.AppCompatDelegate.T(r3)
        L_0x0009:
            boolean r0 = r3.E4
            if (r0 == 0) goto L_0x0018
            android.view.Window r0 = r3.f309x
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.S4
            r0.removeCallbacks(r1)
        L_0x0018:
            r0 = 1
            r3.f307w2 = r0
            int r0 = r3.f314y2
            r1 = -100
            if (r0 == r1) goto L_0x0045
            java.lang.Object r0 = r3.f303v
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L_0x0045
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L_0x0045
            androidx.collection.l<java.lang.String, java.lang.Integer> r0 = f292cc
            java.lang.Object r1 = r3.f303v
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f314y2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L_0x0054
        L_0x0045:
            androidx.collection.l<java.lang.String, java.lang.Integer> r0 = f292cc
            java.lang.Object r1 = r3.f303v
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L_0x0054:
            androidx.appcompat.app.ActionBar r0 = r3.A
            if (r0 == 0) goto L_0x005b
            r0.J()
        L_0x005b:
            r3.u0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.N():void");
    }

    /* access modifiers changed from: protected */
    public PanelFeatureState N0(int i10, boolean z10) {
        PanelFeatureState[] panelFeatureStateArr = this.f313y1;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i10) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[(i10 + 1)];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.f313y1 = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i10];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i10);
        panelFeatureStateArr[i10] = panelFeatureState2;
        return panelFeatureState2;
    }

    public void O(Bundle bundle) {
        D0();
    }

    /* access modifiers changed from: package-private */
    public ViewGroup O0() {
        return this.P;
    }

    public void P() {
        ActionBar C2 = C();
        if (C2 != null) {
            C2.u0(true);
        }
    }

    /* access modifiers changed from: package-private */
    public final CharSequence P0() {
        Object obj = this.f303v;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.C;
    }

    public void Q(Bundle bundle) {
    }

    /* access modifiers changed from: package-private */
    public final Window.Callback Q0() {
        return this.f309x.getCallback();
    }

    public void R() {
        n0(true, false);
    }

    public void S() {
        ActionBar C2 = C();
        if (C2 != null) {
            C2.u0(false);
        }
    }

    public boolean V(int i10) {
        int l12 = l1(i10);
        if (this.f304v1 && l12 == 108) {
            return false;
        }
        if (this.Y && l12 == 1) {
            this.Y = false;
        }
        if (l12 == 1) {
            s1();
            this.f304v1 = true;
            return true;
        } else if (l12 == 2) {
            s1();
            this.W = true;
            return true;
        } else if (l12 == 5) {
            s1();
            this.X = true;
            return true;
        } else if (l12 == 10) {
            s1();
            this.f298b1 = true;
            return true;
        } else if (l12 == 108) {
            s1();
            this.Y = true;
            return true;
        } else if (l12 != 109) {
            return this.f309x.requestFeature(l12);
        } else {
            s1();
            this.Z = true;
            return true;
        }
    }

    /* access modifiers changed from: package-private */
    public int W0(@NonNull Context context, int i10) {
        s L0;
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 != 0) {
                if (!(i10 == 1 || i10 == 2)) {
                    if (i10 == 3) {
                        L0 = J0(context);
                    } else {
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                }
            } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                return -1;
            } else {
                L0 = L0(context);
            }
            return L0.c();
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public boolean X0() {
        boolean z10 = this.f299b2;
        this.f299b2 = false;
        PanelFeatureState N0 = N0(0, false);
        if (N0 == null || !N0.f330o) {
            androidx.appcompat.view.b bVar = this.G;
            if (bVar != null) {
                bVar.c();
                return true;
            }
            ActionBar C2 = C();
            return C2 != null && C2.m();
        }
        if (!z10) {
            w0(N0, true);
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean Y0(int i10, KeyEvent keyEvent) {
        boolean z10 = true;
        if (i10 == 4) {
            if ((keyEvent.getFlags() & 128) == 0) {
                z10 = false;
            }
            this.f299b2 = z10;
        } else if (i10 == 82) {
            Z0(0, keyEvent);
            return true;
        }
        return false;
    }

    public void Z(int i10) {
        D0();
        ViewGroup viewGroup = (ViewGroup) this.P.findViewById(16908290);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f306w).inflate(i10, viewGroup);
        this.f312y.c(this.f309x.getCallback());
    }

    public boolean a(@NonNull androidx.appcompat.view.menu.f fVar, @NonNull MenuItem menuItem) {
        PanelFeatureState F0;
        Window.Callback Q0 = Q0();
        if (Q0 == null || this.f307w2 || (F0 = F0(fVar.G())) == null) {
            return false;
        }
        return Q0.onMenuItemSelected(F0.f316a, menuItem);
    }

    public void a0(View view) {
        D0();
        ViewGroup viewGroup = (ViewGroup) this.P.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f312y.c(this.f309x.getCallback());
    }

    /* access modifiers changed from: package-private */
    public boolean a1(int i10, KeyEvent keyEvent) {
        ActionBar C2 = C();
        if (C2 != null && C2.K(i10, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.V1;
        if (panelFeatureState == null || !i1(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            if (this.V1 == null) {
                PanelFeatureState N0 = N0(0, true);
                j1(N0, keyEvent);
                boolean i12 = i1(N0, keyEvent.getKeyCode(), keyEvent, 1);
                N0.f328m = false;
                if (i12) {
                    return true;
                }
            }
            return false;
        }
        PanelFeatureState panelFeatureState2 = this.V1;
        if (panelFeatureState2 != null) {
            panelFeatureState2.f329n = true;
        }
        return true;
    }

    public void b(@NonNull androidx.appcompat.view.menu.f fVar) {
        k1(true);
    }

    public void b0(View view, ViewGroup.LayoutParams layoutParams) {
        D0();
        ViewGroup viewGroup = (ViewGroup) this.P.findViewById(16908290);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f312y.c(this.f309x.getCallback());
    }

    /* access modifiers changed from: package-private */
    public boolean b1(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 82) {
                c1(0, keyEvent);
                return true;
            }
        } else if (X0()) {
            return true;
        }
        return false;
    }

    public void d0(boolean z10) {
        this.L = z10;
    }

    /* access modifiers changed from: package-private */
    public void d1(int i10) {
        ActionBar C2;
        if (i10 == 108 && (C2 = C()) != null) {
            C2.n(true);
        }
    }

    /* access modifiers changed from: package-private */
    public void e1(int i10) {
        if (i10 == 108) {
            ActionBar C2 = C();
            if (C2 != null) {
                C2.n(false);
            }
        } else if (i10 == 0) {
            PanelFeatureState N0 = N0(i10, true);
            if (N0.f330o) {
                w0(N0, false);
            }
        }
    }

    public void f(View view, ViewGroup.LayoutParams layoutParams) {
        D0();
        ((ViewGroup) this.P.findViewById(16908290)).addView(view, layoutParams);
        this.f312y.c(this.f309x.getCallback());
    }

    @RequiresApi(17)
    public void f0(int i10) {
        if (this.f314y2 != i10) {
            this.f314y2 = i10;
            if (this.f301i2) {
                h();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void f1(ViewGroup viewGroup) {
    }

    /* access modifiers changed from: package-private */
    public boolean g() {
        if (AppCompatDelegate.G(this.f306w) && AppCompatDelegate.A() != null && !AppCompatDelegate.A().equals(AppCompatDelegate.B())) {
            k(this.f306w);
        }
        return m0(true);
    }

    @RequiresApi(33)
    public void g0(@Nullable OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.g0(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.P9;
        if (!(onBackInvokedDispatcher2 == null || (onBackInvokedCallback = this.f302sa) == null)) {
            p.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f302sa = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f303v;
            if ((obj instanceof Activity) && ((Activity) obj).getWindow() != null) {
                onBackInvokedDispatcher = p.a((Activity) this.f303v);
            }
        }
        this.P9 = onBackInvokedDispatcher;
        w1();
    }

    public boolean h() {
        return m0(true);
    }

    public void h0(Toolbar toolbar) {
        if (this.f303v instanceof Activity) {
            ActionBar C2 = C();
            if (!(C2 instanceof x)) {
                this.B = null;
                if (C2 != null) {
                    C2.J();
                }
                this.A = null;
                if (toolbar != null) {
                    u uVar = new u(toolbar, P0(), this.f312y);
                    this.A = uVar;
                    this.f312y.e(uVar.f443k);
                    toolbar.setBackInvokedCallbackEnabled(true);
                } else {
                    this.f312y.e((i) null);
                }
                F();
                return;
            }
            throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
        }
    }

    /* access modifiers changed from: package-private */
    public final ActionBar h1() {
        return this.A;
    }

    public void i0(@StyleRes int i10) {
        this.O2 = i10;
    }

    public final void j0(CharSequence charSequence) {
        this.C = charSequence;
        a0 a0Var = this.D;
        if (a0Var != null) {
            a0Var.setWindowTitle(charSequence);
        } else if (h1() != null) {
            h1().B0(charSequence);
        } else {
            TextView textView = this.Q;
            if (textView != null) {
                textView.setText(charSequence);
            }
        }
    }

    public androidx.appcompat.view.b k0(@NonNull b.a aVar) {
        d dVar;
        if (aVar != null) {
            androidx.appcompat.view.b bVar = this.G;
            if (bVar != null) {
                bVar.c();
            }
            k kVar = new k(aVar);
            ActionBar C2 = C();
            if (C2 != null) {
                androidx.appcompat.view.b D0 = C2.D0(kVar);
                this.G = D0;
                if (!(D0 == null || (dVar = this.f315z) == null)) {
                    dVar.M(D0);
                }
            }
            if (this.G == null) {
                this.G = r1(kVar);
            }
            w1();
            return this.G;
        }
        throw new IllegalArgumentException("ActionMode callback can not be null.");
    }

    @CallSuper
    @NonNull
    public Context m(@NonNull Context context) {
        boolean z10 = true;
        this.f301i2 = true;
        int W0 = W0(context, r0());
        if (AppCompatDelegate.G(context)) {
            AppCompatDelegate.l0(context);
        }
        androidx.core.os.m q02 = q0(context);
        if (f294ed && (context instanceof ContextThemeWrapper)) {
            try {
                u.a((ContextThemeWrapper) context, x0(context, W0, q02, (Configuration) null, false));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context).a(x0(context, W0, q02, (Configuration) null, false));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f291ad) {
            return super.m(context);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = l.a(context, configuration).getResources().getConfiguration();
        Configuration configuration3 = context.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration x02 = x0(context, W0, q02, !configuration2.equals(configuration3) ? G0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, a.l.Theme_AppCompat_Empty);
        dVar.a(x02);
        boolean z11 = false;
        try {
            if (context.getTheme() == null) {
                z10 = false;
            }
            z11 = z10;
        } catch (NullPointerException unused3) {
        }
        if (z11) {
            h.C0062h.a(dVar.getTheme());
        }
        return super.m(dVar);
    }

    /* access modifiers changed from: package-private */
    public void m1(Configuration configuration, @NonNull androidx.core.os.m mVar) {
        n.d(configuration, mVar);
    }

    /* access modifiers changed from: package-private */
    public void n1(androidx.core.os.m mVar) {
        n.c(mVar);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.P;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean o1() {
        /*
            r1 = this;
            boolean r0 = r1.M
            if (r0 == 0) goto L_0x0010
            android.view.ViewGroup r0 = r1.P
            if (r0 == 0) goto L_0x0010
            boolean r0 = androidx.core.view.ViewCompat.U0(r0)
            if (r0 == 0) goto L_0x0010
            r0 = 1
            goto L_0x0011
        L_0x0010:
            r0 = 0
        L_0x0011:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.o1():boolean");
    }

    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return r(view, str, context, attributeSet);
    }

    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView((View) null, str, context, attributeSet);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public androidx.core.os.m q0(@NonNull Context context) {
        androidx.core.os.m A2;
        if (Build.VERSION.SDK_INT >= 33 || (A2 = AppCompatDelegate.A()) == null) {
            return null;
        }
        androidx.core.os.m M0 = M0(context.getApplicationContext().getResources().getConfiguration());
        androidx.core.os.m c10 = p.c(A2, M0);
        return c10.j() ? M0 : c10;
    }

    /* access modifiers changed from: package-private */
    public boolean q1() {
        if (this.P9 == null) {
            return false;
        }
        PanelFeatureState N0 = N0(0, false);
        return (N0 != null && N0.f330o) || this.G != null;
    }

    public View r(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        boolean z10;
        l lVar;
        boolean z11 = false;
        if (this.P7 == null) {
            String string = this.f306w.obtainStyledAttributes(a.m.AppCompatTheme).getString(a.m.AppCompatTheme_viewInflaterClass);
            if (string == null) {
                lVar = new l();
            } else {
                try {
                    this.P7 = (l) this.f306w.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th2) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th2);
                    lVar = new l();
                }
            }
            this.P7 = lVar;
        }
        boolean z12 = f293dc;
        if (z12) {
            if (this.S7 == null) {
                this.S7 = new o();
            }
            if (this.S7.a(attributeSet)) {
                z10 = true;
                return this.P7.r(view, str, context, attributeSet, z10, z12, true, androidx.appcompat.widget.o1.d());
            } else if (!(attributeSet instanceof XmlPullParser)) {
                z11 = p1((ViewParent) view);
            } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                z11 = true;
            }
        }
        z10 = z11;
        return this.P7.r(view, str, context, attributeSet, z10, z12, true, androidx.appcompat.widget.o1.d());
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.appcompat.view.b r1(@androidx.annotation.NonNull androidx.appcompat.view.b.a r8) {
        /*
            r7 = this;
            r7.C0()
            androidx.appcompat.view.b r0 = r7.G
            if (r0 == 0) goto L_0x000a
            r0.c()
        L_0x000a:
            boolean r0 = r8 instanceof androidx.appcompat.app.AppCompatDelegateImpl.k
            if (r0 != 0) goto L_0x0014
            androidx.appcompat.app.AppCompatDelegateImpl$k r0 = new androidx.appcompat.app.AppCompatDelegateImpl$k
            r0.<init>(r8)
            r8 = r0
        L_0x0014:
            androidx.appcompat.app.d r0 = r7.f315z
            r1 = 0
            if (r0 == 0) goto L_0x0022
            boolean r2 = r7.f307w2
            if (r2 != 0) goto L_0x0022
            androidx.appcompat.view.b r0 = r0.Y(r8)     // Catch:{ AbstractMethodError -> 0x0022 }
            goto L_0x0023
        L_0x0022:
            r0 = r1
        L_0x0023:
            if (r0 == 0) goto L_0x0029
            r7.G = r0
            goto L_0x015b
        L_0x0029:
            androidx.appcompat.widget.ActionBarContextView r0 = r7.H
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L_0x00d4
            boolean r0 = r7.f300i1
            if (r0 == 0) goto L_0x00b5
            android.util.TypedValue r0 = new android.util.TypedValue
            r0.<init>()
            android.content.Context r4 = r7.f306w
            android.content.res.Resources$Theme r4 = r4.getTheme()
            int r5 = d.a.b.actionBarTheme
            r4.resolveAttribute(r5, r0, r3)
            int r5 = r0.resourceId
            if (r5 == 0) goto L_0x0068
            android.content.Context r5 = r7.f306w
            android.content.res.Resources r5 = r5.getResources()
            android.content.res.Resources$Theme r5 = r5.newTheme()
            r5.setTo(r4)
            int r4 = r0.resourceId
            r5.applyStyle(r4, r3)
            androidx.appcompat.view.d r4 = new androidx.appcompat.view.d
            android.content.Context r6 = r7.f306w
            r4.<init>((android.content.Context) r6, (int) r2)
            android.content.res.Resources$Theme r6 = r4.getTheme()
            r6.setTo(r5)
            goto L_0x006a
        L_0x0068:
            android.content.Context r4 = r7.f306w
        L_0x006a:
            androidx.appcompat.widget.ActionBarContextView r5 = new androidx.appcompat.widget.ActionBarContextView
            r5.<init>(r4)
            r7.H = r5
            android.widget.PopupWindow r5 = new android.widget.PopupWindow
            int r6 = d.a.b.actionModePopupWindowStyle
            r5.<init>(r4, r1, r6)
            r7.I = r5
            r6 = 2
            androidx.core.widget.q.d(r5, r6)
            android.widget.PopupWindow r5 = r7.I
            androidx.appcompat.widget.ActionBarContextView r6 = r7.H
            r5.setContentView(r6)
            android.widget.PopupWindow r5 = r7.I
            r6 = -1
            r5.setWidth(r6)
            android.content.res.Resources$Theme r5 = r4.getTheme()
            int r6 = d.a.b.actionBarSize
            r5.resolveAttribute(r6, r0, r3)
            int r0 = r0.data
            android.content.res.Resources r4 = r4.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            int r0 = android.util.TypedValue.complexToDimensionPixelSize(r0, r4)
            androidx.appcompat.widget.ActionBarContextView r4 = r7.H
            r4.setContentHeight(r0)
            android.widget.PopupWindow r0 = r7.I
            r4 = -2
            r0.setHeight(r4)
            androidx.appcompat.app.AppCompatDelegateImpl$f r0 = new androidx.appcompat.app.AppCompatDelegateImpl$f
            r0.<init>()
            r7.J = r0
            goto L_0x00d4
        L_0x00b5:
            android.view.ViewGroup r0 = r7.P
            int r4 = d.a.g.action_mode_bar_stub
            android.view.View r0 = r0.findViewById(r4)
            androidx.appcompat.widget.ViewStubCompat r0 = (androidx.appcompat.widget.ViewStubCompat) r0
            if (r0 == 0) goto L_0x00d4
            android.content.Context r4 = r7.H0()
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            r0.setLayoutInflater(r4)
            android.view.View r0 = r0.a()
            androidx.appcompat.widget.ActionBarContextView r0 = (androidx.appcompat.widget.ActionBarContextView) r0
            r7.H = r0
        L_0x00d4:
            androidx.appcompat.widget.ActionBarContextView r0 = r7.H
            if (r0 == 0) goto L_0x015b
            r7.C0()
            androidx.appcompat.widget.ActionBarContextView r0 = r7.H
            r0.t()
            androidx.appcompat.view.f r0 = new androidx.appcompat.view.f
            androidx.appcompat.widget.ActionBarContextView r4 = r7.H
            android.content.Context r4 = r4.getContext()
            androidx.appcompat.widget.ActionBarContextView r5 = r7.H
            android.widget.PopupWindow r6 = r7.I
            if (r6 != 0) goto L_0x00ef
            goto L_0x00f0
        L_0x00ef:
            r3 = r2
        L_0x00f0:
            r0.<init>(r4, r5, r8, r3)
            android.view.Menu r3 = r0.e()
            boolean r8 = r8.b(r0, r3)
            if (r8 == 0) goto L_0x0159
            r0.k()
            androidx.appcompat.widget.ActionBarContextView r8 = r7.H
            r8.q(r0)
            r7.G = r0
            boolean r8 = r7.o1()
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r8 == 0) goto L_0x012a
            androidx.appcompat.widget.ActionBarContextView r8 = r7.H
            r1 = 0
            r8.setAlpha(r1)
            androidx.appcompat.widget.ActionBarContextView r8 = r7.H
            androidx.core.view.p3 r8 = androidx.core.view.ViewCompat.g(r8)
            androidx.core.view.p3 r8 = r8.b(r0)
            r7.K = r8
            androidx.appcompat.app.AppCompatDelegateImpl$g r0 = new androidx.appcompat.app.AppCompatDelegateImpl$g
            r0.<init>()
            r8.u(r0)
            goto L_0x0149
        L_0x012a:
            androidx.appcompat.widget.ActionBarContextView r8 = r7.H
            r8.setAlpha(r0)
            androidx.appcompat.widget.ActionBarContextView r8 = r7.H
            r8.setVisibility(r2)
            androidx.appcompat.widget.ActionBarContextView r8 = r7.H
            android.view.ViewParent r8 = r8.getParent()
            boolean r8 = r8 instanceof android.view.View
            if (r8 == 0) goto L_0x0149
            androidx.appcompat.widget.ActionBarContextView r8 = r7.H
            android.view.ViewParent r8 = r8.getParent()
            android.view.View r8 = (android.view.View) r8
            androidx.core.view.ViewCompat.v1(r8)
        L_0x0149:
            android.widget.PopupWindow r8 = r7.I
            if (r8 == 0) goto L_0x015b
            android.view.Window r8 = r7.f309x
            android.view.View r8 = r8.getDecorView()
            java.lang.Runnable r0 = r7.J
            r8.post(r0)
            goto L_0x015b
        L_0x0159:
            r7.G = r1
        L_0x015b:
            androidx.appcompat.view.b r8 = r7.G
            if (r8 == 0) goto L_0x0166
            androidx.appcompat.app.d r0 = r7.f315z
            if (r0 == 0) goto L_0x0166
            r0.M(r8)
        L_0x0166:
            r7.w1()
            androidx.appcompat.view.b r8 = r7.G
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AppCompatDelegateImpl.r1(androidx.appcompat.view.b$a):androidx.appcompat.view.b");
    }

    @Nullable
    public <T extends View> T s(@IdRes int i10) {
        D0();
        return this.f309x.findViewById(i10);
    }

    /* access modifiers changed from: package-private */
    public void s0(int i10, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i10 >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.f313y1;
                if (i10 < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i10];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.f325j;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.f330o) && !this.f307w2) {
            this.f312y.d(this.f309x.getCallback(), i10, menu);
        }
    }

    /* access modifiers changed from: package-private */
    public void t0(@NonNull androidx.appcompat.view.menu.f fVar) {
        if (!this.f310x1) {
            this.f310x1 = true;
            this.D.k();
            Window.Callback Q0 = Q0();
            if (Q0 != null && !this.f307w2) {
                Q0.onPanelClosed(108, fVar);
            }
            this.f310x1 = false;
        }
    }

    public Context u() {
        return this.f306w;
    }

    /* access modifiers changed from: package-private */
    public void v0(int i10) {
        w0(N0(i10, true), true);
    }

    public final a.b w() {
        return new h();
    }

    /* access modifiers changed from: package-private */
    public void w0(PanelFeatureState panelFeatureState, boolean z10) {
        ViewGroup viewGroup;
        a0 a0Var;
        if (!z10 || panelFeatureState.f316a != 0 || (a0Var = this.D) == null || !a0Var.f()) {
            WindowManager windowManager = (WindowManager) this.f306w.getSystemService("window");
            if (!(windowManager == null || !panelFeatureState.f330o || (viewGroup = panelFeatureState.f322g) == null)) {
                windowManager.removeView(viewGroup);
                if (z10) {
                    s0(panelFeatureState.f316a, panelFeatureState, (Menu) null);
                }
            }
            panelFeatureState.f328m = false;
            panelFeatureState.f329n = false;
            panelFeatureState.f330o = false;
            panelFeatureState.f323h = null;
            panelFeatureState.f332q = true;
            if (this.V1 == panelFeatureState) {
                this.V1 = null;
            }
            if (panelFeatureState.f316a == 0) {
                w1();
                return;
            }
            return;
        }
        t0(panelFeatureState.f325j);
    }

    /* access modifiers changed from: package-private */
    public void w1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean q12 = q1();
            if (q12 && this.f302sa == null) {
                this.f302sa = p.b(this.P9, this);
            } else if (!q12 && (onBackInvokedCallback = this.f302sa) != null) {
                p.c(this.P9, onBackInvokedCallback);
            }
        }
    }

    public int x() {
        return this.f314y2;
    }

    /* access modifiers changed from: package-private */
    public final int y1(@Nullable WindowInsetsCompat windowInsetsCompat, @Nullable Rect rect) {
        boolean z10;
        boolean z11;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i10;
        int i11 = 0;
        int r10 = windowInsetsCompat != null ? windowInsetsCompat.r() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.H;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.H.getLayoutParams();
            boolean z12 = true;
            if (this.H.isShown()) {
                if (this.M5 == null) {
                    this.M5 = new Rect();
                    this.G6 = new Rect();
                }
                Rect rect2 = this.M5;
                Rect rect3 = this.G6;
                if (windowInsetsCompat == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(windowInsetsCompat.p(), windowInsetsCompat.r(), windowInsetsCompat.q(), windowInsetsCompat.o());
                }
                p1.a(this.P, rect2, rect3);
                int i12 = rect2.top;
                int i13 = rect2.left;
                int i14 = rect2.right;
                WindowInsetsCompat o02 = ViewCompat.o0(this.P);
                int p10 = o02 == null ? 0 : o02.p();
                int q10 = o02 == null ? 0 : o02.q();
                if (marginLayoutParams2.topMargin == i12 && marginLayoutParams2.leftMargin == i13 && marginLayoutParams2.rightMargin == i14) {
                    z11 = false;
                } else {
                    marginLayoutParams2.topMargin = i12;
                    marginLayoutParams2.leftMargin = i13;
                    marginLayoutParams2.rightMargin = i14;
                    z11 = true;
                }
                if (i12 <= 0 || this.S != null) {
                    View view = this.S;
                    if (!(view == null || ((marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()).height == (i10 = marginLayoutParams2.topMargin) && marginLayoutParams.leftMargin == p10 && marginLayoutParams.rightMargin == q10))) {
                        marginLayoutParams.height = i10;
                        marginLayoutParams.leftMargin = p10;
                        marginLayoutParams.rightMargin = q10;
                        this.S.setLayoutParams(marginLayoutParams);
                    }
                } else {
                    View view2 = new View(this.f306w);
                    this.S = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams2.topMargin, 51);
                    layoutParams.leftMargin = p10;
                    layoutParams.rightMargin = q10;
                    this.P.addView(this.S, -1, layoutParams);
                }
                View view3 = this.S;
                if (view3 == null) {
                    z12 = false;
                }
                if (z12 && view3.getVisibility() != 0) {
                    z1(this.S);
                }
                if (!this.f298b1 && z12) {
                    r10 = 0;
                }
                z10 = z12;
                z12 = z11;
            } else if (marginLayoutParams2.topMargin != 0) {
                marginLayoutParams2.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                z12 = false;
            }
            if (z12) {
                this.H.setLayoutParams(marginLayoutParams2);
            }
        }
        View view4 = this.S;
        if (view4 != null) {
            if (!z10) {
                i11 = 8;
            }
            view4.setVisibility(i11);
        }
        return r10;
    }

    public MenuInflater z() {
        if (this.B == null) {
            R0();
            ActionBar actionBar = this.A;
            this.B = new androidx.appcompat.view.h(actionBar != null ? actionBar.A() : this.f306w);
        }
        return this.B;
    }

    /* access modifiers changed from: package-private */
    public void z0() {
        androidx.appcompat.view.menu.f fVar;
        a0 a0Var = this.D;
        if (a0Var != null) {
            a0Var.k();
        }
        if (this.I != null) {
            this.f309x.getDecorView().removeCallbacks(this.J);
            if (this.I.isShowing()) {
                try {
                    this.I.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.I = null;
        }
        C0();
        PanelFeatureState N0 = N0(0, false);
        if (N0 != null && (fVar = N0.f325j) != null) {
            fVar.close();
        }
    }
}

package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.annotation.AnimRes;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.browser.customtabs.a;
import androidx.browser.customtabs.f;
import androidx.core.app.i;
import androidx.core.app.p;
import androidx.core.content.ContextCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

public final class CustomTabsIntent {
    public static final int A = 0;
    public static final int B = 1;
    public static final int C = 2;
    private static final int D = 2;
    public static final String E = "androidx.browser.customtabs.extra.SHARE_STATE";
    @Deprecated
    public static final String F = "android.support.customtabs.extra.SHARE_MENU_ITEM";
    public static final String G = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS";
    public static final String H = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_VIEW_IDS";
    public static final String I = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_PENDINGINTENT";
    public static final String J = "android.support.customtabs.extra.EXTRA_REMOTEVIEWS_CLICKED_ID";
    public static final String K = "android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS";
    public static final String L = "androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS";
    public static final String M = "androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR";
    public static final String N = "androidx.browser.customtabs.extra.INITIAL_ACTIVITY_HEIGHT_PX";
    public static final int O = 0;
    public static final int P = 1;
    public static final int Q = 2;
    private static final int R = 2;
    public static final String S = "androidx.browser.customtabs.extra.ACTIVITY_HEIGHT_RESIZE_BEHAVIOR";
    public static final String T = "androidx.browser.customtabs.extra.TOOLBAR_CORNER_RADIUS_DP";
    public static final int U = 0;
    public static final int V = 1;
    public static final int W = 2;
    private static final int X = 2;
    public static final String Y = "androidx.browser.customtabs.extra.CLOSE_BUTTON_POSITION";
    public static final String Z = "androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR";

    /* renamed from: a0  reason: collision with root package name */
    public static final String f2572a0 = "android.support.customtabs.customaction.ID";

    /* renamed from: b0  reason: collision with root package name */
    public static final int f2573b0 = 0;

    /* renamed from: c  reason: collision with root package name */
    private static final String f2574c = "android.support.customtabs.extra.user_opt_out";

    /* renamed from: c0  reason: collision with root package name */
    private static final int f2575c0 = 5;

    /* renamed from: d  reason: collision with root package name */
    public static final String f2576d = "android.support.customtabs.extra.SESSION";

    /* renamed from: d0  reason: collision with root package name */
    private static final int f2577d0 = 16;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: e  reason: collision with root package name */
    public static final String f2578e = "android.support.customtabs.extra.SESSION_ID";

    /* renamed from: e0  reason: collision with root package name */
    private static final String f2579e0 = "Accept-Language";

    /* renamed from: f  reason: collision with root package name */
    public static final int f2580f = 0;

    /* renamed from: g  reason: collision with root package name */
    public static final int f2581g = 1;

    /* renamed from: h  reason: collision with root package name */
    public static final int f2582h = 2;

    /* renamed from: i  reason: collision with root package name */
    private static final int f2583i = 2;

    /* renamed from: j  reason: collision with root package name */
    public static final String f2584j = "androidx.browser.customtabs.extra.COLOR_SCHEME";

    /* renamed from: k  reason: collision with root package name */
    public static final String f2585k = "android.support.customtabs.extra.TOOLBAR_COLOR";

    /* renamed from: l  reason: collision with root package name */
    public static final String f2586l = "android.support.customtabs.extra.ENABLE_URLBAR_HIDING";

    /* renamed from: m  reason: collision with root package name */
    public static final String f2587m = "android.support.customtabs.extra.CLOSE_BUTTON_ICON";

    /* renamed from: n  reason: collision with root package name */
    public static final String f2588n = "android.support.customtabs.extra.TITLE_VISIBILITY";

    /* renamed from: o  reason: collision with root package name */
    public static final int f2589o = 0;

    /* renamed from: p  reason: collision with root package name */
    public static final int f2590p = 1;

    /* renamed from: q  reason: collision with root package name */
    public static final String f2591q = "android.support.customtabs.extra.ACTION_BUTTON_BUNDLE";

    /* renamed from: r  reason: collision with root package name */
    public static final String f2592r = "android.support.customtabs.extra.TOOLBAR_ITEMS";

    /* renamed from: s  reason: collision with root package name */
    public static final String f2593s = "android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR";

    /* renamed from: t  reason: collision with root package name */
    public static final String f2594t = "android.support.customtabs.customaction.ICON";

    /* renamed from: u  reason: collision with root package name */
    public static final String f2595u = "android.support.customtabs.customaction.DESCRIPTION";

    /* renamed from: v  reason: collision with root package name */
    public static final String f2596v = "android.support.customtabs.customaction.PENDING_INTENT";

    /* renamed from: w  reason: collision with root package name */
    public static final String f2597w = "android.support.customtabs.extra.TINT_ACTION_BUTTON";

    /* renamed from: x  reason: collision with root package name */
    public static final String f2598x = "android.support.customtabs.extra.MENU_ITEMS";

    /* renamed from: y  reason: collision with root package name */
    public static final String f2599y = "android.support.customtabs.customaction.MENU_ITEM_TITLE";

    /* renamed from: z  reason: collision with root package name */
    public static final String f2600z = "android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final Intent f2601a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final Bundle f2602b;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ActivityHeightResizeBehavior {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface CloseButtonPosition {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ColorScheme {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ShareState {
    }

    @RequiresApi(api = 24)
    private static class a {
        private a() {
        }

        @DoNotInline
        @Nullable
        static String a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final Intent f2603a = new Intent("android.intent.action.VIEW");

        /* renamed from: b  reason: collision with root package name */
        private final a.C0026a f2604b = new a.C0026a();
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private ArrayList<Bundle> f2605c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private Bundle f2606d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private ArrayList<Bundle> f2607e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private SparseArray<Bundle> f2608f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private Bundle f2609g;

        /* renamed from: h  reason: collision with root package name */
        private int f2610h = 0;

        /* renamed from: i  reason: collision with root package name */
        private boolean f2611i = true;

        public b() {
        }

        public b(@Nullable f fVar) {
            if (fVar != null) {
                x(fVar);
            }
        }

        @RequiresApi(api = 24)
        private void l() {
            String a10 = a.a();
            if (!TextUtils.isEmpty(a10)) {
                Bundle bundleExtra = this.f2603a.hasExtra("com.android.browser.headers") ? this.f2603a.getBundleExtra("com.android.browser.headers") : new Bundle();
                if (!bundleExtra.containsKey("Accept-Language")) {
                    bundleExtra.putString("Accept-Language", a10);
                    this.f2603a.putExtra("com.android.browser.headers", bundleExtra);
                }
            }
        }

        private void y(@Nullable IBinder iBinder, @Nullable PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            p.b(bundle, CustomTabsIntent.f2576d, iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable(CustomTabsIntent.f2578e, pendingIntent);
            }
            this.f2603a.putExtras(bundle);
        }

        @NonNull
        public b A(boolean z10) {
            this.f2603a.putExtra(CustomTabsIntent.f2588n, z10 ? 1 : 0);
            return this;
        }

        @NonNull
        public b B(@NonNull Context context, @AnimRes int i10, @AnimRes int i11) {
            this.f2606d = i.d(context, i10, i11).l();
            return this;
        }

        @NonNull
        @Deprecated
        public b C(@ColorInt int i10) {
            this.f2604b.e(i10);
            return this;
        }

        @NonNull
        public b D(@Dimension(unit = 0) int i10) {
            if (i10 < 0 || i10 > 16) {
                throw new IllegalArgumentException("Invalid value for the cornerRadiusDp argument");
            }
            this.f2603a.putExtra(CustomTabsIntent.T, i10);
            return this;
        }

        @NonNull
        public b E(boolean z10) {
            this.f2603a.putExtra(CustomTabsIntent.f2586l, z10);
            return this;
        }

        @NonNull
        @Deprecated
        public b a() {
            z(1);
            return this;
        }

        @NonNull
        public b b(@NonNull String str, @NonNull PendingIntent pendingIntent) {
            if (this.f2605c == null) {
                this.f2605c = new ArrayList<>();
            }
            Bundle bundle = new Bundle();
            bundle.putString(CustomTabsIntent.f2599y, str);
            bundle.putParcelable(CustomTabsIntent.f2596v, pendingIntent);
            this.f2605c.add(bundle);
            return this;
        }

        @NonNull
        @Deprecated
        public b c(int i10, @NonNull Bitmap bitmap, @NonNull String str, @NonNull PendingIntent pendingIntent) throws IllegalStateException {
            if (this.f2607e == null) {
                this.f2607e = new ArrayList<>();
            }
            if (this.f2607e.size() < 5) {
                Bundle bundle = new Bundle();
                bundle.putInt(CustomTabsIntent.f2572a0, i10);
                bundle.putParcelable(CustomTabsIntent.f2594t, bitmap);
                bundle.putString(CustomTabsIntent.f2595u, str);
                bundle.putParcelable(CustomTabsIntent.f2596v, pendingIntent);
                this.f2607e.add(bundle);
                return this;
            }
            throw new IllegalStateException("Exceeded maximum toolbar item count of 5");
        }

        @NonNull
        public CustomTabsIntent d() {
            if (!this.f2603a.hasExtra(CustomTabsIntent.f2576d)) {
                y((IBinder) null, (PendingIntent) null);
            }
            ArrayList<Bundle> arrayList = this.f2605c;
            if (arrayList != null) {
                this.f2603a.putParcelableArrayListExtra(CustomTabsIntent.f2598x, arrayList);
            }
            ArrayList<Bundle> arrayList2 = this.f2607e;
            if (arrayList2 != null) {
                this.f2603a.putParcelableArrayListExtra(CustomTabsIntent.f2592r, arrayList2);
            }
            this.f2603a.putExtra(CustomTabsIntent.K, this.f2611i);
            this.f2603a.putExtras(this.f2604b.a().b());
            Bundle bundle = this.f2609g;
            if (bundle != null) {
                this.f2603a.putExtras(bundle);
            }
            if (this.f2608f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray(CustomTabsIntent.L, this.f2608f);
                this.f2603a.putExtras(bundle2);
            }
            this.f2603a.putExtra(CustomTabsIntent.E, this.f2610h);
            l();
            return new CustomTabsIntent(this.f2603a, this.f2606d);
        }

        @NonNull
        @Deprecated
        public b e() {
            this.f2603a.putExtra(CustomTabsIntent.f2586l, true);
            return this;
        }

        @NonNull
        public b f(@NonNull Bitmap bitmap, @NonNull String str, @NonNull PendingIntent pendingIntent) {
            return g(bitmap, str, pendingIntent, false);
        }

        @NonNull
        public b g(@NonNull Bitmap bitmap, @NonNull String str, @NonNull PendingIntent pendingIntent, boolean z10) {
            Bundle bundle = new Bundle();
            bundle.putInt(CustomTabsIntent.f2572a0, 0);
            bundle.putParcelable(CustomTabsIntent.f2594t, bitmap);
            bundle.putString(CustomTabsIntent.f2595u, str);
            bundle.putParcelable(CustomTabsIntent.f2596v, pendingIntent);
            this.f2603a.putExtra(CustomTabsIntent.f2591q, bundle);
            this.f2603a.putExtra(CustomTabsIntent.f2597w, z10);
            return this;
        }

        @NonNull
        public b h(@NonNull Bitmap bitmap) {
            this.f2603a.putExtra(CustomTabsIntent.f2587m, bitmap);
            return this;
        }

        @NonNull
        public b i(int i10) {
            if (i10 < 0 || i10 > 2) {
                throw new IllegalArgumentException("Invalid value for the position argument");
            }
            this.f2603a.putExtra(CustomTabsIntent.Y, i10);
            return this;
        }

        @NonNull
        public b j(int i10) {
            if (i10 < 0 || i10 > 2) {
                throw new IllegalArgumentException("Invalid value for the colorScheme argument");
            }
            this.f2603a.putExtra(CustomTabsIntent.f2584j, i10);
            return this;
        }

        @NonNull
        public b k(int i10, @NonNull a aVar) {
            if (i10 < 0 || i10 > 2 || i10 == 0) {
                throw new IllegalArgumentException("Invalid colorScheme: " + i10);
            }
            if (this.f2608f == null) {
                this.f2608f = new SparseArray<>();
            }
            this.f2608f.put(i10, aVar.b());
            return this;
        }

        @NonNull
        public b m(@NonNull a aVar) {
            this.f2609g = aVar.b();
            return this;
        }

        @NonNull
        @Deprecated
        public b n(boolean z10) {
            z(z10 ? 1 : 2);
            return this;
        }

        @NonNull
        public b o(@NonNull Context context, @AnimRes int i10, @AnimRes int i11) {
            this.f2603a.putExtra(CustomTabsIntent.f2600z, i.d(context, i10, i11).l());
            return this;
        }

        @NonNull
        public b p(@Dimension(unit = 1) int i10) {
            return q(i10, 0);
        }

        @NonNull
        public b q(@Dimension(unit = 1) int i10, int i11) {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Invalid value for the initialHeightPx argument");
            } else if (i11 < 0 || i11 > 2) {
                throw new IllegalArgumentException("Invalid value for the activityHeightResizeBehavior argument");
            } else {
                this.f2603a.putExtra(CustomTabsIntent.N, i10);
                this.f2603a.putExtra(CustomTabsIntent.S, i11);
                return this;
            }
        }

        @NonNull
        public b r(boolean z10) {
            this.f2611i = z10;
            return this;
        }

        @NonNull
        @Deprecated
        public b s(@ColorInt int i10) {
            this.f2604b.b(i10);
            return this;
        }

        @NonNull
        @Deprecated
        public b t(@ColorInt int i10) {
            this.f2604b.c(i10);
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public b u(@NonNull f.b bVar) {
            y((IBinder) null, bVar.b());
            return this;
        }

        @NonNull
        @Deprecated
        public b v(@ColorInt int i10) {
            this.f2604b.d(i10);
            return this;
        }

        @NonNull
        public b w(@NonNull RemoteViews remoteViews, @Nullable int[] iArr, @Nullable PendingIntent pendingIntent) {
            this.f2603a.putExtra(CustomTabsIntent.G, remoteViews);
            this.f2603a.putExtra(CustomTabsIntent.H, iArr);
            this.f2603a.putExtra(CustomTabsIntent.I, pendingIntent);
            return this;
        }

        @NonNull
        public b x(@NonNull f fVar) {
            this.f2603a.setPackage(fVar.e().getPackageName());
            y(fVar.d(), fVar.f());
            return this;
        }

        @NonNull
        public b z(int i10) {
            if (i10 < 0 || i10 > 2) {
                throw new IllegalArgumentException("Invalid value for the shareState argument");
            }
            this.f2610h = i10;
            if (i10 == 1) {
                this.f2603a.putExtra(CustomTabsIntent.F, true);
            } else if (i10 == 2) {
                this.f2603a.putExtra(CustomTabsIntent.F, false);
            } else {
                this.f2603a.removeExtra(CustomTabsIntent.F);
            }
            return this;
        }
    }

    CustomTabsIntent(@NonNull Intent intent, @Nullable Bundle bundle) {
        this.f2601a = intent;
        this.f2602b = bundle;
    }

    public static int a(@NonNull Intent intent) {
        return intent.getIntExtra(S, 0);
    }

    public static int b(@NonNull Intent intent) {
        return intent.getIntExtra(Y, 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001f, code lost:
        r2 = (android.os.Bundle) r2.get(r3);
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static androidx.browser.customtabs.a c(@androidx.annotation.NonNull android.content.Intent r2, int r3) {
        /*
            if (r3 < 0) goto L_0x0031
            r0 = 2
            if (r3 > r0) goto L_0x0031
            if (r3 == 0) goto L_0x0031
            android.os.Bundle r2 = r2.getExtras()
            if (r2 != 0) goto L_0x0013
            r2 = 0
            androidx.browser.customtabs.a r2 = androidx.browser.customtabs.a.a(r2)
            return r2
        L_0x0013:
            androidx.browser.customtabs.a r0 = androidx.browser.customtabs.a.a(r2)
            java.lang.String r1 = "androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS"
            android.util.SparseArray r2 = r2.getSparseParcelableArray(r1)
            if (r2 == 0) goto L_0x0030
            java.lang.Object r2 = r2.get(r3)
            android.os.Bundle r2 = (android.os.Bundle) r2
            if (r2 == 0) goto L_0x0030
            androidx.browser.customtabs.a r2 = androidx.browser.customtabs.a.a(r2)
            androidx.browser.customtabs.a r2 = r2.c(r0)
            return r2
        L_0x0030:
            return r0
        L_0x0031:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Invalid colorScheme: "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.browser.customtabs.CustomTabsIntent.c(android.content.Intent, int):androidx.browser.customtabs.a");
    }

    @Dimension(unit = 1)
    public static int d(@NonNull Intent intent) {
        return intent.getIntExtra(N, 0);
    }

    public static int e() {
        return 5;
    }

    @Dimension(unit = 0)
    public static int f(@NonNull Intent intent) {
        return intent.getIntExtra(T, 16);
    }

    @NonNull
    public static Intent h(@Nullable Intent intent) {
        if (intent == null) {
            intent = new Intent("android.intent.action.VIEW");
        }
        intent.addFlags(268435456);
        intent.putExtra(f2574c, true);
        return intent;
    }

    public static boolean i(@NonNull Intent intent) {
        return intent.getBooleanExtra(f2574c, false) && (intent.getFlags() & 268435456) != 0;
    }

    public void g(@NonNull Context context, @NonNull Uri uri) {
        this.f2601a.setData(uri);
        ContextCompat.startActivity(context, this.f2601a, this.f2602b);
    }
}

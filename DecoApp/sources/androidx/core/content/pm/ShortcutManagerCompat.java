package androidx.core.content.pm;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.pm.ShortcutInfoCompat;
import androidx.core.content.pm.o0;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.r;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class ShortcutManagerCompat {

    /* renamed from: a  reason: collision with root package name */
    public static final int f8731a = 1;

    /* renamed from: b  reason: collision with root package name */
    public static final int f8732b = 2;

    /* renamed from: c  reason: collision with root package name */
    public static final int f8733c = 4;

    /* renamed from: d  reason: collision with root package name */
    public static final int f8734d = 8;
    @VisibleForTesting

    /* renamed from: e  reason: collision with root package name */
    static final String f8735e = "com.android.launcher.action.INSTALL_SHORTCUT";
    @VisibleForTesting

    /* renamed from: f  reason: collision with root package name */
    static final String f8736f = "com.android.launcher.permission.INSTALL_SHORTCUT";

    /* renamed from: g  reason: collision with root package name */
    private static final int f8737g = 96;

    /* renamed from: h  reason: collision with root package name */
    private static final int f8738h = 48;

    /* renamed from: i  reason: collision with root package name */
    public static final String f8739i = "android.intent.extra.shortcut.ID";

    /* renamed from: j  reason: collision with root package name */
    private static volatile o0<?> f8740j = null;

    /* renamed from: k  reason: collision with root package name */
    private static volatile List<f> f8741k = null;

    /* renamed from: l  reason: collision with root package name */
    private static final String f8742l = "androidx.core.content.pm.SHORTCUT_LISTENER";

    /* renamed from: m  reason: collision with root package name */
    private static final String f8743m = "androidx.core.content.pm.shortcut_listener_impl";

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ShortcutMatchFlags {
    }

    class a extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IntentSender f8744a;

        a(IntentSender intentSender) {
            this.f8744a = intentSender;
        }

        public void onReceive(Context context, Intent intent) {
            try {
                this.f8744a.sendIntent(context, 0, (Intent) null, (IntentSender.OnFinished) null, (Handler) null);
            } catch (IntentSender.SendIntentException unused) {
            }
        }
    }

    @RequiresApi(25)
    private static class b {
        private b() {
        }

        static String a(@NonNull List<ShortcutInfo> list) {
            int i10 = -1;
            String str = null;
            for (ShortcutInfo next : list) {
                if (next.getRank() > i10) {
                    String a10 = next.getId();
                    str = a10;
                    i10 = next.getRank();
                }
            }
            return str;
        }
    }

    private ShortcutManagerCompat() {
    }

    @VisibleForTesting
    static void A(List<f> list) {
        f8741k = list;
    }

    @VisibleForTesting
    static void B(o0<Void> o0Var) {
        f8740j = o0Var;
    }

    public static boolean C(@NonNull Context context, @NonNull List<ShortcutInfoCompat> list) {
        List<ShortcutInfoCompat> w10 = w(list, 1);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 <= 29) {
            c(context, w10);
        }
        if (i10 >= 25) {
            ArrayList arrayList = new ArrayList();
            for (ShortcutInfoCompat H : w10) {
                arrayList.add(H.H());
            }
            if (!((ShortcutManager) context.getSystemService(ShortcutManager.class)).updateShortcuts(arrayList)) {
                return false;
            }
        }
        o(context).a(w10);
        for (f d10 : n(context)) {
            d10.d(list);
        }
        return true;
    }

    public static boolean a(@NonNull Context context, @NonNull List<ShortcutInfoCompat> list) {
        List<ShortcutInfoCompat> w10 = w(list, 1);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 <= 29) {
            c(context, w10);
        }
        if (i10 >= 25) {
            ArrayList arrayList = new ArrayList();
            for (ShortcutInfoCompat H : w10) {
                arrayList.add(H.H());
            }
            if (!((ShortcutManager) context.getSystemService(ShortcutManager.class)).addDynamicShortcuts(arrayList)) {
                return false;
            }
        }
        o(context).a(w10);
        for (f b10 : n(context)) {
            b10.b(list);
        }
        return true;
    }

    @VisibleForTesting
    static boolean b(@NonNull Context context, @NonNull ShortcutInfoCompat shortcutInfoCompat) {
        Bitmap decodeStream;
        IconCompat iconCompat = shortcutInfoCompat.f8708i;
        if (iconCompat == null) {
            return false;
        }
        int i10 = iconCompat.f8873a;
        if (i10 != 6 && i10 != 4) {
            return true;
        }
        InputStream D = iconCompat.D(context);
        if (D == null || (decodeStream = BitmapFactory.decodeStream(D)) == null) {
            return false;
        }
        shortcutInfoCompat.f8708i = i10 == 6 ? IconCompat.o(decodeStream) : IconCompat.r(decodeStream);
        return true;
    }

    @VisibleForTesting
    static void c(@NonNull Context context, @NonNull List<ShortcutInfoCompat> list) {
        for (ShortcutInfoCompat shortcutInfoCompat : new ArrayList(list)) {
            if (!b(context, shortcutInfoCompat)) {
                list.remove(shortcutInfoCompat);
            }
        }
    }

    @NonNull
    public static Intent d(@NonNull Context context, @NonNull ShortcutInfoCompat shortcutInfoCompat) {
        Intent a10 = Build.VERSION.SDK_INT >= 26 ? ((ShortcutManager) context.getSystemService(ShortcutManager.class)).createShortcutResultIntent(shortcutInfoCompat.H()) : null;
        if (a10 == null) {
            a10 = new Intent();
        }
        return shortcutInfoCompat.a(a10);
    }

    public static void e(@NonNull Context context, @NonNull List<String> list, @Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 25) {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).disableShortcuts(list, charSequence);
        }
        o(context).d(list);
        for (f c10 : n(context)) {
            c10.c(list);
        }
    }

    public static void f(@NonNull Context context, @NonNull List<ShortcutInfoCompat> list) {
        List<ShortcutInfoCompat> w10 = w(list, 1);
        if (Build.VERSION.SDK_INT >= 25) {
            ArrayList arrayList = new ArrayList(list.size());
            for (ShortcutInfoCompat shortcutInfoCompat : w10) {
                arrayList.add(shortcutInfoCompat.f8701b);
            }
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).enableShortcuts(arrayList);
        }
        o(context).a(w10);
        for (f b10 : n(context)) {
            b10.b(list);
        }
    }

    @NonNull
    public static List<ShortcutInfoCompat> g(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 25) {
            List<ShortcutInfo> a10 = ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getDynamicShortcuts();
            ArrayList arrayList = new ArrayList(a10.size());
            for (ShortcutInfo aVar : a10) {
                arrayList.add(new ShortcutInfoCompat.a(context, aVar).c());
            }
            return arrayList;
        }
        try {
            return o(context).b();
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    private static int h(@NonNull Context context, boolean z10) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        int max = Math.max(1, activityManager == null || activityManager.isLowRamDevice() ? 48 : 96);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return (int) (((float) max) * ((z10 ? displayMetrics.xdpi : displayMetrics.ydpi) / 160.0f));
    }

    public static int i(@NonNull Context context) {
        r.l(context);
        return Build.VERSION.SDK_INT >= 25 ? ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getIconMaxHeight() : h(context, false);
    }

    public static int j(@NonNull Context context) {
        r.l(context);
        return Build.VERSION.SDK_INT >= 25 ? ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getIconMaxWidth() : h(context, true);
    }

    public static int k(@NonNull Context context) {
        r.l(context);
        if (Build.VERSION.SDK_INT >= 25) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getMaxShortcutCountPerActivity();
        }
        return 5;
    }

    @VisibleForTesting
    static List<f> l() {
        return f8741k;
    }

    private static String m(@NonNull List<ShortcutInfoCompat> list) {
        int i10 = -1;
        String str = null;
        for (ShortcutInfoCompat next : list) {
            if (next.v() > i10) {
                String k10 = next.k();
                str = k10;
                i10 = next.v();
            }
        }
        return str;
    }

    private static List<f> n(Context context) {
        Bundle bundle;
        String string;
        if (f8741k == null) {
            ArrayList arrayList = new ArrayList();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent(f8742l);
            intent.setPackage(context.getPackageName());
            for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent, 128)) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (!(activityInfo == null || (bundle = activityInfo.metaData) == null || (string = bundle.getString(f8743m)) == null)) {
                    try {
                        arrayList.add((f) Class.forName(string, false, ShortcutManagerCompat.class.getClassLoader()).getMethod("getInstance", new Class[]{Context.class}).invoke((Object) null, new Object[]{context}));
                    } catch (Exception unused) {
                    }
                }
            }
            if (f8741k == null) {
                f8741k = arrayList;
            }
        }
        return f8741k;
    }

    private static o0<?> o(Context context) {
        if (f8740j == null) {
            try {
                f8740j = (o0) Class.forName("androidx.sharetarget.ShortcutInfoCompatSaverImpl", false, ShortcutManagerCompat.class.getClassLoader()).getMethod("getInstance", new Class[]{Context.class}).invoke((Object) null, new Object[]{context});
            } catch (Exception unused) {
            }
            if (f8740j == null) {
                f8740j = new o0.a();
            }
        }
        return f8740j;
    }

    @NonNull
    public static List<ShortcutInfoCompat> p(@NonNull Context context, int i10) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 30) {
            return ShortcutInfoCompat.c(context, ((ShortcutManager) context.getSystemService(ShortcutManager.class)).getShortcuts(i10));
        }
        if (i11 >= 25) {
            ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
            ArrayList arrayList = new ArrayList();
            if ((i10 & 1) != 0) {
                arrayList.addAll(shortcutManager.getManifestShortcuts());
            }
            if ((i10 & 2) != 0) {
                arrayList.addAll(shortcutManager.getDynamicShortcuts());
            }
            if ((i10 & 4) != 0) {
                arrayList.addAll(shortcutManager.getPinnedShortcuts());
            }
            return ShortcutInfoCompat.c(context, arrayList);
        }
        if ((i10 & 2) != 0) {
            try {
                return o(context).b();
            } catch (Exception unused) {
            }
        }
        return Collections.emptyList();
    }

    public static boolean q(@NonNull Context context) {
        r.l(context);
        return Build.VERSION.SDK_INT >= 25 ? ((ShortcutManager) context.getSystemService(ShortcutManager.class)).isRateLimitingActive() : p(context, 3).size() == k(context);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0036  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean r(@androidx.annotation.NonNull android.content.Context r4) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L_0x0013
            java.lang.Class<android.content.pm.ShortcutManager> r0 = android.content.pm.ShortcutManager.class
            java.lang.Object r4 = r4.getSystemService(r0)
            android.content.pm.ShortcutManager r4 = (android.content.pm.ShortcutManager) r4
            boolean r4 = r4.isRequestPinShortcutSupported()
            return r4
        L_0x0013:
            java.lang.String r0 = "com.android.launcher.permission.INSTALL_SHORTCUT"
            int r1 = androidx.core.content.ContextCompat.checkSelfPermission(r4, r0)
            r2 = 0
            if (r1 == 0) goto L_0x001d
            return r2
        L_0x001d:
            android.content.pm.PackageManager r4 = r4.getPackageManager()
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r3 = "com.android.launcher.action.INSTALL_SHORTCUT"
            r1.<init>(r3)
            java.util.List r4 = r4.queryBroadcastReceivers(r1, r2)
            java.util.Iterator r4 = r4.iterator()
        L_0x0030:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L_0x004e
            java.lang.Object r1 = r4.next()
            android.content.pm.ResolveInfo r1 = (android.content.pm.ResolveInfo) r1
            android.content.pm.ActivityInfo r1 = r1.activityInfo
            java.lang.String r1 = r1.permission
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 != 0) goto L_0x004c
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0030
        L_0x004c:
            r4 = 1
            return r4
        L_0x004e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.pm.ShortcutManagerCompat.r(android.content.Context):boolean");
    }

    /*  JADX ERROR: StackOverflow in pass: MarkFinallyVisitor
        jadx.core.utils.exceptions.JadxOverflowException: 
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    public static boolean s(@androidx.annotation.NonNull android.content.Context r6, @androidx.annotation.NonNull androidx.core.content.pm.ShortcutInfoCompat r7) {
        /*
            androidx.core.util.r.l(r6)
            androidx.core.util.r.l(r7)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            r2 = 1
            if (r0 > r1) goto L_0x0030
            boolean r1 = r7.E(r2)
            if (r1 == 0) goto L_0x0030
            java.util.List r6 = n(r6)
            java.util.Iterator r6 = r6.iterator()
        L_0x001b:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x002f
            java.lang.Object r0 = r6.next()
            androidx.core.content.pm.f r0 = (androidx.core.content.pm.f) r0
            java.util.List r1 = java.util.Collections.singletonList(r7)
            r0.b(r1)
            goto L_0x001b
        L_0x002f:
            return r2
        L_0x0030:
            int r1 = k(r6)
            r3 = 0
            if (r1 != 0) goto L_0x0038
            return r3
        L_0x0038:
            r4 = 29
            if (r0 > r4) goto L_0x003f
            b(r6, r7)
        L_0x003f:
            r4 = 30
            if (r0 < r4) goto L_0x0053
            java.lang.Class<android.content.pm.ShortcutManager> r0 = android.content.pm.ShortcutManager.class
            java.lang.Object r0 = r6.getSystemService(r0)
            android.content.pm.ShortcutManager r0 = (android.content.pm.ShortcutManager) r0
            android.content.pm.ShortcutInfo r4 = r7.H()
            r0.pushDynamicShortcut(r4)
            goto L_0x008e
        L_0x0053:
            r4 = 25
            if (r0 < r4) goto L_0x008e
            java.lang.Class<android.content.pm.ShortcutManager> r0 = android.content.pm.ShortcutManager.class
            java.lang.Object r0 = r6.getSystemService(r0)
            android.content.pm.ShortcutManager r0 = (android.content.pm.ShortcutManager) r0
            boolean r4 = r0.isRateLimitingActive()
            if (r4 == 0) goto L_0x0066
            return r3
        L_0x0066:
            java.util.List r4 = r0.getDynamicShortcuts()
            int r5 = r4.size()
            if (r5 < r1) goto L_0x007f
            java.lang.String[] r5 = new java.lang.String[r2]
            java.lang.String r4 = androidx.core.content.pm.ShortcutManagerCompat.b.a(r4)
            r5[r3] = r4
            java.util.List r4 = java.util.Arrays.asList(r5)
            r0.removeDynamicShortcuts(r4)
        L_0x007f:
            android.content.pm.ShortcutInfo[] r4 = new android.content.pm.ShortcutInfo[r2]
            android.content.pm.ShortcutInfo r5 = r7.H()
            r4[r3] = r5
            java.util.List r4 = java.util.Arrays.asList(r4)
            boolean unused = r0.addDynamicShortcuts(r4)
        L_0x008e:
            androidx.core.content.pm.o0 r0 = o(r6)
            java.util.List r4 = r0.b()     // Catch:{ Exception -> 0x00ff, all -> 0x00da }
            int r5 = r4.size()     // Catch:{ Exception -> 0x00ff, all -> 0x00da }
            if (r5 < r1) goto L_0x00ab
            java.lang.String[] r1 = new java.lang.String[r2]     // Catch:{ Exception -> 0x00ff, all -> 0x00da }
            java.lang.String r4 = m(r4)     // Catch:{ Exception -> 0x00ff, all -> 0x00da }
            r1[r3] = r4     // Catch:{ Exception -> 0x00ff, all -> 0x00da }
            java.util.List r1 = java.util.Arrays.asList(r1)     // Catch:{ Exception -> 0x00ff, all -> 0x00da }
            r0.d(r1)     // Catch:{ Exception -> 0x00ff, all -> 0x00da }
        L_0x00ab:
            androidx.core.content.pm.ShortcutInfoCompat[] r1 = new androidx.core.content.pm.ShortcutInfoCompat[r2]     // Catch:{ Exception -> 0x00ff, all -> 0x00da }
            r1[r3] = r7     // Catch:{ Exception -> 0x00ff, all -> 0x00da }
            java.util.List r1 = java.util.Arrays.asList(r1)     // Catch:{ Exception -> 0x00ff, all -> 0x00da }
            r0.a(r1)     // Catch:{ Exception -> 0x00ff, all -> 0x00da }
            java.util.List r0 = n(r6)
            java.util.Iterator r0 = r0.iterator()
        L_0x00be:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00d2
            java.lang.Object r1 = r0.next()
            androidx.core.content.pm.f r1 = (androidx.core.content.pm.f) r1
            java.util.List r3 = java.util.Collections.singletonList(r7)
            r1.b(r3)
            goto L_0x00be
        L_0x00d2:
            java.lang.String r7 = r7.k()
            x(r6, r7)
            return r2
        L_0x00da:
            r0 = move-exception
            java.util.List r1 = n(r6)
            java.util.Iterator r1 = r1.iterator()
        L_0x00e3:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00f7
            java.lang.Object r2 = r1.next()
            androidx.core.content.pm.f r2 = (androidx.core.content.pm.f) r2
            java.util.List r3 = java.util.Collections.singletonList(r7)
            r2.b(r3)
            goto L_0x00e3
        L_0x00f7:
            java.lang.String r7 = r7.k()
            x(r6, r7)
            throw r0
        L_0x00ff:
            java.util.List r0 = n(r6)
            java.util.Iterator r0 = r0.iterator()
        L_0x0107:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x011b
            java.lang.Object r1 = r0.next()
            androidx.core.content.pm.f r1 = (androidx.core.content.pm.f) r1
            java.util.List r2 = java.util.Collections.singletonList(r7)
            r1.b(r2)
            goto L_0x0107
        L_0x011b:
            java.lang.String r7 = r7.k()
            x(r6, r7)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.pm.ShortcutManagerCompat.s(android.content.Context, androidx.core.content.pm.ShortcutInfoCompat):boolean");
    }

    public static void t(@NonNull Context context) {
        if (Build.VERSION.SDK_INT >= 25) {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeAllDynamicShortcuts();
        }
        o(context).c();
        for (f a10 : n(context)) {
            a10.a();
        }
    }

    public static void u(@NonNull Context context, @NonNull List<String> list) {
        if (Build.VERSION.SDK_INT >= 25) {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeDynamicShortcuts(list);
        }
        o(context).d(list);
        for (f c10 : n(context)) {
            c10.c(list);
        }
    }

    public static void v(@NonNull Context context, @NonNull List<String> list) {
        if (Build.VERSION.SDK_INT < 30) {
            u(context, list);
            return;
        }
        ((ShortcutManager) context.getSystemService(ShortcutManager.class)).removeLongLivedShortcuts(list);
        o(context).d(list);
        for (f c10 : n(context)) {
            c10.c(list);
        }
    }

    @NonNull
    private static List<ShortcutInfoCompat> w(@NonNull List<ShortcutInfoCompat> list, int i10) {
        Objects.requireNonNull(list);
        if (Build.VERSION.SDK_INT > 31) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list);
        for (ShortcutInfoCompat next : list) {
            if (next.E(i10)) {
                arrayList.remove(next);
            }
        }
        return arrayList;
    }

    public static void x(@NonNull Context context, @NonNull String str) {
        r.l(context);
        r.l(str);
        if (Build.VERSION.SDK_INT >= 25) {
            ((ShortcutManager) context.getSystemService(ShortcutManager.class)).reportShortcutUsed(str);
        }
        for (f e10 : n(context)) {
            e10.e(Collections.singletonList(str));
        }
    }

    public static boolean y(@NonNull Context context, @NonNull ShortcutInfoCompat shortcutInfoCompat, @Nullable IntentSender intentSender) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 <= 31 && shortcutInfoCompat.E(1)) {
            return false;
        }
        if (i10 >= 26) {
            return ((ShortcutManager) context.getSystemService(ShortcutManager.class)).requestPinShortcut(shortcutInfoCompat.H(), intentSender);
        }
        if (!r(context)) {
            return false;
        }
        Intent a10 = shortcutInfoCompat.a(new Intent(f8735e));
        if (intentSender == null) {
            context.sendBroadcast(a10);
            return true;
        }
        context.sendOrderedBroadcast(a10, (String) null, new a(intentSender), (Handler) null, -1, (String) null, (Bundle) null);
        return true;
    }

    public static boolean z(@NonNull Context context, @NonNull List<ShortcutInfoCompat> list) {
        r.l(context);
        r.l(list);
        List<ShortcutInfoCompat> w10 = w(list, 1);
        if (Build.VERSION.SDK_INT >= 25) {
            ArrayList arrayList = new ArrayList(w10.size());
            for (ShortcutInfoCompat H : w10) {
                arrayList.add(H.H());
            }
            if (!((ShortcutManager) context.getSystemService(ShortcutManager.class)).setDynamicShortcuts(arrayList)) {
                return false;
            }
        }
        o(context).c();
        o(context).a(w10);
        for (f next : n(context)) {
            next.a();
            next.b(list);
        }
        return true;
    }
}

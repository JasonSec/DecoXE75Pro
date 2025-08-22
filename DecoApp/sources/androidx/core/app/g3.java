package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

@RequiresApi(16)
class g3 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f8464a = "NotificationCompat";

    /* renamed from: b  reason: collision with root package name */
    static final String f8465b = "android.support.dataRemoteInputs";

    /* renamed from: c  reason: collision with root package name */
    static final String f8466c = "android.support.allowGeneratedReplies";

    /* renamed from: d  reason: collision with root package name */
    private static final String f8467d = "icon";

    /* renamed from: e  reason: collision with root package name */
    private static final String f8468e = "title";

    /* renamed from: f  reason: collision with root package name */
    private static final String f8469f = "actionIntent";

    /* renamed from: g  reason: collision with root package name */
    private static final String f8470g = "extras";

    /* renamed from: h  reason: collision with root package name */
    private static final String f8471h = "remoteInputs";

    /* renamed from: i  reason: collision with root package name */
    private static final String f8472i = "dataOnlyRemoteInputs";

    /* renamed from: j  reason: collision with root package name */
    private static final String f8473j = "resultKey";

    /* renamed from: k  reason: collision with root package name */
    private static final String f8474k = "label";

    /* renamed from: l  reason: collision with root package name */
    private static final String f8475l = "choices";

    /* renamed from: m  reason: collision with root package name */
    private static final String f8476m = "allowFreeFormInput";

    /* renamed from: n  reason: collision with root package name */
    private static final String f8477n = "allowedDataTypes";

    /* renamed from: o  reason: collision with root package name */
    private static final String f8478o = "semanticAction";

    /* renamed from: p  reason: collision with root package name */
    private static final String f8479p = "showsUserInterface";

    /* renamed from: q  reason: collision with root package name */
    private static final Object f8480q = new Object();

    /* renamed from: r  reason: collision with root package name */
    private static Field f8481r;

    /* renamed from: s  reason: collision with root package name */
    private static boolean f8482s;

    /* renamed from: t  reason: collision with root package name */
    private static final Object f8483t = new Object();

    /* renamed from: u  reason: collision with root package name */
    private static Field f8484u;

    /* renamed from: v  reason: collision with root package name */
    private static Field f8485v;

    /* renamed from: w  reason: collision with root package name */
    private static Field f8486w;

    /* renamed from: x  reason: collision with root package name */
    private static Field f8487x;

    /* renamed from: y  reason: collision with root package name */
    private static boolean f8488y;

    private g3() {
    }

    public static SparseArray<Bundle> a(List<Bundle> list) {
        int size = list.size();
        SparseArray<Bundle> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            Bundle bundle = list.get(i10);
            if (bundle != null) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                sparseArray.put(i10, bundle);
            }
        }
        return sparseArray;
    }

    private static boolean b() {
        if (f8488y) {
            return false;
        }
        try {
            if (f8484u == null) {
                Class<?> cls = Class.forName("android.app.Notification$Action");
                f8485v = cls.getDeclaredField(f8467d);
                f8486w = cls.getDeclaredField("title");
                f8487x = cls.getDeclaredField(f8469f);
                Field declaredField = Notification.class.getDeclaredField("actions");
                f8484u = declaredField;
                declaredField.setAccessible(true);
            }
        } catch (ClassNotFoundException | NoSuchFieldException e10) {
            Log.e(f8464a, "Unable to access notification actions", e10);
            f8488y = true;
        }
        return !f8488y;
    }

    private static RemoteInput c(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList(f8477n);
        HashSet hashSet = new HashSet();
        if (stringArrayList != null) {
            Iterator<String> it2 = stringArrayList.iterator();
            while (it2.hasNext()) {
                hashSet.add(it2.next());
            }
        }
        return new RemoteInput(bundle.getString(f8473j), bundle.getCharSequence("label"), bundle.getCharSequenceArray(f8475l), bundle.getBoolean(f8476m), 0, bundle.getBundle(f8470g), hashSet);
    }

    private static RemoteInput[] d(Bundle[] bundleArr) {
        if (bundleArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[bundleArr.length];
        for (int i10 = 0; i10 < bundleArr.length; i10++) {
            remoteInputArr[i10] = c(bundleArr[i10]);
        }
        return remoteInputArr;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0012, code lost:
        r5 = r5.getSparseParcelableArray(androidx.core.app.f3.f8461e);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static androidx.core.app.NotificationCompat.Action e(android.app.Notification r5, int r6) {
        /*
            java.lang.Object r0 = f8483t
            monitor-enter(r0)
            r1 = 0
            java.lang.Object[] r2 = h(r5)     // Catch:{ IllegalAccessException -> 0x0040 }
            if (r2 == 0) goto L_0x004b
            r2 = r2[r6]     // Catch:{ IllegalAccessException -> 0x0040 }
            android.os.Bundle r5 = k(r5)     // Catch:{ IllegalAccessException -> 0x0040 }
            if (r5 == 0) goto L_0x0021
            java.lang.String r3 = "android.support.actionExtras"
            android.util.SparseArray r5 = r5.getSparseParcelableArray(r3)     // Catch:{ IllegalAccessException -> 0x0040 }
            if (r5 == 0) goto L_0x0021
            java.lang.Object r5 = r5.get(r6)     // Catch:{ IllegalAccessException -> 0x0040 }
            android.os.Bundle r5 = (android.os.Bundle) r5     // Catch:{ IllegalAccessException -> 0x0040 }
            goto L_0x0022
        L_0x0021:
            r5 = r1
        L_0x0022:
            java.lang.reflect.Field r6 = f8485v     // Catch:{ IllegalAccessException -> 0x0040 }
            int r6 = r6.getInt(r2)     // Catch:{ IllegalAccessException -> 0x0040 }
            java.lang.reflect.Field r3 = f8486w     // Catch:{ IllegalAccessException -> 0x0040 }
            java.lang.Object r3 = r3.get(r2)     // Catch:{ IllegalAccessException -> 0x0040 }
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch:{ IllegalAccessException -> 0x0040 }
            java.lang.reflect.Field r4 = f8487x     // Catch:{ IllegalAccessException -> 0x0040 }
            java.lang.Object r2 = r4.get(r2)     // Catch:{ IllegalAccessException -> 0x0040 }
            android.app.PendingIntent r2 = (android.app.PendingIntent) r2     // Catch:{ IllegalAccessException -> 0x0040 }
            androidx.core.app.NotificationCompat$Action r5 = l(r6, r3, r2, r5)     // Catch:{ IllegalAccessException -> 0x0040 }
            monitor-exit(r0)     // Catch:{ all -> 0x003e }
            return r5
        L_0x003e:
            r5 = move-exception
            goto L_0x004d
        L_0x0040:
            r5 = move-exception
            java.lang.String r6 = "NotificationCompat"
            java.lang.String r2 = "Unable to access notification actions"
            android.util.Log.e(r6, r2, r5)     // Catch:{ all -> 0x003e }
            r5 = 1
            f8488y = r5     // Catch:{ all -> 0x003e }
        L_0x004b:
            monitor-exit(r0)     // Catch:{ all -> 0x003e }
            return r1
        L_0x004d:
            monitor-exit(r0)     // Catch:{ all -> 0x003e }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.g3.e(android.app.Notification, int):androidx.core.app.NotificationCompat$Action");
    }

    public static int f(Notification notification) {
        int length;
        synchronized (f8483t) {
            Object[] h10 = h(notification);
            length = h10 != null ? h10.length : 0;
        }
        return length;
    }

    static NotificationCompat.Action g(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f8470g);
        boolean z10 = false;
        if (bundle2 != null) {
            z10 = bundle2.getBoolean(f8466c, false);
        }
        return new NotificationCompat.Action(bundle.getInt(f8467d), bundle.getCharSequence("title"), (PendingIntent) bundle.getParcelable(f8469f), bundle.getBundle(f8470g), d(i(bundle, f8471h)), d(i(bundle, f8472i)), z10, bundle.getInt(f8478o), bundle.getBoolean(f8479p), false, false);
    }

    private static Object[] h(Notification notification) {
        synchronized (f8483t) {
            if (!b()) {
                return null;
            }
            try {
                Object[] objArr = (Object[]) f8484u.get(notification);
                return objArr;
            } catch (IllegalAccessException e10) {
                Log.e(f8464a, "Unable to access notification actions", e10);
                f8488y = true;
                return null;
            }
        }
    }

    private static Bundle[] i(Bundle bundle, String str) {
        Parcelable[] parcelableArray = bundle.getParcelableArray(str);
        if ((parcelableArray instanceof Bundle[]) || parcelableArray == null) {
            return (Bundle[]) parcelableArray;
        }
        Bundle[] bundleArr = (Bundle[]) Arrays.copyOf(parcelableArray, parcelableArray.length, Bundle[].class);
        bundle.putParcelableArray(str, bundleArr);
        return bundleArr;
    }

    static Bundle j(NotificationCompat.Action action) {
        Bundle bundle = new Bundle();
        IconCompat f10 = action.f();
        bundle.putInt(f8467d, f10 != null ? f10.y() : 0);
        bundle.putCharSequence("title", action.j());
        bundle.putParcelable(f8469f, action.a());
        Bundle bundle2 = action.d() != null ? new Bundle(action.d()) : new Bundle();
        bundle2.putBoolean(f8466c, action.b());
        bundle.putBundle(f8470g, bundle2);
        bundle.putParcelableArray(f8471h, n(action.g()));
        bundle.putBoolean(f8479p, action.i());
        bundle.putInt(f8478o, action.h());
        return bundle;
    }

    public static Bundle k(Notification notification) {
        String str;
        String str2;
        synchronized (f8480q) {
            if (f8482s) {
                return null;
            }
            try {
                if (f8481r == null) {
                    Field declaredField = Notification.class.getDeclaredField(f8470g);
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        Log.e(f8464a, "Notification.extras field is not of type Bundle");
                        f8482s = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    f8481r = declaredField;
                }
                Bundle bundle = (Bundle) f8481r.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    f8481r.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException e10) {
                e = e10;
                str = f8464a;
                str2 = "Unable to access notification extras";
                Log.e(str, str2, e);
                f8482s = true;
                return null;
            } catch (NoSuchFieldException e11) {
                e = e11;
                str = f8464a;
                str2 = "Unable to access notification extras";
                Log.e(str, str2, e);
                f8482s = true;
                return null;
            }
        }
    }

    public static NotificationCompat.Action l(int i10, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle) {
        boolean z10;
        RemoteInput[] remoteInputArr;
        RemoteInput[] remoteInputArr2;
        Bundle bundle2 = bundle;
        if (bundle2 != null) {
            remoteInputArr2 = d(i(bundle2, f3.f8462f));
            remoteInputArr = d(i(bundle2, f8465b));
            z10 = bundle2.getBoolean(f8466c);
        } else {
            remoteInputArr2 = null;
            remoteInputArr = null;
            z10 = false;
        }
        return new NotificationCompat.Action(i10, charSequence, pendingIntent, bundle, remoteInputArr2, remoteInputArr, z10, 0, true, false, false);
    }

    private static Bundle m(RemoteInput remoteInput) {
        Bundle bundle = new Bundle();
        bundle.putString(f8473j, remoteInput.o());
        bundle.putCharSequence("label", remoteInput.n());
        bundle.putCharSequenceArray(f8475l, remoteInput.h());
        bundle.putBoolean(f8476m, remoteInput.f());
        bundle.putBundle(f8470g, remoteInput.m());
        Set<String> g10 = remoteInput.g();
        if (g10 != null && !g10.isEmpty()) {
            ArrayList arrayList = new ArrayList(g10.size());
            for (String add : g10) {
                arrayList.add(add);
            }
            bundle.putStringArrayList(f8477n, arrayList);
        }
        return bundle;
    }

    private static Bundle[] n(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[remoteInputArr.length];
        for (int i10 = 0; i10 < remoteInputArr.length; i10++) {
            bundleArr[i10] = m(remoteInputArr[i10]);
        }
        return bundleArr;
    }

    public static Bundle o(Notification.Builder builder, NotificationCompat.Action action) {
        IconCompat f10 = action.f();
        builder.addAction(f10 != null ? f10.y() : 0, action.j(), action.a());
        Bundle bundle = new Bundle(action.d());
        if (action.g() != null) {
            bundle.putParcelableArray(f3.f8462f, n(action.g()));
        }
        if (action.c() != null) {
            bundle.putParcelableArray(f8465b, n(action.c()));
        }
        bundle.putBoolean(f8466c, action.b());
        return bundle;
    }
}

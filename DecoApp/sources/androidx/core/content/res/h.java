package androidx.core.content.res;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.annotation.AnyRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DoNotInline;
import androidx.annotation.DrawableRes;
import androidx.annotation.FontRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.m;
import androidx.core.util.r;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.WeakHashMap;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    private static final String f8804a = "ResourcesCompat";

    /* renamed from: b  reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f8805b = new ThreadLocal<>();
    @GuardedBy("sColorStateCacheLock")

    /* renamed from: c  reason: collision with root package name */
    private static final WeakHashMap<f, SparseArray<e>> f8806c = new WeakHashMap<>(0);

    /* renamed from: d  reason: collision with root package name */
    private static final Object f8807d = new Object();
    @AnyRes

    /* renamed from: e  reason: collision with root package name */
    public static final int f8808e = 0;

    @RequiresApi(15)
    static class a {
        private a() {
        }

        @DoNotInline
        static Drawable a(Resources resources, int i10, int i11) {
            return resources.getDrawableForDensity(i10, i11);
        }
    }

    @RequiresApi(21)
    static class b {
        private b() {
        }

        @DoNotInline
        static Drawable a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getDrawable(i10, theme);
        }

        @DoNotInline
        static Drawable b(Resources resources, int i10, int i11, Resources.Theme theme) {
            return resources.getDrawableForDensity(i10, i11, theme);
        }
    }

    @RequiresApi(23)
    static class c {
        private c() {
        }

        @DoNotInline
        static int a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getColor(i10, theme);
        }

        @DoNotInline
        @NonNull
        static ColorStateList b(@NonNull Resources resources, @ColorRes int i10, @Nullable Resources.Theme theme) {
            return resources.getColorStateList(i10, theme);
        }
    }

    @RequiresApi(29)
    static class d {
        private d() {
        }

        @DoNotInline
        static float a(@NonNull Resources resources, @DimenRes int i10) {
            return resources.getFloat(i10);
        }
    }

    private static class e {

        /* renamed from: a  reason: collision with root package name */
        final ColorStateList f8809a;

        /* renamed from: b  reason: collision with root package name */
        final Configuration f8810b;

        /* renamed from: c  reason: collision with root package name */
        final int f8811c;

        e(@NonNull ColorStateList colorStateList, @NonNull Configuration configuration, @Nullable Resources.Theme theme) {
            this.f8809a = colorStateList;
            this.f8810b = configuration;
            this.f8811c = theme == null ? 0 : theme.hashCode();
        }
    }

    private static final class f {

        /* renamed from: a  reason: collision with root package name */
        final Resources f8812a;

        /* renamed from: b  reason: collision with root package name */
        final Resources.Theme f8813b;

        f(@NonNull Resources resources, @Nullable Resources.Theme theme) {
            this.f8812a = resources;
            this.f8813b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || f.class != obj.getClass()) {
                return false;
            }
            f fVar = (f) obj;
            return this.f8812a.equals(fVar.f8812a) && m.a(this.f8813b, fVar.f8813b);
        }

        public int hashCode() {
            return m.b(this.f8812a, this.f8813b);
        }
    }

    public static abstract class g {
        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public static Handler e(@Nullable Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public final void c(int i10, @Nullable Handler handler) {
            e(handler).post(new k(this, i10));
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public final void d(@NonNull Typeface typeface, @Nullable Handler handler) {
            e(handler).post(new j(this, typeface));
        }

        /* renamed from: h */
        public abstract void f(int i10);

        /* renamed from: i */
        public abstract void g(@NonNull Typeface typeface);
    }

    /* renamed from: androidx.core.content.res.h$h  reason: collision with other inner class name */
    public static final class C0062h {

        @RequiresApi(23)
        /* renamed from: androidx.core.content.res.h$h$a */
        static class a {

            /* renamed from: a  reason: collision with root package name */
            private static final Object f8814a = new Object();

            /* renamed from: b  reason: collision with root package name */
            private static Method f8815b;

            /* renamed from: c  reason: collision with root package name */
            private static boolean f8816c;

            private a() {
            }

            @SuppressLint({"BanUncheckedReflection"})
            static void a(@NonNull Resources.Theme theme) {
                synchronized (f8814a) {
                    if (!f8816c) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                            f8815b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e10) {
                            Log.i(h.f8804a, "Failed to retrieve rebase() method", e10);
                        }
                        f8816c = true;
                    }
                    Method method = f8815b;
                    if (method != null) {
                        try {
                            method.invoke(theme, new Object[0]);
                        } catch (IllegalAccessException | InvocationTargetException e11) {
                            Log.i(h.f8804a, "Failed to invoke rebase() method via reflection", e11);
                            f8815b = null;
                        }
                    }
                }
            }
        }

        @RequiresApi(29)
        /* renamed from: androidx.core.content.res.h$h$b */
        static class b {
            private b() {
            }

            @DoNotInline
            static void a(@NonNull Resources.Theme theme) {
                theme.rebase();
            }
        }

        private C0062h() {
        }

        public static void a(@NonNull Resources.Theme theme) {
            if (Build.VERSION.SDK_INT >= 29) {
                b.a(theme);
            } else {
                a.a(theme);
            }
        }
    }

    private h() {
    }

    private static void a(@NonNull f fVar, @ColorRes int i10, @NonNull ColorStateList colorStateList, @Nullable Resources.Theme theme) {
        synchronized (f8807d) {
            WeakHashMap<f, SparseArray<e>> weakHashMap = f8806c;
            SparseArray sparseArray = weakHashMap.get(fVar);
            if (sparseArray == null) {
                sparseArray = new SparseArray();
                weakHashMap.put(fVar, sparseArray);
            }
            sparseArray.append(i10, new e(colorStateList, fVar.f8812a.getConfiguration(), theme));
        }
    }

    public static void b(@NonNull Resources.Theme theme) {
        synchronized (f8807d) {
            Iterator<f> it2 = f8806c.keySet().iterator();
            while (it2.hasNext()) {
                f next = it2.next();
                if (next != null && theme.equals(next.f8813b)) {
                    it2.remove();
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0043, code lost:
        return null;
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static android.content.res.ColorStateList c(@androidx.annotation.NonNull androidx.core.content.res.h.f r5, @androidx.annotation.ColorRes int r6) {
        /*
            java.lang.Object r0 = f8807d
            monitor-enter(r0)
            java.util.WeakHashMap<androidx.core.content.res.h$f, android.util.SparseArray<androidx.core.content.res.h$e>> r1 = f8806c     // Catch:{ all -> 0x0045 }
            java.lang.Object r1 = r1.get(r5)     // Catch:{ all -> 0x0045 }
            android.util.SparseArray r1 = (android.util.SparseArray) r1     // Catch:{ all -> 0x0045 }
            if (r1 == 0) goto L_0x0042
            int r2 = r1.size()     // Catch:{ all -> 0x0045 }
            if (r2 <= 0) goto L_0x0042
            java.lang.Object r2 = r1.get(r6)     // Catch:{ all -> 0x0045 }
            androidx.core.content.res.h$e r2 = (androidx.core.content.res.h.e) r2     // Catch:{ all -> 0x0045 }
            if (r2 == 0) goto L_0x0042
            android.content.res.Configuration r3 = r2.f8810b     // Catch:{ all -> 0x0045 }
            android.content.res.Resources r4 = r5.f8812a     // Catch:{ all -> 0x0045 }
            android.content.res.Configuration r4 = r4.getConfiguration()     // Catch:{ all -> 0x0045 }
            boolean r3 = r3.equals(r4)     // Catch:{ all -> 0x0045 }
            if (r3 == 0) goto L_0x003f
            android.content.res.Resources$Theme r5 = r5.f8813b     // Catch:{ all -> 0x0045 }
            if (r5 != 0) goto L_0x0031
            int r3 = r2.f8811c     // Catch:{ all -> 0x0045 }
            if (r3 == 0) goto L_0x003b
        L_0x0031:
            if (r5 == 0) goto L_0x003f
            int r3 = r2.f8811c     // Catch:{ all -> 0x0045 }
            int r5 = r5.hashCode()     // Catch:{ all -> 0x0045 }
            if (r3 != r5) goto L_0x003f
        L_0x003b:
            android.content.res.ColorStateList r5 = r2.f8809a     // Catch:{ all -> 0x0045 }
            monitor-exit(r0)     // Catch:{ all -> 0x0045 }
            return r5
        L_0x003f:
            r1.remove(r6)     // Catch:{ all -> 0x0045 }
        L_0x0042:
            monitor-exit(r0)     // Catch:{ all -> 0x0045 }
            r5 = 0
            return r5
        L_0x0045:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0045 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.h.c(androidx.core.content.res.h$f, int):android.content.res.ColorStateList");
    }

    @Nullable
    public static Typeface d(@NonNull Context context, @FontRes int i10) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return p(context, i10, new TypedValue(), 0, (g) null, (Handler) null, false, true);
    }

    @ColorInt
    public static int e(@NonNull Resources resources, @ColorRes int i10, @Nullable Resources.Theme theme) throws Resources.NotFoundException {
        return c.a(resources, i10, theme);
    }

    @Nullable
    public static ColorStateList f(@NonNull Resources resources, @ColorRes int i10, @Nullable Resources.Theme theme) throws Resources.NotFoundException {
        f fVar = new f(resources, theme);
        ColorStateList c10 = c(fVar, i10);
        if (c10 != null) {
            return c10;
        }
        ColorStateList n10 = n(resources, i10, theme);
        if (n10 == null) {
            return c.b(resources, i10, theme);
        }
        a(fVar, i10, n10, theme);
        return n10;
    }

    @Nullable
    public static Drawable g(@NonNull Resources resources, @DrawableRes int i10, @Nullable Resources.Theme theme) throws Resources.NotFoundException {
        return b.a(resources, i10, theme);
    }

    @Nullable
    public static Drawable h(@NonNull Resources resources, @DrawableRes int i10, int i11, @Nullable Resources.Theme theme) throws Resources.NotFoundException {
        return b.b(resources, i10, i11, theme);
    }

    public static float i(@NonNull Resources resources, @DimenRes int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            return d.a(resources, i10);
        }
        TypedValue m10 = m();
        resources.getValue(i10, m10, true);
        if (m10.type == 4) {
            return m10.getFloat();
        }
        throw new Resources.NotFoundException("Resource ID #0x" + Integer.toHexString(i10) + " type #0x" + Integer.toHexString(m10.type) + " is not valid");
    }

    @Nullable
    public static Typeface j(@NonNull Context context, @FontRes int i10) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return p(context, i10, new TypedValue(), 0, (g) null, (Handler) null, false, false);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static Typeface k(@NonNull Context context, @FontRes int i10, @NonNull TypedValue typedValue, int i11, @Nullable g gVar) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return p(context, i10, typedValue, i11, gVar, (Handler) null, true, false);
    }

    public static void l(@NonNull Context context, @FontRes int i10, @NonNull g gVar, @Nullable Handler handler) throws Resources.NotFoundException {
        r.l(gVar);
        if (context.isRestricted()) {
            gVar.c(-4, handler);
            return;
        }
        p(context, i10, new TypedValue(), 0, gVar, handler, false, false);
    }

    @NonNull
    private static TypedValue m() {
        ThreadLocal<TypedValue> threadLocal = f8805b;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    @Nullable
    private static ColorStateList n(Resources resources, int i10, @Nullable Resources.Theme theme) {
        if (o(resources, i10)) {
            return null;
        }
        try {
            return c.a(resources, resources.getXml(i10), theme);
        } catch (Exception e10) {
            Log.w(f8804a, "Failed to inflate ColorStateList, leaving it to the framework", e10);
            return null;
        }
    }

    private static boolean o(@NonNull Resources resources, @ColorRes int i10) {
        TypedValue m10 = m();
        resources.getValue(i10, m10, true);
        int i11 = m10.type;
        return i11 >= 28 && i11 <= 31;
    }

    private static Typeface p(@NonNull Context context, int i10, @NonNull TypedValue typedValue, int i11, @Nullable g gVar, @Nullable Handler handler, boolean z10, boolean z11) {
        Resources resources = context.getResources();
        int i12 = i10;
        resources.getValue(i10, typedValue, true);
        Typeface q10 = q(context, resources, typedValue, i10, i11, gVar, handler, z10, z11);
        if (q10 != null || gVar != null || z11) {
            return q10;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i10) + " could not be retrieved.");
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x00aa  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static android.graphics.Typeface q(@androidx.annotation.NonNull android.content.Context r17, android.content.res.Resources r18, @androidx.annotation.NonNull android.util.TypedValue r19, int r20, int r21, @androidx.annotation.Nullable androidx.core.content.res.h.g r22, @androidx.annotation.Nullable android.os.Handler r23, boolean r24, boolean r25) {
        /*
            r0 = r18
            r1 = r19
            r4 = r20
            r11 = r22
            r12 = r23
            java.lang.String r13 = "ResourcesCompat"
            java.lang.CharSequence r2 = r1.string
            if (r2 == 0) goto L_0x00ae
            java.lang.String r14 = r2.toString()
            java.lang.String r2 = "res/"
            boolean r2 = r14.startsWith(r2)
            r15 = -3
            r16 = 0
            if (r2 != 0) goto L_0x0025
            if (r11 == 0) goto L_0x0024
            r11.c(r15, r12)
        L_0x0024:
            return r16
        L_0x0025:
            int r2 = r1.assetCookie
            r7 = r21
            android.graphics.Typeface r2 = androidx.core.graphics.k2.k(r0, r4, r14, r2, r7)
            if (r2 == 0) goto L_0x0035
            if (r11 == 0) goto L_0x0034
            r11.d(r2, r12)
        L_0x0034:
            return r2
        L_0x0035:
            if (r25 == 0) goto L_0x0038
            return r16
        L_0x0038:
            java.lang.String r2 = r14.toLowerCase()     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x008a }
            java.lang.String r3 = ".xml"
            boolean r2 = r2.endsWith(r3)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x008a }
            if (r2 == 0) goto L_0x006f
            android.content.res.XmlResourceParser r2 = r0.getXml(r4)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x008a }
            androidx.core.content.res.FontResourcesParserCompat$b r2 = androidx.core.content.res.FontResourcesParserCompat.b(r2, r0)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x008a }
            if (r2 != 0) goto L_0x0059
            java.lang.String r0 = "Failed to find font-family tag"
            android.util.Log.e(r13, r0)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x008a }
            if (r11 == 0) goto L_0x0058
            r11.c(r15, r12)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x008a }
        L_0x0058:
            return r16
        L_0x0059:
            int r6 = r1.assetCookie     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x008a }
            r1 = r17
            r3 = r18
            r4 = r20
            r5 = r14
            r7 = r21
            r8 = r22
            r9 = r23
            r10 = r24
            android.graphics.Typeface r0 = androidx.core.graphics.k2.f(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x008a }
            return r0
        L_0x006f:
            int r5 = r1.assetCookie     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x008a }
            r1 = r17
            r2 = r18
            r3 = r20
            r4 = r14
            r6 = r21
            android.graphics.Typeface r0 = androidx.core.graphics.k2.h(r1, r2, r3, r4, r5, r6)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x008a }
            if (r11 == 0) goto L_0x0089
            if (r0 == 0) goto L_0x0086
            r11.d(r0, r12)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x008a }
            goto L_0x0089
        L_0x0086:
            r11.c(r15, r12)     // Catch:{ XmlPullParserException -> 0x0093, IOException -> 0x008a }
        L_0x0089:
            return r0
        L_0x008a:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to read xml resource "
            goto L_0x009b
        L_0x0093:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to parse xml resource "
        L_0x009b:
            r1.append(r2)
            r1.append(r14)
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r13, r1, r0)
            if (r11 == 0) goto L_0x00ad
            r11.c(r15, r12)
        L_0x00ad:
            return r16
        L_0x00ae:
            android.content.res.Resources$NotFoundException r2 = new android.content.res.Resources$NotFoundException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Resource \""
            r3.append(r5)
            java.lang.String r0 = r0.getResourceName(r4)
            r3.append(r0)
            java.lang.String r0 = "\" ("
            r3.append(r0)
            java.lang.String r0 = java.lang.Integer.toHexString(r20)
            r3.append(r0)
            java.lang.String r0 = ") is not a Font: "
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.h.q(android.content.Context, android.content.res.Resources, android.util.TypedValue, int, int, androidx.core.content.res.h$g, android.os.Handler, boolean, boolean):android.graphics.Typeface");
    }
}

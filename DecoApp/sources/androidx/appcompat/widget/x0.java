package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.l;
import androidx.collection.m;
import f.a;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import skin.support.b;

public final class x0 {

    /* renamed from: i  reason: collision with root package name */
    private static final String f1673i = "SkinResourceManagerInternal";

    /* renamed from: j  reason: collision with root package name */
    private static final boolean f1674j = false;

    /* renamed from: k  reason: collision with root package name */
    private static final String f1675k = "appcompat_skip_skip";

    /* renamed from: l  reason: collision with root package name */
    private static final String f1676l = "android.graphics.drawable.VectorDrawable";

    /* renamed from: m  reason: collision with root package name */
    private static x0 f1677m;

    /* renamed from: n  reason: collision with root package name */
    private static final c f1678n = new c(6);

    /* renamed from: a  reason: collision with root package name */
    private WeakHashMap<Context, m<ColorStateList>> f1679a;

    /* renamed from: b  reason: collision with root package name */
    private l<String, e> f1680b;

    /* renamed from: c  reason: collision with root package name */
    private l<String, e> f1681c;

    /* renamed from: d  reason: collision with root package name */
    private m<String> f1682d;

    /* renamed from: e  reason: collision with root package name */
    private final WeakHashMap<Context, androidx.collection.h<WeakReference<Drawable.ConstantState>>> f1683e = new WeakHashMap<>(0);

    /* renamed from: f  reason: collision with root package name */
    private TypedValue f1684f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1685g;

    /* renamed from: h  reason: collision with root package name */
    private g f1686h;

    static class a implements e {
        a() {
        }

        public Drawable a(int i10, @NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) {
            try {
                return androidx.appcompat.graphics.drawable.a.C(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e10) {
                hq.d.a("AsldcInflateDelegate Exception while inflating <animated-selector>", e10);
                return null;
            }
        }
    }

    private static class b implements e {
        b() {
        }

        public Drawable a(int i10, @NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.c.f(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e10) {
                hq.d.a("AvdcInflateDelegate Exception while inflating <animated-vector>", e10);
                return null;
            }
        }
    }

    private static class c extends androidx.collection.j<Integer, PorterDuffColorFilter> {
        public c(int i10) {
            super(i10);
        }

        private static int a(int i10, PorterDuff.Mode mode) {
            return ((i10 + 31) * 31) + mode.hashCode();
        }

        /* access modifiers changed from: package-private */
        public PorterDuffColorFilter b(int i10, PorterDuff.Mode mode) {
            return (PorterDuffColorFilter) get(Integer.valueOf(a(i10, mode)));
        }

        /* access modifiers changed from: package-private */
        public PorterDuffColorFilter c(int i10, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return (PorterDuffColorFilter) put(Integer.valueOf(a(i10, mode)), porterDuffColorFilter);
        }
    }

    static class d implements e {
        d() {
        }

        @SuppressLint({"RestrictedApi"})
        public Drawable a(int i10, @NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    a.c.c(drawable, context.getResources(), xmlPullParser, attributeSet, theme);
                    return drawable;
                } catch (Exception e10) {
                    hq.d.a("DrawableDelegate Exception while inflating <drawable>", e10);
                }
            }
            return null;
        }
    }

    private interface e {
        Drawable a(int i10, @NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme);
    }

    static class f implements e {
        f() {
        }

        public Drawable a(int i10, @NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) {
            try {
                return skin.support.content.res.d.a(context, xmlPullParser, attributeSet);
            } catch (Exception e10) {
                hq.d.a("ShapeDrawableInflateDelegate Exception while inflating <layer-list>", e10);
                return null;
            }
        }
    }

    public interface g {
        @Nullable
        ColorStateList a(@NonNull Context context, @DrawableRes int i10);

        boolean b(@NonNull Context context, @DrawableRes int i10, @NonNull Drawable drawable);

        @Nullable
        PorterDuff.Mode c(int i10);

        boolean d(@NonNull Context context, @DrawableRes int i10, @NonNull Drawable drawable);

        @Nullable
        Drawable e(@NonNull x0 x0Var, @NonNull Context context, @DrawableRes int i10);
    }

    static class h implements e {
        h() {
        }

        public Drawable a(int i10, @NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) {
            try {
                return skin.support.content.res.g.a(i10, context, xmlPullParser, attributeSet);
            } catch (Exception e10) {
                hq.d.a("ShapeDrawableInflateDelegate Exception while inflating <shape>", e10);
                return null;
            }
        }
    }

    static class i implements e {
        i() {
        }

        public Drawable a(int i10, @NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) {
            try {
                return skin.support.content.res.h.a(context, xmlPullParser, attributeSet);
            } catch (Exception e10) {
                hq.d.a("StateListDrawableInflateDelegate Exception while inflating <selector>", e10);
                return null;
            }
        }
    }

    private static class j implements e {
        j() {
        }

        public Drawable a(int i10, @NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.i.f(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e10) {
                hq.d.a("VdcInflateDelegate Exception while inflating <vector>", e10);
                return null;
            }
        }
    }

    private void a(@NonNull String str, @NonNull e eVar) {
        if (this.f1680b == null) {
            this.f1680b = new l<>();
        }
        this.f1680b.put(str, eVar);
    }

    private synchronized boolean b(@NonNull Context context, long j10, @NonNull Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return false;
        }
        androidx.collection.h hVar = this.f1683e.get(context);
        if (hVar == null) {
            hVar = new androidx.collection.h();
            this.f1683e.put(context, hVar);
        }
        hVar.p(j10, new WeakReference(constantState));
        return true;
    }

    private void c(@NonNull String str, @NonNull e eVar) {
        if (this.f1681c == null) {
            this.f1681c = new l<>();
        }
        this.f1681c.put(str, eVar);
    }

    private void d(@NonNull Context context, @DrawableRes int i10, @NonNull ColorStateList colorStateList) {
        if (this.f1679a == null) {
            this.f1679a = new WeakHashMap<>();
        }
        m mVar = this.f1679a.get(context);
        if (mVar == null) {
            mVar = new m();
            this.f1679a.put(context, mVar);
        }
        mVar.a(i10, colorStateList);
    }

    private void e(@NonNull Context context) {
        if (!this.f1685g) {
            this.f1685g = true;
            Drawable k10 = k(context, b.g.abc_vector_test);
            if (k10 == null || !t(k10)) {
                this.f1685g = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
    }

    private static long g(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    private Drawable h(@NonNull Context context, @DrawableRes int i10) {
        if (this.f1684f == null) {
            this.f1684f = new TypedValue();
        }
        TypedValue typedValue = this.f1684f;
        skin.support.content.res.e.w(context, i10, typedValue, true);
        long g10 = g(typedValue);
        Drawable j10 = j(context, g10);
        if (j10 != null) {
            return j10;
        }
        g gVar = this.f1686h;
        Drawable e10 = gVar == null ? null : gVar.e(this, context, i10);
        if (e10 != null) {
            e10.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, g10, e10);
        }
        return e10;
    }

    public static synchronized x0 i() {
        x0 x0Var;
        synchronized (x0.class) {
            if (f1677m == null) {
                x0 x0Var2 = new x0();
                f1677m = x0Var2;
                s(x0Var2);
            }
            x0Var = f1677m;
        }
        return x0Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002c, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized android.graphics.drawable.Drawable j(@androidx.annotation.NonNull android.content.Context r4, long r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.WeakHashMap<android.content.Context, androidx.collection.h<java.lang.ref.WeakReference<android.graphics.drawable.Drawable$ConstantState>>> r0 = r3.f1683e     // Catch:{ all -> 0x002d }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ all -> 0x002d }
            androidx.collection.h r0 = (androidx.collection.h) r0     // Catch:{ all -> 0x002d }
            r1 = 0
            if (r0 != 0) goto L_0x000e
            monitor-exit(r3)
            return r1
        L_0x000e:
            java.lang.Object r2 = r0.i(r5)     // Catch:{ all -> 0x002d }
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2     // Catch:{ all -> 0x002d }
            if (r2 == 0) goto L_0x002b
            java.lang.Object r2 = r2.get()     // Catch:{ all -> 0x002d }
            android.graphics.drawable.Drawable$ConstantState r2 = (android.graphics.drawable.Drawable.ConstantState) r2     // Catch:{ all -> 0x002d }
            if (r2 == 0) goto L_0x0028
            android.content.res.Resources r4 = r4.getResources()     // Catch:{ all -> 0x002d }
            android.graphics.drawable.Drawable r4 = r2.newDrawable(r4)     // Catch:{ all -> 0x002d }
            monitor-exit(r3)
            return r4
        L_0x0028:
            r0.s(r5)     // Catch:{ all -> 0x002d }
        L_0x002b:
            monitor-exit(r3)
            return r1
        L_0x002d:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.x0.j(android.content.Context, long):android.graphics.drawable.Drawable");
    }

    public static synchronized PorterDuffColorFilter m(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter b10;
        synchronized (x0.class) {
            c cVar = f1678n;
            b10 = cVar.b(i10, mode);
            if (b10 == null) {
                b10 = new PorterDuffColorFilter(i10, mode);
                cVar.c(i10, mode, b10);
            }
        }
        return b10;
    }

    private ColorStateList q(@NonNull Context context, @DrawableRes int i10) {
        m mVar;
        WeakHashMap<Context, m<ColorStateList>> weakHashMap = this.f1679a;
        if (weakHashMap == null || (mVar = weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) mVar.i(i10);
    }

    private static void s(@NonNull x0 x0Var) {
        x0Var.c("selector", new i());
        x0Var.c("shape", new h());
        x0Var.c("layer-list", new f());
    }

    private static boolean t(@NonNull Drawable drawable) {
        return (drawable instanceof androidx.vectordrawable.graphics.drawable.i) || f1676l.equals(drawable.getClass().getName());
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0072 A[Catch:{ Exception -> 0x00a7 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x009f A[Catch:{ Exception -> 0x00a7 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.graphics.drawable.Drawable u(@androidx.annotation.NonNull android.content.Context r16, @androidx.annotation.DrawableRes int r17, androidx.collection.l<java.lang.String, androidx.appcompat.widget.x0.e> r18) {
        /*
            r15 = this;
            r1 = r15
            r0 = r16
            r8 = r17
            r2 = r18
            r3 = 0
            if (r2 == 0) goto L_0x00b5
            boolean r4 = r18.isEmpty()
            if (r4 != 0) goto L_0x00b5
            androidx.collection.m<java.lang.String> r4 = r1.f1682d
            java.lang.String r9 = "appcompat_skip_skip"
            if (r4 == 0) goto L_0x002b
            java.lang.Object r4 = r4.i(r8)
            java.lang.String r4 = (java.lang.String) r4
            boolean r5 = r9.equals(r4)
            if (r5 != 0) goto L_0x002a
            if (r4 == 0) goto L_0x0032
            java.lang.Object r4 = r2.get(r4)
            if (r4 != 0) goto L_0x0032
        L_0x002a:
            return r3
        L_0x002b:
            androidx.collection.m r3 = new androidx.collection.m
            r3.<init>()
            r1.f1682d = r3
        L_0x0032:
            android.util.TypedValue r3 = r1.f1684f
            if (r3 != 0) goto L_0x003d
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            r1.f1684f = r3
        L_0x003d:
            android.util.TypedValue r10 = r1.f1684f
            r3 = 1
            skin.support.content.res.e.w(r0, r8, r10, r3)
            long r11 = g(r10)
            android.graphics.drawable.Drawable r13 = r15.j(r0, r11)
            if (r13 == 0) goto L_0x004e
            return r13
        L_0x004e:
            java.lang.CharSequence r4 = r10.string
            if (r4 == 0) goto L_0x00ad
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = ".xml"
            boolean r4 = r4.endsWith(r5)
            if (r4 == 0) goto L_0x00ad
            android.content.res.XmlResourceParser r14 = skin.support.content.res.e.x(r16, r17)     // Catch:{ Exception -> 0x00a7 }
            android.util.AttributeSet r6 = android.util.Xml.asAttributeSet(r14)     // Catch:{ Exception -> 0x00a7 }
        L_0x0066:
            int r4 = r14.next()     // Catch:{ Exception -> 0x00a7 }
            r5 = 2
            if (r4 == r5) goto L_0x0070
            if (r4 == r3) goto L_0x0070
            goto L_0x0066
        L_0x0070:
            if (r4 != r5) goto L_0x009f
            java.lang.String r3 = r14.getName()     // Catch:{ Exception -> 0x00a7 }
            androidx.collection.m<java.lang.String> r4 = r1.f1682d     // Catch:{ Exception -> 0x00a7 }
            r4.a(r8, r3)     // Catch:{ Exception -> 0x00a7 }
            java.lang.Object r2 = r2.get(r3)     // Catch:{ Exception -> 0x00a7 }
            androidx.appcompat.widget.x0$e r2 = (androidx.appcompat.widget.x0.e) r2     // Catch:{ Exception -> 0x00a7 }
            if (r2 == 0) goto L_0x0091
            android.content.res.Resources$Theme r7 = r16.getTheme()     // Catch:{ Exception -> 0x00a7 }
            r3 = r17
            r4 = r16
            r5 = r14
            android.graphics.drawable.Drawable r2 = r2.a(r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x00a7 }
            r13 = r2
        L_0x0091:
            r14.close()     // Catch:{ Exception -> 0x00a7 }
            if (r13 == 0) goto L_0x00ad
            int r2 = r10.changingConfigurations     // Catch:{ Exception -> 0x00a7 }
            r13.setChangingConfigurations(r2)     // Catch:{ Exception -> 0x00a7 }
            r15.b(r0, r11, r13)     // Catch:{ Exception -> 0x00a7 }
            goto L_0x00ad
        L_0x009f:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException     // Catch:{ Exception -> 0x00a7 }
            java.lang.String r2 = "No start tag found"
            r0.<init>(r2)     // Catch:{ Exception -> 0x00a7 }
            throw r0     // Catch:{ Exception -> 0x00a7 }
        L_0x00a7:
            r0 = move-exception
            java.lang.String r2 = "SkinResourceManagerInternal Exception while inflating drawable"
            hq.d.a(r2, r0)
        L_0x00ad:
            if (r13 != 0) goto L_0x00b4
            androidx.collection.m<java.lang.String> r0 = r1.f1682d
            r0.a(r8, r9)
        L_0x00b4:
            return r13
        L_0x00b5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.x0.u(android.content.Context, int, androidx.collection.l):android.graphics.drawable.Drawable");
    }

    @SuppressLint({"RestrictedApi"})
    private Drawable x(@NonNull Context context, @DrawableRes int i10, boolean z10, @NonNull Drawable drawable) {
        ColorStateList p10 = p(context, i10);
        if (p10 != null) {
            if (g0.a(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable r10 = androidx.core.graphics.drawable.d.r(drawable);
            androidx.core.graphics.drawable.d.o(r10, p10);
            PorterDuff.Mode r11 = r(i10);
            if (r11 == null) {
                return r10;
            }
            androidx.core.graphics.drawable.d.p(r10, r11);
            return r10;
        }
        g gVar = this.f1686h;
        if ((gVar == null || !gVar.d(context, i10, drawable)) && !y(context, i10, drawable) && z10) {
            return null;
        }
        return drawable;
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f1683e.clear();
        m<String> mVar = this.f1682d;
        if (mVar != null) {
            mVar.b();
        }
        WeakHashMap<Context, m<ColorStateList>> weakHashMap = this.f1679a;
        if (weakHashMap != null) {
            weakHashMap.clear();
        }
        f1678n.evictAll();
    }

    public synchronized Drawable k(@NonNull Context context, @DrawableRes int i10) {
        return l(context, i10, false);
    }

    /* access modifiers changed from: package-private */
    @SuppressLint({"RestrictedApi"})
    public synchronized Drawable l(@NonNull Context context, @DrawableRes int i10, boolean z10) {
        Drawable u10;
        e(context);
        u10 = u(context, i10, this.f1680b);
        if (u10 == null) {
            u10 = h(context, i10);
        }
        if (u10 == null) {
            u10 = skin.support.content.res.e.g(context, i10);
        }
        if (u10 != null) {
            u10 = x(context, i10, z10, u10);
        }
        if (u10 != null) {
            g0.b(u10);
        }
        return u10;
    }

    /* access modifiers changed from: package-private */
    public synchronized Drawable n(@NonNull Context context, @DrawableRes int i10) {
        Drawable u10;
        e(context);
        u10 = u(context, i10, this.f1681c);
        if (u10 == null) {
            u10 = h(context, i10);
        }
        if (u10 == null) {
            u10 = e.a.b(context, i10);
        }
        return u10;
    }

    /* access modifiers changed from: package-private */
    public synchronized Drawable o(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        e eVar = this.f1681c.get(xmlPullParser.getName());
        if (eVar == null) {
            return null;
        }
        return eVar.a(0, context, xmlPullParser, attributeSet, context.getTheme());
    }

    /* access modifiers changed from: package-private */
    public synchronized ColorStateList p(@NonNull Context context, @DrawableRes int i10) {
        ColorStateList q10;
        q10 = q(context, i10);
        if (q10 == null) {
            g gVar = this.f1686h;
            q10 = gVar == null ? null : gVar.a(context, i10);
            if (q10 != null) {
                d(context, i10, q10);
            }
        }
        return q10;
    }

    /* access modifiers changed from: package-private */
    public PorterDuff.Mode r(int i10) {
        g gVar = this.f1686h;
        if (gVar == null) {
            return null;
        }
        return gVar.c(i10);
    }

    public synchronized void v(@NonNull Context context) {
        androidx.collection.h hVar = this.f1683e.get(context);
        if (hVar != null) {
            hVar.b();
        }
    }

    public synchronized void w(g gVar) {
        this.f1686h = gVar;
    }

    /* access modifiers changed from: package-private */
    public boolean y(@NonNull Context context, @DrawableRes int i10, @NonNull Drawable drawable) {
        g gVar = this.f1686h;
        return gVar != null && gVar.b(context, i10, drawable);
    }
}

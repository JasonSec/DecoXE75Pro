package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.h;
import androidx.core.view.ViewCompat;
import d.a;
import java.lang.ref.WeakReference;
import java.util.Locale;

class r {

    /* renamed from: n  reason: collision with root package name */
    private static final int f1583n = -1;

    /* renamed from: o  reason: collision with root package name */
    private static final int f1584o = 1;

    /* renamed from: p  reason: collision with root package name */
    private static final int f1585p = 2;

    /* renamed from: q  reason: collision with root package name */
    private static final int f1586q = 3;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f1587a;

    /* renamed from: b  reason: collision with root package name */
    private c1 f1588b;

    /* renamed from: c  reason: collision with root package name */
    private c1 f1589c;

    /* renamed from: d  reason: collision with root package name */
    private c1 f1590d;

    /* renamed from: e  reason: collision with root package name */
    private c1 f1591e;

    /* renamed from: f  reason: collision with root package name */
    private c1 f1592f;

    /* renamed from: g  reason: collision with root package name */
    private c1 f1593g;

    /* renamed from: h  reason: collision with root package name */
    private c1 f1594h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    private final x f1595i;

    /* renamed from: j  reason: collision with root package name */
    private int f1596j = 0;

    /* renamed from: k  reason: collision with root package name */
    private int f1597k = -1;

    /* renamed from: l  reason: collision with root package name */
    private Typeface f1598l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1599m;

    class a extends h.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f1600a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f1601b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ WeakReference f1602c;

        a(int i10, int i11, WeakReference weakReference) {
            this.f1600a = i10;
            this.f1601b = i11;
            this.f1602c = weakReference;
        }

        public void h(int i10) {
        }

        public void i(@NonNull Typeface typeface) {
            int i10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f1600a) != -1) {
                typeface = g.a(typeface, i10, (this.f1601b & 2) != 0);
            }
            r.this.n(this.f1602c, typeface);
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f1604a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Typeface f1605b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f1606c;

        b(TextView textView, Typeface typeface, int i10) {
            this.f1604a = textView;
            this.f1605b = typeface;
            this.f1606c = i10;
        }

        public void run() {
            this.f1604a.setTypeface(this.f1605b, this.f1606c);
        }
    }

    @RequiresApi(17)
    static class c {
        private c() {
        }

        @DoNotInline
        static Drawable[] a(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }

        @DoNotInline
        static void b(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        }

        @DoNotInline
        static void c(TextView textView, Locale locale) {
            textView.setTextLocale(locale);
        }
    }

    @RequiresApi(21)
    static class d {
        private d() {
        }

        @DoNotInline
        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    @RequiresApi(24)
    static class e {
        private e() {
        }

        @DoNotInline
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        @DoNotInline
        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    @RequiresApi(26)
    static class f {
        private f() {
        }

        @DoNotInline
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        @DoNotInline
        static void b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        @DoNotInline
        static void c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        @DoNotInline
        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    @RequiresApi(28)
    static class g {
        private g() {
        }

        @DoNotInline
        static Typeface a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    r(@NonNull TextView textView) {
        this.f1587a = textView;
        this.f1595i = new x(textView);
    }

    private void B(int i10, float f10) {
        this.f1595i.w(i10, f10);
    }

    private void C(Context context, e1 e1Var) {
        String w10;
        Typeface typeface;
        Typeface typeface2;
        this.f1596j = e1Var.o(a.m.TextAppearance_android_textStyle, this.f1596j);
        int i10 = Build.VERSION.SDK_INT;
        boolean z10 = false;
        if (i10 >= 28) {
            int o10 = e1Var.o(a.m.TextAppearance_android_textFontWeight, -1);
            this.f1597k = o10;
            if (o10 != -1) {
                this.f1596j = (this.f1596j & 2) | 0;
            }
        }
        int i11 = a.m.TextAppearance_android_fontFamily;
        if (e1Var.C(i11) || e1Var.C(a.m.TextAppearance_fontFamily)) {
            this.f1598l = null;
            int i12 = a.m.TextAppearance_fontFamily;
            if (e1Var.C(i12)) {
                i11 = i12;
            }
            int i13 = this.f1597k;
            int i14 = this.f1596j;
            if (!context.isRestricted()) {
                try {
                    Typeface k10 = e1Var.k(i11, this.f1596j, new a(i13, i14, new WeakReference(this.f1587a)));
                    if (k10 != null) {
                        if (i10 >= 28 && this.f1597k != -1) {
                            k10 = g.a(Typeface.create(k10, 0), this.f1597k, (this.f1596j & 2) != 0);
                        }
                        this.f1598l = k10;
                    }
                    this.f1599m = this.f1598l == null;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.f1598l == null && (w10 = e1Var.w(i11)) != null) {
                if (Build.VERSION.SDK_INT < 28 || this.f1597k == -1) {
                    typeface = Typeface.create(w10, this.f1596j);
                } else {
                    Typeface create = Typeface.create(w10, 0);
                    int i15 = this.f1597k;
                    if ((this.f1596j & 2) != 0) {
                        z10 = true;
                    }
                    typeface = g.a(create, i15, z10);
                }
                this.f1598l = typeface;
                return;
            }
            return;
        }
        int i16 = a.m.TextAppearance_android_typeface;
        if (e1Var.C(i16)) {
            this.f1599m = false;
            int o11 = e1Var.o(i16, 1);
            if (o11 == 1) {
                typeface2 = Typeface.SANS_SERIF;
            } else if (o11 == 2) {
                typeface2 = Typeface.SERIF;
            } else if (o11 == 3) {
                typeface2 = Typeface.MONOSPACE;
            } else {
                return;
            }
            this.f1598l = typeface2;
        }
    }

    private void a(Drawable drawable, c1 c1Var) {
        if (drawable != null && c1Var != null) {
            g.j(drawable, c1Var, this.f1587a.getDrawableState());
        }
    }

    private static c1 d(Context context, g gVar, int i10) {
        ColorStateList f10 = gVar.f(context, i10);
        if (f10 == null) {
            return null;
        }
        c1 c1Var = new c1();
        c1Var.f1415d = true;
        c1Var.f1412a = f10;
        return c1Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] a10 = c.a(this.f1587a);
            TextView textView = this.f1587a;
            if (drawable5 == null) {
                drawable5 = a10[0];
            }
            if (drawable2 == null) {
                drawable2 = a10[1];
            }
            if (drawable6 == null) {
                drawable6 = a10[2];
            }
            if (drawable4 == null) {
                drawable4 = a10[3];
            }
            c.b(textView, drawable5, drawable2, drawable6, drawable4);
        } else if (drawable != null || drawable2 != null || drawable3 != null || drawable4 != null) {
            Drawable[] a11 = c.a(this.f1587a);
            Drawable drawable7 = a11[0];
            if (drawable7 == null && a11[2] == null) {
                Drawable[] compoundDrawables = this.f1587a.getCompoundDrawables();
                TextView textView2 = this.f1587a;
                if (drawable == null) {
                    drawable = compoundDrawables[0];
                }
                if (drawable2 == null) {
                    drawable2 = compoundDrawables[1];
                }
                if (drawable3 == null) {
                    drawable3 = compoundDrawables[2];
                }
                if (drawable4 == null) {
                    drawable4 = compoundDrawables[3];
                }
                textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
                return;
            }
            TextView textView3 = this.f1587a;
            if (drawable2 == null) {
                drawable2 = a11[1];
            }
            Drawable drawable8 = a11[2];
            if (drawable4 == null) {
                drawable4 = a11[3];
            }
            c.b(textView3, drawable7, drawable2, drawable8, drawable4);
        }
    }

    private void z() {
        c1 c1Var = this.f1594h;
        this.f1588b = c1Var;
        this.f1589c = c1Var;
        this.f1590d = c1Var;
        this.f1591e = c1Var;
        this.f1592f = c1Var;
        this.f1593g = c1Var;
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void A(int i10, float f10) {
        if (!p1.f1570c && !l()) {
            B(i10, f10);
        }
    }

    /* access modifiers changed from: package-private */
    public void b() {
        if (!(this.f1588b == null && this.f1589c == null && this.f1590d == null && this.f1591e == null)) {
            Drawable[] compoundDrawables = this.f1587a.getCompoundDrawables();
            a(compoundDrawables[0], this.f1588b);
            a(compoundDrawables[1], this.f1589c);
            a(compoundDrawables[2], this.f1590d);
            a(compoundDrawables[3], this.f1591e);
        }
        if (this.f1592f != null || this.f1593g != null) {
            Drawable[] a10 = c.a(this.f1587a);
            a(a10[0], this.f1592f);
            a(a10[2], this.f1593g);
        }
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void c() {
        this.f1595i.b();
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return this.f1595i.h();
    }

    /* access modifiers changed from: package-private */
    public int f() {
        return this.f1595i.i();
    }

    /* access modifiers changed from: package-private */
    public int g() {
        return this.f1595i.j();
    }

    /* access modifiers changed from: package-private */
    public int[] h() {
        return this.f1595i.k();
    }

    /* access modifiers changed from: package-private */
    public int i() {
        return this.f1595i.l();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public ColorStateList j() {
        c1 c1Var = this.f1594h;
        if (c1Var != null) {
            return c1Var.f1412a;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public PorterDuff.Mode k() {
        c1 c1Var = this.f1594h;
        if (c1Var != null) {
            return c1Var.f1413b;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean l() {
        return this.f1595i.q();
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x0201  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x020a  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0210  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x021e  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x022f  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0254  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x025b  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0262  */
    /* JADX WARNING: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x010f  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x015d  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0164  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0187  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01bf  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x01c5  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01ce  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01d4  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01e3  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01ec  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x01f2  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01fb  */
    @android.annotation.SuppressLint({"NewApi"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void m(@androidx.annotation.Nullable android.util.AttributeSet r20, int r21) {
        /*
            r19 = this;
            r7 = r19
            r8 = r20
            r9 = r21
            android.widget.TextView r0 = r7.f1587a
            android.content.Context r10 = r0.getContext()
            androidx.appcompat.widget.g r11 = androidx.appcompat.widget.g.b()
            int[] r2 = d.a.m.AppCompatTextHelper
            r12 = 0
            androidx.appcompat.widget.e1 r13 = androidx.appcompat.widget.e1.G(r10, r8, r2, r9, r12)
            android.widget.TextView r0 = r7.f1587a
            android.content.Context r1 = r0.getContext()
            android.content.res.TypedArray r4 = r13.B()
            r6 = 0
            r3 = r20
            r5 = r21
            androidx.core.view.ViewCompat.z1(r0, r1, r2, r3, r4, r5, r6)
            int r0 = d.a.m.AppCompatTextHelper_android_textAppearance
            r14 = -1
            int r0 = r13.u(r0, r14)
            int r1 = d.a.m.AppCompatTextHelper_android_drawableLeft
            boolean r2 = r13.C(r1)
            if (r2 == 0) goto L_0x0042
            int r1 = r13.u(r1, r12)
            androidx.appcompat.widget.c1 r1 = d(r10, r11, r1)
            r7.f1588b = r1
        L_0x0042:
            int r1 = d.a.m.AppCompatTextHelper_android_drawableTop
            boolean r2 = r13.C(r1)
            if (r2 == 0) goto L_0x0054
            int r1 = r13.u(r1, r12)
            androidx.appcompat.widget.c1 r1 = d(r10, r11, r1)
            r7.f1589c = r1
        L_0x0054:
            int r1 = d.a.m.AppCompatTextHelper_android_drawableRight
            boolean r2 = r13.C(r1)
            if (r2 == 0) goto L_0x0066
            int r1 = r13.u(r1, r12)
            androidx.appcompat.widget.c1 r1 = d(r10, r11, r1)
            r7.f1590d = r1
        L_0x0066:
            int r1 = d.a.m.AppCompatTextHelper_android_drawableBottom
            boolean r2 = r13.C(r1)
            if (r2 == 0) goto L_0x0078
            int r1 = r13.u(r1, r12)
            androidx.appcompat.widget.c1 r1 = d(r10, r11, r1)
            r7.f1591e = r1
        L_0x0078:
            int r1 = android.os.Build.VERSION.SDK_INT
            int r2 = d.a.m.AppCompatTextHelper_android_drawableStart
            boolean r3 = r13.C(r2)
            if (r3 == 0) goto L_0x008c
            int r2 = r13.u(r2, r12)
            androidx.appcompat.widget.c1 r2 = d(r10, r11, r2)
            r7.f1592f = r2
        L_0x008c:
            int r2 = d.a.m.AppCompatTextHelper_android_drawableEnd
            boolean r3 = r13.C(r2)
            if (r3 == 0) goto L_0x009e
            int r2 = r13.u(r2, r12)
            androidx.appcompat.widget.c1 r2 = d(r10, r11, r2)
            r7.f1593g = r2
        L_0x009e:
            r13.I()
            android.widget.TextView r2 = r7.f1587a
            android.text.method.TransformationMethod r2 = r2.getTransformationMethod()
            boolean r2 = r2 instanceof android.text.method.PasswordTransformationMethod
            r3 = 26
            if (r0 == r14) goto L_0x00ea
            int[] r5 = d.a.m.TextAppearance
            androidx.appcompat.widget.e1 r0 = androidx.appcompat.widget.e1.E(r10, r0, r5)
            if (r2 != 0) goto L_0x00c3
            int r5 = d.a.m.TextAppearance_textAllCaps
            boolean r6 = r0.C(r5)
            if (r6 == 0) goto L_0x00c3
            boolean r5 = r0.a(r5, r12)
            r6 = 1
            goto L_0x00c5
        L_0x00c3:
            r5 = r12
            r6 = r5
        L_0x00c5:
            r7.C(r10, r0)
            int r15 = d.a.m.TextAppearance_textLocale
            boolean r16 = r0.C(r15)
            if (r16 == 0) goto L_0x00d5
            java.lang.String r15 = r0.w(r15)
            goto L_0x00d6
        L_0x00d5:
            r15 = 0
        L_0x00d6:
            if (r1 < r3) goto L_0x00e5
            int r4 = d.a.m.TextAppearance_fontVariationSettings
            boolean r17 = r0.C(r4)
            if (r17 == 0) goto L_0x00e5
            java.lang.String r4 = r0.w(r4)
            goto L_0x00e6
        L_0x00e5:
            r4 = 0
        L_0x00e6:
            r0.I()
            goto L_0x00ee
        L_0x00ea:
            r5 = r12
            r6 = r5
            r4 = 0
            r15 = 0
        L_0x00ee:
            int[] r0 = d.a.m.TextAppearance
            androidx.appcompat.widget.e1 r0 = androidx.appcompat.widget.e1.G(r10, r8, r0, r9, r12)
            if (r2 != 0) goto L_0x0105
            int r13 = d.a.m.TextAppearance_textAllCaps
            boolean r18 = r0.C(r13)
            if (r18 == 0) goto L_0x0105
            boolean r5 = r0.a(r13, r12)
            r16 = 1
            goto L_0x0107
        L_0x0105:
            r16 = r6
        L_0x0107:
            int r6 = d.a.m.TextAppearance_textLocale
            boolean r13 = r0.C(r6)
            if (r13 == 0) goto L_0x0113
            java.lang.String r15 = r0.w(r6)
        L_0x0113:
            if (r1 < r3) goto L_0x0121
            int r3 = d.a.m.TextAppearance_fontVariationSettings
            boolean r6 = r0.C(r3)
            if (r6 == 0) goto L_0x0121
            java.lang.String r4 = r0.w(r3)
        L_0x0121:
            r3 = 28
            if (r1 < r3) goto L_0x0139
            int r1 = d.a.m.TextAppearance_android_textSize
            boolean r3 = r0.C(r1)
            if (r3 == 0) goto L_0x0139
            int r1 = r0.g(r1, r14)
            if (r1 != 0) goto L_0x0139
            android.widget.TextView r1 = r7.f1587a
            r3 = 0
            r1.setTextSize(r12, r3)
        L_0x0139:
            r7.C(r10, r0)
            r0.I()
            if (r2 != 0) goto L_0x0146
            if (r16 == 0) goto L_0x0146
            r7.s(r5)
        L_0x0146:
            android.graphics.Typeface r0 = r7.f1598l
            if (r0 == 0) goto L_0x015b
            int r1 = r7.f1597k
            if (r1 != r14) goto L_0x0156
            android.widget.TextView r1 = r7.f1587a
            int r2 = r7.f1596j
            r1.setTypeface(r0, r2)
            goto L_0x015b
        L_0x0156:
            android.widget.TextView r1 = r7.f1587a
            r1.setTypeface(r0)
        L_0x015b:
            if (r4 == 0) goto L_0x0162
            android.widget.TextView r0 = r7.f1587a
            androidx.appcompat.widget.r.f.d(r0, r4)
        L_0x0162:
            if (r15 == 0) goto L_0x016d
            android.widget.TextView r0 = r7.f1587a
            android.os.LocaleList r1 = androidx.appcompat.widget.r.e.a(r15)
            androidx.appcompat.widget.r.e.b(r0, r1)
        L_0x016d:
            androidx.appcompat.widget.x r0 = r7.f1595i
            r0.r(r8, r9)
            boolean r0 = androidx.appcompat.widget.p1.f1570c
            if (r0 == 0) goto L_0x01b1
            androidx.appcompat.widget.x r0 = r7.f1595i
            int r0 = r0.l()
            if (r0 == 0) goto L_0x01b1
            androidx.appcompat.widget.x r0 = r7.f1595i
            int[] r0 = r0.k()
            int r1 = r0.length
            if (r1 <= 0) goto L_0x01b1
            android.widget.TextView r1 = r7.f1587a
            int r1 = androidx.appcompat.widget.r.f.a(r1)
            float r1 = (float) r1
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 == 0) goto L_0x01ac
            android.widget.TextView r0 = r7.f1587a
            androidx.appcompat.widget.x r1 = r7.f1595i
            int r1 = r1.i()
            androidx.appcompat.widget.x r2 = r7.f1595i
            int r2 = r2.h()
            androidx.appcompat.widget.x r3 = r7.f1595i
            int r3 = r3.j()
            androidx.appcompat.widget.r.f.b(r0, r1, r2, r3, r12)
            goto L_0x01b1
        L_0x01ac:
            android.widget.TextView r1 = r7.f1587a
            androidx.appcompat.widget.r.f.c(r1, r0, r12)
        L_0x01b1:
            int[] r0 = d.a.m.AppCompatTextView
            androidx.appcompat.widget.e1 r8 = androidx.appcompat.widget.e1.F(r10, r8, r0)
            int r0 = d.a.m.AppCompatTextView_drawableLeftCompat
            int r0 = r8.u(r0, r14)
            if (r0 == r14) goto L_0x01c5
            android.graphics.drawable.Drawable r0 = r11.c(r10, r0)
            r1 = r0
            goto L_0x01c6
        L_0x01c5:
            r1 = 0
        L_0x01c6:
            int r0 = d.a.m.AppCompatTextView_drawableTopCompat
            int r0 = r8.u(r0, r14)
            if (r0 == r14) goto L_0x01d4
            android.graphics.drawable.Drawable r0 = r11.c(r10, r0)
            r2 = r0
            goto L_0x01d5
        L_0x01d4:
            r2 = 0
        L_0x01d5:
            int r0 = d.a.m.AppCompatTextView_drawableRightCompat
            int r0 = r8.u(r0, r14)
            if (r0 == r14) goto L_0x01e3
            android.graphics.drawable.Drawable r0 = r11.c(r10, r0)
            r3 = r0
            goto L_0x01e4
        L_0x01e3:
            r3 = 0
        L_0x01e4:
            int r0 = d.a.m.AppCompatTextView_drawableBottomCompat
            int r0 = r8.u(r0, r14)
            if (r0 == r14) goto L_0x01f2
            android.graphics.drawable.Drawable r0 = r11.c(r10, r0)
            r4 = r0
            goto L_0x01f3
        L_0x01f2:
            r4 = 0
        L_0x01f3:
            int r0 = d.a.m.AppCompatTextView_drawableStartCompat
            int r0 = r8.u(r0, r14)
            if (r0 == r14) goto L_0x0201
            android.graphics.drawable.Drawable r0 = r11.c(r10, r0)
            r5 = r0
            goto L_0x0202
        L_0x0201:
            r5 = 0
        L_0x0202:
            int r0 = d.a.m.AppCompatTextView_drawableEndCompat
            int r0 = r8.u(r0, r14)
            if (r0 == r14) goto L_0x0210
            android.graphics.drawable.Drawable r0 = r11.c(r10, r0)
            r6 = r0
            goto L_0x0211
        L_0x0210:
            r6 = 0
        L_0x0211:
            r0 = r19
            r0.y(r1, r2, r3, r4, r5, r6)
            int r0 = d.a.m.AppCompatTextView_drawableTint
            boolean r1 = r8.C(r0)
            if (r1 == 0) goto L_0x0227
            android.content.res.ColorStateList r0 = r8.d(r0)
            android.widget.TextView r1 = r7.f1587a
            androidx.core.widget.TextViewCompat.u(r1, r0)
        L_0x0227:
            int r0 = d.a.m.AppCompatTextView_drawableTintMode
            boolean r1 = r8.C(r0)
            if (r1 == 0) goto L_0x023d
            int r0 = r8.o(r0, r14)
            r1 = 0
            android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.g0.e(r0, r1)
            android.widget.TextView r1 = r7.f1587a
            androidx.core.widget.TextViewCompat.v(r1, r0)
        L_0x023d:
            int r0 = d.a.m.AppCompatTextView_firstBaselineToTopHeight
            int r0 = r8.g(r0, r14)
            int r1 = d.a.m.AppCompatTextView_lastBaselineToBottomHeight
            int r1 = r8.g(r1, r14)
            int r2 = d.a.m.AppCompatTextView_lineHeight
            int r2 = r8.g(r2, r14)
            r8.I()
            if (r0 == r14) goto L_0x0259
            android.widget.TextView r3 = r7.f1587a
            androidx.core.widget.TextViewCompat.A(r3, r0)
        L_0x0259:
            if (r1 == r14) goto L_0x0260
            android.widget.TextView r0 = r7.f1587a
            androidx.core.widget.TextViewCompat.B(r0, r1)
        L_0x0260:
            if (r2 == r14) goto L_0x0267
            android.widget.TextView r0 = r7.f1587a
            androidx.core.widget.TextViewCompat.C(r0, r2)
        L_0x0267:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.r.m(android.util.AttributeSet, int):void");
    }

    /* access modifiers changed from: package-private */
    public void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f1599m) {
            this.f1598l = typeface;
            TextView textView = weakReference.get();
            if (textView == null) {
                return;
            }
            if (ViewCompat.O0(textView)) {
                textView.post(new b(textView, typeface, this.f1596j));
            } else {
                textView.setTypeface(typeface, this.f1596j);
            }
        }
    }

    /* access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void o(boolean z10, int i10, int i11, int i12, int i13) {
        if (!p1.f1570c) {
            c();
        }
    }

    /* access modifiers changed from: package-private */
    public void p() {
        b();
    }

    /* access modifiers changed from: package-private */
    public void q(Context context, int i10) {
        String w10;
        e1 E = e1.E(context, i10, a.m.TextAppearance);
        int i11 = a.m.TextAppearance_textAllCaps;
        if (E.C(i11)) {
            s(E.a(i11, false));
        }
        int i12 = Build.VERSION.SDK_INT;
        int i13 = a.m.TextAppearance_android_textSize;
        if (E.C(i13) && E.g(i13, -1) == 0) {
            this.f1587a.setTextSize(0, 0.0f);
        }
        C(context, E);
        if (i12 >= 26) {
            int i14 = a.m.TextAppearance_fontVariationSettings;
            if (E.C(i14) && (w10 = E.w(i14)) != null) {
                f.d(this.f1587a, w10);
            }
        }
        E.I();
        Typeface typeface = this.f1598l;
        if (typeface != null) {
            this.f1587a.setTypeface(typeface, this.f1596j);
        }
    }

    /* access modifiers changed from: package-private */
    public void r(@NonNull TextView textView, @Nullable InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT < 30 && inputConnection != null) {
            androidx.core.view.inputmethod.g.j(editorInfo, textView.getText());
        }
    }

    /* access modifiers changed from: package-private */
    public void s(boolean z10) {
        this.f1587a.setAllCaps(z10);
    }

    /* access modifiers changed from: package-private */
    public void t(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        this.f1595i.s(i10, i11, i12, i13);
    }

    /* access modifiers changed from: package-private */
    public void u(@NonNull int[] iArr, int i10) throws IllegalArgumentException {
        this.f1595i.t(iArr, i10);
    }

    /* access modifiers changed from: package-private */
    public void v(int i10) {
        this.f1595i.u(i10);
    }

    /* access modifiers changed from: package-private */
    public void w(@Nullable ColorStateList colorStateList) {
        if (this.f1594h == null) {
            this.f1594h = new c1();
        }
        c1 c1Var = this.f1594h;
        c1Var.f1412a = colorStateList;
        c1Var.f1415d = colorStateList != null;
        z();
    }

    /* access modifiers changed from: package-private */
    public void x(@Nullable PorterDuff.Mode mode) {
        if (this.f1594h == null) {
            this.f1594h = new c1();
        }
        c1 c1Var = this.f1594h;
        c1Var.f1413b = mode;
        c1Var.f1414c = mode != null;
        z();
    }
}

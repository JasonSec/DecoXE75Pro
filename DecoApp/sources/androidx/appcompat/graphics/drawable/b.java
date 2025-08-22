package androidx.appcompat.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

public class b extends Drawable implements Drawable.Callback {

    /* renamed from: m  reason: collision with root package name */
    private static final boolean f544m = false;

    /* renamed from: n  reason: collision with root package name */
    private static final String f545n = "DrawableContainerCompat";

    /* renamed from: o  reason: collision with root package name */
    private static final boolean f546o = true;

    /* renamed from: a  reason: collision with root package name */
    private d f547a;

    /* renamed from: b  reason: collision with root package name */
    private Rect f548b;

    /* renamed from: c  reason: collision with root package name */
    private Drawable f549c;

    /* renamed from: d  reason: collision with root package name */
    private Drawable f550d;

    /* renamed from: e  reason: collision with root package name */
    private int f551e = 255;

    /* renamed from: f  reason: collision with root package name */
    private boolean f552f;

    /* renamed from: g  reason: collision with root package name */
    private int f553g = -1;

    /* renamed from: h  reason: collision with root package name */
    private boolean f554h;

    /* renamed from: i  reason: collision with root package name */
    private Runnable f555i;

    /* renamed from: j  reason: collision with root package name */
    private long f556j;

    /* renamed from: k  reason: collision with root package name */
    private long f557k;

    /* renamed from: l  reason: collision with root package name */
    private c f558l;

    class a implements Runnable {
        a() {
        }

        public void run() {
            b.this.a(true);
            b.this.invalidateSelf();
        }
    }

    @RequiresApi(21)
    /* renamed from: androidx.appcompat.graphics.drawable.b$b  reason: collision with other inner class name */
    private static class C0012b {
        private C0012b() {
        }

        public static boolean a(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        public static void b(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        public static Resources c(Resources.Theme theme) {
            return theme.getResources();
        }
    }

    static class c implements Drawable.Callback {

        /* renamed from: a  reason: collision with root package name */
        private Drawable.Callback f560a;

        c() {
        }

        public Drawable.Callback a() {
            Drawable.Callback callback = this.f560a;
            this.f560a = null;
            return callback;
        }

        public c b(Drawable.Callback callback) {
            this.f560a = callback;
            return this;
        }

        public void invalidateDrawable(@NonNull Drawable drawable) {
        }

        public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
            Drawable.Callback callback = this.f560a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j10);
            }
        }

        public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
            Drawable.Callback callback = this.f560a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    static abstract class d extends Drawable.ConstantState {
        int A = 0;
        int B = 0;
        boolean C;
        ColorFilter D;
        boolean E;
        ColorStateList F;
        PorterDuff.Mode G;
        boolean H;
        boolean I;

        /* renamed from: a  reason: collision with root package name */
        final b f561a;

        /* renamed from: b  reason: collision with root package name */
        Resources f562b;

        /* renamed from: c  reason: collision with root package name */
        int f563c;

        /* renamed from: d  reason: collision with root package name */
        int f564d;

        /* renamed from: e  reason: collision with root package name */
        int f565e;

        /* renamed from: f  reason: collision with root package name */
        SparseArray<Drawable.ConstantState> f566f;

        /* renamed from: g  reason: collision with root package name */
        Drawable[] f567g;

        /* renamed from: h  reason: collision with root package name */
        int f568h;

        /* renamed from: i  reason: collision with root package name */
        boolean f569i = false;

        /* renamed from: j  reason: collision with root package name */
        boolean f570j;

        /* renamed from: k  reason: collision with root package name */
        Rect f571k;

        /* renamed from: l  reason: collision with root package name */
        boolean f572l = false;

        /* renamed from: m  reason: collision with root package name */
        boolean f573m;

        /* renamed from: n  reason: collision with root package name */
        int f574n;

        /* renamed from: o  reason: collision with root package name */
        int f575o;

        /* renamed from: p  reason: collision with root package name */
        int f576p;

        /* renamed from: q  reason: collision with root package name */
        int f577q;

        /* renamed from: r  reason: collision with root package name */
        boolean f578r;

        /* renamed from: s  reason: collision with root package name */
        int f579s;

        /* renamed from: t  reason: collision with root package name */
        boolean f580t;

        /* renamed from: u  reason: collision with root package name */
        boolean f581u;

        /* renamed from: v  reason: collision with root package name */
        boolean f582v;

        /* renamed from: w  reason: collision with root package name */
        boolean f583w;

        /* renamed from: x  reason: collision with root package name */
        boolean f584x = true;

        /* renamed from: y  reason: collision with root package name */
        boolean f585y;

        /* renamed from: z  reason: collision with root package name */
        int f586z;

        d(d dVar, b bVar, Resources resources) {
            this.f561a = bVar;
            Rect rect = null;
            this.f562b = resources != null ? resources : dVar != null ? dVar.f562b : null;
            int g10 = b.g(resources, dVar != null ? dVar.f563c : 0);
            this.f563c = g10;
            if (dVar != null) {
                this.f564d = dVar.f564d;
                this.f565e = dVar.f565e;
                this.f582v = true;
                this.f583w = true;
                this.f569i = dVar.f569i;
                this.f572l = dVar.f572l;
                this.f584x = dVar.f584x;
                this.f585y = dVar.f585y;
                this.f586z = dVar.f586z;
                this.A = dVar.A;
                this.B = dVar.B;
                this.C = dVar.C;
                this.D = dVar.D;
                this.E = dVar.E;
                this.F = dVar.F;
                this.G = dVar.G;
                this.H = dVar.H;
                this.I = dVar.I;
                if (dVar.f563c == g10) {
                    if (dVar.f570j) {
                        this.f571k = dVar.f571k != null ? new Rect(dVar.f571k) : rect;
                        this.f570j = true;
                    }
                    if (dVar.f573m) {
                        this.f574n = dVar.f574n;
                        this.f575o = dVar.f575o;
                        this.f576p = dVar.f576p;
                        this.f577q = dVar.f577q;
                        this.f573m = true;
                    }
                }
                if (dVar.f578r) {
                    this.f579s = dVar.f579s;
                    this.f578r = true;
                }
                if (dVar.f580t) {
                    this.f581u = dVar.f581u;
                    this.f580t = true;
                }
                Drawable[] drawableArr = dVar.f567g;
                this.f567g = new Drawable[drawableArr.length];
                this.f568h = dVar.f568h;
                SparseArray<Drawable.ConstantState> sparseArray = dVar.f566f;
                this.f566f = sparseArray != null ? sparseArray.clone() : new SparseArray<>(this.f568h);
                int i10 = this.f568h;
                for (int i11 = 0; i11 < i10; i11++) {
                    Drawable drawable = drawableArr[i11];
                    if (drawable != null) {
                        Drawable.ConstantState constantState = drawable.getConstantState();
                        if (constantState != null) {
                            this.f566f.put(i11, constantState);
                        } else {
                            this.f567g[i11] = drawableArr[i11];
                        }
                    }
                }
                return;
            }
            this.f567g = new Drawable[10];
            this.f568h = 0;
        }

        private void f() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f566f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f567g[this.f566f.keyAt(i10)] = w(this.f566f.valueAt(i10).newDrawable(this.f562b));
                }
                this.f566f = null;
            }
        }

        private Drawable w(Drawable drawable) {
            androidx.core.graphics.drawable.d.m(drawable, this.f586z);
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f561a);
            return mutate;
        }

        /* access modifiers changed from: package-private */
        public final boolean A(int i10, int i11) {
            int i12 = this.f568h;
            Drawable[] drawableArr = this.f567g;
            boolean z10 = false;
            for (int i13 = 0; i13 < i12; i13++) {
                Drawable drawable = drawableArr[i13];
                if (drawable != null) {
                    boolean m10 = androidx.core.graphics.drawable.d.m(drawable, i10);
                    if (i13 == i11) {
                        z10 = m10;
                    }
                }
            }
            this.f586z = i10;
            return z10;
        }

        public final void B(boolean z10) {
            this.f569i = z10;
        }

        /* access modifiers changed from: package-private */
        public final void C(Resources resources) {
            if (resources != null) {
                this.f562b = resources;
                int g10 = b.g(resources, this.f563c);
                int i10 = this.f563c;
                this.f563c = g10;
                if (i10 != g10) {
                    this.f573m = false;
                    this.f570j = false;
                }
            }
        }

        public final int a(Drawable drawable) {
            int i10 = this.f568h;
            if (i10 >= this.f567g.length) {
                r(i10, i10 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f561a);
            this.f567g[i10] = drawable;
            this.f568h++;
            this.f565e = drawable.getChangingConfigurations() | this.f565e;
            s();
            this.f571k = null;
            this.f570j = false;
            this.f573m = false;
            this.f582v = false;
            return i10;
        }

        /* access modifiers changed from: package-private */
        @RequiresApi(21)
        public final void b(Resources.Theme theme) {
            if (theme != null) {
                f();
                int i10 = this.f568h;
                Drawable[] drawableArr = this.f567g;
                for (int i11 = 0; i11 < i10; i11++) {
                    Drawable drawable = drawableArr[i11];
                    if (drawable != null && androidx.core.graphics.drawable.d.b(drawable)) {
                        androidx.core.graphics.drawable.d.a(drawableArr[i11], theme);
                        this.f565e |= drawableArr[i11].getChangingConfigurations();
                    }
                }
                C(C0012b.c(theme));
            }
        }

        public boolean c() {
            if (this.f582v) {
                return this.f583w;
            }
            f();
            this.f582v = true;
            int i10 = this.f568h;
            Drawable[] drawableArr = this.f567g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (drawableArr[i11].getConstantState() == null) {
                    this.f583w = false;
                    return false;
                }
            }
            this.f583w = true;
            return true;
        }

        @RequiresApi(21)
        public boolean canApplyTheme() {
            int i10 = this.f568h;
            Drawable[] drawableArr = this.f567g;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f566f.get(i11);
                    if (constantState != null && C0012b.a(constantState)) {
                        return true;
                    }
                } else if (androidx.core.graphics.drawable.d.b(drawable)) {
                    return true;
                }
            }
            return false;
        }

        /* access modifiers changed from: package-private */
        public final void d() {
            this.f585y = false;
        }

        /* access modifiers changed from: protected */
        public void e() {
            this.f573m = true;
            f();
            int i10 = this.f568h;
            Drawable[] drawableArr = this.f567g;
            this.f575o = -1;
            this.f574n = -1;
            this.f577q = 0;
            this.f576p = 0;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f574n) {
                    this.f574n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f575o) {
                    this.f575o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f576p) {
                    this.f576p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f577q) {
                    this.f577q = minimumHeight;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public final int g() {
            return this.f567g.length;
        }

        public int getChangingConfigurations() {
            return this.f564d | this.f565e;
        }

        public final Drawable h(int i10) {
            int indexOfKey;
            Drawable drawable = this.f567g[i10];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f566f;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i10)) < 0) {
                return null;
            }
            Drawable w10 = w(this.f566f.valueAt(indexOfKey).newDrawable(this.f562b));
            this.f567g[i10] = w10;
            this.f566f.removeAt(indexOfKey);
            if (this.f566f.size() == 0) {
                this.f566f = null;
            }
            return w10;
        }

        public final int i() {
            return this.f568h;
        }

        public final int j() {
            if (!this.f573m) {
                e();
            }
            return this.f575o;
        }

        public final int k() {
            if (!this.f573m) {
                e();
            }
            return this.f577q;
        }

        public final int l() {
            if (!this.f573m) {
                e();
            }
            return this.f576p;
        }

        public final Rect m() {
            Rect rect = null;
            if (this.f569i) {
                return null;
            }
            Rect rect2 = this.f571k;
            if (rect2 != null || this.f570j) {
                return rect2;
            }
            f();
            Rect rect3 = new Rect();
            int i10 = this.f568h;
            Drawable[] drawableArr = this.f567g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (drawableArr[i11].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i12 = rect3.left;
                    if (i12 > rect.left) {
                        rect.left = i12;
                    }
                    int i13 = rect3.top;
                    if (i13 > rect.top) {
                        rect.top = i13;
                    }
                    int i14 = rect3.right;
                    if (i14 > rect.right) {
                        rect.right = i14;
                    }
                    int i15 = rect3.bottom;
                    if (i15 > rect.bottom) {
                        rect.bottom = i15;
                    }
                }
            }
            this.f570j = true;
            this.f571k = rect;
            return rect;
        }

        public final int n() {
            if (!this.f573m) {
                e();
            }
            return this.f574n;
        }

        public final int o() {
            return this.A;
        }

        public final int p() {
            return this.B;
        }

        public final int q() {
            if (this.f578r) {
                return this.f579s;
            }
            f();
            int i10 = this.f568h;
            Drawable[] drawableArr = this.f567g;
            int opacity = i10 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i11 = 1; i11 < i10; i11++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i11].getOpacity());
            }
            this.f579s = opacity;
            this.f578r = true;
            return opacity;
        }

        public void r(int i10, int i11) {
            Drawable[] drawableArr = new Drawable[i11];
            Drawable[] drawableArr2 = this.f567g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i10);
            }
            this.f567g = drawableArr;
        }

        /* access modifiers changed from: package-private */
        public void s() {
            this.f578r = false;
            this.f580t = false;
        }

        public final boolean t() {
            return this.f572l;
        }

        public final boolean u() {
            if (this.f580t) {
                return this.f581u;
            }
            f();
            int i10 = this.f568h;
            Drawable[] drawableArr = this.f567g;
            boolean z10 = false;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    break;
                } else if (drawableArr[i11].isStateful()) {
                    z10 = true;
                    break;
                } else {
                    i11++;
                }
            }
            this.f581u = z10;
            this.f580t = true;
            return z10;
        }

        /* access modifiers changed from: package-private */
        public void v() {
            int i10 = this.f568h;
            Drawable[] drawableArr = this.f567g;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable != null) {
                    drawable.mutate();
                }
            }
            this.f585y = true;
        }

        public final void x(boolean z10) {
            this.f572l = z10;
        }

        public final void y(int i10) {
            this.A = i10;
        }

        public final void z(int i10) {
            this.B = i10;
        }
    }

    private void e(Drawable drawable) {
        if (this.f558l == null) {
            this.f558l = new c();
        }
        drawable.setCallback(this.f558l.b(drawable.getCallback()));
        try {
            if (this.f547a.A <= 0 && this.f552f) {
                drawable.setAlpha(this.f551e);
            }
            d dVar = this.f547a;
            if (dVar.E) {
                drawable.setColorFilter(dVar.D);
            } else {
                if (dVar.H) {
                    androidx.core.graphics.drawable.d.o(drawable, dVar.F);
                }
                d dVar2 = this.f547a;
                if (dVar2.I) {
                    androidx.core.graphics.drawable.d.p(drawable, dVar2.G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f547a.f584x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            androidx.core.graphics.drawable.d.m(drawable, androidx.core.graphics.drawable.d.f(this));
            androidx.core.graphics.drawable.d.j(drawable, this.f547a.C);
            Rect rect = this.f548b;
            if (rect != null) {
                androidx.core.graphics.drawable.d.l(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f558l.a());
        }
    }

    private boolean f() {
        return isAutoMirrored() && androidx.core.graphics.drawable.d.f(this) == 1;
    }

    static int g(@Nullable Resources resources, int i10) {
        if (resources != null) {
            i10 = resources.getDisplayMetrics().densityDpi;
        }
        if (i10 == 0) {
            return 160;
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0062 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f552f = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f549c
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r8 = 0
            if (r3 == 0) goto L_0x0034
            long r9 = r13.f556j
            int r11 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r11 == 0) goto L_0x0036
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L_0x0020
            int r9 = r13.f551e
            r3.setAlpha(r9)
            goto L_0x0034
        L_0x0020:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r9 = (int) r9
            androidx.appcompat.graphics.drawable.b$d r10 = r13.f547a
            int r10 = r10.A
            int r9 = r9 / r10
            int r9 = 255 - r9
            int r10 = r13.f551e
            int r9 = r9 * r10
            int r9 = r9 / 255
            r3.setAlpha(r9)
            r3 = r0
            goto L_0x0037
        L_0x0034:
            r13.f556j = r6
        L_0x0036:
            r3 = r8
        L_0x0037:
            android.graphics.drawable.Drawable r9 = r13.f550d
            if (r9 == 0) goto L_0x005d
            long r10 = r13.f557k
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 == 0) goto L_0x005f
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L_0x004c
            r9.setVisible(r8, r8)
            r0 = 0
            r13.f550d = r0
            goto L_0x005d
        L_0x004c:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            androidx.appcompat.graphics.drawable.b$d r4 = r13.f547a
            int r4 = r4.B
            int r3 = r3 / r4
            int r4 = r13.f551e
            int r3 = r3 * r4
            int r3 = r3 / 255
            r9.setAlpha(r3)
            goto L_0x0060
        L_0x005d:
            r13.f557k = r6
        L_0x005f:
            r0 = r3
        L_0x0060:
            if (r14 == 0) goto L_0x006c
            if (r0 == 0) goto L_0x006c
            java.lang.Runnable r14 = r13.f555i
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L_0x006c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.graphics.drawable.b.a(boolean):void");
    }

    @RequiresApi(21)
    public void applyTheme(@NonNull Resources.Theme theme) {
        this.f547a.b(theme);
    }

    /* access modifiers changed from: package-private */
    public void b() {
        this.f547a.d();
        this.f554h = false;
    }

    /* access modifiers changed from: package-private */
    public d c() {
        return this.f547a;
    }

    @RequiresApi(21)
    public boolean canApplyTheme() {
        return this.f547a.canApplyTheme();
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return this.f553g;
    }

    public void draw(@NonNull Canvas canvas) {
        Drawable drawable = this.f549c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f550d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    public int getAlpha() {
        return this.f551e;
    }

    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f547a.getChangingConfigurations();
    }

    public final Drawable.ConstantState getConstantState() {
        if (!this.f547a.c()) {
            return null;
        }
        this.f547a.f564d = getChangingConfigurations();
        return this.f547a;
    }

    @NonNull
    public Drawable getCurrent() {
        return this.f549c;
    }

    public void getHotspotBounds(@NonNull Rect rect) {
        Rect rect2 = this.f548b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    public int getIntrinsicHeight() {
        if (this.f547a.t()) {
            return this.f547a.j();
        }
        Drawable drawable = this.f549c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    public int getIntrinsicWidth() {
        if (this.f547a.t()) {
            return this.f547a.n();
        }
        Drawable drawable = this.f549c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    public int getMinimumHeight() {
        if (this.f547a.t()) {
            return this.f547a.k();
        }
        Drawable drawable = this.f549c;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    public int getMinimumWidth() {
        if (this.f547a.t()) {
            return this.f547a.l();
        }
        Drawable drawable = this.f549c;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    public int getOpacity() {
        Drawable drawable = this.f549c;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f547a.q();
    }

    @RequiresApi(21)
    public void getOutline(@NonNull Outline outline) {
        Drawable drawable = this.f549c;
        if (drawable != null) {
            C0012b.b(drawable, outline);
        }
    }

    public boolean getPadding(@NonNull Rect rect) {
        boolean z10;
        Rect m10 = this.f547a.m();
        if (m10 != null) {
            rect.set(m10);
            z10 = (m10.right | ((m10.left | m10.top) | m10.bottom)) != 0;
        } else {
            Drawable drawable = this.f549c;
            z10 = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (f()) {
            int i10 = rect.left;
            rect.left = rect.right;
            rect.right = i10;
        }
        return z10;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0073  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean h(int r10) {
        /*
            r9 = this;
            int r0 = r9.f553g
            r1 = 0
            if (r10 != r0) goto L_0x0006
            return r1
        L_0x0006:
            long r2 = android.os.SystemClock.uptimeMillis()
            androidx.appcompat.graphics.drawable.b$d r0 = r9.f547a
            int r0 = r0.B
            r4 = 0
            r5 = 0
            if (r0 <= 0) goto L_0x002e
            android.graphics.drawable.Drawable r0 = r9.f550d
            if (r0 == 0) goto L_0x001a
            r0.setVisible(r1, r1)
        L_0x001a:
            android.graphics.drawable.Drawable r0 = r9.f549c
            if (r0 == 0) goto L_0x0029
            r9.f550d = r0
            androidx.appcompat.graphics.drawable.b$d r0 = r9.f547a
            int r0 = r0.B
            long r0 = (long) r0
            long r0 = r0 + r2
            r9.f557k = r0
            goto L_0x0035
        L_0x0029:
            r9.f550d = r4
            r9.f557k = r5
            goto L_0x0035
        L_0x002e:
            android.graphics.drawable.Drawable r0 = r9.f549c
            if (r0 == 0) goto L_0x0035
            r0.setVisible(r1, r1)
        L_0x0035:
            if (r10 < 0) goto L_0x0055
            androidx.appcompat.graphics.drawable.b$d r0 = r9.f547a
            int r1 = r0.f568h
            if (r10 >= r1) goto L_0x0055
            android.graphics.drawable.Drawable r0 = r0.h(r10)
            r9.f549c = r0
            r9.f553g = r10
            if (r0 == 0) goto L_0x005a
            androidx.appcompat.graphics.drawable.b$d r10 = r9.f547a
            int r10 = r10.A
            if (r10 <= 0) goto L_0x0051
            long r7 = (long) r10
            long r2 = r2 + r7
            r9.f556j = r2
        L_0x0051:
            r9.e(r0)
            goto L_0x005a
        L_0x0055:
            r9.f549c = r4
            r10 = -1
            r9.f553g = r10
        L_0x005a:
            long r0 = r9.f556j
            int r10 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            r0 = 1
            if (r10 != 0) goto L_0x0067
            long r1 = r9.f557k
            int r10 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r10 == 0) goto L_0x0079
        L_0x0067:
            java.lang.Runnable r10 = r9.f555i
            if (r10 != 0) goto L_0x0073
            androidx.appcompat.graphics.drawable.b$a r10 = new androidx.appcompat.graphics.drawable.b$a
            r10.<init>()
            r9.f555i = r10
            goto L_0x0076
        L_0x0073:
            r9.unscheduleSelf(r10)
        L_0x0076:
            r9.a(r0)
        L_0x0079:
            r9.invalidateSelf()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.graphics.drawable.b.h(int):boolean");
    }

    /* access modifiers changed from: package-private */
    public void i(d dVar) {
        this.f547a = dVar;
        int i10 = this.f553g;
        if (i10 >= 0) {
            Drawable h10 = dVar.h(i10);
            this.f549c = h10;
            if (h10 != null) {
                e(h10);
            }
        }
        this.f550d = null;
    }

    public void invalidateDrawable(@NonNull Drawable drawable) {
        d dVar = this.f547a;
        if (dVar != null) {
            dVar.s();
        }
        if (drawable == this.f549c && getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    public boolean isAutoMirrored() {
        return this.f547a.C;
    }

    public boolean isStateful() {
        return this.f547a.u();
    }

    /* access modifiers changed from: package-private */
    public void j(int i10) {
        h(i10);
    }

    public void jumpToCurrentState() {
        boolean z10;
        Drawable drawable = this.f550d;
        boolean z11 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f550d = null;
            z10 = true;
        } else {
            z10 = false;
        }
        Drawable drawable2 = this.f549c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f552f) {
                this.f549c.setAlpha(this.f551e);
            }
        }
        if (this.f557k != 0) {
            this.f557k = 0;
            z10 = true;
        }
        if (this.f556j != 0) {
            this.f556j = 0;
        } else {
            z11 = z10;
        }
        if (z11) {
            invalidateSelf();
        }
    }

    public void k(int i10) {
        this.f547a.A = i10;
    }

    public void l(int i10) {
        this.f547a.B = i10;
    }

    /* access modifiers changed from: package-private */
    public final void m(Resources resources) {
        this.f547a.C(resources);
    }

    public Drawable mutate() {
        if (!this.f554h && super.mutate() == this) {
            d c10 = c();
            c10.v();
            i(c10);
            this.f554h = true;
        }
        return this;
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f550d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f549c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    public boolean onLayoutDirectionChanged(int i10) {
        return this.f547a.A(i10, d());
    }

    /* access modifiers changed from: protected */
    public boolean onLevelChange(int i10) {
        Drawable drawable = this.f550d;
        if (drawable != null) {
            return drawable.setLevel(i10);
        }
        Drawable drawable2 = this.f549c;
        if (drawable2 != null) {
            return drawable2.setLevel(i10);
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean onStateChange(@NonNull int[] iArr) {
        Drawable drawable = this.f550d;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f549c;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        if (drawable == this.f549c && getCallback() != null) {
            getCallback().scheduleDrawable(this, runnable, j10);
        }
    }

    public void setAlpha(int i10) {
        if (!this.f552f || this.f551e != i10) {
            this.f552f = true;
            this.f551e = i10;
            Drawable drawable = this.f549c;
            if (drawable == null) {
                return;
            }
            if (this.f556j == 0) {
                drawable.setAlpha(i10);
            } else {
                a(false);
            }
        }
    }

    public void setAutoMirrored(boolean z10) {
        d dVar = this.f547a;
        if (dVar.C != z10) {
            dVar.C = z10;
            Drawable drawable = this.f549c;
            if (drawable != null) {
                androidx.core.graphics.drawable.d.j(drawable, z10);
            }
        }
    }

    public void setColorFilter(ColorFilter colorFilter) {
        d dVar = this.f547a;
        dVar.E = true;
        if (dVar.D != colorFilter) {
            dVar.D = colorFilter;
            Drawable drawable = this.f549c;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    public void setDither(boolean z10) {
        d dVar = this.f547a;
        if (dVar.f584x != z10) {
            dVar.f584x = z10;
            Drawable drawable = this.f549c;
            if (drawable != null) {
                drawable.setDither(z10);
            }
        }
    }

    public void setHotspot(float f10, float f11) {
        Drawable drawable = this.f549c;
        if (drawable != null) {
            androidx.core.graphics.drawable.d.k(drawable, f10, f11);
        }
    }

    public void setHotspotBounds(int i10, int i11, int i12, int i13) {
        Rect rect = this.f548b;
        if (rect == null) {
            this.f548b = new Rect(i10, i11, i12, i13);
        } else {
            rect.set(i10, i11, i12, i13);
        }
        Drawable drawable = this.f549c;
        if (drawable != null) {
            androidx.core.graphics.drawable.d.l(drawable, i10, i11, i12, i13);
        }
    }

    public void setTint(@ColorInt int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    public void setTintList(ColorStateList colorStateList) {
        d dVar = this.f547a;
        dVar.H = true;
        if (dVar.F != colorStateList) {
            dVar.F = colorStateList;
            androidx.core.graphics.drawable.d.o(this.f549c, colorStateList);
        }
    }

    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        d dVar = this.f547a;
        dVar.I = true;
        if (dVar.G != mode) {
            dVar.G = mode;
            androidx.core.graphics.drawable.d.p(this.f549c, mode);
        }
    }

    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        Drawable drawable = this.f550d;
        if (drawable != null) {
            drawable.setVisible(z10, z11);
        }
        Drawable drawable2 = this.f549c;
        if (drawable2 != null) {
            drawable2.setVisible(z10, z11);
        }
        return visible;
    }

    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        if (drawable == this.f549c && getCallback() != null) {
            getCallback().unscheduleDrawable(this, runnable);
        }
    }
}

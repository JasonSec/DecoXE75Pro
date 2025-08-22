package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;

@VisibleForTesting
class l extends RecyclerView.l implements RecyclerView.p {
    private static final int D = 0;
    private static final int E = 1;
    private static final int F = 2;
    private static final int G = 0;
    private static final int H = 1;
    private static final int I = 2;
    private static final int J = 0;
    private static final int K = 1;
    private static final int L = 2;
    private static final int M = 3;
    private static final int N = 500;
    private static final int O = 1500;
    private static final int P = 1200;
    private static final int Q = 500;
    private static final int R = 255;
    private static final int[] S = {16842919};
    private static final int[] T = new int[0];
    int A;
    private final Runnable B;
    private final RecyclerView.q C;

    /* renamed from: a  reason: collision with root package name */
    private final int f13575a;

    /* renamed from: b  reason: collision with root package name */
    private final int f13576b;

    /* renamed from: c  reason: collision with root package name */
    final StateListDrawable f13577c;

    /* renamed from: d  reason: collision with root package name */
    final Drawable f13578d;

    /* renamed from: e  reason: collision with root package name */
    private final int f13579e;

    /* renamed from: f  reason: collision with root package name */
    private final int f13580f;

    /* renamed from: g  reason: collision with root package name */
    private final StateListDrawable f13581g;

    /* renamed from: h  reason: collision with root package name */
    private final Drawable f13582h;

    /* renamed from: i  reason: collision with root package name */
    private final int f13583i;

    /* renamed from: j  reason: collision with root package name */
    private final int f13584j;
    @VisibleForTesting

    /* renamed from: k  reason: collision with root package name */
    int f13585k;
    @VisibleForTesting

    /* renamed from: l  reason: collision with root package name */
    int f13586l;
    @VisibleForTesting

    /* renamed from: m  reason: collision with root package name */
    float f13587m;
    @VisibleForTesting

    /* renamed from: n  reason: collision with root package name */
    int f13588n;
    @VisibleForTesting

    /* renamed from: o  reason: collision with root package name */
    int f13589o;
    @VisibleForTesting

    /* renamed from: p  reason: collision with root package name */
    float f13590p;

    /* renamed from: q  reason: collision with root package name */
    private int f13591q = 0;

    /* renamed from: r  reason: collision with root package name */
    private int f13592r = 0;

    /* renamed from: s  reason: collision with root package name */
    private RecyclerView f13593s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f13594t = false;

    /* renamed from: u  reason: collision with root package name */
    private boolean f13595u = false;

    /* renamed from: v  reason: collision with root package name */
    private int f13596v = 0;

    /* renamed from: w  reason: collision with root package name */
    private int f13597w = 0;

    /* renamed from: x  reason: collision with root package name */
    private final int[] f13598x = new int[2];

    /* renamed from: y  reason: collision with root package name */
    private final int[] f13599y = new int[2];

    /* renamed from: z  reason: collision with root package name */
    final ValueAnimator f13600z;

    class a implements Runnable {
        a() {
        }

        public void run() {
            l.this.u(500);
        }
    }

    class b extends RecyclerView.q {
        b() {
        }

        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            l.this.H(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    private class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f13603a = false;

        c() {
        }

        public void onAnimationCancel(Animator animator) {
            this.f13603a = true;
        }

        public void onAnimationEnd(Animator animator) {
            if (this.f13603a) {
                this.f13603a = false;
            } else if (((Float) l.this.f13600z.getAnimatedValue()).floatValue() == 0.0f) {
                l lVar = l.this;
                lVar.A = 0;
                lVar.E(0);
            } else {
                l lVar2 = l.this;
                lVar2.A = 2;
                lVar2.B();
            }
        }
    }

    private class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            l.this.f13577c.setAlpha(floatValue);
            l.this.f13578d.setAlpha(floatValue);
            l.this.B();
        }
    }

    l(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.f13600z = ofFloat;
        this.A = 0;
        this.B = new a();
        this.C = new b();
        this.f13577c = stateListDrawable;
        this.f13578d = drawable;
        this.f13581g = stateListDrawable2;
        this.f13582h = drawable2;
        this.f13579e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f13580f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f13583i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f13584j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f13575a = i11;
        this.f13576b = i12;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new c());
        ofFloat.addUpdateListener(new d());
        j(recyclerView);
    }

    private void C(int i10) {
        k();
        this.f13593s.postDelayed(this.B, (long) i10);
    }

    private int D(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 == 0) {
            return 0;
        }
        int i14 = i10 - i12;
        int i15 = (int) (((f11 - f10) / ((float) i13)) * ((float) i14));
        int i16 = i11 + i15;
        if (i16 >= i14 || i16 < 0) {
            return 0;
        }
        return i15;
    }

    private void F() {
        this.f13593s.addItemDecoration(this);
        this.f13593s.addOnItemTouchListener(this);
        this.f13593s.addOnScrollListener(this.C);
    }

    private void I(float f10) {
        int[] r10 = r();
        float max = Math.max((float) r10[0], Math.min((float) r10[1], f10));
        if (Math.abs(((float) this.f13586l) - max) >= 2.0f) {
            int D2 = D(this.f13587m, max, r10, this.f13593s.computeVerticalScrollRange(), this.f13593s.computeVerticalScrollOffset(), this.f13592r);
            if (D2 != 0) {
                this.f13593s.scrollBy(0, D2);
            }
            this.f13587m = max;
        }
    }

    private void k() {
        this.f13593s.removeCallbacks(this.B);
    }

    private void l() {
        this.f13593s.removeItemDecoration(this);
        this.f13593s.removeOnItemTouchListener(this);
        this.f13593s.removeOnScrollListener(this.C);
        k();
    }

    private void m(Canvas canvas) {
        int i10 = this.f13592r;
        int i11 = this.f13583i;
        int i12 = i10 - i11;
        int i13 = this.f13589o;
        int i14 = this.f13588n;
        int i15 = i13 - (i14 / 2);
        this.f13581g.setBounds(0, 0, i14, i11);
        this.f13582h.setBounds(0, 0, this.f13591q, this.f13584j);
        canvas.translate(0.0f, (float) i12);
        this.f13582h.draw(canvas);
        canvas.translate((float) i15, 0.0f);
        this.f13581g.draw(canvas);
        canvas.translate((float) (-i15), (float) (-i12));
    }

    private void n(Canvas canvas) {
        int i10 = this.f13591q;
        int i11 = this.f13579e;
        int i12 = i10 - i11;
        int i13 = this.f13586l;
        int i14 = this.f13585k;
        int i15 = i13 - (i14 / 2);
        this.f13577c.setBounds(0, 0, i11, i14);
        this.f13578d.setBounds(0, 0, this.f13580f, this.f13592r);
        if (x()) {
            this.f13578d.draw(canvas);
            canvas.translate((float) this.f13579e, (float) i15);
            canvas.scale(-1.0f, 1.0f);
            this.f13577c.draw(canvas);
            canvas.scale(-1.0f, 1.0f);
            i12 = this.f13579e;
        } else {
            canvas.translate((float) i12, 0.0f);
            this.f13578d.draw(canvas);
            canvas.translate(0.0f, (float) i15);
            this.f13577c.draw(canvas);
        }
        canvas.translate((float) (-i12), (float) (-i15));
    }

    private int[] o() {
        int[] iArr = this.f13599y;
        int i10 = this.f13576b;
        iArr[0] = i10;
        iArr[1] = this.f13591q - i10;
        return iArr;
    }

    private int[] r() {
        int[] iArr = this.f13598x;
        int i10 = this.f13576b;
        iArr[0] = i10;
        iArr[1] = this.f13592r - i10;
        return iArr;
    }

    private void v(float f10) {
        int[] o10 = o();
        float max = Math.max((float) o10[0], Math.min((float) o10[1], f10));
        if (Math.abs(((float) this.f13589o) - max) >= 2.0f) {
            int D2 = D(this.f13590p, max, o10, this.f13593s.computeHorizontalScrollRange(), this.f13593s.computeHorizontalScrollOffset(), this.f13591q);
            if (D2 != 0) {
                this.f13593s.scrollBy(D2, 0);
            }
            this.f13590p = max;
        }
    }

    private boolean x() {
        return ViewCompat.Z(this.f13593s) == 1;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public boolean A() {
        return this.f13596v == 1;
    }

    /* access modifiers changed from: package-private */
    public void B() {
        this.f13593s.invalidate();
    }

    /* access modifiers changed from: package-private */
    public void E(int i10) {
        int i11;
        if (i10 == 2 && this.f13596v != 2) {
            this.f13577c.setState(S);
            k();
        }
        if (i10 == 0) {
            B();
        } else {
            G();
        }
        if (this.f13596v != 2 || i10 == 2) {
            if (i10 == 1) {
                i11 = 1500;
            }
            this.f13596v = i10;
        }
        this.f13577c.setState(T);
        i11 = 1200;
        C(i11);
        this.f13596v = i10;
    }

    public void G() {
        int i10 = this.A;
        if (i10 != 0) {
            if (i10 == 3) {
                this.f13600z.cancel();
            } else {
                return;
            }
        }
        this.A = 1;
        ValueAnimator valueAnimator = this.f13600z;
        valueAnimator.setFloatValues(new float[]{((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f});
        this.f13600z.setDuration(500);
        this.f13600z.setStartDelay(0);
        this.f13600z.start();
    }

    /* access modifiers changed from: package-private */
    public void H(int i10, int i11) {
        int computeVerticalScrollRange = this.f13593s.computeVerticalScrollRange();
        int i12 = this.f13592r;
        this.f13594t = computeVerticalScrollRange - i12 > 0 && i12 >= this.f13575a;
        int computeHorizontalScrollRange = this.f13593s.computeHorizontalScrollRange();
        int i13 = this.f13591q;
        boolean z10 = computeHorizontalScrollRange - i13 > 0 && i13 >= this.f13575a;
        this.f13595u = z10;
        boolean z11 = this.f13594t;
        if (z11 || z10) {
            if (z11) {
                float f10 = (float) i12;
                this.f13586l = (int) ((f10 * (((float) i11) + (f10 / 2.0f))) / ((float) computeVerticalScrollRange));
                this.f13585k = Math.min(i12, (i12 * i12) / computeVerticalScrollRange);
            }
            if (this.f13595u) {
                float f11 = (float) i13;
                this.f13589o = (int) ((f11 * (((float) i10) + (f11 / 2.0f))) / ((float) computeHorizontalScrollRange));
                this.f13588n = Math.min(i13, (i13 * i13) / computeHorizontalScrollRange);
            }
            int i14 = this.f13596v;
            if (i14 == 0 || i14 == 1) {
                E(1);
            }
        } else if (this.f13596v != 0) {
            E(0);
        }
    }

    public void a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        if (this.f13596v != 0) {
            if (motionEvent.getAction() == 0) {
                boolean z10 = z(motionEvent.getX(), motionEvent.getY());
                boolean y10 = y(motionEvent.getX(), motionEvent.getY());
                if (z10 || y10) {
                    if (y10) {
                        this.f13597w = 1;
                        this.f13590p = (float) ((int) motionEvent.getX());
                    } else if (z10) {
                        this.f13597w = 2;
                        this.f13587m = (float) ((int) motionEvent.getY());
                    }
                    E(2);
                }
            } else if (motionEvent.getAction() == 1 && this.f13596v == 2) {
                this.f13587m = 0.0f;
                this.f13590p = 0.0f;
                E(1);
                this.f13597w = 0;
            } else if (motionEvent.getAction() == 2 && this.f13596v == 2) {
                G();
                if (this.f13597w == 1) {
                    v(motionEvent.getX());
                }
                if (this.f13597w == 2) {
                    I(motionEvent.getY());
                }
            }
        }
    }

    public boolean b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        int i10 = this.f13596v;
        if (i10 == 1) {
            boolean z10 = z(motionEvent.getX(), motionEvent.getY());
            boolean y10 = y(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!z10 && !y10) {
                return false;
            }
            if (y10) {
                this.f13597w = 1;
                this.f13590p = (float) ((int) motionEvent.getX());
            } else if (z10) {
                this.f13597w = 2;
                this.f13587m = (float) ((int) motionEvent.getY());
            }
            E(2);
        } else if (i10 != 2) {
            return false;
        }
        return true;
    }

    public void c(boolean z10) {
    }

    public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.x xVar) {
        if (this.f13591q != this.f13593s.getWidth() || this.f13592r != this.f13593s.getHeight()) {
            this.f13591q = this.f13593s.getWidth();
            this.f13592r = this.f13593s.getHeight();
            E(0);
        } else if (this.A != 0) {
            if (this.f13594t) {
                n(canvas);
            }
            if (this.f13595u) {
                m(canvas);
            }
        }
    }

    public void j(@Nullable RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f13593s;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                l();
            }
            this.f13593s = recyclerView;
            if (recyclerView != null) {
                F();
            }
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public Drawable p() {
        return this.f13581g;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public Drawable q() {
        return this.f13582h;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public Drawable s() {
        return this.f13577c;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public Drawable t() {
        return this.f13578d;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void u(int i10) {
        int i11 = this.A;
        if (i11 == 1) {
            this.f13600z.cancel();
        } else if (i11 != 2) {
            return;
        }
        this.A = 3;
        ValueAnimator valueAnimator = this.f13600z;
        valueAnimator.setFloatValues(new float[]{((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f});
        this.f13600z.setDuration((long) i10);
        this.f13600z.start();
    }

    public boolean w() {
        return this.f13596v == 2;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public boolean y(float f10, float f11) {
        if (f11 >= ((float) (this.f13592r - this.f13583i))) {
            int i10 = this.f13589o;
            int i11 = this.f13588n;
            return f10 >= ((float) (i10 - (i11 / 2))) && f10 <= ((float) (i10 + (i11 / 2)));
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public boolean z(float f10, float f11) {
        if (!x() ? f10 >= ((float) (this.f13591q - this.f13579e)) : f10 <= ((float) this.f13579e)) {
            int i10 = this.f13586l;
            int i11 = this.f13585k;
            return f11 >= ((float) (i10 - (i11 / 2))) && f11 <= ((float) (i10 + (i11 / 2)));
        }
    }
}

package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.s;
import androidx.constraintlayout.widget.c;
import androidx.constraintlayout.widget.e;
import java.util.ArrayList;
import java.util.Iterator;

public class Carousel extends MotionHelper {
    private static final boolean H = false;
    private static final String I = "Carousel";
    public static final int J = 1;
    public static final int K = 2;
    private int A = 4;
    /* access modifiers changed from: private */
    public int B = 1;
    /* access modifiers changed from: private */
    public float C = 2.0f;
    private int D = -1;
    private int E = 200;
    int F = -1;
    Runnable G = new a();
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public b f6779n = null;

    /* renamed from: o  reason: collision with root package name */
    private final ArrayList<View> f6780o = new ArrayList<>();
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public int f6781p = 0;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public int f6782q = 0;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public MotionLayout f6783r;

    /* renamed from: s  reason: collision with root package name */
    private int f6784s = -1;

    /* renamed from: t  reason: collision with root package name */
    private boolean f6785t = false;

    /* renamed from: u  reason: collision with root package name */
    private int f6786u = -1;

    /* renamed from: v  reason: collision with root package name */
    private int f6787v = -1;

    /* renamed from: w  reason: collision with root package name */
    private int f6788w = -1;

    /* renamed from: x  reason: collision with root package name */
    private int f6789x = -1;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public float f6790y = 0.9f;

    /* renamed from: z  reason: collision with root package name */
    private int f6791z = 0;

    class a implements Runnable {

        /* renamed from: androidx.constraintlayout.helper.widget.Carousel$a$a  reason: collision with other inner class name */
        class C0045a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ float f6793a;

            C0045a(float f10) {
                this.f6793a = f10;
            }

            public void run() {
                Carousel.this.f6783r.Z0(5, 1.0f, this.f6793a);
            }
        }

        a() {
        }

        public void run() {
            Carousel.this.f6783r.setProgress(0.0f);
            Carousel.this.Z();
            Carousel.this.f6779n.a(Carousel.this.f6782q);
            float velocity = Carousel.this.f6783r.getVelocity();
            if (Carousel.this.B == 2 && velocity > Carousel.this.C && Carousel.this.f6782q < Carousel.this.f6779n.count() - 1) {
                float Q = velocity * Carousel.this.f6790y;
                if (Carousel.this.f6782q == 0 && Carousel.this.f6781p > Carousel.this.f6782q) {
                    return;
                }
                if (Carousel.this.f6782q != Carousel.this.f6779n.count() - 1 || Carousel.this.f6781p >= Carousel.this.f6782q) {
                    Carousel.this.f6783r.post(new C0045a(Q));
                }
            }
        }
    }

    public interface b {
        void a(int i10);

        void b(View view, int i10);

        int count();
    }

    public Carousel(Context context) {
        super(context);
    }

    public Carousel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        U(context, attributeSet);
    }

    public Carousel(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        U(context, attributeSet);
    }

    private void S(boolean z10) {
        Iterator<s.b> it2 = this.f6783r.getDefinedTransitions().iterator();
        while (it2.hasNext()) {
            it2.next().Q(z10);
        }
    }

    private boolean T(int i10, boolean z10) {
        MotionLayout motionLayout;
        s.b F0;
        if (i10 == -1 || (motionLayout = this.f6783r) == null || (F0 = motionLayout.F0(i10)) == null || z10 == F0.K()) {
            return false;
        }
        F0.Q(z10);
        return true;
    }

    private void U(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.m.Carousel);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.Carousel_carousel_firstView) {
                    this.f6784s = obtainStyledAttributes.getResourceId(index, this.f6784s);
                } else if (index == e.m.Carousel_carousel_backwardTransition) {
                    this.f6786u = obtainStyledAttributes.getResourceId(index, this.f6786u);
                } else if (index == e.m.Carousel_carousel_forwardTransition) {
                    this.f6787v = obtainStyledAttributes.getResourceId(index, this.f6787v);
                } else if (index == e.m.Carousel_carousel_emptyViewsBehavior) {
                    this.A = obtainStyledAttributes.getInt(index, this.A);
                } else if (index == e.m.Carousel_carousel_previousState) {
                    this.f6788w = obtainStyledAttributes.getResourceId(index, this.f6788w);
                } else if (index == e.m.Carousel_carousel_nextState) {
                    this.f6789x = obtainStyledAttributes.getResourceId(index, this.f6789x);
                } else if (index == e.m.Carousel_carousel_touchUp_dampeningFactor) {
                    this.f6790y = obtainStyledAttributes.getFloat(index, this.f6790y);
                } else if (index == e.m.Carousel_carousel_touchUpMode) {
                    this.B = obtainStyledAttributes.getInt(index, this.B);
                } else if (index == e.m.Carousel_carousel_touchUp_velocityThreshold) {
                    this.C = obtainStyledAttributes.getFloat(index, this.C);
                } else if (index == e.m.Carousel_carousel_infinite) {
                    this.f6785t = obtainStyledAttributes.getBoolean(index, this.f6785t);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W() {
        int i10;
        MotionLayout motionLayout;
        this.f6783r.setTransitionDuration(this.E);
        if (this.D < this.f6782q) {
            motionLayout = this.f6783r;
            i10 = this.f6788w;
        } else {
            motionLayout = this.f6783r;
            i10 = this.f6789x;
        }
        motionLayout.f1(i10, this.E);
    }

    /* access modifiers changed from: private */
    public void Z() {
        b bVar = this.f6779n;
        if (bVar != null && this.f6783r != null && bVar.count() != 0) {
            int size = this.f6780o.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = this.f6780o.get(i10);
                int i11 = (this.f6782q + i10) - this.f6791z;
                if (this.f6785t) {
                    if (i11 < 0) {
                        int i12 = this.A;
                        if (i12 != 4) {
                            b0(view, i12);
                        } else {
                            b0(view, 0);
                        }
                        if (i11 % this.f6779n.count() == 0) {
                            this.f6779n.b(view, 0);
                        } else {
                            b bVar2 = this.f6779n;
                            bVar2.b(view, bVar2.count() + (i11 % this.f6779n.count()));
                        }
                    } else if (i11 >= this.f6779n.count()) {
                        if (i11 == this.f6779n.count()) {
                            i11 = 0;
                        } else if (i11 > this.f6779n.count()) {
                            i11 %= this.f6779n.count();
                        }
                        int i13 = this.A;
                        if (i13 != 4) {
                            b0(view, i13);
                            this.f6779n.b(view, i11);
                        }
                    }
                } else if (i11 < 0 || i11 >= this.f6779n.count()) {
                    b0(view, this.A);
                }
                b0(view, 0);
                this.f6779n.b(view, i11);
            }
            int i14 = this.D;
            if (i14 != -1 && i14 != this.f6782q) {
                this.f6783r.post(new a(this));
            } else if (i14 == this.f6782q) {
                this.D = -1;
            }
            if (this.f6786u == -1 || this.f6787v == -1) {
                Log.w(I, "No backward or forward transitions defined for Carousel!");
            } else if (!this.f6785t) {
                int count = this.f6779n.count();
                if (this.f6782q == 0) {
                    T(this.f6786u, false);
                } else {
                    T(this.f6786u, true);
                    this.f6783r.setTransition(this.f6786u);
                }
                if (this.f6782q == count - 1) {
                    T(this.f6787v, false);
                    return;
                }
                T(this.f6787v, true);
                this.f6783r.setTransition(this.f6787v);
            }
        }
    }

    private boolean a0(int i10, View view, int i11) {
        c.a k02;
        c B0 = this.f6783r.B0(i10);
        if (B0 == null || (k02 = B0.k0(view.getId())) == null) {
            return false;
        }
        k02.f7808c.f7936c = 1;
        view.setVisibility(i11);
        return true;
    }

    private boolean b0(View view, int i10) {
        MotionLayout motionLayout = this.f6783r;
        if (motionLayout == null) {
            return false;
        }
        int[] constraintSetIds = motionLayout.getConstraintSetIds();
        boolean z10 = false;
        for (int a02 : constraintSetIds) {
            z10 |= a0(a02, view, i10);
        }
        return z10;
    }

    public void V(int i10) {
        this.f6782q = Math.max(0, Math.min(getCount() - 1, i10));
        X();
    }

    public void X() {
        int size = this.f6780o.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view = this.f6780o.get(i10);
            if (this.f6779n.count() == 0) {
                b0(view, this.A);
            } else {
                b0(view, 0);
            }
        }
        this.f6783r.T0();
        Z();
    }

    public void Y(int i10, int i11) {
        int i12;
        MotionLayout motionLayout;
        this.D = Math.max(0, Math.min(getCount() - 1, i10));
        int max = Math.max(0, i11);
        this.E = max;
        this.f6783r.setTransitionDuration(max);
        if (i10 < this.f6782q) {
            motionLayout = this.f6783r;
            i12 = this.f6788w;
        } else {
            motionLayout = this.f6783r;
            i12 = this.f6789x;
        }
        motionLayout.f1(i12, this.E);
    }

    public void a(MotionLayout motionLayout, int i10, int i11, float f10) {
        this.F = i10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0019  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(androidx.constraintlayout.motion.widget.MotionLayout r2, int r3) {
        /*
            r1 = this;
            int r2 = r1.f6782q
            r1.f6781p = r2
            int r0 = r1.f6789x
            if (r3 != r0) goto L_0x000d
            int r2 = r2 + 1
        L_0x000a:
            r1.f6782q = r2
            goto L_0x0014
        L_0x000d:
            int r0 = r1.f6788w
            if (r3 != r0) goto L_0x0014
            int r2 = r2 + -1
            goto L_0x000a
        L_0x0014:
            boolean r2 = r1.f6785t
            r3 = 0
            if (r2 == 0) goto L_0x0034
            int r2 = r1.f6782q
            androidx.constraintlayout.helper.widget.Carousel$b r0 = r1.f6779n
            int r0 = r0.count()
            if (r2 < r0) goto L_0x0025
            r1.f6782q = r3
        L_0x0025:
            int r2 = r1.f6782q
            if (r2 >= 0) goto L_0x004e
            androidx.constraintlayout.helper.widget.Carousel$b r2 = r1.f6779n
            int r2 = r2.count()
            int r2 = r2 + -1
            r1.f6782q = r2
            goto L_0x004e
        L_0x0034:
            int r2 = r1.f6782q
            androidx.constraintlayout.helper.widget.Carousel$b r0 = r1.f6779n
            int r0 = r0.count()
            if (r2 < r0) goto L_0x0048
            androidx.constraintlayout.helper.widget.Carousel$b r2 = r1.f6779n
            int r2 = r2.count()
            int r2 = r2 + -1
            r1.f6782q = r2
        L_0x0048:
            int r2 = r1.f6782q
            if (r2 >= 0) goto L_0x004e
            r1.f6782q = r3
        L_0x004e:
            int r2 = r1.f6781p
            int r3 = r1.f6782q
            if (r2 == r3) goto L_0x005b
            androidx.constraintlayout.motion.widget.MotionLayout r2 = r1.f6783r
            java.lang.Runnable r3 = r1.G
            r2.post(r3)
        L_0x005b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Carousel.f(androidx.constraintlayout.motion.widget.MotionLayout, int):void");
    }

    public int getCount() {
        b bVar = this.f6779n;
        if (bVar != null) {
            return bVar.count();
        }
        return 0;
    }

    public int getCurrentIndex() {
        return this.f6782q;
    }

    /* access modifiers changed from: protected */
    @RequiresApi(api = 17)
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() instanceof MotionLayout) {
            MotionLayout motionLayout = (MotionLayout) getParent();
            for (int i10 = 0; i10 < this.f7543b; i10++) {
                int i11 = this.f7542a[i10];
                View p10 = motionLayout.p(i11);
                if (this.f6784s == i11) {
                    this.f6791z = i10;
                }
                this.f6780o.add(p10);
            }
            this.f6783r = motionLayout;
            if (this.B == 2) {
                s.b F0 = motionLayout.F0(this.f6787v);
                if (F0 != null) {
                    F0.U(5);
                }
                s.b F02 = this.f6783r.F0(this.f6786u);
                if (F02 != null) {
                    F02.U(5);
                }
            }
            Z();
        }
    }

    public void setAdapter(b bVar) {
        this.f6779n = bVar;
    }
}

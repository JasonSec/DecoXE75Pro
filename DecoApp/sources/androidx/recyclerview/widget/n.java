package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.core.view.c0;
import androidx.recyclerview.widget.RecyclerView;
import j1.a;
import java.util.ArrayList;
import java.util.List;

public class n extends RecyclerView.l implements RecyclerView.n {
    public static final int E = 1;
    public static final int F = 2;
    public static final int G = 4;
    public static final int H = 8;
    public static final int I = 16;
    public static final int J = 32;
    public static final int K = 0;
    public static final int L = 1;
    public static final int M = 2;
    public static final int N = 2;
    public static final int O = 4;
    public static final int P = 8;
    private static final String Q = "ItemTouchHelper";
    private static final boolean R = false;
    private static final int S = -1;
    static final int T = 8;
    private static final int U = 255;
    static final int V = 65280;
    static final int W = 16711680;
    private static final int X = 1000;
    private g A;
    private final RecyclerView.p B = new b();
    private Rect C;
    private long D;

    /* renamed from: a  reason: collision with root package name */
    final List<View> f13621a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final float[] f13622b = new float[2];

    /* renamed from: c  reason: collision with root package name */
    RecyclerView.a0 f13623c = null;

    /* renamed from: d  reason: collision with root package name */
    float f13624d;

    /* renamed from: e  reason: collision with root package name */
    float f13625e;

    /* renamed from: f  reason: collision with root package name */
    private float f13626f;

    /* renamed from: g  reason: collision with root package name */
    private float f13627g;

    /* renamed from: h  reason: collision with root package name */
    float f13628h;

    /* renamed from: i  reason: collision with root package name */
    float f13629i;

    /* renamed from: j  reason: collision with root package name */
    private float f13630j;

    /* renamed from: k  reason: collision with root package name */
    private float f13631k;

    /* renamed from: l  reason: collision with root package name */
    int f13632l = -1;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    f f13633m;

    /* renamed from: n  reason: collision with root package name */
    private int f13634n = 0;

    /* renamed from: o  reason: collision with root package name */
    int f13635o;
    @VisibleForTesting

    /* renamed from: p  reason: collision with root package name */
    List<h> f13636p = new ArrayList();

    /* renamed from: q  reason: collision with root package name */
    private int f13637q;

    /* renamed from: r  reason: collision with root package name */
    RecyclerView f13638r;

    /* renamed from: s  reason: collision with root package name */
    final Runnable f13639s = new a();

    /* renamed from: t  reason: collision with root package name */
    VelocityTracker f13640t;

    /* renamed from: u  reason: collision with root package name */
    private List<RecyclerView.a0> f13641u;

    /* renamed from: v  reason: collision with root package name */
    private List<Integer> f13642v;

    /* renamed from: w  reason: collision with root package name */
    private RecyclerView.j f13643w = null;

    /* renamed from: x  reason: collision with root package name */
    View f13644x = null;

    /* renamed from: y  reason: collision with root package name */
    int f13645y = -1;

    /* renamed from: z  reason: collision with root package name */
    c0 f13646z;

    class a implements Runnable {
        a() {
        }

        public void run() {
            n nVar = n.this;
            if (nVar.f13623c != null && nVar.C()) {
                n nVar2 = n.this;
                RecyclerView.a0 a0Var = nVar2.f13623c;
                if (a0Var != null) {
                    nVar2.x(a0Var);
                }
                n nVar3 = n.this;
                nVar3.f13638r.removeCallbacks(nVar3.f13639s);
                ViewCompat.p1(n.this.f13638r, this);
            }
        }
    }

    class b implements RecyclerView.p {
        b() {
        }

        public void a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            n.this.f13646z.b(motionEvent);
            VelocityTracker velocityTracker = n.this.f13640t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (n.this.f13632l != -1) {
                int actionMasked = motionEvent.getActionMasked();
                int findPointerIndex = motionEvent.findPointerIndex(n.this.f13632l);
                if (findPointerIndex >= 0) {
                    n.this.m(actionMasked, motionEvent, findPointerIndex);
                }
                n nVar = n.this;
                RecyclerView.a0 a0Var = nVar.f13623c;
                if (a0Var != null) {
                    int i10 = 0;
                    if (actionMasked != 1) {
                        if (actionMasked != 2) {
                            if (actionMasked == 3) {
                                VelocityTracker velocityTracker2 = nVar.f13640t;
                                if (velocityTracker2 != null) {
                                    velocityTracker2.clear();
                                }
                            } else if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                int pointerId = motionEvent.getPointerId(actionIndex);
                                n nVar2 = n.this;
                                if (pointerId == nVar2.f13632l) {
                                    if (actionIndex == 0) {
                                        i10 = 1;
                                    }
                                    nVar2.f13632l = motionEvent.getPointerId(i10);
                                    n nVar3 = n.this;
                                    nVar3.K(motionEvent, nVar3.f13635o, actionIndex);
                                    return;
                                }
                                return;
                            } else {
                                return;
                            }
                        } else if (findPointerIndex >= 0) {
                            nVar.K(motionEvent, nVar.f13635o, findPointerIndex);
                            n.this.x(a0Var);
                            n nVar4 = n.this;
                            nVar4.f13638r.removeCallbacks(nVar4.f13639s);
                            n.this.f13639s.run();
                            n.this.f13638r.invalidate();
                            return;
                        } else {
                            return;
                        }
                    }
                    n.this.D((RecyclerView.a0) null, 0);
                    n.this.f13632l = -1;
                }
            }
        }

        public boolean b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            int findPointerIndex;
            h q10;
            n.this.f13646z.b(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                n.this.f13632l = motionEvent.getPointerId(0);
                n.this.f13624d = motionEvent.getX();
                n.this.f13625e = motionEvent.getY();
                n.this.y();
                n nVar = n.this;
                if (nVar.f13623c == null && (q10 = nVar.q(motionEvent)) != null) {
                    n nVar2 = n.this;
                    nVar2.f13624d -= q10.f13675j;
                    nVar2.f13625e -= q10.f13676k;
                    nVar2.p(q10.f13670e, true);
                    if (n.this.f13621a.remove(q10.f13670e.f13134a)) {
                        n nVar3 = n.this;
                        nVar3.f13633m.c(nVar3.f13638r, q10.f13670e);
                    }
                    n.this.D(q10.f13670e, q10.f13671f);
                    n nVar4 = n.this;
                    nVar4.K(motionEvent, nVar4.f13635o, 0);
                }
            } else if (actionMasked == 3 || actionMasked == 1) {
                n nVar5 = n.this;
                nVar5.f13632l = -1;
                nVar5.D((RecyclerView.a0) null, 0);
            } else {
                int i10 = n.this.f13632l;
                if (i10 != -1 && (findPointerIndex = motionEvent.findPointerIndex(i10)) >= 0) {
                    n.this.m(actionMasked, motionEvent, findPointerIndex);
                }
            }
            VelocityTracker velocityTracker = n.this.f13640t;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return n.this.f13623c != null;
        }

        public void c(boolean z10) {
            if (z10) {
                n.this.D((RecyclerView.a0) null, 0);
            }
        }
    }

    class c extends h {

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ int f13649o;

        /* renamed from: p  reason: collision with root package name */
        final /* synthetic */ RecyclerView.a0 f13650p;

        /* renamed from: q  reason: collision with root package name */
        final /* synthetic */ n f13651q;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(n nVar, RecyclerView.a0 a0Var, int i10, int i11, float f10, float f11, float f12, float f13, int i12, RecyclerView.a0 a0Var2) {
            super(a0Var, i10, i11, f10, f11, f12, f13);
            this.f13651q = nVar;
            this.f13649o = i12;
            this.f13650p = a0Var2;
        }

        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (!this.f13677l) {
                if (this.f13649o <= 0) {
                    n nVar = this.f13651q;
                    nVar.f13633m.c(nVar.f13638r, this.f13650p);
                } else {
                    this.f13651q.f13621a.add(this.f13650p.f13134a);
                    this.f13674i = true;
                    int i10 = this.f13649o;
                    if (i10 > 0) {
                        this.f13651q.z(this, i10);
                    }
                }
                n nVar2 = this.f13651q;
                View view = nVar2.f13644x;
                View view2 = this.f13650p.f13134a;
                if (view == view2) {
                    nVar2.B(view2);
                }
            }
        }
    }

    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h f13652a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f13653b;

        d(h hVar, int i10) {
            this.f13652a = hVar;
            this.f13653b = i10;
        }

        public void run() {
            RecyclerView recyclerView = n.this.f13638r;
            if (recyclerView != null && recyclerView.isAttachedToWindow()) {
                h hVar = this.f13652a;
                if (!hVar.f13677l && hVar.f13670e.j() != -1) {
                    RecyclerView.ItemAnimator itemAnimator = n.this.f13638r.getItemAnimator();
                    if ((itemAnimator == null || !itemAnimator.r((RecyclerView.ItemAnimator.a) null)) && !n.this.v()) {
                        n.this.f13633m.D(this.f13652a.f13670e, this.f13653b);
                    } else {
                        n.this.f13638r.post(this);
                    }
                }
            }
        }
    }

    class e implements RecyclerView.j {
        e() {
        }

        public int a(int i10, int i11) {
            n nVar = n.this;
            View view = nVar.f13644x;
            if (view == null) {
                return i11;
            }
            int i12 = nVar.f13645y;
            if (i12 == -1) {
                i12 = nVar.f13638r.indexOfChild(view);
                n.this.f13645y = i12;
            }
            return i11 == i10 + -1 ? i12 : i11 < i12 ? i11 : i11 + 1;
        }
    }

    public static abstract class f {

        /* renamed from: b  reason: collision with root package name */
        public static final int f13656b = 200;

        /* renamed from: c  reason: collision with root package name */
        public static final int f13657c = 250;

        /* renamed from: d  reason: collision with root package name */
        static final int f13658d = 3158064;

        /* renamed from: e  reason: collision with root package name */
        private static final int f13659e = 789516;

        /* renamed from: f  reason: collision with root package name */
        private static final Interpolator f13660f = new a();

        /* renamed from: g  reason: collision with root package name */
        private static final Interpolator f13661g = new b();

        /* renamed from: h  reason: collision with root package name */
        private static final long f13662h = 2000;

        /* renamed from: a  reason: collision with root package name */
        private int f13663a = -1;

        class a implements Interpolator {
            a() {
            }

            public float getInterpolation(float f10) {
                return f10 * f10 * f10 * f10 * f10;
            }
        }

        class b implements Interpolator {
            b() {
            }

            public float getInterpolation(float f10) {
                float f11 = f10 - 1.0f;
                return (f11 * f11 * f11 * f11 * f11) + 1.0f;
            }
        }

        public static int e(int i10, int i11) {
            int i12;
            int i13 = i10 & f13659e;
            if (i13 == 0) {
                return i10;
            }
            int i14 = i10 & (~i13);
            if (i11 == 0) {
                i12 = i13 << 2;
            } else {
                int i15 = i13 << 1;
                i14 |= -789517 & i15;
                i12 = (i15 & f13659e) << 2;
            }
            return i14 | i12;
        }

        @NonNull
        public static o i() {
            return p.f13683a;
        }

        private int j(RecyclerView recyclerView) {
            if (this.f13663a == -1) {
                this.f13663a = recyclerView.getResources().getDimensionPixelSize(a.c.item_touch_helper_max_drag_scroll_per_frame);
            }
            return this.f13663a;
        }

        public static int u(int i10, int i11) {
            return i11 << (i10 * 8);
        }

        public static int v(int i10, int i11) {
            int u10 = u(0, i11 | i10);
            return u(2, i10) | u(1, i11) | u10;
        }

        public abstract boolean A(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var, @NonNull RecyclerView.a0 a0Var2);

        public void B(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var, int i10, @NonNull RecyclerView.a0 a0Var2, int i11, int i12, int i13) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof j) {
                ((j) layoutManager).prepareForDrop(a0Var.f13134a, a0Var2.f13134a, i12, i13);
                return;
            }
            if (layoutManager.canScrollHorizontally()) {
                if (layoutManager.getDecoratedLeft(a0Var2.f13134a) <= recyclerView.getPaddingLeft()) {
                    recyclerView.scrollToPosition(i11);
                }
                if (layoutManager.getDecoratedRight(a0Var2.f13134a) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                    recyclerView.scrollToPosition(i11);
                }
            }
            if (layoutManager.canScrollVertically()) {
                if (layoutManager.getDecoratedTop(a0Var2.f13134a) <= recyclerView.getPaddingTop()) {
                    recyclerView.scrollToPosition(i11);
                }
                if (layoutManager.getDecoratedBottom(a0Var2.f13134a) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                    recyclerView.scrollToPosition(i11);
                }
            }
        }

        public void C(@Nullable RecyclerView.a0 a0Var, int i10) {
            if (a0Var != null) {
                p.f13683a.b(a0Var.f13134a);
            }
        }

        public abstract void D(@NonNull RecyclerView.a0 a0Var, int i10);

        public boolean a(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var, @NonNull RecyclerView.a0 a0Var2) {
            return true;
        }

        public RecyclerView.a0 b(@NonNull RecyclerView.a0 a0Var, @NonNull List<RecyclerView.a0> list, int i10, int i11) {
            int bottom;
            int abs;
            int top;
            int abs2;
            int left;
            int abs3;
            int right;
            int abs4;
            RecyclerView.a0 a0Var2 = a0Var;
            int width = i10 + a0Var2.f13134a.getWidth();
            int height = i11 + a0Var2.f13134a.getHeight();
            int left2 = i10 - a0Var2.f13134a.getLeft();
            int top2 = i11 - a0Var2.f13134a.getTop();
            int size = list.size();
            RecyclerView.a0 a0Var3 = null;
            int i12 = -1;
            for (int i13 = 0; i13 < size; i13++) {
                RecyclerView.a0 a0Var4 = list.get(i13);
                if (left2 > 0 && (right = a0Var4.f13134a.getRight() - width) < 0 && a0Var4.f13134a.getRight() > a0Var2.f13134a.getRight() && (abs4 = Math.abs(right)) > i12) {
                    a0Var3 = a0Var4;
                    i12 = abs4;
                }
                if (left2 < 0 && (left = a0Var4.f13134a.getLeft() - i10) > 0 && a0Var4.f13134a.getLeft() < a0Var2.f13134a.getLeft() && (abs3 = Math.abs(left)) > i12) {
                    a0Var3 = a0Var4;
                    i12 = abs3;
                }
                if (top2 < 0 && (top = a0Var4.f13134a.getTop() - i11) > 0 && a0Var4.f13134a.getTop() < a0Var2.f13134a.getTop() && (abs2 = Math.abs(top)) > i12) {
                    a0Var3 = a0Var4;
                    i12 = abs2;
                }
                if (top2 > 0 && (bottom = a0Var4.f13134a.getBottom() - height) < 0 && a0Var4.f13134a.getBottom() > a0Var2.f13134a.getBottom() && (abs = Math.abs(bottom)) > i12) {
                    a0Var3 = a0Var4;
                    i12 = abs;
                }
            }
            return a0Var3;
        }

        public void c(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var) {
            p.f13683a.a(a0Var.f13134a);
        }

        public int d(int i10, int i11) {
            int i12;
            int i13 = i10 & f13658d;
            if (i13 == 0) {
                return i10;
            }
            int i14 = i10 & (~i13);
            if (i11 == 0) {
                i12 = i13 >> 2;
            } else {
                int i15 = i13 >> 1;
                i14 |= -3158065 & i15;
                i12 = (i15 & f13658d) >> 2;
            }
            return i14 | i12;
        }

        /* access modifiers changed from: package-private */
        public final int f(RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            return d(l(recyclerView, a0Var), ViewCompat.Z(recyclerView));
        }

        public long g(@NonNull RecyclerView recyclerView, int i10, float f10, float f11) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            return itemAnimator == null ? i10 == 8 ? 200 : 250 : i10 == 8 ? itemAnimator.o() : itemAnimator.p();
        }

        public int h() {
            return 0;
        }

        public float k(@NonNull RecyclerView.a0 a0Var) {
            return 0.5f;
        }

        public abstract int l(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var);

        public float m(float f10) {
            return f10;
        }

        public float n(@NonNull RecyclerView.a0 a0Var) {
            return 0.5f;
        }

        public float o(float f10) {
            return f10;
        }

        /* access modifiers changed from: package-private */
        public boolean p(RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            return (f(recyclerView, a0Var) & n.W) != 0;
        }

        /* access modifiers changed from: package-private */
        public boolean q(RecyclerView recyclerView, RecyclerView.a0 a0Var) {
            return (f(recyclerView, a0Var) & 65280) != 0;
        }

        public int r(@NonNull RecyclerView recyclerView, int i10, int i11, int i12, long j10) {
            float f10 = 1.0f;
            int signum = (int) (((float) (((int) Math.signum((float) i11)) * j(recyclerView))) * f13661g.getInterpolation(Math.min(1.0f, (((float) Math.abs(i11)) * 1.0f) / ((float) i10))));
            if (j10 <= f13662h) {
                f10 = ((float) j10) / 2000.0f;
            }
            int interpolation = (int) (((float) signum) * f13660f.getInterpolation(f10));
            return interpolation == 0 ? i11 > 0 ? 1 : -1 : interpolation;
        }

        public boolean s() {
            return true;
        }

        public boolean t() {
            return true;
        }

        public void w(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var, float f10, float f11, int i10, boolean z10) {
            p.f13683a.c(canvas, recyclerView, a0Var.f13134a, f10, f11, i10, z10);
        }

        public void x(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, RecyclerView.a0 a0Var, float f10, float f11, int i10, boolean z10) {
            p.f13683a.d(canvas, recyclerView, a0Var.f13134a, f10, f11, i10, z10);
        }

        /* access modifiers changed from: package-private */
        public void y(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var, List<h> list, int i10, float f10, float f11) {
            Canvas canvas2 = canvas;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                h hVar = list.get(i11);
                hVar.e();
                int save = canvas.save();
                w(canvas, recyclerView, hVar.f13670e, hVar.f13675j, hVar.f13676k, hVar.f13671f, false);
                canvas.restoreToCount(save);
            }
            if (a0Var != null) {
                int save2 = canvas.save();
                w(canvas, recyclerView, a0Var, f10, f11, i10, true);
                canvas.restoreToCount(save2);
            }
        }

        /* access modifiers changed from: package-private */
        public void z(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var, List<h> list, int i10, float f10, float f11) {
            Canvas canvas2 = canvas;
            List<h> list2 = list;
            int size = list.size();
            boolean z10 = false;
            for (int i11 = 0; i11 < size; i11++) {
                h hVar = list2.get(i11);
                int save = canvas.save();
                x(canvas, recyclerView, hVar.f13670e, hVar.f13675j, hVar.f13676k, hVar.f13671f, false);
                canvas.restoreToCount(save);
            }
            if (a0Var != null) {
                int save2 = canvas.save();
                x(canvas, recyclerView, a0Var, f10, f11, i10, true);
                canvas.restoreToCount(save2);
            }
            for (int i12 = size - 1; i12 >= 0; i12--) {
                h hVar2 = list2.get(i12);
                boolean z11 = hVar2.f13678m;
                if (z11 && !hVar2.f13674i) {
                    list2.remove(i12);
                } else if (!z11) {
                    z10 = true;
                }
            }
            if (z10) {
                recyclerView.invalidate();
            }
        }
    }

    private class g extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        private boolean f13664a = true;

        g() {
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f13664a = false;
        }

        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        public void onLongPress(MotionEvent motionEvent) {
            View r10;
            RecyclerView.a0 childViewHolder;
            int i10;
            if (this.f13664a && (r10 = n.this.r(motionEvent)) != null && (childViewHolder = n.this.f13638r.getChildViewHolder(r10)) != null) {
                n nVar = n.this;
                if (nVar.f13633m.p(nVar.f13638r, childViewHolder) && motionEvent.getPointerId(0) == (i10 = n.this.f13632l)) {
                    int findPointerIndex = motionEvent.findPointerIndex(i10);
                    float x10 = motionEvent.getX(findPointerIndex);
                    float y10 = motionEvent.getY(findPointerIndex);
                    n nVar2 = n.this;
                    nVar2.f13624d = x10;
                    nVar2.f13625e = y10;
                    nVar2.f13629i = 0.0f;
                    nVar2.f13628h = 0.0f;
                    if (nVar2.f13633m.t()) {
                        n.this.D(childViewHolder, 2);
                    }
                }
            }
        }
    }

    @VisibleForTesting
    static class h implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final float f13666a;

        /* renamed from: b  reason: collision with root package name */
        final float f13667b;

        /* renamed from: c  reason: collision with root package name */
        final float f13668c;

        /* renamed from: d  reason: collision with root package name */
        final float f13669d;

        /* renamed from: e  reason: collision with root package name */
        final RecyclerView.a0 f13670e;

        /* renamed from: f  reason: collision with root package name */
        final int f13671f;
        @VisibleForTesting

        /* renamed from: g  reason: collision with root package name */
        final ValueAnimator f13672g;

        /* renamed from: h  reason: collision with root package name */
        final int f13673h;

        /* renamed from: i  reason: collision with root package name */
        boolean f13674i;

        /* renamed from: j  reason: collision with root package name */
        float f13675j;

        /* renamed from: k  reason: collision with root package name */
        float f13676k;

        /* renamed from: l  reason: collision with root package name */
        boolean f13677l = false;

        /* renamed from: m  reason: collision with root package name */
        boolean f13678m = false;

        /* renamed from: n  reason: collision with root package name */
        private float f13679n;

        class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                h.this.c(valueAnimator.getAnimatedFraction());
            }
        }

        h(RecyclerView.a0 a0Var, int i10, int i11, float f10, float f11, float f12, float f13) {
            this.f13671f = i11;
            this.f13673h = i10;
            this.f13670e = a0Var;
            this.f13666a = f10;
            this.f13667b = f11;
            this.f13668c = f12;
            this.f13669d = f13;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
            this.f13672g = ofFloat;
            ofFloat.addUpdateListener(new a());
            ofFloat.setTarget(a0Var.f13134a);
            ofFloat.addListener(this);
            c(0.0f);
        }

        public void a() {
            this.f13672g.cancel();
        }

        public void b(long j10) {
            this.f13672g.setDuration(j10);
        }

        public void c(float f10) {
            this.f13679n = f10;
        }

        public void d() {
            this.f13670e.L(false);
            this.f13672g.start();
        }

        public void e() {
            float f10 = this.f13666a;
            float f11 = this.f13668c;
            this.f13675j = f10 == f11 ? this.f13670e.f13134a.getTranslationX() : f10 + (this.f13679n * (f11 - f10));
            float f12 = this.f13667b;
            float f13 = this.f13669d;
            this.f13676k = f12 == f13 ? this.f13670e.f13134a.getTranslationY() : f12 + (this.f13679n * (f13 - f12));
        }

        public void onAnimationCancel(Animator animator) {
            c(1.0f);
        }

        public void onAnimationEnd(Animator animator) {
            if (!this.f13678m) {
                this.f13670e.L(true);
            }
            this.f13678m = true;
        }

        public void onAnimationRepeat(Animator animator) {
        }

        public void onAnimationStart(Animator animator) {
        }
    }

    public static abstract class i extends f {

        /* renamed from: i  reason: collision with root package name */
        private int f13681i;

        /* renamed from: j  reason: collision with root package name */
        private int f13682j;

        public i(int i10, int i11) {
            this.f13681i = i11;
            this.f13682j = i10;
        }

        public int E(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var) {
            return this.f13682j;
        }

        public int F(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var) {
            return this.f13681i;
        }

        public void G(int i10) {
            this.f13682j = i10;
        }

        public void H(int i10) {
            this.f13681i = i10;
        }

        public int l(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var) {
            return f.v(E(recyclerView, a0Var), F(recyclerView, a0Var));
        }
    }

    public interface j {
        void prepareForDrop(@NonNull View view, @NonNull View view2, int i10, int i11);
    }

    public n(@NonNull f fVar) {
        this.f13633m = fVar;
    }

    private void A() {
        VelocityTracker velocityTracker = this.f13640t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f13640t = null;
        }
    }

    private void E() {
        this.f13637q = ViewConfiguration.get(this.f13638r.getContext()).getScaledTouchSlop();
        this.f13638r.addItemDecoration(this);
        this.f13638r.addOnItemTouchListener(this.B);
        this.f13638r.addOnChildAttachStateChangeListener(this);
        G();
    }

    private void G() {
        this.A = new g();
        this.f13646z = new c0(this.f13638r.getContext(), this.A);
    }

    private void I() {
        g gVar = this.A;
        if (gVar != null) {
            gVar.a();
            this.A = null;
        }
        if (this.f13646z != null) {
            this.f13646z = null;
        }
    }

    private int J(RecyclerView.a0 a0Var) {
        if (this.f13634n == 2) {
            return 0;
        }
        int l10 = this.f13633m.l(this.f13638r, a0Var);
        int d10 = (this.f13633m.d(l10, ViewCompat.Z(this.f13638r)) & 65280) >> 8;
        if (d10 == 0) {
            return 0;
        }
        int i10 = (l10 & 65280) >> 8;
        if (Math.abs(this.f13628h) > Math.abs(this.f13629i)) {
            int l11 = l(a0Var, d10);
            if (l11 > 0) {
                return (i10 & l11) == 0 ? f.e(l11, ViewCompat.Z(this.f13638r)) : l11;
            }
            int n10 = n(a0Var, d10);
            if (n10 > 0) {
                return n10;
            }
        } else {
            int n11 = n(a0Var, d10);
            if (n11 > 0) {
                return n11;
            }
            int l12 = l(a0Var, d10);
            if (l12 > 0) {
                return (i10 & l12) == 0 ? f.e(l12, ViewCompat.Z(this.f13638r)) : l12;
            }
        }
        return 0;
    }

    private void j() {
    }

    private int l(RecyclerView.a0 a0Var, int i10) {
        if ((i10 & 12) == 0) {
            return 0;
        }
        int i11 = 8;
        int i12 = this.f13628h > 0.0f ? 8 : 4;
        VelocityTracker velocityTracker = this.f13640t;
        if (velocityTracker != null && this.f13632l > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f13633m.o(this.f13627g));
            float xVelocity = this.f13640t.getXVelocity(this.f13632l);
            float yVelocity = this.f13640t.getYVelocity(this.f13632l);
            if (xVelocity <= 0.0f) {
                i11 = 4;
            }
            float abs = Math.abs(xVelocity);
            if ((i11 & i10) != 0 && i12 == i11 && abs >= this.f13633m.m(this.f13626f) && abs > Math.abs(yVelocity)) {
                return i11;
            }
        }
        float width = ((float) this.f13638r.getWidth()) * this.f13633m.n(a0Var);
        if ((i10 & i12) == 0 || Math.abs(this.f13628h) <= width) {
            return 0;
        }
        return i12;
    }

    private int n(RecyclerView.a0 a0Var, int i10) {
        if ((i10 & 3) == 0) {
            return 0;
        }
        int i11 = 2;
        int i12 = this.f13629i > 0.0f ? 2 : 1;
        VelocityTracker velocityTracker = this.f13640t;
        if (velocityTracker != null && this.f13632l > -1) {
            velocityTracker.computeCurrentVelocity(1000, this.f13633m.o(this.f13627g));
            float xVelocity = this.f13640t.getXVelocity(this.f13632l);
            float yVelocity = this.f13640t.getYVelocity(this.f13632l);
            if (yVelocity <= 0.0f) {
                i11 = 1;
            }
            float abs = Math.abs(yVelocity);
            if ((i11 & i10) != 0 && i11 == i12 && abs >= this.f13633m.m(this.f13626f) && abs > Math.abs(xVelocity)) {
                return i11;
            }
        }
        float height = ((float) this.f13638r.getHeight()) * this.f13633m.n(a0Var);
        if ((i10 & i12) == 0 || Math.abs(this.f13629i) <= height) {
            return 0;
        }
        return i12;
    }

    private void o() {
        this.f13638r.removeItemDecoration(this);
        this.f13638r.removeOnItemTouchListener(this.B);
        this.f13638r.removeOnChildAttachStateChangeListener(this);
        for (int size = this.f13636p.size() - 1; size >= 0; size--) {
            h hVar = this.f13636p.get(0);
            hVar.a();
            this.f13633m.c(this.f13638r, hVar.f13670e);
        }
        this.f13636p.clear();
        this.f13644x = null;
        this.f13645y = -1;
        A();
        I();
    }

    private List<RecyclerView.a0> s(RecyclerView.a0 a0Var) {
        RecyclerView.a0 a0Var2 = a0Var;
        List<RecyclerView.a0> list = this.f13641u;
        if (list == null) {
            this.f13641u = new ArrayList();
            this.f13642v = new ArrayList();
        } else {
            list.clear();
            this.f13642v.clear();
        }
        int h10 = this.f13633m.h();
        int round = Math.round(this.f13630j + this.f13628h) - h10;
        int round2 = Math.round(this.f13631k + this.f13629i) - h10;
        int i10 = h10 * 2;
        int width = a0Var2.f13134a.getWidth() + round + i10;
        int height = a0Var2.f13134a.getHeight() + round2 + i10;
        int i11 = (round + width) / 2;
        int i12 = (round2 + height) / 2;
        RecyclerView.LayoutManager layoutManager = this.f13638r.getLayoutManager();
        int childCount = layoutManager.getChildCount();
        int i13 = 0;
        while (i13 < childCount) {
            View childAt = layoutManager.getChildAt(i13);
            if (childAt != a0Var2.f13134a && childAt.getBottom() >= round2 && childAt.getTop() <= height && childAt.getRight() >= round && childAt.getLeft() <= width) {
                RecyclerView.a0 childViewHolder = this.f13638r.getChildViewHolder(childAt);
                if (this.f13633m.a(this.f13638r, this.f13623c, childViewHolder)) {
                    int abs = Math.abs(i11 - ((childAt.getLeft() + childAt.getRight()) / 2));
                    int abs2 = Math.abs(i12 - ((childAt.getTop() + childAt.getBottom()) / 2));
                    int i14 = (abs * abs) + (abs2 * abs2);
                    int size = this.f13641u.size();
                    int i15 = 0;
                    int i16 = 0;
                    while (i15 < size && i14 > this.f13642v.get(i15).intValue()) {
                        i16++;
                        i15++;
                        RecyclerView.a0 a0Var3 = a0Var;
                    }
                    this.f13641u.add(i16, childViewHolder);
                    this.f13642v.add(i16, Integer.valueOf(i14));
                }
            }
            i13++;
            a0Var2 = a0Var;
        }
        return this.f13641u;
    }

    private RecyclerView.a0 t(MotionEvent motionEvent) {
        View r10;
        RecyclerView.LayoutManager layoutManager = this.f13638r.getLayoutManager();
        int i10 = this.f13632l;
        if (i10 == -1) {
            return null;
        }
        int findPointerIndex = motionEvent.findPointerIndex(i10);
        float abs = Math.abs(motionEvent.getX(findPointerIndex) - this.f13624d);
        float abs2 = Math.abs(motionEvent.getY(findPointerIndex) - this.f13625e);
        int i11 = this.f13637q;
        if (abs < ((float) i11) && abs2 < ((float) i11)) {
            return null;
        }
        if (abs > abs2 && layoutManager.canScrollHorizontally()) {
            return null;
        }
        if ((abs2 <= abs || !layoutManager.canScrollVertically()) && (r10 = r(motionEvent)) != null) {
            return this.f13638r.getChildViewHolder(r10);
        }
        return null;
    }

    private void u(float[] fArr) {
        if ((this.f13635o & 12) != 0) {
            fArr[0] = (this.f13630j + this.f13628h) - ((float) this.f13623c.f13134a.getLeft());
        } else {
            fArr[0] = this.f13623c.f13134a.getTranslationX();
        }
        if ((this.f13635o & 3) != 0) {
            fArr[1] = (this.f13631k + this.f13629i) - ((float) this.f13623c.f13134a.getTop());
        } else {
            fArr[1] = this.f13623c.f13134a.getTranslationY();
        }
    }

    private static boolean w(View view, float f10, float f11, float f12, float f13) {
        return f10 >= f12 && f10 <= f12 + ((float) view.getWidth()) && f11 >= f13 && f11 <= f13 + ((float) view.getHeight());
    }

    /* access modifiers changed from: package-private */
    public void B(View view) {
        if (view == this.f13644x) {
            this.f13644x = null;
            if (this.f13643w != null) {
                this.f13638r.setChildDrawingOrderCallback((RecyclerView.j) null);
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00c1, code lost:
        if (r1 > 0) goto L_0x00c5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0100 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x010c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean C() {
        /*
            r16 = this;
            r0 = r16
            androidx.recyclerview.widget.RecyclerView$a0 r1 = r0.f13623c
            r2 = 0
            r3 = -9223372036854775808
            if (r1 != 0) goto L_0x000c
            r0.D = r3
            return r2
        L_0x000c:
            long r5 = java.lang.System.currentTimeMillis()
            long r7 = r0.D
            int r1 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x0019
            r7 = 0
            goto L_0x001b
        L_0x0019:
            long r7 = r5 - r7
        L_0x001b:
            androidx.recyclerview.widget.RecyclerView r1 = r0.f13638r
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r1.getLayoutManager()
            android.graphics.Rect r9 = r0.C
            if (r9 != 0) goto L_0x002c
            android.graphics.Rect r9 = new android.graphics.Rect
            r9.<init>()
            r0.C = r9
        L_0x002c:
            androidx.recyclerview.widget.RecyclerView$a0 r9 = r0.f13623c
            android.view.View r9 = r9.f13134a
            android.graphics.Rect r10 = r0.C
            r1.calculateItemDecorationsForChild(r9, r10)
            boolean r9 = r1.canScrollHorizontally()
            r10 = 0
            if (r9 == 0) goto L_0x007d
            float r9 = r0.f13630j
            float r11 = r0.f13628h
            float r9 = r9 + r11
            int r9 = (int) r9
            android.graphics.Rect r11 = r0.C
            int r11 = r11.left
            int r11 = r9 - r11
            androidx.recyclerview.widget.RecyclerView r12 = r0.f13638r
            int r12 = r12.getPaddingLeft()
            int r11 = r11 - r12
            float r12 = r0.f13628h
            int r13 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r13 >= 0) goto L_0x0059
            if (r11 >= 0) goto L_0x0059
            r12 = r11
            goto L_0x007e
        L_0x0059:
            int r11 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r11 <= 0) goto L_0x007d
            androidx.recyclerview.widget.RecyclerView$a0 r11 = r0.f13623c
            android.view.View r11 = r11.f13134a
            int r11 = r11.getWidth()
            int r9 = r9 + r11
            android.graphics.Rect r11 = r0.C
            int r11 = r11.right
            int r9 = r9 + r11
            androidx.recyclerview.widget.RecyclerView r11 = r0.f13638r
            int r11 = r11.getWidth()
            androidx.recyclerview.widget.RecyclerView r12 = r0.f13638r
            int r12 = r12.getPaddingRight()
            int r11 = r11 - r12
            int r9 = r9 - r11
            if (r9 <= 0) goto L_0x007d
            r12 = r9
            goto L_0x007e
        L_0x007d:
            r12 = r2
        L_0x007e:
            boolean r1 = r1.canScrollVertically()
            if (r1 == 0) goto L_0x00c4
            float r1 = r0.f13631k
            float r9 = r0.f13629i
            float r1 = r1 + r9
            int r1 = (int) r1
            android.graphics.Rect r9 = r0.C
            int r9 = r9.top
            int r9 = r1 - r9
            androidx.recyclerview.widget.RecyclerView r11 = r0.f13638r
            int r11 = r11.getPaddingTop()
            int r9 = r9 - r11
            float r11 = r0.f13629i
            int r13 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            if (r13 >= 0) goto L_0x00a1
            if (r9 >= 0) goto L_0x00a1
            r1 = r9
            goto L_0x00c5
        L_0x00a1:
            int r9 = (r11 > r10 ? 1 : (r11 == r10 ? 0 : -1))
            if (r9 <= 0) goto L_0x00c4
            androidx.recyclerview.widget.RecyclerView$a0 r9 = r0.f13623c
            android.view.View r9 = r9.f13134a
            int r9 = r9.getHeight()
            int r1 = r1 + r9
            android.graphics.Rect r9 = r0.C
            int r9 = r9.bottom
            int r1 = r1 + r9
            androidx.recyclerview.widget.RecyclerView r9 = r0.f13638r
            int r9 = r9.getHeight()
            androidx.recyclerview.widget.RecyclerView r10 = r0.f13638r
            int r10 = r10.getPaddingBottom()
            int r9 = r9 - r10
            int r1 = r1 - r9
            if (r1 <= 0) goto L_0x00c4
            goto L_0x00c5
        L_0x00c4:
            r1 = r2
        L_0x00c5:
            if (r12 == 0) goto L_0x00de
            androidx.recyclerview.widget.n$f r9 = r0.f13633m
            androidx.recyclerview.widget.RecyclerView r10 = r0.f13638r
            androidx.recyclerview.widget.RecyclerView$a0 r11 = r0.f13623c
            android.view.View r11 = r11.f13134a
            int r11 = r11.getWidth()
            androidx.recyclerview.widget.RecyclerView r13 = r0.f13638r
            int r13 = r13.getWidth()
            r14 = r7
            int r12 = r9.r(r10, r11, r12, r13, r14)
        L_0x00de:
            r14 = r12
            if (r1 == 0) goto L_0x00fd
            androidx.recyclerview.widget.n$f r9 = r0.f13633m
            androidx.recyclerview.widget.RecyclerView r10 = r0.f13638r
            androidx.recyclerview.widget.RecyclerView$a0 r11 = r0.f13623c
            android.view.View r11 = r11.f13134a
            int r11 = r11.getHeight()
            androidx.recyclerview.widget.RecyclerView r12 = r0.f13638r
            int r13 = r12.getHeight()
            r12 = r1
            r1 = r14
            r14 = r7
            int r7 = r9.r(r10, r11, r12, r13, r14)
            r12 = r1
            r1 = r7
            goto L_0x00fe
        L_0x00fd:
            r12 = r14
        L_0x00fe:
            if (r12 != 0) goto L_0x0106
            if (r1 == 0) goto L_0x0103
            goto L_0x0106
        L_0x0103:
            r0.D = r3
            return r2
        L_0x0106:
            long r7 = r0.D
            int r2 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x010e
            r0.D = r5
        L_0x010e:
            androidx.recyclerview.widget.RecyclerView r2 = r0.f13638r
            r2.scrollBy(r12, r1)
            r1 = 1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.n.C():boolean");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0136  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void D(@androidx.annotation.Nullable androidx.recyclerview.widget.RecyclerView.a0 r24, int r25) {
        /*
            r23 = this;
            r11 = r23
            r12 = r24
            r13 = r25
            androidx.recyclerview.widget.RecyclerView$a0 r0 = r11.f13623c
            if (r12 != r0) goto L_0x000f
            int r0 = r11.f13634n
            if (r13 != r0) goto L_0x000f
            return
        L_0x000f:
            r0 = -9223372036854775808
            r11.D = r0
            int r4 = r11.f13634n
            r14 = 1
            r11.p(r12, r14)
            r11.f13634n = r13
            r15 = 2
            if (r13 != r15) goto L_0x0030
            if (r12 == 0) goto L_0x0028
            android.view.View r0 = r12.f13134a
            r11.f13644x = r0
            r23.j()
            goto L_0x0030
        L_0x0028:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Must pass a ViewHolder when dragging"
            r0.<init>(r1)
            throw r0
        L_0x0030:
            int r0 = r13 * 8
            r10 = 8
            int r0 = r0 + r10
            int r0 = r14 << r0
            int r16 = r0 + -1
            androidx.recyclerview.widget.RecyclerView$a0 r9 = r11.f13623c
            r8 = 0
            if (r9 == 0) goto L_0x00ed
            android.view.View r0 = r9.f13134a
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == 0) goto L_0x00d9
            if (r4 != r15) goto L_0x004a
            r7 = r8
            goto L_0x004f
        L_0x004a:
            int r0 = r11.J(r9)
            r7 = r0
        L_0x004f:
            r23.A()
            r0 = 4
            r1 = 0
            if (r7 == r14) goto L_0x007c
            if (r7 == r15) goto L_0x007c
            if (r7 == r0) goto L_0x0069
            if (r7 == r10) goto L_0x0069
            r2 = 16
            if (r7 == r2) goto L_0x0069
            r2 = 32
            if (r7 == r2) goto L_0x0069
            r17 = r1
            r18 = r17
            goto L_0x008e
        L_0x0069:
            float r2 = r11.f13628h
            float r2 = java.lang.Math.signum(r2)
            androidx.recyclerview.widget.RecyclerView r3 = r11.f13638r
            int r3 = r3.getWidth()
            float r3 = (float) r3
            float r2 = r2 * r3
            r18 = r1
            r17 = r2
            goto L_0x008e
        L_0x007c:
            float r2 = r11.f13629i
            float r2 = java.lang.Math.signum(r2)
            androidx.recyclerview.widget.RecyclerView r3 = r11.f13638r
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r2 = r2 * r3
            r17 = r1
            r18 = r2
        L_0x008e:
            if (r4 != r15) goto L_0x0092
            r6 = r10
            goto L_0x0097
        L_0x0092:
            if (r7 <= 0) goto L_0x0096
            r6 = r15
            goto L_0x0097
        L_0x0096:
            r6 = r0
        L_0x0097:
            float[] r0 = r11.f13622b
            r11.u(r0)
            float[] r0 = r11.f13622b
            r19 = r0[r8]
            r20 = r0[r14]
            androidx.recyclerview.widget.n$c r5 = new androidx.recyclerview.widget.n$c
            r0 = r5
            r1 = r23
            r2 = r9
            r3 = r6
            r14 = r5
            r5 = r19
            r15 = r6
            r6 = r20
            r21 = r7
            r7 = r17
            r8 = r18
            r22 = r9
            r9 = r21
            r21 = r10
            r10 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            androidx.recyclerview.widget.n$f r0 = r11.f13633m
            androidx.recyclerview.widget.RecyclerView r1 = r11.f13638r
            float r2 = r17 - r19
            float r3 = r18 - r20
            long r0 = r0.g(r1, r15, r2, r3)
            r14.b(r0)
            java.util.List<androidx.recyclerview.widget.n$h> r0 = r11.f13636p
            r0.add(r14)
            r14.d()
            r8 = 1
            goto L_0x00e9
        L_0x00d9:
            r0 = r9
            r21 = r10
            android.view.View r1 = r0.f13134a
            r11.B(r1)
            androidx.recyclerview.widget.n$f r1 = r11.f13633m
            androidx.recyclerview.widget.RecyclerView r2 = r11.f13638r
            r1.c(r2, r0)
            r8 = 0
        L_0x00e9:
            r0 = 0
            r11.f13623c = r0
            goto L_0x00f0
        L_0x00ed:
            r21 = r10
            r8 = 0
        L_0x00f0:
            if (r12 == 0) goto L_0x0121
            androidx.recyclerview.widget.n$f r0 = r11.f13633m
            androidx.recyclerview.widget.RecyclerView r1 = r11.f13638r
            int r0 = r0.f(r1, r12)
            r0 = r0 & r16
            int r1 = r11.f13634n
            int r1 = r1 * 8
            int r0 = r0 >> r1
            r11.f13635o = r0
            android.view.View r0 = r12.f13134a
            int r0 = r0.getLeft()
            float r0 = (float) r0
            r11.f13630j = r0
            android.view.View r0 = r12.f13134a
            int r0 = r0.getTop()
            float r0 = (float) r0
            r11.f13631k = r0
            r11.f13623c = r12
            r0 = 2
            if (r13 != r0) goto L_0x0121
            android.view.View r0 = r12.f13134a
            r1 = 0
            r0.performHapticFeedback(r1)
            goto L_0x0122
        L_0x0121:
            r1 = 0
        L_0x0122:
            androidx.recyclerview.widget.RecyclerView r0 = r11.f13638r
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == 0) goto L_0x0134
            androidx.recyclerview.widget.RecyclerView$a0 r2 = r11.f13623c
            if (r2 == 0) goto L_0x0130
            r14 = 1
            goto L_0x0131
        L_0x0130:
            r14 = r1
        L_0x0131:
            r0.requestDisallowInterceptTouchEvent(r14)
        L_0x0134:
            if (r8 != 0) goto L_0x013f
            androidx.recyclerview.widget.RecyclerView r0 = r11.f13638r
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            r0.requestSimpleAnimationsInNextLayout()
        L_0x013f:
            androidx.recyclerview.widget.n$f r0 = r11.f13633m
            androidx.recyclerview.widget.RecyclerView$a0 r1 = r11.f13623c
            int r2 = r11.f13634n
            r0.C(r1, r2)
            androidx.recyclerview.widget.RecyclerView r0 = r11.f13638r
            r0.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.n.D(androidx.recyclerview.widget.RecyclerView$a0, int):void");
    }

    public void F(@NonNull RecyclerView.a0 a0Var) {
        if (!this.f13633m.p(this.f13638r, a0Var)) {
            Log.e(Q, "Start drag has been called but dragging is not enabled");
        } else if (a0Var.f13134a.getParent() != this.f13638r) {
            Log.e(Q, "Start drag has been called with a view holder which is not a child of the RecyclerView which is controlled by this ItemTouchHelper.");
        } else {
            y();
            this.f13629i = 0.0f;
            this.f13628h = 0.0f;
            D(a0Var, 2);
        }
    }

    public void H(@NonNull RecyclerView.a0 a0Var) {
        if (!this.f13633m.q(this.f13638r, a0Var)) {
            Log.e(Q, "Start swipe has been called but swiping is not enabled");
        } else if (a0Var.f13134a.getParent() != this.f13638r) {
            Log.e(Q, "Start swipe has been called with a view holder which is not a child of the RecyclerView controlled by this ItemTouchHelper.");
        } else {
            y();
            this.f13629i = 0.0f;
            this.f13628h = 0.0f;
            D(a0Var, 1);
        }
    }

    /* access modifiers changed from: package-private */
    public void K(MotionEvent motionEvent, int i10, int i11) {
        float x10 = motionEvent.getX(i11);
        float y10 = motionEvent.getY(i11);
        float f10 = x10 - this.f13624d;
        this.f13628h = f10;
        this.f13629i = y10 - this.f13625e;
        if ((i10 & 4) == 0) {
            this.f13628h = Math.max(0.0f, f10);
        }
        if ((i10 & 8) == 0) {
            this.f13628h = Math.min(0.0f, this.f13628h);
        }
        if ((i10 & 1) == 0) {
            this.f13629i = Math.max(0.0f, this.f13629i);
        }
        if ((i10 & 2) == 0) {
            this.f13629i = Math.min(0.0f, this.f13629i);
        }
    }

    public void e(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
        rect.setEmpty();
    }

    public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.x xVar) {
        float f10;
        float f11;
        this.f13645y = -1;
        if (this.f13623c != null) {
            u(this.f13622b);
            float[] fArr = this.f13622b;
            float f12 = fArr[0];
            f10 = fArr[1];
            f11 = f12;
        } else {
            f11 = 0.0f;
            f10 = 0.0f;
        }
        this.f13633m.y(canvas, recyclerView, this.f13623c, this.f13636p, this.f13634n, f11, f10);
    }

    public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.x xVar) {
        float f10;
        float f11;
        if (this.f13623c != null) {
            u(this.f13622b);
            float[] fArr = this.f13622b;
            float f12 = fArr[0];
            f10 = fArr[1];
            f11 = f12;
        } else {
            f11 = 0.0f;
            f10 = 0.0f;
        }
        this.f13633m.z(canvas, recyclerView, this.f13623c, this.f13636p, this.f13634n, f11, f10);
    }

    public void k(@Nullable RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f13638r;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                o();
            }
            this.f13638r = recyclerView;
            if (recyclerView != null) {
                Resources resources = recyclerView.getResources();
                this.f13626f = resources.getDimension(a.c.item_touch_helper_swipe_escape_velocity);
                this.f13627g = resources.getDimension(a.c.item_touch_helper_swipe_escape_max_velocity);
                E();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void m(int i10, MotionEvent motionEvent, int i11) {
        RecyclerView.a0 t10;
        int f10;
        if (this.f13623c == null && i10 == 2 && this.f13634n != 2 && this.f13633m.s() && this.f13638r.getScrollState() != 1 && (t10 = t(motionEvent)) != null && (f10 = (this.f13633m.f(this.f13638r, t10) & 65280) >> 8) != 0) {
            float x10 = motionEvent.getX(i11);
            float y10 = motionEvent.getY(i11);
            float f11 = x10 - this.f13624d;
            float f12 = y10 - this.f13625e;
            float abs = Math.abs(f11);
            float abs2 = Math.abs(f12);
            int i12 = this.f13637q;
            if (abs >= ((float) i12) || abs2 >= ((float) i12)) {
                if (abs > abs2) {
                    if (f11 < 0.0f && (f10 & 4) == 0) {
                        return;
                    }
                    if (f11 > 0.0f && (f10 & 8) == 0) {
                        return;
                    }
                } else if (f12 < 0.0f && (f10 & 1) == 0) {
                    return;
                } else {
                    if (f12 > 0.0f && (f10 & 2) == 0) {
                        return;
                    }
                }
                this.f13629i = 0.0f;
                this.f13628h = 0.0f;
                this.f13632l = motionEvent.getPointerId(0);
                D(t10, 1);
            }
        }
    }

    public void onChildViewAttachedToWindow(@NonNull View view) {
    }

    public void onChildViewDetachedFromWindow(@NonNull View view) {
        B(view);
        RecyclerView.a0 childViewHolder = this.f13638r.getChildViewHolder(view);
        if (childViewHolder != null) {
            RecyclerView.a0 a0Var = this.f13623c;
            if (a0Var == null || childViewHolder != a0Var) {
                p(childViewHolder, false);
                if (this.f13621a.remove(childViewHolder.f13134a)) {
                    this.f13633m.c(this.f13638r, childViewHolder);
                    return;
                }
                return;
            }
            D((RecyclerView.a0) null, 0);
        }
    }

    /* access modifiers changed from: package-private */
    public void p(RecyclerView.a0 a0Var, boolean z10) {
        for (int size = this.f13636p.size() - 1; size >= 0; size--) {
            h hVar = this.f13636p.get(size);
            if (hVar.f13670e == a0Var) {
                hVar.f13677l |= z10;
                if (!hVar.f13678m) {
                    hVar.a();
                }
                this.f13636p.remove(size);
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public h q(MotionEvent motionEvent) {
        if (this.f13636p.isEmpty()) {
            return null;
        }
        View r10 = r(motionEvent);
        for (int size = this.f13636p.size() - 1; size >= 0; size--) {
            h hVar = this.f13636p.get(size);
            if (hVar.f13670e.f13134a == r10) {
                return hVar;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public View r(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        RecyclerView.a0 a0Var = this.f13623c;
        if (a0Var != null) {
            View view = a0Var.f13134a;
            if (w(view, x10, y10, this.f13630j + this.f13628h, this.f13631k + this.f13629i)) {
                return view;
            }
        }
        for (int size = this.f13636p.size() - 1; size >= 0; size--) {
            h hVar = this.f13636p.get(size);
            View view2 = hVar.f13670e.f13134a;
            if (w(view2, x10, y10, hVar.f13675j, hVar.f13676k)) {
                return view2;
            }
        }
        return this.f13638r.findChildViewUnder(x10, y10);
    }

    /* access modifiers changed from: package-private */
    public boolean v() {
        int size = this.f13636p.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.f13636p.get(i10).f13678m) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void x(RecyclerView.a0 a0Var) {
        if (!this.f13638r.isLayoutRequested() && this.f13634n == 2) {
            float k10 = this.f13633m.k(a0Var);
            int i10 = (int) (this.f13630j + this.f13628h);
            int i11 = (int) (this.f13631k + this.f13629i);
            if (((float) Math.abs(i11 - a0Var.f13134a.getTop())) >= ((float) a0Var.f13134a.getHeight()) * k10 || ((float) Math.abs(i10 - a0Var.f13134a.getLeft())) >= ((float) a0Var.f13134a.getWidth()) * k10) {
                List<RecyclerView.a0> s10 = s(a0Var);
                if (s10.size() != 0) {
                    RecyclerView.a0 b10 = this.f13633m.b(a0Var, s10, i10, i11);
                    if (b10 == null) {
                        this.f13641u.clear();
                        this.f13642v.clear();
                        return;
                    }
                    int j10 = b10.j();
                    int j11 = a0Var.j();
                    if (this.f13633m.A(this.f13638r, a0Var, b10)) {
                        this.f13633m.B(this.f13638r, a0Var, j11, b10, j10, i10, i11);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void y() {
        VelocityTracker velocityTracker = this.f13640t;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f13640t = VelocityTracker.obtain();
    }

    /* access modifiers changed from: package-private */
    public void z(h hVar, int i10) {
        this.f13638r.post(new d(hVar, i10));
    }
}

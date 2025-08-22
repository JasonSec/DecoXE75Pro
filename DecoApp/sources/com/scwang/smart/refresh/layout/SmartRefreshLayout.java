package com.scwang.smart.refresh.layout;

import a4.b;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.j1;
import androidx.core.view.m1;
import androidx.core.view.n1;
import com.scwang.smart.refresh.layout.constant.RefreshState;

@SuppressLint({"RestrictedApi"})
public class SmartRefreshLayout extends ViewGroup implements z3.f, m1 {

    /* renamed from: td  reason: collision with root package name */
    protected static b4.b f27900td;

    /* renamed from: ud  reason: collision with root package name */
    protected static b4.c f27901ud;

    /* renamed from: vd  reason: collision with root package name */
    protected static b4.d f27902vd;

    /* renamed from: wd  reason: collision with root package name */
    protected static ViewGroup.MarginLayoutParams f27903wd = new ViewGroup.MarginLayoutParams(-1, -1);
    protected int[] A;
    protected boolean B;
    protected boolean C;
    protected boolean D;
    protected boolean E;
    protected n1 E3;
    protected com.scwang.smart.refresh.layout.constant.a E4;
    protected boolean F;
    protected boolean G;
    protected int G5;
    protected float G6;
    protected boolean H;
    protected boolean I;
    protected boolean J;
    protected boolean K;
    protected boolean L;
    protected boolean M;
    protected int M3;
    protected int M4;
    protected int M5;
    protected boolean O2;
    protected boolean P;
    protected float P7;
    protected float P9;
    protected boolean Q;
    protected boolean S;
    protected com.scwang.smart.refresh.layout.constant.a S4;
    protected float S7;
    protected boolean V1;
    protected int[] V2;
    protected boolean W;

    /* renamed from: a  reason: collision with root package name */
    protected int f27904a;

    /* renamed from: ad  reason: collision with root package name */
    protected Paint f27905ad;

    /* renamed from: b  reason: collision with root package name */
    protected int f27906b;

    /* renamed from: b1  reason: collision with root package name */
    protected boolean f27907b1;

    /* renamed from: b2  reason: collision with root package name */
    protected boolean f27908b2;

    /* renamed from: c  reason: collision with root package name */
    protected int f27909c;

    /* renamed from: cc  reason: collision with root package name */
    protected z3.a f27910cc;

    /* renamed from: d  reason: collision with root package name */
    protected int f27911d;

    /* renamed from: dc  reason: collision with root package name */
    protected z3.a f27912dc;

    /* renamed from: e  reason: collision with root package name */
    protected int f27913e;

    /* renamed from: ed  reason: collision with root package name */
    protected Handler f27914ed;

    /* renamed from: f  reason: collision with root package name */
    protected int f27915f;

    /* renamed from: fd  reason: collision with root package name */
    protected z3.e f27916fd;

    /* renamed from: g  reason: collision with root package name */
    protected int f27917g;

    /* renamed from: gd  reason: collision with root package name */
    protected RefreshState f27918gd;

    /* renamed from: h  reason: collision with root package name */
    protected float f27919h;

    /* renamed from: hd  reason: collision with root package name */
    protected RefreshState f27920hd;

    /* renamed from: i  reason: collision with root package name */
    protected float f27921i;

    /* renamed from: i1  reason: collision with root package name */
    protected boolean f27922i1;

    /* renamed from: i2  reason: collision with root package name */
    protected b4.g f27923i2;

    /* renamed from: id  reason: collision with root package name */
    protected long f27924id;

    /* renamed from: j  reason: collision with root package name */
    protected float f27925j;

    /* renamed from: jd  reason: collision with root package name */
    protected int f27926jd;

    /* renamed from: k  reason: collision with root package name */
    protected float f27927k;

    /* renamed from: kd  reason: collision with root package name */
    protected int f27928kd;

    /* renamed from: l  reason: collision with root package name */
    protected float f27929l;

    /* renamed from: ld  reason: collision with root package name */
    protected boolean f27930ld;

    /* renamed from: m  reason: collision with root package name */
    protected char f27931m;

    /* renamed from: md  reason: collision with root package name */
    protected boolean f27932md;

    /* renamed from: n  reason: collision with root package name */
    protected boolean f27933n;

    /* renamed from: nd  reason: collision with root package name */
    protected boolean f27934nd;

    /* renamed from: o  reason: collision with root package name */
    protected boolean f27935o;

    /* renamed from: od  reason: collision with root package name */
    protected boolean f27936od;

    /* renamed from: p  reason: collision with root package name */
    protected boolean f27937p;

    /* renamed from: pc  reason: collision with root package name */
    protected z3.b f27938pc;

    /* renamed from: pd  reason: collision with root package name */
    protected boolean f27939pd;

    /* renamed from: q  reason: collision with root package name */
    protected int f27940q;

    /* renamed from: qd  reason: collision with root package name */
    protected MotionEvent f27941qd;

    /* renamed from: r  reason: collision with root package name */
    protected int f27942r;

    /* renamed from: rd  reason: collision with root package name */
    protected Runnable f27943rd;

    /* renamed from: s  reason: collision with root package name */
    protected int f27944s;

    /* renamed from: sa  reason: collision with root package name */
    protected float f27945sa;

    /* renamed from: sd  reason: collision with root package name */
    protected ValueAnimator f27946sd;

    /* renamed from: t  reason: collision with root package name */
    protected int f27947t;

    /* renamed from: u  reason: collision with root package name */
    protected int f27948u;

    /* renamed from: v  reason: collision with root package name */
    protected int f27949v;

    /* renamed from: v1  reason: collision with root package name */
    protected boolean f27950v1;

    /* renamed from: v2  reason: collision with root package name */
    protected b4.e f27951v2;

    /* renamed from: w  reason: collision with root package name */
    protected int f27952w;

    /* renamed from: w2  reason: collision with root package name */
    protected b4.f f27953w2;

    /* renamed from: w3  reason: collision with root package name */
    protected j1 f27954w3;

    /* renamed from: x  reason: collision with root package name */
    protected Scroller f27955x;

    /* renamed from: x1  reason: collision with root package name */
    protected boolean f27956x1;

    /* renamed from: x2  reason: collision with root package name */
    protected b4.j f27957x2;

    /* renamed from: y  reason: collision with root package name */
    protected VelocityTracker f27958y;

    /* renamed from: y1  reason: collision with root package name */
    protected boolean f27959y1;

    /* renamed from: y2  reason: collision with root package name */
    protected int f27960y2;

    /* renamed from: z  reason: collision with root package name */
    protected Interpolator f27961z;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f27962a;

        /* JADX WARNING: Can't wrap try/catch for region: R(26:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|26) */
        /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.scwang.smart.refresh.layout.constant.RefreshState[] r0 = com.scwang.smart.refresh.layout.constant.RefreshState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f27962a = r0
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.None     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f27962a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.PullDownToRefresh     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f27962a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.PullUpToLoad     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f27962a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.PullDownCanceled     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f27962a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.PullUpCanceled     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f27962a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.ReleaseToRefresh     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f27962a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.ReleaseToLoad     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f27962a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.ReleaseToTwoLevel     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f27962a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.RefreshReleased     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f27962a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.LoadReleased     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f27962a     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.Refreshing     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f27962a     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.Loading     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.a.<clinit>():void");
        }
    }

    class b extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f27963a;

        b(boolean z10) {
            this.f27963a = z10;
        }

        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.setStateDirectLoading(this.f27963a);
            }
        }
    }

    class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f27965a;

        c(boolean z10) {
            this.f27965a = z10;
        }

        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.f27924id = System.currentTimeMillis();
                SmartRefreshLayout.this.L0(RefreshState.Refreshing);
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                b4.g gVar = smartRefreshLayout.f27923i2;
                if (gVar != null) {
                    if (this.f27965a) {
                        gVar.b(smartRefreshLayout);
                    }
                } else if (smartRefreshLayout.f27953w2 == null) {
                    smartRefreshLayout.i0(3000);
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                z3.a aVar = smartRefreshLayout2.f27910cc;
                if (aVar != null) {
                    float f10 = smartRefreshLayout2.G6;
                    if (f10 < 10.0f) {
                        f10 *= (float) smartRefreshLayout2.M3;
                    }
                    aVar.f(smartRefreshLayout2, smartRefreshLayout2.M3, (int) f10);
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                b4.f fVar = smartRefreshLayout3.f27953w2;
                if (fVar != null && (smartRefreshLayout3.f27910cc instanceof z3.d)) {
                    if (this.f27965a) {
                        fVar.b(smartRefreshLayout3);
                    }
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    float f11 = smartRefreshLayout4.G6;
                    if (f11 < 10.0f) {
                        f11 *= (float) smartRefreshLayout4.M3;
                    }
                    smartRefreshLayout4.f27953w2.j((z3.d) smartRefreshLayout4.f27910cc, smartRefreshLayout4.M3, (int) f11);
                }
            }
        }
    }

    class d extends AnimatorListenerAdapter {
        d() {
        }

        public void onAnimationEnd(Animator animator) {
            RefreshState refreshState;
            RefreshState refreshState2;
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.f27946sd = null;
                if (smartRefreshLayout.f27906b != 0 || (refreshState = smartRefreshLayout.f27918gd) == (refreshState2 = RefreshState.None) || refreshState.isOpening || refreshState.isDragging) {
                    RefreshState refreshState3 = smartRefreshLayout.f27918gd;
                    if (refreshState3 != smartRefreshLayout.f27920hd) {
                        smartRefreshLayout.setViceState(refreshState3);
                        return;
                    }
                    return;
                }
                smartRefreshLayout.L0(refreshState2);
            }
        }
    }

    class e implements ValueAnimator.AnimatorUpdateListener {
        e() {
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SmartRefreshLayout.this.f27916fd.g(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
        }
    }

    class f implements Runnable {
        f() {
        }

        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            b4.e eVar = smartRefreshLayout.f27951v2;
            if (eVar != null) {
                eVar.m(smartRefreshLayout);
            } else if (smartRefreshLayout.f27953w2 == null) {
                smartRefreshLayout.F(2000);
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            b4.f fVar = smartRefreshLayout2.f27953w2;
            if (fVar != null) {
                fVar.m(smartRefreshLayout2);
            }
        }
    }

    class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        int f27970a = 0;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f27971b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Boolean f27972c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f27973d;

        g(int i10, Boolean bool, boolean z10) {
            this.f27971b = i10;
            this.f27972c = bool;
            this.f27973d = z10;
        }

        public void run() {
            int i10 = this.f27970a;
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
            if (i10 == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                RefreshState refreshState = smartRefreshLayout.f27918gd;
                RefreshState refreshState2 = RefreshState.None;
                if (refreshState == refreshState2 && smartRefreshLayout.f27920hd == RefreshState.Refreshing) {
                    smartRefreshLayout.f27920hd = refreshState2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.f27946sd;
                    if (valueAnimator != null && refreshState.isHeader && (refreshState.isDragging || refreshState == RefreshState.RefreshReleased)) {
                        valueAnimator.setDuration(0);
                        SmartRefreshLayout.this.f27946sd.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.f27946sd = null;
                        if (smartRefreshLayout2.f27916fd.c(0) == null) {
                            SmartRefreshLayout.this.L0(refreshState2);
                        } else {
                            SmartRefreshLayout.this.L0(RefreshState.PullDownCanceled);
                        }
                    } else if (!(refreshState != RefreshState.Refreshing || smartRefreshLayout.f27910cc == null || smartRefreshLayout.f27938pc == null)) {
                        this.f27970a = i10 + 1;
                        smartRefreshLayout.f27914ed.postDelayed(this, (long) this.f27971b);
                        SmartRefreshLayout.this.L0(RefreshState.RefreshFinish);
                        if (this.f27972c == Boolean.FALSE) {
                            SmartRefreshLayout.this.a(false);
                        }
                    }
                }
                if (this.f27972c == Boolean.TRUE) {
                    SmartRefreshLayout.this.a(true);
                    return;
                }
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int p10 = smartRefreshLayout3.f27910cc.p(smartRefreshLayout3, this.f27973d);
            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
            b4.f fVar = smartRefreshLayout4.f27953w2;
            if (fVar != null) {
                z3.a aVar = smartRefreshLayout4.f27910cc;
                if (aVar instanceof z3.d) {
                    fVar.c((z3.d) aVar, this.f27973d);
                }
            }
            if (p10 < Integer.MAX_VALUE) {
                SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                if (smartRefreshLayout5.f27933n || smartRefreshLayout5.O2) {
                    long currentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.f27933n) {
                        float f10 = smartRefreshLayout6.f27927k;
                        smartRefreshLayout6.f27921i = f10;
                        smartRefreshLayout6.f27911d = 0;
                        smartRefreshLayout6.f27933n = false;
                        long j10 = currentTimeMillis;
                        boolean unused = SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, j10, 0, smartRefreshLayout6.f27925j, (f10 + ((float) smartRefreshLayout6.f27906b)) - ((float) (smartRefreshLayout6.f27904a * 2)), 0));
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        boolean unused2 = SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, j10, 2, smartRefreshLayout7.f27925j, smartRefreshLayout7.f27927k + ((float) smartRefreshLayout7.f27906b), 0));
                    }
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.O2) {
                        smartRefreshLayout8.f27960y2 = 0;
                        boolean unused3 = SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout8.f27925j, smartRefreshLayout8.f27927k, 0));
                        SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                        smartRefreshLayout9.O2 = false;
                        smartRefreshLayout9.f27911d = 0;
                    }
                }
                SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                int i11 = smartRefreshLayout10.f27906b;
                if (i11 > 0) {
                    ValueAnimator F0 = smartRefreshLayout10.F0(0, p10, smartRefreshLayout10.f27961z, smartRefreshLayout10.f27915f);
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (smartRefreshLayout11.Q) {
                        animatorUpdateListener = smartRefreshLayout11.f27938pc.e(smartRefreshLayout11.f27906b);
                    }
                    if (F0 != null && animatorUpdateListener != null) {
                        F0.addUpdateListener(animatorUpdateListener);
                    }
                } else if (i11 < 0) {
                    smartRefreshLayout10.F0(0, p10, smartRefreshLayout10.f27961z, smartRefreshLayout10.f27915f);
                } else {
                    smartRefreshLayout10.f27916fd.g(0, false);
                    SmartRefreshLayout.this.f27916fd.m(RefreshState.None);
                }
            }
        }
    }

    class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        int f27975a = 0;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f27976b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f27977c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f27978d;

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f27980a;

            /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a$a  reason: collision with other inner class name */
            class C0284a extends AnimatorListenerAdapter {
                C0284a() {
                }

                public void onAnimationEnd(Animator animator) {
                    if (animator == null || animator.getDuration() != 0) {
                        h hVar = h.this;
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        smartRefreshLayout.f27936od = false;
                        if (hVar.f27977c) {
                            smartRefreshLayout.a(true);
                        }
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.f27918gd == RefreshState.LoadFinish) {
                            smartRefreshLayout2.L0(RefreshState.None);
                        }
                    }
                }
            }

            a(int i10) {
                this.f27980a = i10;
            }

            /* JADX WARNING: Removed duplicated region for block: B:27:0x008a  */
            /* JADX WARNING: Removed duplicated region for block: B:28:0x008e  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void run() {
                /*
                    r7 = this;
                    com.scwang.smart.refresh.layout.SmartRefreshLayout$h r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.h.this
                    com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                    boolean r1 = r0.P
                    r2 = 0
                    if (r1 == 0) goto L_0x0025
                    int r1 = r7.f27980a
                    if (r1 >= 0) goto L_0x0025
                    z3.b r1 = r0.f27938pc
                    int r0 = r0.f27906b
                    android.animation.ValueAnimator$AnimatorUpdateListener r0 = r1.e(r0)
                    if (r0 == 0) goto L_0x0026
                    r1 = 2
                    int[] r1 = new int[r1]
                    r1 = {0, 0} // fill-array
                    android.animation.ValueAnimator r1 = android.animation.ValueAnimator.ofInt(r1)
                    r0.onAnimationUpdate(r1)
                    goto L_0x0026
                L_0x0025:
                    r0 = r2
                L_0x0026:
                    com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a$a r1 = new com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a$a
                    r1.<init>()
                    com.scwang.smart.refresh.layout.SmartRefreshLayout$h r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.h.this
                    com.scwang.smart.refresh.layout.SmartRefreshLayout r4 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                    int r5 = r4.f27906b
                    r6 = 0
                    if (r5 <= 0) goto L_0x003b
                L_0x0034:
                    z3.e r0 = r4.f27916fd
                    android.animation.ValueAnimator r0 = r0.c(r6)
                    goto L_0x0088
                L_0x003b:
                    if (r0 != 0) goto L_0x005b
                    if (r5 != 0) goto L_0x0040
                    goto L_0x005b
                L_0x0040:
                    boolean r0 = r3.f27977c
                    if (r0 == 0) goto L_0x0034
                    boolean r0 = r4.H
                    if (r0 == 0) goto L_0x0034
                    int r0 = r4.M4
                    int r3 = -r0
                    if (r5 < r3) goto L_0x0053
                    com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.None
                    r4.L0(r0)
                    goto L_0x0087
                L_0x0053:
                    z3.e r3 = r4.f27916fd
                    int r0 = -r0
                    android.animation.ValueAnimator r0 = r3.c(r0)
                    goto L_0x0088
                L_0x005b:
                    android.animation.ValueAnimator r0 = r4.f27946sd
                    if (r0 == 0) goto L_0x0073
                    r3 = 0
                    r0.setDuration(r3)
                    com.scwang.smart.refresh.layout.SmartRefreshLayout$h r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.h.this
                    com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                    android.animation.ValueAnimator r0 = r0.f27946sd
                    r0.cancel()
                    com.scwang.smart.refresh.layout.SmartRefreshLayout$h r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.h.this
                    com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                    r0.f27946sd = r2
                L_0x0073:
                    com.scwang.smart.refresh.layout.SmartRefreshLayout$h r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.h.this
                    com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                    z3.e r0 = r0.f27916fd
                    r0.g(r6, r6)
                    com.scwang.smart.refresh.layout.SmartRefreshLayout$h r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.h.this
                    com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                    z3.e r0 = r0.f27916fd
                    com.scwang.smart.refresh.layout.constant.RefreshState r3 = com.scwang.smart.refresh.layout.constant.RefreshState.None
                    r0.m(r3)
                L_0x0087:
                    r0 = r2
                L_0x0088:
                    if (r0 == 0) goto L_0x008e
                    r0.addListener(r1)
                    goto L_0x0091
                L_0x008e:
                    r1.onAnimationEnd(r2)
                L_0x0091:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.h.a.run():void");
            }
        }

        h(int i10, boolean z10, boolean z11) {
            this.f27976b = i10;
            this.f27977c = z10;
            this.f27978d = z11;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:44:0x00b0, code lost:
            if (r6.f27938pc.j() != false) goto L_0x00b4;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r19 = this;
                r0 = r19
                int r1 = r0.f27975a
                r2 = 0
                r4 = 1
                r5 = 0
                if (r1 != 0) goto L_0x007a
                com.scwang.smart.refresh.layout.SmartRefreshLayout r6 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r7 = r6.f27918gd
                com.scwang.smart.refresh.layout.constant.RefreshState r8 = com.scwang.smart.refresh.layout.constant.RefreshState.None
                if (r7 != r8) goto L_0x001b
                com.scwang.smart.refresh.layout.constant.RefreshState r9 = r6.f27920hd
                com.scwang.smart.refresh.layout.constant.RefreshState r10 = com.scwang.smart.refresh.layout.constant.RefreshState.Loading
                if (r9 != r10) goto L_0x001b
                r6.f27920hd = r8
                goto L_0x006f
            L_0x001b:
                android.animation.ValueAnimator r9 = r6.f27946sd
                if (r9 == 0) goto L_0x0050
                boolean r10 = r7.isDragging
                if (r10 != 0) goto L_0x0027
                com.scwang.smart.refresh.layout.constant.RefreshState r10 = com.scwang.smart.refresh.layout.constant.RefreshState.LoadReleased
                if (r7 != r10) goto L_0x0050
            L_0x0027:
                boolean r10 = r7.isFooter
                if (r10 == 0) goto L_0x0050
                r9.setDuration(r2)
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                android.animation.ValueAnimator r1 = r1.f27946sd
                r1.cancel()
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                r2 = 0
                r1.f27946sd = r2
                z3.e r1 = r1.f27916fd
                android.animation.ValueAnimator r1 = r1.c(r5)
                if (r1 != 0) goto L_0x0048
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                r1.L0(r8)
                goto L_0x006f
            L_0x0048:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r2 = com.scwang.smart.refresh.layout.constant.RefreshState.PullUpCanceled
                r1.L0(r2)
                goto L_0x006f
            L_0x0050:
                com.scwang.smart.refresh.layout.constant.RefreshState r2 = com.scwang.smart.refresh.layout.constant.RefreshState.Loading
                if (r7 != r2) goto L_0x006f
                z3.a r2 = r6.f27912dc
                if (r2 == 0) goto L_0x006f
                z3.b r2 = r6.f27938pc
                if (r2 == 0) goto L_0x006f
                int r1 = r1 + r4
                r0.f27975a = r1
                android.os.Handler r1 = r6.f27914ed
                int r2 = r0.f27976b
                long r2 = (long) r2
                r1.postDelayed(r0, r2)
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r2 = com.scwang.smart.refresh.layout.constant.RefreshState.LoadFinish
                r1.L0(r2)
                return
            L_0x006f:
                boolean r1 = r0.f27977c
                if (r1 == 0) goto L_0x0148
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                r1.a(r4)
                goto L_0x0148
            L_0x007a:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                z3.a r6 = r1.f27912dc
                boolean r7 = r0.f27978d
                int r1 = r6.p(r1, r7)
                com.scwang.smart.refresh.layout.SmartRefreshLayout r6 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                b4.f r7 = r6.f27953w2
                if (r7 == 0) goto L_0x0097
                z3.a r6 = r6.f27912dc
                boolean r8 = r6 instanceof z3.c
                if (r8 == 0) goto L_0x0097
                z3.c r6 = (z3.c) r6
                boolean r8 = r0.f27978d
                r7.k(r6, r8)
            L_0x0097:
                r6 = 2147483647(0x7fffffff, float:NaN)
                if (r1 >= r6) goto L_0x0148
                boolean r6 = r0.f27977c
                if (r6 == 0) goto L_0x00b3
                com.scwang.smart.refresh.layout.SmartRefreshLayout r6 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                boolean r7 = r6.H
                if (r7 == 0) goto L_0x00b3
                int r7 = r6.f27906b
                if (r7 >= 0) goto L_0x00b3
                z3.b r6 = r6.f27938pc
                boolean r6 = r6.j()
                if (r6 == 0) goto L_0x00b3
                goto L_0x00b4
            L_0x00b3:
                r4 = r5
            L_0x00b4:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r6 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r7 = r6.f27906b
                if (r4 == 0) goto L_0x00c2
                int r4 = r6.M4
                int r4 = -r4
                int r4 = java.lang.Math.max(r7, r4)
                goto L_0x00c3
            L_0x00c2:
                r4 = r5
            L_0x00c3:
                int r7 = r7 - r4
                com.scwang.smart.refresh.layout.SmartRefreshLayout r4 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                boolean r6 = r4.f27933n
                if (r6 != 0) goto L_0x00ce
                boolean r4 = r4.O2
                if (r4 == 0) goto L_0x0135
            L_0x00ce:
                long r16 = java.lang.System.currentTimeMillis()
                com.scwang.smart.refresh.layout.SmartRefreshLayout r4 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                boolean r6 = r4.f27933n
                if (r6 == 0) goto L_0x0116
                float r6 = r4.f27927k
                r4.f27921i = r6
                int r8 = r4.f27906b
                int r8 = r8 - r7
                r4.f27911d = r8
                r4.f27933n = r5
                boolean r8 = r4.G
                if (r8 == 0) goto L_0x00e9
                r8 = r7
                goto L_0x00ea
            L_0x00e9:
                r8 = r5
            L_0x00ea:
                r12 = 0
                float r13 = r4.f27925j
                float r15 = (float) r8
                float r6 = r6 + r15
                int r8 = r4.f27904a
                int r8 = r8 * 2
                float r8 = (float) r8
                float r14 = r6 + r8
                r6 = 0
                r8 = r16
                r10 = r16
                r18 = r15
                r15 = r6
                android.view.MotionEvent r6 = android.view.MotionEvent.obtain(r8, r10, r12, r13, r14, r15)
                boolean unused = com.scwang.smart.refresh.layout.SmartRefreshLayout.super.dispatchTouchEvent(r6)
                com.scwang.smart.refresh.layout.SmartRefreshLayout r4 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                r12 = 2
                float r13 = r4.f27925j
                float r6 = r4.f27927k
                float r14 = r6 + r18
                r15 = 0
                android.view.MotionEvent r6 = android.view.MotionEvent.obtain(r8, r10, r12, r13, r14, r15)
                boolean unused = com.scwang.smart.refresh.layout.SmartRefreshLayout.super.dispatchTouchEvent(r6)
            L_0x0116:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r4 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                boolean r6 = r4.O2
                if (r6 == 0) goto L_0x0135
                r4.f27960y2 = r5
                r12 = 1
                float r13 = r4.f27925j
                float r14 = r4.f27927k
                r15 = 0
                r8 = r16
                r10 = r16
                android.view.MotionEvent r6 = android.view.MotionEvent.obtain(r8, r10, r12, r13, r14, r15)
                boolean unused = com.scwang.smart.refresh.layout.SmartRefreshLayout.super.dispatchTouchEvent(r6)
                com.scwang.smart.refresh.layout.SmartRefreshLayout r4 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                r4.O2 = r5
                r4.f27911d = r5
            L_0x0135:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r4 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                android.os.Handler r4 = r4.f27914ed
                com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a r5 = new com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a
                r5.<init>(r7)
                com.scwang.smart.refresh.layout.SmartRefreshLayout r6 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r6 = r6.f27906b
                if (r6 >= 0) goto L_0x0145
                long r2 = (long) r1
            L_0x0145:
                r4.postDelayed(r5, r2)
            L_0x0148:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.h.run():void");
        }
    }

    class i implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f27983a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f27984b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f27985c;

        class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.f27946sd != null && smartRefreshLayout.f27910cc != null) {
                    smartRefreshLayout.f27916fd.g(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
                }
            }
        }

        class b extends AnimatorListenerAdapter {
            b() {
            }

            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f27946sd = null;
                    if (smartRefreshLayout.f27910cc != null) {
                        RefreshState refreshState = smartRefreshLayout.f27918gd;
                        RefreshState refreshState2 = RefreshState.ReleaseToRefresh;
                        if (refreshState != refreshState2) {
                            smartRefreshLayout.f27916fd.m(refreshState2);
                        }
                        i iVar = i.this;
                        SmartRefreshLayout.this.setStateRefreshing(!iVar.f27985c);
                        return;
                    }
                    smartRefreshLayout.f27916fd.m(RefreshState.None);
                }
            }
        }

        i(float f10, int i10, boolean z10) {
            this.f27983a = f10;
            this.f27984b = i10;
            this.f27985c = z10;
        }

        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f27920hd == RefreshState.Refreshing) {
                ValueAnimator valueAnimator = smartRefreshLayout.f27946sd;
                if (valueAnimator != null) {
                    valueAnimator.setDuration(0);
                    SmartRefreshLayout.this.f27946sd.cancel();
                    SmartRefreshLayout.this.f27946sd = null;
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                smartRefreshLayout2.f27925j = ((float) smartRefreshLayout2.getMeasuredWidth()) / 2.0f;
                SmartRefreshLayout.this.f27916fd.m(RefreshState.PullDownToRefresh);
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                int i10 = smartRefreshLayout3.M3;
                float f10 = i10 == 0 ? smartRefreshLayout3.S7 : (float) i10;
                float f11 = this.f27983a;
                if (f11 < 10.0f) {
                    f11 *= f10;
                }
                smartRefreshLayout3.f27946sd = ValueAnimator.ofInt(new int[]{smartRefreshLayout3.f27906b, (int) f11});
                SmartRefreshLayout.this.f27946sd.setDuration((long) this.f27984b);
                SmartRefreshLayout.this.f27946sd.setInterpolator(new com.scwang.smart.refresh.layout.util.a(com.scwang.smart.refresh.layout.util.a.f28045b));
                SmartRefreshLayout.this.f27946sd.addUpdateListener(new a());
                SmartRefreshLayout.this.f27946sd.addListener(new b());
                SmartRefreshLayout.this.f27946sd.start();
            }
        }
    }

    class j implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f27989a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f27990b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f27991c;

        class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.f27946sd != null && smartRefreshLayout.f27912dc != null) {
                    smartRefreshLayout.f27916fd.g(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
                }
            }
        }

        class b extends AnimatorListenerAdapter {
            b() {
            }

            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.f27946sd = null;
                    if (smartRefreshLayout.f27912dc != null) {
                        RefreshState refreshState = smartRefreshLayout.f27918gd;
                        RefreshState refreshState2 = RefreshState.ReleaseToLoad;
                        if (refreshState != refreshState2) {
                            smartRefreshLayout.f27916fd.m(refreshState2);
                        }
                        j jVar = j.this;
                        SmartRefreshLayout.this.setStateLoading(!jVar.f27991c);
                        return;
                    }
                    smartRefreshLayout.f27916fd.m(RefreshState.None);
                }
            }
        }

        j(float f10, int i10, boolean z10) {
            this.f27989a = f10;
            this.f27990b = i10;
            this.f27991c = z10;
        }

        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f27920hd == RefreshState.Loading) {
                ValueAnimator valueAnimator = smartRefreshLayout.f27946sd;
                if (valueAnimator != null) {
                    valueAnimator.setDuration(0);
                    SmartRefreshLayout.this.f27946sd.cancel();
                    SmartRefreshLayout.this.f27946sd = null;
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                smartRefreshLayout2.f27925j = ((float) smartRefreshLayout2.getMeasuredWidth()) / 2.0f;
                SmartRefreshLayout.this.f27916fd.m(RefreshState.PullUpToLoad);
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                int i10 = smartRefreshLayout3.M4;
                float f10 = i10 == 0 ? smartRefreshLayout3.P9 : (float) i10;
                float f11 = this.f27989a;
                if (f11 < 10.0f) {
                    f11 *= f10;
                }
                smartRefreshLayout3.f27946sd = ValueAnimator.ofInt(new int[]{smartRefreshLayout3.f27906b, -((int) f11)});
                SmartRefreshLayout.this.f27946sd.setDuration((long) this.f27990b);
                SmartRefreshLayout.this.f27946sd.setInterpolator(new com.scwang.smart.refresh.layout.util.a(com.scwang.smart.refresh.layout.util.a.f28045b));
                SmartRefreshLayout.this.f27946sd.addUpdateListener(new a());
                SmartRefreshLayout.this.f27946sd.addListener(new b());
                SmartRefreshLayout.this.f27946sd.start();
            }
        }
    }

    protected class k implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        int f27995a = 0;

        /* renamed from: b  reason: collision with root package name */
        int f27996b = 10;

        /* renamed from: c  reason: collision with root package name */
        int f27997c;

        /* renamed from: d  reason: collision with root package name */
        long f27998d;

        /* renamed from: e  reason: collision with root package name */
        float f27999e = 0.0f;

        /* renamed from: f  reason: collision with root package name */
        float f28000f;

        k(float f10, int i10) {
            this.f28000f = f10;
            this.f27997c = i10;
            this.f27998d = AnimationUtils.currentAnimationTimeMillis();
            SmartRefreshLayout.this.f27914ed.postDelayed(this, (long) this.f27996b);
            SmartRefreshLayout.this.f27916fd.m(f10 > 0.0f ? RefreshState.PullDownToRefresh : RefreshState.PullUpToLoad);
        }

        /* JADX WARNING: Removed duplicated region for block: B:26:0x00be  */
        /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r6 = this;
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                java.lang.Runnable r1 = r0.f27943rd
                if (r1 != r6) goto L_0x00e6
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = r0.f27918gd
                boolean r1 = r1.isFinishing
                if (r1 != 0) goto L_0x00e6
                int r0 = r0.f27906b
                int r0 = java.lang.Math.abs(r0)
                int r1 = r6.f27997c
                int r1 = java.lang.Math.abs(r1)
                if (r0 < r1) goto L_0x0042
                int r0 = r6.f27997c
                if (r0 == 0) goto L_0x0030
                float r0 = r6.f28000f
                double r0 = (double) r0
                int r2 = r6.f27995a
                int r2 = r2 + 1
                r6.f27995a = r2
                int r2 = r2 * 2
                double r2 = (double) r2
                r4 = 4601778099032424448(0x3fdcccccc0000000, double:0.44999998807907104)
                goto L_0x0053
            L_0x0030:
                float r0 = r6.f28000f
                double r0 = (double) r0
                int r2 = r6.f27995a
                int r2 = r2 + 1
                r6.f27995a = r2
                int r2 = r2 * 2
                double r2 = (double) r2
                r4 = 4605831339126554624(0x3feb333340000000, double:0.8500000238418579)
                goto L_0x0053
            L_0x0042:
                float r0 = r6.f28000f
                double r0 = (double) r0
                int r2 = r6.f27995a
                int r2 = r2 + 1
                r6.f27995a = r2
                int r2 = r2 * 2
                double r2 = (double) r2
                r4 = 4606732058729906176(0x3fee666660000000, double:0.949999988079071)
            L_0x0053:
                double r2 = java.lang.Math.pow(r4, r2)
                double r0 = r0 * r2
                float r0 = (float) r0
                r6.f28000f = r0
                long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
                long r2 = r6.f27998d
                long r2 = r0 - r2
                float r2 = (float) r2
                r3 = 1065353216(0x3f800000, float:1.0)
                float r2 = r2 * r3
                r4 = 1148846080(0x447a0000, float:1000.0)
                float r2 = r2 / r4
                float r4 = r6.f28000f
                float r4 = r4 * r2
                float r2 = java.lang.Math.abs(r4)
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 < 0) goto L_0x008c
                r6.f27998d = r0
                float r0 = r6.f27999e
                float r0 = r0 + r4
                r6.f27999e = r0
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                r1.K0(r0)
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                android.os.Handler r0 = r0.f27914ed
                int r1 = r6.f27996b
                long r1 = (long) r1
                r0.postDelayed(r6, r1)
                goto L_0x00e6
            L_0x008c:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = r0.f27920hd
                boolean r2 = r1.isDragging
                if (r2 == 0) goto L_0x00a0
                boolean r3 = r1.isHeader
                if (r3 == 0) goto L_0x00a0
                z3.e r0 = r0.f27916fd
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.PullDownCanceled
            L_0x009c:
                r0.m(r1)
                goto L_0x00ab
            L_0x00a0:
                if (r2 == 0) goto L_0x00ab
                boolean r1 = r1.isFooter
                if (r1 == 0) goto L_0x00ab
                z3.e r0 = r0.f27916fd
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.PullUpCanceled
                goto L_0x009c
            L_0x00ab:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                r1 = 0
                r0.f27943rd = r1
                int r0 = r0.f27906b
                int r0 = java.lang.Math.abs(r0)
                int r1 = r6.f27997c
                int r1 = java.lang.Math.abs(r1)
                if (r0 < r1) goto L_0x00e6
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r0 = r0.f27906b
                int r1 = r6.f27997c
                int r0 = r0 - r1
                int r0 = java.lang.Math.abs(r0)
                float r0 = com.scwang.smart.refresh.layout.util.a.i(r0)
                int r0 = (int) r0
                r1 = 30
                int r0 = java.lang.Math.max(r0, r1)
                r1 = 100
                int r0 = java.lang.Math.min(r0, r1)
                int r0 = r0 * 10
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r2 = r6.f27997c
                r3 = 0
                android.view.animation.Interpolator r4 = r1.f27961z
                r1.F0(r2, r3, r4, r0)
            L_0x00e6:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.k.run():void");
        }
    }

    protected class l implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        int f28002a;

        /* renamed from: b  reason: collision with root package name */
        int f28003b = 0;

        /* renamed from: c  reason: collision with root package name */
        int f28004c = 10;

        /* renamed from: d  reason: collision with root package name */
        float f28005d;

        /* renamed from: e  reason: collision with root package name */
        float f28006e = 0.98f;

        /* renamed from: f  reason: collision with root package name */
        long f28007f = 0;

        /* renamed from: g  reason: collision with root package name */
        long f28008g = AnimationUtils.currentAnimationTimeMillis();

        l(float f10) {
            this.f28005d = f10;
            this.f28002a = SmartRefreshLayout.this.f27906b;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0049, code lost:
            if (r0.f27906b >= (-r0.M4)) goto L_0x004b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x0057, code lost:
            if (r0.f27906b > r0.M3) goto L_0x0059;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Runnable a() {
            /*
                r11 = this;
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = r0.f27918gd
                boolean r2 = r1.isFinishing
                r3 = 0
                if (r2 == 0) goto L_0x000a
                return r3
            L_0x000a:
                int r2 = r0.f27906b
                if (r2 == 0) goto L_0x00a7
                boolean r1 = r1.isOpening
                if (r1 != 0) goto L_0x0026
                boolean r1 = r0.f27950v1
                if (r1 == 0) goto L_0x0059
                boolean r1 = r0.H
                if (r1 == 0) goto L_0x0059
                boolean r1 = r0.f27956x1
                if (r1 == 0) goto L_0x0059
                boolean r1 = r0.C
                boolean r0 = r0.I0(r1)
                if (r0 == 0) goto L_0x0059
            L_0x0026:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = r0.f27918gd
                com.scwang.smart.refresh.layout.constant.RefreshState r2 = com.scwang.smart.refresh.layout.constant.RefreshState.Loading
                if (r1 == r2) goto L_0x0042
                boolean r1 = r0.f27950v1
                if (r1 == 0) goto L_0x004b
                boolean r1 = r0.H
                if (r1 == 0) goto L_0x004b
                boolean r1 = r0.f27956x1
                if (r1 == 0) goto L_0x004b
                boolean r1 = r0.C
                boolean r0 = r0.I0(r1)
                if (r0 == 0) goto L_0x004b
            L_0x0042:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r1 = r0.f27906b
                int r0 = r0.M4
                int r0 = -r0
                if (r1 < r0) goto L_0x0059
            L_0x004b:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = r0.f27918gd
                com.scwang.smart.refresh.layout.constant.RefreshState r2 = com.scwang.smart.refresh.layout.constant.RefreshState.Refreshing
                if (r1 != r2) goto L_0x00a7
                int r1 = r0.f27906b
                int r0 = r0.M3
                if (r1 <= r0) goto L_0x00a7
            L_0x0059:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r0 = r0.f27906b
                float r1 = r11.f28005d
                r2 = 0
                r4 = r0
            L_0x0061:
                int r5 = r0 * r4
                if (r5 <= 0) goto L_0x00a7
                double r5 = (double) r1
                float r1 = r11.f28006e
                double r7 = (double) r1
                int r2 = r2 + 1
                int r1 = r11.f28004c
                int r1 = r1 * r2
                float r1 = (float) r1
                r9 = 1092616192(0x41200000, float:10.0)
                float r1 = r1 / r9
                double r9 = (double) r1
                double r7 = java.lang.Math.pow(r7, r9)
                double r5 = r5 * r7
                float r1 = (float) r5
                int r5 = r11.f28004c
                float r5 = (float) r5
                r6 = 1065353216(0x3f800000, float:1.0)
                float r5 = r5 * r6
                r7 = 1148846080(0x447a0000, float:1000.0)
                float r5 = r5 / r7
                float r5 = r5 * r1
                float r7 = java.lang.Math.abs(r5)
                int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
                if (r6 >= 0) goto L_0x00a3
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = r0.f27918gd
                boolean r2 = r1.isOpening
                if (r2 == 0) goto L_0x00a2
                com.scwang.smart.refresh.layout.constant.RefreshState r2 = com.scwang.smart.refresh.layout.constant.RefreshState.Refreshing
                if (r1 != r2) goto L_0x009b
                int r5 = r0.M3
                if (r4 > r5) goto L_0x00a2
            L_0x009b:
                if (r1 == r2) goto L_0x00a7
                int r0 = r0.M4
                int r0 = -r0
                if (r4 >= r0) goto L_0x00a7
            L_0x00a2:
                return r3
            L_0x00a3:
                float r4 = (float) r4
                float r4 = r4 + r5
                int r4 = (int) r4
                goto L_0x0061
            L_0x00a7:
                long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
                r11.f28007f = r0
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                android.os.Handler r0 = r0.f27914ed
                int r1 = r11.f28004c
                long r1 = (long) r1
                r0.postDelayed(r11, r1)
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.l.a():java.lang.Runnable");
        }

        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f27943rd == this && !smartRefreshLayout.f27918gd.isFinishing) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float pow = (float) (((double) this.f28005d) * Math.pow((double) this.f28006e, (double) (((float) (currentAnimationTimeMillis - this.f28007f)) / (1000.0f / ((float) this.f28004c)))));
                this.f28005d = pow;
                float f10 = pow * ((((float) (currentAnimationTimeMillis - this.f28008g)) * 1.0f) / 1000.0f);
                if (Math.abs(f10) > 1.0f) {
                    this.f28008g = currentAnimationTimeMillis;
                    int i10 = (int) (((float) this.f28002a) + f10);
                    this.f28002a = i10;
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (smartRefreshLayout2.f27906b * i10 > 0) {
                        smartRefreshLayout2.f27916fd.g(i10, true);
                        SmartRefreshLayout.this.f27914ed.postDelayed(this, (long) this.f28004c);
                        return;
                    }
                    smartRefreshLayout2.f27943rd = null;
                    smartRefreshLayout2.f27916fd.g(0, true);
                    com.scwang.smart.refresh.layout.util.a.d(SmartRefreshLayout.this.f27938pc.g(), (int) (-this.f28005d));
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.f27936od && f10 > 0.0f) {
                        smartRefreshLayout3.f27936od = false;
                        return;
                    }
                    return;
                }
                SmartRefreshLayout.this.f27943rd = null;
            }
        }
    }

    public static class m extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public int f28010a = 0;

        /* renamed from: b  reason: collision with root package name */
        public com.scwang.smart.refresh.layout.constant.b f28011b = null;

        public m(int i10, int i11) {
            super(i10, i11);
        }

        public m(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.e.SmartRefreshLayout_Layout);
            this.f28010a = obtainStyledAttributes.getColor(b.e.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.f28010a);
            int i10 = b.e.SmartRefreshLayout_Layout_layout_srlSpinnerStyle;
            if (obtainStyledAttributes.hasValue(i10)) {
                this.f28011b = com.scwang.smart.refresh.layout.constant.b.f28034i[obtainStyledAttributes.getInt(i10, com.scwang.smart.refresh.layout.constant.b.f28029d.f28035a)];
            }
            obtainStyledAttributes.recycle();
        }
    }

    public class n implements z3.e {

        class a extends AnimatorListenerAdapter {
            a() {
            }

            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout.this.f27916fd.m(RefreshState.TwoLevel);
                }
            }
        }

        public n() {
        }

        public z3.e a(float f10) {
            SmartRefreshLayout.this.f27945sa = f10;
            return this;
        }

        public z3.e b() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f27918gd == RefreshState.TwoLevel) {
                smartRefreshLayout.f27916fd.m(RefreshState.TwoLevelFinish);
                if (SmartRefreshLayout.this.f27906b == 0) {
                    g(0, false);
                    SmartRefreshLayout.this.L0(RefreshState.None);
                } else {
                    c(0).setDuration((long) SmartRefreshLayout.this.f27913e);
                }
            }
            return this;
        }

        public ValueAnimator c(int i10) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.F0(i10, 0, smartRefreshLayout.f27961z, smartRefreshLayout.f27915f);
        }

        public z3.e d(int i10) {
            SmartRefreshLayout.this.f27913e = i10;
            return this;
        }

        public z3.e e(@NonNull z3.a aVar, int i10) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.f27905ad == null && i10 != 0) {
                smartRefreshLayout.f27905ad = new Paint();
            }
            if (aVar.equals(SmartRefreshLayout.this.f27910cc)) {
                SmartRefreshLayout.this.f27926jd = i10;
            } else if (aVar.equals(SmartRefreshLayout.this.f27912dc)) {
                SmartRefreshLayout.this.f27928kd = i10;
            }
            return this;
        }

        public z3.e f(boolean z10) {
            if (z10) {
                a aVar = new a();
                ValueAnimator c10 = c(SmartRefreshLayout.this.getMeasuredHeight());
                if (c10 != null) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    if (c10 == smartRefreshLayout.f27946sd) {
                        c10.setDuration((long) smartRefreshLayout.f27913e);
                        c10.addListener(aVar);
                    }
                }
                aVar.onAnimationEnd((Animator) null);
            } else if (c(0) == null) {
                SmartRefreshLayout.this.L0(RefreshState.None);
            }
            return this;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:73:0x00f7, code lost:
            r3 = r3.f27910cc;
         */
        /* JADX WARNING: Removed duplicated region for block: B:51:0x009b  */
        /* JADX WARNING: Removed duplicated region for block: B:58:0x00b0  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public z3.e g(int r19, boolean r20) {
            /*
                r18 = this;
                r0 = r18
                r1 = r19
                com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r3 = r2.f27906b
                if (r3 != r1) goto L_0x0021
                z3.a r2 = r2.f27910cc
                if (r2 == 0) goto L_0x0014
                boolean r2 = r2.n()
                if (r2 != 0) goto L_0x0021
            L_0x0014:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                z3.a r2 = r2.f27912dc
                if (r2 == 0) goto L_0x0020
                boolean r2 = r2.n()
                if (r2 != 0) goto L_0x0021
            L_0x0020:
                return r0
            L_0x0021:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r9 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r10 = r9.f27906b
                r9.f27906b = r1
                r11 = 1092616192(0x41200000, float:10.0)
                if (r20 == 0) goto L_0x007d
                com.scwang.smart.refresh.layout.constant.RefreshState r2 = r9.f27920hd
                boolean r3 = r2.isDragging
                if (r3 != 0) goto L_0x0035
                boolean r2 = r2.isOpening
                if (r2 == 0) goto L_0x007d
            L_0x0035:
                float r2 = (float) r1
                float r3 = r9.S7
                int r4 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
                if (r4 >= 0) goto L_0x0040
                int r4 = r9.M3
                float r4 = (float) r4
                float r3 = r3 * r4
            L_0x0040:
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 <= 0) goto L_0x0052
                com.scwang.smart.refresh.layout.constant.RefreshState r2 = r9.f27918gd
                com.scwang.smart.refresh.layout.constant.RefreshState r3 = com.scwang.smart.refresh.layout.constant.RefreshState.ReleaseToTwoLevel
                if (r2 == r3) goto L_0x007d
                z3.e r2 = r9.f27916fd
                com.scwang.smart.refresh.layout.constant.RefreshState r3 = com.scwang.smart.refresh.layout.constant.RefreshState.ReleaseToRefresh
            L_0x004e:
                r2.m(r3)
                goto L_0x007d
            L_0x0052:
                int r2 = -r1
                float r2 = (float) r2
                float r3 = r9.P9
                int r4 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
                if (r4 >= 0) goto L_0x005e
                int r4 = r9.M4
                float r4 = (float) r4
                float r3 = r3 * r4
            L_0x005e:
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 <= 0) goto L_0x006b
                boolean r2 = r9.f27950v1
                if (r2 != 0) goto L_0x006b
                z3.e r2 = r9.f27916fd
                com.scwang.smart.refresh.layout.constant.RefreshState r3 = com.scwang.smart.refresh.layout.constant.RefreshState.ReleaseToLoad
                goto L_0x004e
            L_0x006b:
                if (r1 >= 0) goto L_0x0076
                boolean r2 = r9.f27950v1
                if (r2 != 0) goto L_0x0076
                z3.e r2 = r9.f27916fd
                com.scwang.smart.refresh.layout.constant.RefreshState r3 = com.scwang.smart.refresh.layout.constant.RefreshState.PullUpToLoad
                goto L_0x004e
            L_0x0076:
                if (r1 <= 0) goto L_0x007d
                z3.e r2 = r9.f27916fd
                com.scwang.smart.refresh.layout.constant.RefreshState r3 = com.scwang.smart.refresh.layout.constant.RefreshState.PullDownToRefresh
                goto L_0x004e
            L_0x007d:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                z3.b r3 = r2.f27938pc
                r13 = 0
                if (r3 == 0) goto L_0x0142
                if (r1 < 0) goto L_0x0097
                boolean r3 = r2.F
                z3.a r4 = r2.f27910cc
                boolean r2 = r2.J0(r3, r4)
                if (r2 == 0) goto L_0x0093
                r2 = r1
            L_0x0091:
                r3 = 1
                goto L_0x0099
            L_0x0093:
                if (r10 >= 0) goto L_0x0097
                r2 = r13
                goto L_0x0091
            L_0x0097:
                r2 = r13
                r3 = r2
            L_0x0099:
                if (r1 > 0) goto L_0x00ae
                com.scwang.smart.refresh.layout.SmartRefreshLayout r4 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                boolean r5 = r4.G
                z3.a r6 = r4.f27912dc
                boolean r4 = r4.J0(r5, r6)
                if (r4 == 0) goto L_0x00aa
                r2 = r1
            L_0x00a8:
                r3 = 1
                goto L_0x00ae
            L_0x00aa:
                if (r10 <= 0) goto L_0x00ae
                r2 = r13
                goto L_0x00a8
            L_0x00ae:
                if (r3 == 0) goto L_0x0142
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                z3.b r4 = r3.f27938pc
                int r5 = r3.f27944s
                int r3 = r3.f27947t
                r4.i(r2, r5, r3)
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                boolean r4 = r3.f27950v1
                if (r4 == 0) goto L_0x00f1
                boolean r4 = r3.f27956x1
                if (r4 == 0) goto L_0x00f1
                boolean r4 = r3.H
                if (r4 == 0) goto L_0x00f1
                z3.a r3 = r3.f27912dc
                boolean r4 = r3 instanceof z3.c
                if (r4 == 0) goto L_0x00f1
                com.scwang.smart.refresh.layout.constant.b r3 = r3.getSpinnerStyle()
                com.scwang.smart.refresh.layout.constant.b r4 = com.scwang.smart.refresh.layout.constant.b.f28029d
                if (r3 != r4) goto L_0x00f1
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                boolean r4 = r3.C
                boolean r3 = r3.I0(r4)
                if (r3 == 0) goto L_0x00f1
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                z3.a r3 = r3.f27912dc
                android.view.View r3 = r3.getView()
                int r4 = java.lang.Math.max(r13, r2)
                float r4 = (float) r4
                r3.setTranslationY(r4)
            L_0x00f1:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                boolean r4 = r3.D
                if (r4 == 0) goto L_0x0105
                z3.a r3 = r3.f27910cc
                if (r3 == 0) goto L_0x0105
                com.scwang.smart.refresh.layout.constant.b r3 = r3.getSpinnerStyle()
                com.scwang.smart.refresh.layout.constant.b r4 = com.scwang.smart.refresh.layout.constant.b.f28031f
                if (r3 != r4) goto L_0x0105
                r3 = 1
                goto L_0x0106
            L_0x0105:
                r3 = r13
            L_0x0106:
                if (r3 != 0) goto L_0x0111
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r3 = r3.f27926jd
                if (r3 == 0) goto L_0x010f
                goto L_0x0111
            L_0x010f:
                r3 = r13
                goto L_0x0112
            L_0x0111:
                r3 = 1
            L_0x0112:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r4 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                boolean r5 = r4.E
                if (r5 == 0) goto L_0x0126
                z3.a r4 = r4.f27912dc
                if (r4 == 0) goto L_0x0126
                com.scwang.smart.refresh.layout.constant.b r4 = r4.getSpinnerStyle()
                com.scwang.smart.refresh.layout.constant.b r5 = com.scwang.smart.refresh.layout.constant.b.f28031f
                if (r4 != r5) goto L_0x0126
                r4 = 1
                goto L_0x0127
            L_0x0126:
                r4 = r13
            L_0x0127:
                if (r4 != 0) goto L_0x0132
                com.scwang.smart.refresh.layout.SmartRefreshLayout r4 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r4 = r4.f27928kd
                if (r4 == 0) goto L_0x0130
                goto L_0x0132
            L_0x0130:
                r4 = r13
                goto L_0x0133
            L_0x0132:
                r4 = 1
            L_0x0133:
                if (r3 == 0) goto L_0x0139
                if (r2 >= 0) goto L_0x013f
                if (r10 > 0) goto L_0x013f
            L_0x0139:
                if (r4 == 0) goto L_0x0142
                if (r2 <= 0) goto L_0x013f
                if (r10 >= 0) goto L_0x0142
            L_0x013f:
                r9.invalidate()
            L_0x0142:
                r14 = 1065353216(0x3f800000, float:1.0)
                r15 = 1073741824(0x40000000, float:2.0)
                if (r1 >= 0) goto L_0x014a
                if (r10 <= 0) goto L_0x026b
            L_0x014a:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                z3.a r2 = r2.f27910cc
                if (r2 == 0) goto L_0x026b
                int r8 = java.lang.Math.max(r1, r13)
                com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r7 = r2.M3
                float r3 = r2.G6
                int r4 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
                if (r4 >= 0) goto L_0x0160
                float r4 = (float) r7
                float r3 = r3 * r4
            L_0x0160:
                int r6 = (int) r3
                float r3 = (float) r8
                float r3 = r3 * r14
                float r4 = r2.S7
                int r5 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
                if (r5 >= 0) goto L_0x016b
                float r5 = (float) r7
                float r4 = r4 * r5
            L_0x016b:
                float r16 = r3 / r4
                boolean r3 = r2.B
                boolean r2 = r2.I0(r3)
                if (r2 != 0) goto L_0x0185
                com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r2 = r2.f27918gd
                com.scwang.smart.refresh.layout.constant.RefreshState r3 = com.scwang.smart.refresh.layout.constant.RefreshState.RefreshFinish
                if (r2 != r3) goto L_0x0180
                if (r20 != 0) goto L_0x0180
                goto L_0x0185
            L_0x0180:
                r12 = r6
                r17 = r7
                goto L_0x024b
            L_0x0185:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r3 = r2.f27906b
                if (r10 == r3) goto L_0x0223
                z3.a r2 = r2.f27910cc
                com.scwang.smart.refresh.layout.constant.b r2 = r2.getSpinnerStyle()
                com.scwang.smart.refresh.layout.constant.b r3 = com.scwang.smart.refresh.layout.constant.b.f28029d
                if (r2 != r3) goto L_0x01bd
                com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                z3.a r2 = r2.f27910cc
                android.view.View r2 = r2.getView()
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r3 = r3.f27906b
                float r3 = (float) r3
                r2.setTranslationY(r3)
                com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r3 = r2.f27926jd
                if (r3 == 0) goto L_0x0211
                android.graphics.Paint r3 = r2.f27905ad
                if (r3 == 0) goto L_0x0211
                boolean r3 = r2.F
                z3.a r4 = r2.f27910cc
                boolean r2 = r2.J0(r3, r4)
                if (r2 != 0) goto L_0x0211
                r9.invalidate()
                goto L_0x0211
            L_0x01bd:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                z3.a r2 = r2.f27910cc
                com.scwang.smart.refresh.layout.constant.b r2 = r2.getSpinnerStyle()
                boolean r2 = r2.f28037c
                if (r2 == 0) goto L_0x0211
                com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                z3.a r2 = r2.f27910cc
                android.view.View r2 = r2.getView()
                android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
                boolean r4 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
                if (r4 == 0) goto L_0x01dc
                android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
                goto L_0x01de
            L_0x01dc:
                android.view.ViewGroup$MarginLayoutParams r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.f27903wd
            L_0x01de:
                int r4 = r2.getMeasuredWidth()
                int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r15)
                com.scwang.smart.refresh.layout.SmartRefreshLayout r5 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r5 = r5.f27906b
                int r12 = r3.bottomMargin
                int r5 = r5 - r12
                int r12 = r3.topMargin
                int r5 = r5 - r12
                int r5 = java.lang.Math.max(r5, r13)
                int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r15)
                r2.measure(r4, r5)
                int r4 = r3.leftMargin
                int r3 = r3.topMargin
                com.scwang.smart.refresh.layout.SmartRefreshLayout r5 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r5 = r5.G5
                int r3 = r3 + r5
                int r5 = r2.getMeasuredWidth()
                int r5 = r5 + r4
                int r12 = r2.getMeasuredHeight()
                int r12 = r12 + r3
                r2.layout(r4, r3, r5, r12)
            L_0x0211:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                z3.a r2 = r2.f27910cc
                r3 = r20
                r4 = r16
                r5 = r8
                r12 = r6
                r6 = r7
                r17 = r7
                r7 = r12
                r2.q(r3, r4, r5, r6, r7)
                goto L_0x0226
            L_0x0223:
                r12 = r6
                r17 = r7
            L_0x0226:
                if (r20 == 0) goto L_0x024b
                com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                z3.a r2 = r2.f27910cc
                boolean r2 = r2.n()
                if (r2 == 0) goto L_0x024b
                com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                float r2 = r2.f27925j
                int r2 = (int) r2
                int r3 = r9.getWidth()
                com.scwang.smart.refresh.layout.SmartRefreshLayout r4 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                float r5 = r4.f27925j
                if (r3 != 0) goto L_0x0243
                r6 = 1
                goto L_0x0244
            L_0x0243:
                r6 = r3
            L_0x0244:
                float r6 = (float) r6
                float r5 = r5 / r6
                z3.a r4 = r4.f27910cc
                r4.l(r5, r2, r3)
            L_0x024b:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r3 = r2.f27906b
                if (r10 == r3) goto L_0x026b
                b4.f r3 = r2.f27953w2
                if (r3 == 0) goto L_0x026b
                z3.a r2 = r2.f27910cc
                boolean r4 = r2 instanceof z3.d
                if (r4 == 0) goto L_0x026b
                r4 = r2
                z3.d r4 = (z3.d) r4
                r2 = r3
                r3 = r4
                r4 = r20
                r5 = r16
                r6 = r8
                r7 = r17
                r8 = r12
                r2.e(r3, r4, r5, r6, r7, r8)
            L_0x026b:
                if (r1 <= 0) goto L_0x026f
                if (r10 >= 0) goto L_0x0388
            L_0x026f:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                z3.a r2 = r2.f27912dc
                if (r2 == 0) goto L_0x0388
                int r1 = java.lang.Math.min(r1, r13)
                int r7 = -r1
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r8 = r1.M4
                float r2 = r1.P7
                int r3 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
                if (r3 >= 0) goto L_0x0286
                float r3 = (float) r8
                float r2 = r2 * r3
            L_0x0286:
                int r12 = (int) r2
                float r2 = (float) r7
                float r2 = r2 * r14
                float r3 = r1.P9
                int r4 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
                if (r4 >= 0) goto L_0x0291
                float r4 = (float) r8
                float r3 = r3 * r4
            L_0x0291:
                float r11 = r2 / r3
                boolean r2 = r1.C
                boolean r1 = r1.I0(r2)
                if (r1 != 0) goto L_0x02a5
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = r1.f27918gd
                com.scwang.smart.refresh.layout.constant.RefreshState r2 = com.scwang.smart.refresh.layout.constant.RefreshState.LoadFinish
                if (r1 != r2) goto L_0x036a
                if (r20 != 0) goto L_0x036a
            L_0x02a5:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r2 = r1.f27906b
                if (r10 == r2) goto L_0x0345
                z3.a r1 = r1.f27912dc
                com.scwang.smart.refresh.layout.constant.b r1 = r1.getSpinnerStyle()
                com.scwang.smart.refresh.layout.constant.b r2 = com.scwang.smart.refresh.layout.constant.b.f28029d
                if (r1 != r2) goto L_0x02dd
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                z3.a r1 = r1.f27912dc
                android.view.View r1 = r1.getView()
                com.scwang.smart.refresh.layout.SmartRefreshLayout r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r2 = r2.f27906b
                float r2 = (float) r2
                r1.setTranslationY(r2)
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r2 = r1.f27928kd
                if (r2 == 0) goto L_0x0338
                android.graphics.Paint r2 = r1.f27905ad
                if (r2 == 0) goto L_0x0338
                boolean r2 = r1.G
                z3.a r3 = r1.f27912dc
                boolean r1 = r1.J0(r2, r3)
                if (r1 != 0) goto L_0x0338
                r9.invalidate()
                goto L_0x0338
            L_0x02dd:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                z3.a r1 = r1.f27912dc
                com.scwang.smart.refresh.layout.constant.b r1 = r1.getSpinnerStyle()
                boolean r1 = r1.f28037c
                if (r1 == 0) goto L_0x0338
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                z3.a r1 = r1.f27912dc
                android.view.View r1 = r1.getView()
                android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
                boolean r3 = r2 instanceof android.view.ViewGroup.MarginLayoutParams
                if (r3 == 0) goto L_0x02fc
                android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
                goto L_0x02fe
            L_0x02fc:
                android.view.ViewGroup$MarginLayoutParams r2 = com.scwang.smart.refresh.layout.SmartRefreshLayout.f27903wd
            L_0x02fe:
                int r3 = r1.getMeasuredWidth()
                int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r15)
                com.scwang.smart.refresh.layout.SmartRefreshLayout r4 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r4 = r4.f27906b
                int r4 = -r4
                int r5 = r2.bottomMargin
                int r4 = r4 - r5
                int r5 = r2.topMargin
                int r4 = r4 - r5
                int r4 = java.lang.Math.max(r4, r13)
                int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r15)
                r1.measure(r3, r4)
                int r3 = r2.leftMargin
                int r2 = r2.topMargin
                int r4 = r9.getMeasuredHeight()
                int r2 = r2 + r4
                com.scwang.smart.refresh.layout.SmartRefreshLayout r4 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r4 = r4.M5
                int r2 = r2 - r4
                int r4 = r1.getMeasuredHeight()
                int r4 = r2 - r4
                int r5 = r1.getMeasuredWidth()
                int r5 = r5 + r3
                r1.layout(r3, r4, r5, r2)
            L_0x0338:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                z3.a r1 = r1.f27912dc
                r2 = r20
                r3 = r11
                r4 = r7
                r5 = r8
                r6 = r12
                r1.q(r2, r3, r4, r5, r6)
            L_0x0345:
                if (r20 == 0) goto L_0x036a
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                z3.a r1 = r1.f27912dc
                boolean r1 = r1.n()
                if (r1 == 0) goto L_0x036a
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                float r1 = r1.f27925j
                int r1 = (int) r1
                int r2 = r9.getWidth()
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                float r4 = r3.f27925j
                if (r2 != 0) goto L_0x0362
                r5 = 1
                goto L_0x0363
            L_0x0362:
                r5 = r2
            L_0x0363:
                float r5 = (float) r5
                float r4 = r4 / r5
                z3.a r3 = r3.f27912dc
                r3.l(r4, r1, r2)
            L_0x036a:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r2 = r1.f27906b
                if (r10 == r2) goto L_0x0388
                b4.f r2 = r1.f27953w2
                if (r2 == 0) goto L_0x0388
                z3.a r1 = r1.f27912dc
                boolean r3 = r1 instanceof z3.c
                if (r3 == 0) goto L_0x0388
                r3 = r1
                z3.c r3 = (z3.c) r3
                r1 = r2
                r2 = r3
                r3 = r20
                r4 = r11
                r5 = r7
                r6 = r8
                r7 = r12
                r1.r(r2, r3, r4, r5, r6, r7)
            L_0x0388:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.n.g(int, boolean):z3.e");
        }

        public z3.e h(@NonNull z3.a aVar, boolean z10) {
            if (aVar.equals(SmartRefreshLayout.this.f27910cc)) {
                SmartRefreshLayout.this.f27930ld = z10;
            } else if (aVar.equals(SmartRefreshLayout.this.f27912dc)) {
                SmartRefreshLayout.this.f27932md = z10;
            }
            return this;
        }

        public z3.e i(@NonNull z3.a aVar, boolean z10) {
            if (aVar.equals(SmartRefreshLayout.this.f27910cc)) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.V1) {
                    smartRefreshLayout.V1 = true;
                    smartRefreshLayout.F = z10;
                }
            } else if (aVar.equals(SmartRefreshLayout.this.f27912dc)) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                if (!smartRefreshLayout2.f27908b2) {
                    smartRefreshLayout2.f27908b2 = true;
                    smartRefreshLayout2.G = z10;
                }
            }
            return this;
        }

        @NonNull
        public z3.b j() {
            return SmartRefreshLayout.this.f27938pc;
        }

        @NonNull
        public z3.f k() {
            return SmartRefreshLayout.this;
        }

        public z3.e l(@NonNull z3.a aVar) {
            if (aVar.equals(SmartRefreshLayout.this.f27910cc)) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                com.scwang.smart.refresh.layout.constant.a aVar2 = smartRefreshLayout.E4;
                if (aVar2.f28028b) {
                    smartRefreshLayout.E4 = aVar2.c();
                }
            } else if (aVar.equals(SmartRefreshLayout.this.f27912dc)) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                com.scwang.smart.refresh.layout.constant.a aVar3 = smartRefreshLayout2.S4;
                if (aVar3.f28028b) {
                    smartRefreshLayout2.S4 = aVar3.c();
                }
            }
            return this;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:60:0x00f7, code lost:
            r3.L0(r0);
            m(com.scwang.smart.refresh.layout.constant.RefreshState.None);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:81:0x0144, code lost:
            r3.L0(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:83:0x014c, code lost:
            r3.setViceState(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:96:?, code lost:
            return null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:97:?, code lost:
            return null;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:98:?, code lost:
            return null;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public z3.e m(@androidx.annotation.NonNull com.scwang.smart.refresh.layout.constant.RefreshState r3) {
            /*
                r2 = this;
                int[] r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.a.f27962a
                int r1 = r3.ordinal()
                r0 = r0[r1]
                r1 = 1
                switch(r0) {
                    case 1: goto L_0x0150;
                    case 2: goto L_0x0130;
                    case 3: goto L_0x0106;
                    case 4: goto L_0x00e3;
                    case 5: goto L_0x00bd;
                    case 6: goto L_0x00a1;
                    case 7: goto L_0x0075;
                    case 8: goto L_0x0059;
                    case 9: goto L_0x003d;
                    case 10: goto L_0x0021;
                    case 11: goto L_0x001a;
                    case 12: goto L_0x0013;
                    default: goto L_0x000c;
                }
            L_0x000c:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                r0.L0(r3)
                goto L_0x0168
            L_0x0013:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                r3.setStateLoading(r1)
                goto L_0x0168
            L_0x001a:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                r3.setStateRefreshing(r1)
                goto L_0x0168
            L_0x0021:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = r3.f27918gd
                boolean r0 = r0.isOpening
                if (r0 != 0) goto L_0x0037
                boolean r0 = r3.C
                boolean r3 = r3.I0(r0)
                if (r3 == 0) goto L_0x0037
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.LoadReleased
                goto L_0x0144
            L_0x0037:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.LoadReleased
                goto L_0x014c
            L_0x003d:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = r3.f27918gd
                boolean r0 = r0.isOpening
                if (r0 != 0) goto L_0x0053
                boolean r0 = r3.B
                boolean r3 = r3.I0(r0)
                if (r3 == 0) goto L_0x0053
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.RefreshReleased
                goto L_0x0144
            L_0x0053:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.RefreshReleased
                goto L_0x014c
            L_0x0059:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = r3.f27918gd
                boolean r0 = r0.isOpening
                if (r0 != 0) goto L_0x006f
                boolean r0 = r3.B
                boolean r3 = r3.I0(r0)
                if (r3 == 0) goto L_0x006f
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.ReleaseToTwoLevel
                goto L_0x0144
            L_0x006f:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.ReleaseToTwoLevel
                goto L_0x014c
            L_0x0075:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                boolean r0 = r3.C
                boolean r3 = r3.I0(r0)
                if (r3 == 0) goto L_0x009b
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = r3.f27918gd
                boolean r1 = r0.isOpening
                if (r1 != 0) goto L_0x009b
                boolean r0 = r0.isFinishing
                if (r0 != 0) goto L_0x009b
                boolean r0 = r3.f27950v1
                if (r0 == 0) goto L_0x0097
                boolean r0 = r3.H
                if (r0 == 0) goto L_0x0097
                boolean r0 = r3.f27956x1
                if (r0 != 0) goto L_0x009b
            L_0x0097:
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.ReleaseToLoad
                goto L_0x0144
            L_0x009b:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.ReleaseToLoad
                goto L_0x014c
            L_0x00a1:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = r3.f27918gd
                boolean r0 = r0.isOpening
                if (r0 != 0) goto L_0x00b7
                boolean r0 = r3.B
                boolean r3 = r3.I0(r0)
                if (r3 == 0) goto L_0x00b7
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.ReleaseToRefresh
                goto L_0x0144
            L_0x00b7:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.ReleaseToRefresh
                goto L_0x014c
            L_0x00bd:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                boolean r0 = r3.C
                boolean r3 = r3.I0(r0)
                if (r3 == 0) goto L_0x00de
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = r3.f27918gd
                boolean r0 = r0.isOpening
                if (r0 != 0) goto L_0x00de
                boolean r0 = r3.f27950v1
                if (r0 == 0) goto L_0x00db
                boolean r0 = r3.H
                if (r0 == 0) goto L_0x00db
                boolean r0 = r3.f27956x1
                if (r0 != 0) goto L_0x00de
            L_0x00db:
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.PullUpCanceled
                goto L_0x00f7
            L_0x00de:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.PullUpCanceled
                goto L_0x014c
            L_0x00e3:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = r3.f27918gd
                boolean r0 = r0.isOpening
                if (r0 != 0) goto L_0x0101
                boolean r0 = r3.B
                boolean r3 = r3.I0(r0)
                if (r3 == 0) goto L_0x0101
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.PullDownCanceled
            L_0x00f7:
                r3.L0(r0)
                com.scwang.smart.refresh.layout.constant.RefreshState r3 = com.scwang.smart.refresh.layout.constant.RefreshState.None
                r2.m(r3)
                goto L_0x0168
            L_0x0101:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.PullDownCanceled
                goto L_0x014c
            L_0x0106:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                boolean r0 = r3.C
                boolean r3 = r3.I0(r0)
                if (r3 == 0) goto L_0x012b
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = r3.f27918gd
                boolean r1 = r0.isOpening
                if (r1 != 0) goto L_0x012b
                boolean r0 = r0.isFinishing
                if (r0 != 0) goto L_0x012b
                boolean r0 = r3.f27950v1
                if (r0 == 0) goto L_0x0128
                boolean r0 = r3.H
                if (r0 == 0) goto L_0x0128
                boolean r0 = r3.f27956x1
                if (r0 != 0) goto L_0x012b
            L_0x0128:
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.PullUpToLoad
                goto L_0x0144
            L_0x012b:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.PullUpToLoad
                goto L_0x014c
            L_0x0130:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = r3.f27918gd
                boolean r0 = r0.isOpening
                if (r0 != 0) goto L_0x0148
                boolean r0 = r3.B
                boolean r3 = r3.I0(r0)
                if (r3 == 0) goto L_0x0148
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.PullDownToRefresh
            L_0x0144:
                r3.L0(r0)
                goto L_0x0168
            L_0x0148:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = com.scwang.smart.refresh.layout.constant.RefreshState.PullDownToRefresh
            L_0x014c:
                r3.setViceState(r0)
                goto L_0x0168
            L_0x0150:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r3 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r0 = r3.f27918gd
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = com.scwang.smart.refresh.layout.constant.RefreshState.None
                if (r0 == r1) goto L_0x0160
                int r0 = r3.f27906b
                if (r0 != 0) goto L_0x0160
                r3.L0(r1)
                goto L_0x0168
            L_0x0160:
                int r3 = r3.f27906b
                if (r3 == 0) goto L_0x0168
                r3 = 0
                r2.c(r3)
            L_0x0168:
                r3 = 0
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.n.m(com.scwang.smart.refresh.layout.constant.RefreshState):z3.e");
        }
    }

    public SmartRefreshLayout(Context context) {
        this(context, (AttributeSet) null);
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27913e = 300;
        this.f27915f = 300;
        this.f27929l = 0.5f;
        this.f27931m = 'n';
        this.f27940q = -1;
        this.f27942r = -1;
        this.f27944s = -1;
        this.f27947t = -1;
        this.B = true;
        this.C = false;
        this.D = true;
        this.E = true;
        this.F = true;
        this.G = true;
        this.H = false;
        this.I = true;
        this.J = true;
        this.K = false;
        this.L = true;
        this.M = false;
        this.P = true;
        this.Q = true;
        this.S = true;
        this.W = true;
        this.f27907b1 = false;
        this.f27922i1 = false;
        this.f27950v1 = false;
        this.f27956x1 = false;
        this.f27959y1 = false;
        this.V1 = false;
        this.f27908b2 = false;
        this.V2 = new int[2];
        this.f27954w3 = new j1(this);
        this.E3 = new n1(this);
        com.scwang.smart.refresh.layout.constant.a aVar = com.scwang.smart.refresh.layout.constant.a.f28014c;
        this.E4 = aVar;
        this.S4 = aVar;
        this.G6 = 2.5f;
        this.P7 = 2.5f;
        this.S7 = 1.0f;
        this.P9 = 1.0f;
        this.f27945sa = 0.16666667f;
        this.f27916fd = new n();
        RefreshState refreshState = RefreshState.None;
        this.f27918gd = refreshState;
        this.f27920hd = refreshState;
        this.f27924id = 0;
        this.f27926jd = 0;
        this.f27928kd = 0;
        this.f27936od = false;
        this.f27939pd = false;
        this.f27941qd = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f27914ed = new Handler(Looper.getMainLooper());
        this.f27955x = new Scroller(context);
        this.f27958y = VelocityTracker.obtain();
        this.f27917g = context.getResources().getDisplayMetrics().heightPixels;
        this.f27961z = new com.scwang.smart.refresh.layout.util.a(com.scwang.smart.refresh.layout.util.a.f28045b);
        this.f27904a = viewConfiguration.getScaledTouchSlop();
        this.f27948u = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f27949v = viewConfiguration.getScaledMaximumFlingVelocity();
        this.M4 = com.scwang.smart.refresh.layout.util.a.c(60.0f);
        this.M3 = com.scwang.smart.refresh.layout.util.a.c(100.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.e.SmartRefreshLayout);
        if (!obtainStyledAttributes.hasValue(b.e.SmartRefreshLayout_android_clipToPadding)) {
            super.setClipToPadding(false);
        }
        if (!obtainStyledAttributes.hasValue(b.e.SmartRefreshLayout_android_clipChildren)) {
            super.setClipChildren(false);
        }
        b4.d dVar = f27902vd;
        if (dVar != null) {
            dVar.a(context, this);
        }
        this.f27929l = obtainStyledAttributes.getFloat(b.e.SmartRefreshLayout_srlDragRate, this.f27929l);
        this.G6 = obtainStyledAttributes.getFloat(b.e.SmartRefreshLayout_srlHeaderMaxDragRate, this.G6);
        this.P7 = obtainStyledAttributes.getFloat(b.e.SmartRefreshLayout_srlFooterMaxDragRate, this.P7);
        this.S7 = obtainStyledAttributes.getFloat(b.e.SmartRefreshLayout_srlHeaderTriggerRate, this.S7);
        this.P9 = obtainStyledAttributes.getFloat(b.e.SmartRefreshLayout_srlFooterTriggerRate, this.P9);
        this.B = obtainStyledAttributes.getBoolean(b.e.SmartRefreshLayout_srlEnableRefresh, this.B);
        this.f27915f = obtainStyledAttributes.getInt(b.e.SmartRefreshLayout_srlReboundDuration, this.f27915f);
        int i10 = b.e.SmartRefreshLayout_srlEnableLoadMore;
        this.C = obtainStyledAttributes.getBoolean(i10, this.C);
        int i11 = b.e.SmartRefreshLayout_srlHeaderHeight;
        this.M3 = obtainStyledAttributes.getDimensionPixelOffset(i11, this.M3);
        int i12 = b.e.SmartRefreshLayout_srlFooterHeight;
        this.M4 = obtainStyledAttributes.getDimensionPixelOffset(i12, this.M4);
        this.G5 = obtainStyledAttributes.getDimensionPixelOffset(b.e.SmartRefreshLayout_srlHeaderInsetStart, this.G5);
        this.M5 = obtainStyledAttributes.getDimensionPixelOffset(b.e.SmartRefreshLayout_srlFooterInsetStart, this.M5);
        this.f27907b1 = obtainStyledAttributes.getBoolean(b.e.SmartRefreshLayout_srlDisableContentWhenRefresh, this.f27907b1);
        this.f27922i1 = obtainStyledAttributes.getBoolean(b.e.SmartRefreshLayout_srlDisableContentWhenLoading, this.f27922i1);
        int i13 = b.e.SmartRefreshLayout_srlEnableHeaderTranslationContent;
        this.F = obtainStyledAttributes.getBoolean(i13, this.F);
        int i14 = b.e.SmartRefreshLayout_srlEnableFooterTranslationContent;
        this.G = obtainStyledAttributes.getBoolean(i14, this.G);
        this.I = obtainStyledAttributes.getBoolean(b.e.SmartRefreshLayout_srlEnablePreviewInEditMode, this.I);
        this.L = obtainStyledAttributes.getBoolean(b.e.SmartRefreshLayout_srlEnableAutoLoadMore, this.L);
        this.J = obtainStyledAttributes.getBoolean(b.e.SmartRefreshLayout_srlEnableOverScrollBounce, this.J);
        this.M = obtainStyledAttributes.getBoolean(b.e.SmartRefreshLayout_srlEnablePureScrollMode, this.M);
        this.P = obtainStyledAttributes.getBoolean(b.e.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.P);
        this.Q = obtainStyledAttributes.getBoolean(b.e.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.Q);
        this.S = obtainStyledAttributes.getBoolean(b.e.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.S);
        boolean z10 = obtainStyledAttributes.getBoolean(b.e.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.H);
        this.H = z10;
        this.H = obtainStyledAttributes.getBoolean(b.e.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, z10);
        this.D = obtainStyledAttributes.getBoolean(b.e.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.D);
        this.E = obtainStyledAttributes.getBoolean(b.e.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.E);
        this.K = obtainStyledAttributes.getBoolean(b.e.SmartRefreshLayout_srlEnableOverScrollDrag, this.K);
        this.f27940q = obtainStyledAttributes.getResourceId(b.e.SmartRefreshLayout_srlFixedHeaderViewId, this.f27940q);
        this.f27942r = obtainStyledAttributes.getResourceId(b.e.SmartRefreshLayout_srlFixedFooterViewId, this.f27942r);
        this.f27944s = obtainStyledAttributes.getResourceId(b.e.SmartRefreshLayout_srlHeaderTranslationViewId, this.f27944s);
        this.f27947t = obtainStyledAttributes.getResourceId(b.e.SmartRefreshLayout_srlFooterTranslationViewId, this.f27947t);
        boolean z11 = obtainStyledAttributes.getBoolean(b.e.SmartRefreshLayout_srlEnableNestedScrolling, this.W);
        this.W = z11;
        this.f27954w3.p(z11);
        this.f27959y1 = this.f27959y1 || obtainStyledAttributes.hasValue(i10);
        this.V1 = this.V1 || obtainStyledAttributes.hasValue(i13);
        this.f27908b2 = this.f27908b2 || obtainStyledAttributes.hasValue(i14);
        this.E4 = obtainStyledAttributes.hasValue(i11) ? com.scwang.smart.refresh.layout.constant.a.f28020i : this.E4;
        this.S4 = obtainStyledAttributes.hasValue(i12) ? com.scwang.smart.refresh.layout.constant.a.f28020i : this.S4;
        int color = obtainStyledAttributes.getColor(b.e.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = obtainStyledAttributes.getColor(b.e.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.A = new int[]{color2, color};
            } else {
                this.A = new int[]{color2};
            }
        } else if (color != 0) {
            this.A = new int[]{0, color};
        }
        if (this.M && !this.f27959y1 && !this.C) {
            this.C = true;
        }
        obtainStyledAttributes.recycle();
    }

    public static void setDefaultRefreshFooterCreator(@NonNull b4.b bVar) {
        f27900td = bVar;
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull b4.c cVar) {
        f27901ud = cVar;
    }

    public static void setDefaultRefreshInitializer(@NonNull b4.d dVar) {
        f27902vd = dVar;
    }

    public z3.f A(float f10) {
        this.S7 = f10;
        return this;
    }

    public z3.f B(boolean z10) {
        this.M = z10;
        return this;
    }

    public z3.f C(int i10) {
        this.f27942r = i10;
        return this;
    }

    public z3.f D(int i10) {
        if (i10 == this.M3) {
            return this;
        }
        com.scwang.smart.refresh.layout.constant.a aVar = this.E4;
        com.scwang.smart.refresh.layout.constant.a aVar2 = com.scwang.smart.refresh.layout.constant.a.f28023l;
        if (aVar.a(aVar2)) {
            this.M3 = i10;
            z3.a aVar3 = this.f27910cc;
            if (aVar3 == null || !this.f27934nd || !this.E4.f28028b) {
                this.E4 = com.scwang.smart.refresh.layout.constant.a.f28022k;
            } else {
                com.scwang.smart.refresh.layout.constant.b spinnerStyle = aVar3.getSpinnerStyle();
                if (spinnerStyle != com.scwang.smart.refresh.layout.constant.b.f28033h && !spinnerStyle.f28037c) {
                    View view = this.f27910cc.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f27903wd;
                    int i11 = 0;
                    view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((this.M3 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                    int i12 = marginLayoutParams.leftMargin;
                    int i13 = marginLayoutParams.topMargin + this.G5;
                    if (spinnerStyle == com.scwang.smart.refresh.layout.constant.b.f28029d) {
                        i11 = this.M3;
                    }
                    int i14 = i13 - i11;
                    view.layout(i12, i14, view.getMeasuredWidth() + i12, view.getMeasuredHeight() + i14);
                }
                float f10 = this.G6;
                if (f10 < 10.0f) {
                    f10 *= (float) this.M3;
                }
                this.E4 = aVar2;
                this.f27910cc.o(this.f27916fd, this.M3, (int) f10);
            }
        }
        return this;
    }

    public z3.f E(@ColorRes int... iArr) {
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = ContextCompat.getColor(getContext(), iArr[i10]);
        }
        setPrimaryColors(iArr2);
        return this;
    }

    public z3.f F(int i10) {
        return t0(i10, true, false);
    }

    /* access modifiers changed from: protected */
    public ValueAnimator F0(int i10, int i11, Interpolator interpolator, int i12) {
        if (this.f27906b == i10) {
            return null;
        }
        ValueAnimator valueAnimator = this.f27946sd;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0);
            this.f27946sd.cancel();
            this.f27946sd = null;
        }
        this.f27943rd = null;
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{this.f27906b, i10});
        this.f27946sd = ofInt;
        ofInt.setDuration((long) i12);
        this.f27946sd.setInterpolator(interpolator);
        this.f27946sd.addListener(new d());
        this.f27946sd.addUpdateListener(new e());
        this.f27946sd.setStartDelay((long) i11);
        this.f27946sd.start();
        return this.f27946sd;
    }

    public boolean G() {
        return x(this.f27934nd ? 0 : 400, this.f27915f, (this.G6 + this.S7) / 2.0f, true);
    }

    /* access modifiers changed from: protected */
    public void G0(float f10) {
        k kVar;
        RefreshState refreshState;
        if (this.f27946sd == null) {
            if (f10 > 0.0f && ((refreshState = this.f27918gd) == RefreshState.Refreshing || refreshState == RefreshState.TwoLevel)) {
                kVar = new k(f10, this.M3);
            } else if (f10 < 0.0f && (this.f27918gd == RefreshState.Loading || ((this.H && this.f27950v1 && this.f27956x1 && I0(this.C)) || (this.L && !this.f27950v1 && I0(this.C) && this.f27918gd != RefreshState.Refreshing)))) {
                kVar = new k(f10, -this.M4);
            } else if (this.f27906b == 0 && this.J) {
                kVar = new k(f10, 0);
            } else {
                return;
            }
            this.f27943rd = kVar;
        }
    }

    public z3.f H(boolean z10) {
        this.F = z10;
        this.V1 = true;
        return this;
    }

    /* access modifiers changed from: protected */
    public boolean H0(int i10) {
        z3.e eVar;
        RefreshState refreshState;
        if (i10 == 0) {
            if (this.f27946sd != null) {
                RefreshState refreshState2 = this.f27918gd;
                if (refreshState2.isFinishing || refreshState2 == RefreshState.TwoLevelReleased || refreshState2 == RefreshState.RefreshReleased || refreshState2 == RefreshState.LoadReleased) {
                    return true;
                }
                if (refreshState2 == RefreshState.PullDownCanceled) {
                    eVar = this.f27916fd;
                    refreshState = RefreshState.PullDownToRefresh;
                } else {
                    if (refreshState2 == RefreshState.PullUpCanceled) {
                        eVar = this.f27916fd;
                        refreshState = RefreshState.PullUpToLoad;
                    }
                    this.f27946sd.setDuration(0);
                    this.f27946sd.cancel();
                    this.f27946sd = null;
                }
                eVar.m(refreshState);
                this.f27946sd.setDuration(0);
                this.f27946sd.cancel();
                this.f27946sd = null;
            }
            this.f27943rd = null;
        }
        return this.f27946sd != null;
    }

    public z3.f I(boolean z10) {
        this.L = z10;
        return this;
    }

    /* access modifiers changed from: protected */
    public boolean I0(boolean z10) {
        return z10 && !this.M;
    }

    public z3.f J(boolean z10) {
        this.D = z10;
        return this;
    }

    /* access modifiers changed from: protected */
    public boolean J0(boolean z10, @Nullable z3.a aVar) {
        return z10 || this.M || aVar == null || aVar.getSpinnerStyle() == com.scwang.smart.refresh.layout.constant.b.f28031f;
    }

    public z3.f K(boolean z10) {
        this.P = z10;
        return this;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x01f8  */
    /* JADX WARNING: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void K0(float r17) {
        /*
            r16 = this;
            r0 = r16
            boolean r1 = r0.O2
            r2 = 0
            if (r1 == 0) goto L_0x0019
            boolean r1 = r0.S
            if (r1 != 0) goto L_0x0019
            int r1 = (r17 > r2 ? 1 : (r17 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x0019
            z3.b r1 = r0.f27938pc
            boolean r1 = r1.j()
            if (r1 != 0) goto L_0x0019
            r1 = r2
            goto L_0x001b
        L_0x0019:
            r1 = r17
        L_0x001b:
            int r3 = r0.f27917g
            int r3 = r3 * 5
            float r3 = (float) r3
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r4 = 0
            if (r3 <= 0) goto L_0x0059
            java.lang.Object r3 = r16.getTag()
            if (r3 != 0) goto L_0x0059
            int r3 = a4.b.C0252b.srl_tag
            java.lang.Object r5 = r0.getTag(r3)
            if (r5 != 0) goto L_0x0059
            float r5 = r0.f27927k
            int r6 = r0.f27917g
            float r7 = (float) r6
            r8 = 1086324736(0x40c00000, float:6.0)
            float r7 = r7 / r8
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 >= 0) goto L_0x0059
            float r5 = r0.f27925j
            float r6 = (float) r6
            r7 = 1098907648(0x41800000, float:16.0)
            float r6 = r6 / r7
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 >= 0) goto L_0x0059
            android.content.Context r5 = r16.getContext()
            java.lang.String r6 = "你这么死拉，臣妾做不到啊！"
            android.widget.Toast r5 = android.widget.Toast.makeText(r5, r6, r4)
            r5.show()
            r0.setTag(r3, r6)
        L_0x0059:
            com.scwang.smart.refresh.layout.constant.RefreshState r3 = r0.f27918gd
            com.scwang.smart.refresh.layout.constant.RefreshState r5 = com.scwang.smart.refresh.layout.constant.RefreshState.TwoLevel
            r6 = 1
            if (r3 != r5) goto L_0x0074
            int r5 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r5 <= 0) goto L_0x0074
            z3.e r3 = r0.f27916fd
            int r5 = (int) r1
            int r7 = r16.getMeasuredHeight()
            int r5 = java.lang.Math.min(r5, r7)
        L_0x006f:
            r3.g(r5, r6)
            goto L_0x01d5
        L_0x0074:
            com.scwang.smart.refresh.layout.constant.RefreshState r5 = com.scwang.smart.refresh.layout.constant.RefreshState.Refreshing
            r7 = 0
            r9 = 4636737291354636288(0x4059000000000000, double:100.0)
            r11 = 1092616192(0x41200000, float:10.0)
            if (r3 != r5) goto L_0x00d2
            int r5 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r5 < 0) goto L_0x00d2
            int r3 = r0.M3
            float r5 = (float) r3
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 >= 0) goto L_0x008d
            z3.e r3 = r0.f27916fd
            int r5 = (int) r1
            goto L_0x006f
        L_0x008d:
            float r5 = r0.G6
            int r11 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r11 >= 0) goto L_0x0095
            float r11 = (float) r3
            float r5 = r5 * r11
        L_0x0095:
            float r3 = (float) r3
            float r5 = r5 - r3
            double r14 = (double) r5
            int r3 = r0.f27917g
            int r3 = r3 * 4
            int r3 = r3 / 3
            int r5 = r16.getHeight()
            int r3 = java.lang.Math.max(r3, r5)
            int r5 = r0.M3
            int r3 = r3 - r5
            double r12 = (double) r3
            float r3 = (float) r5
            float r3 = r1 - r3
            float r5 = r0.f27929l
            float r3 = r3 * r5
            float r3 = java.lang.Math.max(r2, r3)
            double r4 = (double) r3
            double r2 = -r4
            int r7 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r7 != 0) goto L_0x00bc
            r12 = 4607182418800017408(0x3ff0000000000000, double:1.0)
        L_0x00bc:
            double r2 = r2 / r12
            double r2 = java.lang.Math.pow(r9, r2)
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r12 = r7 - r2
            double r14 = r14 * r12
            double r2 = java.lang.Math.min(r14, r4)
            z3.e r4 = r0.f27916fd
            int r2 = (int) r2
            int r3 = r0.M3
            int r2 = r2 + r3
            goto L_0x01d2
        L_0x00d2:
            int r4 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x0155
            com.scwang.smart.refresh.layout.constant.RefreshState r2 = com.scwang.smart.refresh.layout.constant.RefreshState.Loading
            if (r3 == r2) goto L_0x00fe
            boolean r2 = r0.H
            if (r2 == 0) goto L_0x00ee
            boolean r2 = r0.f27950v1
            if (r2 == 0) goto L_0x00ee
            boolean r2 = r0.f27956x1
            if (r2 == 0) goto L_0x00ee
            boolean r2 = r0.C
            boolean r2 = r0.I0(r2)
            if (r2 != 0) goto L_0x00fe
        L_0x00ee:
            boolean r2 = r0.L
            if (r2 == 0) goto L_0x0155
            boolean r2 = r0.f27950v1
            if (r2 != 0) goto L_0x0155
            boolean r2 = r0.C
            boolean r2 = r0.I0(r2)
            if (r2 == 0) goto L_0x0155
        L_0x00fe:
            int r2 = r0.M4
            int r3 = -r2
            float r3 = (float) r3
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x010e
            z3.e r2 = r0.f27916fd
            int r3 = (int) r1
            r2.g(r3, r6)
            goto L_0x01d5
        L_0x010e:
            float r3 = r0.P7
            int r4 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r4 >= 0) goto L_0x0116
            float r4 = (float) r2
            float r3 = r3 * r4
        L_0x0116:
            float r2 = (float) r2
            float r3 = r3 - r2
            double r2 = (double) r3
            int r4 = r0.f27917g
            int r4 = r4 * 4
            int r4 = r4 / 3
            int r5 = r16.getHeight()
            int r4 = java.lang.Math.max(r4, r5)
            int r5 = r0.M4
            int r4 = r4 - r5
            double r11 = (double) r4
            float r4 = (float) r5
            float r4 = r4 + r1
            float r5 = r0.f27929l
            float r4 = r4 * r5
            r5 = 0
            float r4 = java.lang.Math.min(r5, r4)
            float r4 = -r4
            double r4 = (double) r4
            double r13 = -r4
            int r7 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r7 != 0) goto L_0x013e
            r11 = 4607182418800017408(0x3ff0000000000000, double:1.0)
        L_0x013e:
            double r13 = r13 / r11
            double r7 = java.lang.Math.pow(r9, r13)
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r12 = r9 - r7
            double r2 = r2 * r12
            double r2 = java.lang.Math.min(r2, r4)
            double r2 = -r2
            z3.e r4 = r0.f27916fd
            int r2 = (int) r2
            int r3 = r0.M4
            int r2 = r2 - r3
            goto L_0x01d2
        L_0x0155:
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 < 0) goto L_0x0193
            float r2 = r0.G6
            int r3 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r3 >= 0) goto L_0x0166
            int r3 = r0.M3
            float r3 = (float) r3
            float r3 = r3 * r2
            double r2 = (double) r3
            goto L_0x0167
        L_0x0166:
            double r2 = (double) r2
        L_0x0167:
            int r4 = r0.f27917g
            int r4 = r4 / 2
            int r5 = r16.getHeight()
            int r4 = java.lang.Math.max(r4, r5)
            double r4 = (double) r4
            float r11 = r0.f27929l
            float r11 = r11 * r1
            r12 = 0
            float r11 = java.lang.Math.max(r12, r11)
            double r11 = (double) r11
            double r13 = -r11
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 != 0) goto L_0x0184
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
        L_0x0184:
            double r13 = r13 / r4
            double r4 = java.lang.Math.pow(r9, r13)
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r7 - r4
            double r2 = r2 * r4
            double r2 = java.lang.Math.min(r2, r11)
            goto L_0x01cf
        L_0x0193:
            float r2 = r0.P7
            int r3 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r3 >= 0) goto L_0x019f
            int r3 = r0.M4
            float r3 = (float) r3
            float r3 = r3 * r2
            double r2 = (double) r3
            goto L_0x01a0
        L_0x019f:
            double r2 = (double) r2
        L_0x01a0:
            int r4 = r0.f27917g
            int r4 = r4 / 2
            int r5 = r16.getHeight()
            int r4 = java.lang.Math.max(r4, r5)
            double r4 = (double) r4
            float r11 = r0.f27929l
            float r11 = r11 * r1
            r12 = 0
            float r11 = java.lang.Math.min(r12, r11)
            float r11 = -r11
            double r11 = (double) r11
            double r13 = -r11
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 != 0) goto L_0x01bf
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            goto L_0x01c0
        L_0x01bf:
            r7 = r4
        L_0x01c0:
            double r13 = r13 / r7
            double r4 = java.lang.Math.pow(r9, r13)
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r7 - r4
            double r2 = r2 * r4
            double r2 = java.lang.Math.min(r2, r11)
            double r2 = -r2
        L_0x01cf:
            z3.e r4 = r0.f27916fd
            int r2 = (int) r2
        L_0x01d2:
            r4.g(r2, r6)
        L_0x01d5:
            boolean r2 = r0.L
            if (r2 == 0) goto L_0x0218
            boolean r2 = r0.f27950v1
            if (r2 != 0) goto L_0x0218
            boolean r2 = r0.C
            boolean r2 = r0.I0(r2)
            if (r2 == 0) goto L_0x0218
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x0218
            com.scwang.smart.refresh.layout.constant.RefreshState r1 = r0.f27918gd
            com.scwang.smart.refresh.layout.constant.RefreshState r2 = com.scwang.smart.refresh.layout.constant.RefreshState.Refreshing
            if (r1 == r2) goto L_0x0218
            com.scwang.smart.refresh.layout.constant.RefreshState r2 = com.scwang.smart.refresh.layout.constant.RefreshState.Loading
            if (r1 == r2) goto L_0x0218
            com.scwang.smart.refresh.layout.constant.RefreshState r2 = com.scwang.smart.refresh.layout.constant.RefreshState.LoadFinish
            if (r1 == r2) goto L_0x0218
            boolean r1 = r0.f27922i1
            if (r1 == 0) goto L_0x0207
            r1 = 0
            r0.f27943rd = r1
            z3.e r1 = r0.f27916fd
            int r2 = r0.M4
            int r2 = -r2
            r1.c(r2)
        L_0x0207:
            r1 = 0
            r0.setStateDirectLoading(r1)
            android.os.Handler r1 = r0.f27914ed
            com.scwang.smart.refresh.layout.SmartRefreshLayout$f r2 = new com.scwang.smart.refresh.layout.SmartRefreshLayout$f
            r2.<init>()
            int r3 = r0.f27915f
            long r3 = (long) r3
            r1.postDelayed(r2, r3)
        L_0x0218:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.K0(float):void");
    }

    public z3.f L(boolean z10) {
        this.E = z10;
        return this;
    }

    /* access modifiers changed from: protected */
    public void L0(RefreshState refreshState) {
        RefreshState refreshState2 = this.f27918gd;
        if (refreshState2 != refreshState) {
            this.f27918gd = refreshState;
            this.f27920hd = refreshState;
            z3.a aVar = this.f27910cc;
            z3.a aVar2 = this.f27912dc;
            b4.f fVar = this.f27953w2;
            if (aVar != null) {
                aVar.g(this, refreshState2, refreshState);
            }
            if (aVar2 != null) {
                aVar2.g(this, refreshState2, refreshState);
            }
            if (fVar != null) {
                fVar.g(this, refreshState2, refreshState);
            }
            if (refreshState == RefreshState.LoadFinish) {
                this.f27936od = false;
            }
        } else if (this.f27920hd != refreshState2) {
            this.f27920hd = refreshState2;
        }
    }

    public z3.f M(boolean z10) {
        this.H = z10;
        return this;
    }

    /* access modifiers changed from: protected */
    public void M0() {
        int i10;
        z3.e eVar;
        int i11;
        z3.e eVar2;
        RefreshState refreshState = this.f27918gd;
        if (refreshState != RefreshState.TwoLevel) {
            RefreshState refreshState2 = RefreshState.Loading;
            if (refreshState == refreshState2 || (this.H && this.f27950v1 && this.f27956x1 && this.f27906b < 0 && I0(this.C))) {
                int i12 = this.f27906b;
                i11 = this.M4;
                if (i12 < (-i11)) {
                    eVar = this.f27916fd;
                } else {
                    if (i12 <= 0) {
                        return;
                    }
                    this.f27916fd.c(0);
                    return;
                }
            } else {
                RefreshState refreshState3 = this.f27918gd;
                RefreshState refreshState4 = RefreshState.Refreshing;
                if (refreshState3 == refreshState4) {
                    int i13 = this.f27906b;
                    i10 = this.M3;
                    if (i13 > i10) {
                        eVar = this.f27916fd;
                        eVar.c(i10);
                    }
                    if (i13 >= 0) {
                        return;
                    }
                    this.f27916fd.c(0);
                    return;
                }
                if (refreshState3 == RefreshState.PullDownToRefresh) {
                    eVar2 = this.f27916fd;
                    refreshState2 = RefreshState.PullDownCanceled;
                } else if (refreshState3 == RefreshState.PullUpToLoad) {
                    eVar2 = this.f27916fd;
                    refreshState2 = RefreshState.PullUpCanceled;
                } else if (refreshState3 == RefreshState.ReleaseToRefresh) {
                    this.f27916fd.m(refreshState4);
                    return;
                } else if (refreshState3 == RefreshState.ReleaseToLoad) {
                    eVar2 = this.f27916fd;
                } else if (refreshState3 == RefreshState.ReleaseToTwoLevel) {
                    eVar2 = this.f27916fd;
                    refreshState2 = RefreshState.TwoLevelReleased;
                } else if (refreshState3 == RefreshState.RefreshReleased) {
                    if (this.f27946sd == null) {
                        eVar = this.f27916fd;
                        i10 = this.M3;
                        eVar.c(i10);
                    }
                    return;
                } else if (refreshState3 != RefreshState.LoadReleased) {
                    if (refreshState3 == RefreshState.LoadFinish || this.f27906b == 0) {
                        return;
                    }
                    this.f27916fd.c(0);
                    return;
                } else if (this.f27946sd == null) {
                    eVar = this.f27916fd;
                    i11 = this.M4;
                } else {
                    return;
                }
                eVar2.m(refreshState2);
                return;
            }
            i10 = -i11;
            eVar.c(i10);
        } else if (this.f27952w > -1000 && this.f27906b > getHeight() / 2) {
            ValueAnimator c10 = this.f27916fd.c(getHeight());
            if (c10 != null) {
                c10.setDuration((long) this.f27913e);
            }
        } else if (this.f27933n) {
            this.f27916fd.b();
        }
    }

    public z3.f N(float f10) {
        return D(com.scwang.smart.refresh.layout.util.a.c(f10));
    }

    /* access modifiers changed from: protected */
    public boolean N0(float f10) {
        if (f10 == 0.0f) {
            f10 = (float) this.f27952w;
        }
        if (Build.VERSION.SDK_INT > 27 && this.f27938pc != null) {
            getScaleY();
            View view = this.f27938pc.getView();
            if (getScaleY() == -1.0f && view.getScaleY() == -1.0f) {
                f10 = -f10;
            }
        }
        if (Math.abs(f10) > ((float) this.f27948u)) {
            int i10 = this.f27906b;
            if (((float) i10) * f10 < 0.0f) {
                RefreshState refreshState = this.f27918gd;
                if (refreshState == RefreshState.Refreshing || refreshState == RefreshState.Loading || (i10 < 0 && this.f27950v1)) {
                    this.f27943rd = new l(f10).a();
                    return true;
                } else if (refreshState.isReleaseToOpening) {
                    return true;
                }
            }
            if ((f10 < 0.0f && ((this.J && (this.C || this.K)) || ((this.f27918gd == RefreshState.Loading && i10 >= 0) || (this.L && I0(this.C))))) || (f10 > 0.0f && ((this.J && this.B) || this.K || (this.f27918gd == RefreshState.Refreshing && this.f27906b <= 0)))) {
                this.f27939pd = false;
                this.f27955x.fling(0, 0, 0, (int) (-f10), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.f27955x.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    public z3.f O(int i10, boolean z10, Boolean bool) {
        int i11 = i10 >> 16;
        int i12 = (i10 << 16) >> 16;
        g gVar = new g(i11, bool, z10);
        if (i12 > 0) {
            this.f27914ed.postDelayed(gVar, (long) i12);
        } else {
            gVar.run();
        }
        return this;
    }

    public z3.f P(b4.g gVar) {
        this.f27923i2 = gVar;
        return this;
    }

    public boolean Q() {
        return f0(0, this.f27915f, (this.P7 + this.P9) / 2.0f, false);
    }

    public z3.f R(boolean z10) {
        this.Q = z10;
        return this;
    }

    public z3.f S(boolean z10) {
        this.f27959y1 = true;
        this.C = z10;
        return this;
    }

    public z3.f T(b4.e eVar) {
        this.f27951v2 = eVar;
        this.C = this.C || (!this.f27959y1 && eVar != null);
        return this;
    }

    public z3.f U(boolean z10) {
        setNestedScrollingEnabled(z10);
        return this;
    }

    public boolean V(int i10) {
        return x(i10, this.f27915f, (this.G6 + this.S7) / 2.0f, false);
    }

    public z3.f W(boolean z10) {
        this.J = z10;
        return this;
    }

    public z3.f X() {
        return s(true);
    }

    public z3.f Y(@NonNull z3.c cVar) {
        return v(cVar, 0, 0);
    }

    public z3.f Z(int i10) {
        this.f27947t = i10;
        return this;
    }

    public z3.f a(boolean z10) {
        RefreshState refreshState = this.f27918gd;
        if (refreshState == RefreshState.Refreshing && z10) {
            s0();
        } else if (refreshState == RefreshState.Loading && z10) {
            k0();
        } else if (this.f27950v1 != z10) {
            this.f27950v1 = z10;
            z3.a aVar = this.f27912dc;
            if (aVar instanceof z3.c) {
                if (((z3.c) aVar).a(z10)) {
                    this.f27956x1 = true;
                    if (this.f27950v1 && this.H && this.f27906b > 0 && this.f27912dc.getSpinnerStyle() == com.scwang.smart.refresh.layout.constant.b.f28029d && I0(this.C) && J0(this.B, this.f27910cc)) {
                        this.f27912dc.getView().setTranslationY((float) this.f27906b);
                    }
                } else {
                    this.f27956x1 = false;
                    new RuntimeException("Footer:" + this.f27912dc + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    public z3.f a0(b4.h hVar) {
        this.f27923i2 = hVar;
        this.f27951v2 = hVar;
        this.C = this.C || (!this.f27959y1 && hVar != null);
        return this;
    }

    public z3.f b(boolean z10) {
        this.S = z10;
        z3.b bVar = this.f27938pc;
        if (bVar != null) {
            bVar.b(z10);
        }
        return this;
    }

    public z3.f b0() {
        RefreshState refreshState;
        RefreshState refreshState2 = this.f27918gd;
        RefreshState refreshState3 = RefreshState.None;
        if (refreshState2 == refreshState3 && ((refreshState = this.f27920hd) == RefreshState.Refreshing || refreshState == RefreshState.Loading)) {
            this.f27920hd = refreshState3;
        }
        if (refreshState2 == RefreshState.Refreshing) {
            w();
        } else if (refreshState2 == RefreshState.Loading) {
            X();
        } else if (this.f27916fd.c(0) == null) {
            L0(refreshState3);
        } else {
            L0(this.f27918gd.isHeader ? RefreshState.PullDownCanceled : RefreshState.PullUpCanceled);
        }
        return this;
    }

    public z3.f c(b4.j jVar) {
        this.f27957x2 = jVar;
        z3.b bVar = this.f27938pc;
        if (bVar != null) {
            bVar.c(jVar);
        }
        return this;
    }

    public z3.f c0(boolean z10) {
        return z10 ? O(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f27924id))), 300) << 16, true, Boolean.FALSE) : O(0, false, (Boolean) null);
    }

    public void computeScroll() {
        this.f27955x.getCurrY();
        if (this.f27955x.computeScrollOffset()) {
            int finalY = this.f27955x.getFinalY();
            if ((finalY >= 0 || ((!this.B && !this.K) || !this.f27938pc.h())) && (finalY <= 0 || ((!this.C && !this.K) || !this.f27938pc.j()))) {
                this.f27939pd = true;
                invalidate();
                return;
            }
            if (this.f27939pd) {
                G0(finalY > 0 ? -this.f27955x.getCurrVelocity() : this.f27955x.getCurrVelocity());
            }
            this.f27955x.forceFinished(true);
        }
    }

    public boolean d() {
        return f0(0, this.f27915f, (this.P7 + this.P9) / 2.0f, true);
    }

    public z3.f d0(int i10) {
        this.M5 = i10;
        return this;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00c4, code lost:
        if (r2.isFinishing == false) goto L_0x00ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00c8, code lost:
        if (r2.isHeader == false) goto L_0x00ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00d6, code lost:
        if (r2.isFinishing == false) goto L_0x00de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x00da, code lost:
        if (r2.isFooter == false) goto L_0x00de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0106, code lost:
        if (r6 != 3) goto L_0x030e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x01b0  */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x02a2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean dispatchTouchEvent(android.view.MotionEvent r24) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            int r6 = r24.getActionMasked()
            r10 = 0
            r11 = 1
            r2 = 6
            if (r6 != r2) goto L_0x000f
            r3 = r11
            goto L_0x0010
        L_0x000f:
            r3 = r10
        L_0x0010:
            if (r3 == 0) goto L_0x0017
            int r4 = r24.getActionIndex()
            goto L_0x0018
        L_0x0017:
            r4 = -1
        L_0x0018:
            int r5 = r24.getPointerCount()
            r7 = 0
            r9 = r7
            r12 = r9
            r8 = r10
        L_0x0020:
            if (r8 >= r5) goto L_0x0032
            if (r4 != r8) goto L_0x0025
            goto L_0x002f
        L_0x0025:
            float r13 = r1.getX(r8)
            float r9 = r9 + r13
            float r13 = r1.getY(r8)
            float r12 = r12 + r13
        L_0x002f:
            int r8 = r8 + 1
            goto L_0x0020
        L_0x0032:
            if (r3 == 0) goto L_0x0036
            int r5 = r5 + -1
        L_0x0036:
            float r3 = (float) r5
            float r9 = r9 / r3
            float r8 = r12 / r3
            if (r6 == r2) goto L_0x003f
            r2 = 5
            if (r6 != r2) goto L_0x004c
        L_0x003f:
            boolean r2 = r0.f27933n
            if (r2 == 0) goto L_0x004c
            float r2 = r0.f27921i
            float r3 = r0.f27927k
            float r3 = r8 - r3
            float r2 = r2 + r3
            r0.f27921i = r2
        L_0x004c:
            r0.f27925j = r9
            r0.f27927k = r8
            boolean r2 = r0.O2
            r3 = 2
            if (r2 == 0) goto L_0x00a6
            int r2 = r0.f27960y2
            boolean r1 = super.dispatchTouchEvent(r24)
            if (r6 != r3) goto L_0x00a5
            int r3 = r0.f27960y2
            if (r2 != r3) goto L_0x00a5
            float r2 = r0.f27925j
            int r2 = (int) r2
            int r3 = r23.getWidth()
            float r4 = r0.f27925j
            if (r3 != 0) goto L_0x006d
            goto L_0x006e
        L_0x006d:
            r11 = r3
        L_0x006e:
            float r5 = (float) r11
            float r4 = r4 / r5
            boolean r5 = r0.B
            boolean r5 = r0.I0(r5)
            if (r5 == 0) goto L_0x008c
            int r5 = r0.f27906b
            if (r5 <= 0) goto L_0x008c
            z3.a r5 = r0.f27910cc
            if (r5 == 0) goto L_0x008c
            boolean r5 = r5.n()
            if (r5 == 0) goto L_0x008c
            z3.a r5 = r0.f27910cc
        L_0x0088:
            r5.l(r4, r2, r3)
            goto L_0x00a5
        L_0x008c:
            boolean r5 = r0.C
            boolean r5 = r0.I0(r5)
            if (r5 == 0) goto L_0x00a5
            int r5 = r0.f27906b
            if (r5 >= 0) goto L_0x00a5
            z3.a r5 = r0.f27912dc
            if (r5 == 0) goto L_0x00a5
            boolean r5 = r5.n()
            if (r5 == 0) goto L_0x00a5
            z3.a r5 = r0.f27912dc
            goto L_0x0088
        L_0x00a5:
            return r1
        L_0x00a6:
            boolean r2 = r23.isEnabled()
            if (r2 == 0) goto L_0x0358
            boolean r2 = r0.B
            if (r2 != 0) goto L_0x00b8
            boolean r2 = r0.C
            if (r2 != 0) goto L_0x00b8
            boolean r2 = r0.K
            if (r2 == 0) goto L_0x0358
        L_0x00b8:
            boolean r2 = r0.f27930ld
            if (r2 == 0) goto L_0x00ca
            com.scwang.smart.refresh.layout.constant.RefreshState r2 = r0.f27918gd
            boolean r4 = r2.isOpening
            if (r4 != 0) goto L_0x00c6
            boolean r4 = r2.isFinishing
            if (r4 == 0) goto L_0x00ca
        L_0x00c6:
            boolean r2 = r2.isHeader
            if (r2 != 0) goto L_0x0358
        L_0x00ca:
            boolean r2 = r0.f27932md
            if (r2 == 0) goto L_0x00de
            com.scwang.smart.refresh.layout.constant.RefreshState r2 = r0.f27918gd
            boolean r4 = r2.isOpening
            if (r4 != 0) goto L_0x00d8
            boolean r4 = r2.isFinishing
            if (r4 == 0) goto L_0x00de
        L_0x00d8:
            boolean r2 = r2.isFooter
            if (r2 == 0) goto L_0x00de
            goto L_0x0358
        L_0x00de:
            boolean r2 = r0.H0(r6)
            if (r2 != 0) goto L_0x0357
            com.scwang.smart.refresh.layout.constant.RefreshState r2 = r0.f27918gd
            boolean r4 = r2.isFinishing
            if (r4 != 0) goto L_0x0357
            com.scwang.smart.refresh.layout.constant.RefreshState r4 = com.scwang.smart.refresh.layout.constant.RefreshState.Loading
            if (r2 != r4) goto L_0x00f2
            boolean r5 = r0.f27922i1
            if (r5 != 0) goto L_0x0357
        L_0x00f2:
            com.scwang.smart.refresh.layout.constant.RefreshState r5 = com.scwang.smart.refresh.layout.constant.RefreshState.Refreshing
            if (r2 != r5) goto L_0x00fc
            boolean r2 = r0.f27907b1
            if (r2 == 0) goto L_0x00fc
            goto L_0x0357
        L_0x00fc:
            r2 = 104(0x68, float:1.46E-43)
            if (r6 == 0) goto L_0x0313
            r5 = 0
            if (r6 == r11) goto L_0x02c5
            r12 = 3
            if (r6 == r3) goto L_0x010a
            if (r6 == r12) goto L_0x02e0
            goto L_0x030e
        L_0x010a:
            float r3 = r0.f27919h
            float r9 = r9 - r3
            float r3 = r0.f27921i
            float r3 = r8 - r3
            android.view.VelocityTracker r6 = r0.f27958y
            r6.addMovement(r1)
            boolean r6 = r0.f27933n
            if (r6 != 0) goto L_0x01e0
            boolean r6 = r0.f27937p
            if (r6 != 0) goto L_0x01e0
            char r6 = r0.f27931m
            if (r6 == r2) goto L_0x01e0
            z3.b r13 = r0.f27938pc
            if (r13 == 0) goto L_0x01e0
            r13 = 118(0x76, float:1.65E-43)
            if (r6 == r13) goto L_0x0161
            float r6 = java.lang.Math.abs(r3)
            int r14 = r0.f27904a
            float r14 = (float) r14
            int r6 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r6 < 0) goto L_0x0142
            float r6 = java.lang.Math.abs(r9)
            float r14 = java.lang.Math.abs(r3)
            int r6 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r6 >= 0) goto L_0x0142
            goto L_0x0161
        L_0x0142:
            float r4 = java.lang.Math.abs(r9)
            int r6 = r0.f27904a
            float r6 = (float) r6
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 < 0) goto L_0x01e0
            float r4 = java.lang.Math.abs(r9)
            float r6 = java.lang.Math.abs(r3)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 <= 0) goto L_0x01e0
            char r4 = r0.f27931m
            if (r4 == r13) goto L_0x01e0
            r0.f27931m = r2
            goto L_0x01e0
        L_0x0161:
            r0.f27931m = r13
            int r2 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r2 <= 0) goto L_0x0185
            int r2 = r0.f27906b
            if (r2 < 0) goto L_0x017b
            boolean r2 = r0.K
            if (r2 != 0) goto L_0x0173
            boolean r2 = r0.B
            if (r2 == 0) goto L_0x0185
        L_0x0173:
            z3.b r2 = r0.f27938pc
            boolean r2 = r2.h()
            if (r2 == 0) goto L_0x0185
        L_0x017b:
            r0.f27933n = r11
            int r2 = r0.f27904a
            float r2 = (float) r2
            float r2 = r8 - r2
        L_0x0182:
            r0.f27921i = r2
            goto L_0x01ac
        L_0x0185:
            int r2 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r2 >= 0) goto L_0x01ac
            int r2 = r0.f27906b
            if (r2 > 0) goto L_0x01a5
            boolean r2 = r0.K
            if (r2 != 0) goto L_0x0195
            boolean r2 = r0.C
            if (r2 == 0) goto L_0x01ac
        L_0x0195:
            com.scwang.smart.refresh.layout.constant.RefreshState r2 = r0.f27918gd
            if (r2 != r4) goto L_0x019d
            boolean r2 = r0.f27936od
            if (r2 != 0) goto L_0x01a5
        L_0x019d:
            z3.b r2 = r0.f27938pc
            boolean r2 = r2.j()
            if (r2 == 0) goto L_0x01ac
        L_0x01a5:
            r0.f27933n = r11
            int r2 = r0.f27904a
            float r2 = (float) r2
            float r2 = r2 + r8
            goto L_0x0182
        L_0x01ac:
            boolean r2 = r0.f27933n
            if (r2 == 0) goto L_0x01e0
            float r2 = r0.f27921i
            float r3 = r8 - r2
            boolean r2 = r0.f27935o
            if (r2 == 0) goto L_0x01be
            r1.setAction(r12)
            super.dispatchTouchEvent(r24)
        L_0x01be:
            z3.e r2 = r0.f27916fd
            int r4 = r0.f27906b
            if (r4 > 0) goto L_0x01ce
            if (r4 != 0) goto L_0x01cb
            int r4 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r4 <= 0) goto L_0x01cb
            goto L_0x01ce
        L_0x01cb:
            com.scwang.smart.refresh.layout.constant.RefreshState r4 = com.scwang.smart.refresh.layout.constant.RefreshState.PullUpToLoad
            goto L_0x01d0
        L_0x01ce:
            com.scwang.smart.refresh.layout.constant.RefreshState r4 = com.scwang.smart.refresh.layout.constant.RefreshState.PullDownToRefresh
        L_0x01d0:
            r2.m(r4)
            android.view.ViewParent r2 = r23.getParent()
            boolean r4 = r2 instanceof android.view.ViewGroup
            if (r4 == 0) goto L_0x01e0
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r2.requestDisallowInterceptTouchEvent(r11)
        L_0x01e0:
            boolean r2 = r0.f27933n
            if (r2 == 0) goto L_0x02b3
            int r2 = (int) r3
            int r4 = r0.f27911d
            int r2 = r2 + r4
            com.scwang.smart.refresh.layout.constant.RefreshState r4 = r0.f27920hd
            boolean r6 = r4.isHeader
            if (r6 == 0) goto L_0x01f4
            if (r2 < 0) goto L_0x01fe
            int r6 = r0.f27909c
            if (r6 < 0) goto L_0x01fe
        L_0x01f4:
            boolean r4 = r4.isFooter
            if (r4 == 0) goto L_0x02ae
            if (r2 > 0) goto L_0x01fe
            int r4 = r0.f27909c
            if (r4 <= 0) goto L_0x02ae
        L_0x01fe:
            r0.f27909c = r2
            long r21 = r24.getEventTime()
            android.view.MotionEvent r1 = r0.f27941qd
            if (r1 != 0) goto L_0x0221
            r17 = 0
            float r1 = r0.f27919h
            float r18 = r1 + r9
            float r1 = r0.f27921i
            r20 = 0
            r13 = r21
            r15 = r21
            r19 = r1
            android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r13, r15, r17, r18, r19, r20)
            r0.f27941qd = r1
            super.dispatchTouchEvent(r1)
        L_0x0221:
            r17 = 2
            float r1 = r0.f27919h
            float r18 = r1 + r9
            float r1 = r0.f27921i
            float r4 = (float) r2
            float r19 = r1 + r4
            r20 = 0
            r13 = r21
            r15 = r21
            android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r13, r15, r17, r18, r19, r20)
            super.dispatchTouchEvent(r1)
            boolean r4 = r0.f27936od
            if (r4 == 0) goto L_0x024a
            int r4 = r0.f27904a
            float r4 = (float) r4
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x024a
            int r3 = r0.f27906b
            if (r3 >= 0) goto L_0x024a
            r0.f27936od = r10
        L_0x024a:
            if (r2 <= 0) goto L_0x026a
            boolean r3 = r0.K
            if (r3 != 0) goto L_0x0254
            boolean r3 = r0.B
            if (r3 == 0) goto L_0x026a
        L_0x0254:
            z3.b r3 = r0.f27938pc
            boolean r3 = r3.h()
            if (r3 == 0) goto L_0x026a
            r0.f27927k = r8
            r0.f27921i = r8
            r0.f27911d = r10
            z3.e r2 = r0.f27916fd
            com.scwang.smart.refresh.layout.constant.RefreshState r3 = com.scwang.smart.refresh.layout.constant.RefreshState.PullDownToRefresh
        L_0x0266:
            r2.m(r3)
            goto L_0x0288
        L_0x026a:
            if (r2 >= 0) goto L_0x0287
            boolean r3 = r0.K
            if (r3 != 0) goto L_0x0274
            boolean r3 = r0.C
            if (r3 == 0) goto L_0x0287
        L_0x0274:
            z3.b r3 = r0.f27938pc
            boolean r3 = r3.j()
            if (r3 == 0) goto L_0x0287
            r0.f27927k = r8
            r0.f27921i = r8
            r0.f27911d = r10
            z3.e r2 = r0.f27916fd
            com.scwang.smart.refresh.layout.constant.RefreshState r3 = com.scwang.smart.refresh.layout.constant.RefreshState.PullUpToLoad
            goto L_0x0266
        L_0x0287:
            r10 = r2
        L_0x0288:
            com.scwang.smart.refresh.layout.constant.RefreshState r2 = r0.f27920hd
            boolean r3 = r2.isHeader
            if (r3 == 0) goto L_0x0290
            if (r10 < 0) goto L_0x0296
        L_0x0290:
            boolean r2 = r2.isFooter
            if (r2 == 0) goto L_0x029e
            if (r10 <= 0) goto L_0x029e
        L_0x0296:
            int r1 = r0.f27906b
            if (r1 == 0) goto L_0x029d
            r0.K0(r7)
        L_0x029d:
            return r11
        L_0x029e:
            android.view.MotionEvent r2 = r0.f27941qd
            if (r2 == 0) goto L_0x02aa
            r0.f27941qd = r5
            r1.setAction(r12)
            super.dispatchTouchEvent(r1)
        L_0x02aa:
            r1.recycle()
            r2 = r10
        L_0x02ae:
            float r1 = (float) r2
            r0.K0(r1)
            return r11
        L_0x02b3:
            boolean r2 = r0.f27936od
            if (r2 == 0) goto L_0x030e
            int r2 = r0.f27904a
            float r2 = (float) r2
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x030e
            int r2 = r0.f27906b
            if (r2 >= 0) goto L_0x030e
            r0.f27936od = r10
            goto L_0x030e
        L_0x02c5:
            android.view.VelocityTracker r2 = r0.f27958y
            r2.addMovement(r1)
            android.view.VelocityTracker r2 = r0.f27958y
            int r3 = r0.f27949v
            float r3 = (float) r3
            r4 = 1000(0x3e8, float:1.401E-42)
            r2.computeCurrentVelocity(r4, r3)
            android.view.VelocityTracker r2 = r0.f27958y
            float r2 = r2.getYVelocity()
            int r2 = (int) r2
            r0.f27952w = r2
            r0.N0(r7)
        L_0x02e0:
            android.view.VelocityTracker r2 = r0.f27958y
            r2.clear()
            r2 = 110(0x6e, float:1.54E-43)
            r0.f27931m = r2
            android.view.MotionEvent r2 = r0.f27941qd
            if (r2 == 0) goto L_0x0304
            r2.recycle()
            r0.f27941qd = r5
            long r4 = r24.getEventTime()
            float r7 = r0.f27919h
            r9 = 0
            r2 = r4
            android.view.MotionEvent r2 = android.view.MotionEvent.obtain(r2, r4, r6, r7, r8, r9)
            super.dispatchTouchEvent(r2)
            r2.recycle()
        L_0x0304:
            r23.M0()
            boolean r2 = r0.f27933n
            if (r2 == 0) goto L_0x030e
            r0.f27933n = r10
            return r11
        L_0x030e:
            boolean r1 = super.dispatchTouchEvent(r24)
            return r1
        L_0x0313:
            r0.f27952w = r10
            android.view.VelocityTracker r3 = r0.f27958y
            r3.addMovement(r1)
            android.widget.Scroller r3 = r0.f27955x
            r3.forceFinished(r11)
            r0.f27919h = r9
            r0.f27921i = r8
            r0.f27909c = r10
            int r3 = r0.f27906b
            r0.f27911d = r3
            r0.f27933n = r10
            r0.f27937p = r10
            boolean r3 = super.dispatchTouchEvent(r24)
            r0.f27935o = r3
            com.scwang.smart.refresh.layout.constant.RefreshState r3 = r0.f27918gd
            com.scwang.smart.refresh.layout.constant.RefreshState r4 = com.scwang.smart.refresh.layout.constant.RefreshState.TwoLevel
            if (r3 != r4) goto L_0x034f
            float r3 = r0.f27921i
            int r4 = r23.getMeasuredHeight()
            float r4 = (float) r4
            r5 = 1065353216(0x3f800000, float:1.0)
            float r6 = r0.f27945sa
            float r5 = r5 - r6
            float r4 = r4 * r5
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L_0x034f
            r0.f27931m = r2
            boolean r1 = r0.f27935o
            return r1
        L_0x034f:
            z3.b r2 = r0.f27938pc
            if (r2 == 0) goto L_0x0356
            r2.d(r1)
        L_0x0356:
            return r11
        L_0x0357:
            return r10
        L_0x0358:
            boolean r1 = super.dispatchTouchEvent(r24)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* access modifiers changed from: protected */
    public boolean drawChild(Canvas canvas, View view, long j10) {
        Paint paint;
        Paint paint2;
        z3.b bVar = this.f27938pc;
        View view2 = bVar != null ? bVar.getView() : null;
        z3.a aVar = this.f27910cc;
        if (aVar != null && aVar.getView() == view) {
            if (!I0(this.B) || (!this.I && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int max = Math.max(view2.getTop() + view2.getPaddingTop() + this.f27906b, view.getTop());
                int i10 = this.f27926jd;
                if (!(i10 == 0 || (paint2 = this.f27905ad) == null)) {
                    paint2.setColor(i10);
                    if (this.f27910cc.getSpinnerStyle().f28037c) {
                        max = view.getBottom();
                    } else if (this.f27910cc.getSpinnerStyle() == com.scwang.smart.refresh.layout.constant.b.f28029d) {
                        max = view.getBottom() + this.f27906b;
                    }
                    canvas.drawRect(0.0f, (float) view.getTop(), (float) getWidth(), (float) max, this.f27905ad);
                }
                if ((this.D && this.f27910cc.getSpinnerStyle() == com.scwang.smart.refresh.layout.constant.b.f28031f) || this.f27910cc.getSpinnerStyle().f28037c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j10);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        z3.a aVar2 = this.f27912dc;
        if (aVar2 != null && aVar2.getView() == view) {
            if (!I0(this.C) || (!this.I && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int min = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.f27906b, view.getBottom());
                int i11 = this.f27928kd;
                if (!(i11 == 0 || (paint = this.f27905ad) == null)) {
                    paint.setColor(i11);
                    if (this.f27912dc.getSpinnerStyle().f28037c) {
                        min = view.getTop();
                    } else if (this.f27912dc.getSpinnerStyle() == com.scwang.smart.refresh.layout.constant.b.f28029d) {
                        min = view.getTop() + this.f27906b;
                    }
                    canvas.drawRect(0.0f, (float) min, (float) getWidth(), (float) view.getBottom(), this.f27905ad);
                }
                if ((this.E && this.f27912dc.getSpinnerStyle() == com.scwang.smart.refresh.layout.constant.b.f28031f) || this.f27912dc.getSpinnerStyle().f28037c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), min, view.getRight(), view.getBottom());
                    boolean drawChild2 = super.drawChild(canvas, view, j10);
                    canvas.restore();
                    return drawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j10);
    }

    /* JADX WARNING: type inference failed for: r3v2, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public z3.f e(@androidx.annotation.NonNull z3.d r3, int r4, int r5) {
        /*
            r2 = this;
            z3.a r0 = r2.f27910cc
            if (r0 == 0) goto L_0x000b
            android.view.View r0 = r0.getView()
            super.removeView(r0)
        L_0x000b:
            r2.f27910cc = r3
            r0 = 0
            r2.f27926jd = r0
            r2.f27930ld = r0
            com.scwang.smart.refresh.layout.constant.a r1 = com.scwang.smart.refresh.layout.constant.a.f28014c
            r2.E4 = r1
            if (r4 != 0) goto L_0x0019
            r4 = -1
        L_0x0019:
            if (r5 != 0) goto L_0x001c
            r5 = -2
        L_0x001c:
            com.scwang.smart.refresh.layout.SmartRefreshLayout$m r1 = new com.scwang.smart.refresh.layout.SmartRefreshLayout$m
            r1.<init>((int) r4, (int) r5)
            android.view.View r3 = r3.getView()
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            boolean r4 = r3 instanceof com.scwang.smart.refresh.layout.SmartRefreshLayout.m
            if (r4 == 0) goto L_0x0030
            r1 = r3
            com.scwang.smart.refresh.layout.SmartRefreshLayout$m r1 = (com.scwang.smart.refresh.layout.SmartRefreshLayout.m) r1
        L_0x0030:
            z3.a r3 = r2.f27910cc
            com.scwang.smart.refresh.layout.constant.b r3 = r3.getSpinnerStyle()
            boolean r3 = r3.f28036b
            if (r3 == 0) goto L_0x0048
            z3.a r3 = r2.f27910cc
            android.view.View r3 = r3.getView()
            int r4 = r2.getChildCount()
            super.addView(r3, r4, r1)
            goto L_0x0051
        L_0x0048:
            z3.a r3 = r2.f27910cc
            android.view.View r3 = r3.getView()
            super.addView(r3, r0, r1)
        L_0x0051:
            int[] r3 = r2.A
            if (r3 == 0) goto L_0x005c
            z3.a r4 = r2.f27910cc
            if (r4 == 0) goto L_0x005c
            r4.setPrimaryColors(r3)
        L_0x005c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.e(z3.d, int, int):z3.f");
    }

    public z3.f e0(float f10) {
        this.P7 = f10;
        z3.a aVar = this.f27912dc;
        if (aVar == null || !this.f27934nd) {
            this.S4 = this.S4.c();
        } else {
            if (f10 < 10.0f) {
                f10 *= (float) this.M4;
            }
            aVar.o(this.f27916fd, this.M4, (int) f10);
        }
        return this;
    }

    public z3.f f(boolean z10) {
        this.f27907b1 = z10;
        return this;
    }

    public boolean f0(int i10, int i11, float f10, boolean z10) {
        if (this.f27918gd != RefreshState.None || !I0(this.C) || this.f27950v1) {
            return false;
        }
        j jVar = new j(f10, i11, z10);
        setViceState(RefreshState.Loading);
        if (i10 > 0) {
            this.f27914ed.postDelayed(jVar, (long) i10);
            return true;
        }
        jVar.run();
        return true;
    }

    public z3.f g(@NonNull View view) {
        return j0(view, 0, 0);
    }

    public boolean g0() {
        return this.f27918gd == RefreshState.Refreshing;
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new m(getContext(), attributeSet);
    }

    @NonNull
    public ViewGroup getLayout() {
        return this;
    }

    public int getNestedScrollAxes() {
        return this.E3.a();
    }

    @Nullable
    public z3.c getRefreshFooter() {
        z3.a aVar = this.f27912dc;
        if (aVar instanceof z3.c) {
            return (z3.c) aVar;
        }
        return null;
    }

    @Nullable
    public z3.d getRefreshHeader() {
        z3.a aVar = this.f27910cc;
        if (aVar instanceof z3.d) {
            return (z3.d) aVar;
        }
        return null;
    }

    @NonNull
    public RefreshState getState() {
        return this.f27918gd;
    }

    public z3.f h(@NonNull z3.d dVar) {
        return e(dVar, 0, 0);
    }

    public z3.f h0(int i10) {
        this.f27915f = i10;
        return this;
    }

    public z3.f i(float f10) {
        this.P9 = f10;
        return this;
    }

    public z3.f i0(int i10) {
        return O(i10, true, Boolean.FALSE);
    }

    public boolean isNestedScrollingEnabled() {
        return this.W && (this.K || this.B || this.C);
    }

    public boolean j(int i10) {
        return f0(i10, this.f27915f, (this.P7 + this.P9) / 2.0f, false);
    }

    /* JADX WARNING: type inference failed for: r3v2, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public z3.f j0(@androidx.annotation.NonNull android.view.View r2, int r3, int r4) {
        /*
            r1 = this;
            z3.b r0 = r1.f27938pc
            if (r0 == 0) goto L_0x000b
            android.view.View r0 = r0.getView()
            super.removeView(r0)
        L_0x000b:
            r0 = -1
            if (r3 != 0) goto L_0x000f
            r3 = r0
        L_0x000f:
            if (r4 != 0) goto L_0x0012
            r4 = r0
        L_0x0012:
            com.scwang.smart.refresh.layout.SmartRefreshLayout$m r0 = new com.scwang.smart.refresh.layout.SmartRefreshLayout$m
            r0.<init>((int) r3, (int) r4)
            android.view.ViewGroup$LayoutParams r3 = r2.getLayoutParams()
            boolean r4 = r3 instanceof com.scwang.smart.refresh.layout.SmartRefreshLayout.m
            if (r4 == 0) goto L_0x0022
            r0 = r3
            com.scwang.smart.refresh.layout.SmartRefreshLayout$m r0 = (com.scwang.smart.refresh.layout.SmartRefreshLayout.m) r0
        L_0x0022:
            int r3 = r1.getChildCount()
            super.addView(r2, r3, r0)
            com.scwang.smart.refresh.layout.wrapper.a r3 = new com.scwang.smart.refresh.layout.wrapper.a
            r3.<init>(r2)
            r1.f27938pc = r3
            boolean r2 = r1.f27934nd
            if (r2 == 0) goto L_0x0055
            int r2 = r1.f27940q
            android.view.View r2 = r1.findViewById(r2)
            int r3 = r1.f27942r
            android.view.View r3 = r1.findViewById(r3)
            z3.b r4 = r1.f27938pc
            b4.j r0 = r1.f27957x2
            r4.c(r0)
            z3.b r4 = r1.f27938pc
            boolean r0 = r1.S
            r4.b(r0)
            z3.b r4 = r1.f27938pc
            z3.e r0 = r1.f27916fd
            r4.f(r0, r2, r3)
        L_0x0055:
            z3.a r2 = r1.f27910cc
            if (r2 == 0) goto L_0x006a
            com.scwang.smart.refresh.layout.constant.b r2 = r2.getSpinnerStyle()
            boolean r2 = r2.f28036b
            if (r2 == 0) goto L_0x006a
            z3.a r2 = r1.f27910cc
            android.view.View r2 = r2.getView()
            super.bringChildToFront(r2)
        L_0x006a:
            z3.a r2 = r1.f27912dc
            if (r2 == 0) goto L_0x007f
            com.scwang.smart.refresh.layout.constant.b r2 = r2.getSpinnerStyle()
            boolean r2 = r2.f28036b
            if (r2 == 0) goto L_0x007f
            z3.a r2 = r1.f27912dc
            android.view.View r2 = r2.getView()
            super.bringChildToFront(r2)
        L_0x007f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.j0(android.view.View, int, int):z3.f");
    }

    public z3.f k(boolean z10) {
        this.G = z10;
        this.f27908b2 = true;
        return this;
    }

    public z3.f k0() {
        return t0(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f27924id))), 300) << 16, true, true);
    }

    public z3.f l(float f10) {
        return o(com.scwang.smart.refresh.layout.util.a.c(f10));
    }

    public z3.f l0(b4.f fVar) {
        this.f27953w2 = fVar;
        return this;
    }

    public z3.f m(int i10) {
        this.f27940q = i10;
        return this;
    }

    public z3.f m0(float f10) {
        this.G6 = f10;
        z3.a aVar = this.f27910cc;
        if (aVar == null || !this.f27934nd) {
            this.E4 = this.E4.c();
        } else {
            if (f10 < 10.0f) {
                f10 *= (float) this.M3;
            }
            aVar.o(this.f27916fd, this.M3, (int) f10);
        }
        return this;
    }

    public z3.f n(boolean z10) {
        this.K = z10;
        return this;
    }

    public boolean n0() {
        return x(this.f27934nd ? 0 : 400, this.f27915f, (this.G6 + this.S7) / 2.0f, false);
    }

    public z3.f o(int i10) {
        if (i10 == this.M4) {
            return this;
        }
        com.scwang.smart.refresh.layout.constant.a aVar = this.S4;
        com.scwang.smart.refresh.layout.constant.a aVar2 = com.scwang.smart.refresh.layout.constant.a.f28023l;
        if (aVar.a(aVar2)) {
            this.M4 = i10;
            z3.a aVar3 = this.f27912dc;
            if (aVar3 == null || !this.f27934nd || !this.S4.f28028b) {
                this.S4 = com.scwang.smart.refresh.layout.constant.a.f28022k;
            } else {
                com.scwang.smart.refresh.layout.constant.b spinnerStyle = aVar3.getSpinnerStyle();
                if (spinnerStyle != com.scwang.smart.refresh.layout.constant.b.f28033h && !spinnerStyle.f28037c) {
                    View view = this.f27912dc.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f27903wd;
                    int i11 = 0;
                    view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((this.M4 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                    int i12 = marginLayoutParams.leftMargin;
                    int measuredHeight = (marginLayoutParams.topMargin + getMeasuredHeight()) - this.M5;
                    if (spinnerStyle != com.scwang.smart.refresh.layout.constant.b.f28029d) {
                        i11 = this.M4;
                    }
                    int i13 = measuredHeight - i11;
                    view.layout(i12, i13, view.getMeasuredWidth() + i12, view.getMeasuredHeight() + i13);
                }
                float f10 = this.P7;
                if (f10 < 10.0f) {
                    f10 *= (float) this.M4;
                }
                this.S4 = aVar2;
                this.f27912dc.o(this.f27916fd, this.M4, (int) f10);
            }
        }
        return this;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        z3.a aVar;
        b4.c cVar;
        super.onAttachedToWindow();
        boolean z10 = true;
        this.f27934nd = true;
        if (!isInEditMode()) {
            if (this.f27910cc == null && (cVar = f27901ud) != null) {
                z3.d a10 = cVar.a(getContext(), this);
                if (a10 != null) {
                    h(a10);
                } else {
                    throw new RuntimeException("DefaultRefreshHeaderCreator can not return null");
                }
            }
            if (this.f27912dc == null) {
                b4.b bVar = f27900td;
                if (bVar != null) {
                    z3.c a11 = bVar.a(getContext(), this);
                    if (a11 != null) {
                        Y(a11);
                    } else {
                        throw new RuntimeException("DefaultRefreshFooterCreator can not return null");
                    }
                }
            } else {
                if (!this.C && this.f27959y1) {
                    z10 = false;
                }
                this.C = z10;
            }
            if (this.f27938pc == null) {
                int childCount = getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = getChildAt(i10);
                    z3.a aVar2 = this.f27910cc;
                    if ((aVar2 == null || childAt != aVar2.getView()) && ((aVar = this.f27912dc) == null || childAt != aVar.getView())) {
                        this.f27938pc = new com.scwang.smart.refresh.layout.wrapper.a(childAt);
                    }
                }
            }
            if (this.f27938pc == null) {
                int c10 = com.scwang.smart.refresh.layout.util.a.c(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(b.c.srl_content_empty);
                super.addView(textView, 0, new m(-1, -1));
                com.scwang.smart.refresh.layout.wrapper.a aVar3 = new com.scwang.smart.refresh.layout.wrapper.a(textView);
                this.f27938pc = aVar3;
                aVar3.getView().setPadding(c10, c10, c10, c10);
            }
            View findViewById = findViewById(this.f27940q);
            View findViewById2 = findViewById(this.f27942r);
            this.f27938pc.c(this.f27957x2);
            this.f27938pc.b(this.S);
            this.f27938pc.f(this.f27916fd, findViewById, findViewById2);
            if (this.f27906b != 0) {
                L0(RefreshState.None);
                z3.b bVar2 = this.f27938pc;
                this.f27906b = 0;
                bVar2.i(0, this.f27944s, this.f27947t);
            }
        }
        int[] iArr = this.A;
        if (iArr != null) {
            z3.a aVar4 = this.f27910cc;
            if (aVar4 != null) {
                aVar4.setPrimaryColors(iArr);
            }
            z3.a aVar5 = this.f27912dc;
            if (aVar5 != null) {
                aVar5.setPrimaryColors(this.A);
            }
        }
        z3.b bVar3 = this.f27938pc;
        if (bVar3 != null) {
            super.bringChildToFront(bVar3.getView());
        }
        z3.a aVar6 = this.f27910cc;
        if (aVar6 != null && aVar6.getSpinnerStyle().f28036b) {
            super.bringChildToFront(this.f27910cc.getView());
        }
        z3.a aVar7 = this.f27912dc;
        if (aVar7 != null && aVar7.getSpinnerStyle().f28036b) {
            super.bringChildToFront(this.f27912dc.getView());
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f27934nd = false;
        this.f27959y1 = true;
        this.f27943rd = null;
        ValueAnimator valueAnimator = this.f27946sd;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f27946sd.removeAllUpdateListeners();
            this.f27946sd.setDuration(0);
            this.f27946sd.cancel();
            this.f27946sd = null;
        }
        z3.a aVar = this.f27910cc;
        if (aVar != null && this.f27918gd == RefreshState.Refreshing) {
            aVar.p(this, false);
        }
        z3.a aVar2 = this.f27912dc;
        if (aVar2 != null && this.f27918gd == RefreshState.Loading) {
            aVar2.p(this, false);
        }
        if (this.f27906b != 0) {
            this.f27916fd.g(0, true);
        }
        RefreshState refreshState = this.f27918gd;
        RefreshState refreshState2 = RefreshState.None;
        if (refreshState != refreshState2) {
            L0(refreshState2);
        }
        Handler handler = this.f27914ed;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
        }
        this.f27936od = false;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0052  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onFinishInflate() {
        /*
            r11 = this;
            super.onFinishInflate()
            int r0 = super.getChildCount()
            r1 = 3
            if (r0 > r1) goto L_0x009e
            r2 = -1
            r3 = 0
            r5 = r2
            r4 = r3
            r6 = r4
        L_0x000f:
            r7 = 2
            r8 = 1
            if (r4 >= r0) goto L_0x0033
            android.view.View r9 = super.getChildAt(r4)
            boolean r10 = com.scwang.smart.refresh.layout.util.a.e(r9)
            if (r10 == 0) goto L_0x0024
            if (r6 < r7) goto L_0x0021
            if (r4 != r8) goto L_0x0024
        L_0x0021:
            r5 = r4
            r6 = r7
            goto L_0x0030
        L_0x0024:
            boolean r7 = r9 instanceof z3.a
            if (r7 != 0) goto L_0x0030
            if (r6 >= r8) goto L_0x0030
            if (r4 <= 0) goto L_0x002e
            r6 = r8
            goto L_0x002f
        L_0x002e:
            r6 = r3
        L_0x002f:
            r5 = r4
        L_0x0030:
            int r4 = r4 + 1
            goto L_0x000f
        L_0x0033:
            if (r5 < 0) goto L_0x004d
            com.scwang.smart.refresh.layout.wrapper.a r4 = new com.scwang.smart.refresh.layout.wrapper.a
            android.view.View r6 = super.getChildAt(r5)
            r4.<init>(r6)
            r11.f27938pc = r4
            if (r5 != r8) goto L_0x0048
            if (r0 != r1) goto L_0x0045
            goto L_0x0046
        L_0x0045:
            r7 = r2
        L_0x0046:
            r1 = r3
            goto L_0x004f
        L_0x0048:
            if (r0 != r7) goto L_0x004d
            r1 = r2
            r7 = r8
            goto L_0x004f
        L_0x004d:
            r1 = r2
            r7 = r1
        L_0x004f:
            r4 = r3
        L_0x0050:
            if (r4 >= r0) goto L_0x009d
            android.view.View r5 = super.getChildAt(r4)
            if (r4 == r1) goto L_0x008b
            if (r4 == r7) goto L_0x0065
            if (r1 != r2) goto L_0x0065
            z3.a r6 = r11.f27910cc
            if (r6 != 0) goto L_0x0065
            boolean r6 = r5 instanceof z3.d
            if (r6 == 0) goto L_0x0065
            goto L_0x008b
        L_0x0065:
            if (r4 == r7) goto L_0x006d
            if (r7 != r2) goto L_0x009a
            boolean r6 = r5 instanceof z3.c
            if (r6 == 0) goto L_0x009a
        L_0x006d:
            boolean r6 = r11.C
            if (r6 != 0) goto L_0x0078
            boolean r6 = r11.f27959y1
            if (r6 != 0) goto L_0x0076
            goto L_0x0078
        L_0x0076:
            r6 = r3
            goto L_0x0079
        L_0x0078:
            r6 = r8
        L_0x0079:
            r11.C = r6
            boolean r6 = r5 instanceof z3.c
            if (r6 == 0) goto L_0x0082
            z3.c r5 = (z3.c) r5
            goto L_0x0088
        L_0x0082:
            com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper r6 = new com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper
            r6.<init>(r5)
            r5 = r6
        L_0x0088:
            r11.f27912dc = r5
            goto L_0x009a
        L_0x008b:
            boolean r6 = r5 instanceof z3.d
            if (r6 == 0) goto L_0x0092
            z3.d r5 = (z3.d) r5
            goto L_0x0098
        L_0x0092:
            com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper r6 = new com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper
            r6.<init>(r5)
            r5 = r6
        L_0x0098:
            r11.f27910cc = r5
        L_0x009a:
            int r4 = r4 + 1
            goto L_0x0050
        L_0x009d:
            return
        L_0x009e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "最多只支持3个子View，Most only support three sub view"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.onFinishInflate():void");
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = super.getChildAt(i15);
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(b.C0252b.srl_tag))) {
                z3.b bVar = this.f27938pc;
                boolean z11 = true;
                if (bVar != null && bVar.getView() == childAt) {
                    boolean z12 = isInEditMode() && this.I && I0(this.B) && this.f27910cc != null;
                    View view = this.f27938pc.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f27903wd;
                    int i16 = marginLayoutParams.leftMargin + paddingLeft;
                    int i17 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i16;
                    int measuredHeight = view.getMeasuredHeight() + i17;
                    if (z12 && J0(this.F, this.f27910cc)) {
                        int i18 = this.M3;
                        i17 += i18;
                        measuredHeight += i18;
                    }
                    view.layout(i16, i17, measuredWidth, measuredHeight);
                }
                z3.a aVar = this.f27910cc;
                if (aVar != null && aVar.getView() == childAt) {
                    boolean z13 = isInEditMode() && this.I && I0(this.B);
                    View view2 = this.f27910cc.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : f27903wd;
                    int i19 = marginLayoutParams2.leftMargin;
                    int i20 = marginLayoutParams2.topMargin + this.G5;
                    int measuredWidth2 = view2.getMeasuredWidth() + i19;
                    int measuredHeight2 = view2.getMeasuredHeight() + i20;
                    if (!z13 && this.f27910cc.getSpinnerStyle() == com.scwang.smart.refresh.layout.constant.b.f28029d) {
                        int i21 = this.M3;
                        i20 -= i21;
                        measuredHeight2 -= i21;
                    }
                    view2.layout(i19, i20, measuredWidth2, measuredHeight2);
                }
                z3.a aVar2 = this.f27912dc;
                if (aVar2 != null && aVar2.getView() == childAt) {
                    if (!isInEditMode() || !this.I || !I0(this.C)) {
                        z11 = false;
                    }
                    View view3 = this.f27912dc.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : f27903wd;
                    com.scwang.smart.refresh.layout.constant.b spinnerStyle = this.f27912dc.getSpinnerStyle();
                    int i22 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (marginLayoutParams3.topMargin + getMeasuredHeight()) - this.M5;
                    if (this.f27950v1 && this.f27956x1 && this.H && this.f27938pc != null && this.f27912dc.getSpinnerStyle() == com.scwang.smart.refresh.layout.constant.b.f28029d && I0(this.C)) {
                        View view4 = this.f27938pc.getView();
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == com.scwang.smart.refresh.layout.constant.b.f28033h) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.M5;
                    } else {
                        if (z11 || spinnerStyle == com.scwang.smart.refresh.layout.constant.b.f28032g || spinnerStyle == com.scwang.smart.refresh.layout.constant.b.f28031f) {
                            i14 = this.M4;
                        } else if (spinnerStyle.f28037c && this.f27906b < 0) {
                            i14 = Math.max(I0(this.C) ? -this.f27906b : 0, 0);
                        }
                        measuredHeight3 -= i14;
                    }
                    view3.layout(i22, measuredHeight3, view3.getMeasuredWidth() + i22, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x0204  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0225  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x023e  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x01fe  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onMeasure(int r18, int r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            boolean r3 = r17.isInEditMode()
            if (r3 == 0) goto L_0x0012
            boolean r3 = r0.I
            if (r3 == 0) goto L_0x0012
            r3 = 1
            goto L_0x0013
        L_0x0012:
            r3 = 0
        L_0x0013:
            int r6 = super.getChildCount()
            r7 = 0
            r8 = 0
            r9 = 0
        L_0x001a:
            if (r7 >= r6) goto L_0x031f
            android.view.View r10 = super.getChildAt(r7)
            int r11 = r10.getVisibility()
            r12 = 8
            if (r11 == r12) goto L_0x0316
            int r11 = a4.b.C0252b.srl_tag
            java.lang.Object r11 = r10.getTag(r11)
            java.lang.String r12 = "GONE"
            boolean r11 = r12.equals(r11)
            if (r11 == 0) goto L_0x0038
            goto L_0x0316
        L_0x0038:
            z3.a r11 = r0.f27910cc
            if (r11 == 0) goto L_0x0154
            android.view.View r11 = r11.getView()
            if (r11 != r10) goto L_0x0154
            z3.a r11 = r0.f27910cc
            android.view.View r11 = r11.getView()
            android.view.ViewGroup$LayoutParams r12 = r11.getLayoutParams()
            boolean r14 = r12 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r14 == 0) goto L_0x0054
            r14 = r12
            android.view.ViewGroup$MarginLayoutParams r14 = (android.view.ViewGroup.MarginLayoutParams) r14
            goto L_0x0056
        L_0x0054:
            android.view.ViewGroup$MarginLayoutParams r14 = f27903wd
        L_0x0056:
            int r4 = r14.leftMargin
            int r13 = r14.rightMargin
            int r4 = r4 + r13
            int r13 = r12.width
            int r4 = android.view.ViewGroup.getChildMeasureSpec(r1, r4, r13)
            int r13 = r0.M3
            com.scwang.smart.refresh.layout.constant.a r5 = r0.E4
            int r15 = r5.f28027a
            r16 = r6
            com.scwang.smart.refresh.layout.constant.a r6 = com.scwang.smart.refresh.layout.constant.a.f28020i
            int r6 = r6.f28027a
            if (r15 >= r6) goto L_0x00d7
            int r6 = r12.height
            if (r6 <= 0) goto L_0x008f
            int r13 = r14.bottomMargin
            int r6 = r6 + r13
            int r13 = r14.topMargin
            int r6 = r6 + r13
            com.scwang.smart.refresh.layout.constant.a r13 = com.scwang.smart.refresh.layout.constant.a.f28018g
            boolean r5 = r5.a(r13)
            if (r5 == 0) goto L_0x008d
            int r5 = r12.height
            int r12 = r14.bottomMargin
            int r5 = r5 + r12
            int r12 = r14.topMargin
            int r5 = r5 + r12
            r0.M3 = r5
            r0.E4 = r13
        L_0x008d:
            r13 = r6
            goto L_0x00d7
        L_0x008f:
            r5 = -2
            if (r6 != r5) goto L_0x00d7
            z3.a r5 = r0.f27910cc
            com.scwang.smart.refresh.layout.constant.b r5 = r5.getSpinnerStyle()
            com.scwang.smart.refresh.layout.constant.b r6 = com.scwang.smart.refresh.layout.constant.b.f28033h
            if (r5 != r6) goto L_0x00a2
            com.scwang.smart.refresh.layout.constant.a r5 = r0.E4
            boolean r5 = r5.f28028b
            if (r5 != 0) goto L_0x00d7
        L_0x00a2:
            int r5 = android.view.View.MeasureSpec.getSize(r19)
            int r6 = r14.bottomMargin
            int r5 = r5 - r6
            int r6 = r14.topMargin
            int r5 = r5 - r6
            r6 = 0
            int r5 = java.lang.Math.max(r5, r6)
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            int r12 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r6)
            r11.measure(r4, r12)
            int r6 = r11.getMeasuredHeight()
            if (r6 <= 0) goto L_0x00d7
            if (r6 == r5) goto L_0x00d6
            com.scwang.smart.refresh.layout.constant.a r5 = r0.E4
            com.scwang.smart.refresh.layout.constant.a r12 = com.scwang.smart.refresh.layout.constant.a.f28016e
            boolean r5 = r5.a(r12)
            if (r5 == 0) goto L_0x00d6
            int r5 = r14.bottomMargin
            int r6 = r6 + r5
            int r5 = r14.topMargin
            int r6 = r6 + r5
            r0.M3 = r6
            r0.E4 = r12
        L_0x00d6:
            r13 = -1
        L_0x00d7:
            z3.a r5 = r0.f27910cc
            com.scwang.smart.refresh.layout.constant.b r5 = r5.getSpinnerStyle()
            com.scwang.smart.refresh.layout.constant.b r6 = com.scwang.smart.refresh.layout.constant.b.f28033h
            if (r5 != r6) goto L_0x00e8
            int r13 = android.view.View.MeasureSpec.getSize(r19)
            r5 = -1
            r6 = 0
            goto L_0x0108
        L_0x00e8:
            z3.a r5 = r0.f27910cc
            com.scwang.smart.refresh.layout.constant.b r5 = r5.getSpinnerStyle()
            boolean r5 = r5.f28037c
            if (r5 == 0) goto L_0x0106
            if (r3 != 0) goto L_0x0106
            boolean r5 = r0.B
            boolean r5 = r0.I0(r5)
            if (r5 == 0) goto L_0x00ff
            int r5 = r0.f27906b
            goto L_0x0100
        L_0x00ff:
            r5 = 0
        L_0x0100:
            r6 = 0
            int r13 = java.lang.Math.max(r6, r5)
            goto L_0x0107
        L_0x0106:
            r6 = 0
        L_0x0107:
            r5 = -1
        L_0x0108:
            if (r13 == r5) goto L_0x011d
            int r5 = r14.bottomMargin
            int r13 = r13 - r5
            int r5 = r14.topMargin
            int r13 = r13 - r5
            int r5 = java.lang.Math.max(r13, r6)
            r6 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r6)
            r11.measure(r4, r5)
        L_0x011d:
            com.scwang.smart.refresh.layout.constant.a r4 = r0.E4
            boolean r5 = r4.f28028b
            if (r5 != 0) goto L_0x013f
            float r5 = r0.G6
            r6 = 1092616192(0x41200000, float:10.0)
            int r12 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r12 >= 0) goto L_0x012f
            int r6 = r0.M3
            float r6 = (float) r6
            float r5 = r5 * r6
        L_0x012f:
            com.scwang.smart.refresh.layout.constant.a r4 = r4.b()
            r0.E4 = r4
            z3.a r4 = r0.f27910cc
            z3.e r6 = r0.f27916fd
            int r12 = r0.M3
            int r5 = (int) r5
            r4.o(r6, r12, r5)
        L_0x013f:
            if (r3 == 0) goto L_0x0156
            boolean r4 = r0.B
            boolean r4 = r0.I0(r4)
            if (r4 == 0) goto L_0x0156
            int r4 = r11.getMeasuredWidth()
            int r8 = r8 + r4
            int r4 = r11.getMeasuredHeight()
            int r9 = r9 + r4
            goto L_0x0156
        L_0x0154:
            r16 = r6
        L_0x0156:
            z3.a r4 = r0.f27912dc
            if (r4 == 0) goto L_0x026f
            android.view.View r4 = r4.getView()
            if (r4 != r10) goto L_0x026f
            z3.a r4 = r0.f27912dc
            android.view.View r4 = r4.getView()
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            boolean r6 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r6 == 0) goto L_0x0172
            r6 = r5
            android.view.ViewGroup$MarginLayoutParams r6 = (android.view.ViewGroup.MarginLayoutParams) r6
            goto L_0x0174
        L_0x0172:
            android.view.ViewGroup$MarginLayoutParams r6 = f27903wd
        L_0x0174:
            int r11 = r6.leftMargin
            int r12 = r6.rightMargin
            int r11 = r11 + r12
            int r12 = r5.width
            int r11 = android.view.ViewGroup.getChildMeasureSpec(r1, r11, r12)
            int r12 = r0.M4
            com.scwang.smart.refresh.layout.constant.a r13 = r0.S4
            int r14 = r13.f28027a
            com.scwang.smart.refresh.layout.constant.a r15 = com.scwang.smart.refresh.layout.constant.a.f28020i
            int r15 = r15.f28027a
            if (r14 >= r15) goto L_0x01f3
            int r14 = r5.height
            if (r14 <= 0) goto L_0x01aa
            int r12 = r6.topMargin
            int r14 = r14 + r12
            int r12 = r6.bottomMargin
            int r12 = r12 + r14
            com.scwang.smart.refresh.layout.constant.a r14 = com.scwang.smart.refresh.layout.constant.a.f28018g
            boolean r13 = r13.a(r14)
            if (r13 == 0) goto L_0x01f3
            int r5 = r5.height
            int r13 = r6.topMargin
            int r5 = r5 + r13
            int r13 = r6.bottomMargin
            int r5 = r5 + r13
            r0.M4 = r5
            r0.S4 = r14
            goto L_0x01f3
        L_0x01aa:
            r5 = -2
            if (r14 != r5) goto L_0x01f3
            z3.a r5 = r0.f27912dc
            com.scwang.smart.refresh.layout.constant.b r5 = r5.getSpinnerStyle()
            com.scwang.smart.refresh.layout.constant.b r13 = com.scwang.smart.refresh.layout.constant.b.f28033h
            if (r5 != r13) goto L_0x01bd
            com.scwang.smart.refresh.layout.constant.a r5 = r0.S4
            boolean r5 = r5.f28028b
            if (r5 != 0) goto L_0x01f3
        L_0x01bd:
            int r5 = android.view.View.MeasureSpec.getSize(r19)
            int r13 = r6.bottomMargin
            int r5 = r5 - r13
            int r13 = r6.topMargin
            int r5 = r5 - r13
            r13 = 0
            int r5 = java.lang.Math.max(r5, r13)
            r13 = -2147483648(0xffffffff80000000, float:-0.0)
            int r13 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r13)
            r4.measure(r11, r13)
            int r13 = r4.getMeasuredHeight()
            if (r13 <= 0) goto L_0x01f3
            if (r13 == r5) goto L_0x01f1
            com.scwang.smart.refresh.layout.constant.a r5 = r0.S4
            com.scwang.smart.refresh.layout.constant.a r12 = com.scwang.smart.refresh.layout.constant.a.f28016e
            boolean r5 = r5.a(r12)
            if (r5 == 0) goto L_0x01f1
            int r5 = r6.topMargin
            int r13 = r13 + r5
            int r5 = r6.bottomMargin
            int r13 = r13 + r5
            r0.M4 = r13
            r0.S4 = r12
        L_0x01f1:
            r5 = -1
            goto L_0x01f4
        L_0x01f3:
            r5 = r12
        L_0x01f4:
            z3.a r12 = r0.f27912dc
            com.scwang.smart.refresh.layout.constant.b r12 = r12.getSpinnerStyle()
            com.scwang.smart.refresh.layout.constant.b r13 = com.scwang.smart.refresh.layout.constant.b.f28033h
            if (r12 != r13) goto L_0x0204
            int r5 = android.view.View.MeasureSpec.getSize(r19)
        L_0x0202:
            r12 = 0
            goto L_0x0222
        L_0x0204:
            z3.a r12 = r0.f27912dc
            com.scwang.smart.refresh.layout.constant.b r12 = r12.getSpinnerStyle()
            boolean r12 = r12.f28037c
            if (r12 == 0) goto L_0x0202
            if (r3 != 0) goto L_0x0202
            boolean r5 = r0.C
            boolean r5 = r0.I0(r5)
            if (r5 == 0) goto L_0x021c
            int r5 = r0.f27906b
            int r5 = -r5
            goto L_0x021d
        L_0x021c:
            r5 = 0
        L_0x021d:
            r12 = 0
            int r5 = java.lang.Math.max(r12, r5)
        L_0x0222:
            r13 = -1
            if (r5 == r13) goto L_0x0238
            int r13 = r6.bottomMargin
            int r5 = r5 - r13
            int r6 = r6.topMargin
            int r5 = r5 - r6
            int r5 = java.lang.Math.max(r5, r12)
            r6 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r6)
            r4.measure(r11, r5)
        L_0x0238:
            com.scwang.smart.refresh.layout.constant.a r5 = r0.S4
            boolean r6 = r5.f28028b
            if (r6 != 0) goto L_0x025a
            float r6 = r0.P7
            r11 = 1092616192(0x41200000, float:10.0)
            int r11 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r11 >= 0) goto L_0x024a
            int r11 = r0.M4
            float r11 = (float) r11
            float r6 = r6 * r11
        L_0x024a:
            com.scwang.smart.refresh.layout.constant.a r5 = r5.b()
            r0.S4 = r5
            z3.a r5 = r0.f27912dc
            z3.e r11 = r0.f27916fd
            int r13 = r0.M4
            int r6 = (int) r6
            r5.o(r11, r13, r6)
        L_0x025a:
            if (r3 == 0) goto L_0x0270
            boolean r5 = r0.C
            boolean r5 = r0.I0(r5)
            if (r5 == 0) goto L_0x0270
            int r5 = r4.getMeasuredWidth()
            int r8 = r8 + r5
            int r4 = r4.getMeasuredHeight()
            int r9 = r9 + r4
            goto L_0x0270
        L_0x026f:
            r12 = 0
        L_0x0270:
            z3.b r4 = r0.f27938pc
            if (r4 == 0) goto L_0x0319
            android.view.View r4 = r4.getView()
            if (r4 != r10) goto L_0x0319
            z3.b r4 = r0.f27938pc
            android.view.View r4 = r4.getView()
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            boolean r6 = r5 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r6 == 0) goto L_0x028c
            r6 = r5
            android.view.ViewGroup$MarginLayoutParams r6 = (android.view.ViewGroup.MarginLayoutParams) r6
            goto L_0x028e
        L_0x028c:
            android.view.ViewGroup$MarginLayoutParams r6 = f27903wd
        L_0x028e:
            z3.a r10 = r0.f27910cc
            if (r10 == 0) goto L_0x02a6
            boolean r10 = r0.B
            boolean r10 = r0.I0(r10)
            if (r10 == 0) goto L_0x02a6
            boolean r10 = r0.F
            z3.a r11 = r0.f27910cc
            boolean r10 = r0.J0(r10, r11)
            if (r10 == 0) goto L_0x02a6
            r10 = 1
            goto L_0x02a7
        L_0x02a6:
            r10 = r12
        L_0x02a7:
            z3.a r11 = r0.f27912dc
            if (r11 == 0) goto L_0x02bf
            boolean r11 = r0.C
            boolean r11 = r0.I0(r11)
            if (r11 == 0) goto L_0x02bf
            boolean r11 = r0.G
            z3.a r13 = r0.f27912dc
            boolean r11 = r0.J0(r11, r13)
            if (r11 == 0) goto L_0x02bf
            r11 = 1
            goto L_0x02c0
        L_0x02bf:
            r11 = r12
        L_0x02c0:
            int r13 = r17.getPaddingLeft()
            int r14 = r17.getPaddingRight()
            int r13 = r13 + r14
            int r14 = r6.leftMargin
            int r13 = r13 + r14
            int r14 = r6.rightMargin
            int r13 = r13 + r14
            int r14 = r5.width
            int r13 = android.view.ViewGroup.getChildMeasureSpec(r1, r13, r14)
            int r14 = r17.getPaddingTop()
            int r15 = r17.getPaddingBottom()
            int r14 = r14 + r15
            int r15 = r6.topMargin
            int r14 = r14 + r15
            int r15 = r6.bottomMargin
            int r14 = r14 + r15
            if (r3 == 0) goto L_0x02eb
            if (r10 == 0) goto L_0x02eb
            int r10 = r0.M3
            goto L_0x02ec
        L_0x02eb:
            r10 = r12
        L_0x02ec:
            int r14 = r14 + r10
            if (r3 == 0) goto L_0x02f4
            if (r11 == 0) goto L_0x02f4
            int r10 = r0.M4
            goto L_0x02f5
        L_0x02f4:
            r10 = r12
        L_0x02f5:
            int r14 = r14 + r10
            int r5 = r5.height
            int r5 = android.view.ViewGroup.getChildMeasureSpec(r2, r14, r5)
            r4.measure(r13, r5)
            int r5 = r4.getMeasuredWidth()
            int r10 = r6.leftMargin
            int r5 = r5 + r10
            int r10 = r6.rightMargin
            int r5 = r5 + r10
            int r8 = r8 + r5
            int r4 = r4.getMeasuredHeight()
            int r5 = r6.topMargin
            int r4 = r4 + r5
            int r5 = r6.bottomMargin
            int r4 = r4 + r5
            int r9 = r9 + r4
            goto L_0x0319
        L_0x0316:
            r16 = r6
            r12 = 0
        L_0x0319:
            int r7 = r7 + 1
            r6 = r16
            goto L_0x001a
        L_0x031f:
            int r3 = r17.getPaddingLeft()
            int r4 = r17.getPaddingRight()
            int r3 = r3 + r4
            int r8 = r8 + r3
            int r3 = r17.getPaddingTop()
            int r4 = r17.getPaddingBottom()
            int r3 = r3 + r4
            int r9 = r9 + r3
            int r3 = super.getSuggestedMinimumWidth()
            int r3 = java.lang.Math.max(r8, r3)
            int r1 = android.view.View.resolveSize(r3, r1)
            int r3 = super.getSuggestedMinimumHeight()
            int r3 = java.lang.Math.max(r9, r3)
            int r2 = android.view.View.resolveSize(r3, r2)
            super.setMeasuredDimension(r1, r2)
            int r1 = r17.getMeasuredWidth()
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            r0.f27925j = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.onMeasure(int, int):void");
    }

    public boolean onNestedFling(@NonNull View view, float f10, float f11, boolean z10) {
        return this.f27954w3.a(f10, f11, z10);
    }

    public boolean onNestedPreFling(@NonNull View view, float f10, float f11) {
        return (this.f27936od && f11 > 0.0f) || N0(-f11) || this.f27954w3.b(f10, f11);
    }

    public void onNestedPreScroll(@NonNull View view, int i10, int i11, @NonNull int[] iArr) {
        int i12 = this.f27960y2;
        int i13 = 0;
        if (i11 * i12 > 0) {
            if (Math.abs(i11) > Math.abs(this.f27960y2)) {
                int i14 = this.f27960y2;
                this.f27960y2 = 0;
                i13 = i14;
            } else {
                this.f27960y2 -= i11;
                i13 = i11;
            }
            K0((float) this.f27960y2);
        } else if (i11 > 0 && this.f27936od) {
            int i15 = i12 - i11;
            this.f27960y2 = i15;
            K0((float) i15);
            i13 = i11;
        }
        this.f27954w3.c(i10, i11 - i13, iArr, (int[]) null);
        iArr[1] = iArr[1] + i13;
    }

    public void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13) {
        ViewParent parent;
        b4.j jVar;
        b4.j jVar2;
        boolean f10 = this.f27954w3.f(i10, i11, i12, i13, this.V2);
        int i14 = i13 + this.V2[1];
        if ((i14 < 0 && ((this.B || this.K) && (this.f27960y2 != 0 || (jVar2 = this.f27957x2) == null || jVar2.a(this.f27938pc.getView())))) || (i14 > 0 && ((this.C || this.K) && (this.f27960y2 != 0 || (jVar = this.f27957x2) == null || jVar.b(this.f27938pc.getView()))))) {
            RefreshState refreshState = this.f27920hd;
            if (refreshState == RefreshState.None || refreshState.isOpening) {
                this.f27916fd.m(i14 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
                if (!f10 && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i15 = this.f27960y2 - i14;
            this.f27960y2 = i15;
            K0((float) i15);
        }
        if (this.f27936od && i11 < 0) {
            this.f27936od = false;
        }
    }

    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i10) {
        this.E3.b(view, view2, i10);
        this.f27954w3.r(i10 & 2);
        this.f27960y2 = this.f27906b;
        this.O2 = true;
        H0(0);
    }

    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i10) {
        return (isEnabled() && isNestedScrollingEnabled() && (i10 & 2) != 0) && (this.K || this.B || this.C);
    }

    public void onStopNestedScroll(@NonNull View view) {
        this.E3.d(view);
        this.O2 = false;
        this.f27960y2 = 0;
        M0();
        this.f27954w3.t();
    }

    public z3.f p() {
        return a(false);
    }

    public z3.f p0(boolean z10) {
        this.B = z10;
        return this;
    }

    public boolean q() {
        return this.f27918gd == RefreshState.Loading;
    }

    public void requestDisallowInterceptTouchEvent(boolean z10) {
        if (ViewCompat.W0(this.f27938pc.g())) {
            this.f27937p = z10;
            super.requestDisallowInterceptTouchEvent(z10);
        }
    }

    public z3.f s(boolean z10) {
        return t0(z10 ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f27924id))), 300) << 16 : 0, z10, false);
    }

    public z3.f s0() {
        return O(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f27924id))), 300) << 16, true, Boolean.TRUE);
    }

    public void setNestedScrollingEnabled(boolean z10) {
        this.W = z10;
        this.f27954w3.p(z10);
    }

    public z3.f setPrimaryColors(@ColorInt int... iArr) {
        z3.a aVar = this.f27910cc;
        if (aVar != null) {
            aVar.setPrimaryColors(iArr);
        }
        z3.a aVar2 = this.f27912dc;
        if (aVar2 != null) {
            aVar2.setPrimaryColors(iArr);
        }
        this.A = iArr;
        return this;
    }

    /* access modifiers changed from: protected */
    public void setStateDirectLoading(boolean z10) {
        RefreshState refreshState = this.f27918gd;
        RefreshState refreshState2 = RefreshState.Loading;
        if (refreshState != refreshState2) {
            this.f27924id = System.currentTimeMillis();
            this.f27936od = true;
            L0(refreshState2);
            b4.e eVar = this.f27951v2;
            if (eVar != null) {
                if (z10) {
                    eVar.m(this);
                }
            } else if (this.f27953w2 == null) {
                F(2000);
            }
            z3.a aVar = this.f27912dc;
            if (aVar != null) {
                float f10 = this.P7;
                if (f10 < 10.0f) {
                    f10 *= (float) this.M4;
                }
                aVar.f(this, this.M4, (int) f10);
            }
            b4.f fVar = this.f27953w2;
            if (fVar != null && (this.f27912dc instanceof z3.c)) {
                if (z10) {
                    fVar.m(this);
                }
                float f11 = this.P7;
                if (f11 < 10.0f) {
                    f11 *= (float) this.M4;
                }
                this.f27953w2.i((z3.c) this.f27912dc, this.M4, (int) f11);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void setStateLoading(boolean z10) {
        b bVar = new b(z10);
        L0(RefreshState.LoadReleased);
        ValueAnimator c10 = this.f27916fd.c(-this.M4);
        if (c10 != null) {
            c10.addListener(bVar);
        }
        z3.a aVar = this.f27912dc;
        if (aVar != null) {
            float f10 = this.P7;
            if (f10 < 10.0f) {
                f10 *= (float) this.M4;
            }
            aVar.h(this, this.M4, (int) f10);
        }
        b4.f fVar = this.f27953w2;
        if (fVar != null) {
            z3.a aVar2 = this.f27912dc;
            if (aVar2 instanceof z3.c) {
                float f11 = this.P7;
                if (f11 < 10.0f) {
                    f11 *= (float) this.M4;
                }
                fVar.s((z3.c) aVar2, this.M4, (int) f11);
            }
        }
        if (c10 == null) {
            bVar.onAnimationEnd((Animator) null);
        }
    }

    /* access modifiers changed from: protected */
    public void setStateRefreshing(boolean z10) {
        c cVar = new c(z10);
        L0(RefreshState.RefreshReleased);
        ValueAnimator c10 = this.f27916fd.c(this.M3);
        if (c10 != null) {
            c10.addListener(cVar);
        }
        z3.a aVar = this.f27910cc;
        if (aVar != null) {
            float f10 = this.G6;
            if (f10 < 10.0f) {
                f10 *= (float) this.M3;
            }
            aVar.h(this, this.M3, (int) f10);
        }
        b4.f fVar = this.f27953w2;
        if (fVar != null) {
            z3.a aVar2 = this.f27910cc;
            if (aVar2 instanceof z3.d) {
                float f11 = this.G6;
                if (f11 < 10.0f) {
                    f11 *= (float) this.M3;
                }
                fVar.d((z3.d) aVar2, this.M3, (int) f11);
            }
        }
        if (c10 == null) {
            cVar.onAnimationEnd((Animator) null);
        }
    }

    /* access modifiers changed from: protected */
    public void setViceState(RefreshState refreshState) {
        RefreshState refreshState2 = this.f27918gd;
        if (refreshState2.isDragging && refreshState2.isHeader != refreshState.isHeader) {
            L0(RefreshState.None);
        }
        if (this.f27920hd != refreshState) {
            this.f27920hd = refreshState;
        }
    }

    public z3.f t0(int i10, boolean z10, boolean z11) {
        int i11 = i10 >> 16;
        int i12 = (i10 << 16) >> 16;
        h hVar = new h(i11, z11, z10);
        if (i12 > 0) {
            this.f27914ed.postDelayed(hVar, (long) i12);
        } else {
            hVar.run();
        }
        return this;
    }

    public z3.f u0(@NonNull Interpolator interpolator) {
        this.f27961z = interpolator;
        return this;
    }

    /* JADX WARNING: type inference failed for: r3v2, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public z3.f v(@androidx.annotation.NonNull z3.c r3, int r4, int r5) {
        /*
            r2 = this;
            z3.a r0 = r2.f27912dc
            if (r0 == 0) goto L_0x000b
            android.view.View r0 = r0.getView()
            super.removeView(r0)
        L_0x000b:
            r2.f27912dc = r3
            r0 = 0
            r2.f27936od = r0
            r2.f27928kd = r0
            r2.f27956x1 = r0
            r2.f27932md = r0
            com.scwang.smart.refresh.layout.constant.a r1 = com.scwang.smart.refresh.layout.constant.a.f28014c
            r2.S4 = r1
            boolean r1 = r2.f27959y1
            if (r1 == 0) goto L_0x0025
            boolean r1 = r2.C
            if (r1 == 0) goto L_0x0023
            goto L_0x0025
        L_0x0023:
            r1 = r0
            goto L_0x0026
        L_0x0025:
            r1 = 1
        L_0x0026:
            r2.C = r1
            if (r4 != 0) goto L_0x002b
            r4 = -1
        L_0x002b:
            if (r5 != 0) goto L_0x002e
            r5 = -2
        L_0x002e:
            com.scwang.smart.refresh.layout.SmartRefreshLayout$m r1 = new com.scwang.smart.refresh.layout.SmartRefreshLayout$m
            r1.<init>((int) r4, (int) r5)
            android.view.View r3 = r3.getView()
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            boolean r4 = r3 instanceof com.scwang.smart.refresh.layout.SmartRefreshLayout.m
            if (r4 == 0) goto L_0x0042
            r1 = r3
            com.scwang.smart.refresh.layout.SmartRefreshLayout$m r1 = (com.scwang.smart.refresh.layout.SmartRefreshLayout.m) r1
        L_0x0042:
            z3.a r3 = r2.f27912dc
            com.scwang.smart.refresh.layout.constant.b r3 = r3.getSpinnerStyle()
            boolean r3 = r3.f28036b
            if (r3 == 0) goto L_0x005a
            z3.a r3 = r2.f27912dc
            android.view.View r3 = r3.getView()
            int r4 = r2.getChildCount()
            super.addView(r3, r4, r1)
            goto L_0x0063
        L_0x005a:
            z3.a r3 = r2.f27912dc
            android.view.View r3 = r3.getView()
            super.addView(r3, r0, r1)
        L_0x0063:
            int[] r3 = r2.A
            if (r3 == 0) goto L_0x006e
            z3.a r4 = r2.f27912dc
            if (r4 == 0) goto L_0x006e
            r4.setPrimaryColors(r3)
        L_0x006e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.v(z3.c, int, int):z3.f");
    }

    public z3.f v0(boolean z10) {
        this.f27922i1 = z10;
        return this;
    }

    public z3.f w() {
        return c0(true);
    }

    public z3.f w0(float f10) {
        this.f27929l = f10;
        return this;
    }

    public boolean x(int i10, int i11, float f10, boolean z10) {
        if (this.f27918gd != RefreshState.None || !I0(this.B)) {
            return false;
        }
        i iVar = new i(f10, i11, z10);
        setViceState(RefreshState.Refreshing);
        if (i10 > 0) {
            this.f27914ed.postDelayed(iVar, (long) i10);
            return true;
        }
        iVar.run();
        return true;
    }

    public z3.f x0(int i10) {
        this.G5 = i10;
        return this;
    }

    public z3.f y(float f10) {
        this.M5 = com.scwang.smart.refresh.layout.util.a.c(f10);
        return this;
    }

    public z3.f y0(int i10) {
        this.f27944s = i10;
        return this;
    }

    public z3.f z(float f10) {
        this.G5 = com.scwang.smart.refresh.layout.util.a.c(f10);
        return this;
    }
}

package com.lzf.easyfloat.widget.appfloat;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.WindowManager;
import com.lzf.easyfloat.interfaces.a;
import com.lzf.easyfloat.interfaces.e;
import gm.l;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00105\u001a\u000201\u0012\u0006\u0010:\u001a\u000206¢\u0006\u0004\b;\u0010<J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J&\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u0016\u0010\u001f\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0016\u0010 \u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0016\u0010\"\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0015R\u0016\u0010$\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0015R\u0016\u0010&\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0015R\u0014\u0010*\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010\u0015R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0017\u00105\u001a\u0002018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b\u001a\u00104R\u0017\u0010:\u001a\u0002068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b\u0017\u00109¨\u0006="}, d2 = {"Lcom/lzf/easyfloat/widget/appfloat/d;", "", "Landroid/view/View;", "view", "Landroid/view/WindowManager$LayoutParams;", "params", "Landroid/view/WindowManager;", "windowManager", "Lkotlin/d1;", "f", "b", "e", "", "g", "Landroid/view/MotionEvent;", "event", "h", "Landroid/graphics/Rect;", "a", "Landroid/graphics/Rect;", "parentRect", "I", "parentHeight", "c", "parentWidth", "", "d", "F", "lastX", "lastY", "leftDistance", "rightDistance", "topDistance", "i", "bottomDistance", "j", "minX", "k", "minY", "", "l", "[I", "location", "m", "emptyHeight", "", "n", "Z", "hasStatusBar", "Landroid/content/Context;", "o", "Landroid/content/Context;", "()Landroid/content/Context;", "context", "Lx3/a;", "p", "Lx3/a;", "()Lx3/a;", "config", "<init>", "(Landroid/content/Context;Lx3/a;)V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private Rect f27737a = new Rect();

    /* renamed from: b  reason: collision with root package name */
    private int f27738b;

    /* renamed from: c  reason: collision with root package name */
    private int f27739c;

    /* renamed from: d  reason: collision with root package name */
    private float f27740d;

    /* renamed from: e  reason: collision with root package name */
    private float f27741e;

    /* renamed from: f  reason: collision with root package name */
    private int f27742f;

    /* renamed from: g  reason: collision with root package name */
    private int f27743g;

    /* renamed from: h  reason: collision with root package name */
    private int f27744h;

    /* renamed from: i  reason: collision with root package name */
    private int f27745i;

    /* renamed from: j  reason: collision with root package name */
    private int f27746j;

    /* renamed from: k  reason: collision with root package name */
    private int f27747k;

    /* renamed from: l  reason: collision with root package name */
    private final int[] f27748l = new int[2];

    /* renamed from: m  reason: collision with root package name */
    private int f27749m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f27750n = true;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final Context f27751o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final x3.a f27752p;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    static final class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f27753a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WindowManager.LayoutParams f27754b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ WindowManager f27755c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ View f27756d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ ValueAnimator f27757e;

        a(boolean z10, WindowManager.LayoutParams layoutParams, WindowManager windowManager, View view, ValueAnimator valueAnimator) {
            this.f27753a = z10;
            this.f27754b = layoutParams;
            this.f27755c = windowManager;
            this.f27756d = view;
            this.f27757e = valueAnimator;
        }

        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            try {
                if (this.f27753a) {
                    WindowManager.LayoutParams layoutParams = this.f27754b;
                    f0.h(valueAnimator, "it");
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    if (animatedValue != null) {
                        layoutParams.x = ((Integer) animatedValue).intValue();
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                } else {
                    WindowManager.LayoutParams layoutParams2 = this.f27754b;
                    f0.h(valueAnimator, "it");
                    Object animatedValue2 = valueAnimator.getAnimatedValue();
                    if (animatedValue2 != null) {
                        layoutParams2.y = ((Integer) animatedValue2).intValue();
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                }
                this.f27755c.updateViewLayout(this.f27756d, this.f27754b);
            } catch (Exception unused) {
                this.f27757e.cancel();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/lzf/easyfloat/widget/appfloat/d$b", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lkotlin/d1;", "onAnimationRepeat", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
    public static final class b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f27758a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f27759b;

        b(d dVar, View view) {
            this.f27758a = dVar;
            this.f27759b = view;
        }

        public void onAnimationCancel(@Nullable Animator animator) {
            this.f27758a.b(this.f27759b);
        }

        public void onAnimationEnd(@Nullable Animator animator) {
            this.f27758a.b(this.f27759b);
        }

        public void onAnimationRepeat(@Nullable Animator animator) {
        }

        public void onAnimationStart(@Nullable Animator animator) {
            this.f27758a.c().Y(true);
        }
    }

    public d(@NotNull Context context, @NotNull x3.a aVar) {
        f0.q(context, "context");
        f0.q(aVar, "config");
        this.f27751o = context;
        this.f27752p = aVar;
    }

    /* access modifiers changed from: private */
    public final void b(View view) {
        a.C0280a a10;
        l<View, d1> h10;
        this.f27752p.Y(false);
        e B = this.f27752p.B();
        if (B != null) {
            B.b(view);
        }
        com.lzf.easyfloat.interfaces.a H = this.f27752p.H();
        if (H != null && (a10 = H.a()) != null && (h10 = a10.h()) != null) {
            d1 invoke = h10.invoke(view);
        }
    }

    private final void e(WindowManager.LayoutParams layoutParams, View view) {
        int i10 = layoutParams.x;
        this.f27742f = i10;
        this.f27743g = this.f27739c - (i10 + view.getRight());
        int i11 = layoutParams.y;
        this.f27744h = i11;
        this.f27745i = this.f27750n ? ((this.f27738b - g(view)) - this.f27744h) - view.getHeight() : (this.f27738b - i11) - view.getHeight();
        this.f27746j = Math.min(this.f27742f, this.f27743g);
        this.f27747k = Math.min(this.f27744h, this.f27745i);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002e, code lost:
        if (r9.f27750n != false) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003a, code lost:
        if (r9.f27750n != false) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003f, code lost:
        if (r9.f27750n != false) goto L_0x0041;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0041, code lost:
        r0 = r9.f27749m - g(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0049, code lost:
        r0 = r9.f27749m;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004b, code lost:
        r4 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004d, code lost:
        r0 = 0;
        r4 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0054, code lost:
        if (r0 < r3) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0057, code lost:
        r0 = r11.x;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005e, code lost:
        r0 = r0 + r3;
        r4 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0061, code lost:
        r4 = true;
        r0 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0063, code lost:
        r3 = new int[2];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0066, code lost:
        if (r4 == false) goto L_0x006b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0068, code lost:
        r5 = r11.x;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x006b, code lost:
        r5 = r11.y;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x006d, code lost:
        r3[0] = r5;
        r3[1] = r0;
        r0 = android.animation.ValueAnimator.ofInt(r3);
        r0.addUpdateListener(new com.lzf.easyfloat.widget.appfloat.d.a(r4, r11, r12, r10, r0));
        r0.addListener(new com.lzf.easyfloat.widget.appfloat.d.b(r9, r10));
        r0.start();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x008d, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        if (r0 < r3) goto L_0x0061;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void f(android.view.View r10, android.view.WindowManager.LayoutParams r11, android.view.WindowManager r12) {
        /*
            r9 = this;
            r9.e(r11, r10)
            x3.a r0 = r9.f27752p
            com.lzf.easyfloat.enums.SidePattern r0 = r0.T()
            int[] r1 = com.lzf.easyfloat.widget.appfloat.c.f27736c
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            r2 = 0
            switch(r0) {
                case 1: goto L_0x0061;
                case 2: goto L_0x005a;
                case 3: goto L_0x0050;
                case 4: goto L_0x004d;
                case 5: goto L_0x003d;
                case 6: goto L_0x0031;
                case 7: goto L_0x0017;
                default: goto L_0x0016;
            }
        L_0x0016:
            return
        L_0x0017:
            int r0 = r9.f27746j
            int r3 = r9.f27747k
            if (r0 >= r3) goto L_0x0024
            int r0 = r9.f27742f
            int r3 = r9.f27743g
            if (r0 >= r3) goto L_0x0057
            goto L_0x0061
        L_0x0024:
            int r0 = r9.f27744h
            int r3 = r9.f27745i
            if (r0 >= r3) goto L_0x002c
            r0 = r2
            goto L_0x004b
        L_0x002c:
            boolean r0 = r9.f27750n
            if (r0 == 0) goto L_0x0049
            goto L_0x0041
        L_0x0031:
            int r0 = r9.f27744h
            int r3 = r9.f27745i
            if (r0 >= r3) goto L_0x0038
            goto L_0x004d
        L_0x0038:
            boolean r0 = r9.f27750n
            if (r0 == 0) goto L_0x0049
            goto L_0x0041
        L_0x003d:
            boolean r0 = r9.f27750n
            if (r0 == 0) goto L_0x0049
        L_0x0041:
            int r0 = r9.f27749m
            int r3 = r9.g(r10)
            int r0 = r0 - r3
            goto L_0x004b
        L_0x0049:
            int r0 = r9.f27749m
        L_0x004b:
            r4 = r2
            goto L_0x0063
        L_0x004d:
            r0 = r2
            r4 = r0
            goto L_0x0063
        L_0x0050:
            int r0 = r9.f27742f
            int r3 = r9.f27743g
            if (r0 >= r3) goto L_0x0057
            goto L_0x0061
        L_0x0057:
            int r0 = r11.x
            goto L_0x005e
        L_0x005a:
            int r0 = r11.x
            int r3 = r9.f27743g
        L_0x005e:
            int r0 = r0 + r3
            r4 = r1
            goto L_0x0063
        L_0x0061:
            r4 = r1
            r0 = r2
        L_0x0063:
            r3 = 2
            int[] r3 = new int[r3]
            if (r4 == 0) goto L_0x006b
            int r5 = r11.x
            goto L_0x006d
        L_0x006b:
            int r5 = r11.y
        L_0x006d:
            r3[r2] = r5
            r3[r1] = r0
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofInt(r3)
            com.lzf.easyfloat.widget.appfloat.d$a r1 = new com.lzf.easyfloat.widget.appfloat.d$a
            r3 = r1
            r5 = r11
            r6 = r12
            r7 = r10
            r8 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            r0.addUpdateListener(r1)
            com.lzf.easyfloat.widget.appfloat.d$b r11 = new com.lzf.easyfloat.widget.appfloat.d$b
            r11.<init>(r9, r10)
            r0.addListener(r11)
            r0.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lzf.easyfloat.widget.appfloat.d.f(android.view.View, android.view.WindowManager$LayoutParams, android.view.WindowManager):void");
    }

    private final int g(View view) {
        return com.lzf.easyfloat.utils.b.f27678b.q(view);
    }

    @NotNull
    public final x3.a c() {
        return this.f27752p;
    }

    @NotNull
    public final Context d() {
        return this.f27751o;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v22, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v31, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v14, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v15, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v16, resolved type: boolean} */
    /* JADX WARNING: type inference failed for: r2v3 */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00ce, code lost:
        r1 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0113, code lost:
        if (r7.f27742f == r4) goto L_0x0164;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x015a, code lost:
        r0 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x015d, code lost:
        r1 = r7.f27739c - r8.getWidth();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0164, code lost:
        r11.x = r1;
        r11.y = r0;
        r10.updateViewLayout(r8, r11);
        r10 = r7.f27752p.B();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0171, code lost:
        if (r10 == null) goto L_0x0176;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0173, code lost:
        r10.a(r8, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0176, code lost:
        r10 = r7.f27752p.H();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x017c, code lost:
        if (r10 == null) goto L_0x0190;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x017e, code lost:
        r10 = r10.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0182, code lost:
        if (r10 == null) goto L_0x0190;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0184, code lost:
        r10 = r10.g();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0188, code lost:
        if (r10 == null) goto L_0x0190;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x018a, code lost:
        r8 = r10.invoke(r8, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0190, code lost:
        r7.f27740d = r9.getRawX();
        r7.f27741e = r9.getRawY();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:?, code lost:
        return;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(@org.jetbrains.annotations.NotNull android.view.View r8, @org.jetbrains.annotations.NotNull android.view.MotionEvent r9, @org.jetbrains.annotations.NotNull android.view.WindowManager r10, @org.jetbrains.annotations.NotNull android.view.WindowManager.LayoutParams r11) {
        /*
            r7 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.f0.q(r8, r0)
            java.lang.String r0 = "event"
            kotlin.jvm.internal.f0.q(r9, r0)
            java.lang.String r0 = "windowManager"
            kotlin.jvm.internal.f0.q(r10, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.f0.q(r11, r0)
            x3.a r0 = r7.f27752p
            com.lzf.easyfloat.interfaces.e r0 = r0.B()
            if (r0 == 0) goto L_0x001f
            r0.e(r8, r9)
        L_0x001f:
            x3.a r0 = r7.f27752p
            com.lzf.easyfloat.interfaces.a r0 = r0.H()
            if (r0 == 0) goto L_0x0039
            com.lzf.easyfloat.interfaces.a$a r0 = r0.a()
            if (r0 == 0) goto L_0x0039
            gm.p r0 = r0.k()
            if (r0 == 0) goto L_0x0039
            java.lang.Object r0 = r0.invoke(r8, r9)
            kotlin.d1 r0 = (kotlin.d1) r0
        L_0x0039:
            x3.a r0 = r7.f27752p
            boolean r0 = r0.D()
            r1 = 0
            if (r0 == 0) goto L_0x0226
            x3.a r0 = r7.f27752p
            boolean r0 = r0.V()
            if (r0 == 0) goto L_0x004c
            goto L_0x0226
        L_0x004c:
            int r0 = r9.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            r2 = 1
            if (r0 == 0) goto L_0x01e3
            if (r0 == r2) goto L_0x019e
            r3 = 2
            if (r0 == r3) goto L_0x005b
            return
        L_0x005b:
            float r0 = r9.getRawX()
            float r4 = r7.f27740d
            float r0 = r0 - r4
            float r4 = r9.getRawY()
            float r5 = r7.f27741e
            float r4 = r4 - r5
            x3.a r5 = r7.f27752p
            boolean r5 = r5.W()
            if (r5 != 0) goto L_0x007e
            float r5 = r0 * r0
            float r6 = r4 * r4
            float r5 = r5 + r6
            r6 = 81
            float r6 = (float) r6
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 >= 0) goto L_0x007e
            return
        L_0x007e:
            x3.a r5 = r7.f27752p
            r5.c0(r2)
            int r2 = r11.x
            int r0 = (int) r0
            int r2 = r2 + r0
            int r0 = r11.y
            int r4 = (int) r4
            int r0 = r0 + r4
            if (r2 >= 0) goto L_0x008f
            r2 = r1
            goto L_0x009f
        L_0x008f:
            int r4 = r7.f27739c
            int r5 = r8.getWidth()
            int r4 = r4 - r5
            if (r2 <= r4) goto L_0x009f
            int r2 = r7.f27739c
            int r4 = r8.getWidth()
            int r2 = r2 - r4
        L_0x009f:
            if (r0 >= 0) goto L_0x00a3
            r0 = r1
            goto L_0x00bd
        L_0x00a3:
            int r4 = r7.f27749m
            int r5 = r7.g(r8)
            int r4 = r4 - r5
            if (r0 <= r4) goto L_0x00bd
            boolean r4 = r7.f27750n
            if (r4 == 0) goto L_0x00b8
            int r0 = r7.f27749m
            int r4 = r7.g(r8)
            int r0 = r0 - r4
            goto L_0x00bd
        L_0x00b8:
            int r4 = r7.f27749m
            if (r0 <= r4) goto L_0x00bd
            r0 = r4
        L_0x00bd:
            x3.a r4 = r7.f27752p
            com.lzf.easyfloat.enums.SidePattern r4 = r4.T()
            int[] r5 = com.lzf.easyfloat.widget.appfloat.c.f27734a
            int r4 = r4.ordinal()
            r4 = r5[r4]
            switch(r4) {
                case 1: goto L_0x0164;
                case 2: goto L_0x015d;
                case 3: goto L_0x015a;
                case 4: goto L_0x0152;
                case 5: goto L_0x013e;
                case 6: goto L_0x0124;
                case 7: goto L_0x00d1;
                default: goto L_0x00ce;
            }
        L_0x00ce:
            r1 = r2
            goto L_0x0164
        L_0x00d1:
            float r3 = r9.getRawX()
            int r3 = (int) r3
            r7.f27742f = r3
            int r3 = r7.f27739c
            float r4 = r9.getRawX()
            int r4 = (int) r4
            int r3 = r3 - r4
            r7.f27743g = r3
            float r3 = r9.getRawY()
            int r3 = (int) r3
            android.graphics.Rect r4 = r7.f27737a
            int r4 = r4.top
            int r3 = r3 - r4
            r7.f27744h = r3
            int r3 = r7.f27738b
            int r3 = r3 + r4
            float r4 = r9.getRawY()
            int r4 = (int) r4
            int r3 = r3 - r4
            r7.f27745i = r3
            int r3 = r7.f27742f
            int r4 = r7.f27743g
            int r3 = java.lang.Math.min(r3, r4)
            r7.f27746j = r3
            int r3 = r7.f27744h
            int r4 = r7.f27745i
            int r3 = java.lang.Math.min(r3, r4)
            r7.f27747k = r3
            int r4 = r7.f27746j
            if (r4 >= r3) goto L_0x0116
            int r2 = r7.f27742f
            if (r2 != r4) goto L_0x015d
            goto L_0x0164
        L_0x0116:
            int r0 = r7.f27744h
            if (r0 != r3) goto L_0x011b
            goto L_0x015a
        L_0x011b:
            int r0 = r7.f27738b
            int r1 = r8.getHeight()
            int r0 = r0 - r1
            r1 = r0
            goto L_0x015a
        L_0x0124:
            float r0 = r9.getRawY()
            android.graphics.Rect r4 = r7.f27737a
            int r4 = r4.top
            float r4 = (float) r4
            float r0 = r0 - r4
            float r3 = (float) r3
            float r0 = r0 * r3
            int r3 = r7.f27738b
            float r4 = (float) r3
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x015a
            int r0 = r8.getHeight()
            int r3 = r3 - r0
            r1 = r3
            goto L_0x015a
        L_0x013e:
            float r2 = r9.getRawX()
            float r3 = (float) r3
            float r2 = r2 * r3
            int r3 = r7.f27739c
            float r4 = (float) r3
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x0164
            int r1 = r8.getWidth()
            int r3 = r3 - r1
            r1 = r3
            goto L_0x0164
        L_0x0152:
            int r0 = r7.f27738b
            int r1 = r8.getHeight()
            int r1 = r0 - r1
        L_0x015a:
            r0 = r1
            goto L_0x00ce
        L_0x015d:
            int r1 = r7.f27739c
            int r2 = r8.getWidth()
            int r1 = r1 - r2
        L_0x0164:
            r11.x = r1
            r11.y = r0
            r10.updateViewLayout(r8, r11)
            x3.a r10 = r7.f27752p
            com.lzf.easyfloat.interfaces.e r10 = r10.B()
            if (r10 == 0) goto L_0x0176
            r10.a(r8, r9)
        L_0x0176:
            x3.a r10 = r7.f27752p
            com.lzf.easyfloat.interfaces.a r10 = r10.H()
            if (r10 == 0) goto L_0x0190
            com.lzf.easyfloat.interfaces.a$a r10 = r10.a()
            if (r10 == 0) goto L_0x0190
            gm.p r10 = r10.g()
            if (r10 == 0) goto L_0x0190
            java.lang.Object r8 = r10.invoke(r8, r9)
            kotlin.d1 r8 = (kotlin.d1) r8
        L_0x0190:
            float r8 = r9.getRawX()
            r7.f27740d = r8
            float r8 = r9.getRawY()
            r7.f27741e = r8
            goto L_0x0225
        L_0x019e:
            x3.a r9 = r7.f27752p
            boolean r9 = r9.W()
            if (r9 != 0) goto L_0x01a7
            return
        L_0x01a7:
            x3.a r9 = r7.f27752p
            com.lzf.easyfloat.enums.SidePattern r9 = r9.T()
            int[] r0 = com.lzf.easyfloat.widget.appfloat.c.f27735b
            int r9 = r9.ordinal()
            r9 = r0[r9]
            switch(r9) {
                case 1: goto L_0x01c4;
                case 2: goto L_0x01c4;
                case 3: goto L_0x01c4;
                case 4: goto L_0x01c4;
                case 5: goto L_0x01c4;
                case 6: goto L_0x01c4;
                case 7: goto L_0x01c4;
                default: goto L_0x01b8;
            }
        L_0x01b8:
            x3.a r9 = r7.f27752p
            com.lzf.easyfloat.interfaces.e r9 = r9.B()
            if (r9 == 0) goto L_0x01c8
            r9.b(r8)
            goto L_0x01c8
        L_0x01c4:
            r7.f(r8, r11, r10)
            goto L_0x0225
        L_0x01c8:
            x3.a r9 = r7.f27752p
            com.lzf.easyfloat.interfaces.a r9 = r9.H()
            if (r9 == 0) goto L_0x0225
            com.lzf.easyfloat.interfaces.a$a r9 = r9.a()
            if (r9 == 0) goto L_0x0225
            gm.l r9 = r9.h()
            if (r9 == 0) goto L_0x0225
            java.lang.Object r8 = r9.invoke(r8)
            kotlin.d1 r8 = (kotlin.d1) r8
            goto L_0x0225
        L_0x01e3:
            x3.a r10 = r7.f27752p
            r10.c0(r1)
            float r10 = r9.getRawX()
            r7.f27740d = r10
            float r9 = r9.getRawY()
            r7.f27741e = r9
            com.lzf.easyfloat.utils.b r9 = com.lzf.easyfloat.utils.b.f27678b
            android.content.Context r10 = r7.f27751o
            int r9 = r9.f(r10)
            r7.f27739c = r9
            x3.a r9 = r7.f27752p
            com.lzf.easyfloat.interfaces.c r9 = r9.C()
            android.content.Context r10 = r7.f27751o
            int r9 = r9.a(r10)
            r7.f27738b = r9
            int[] r9 = r7.f27748l
            r8.getLocationOnScreen(r9)
            int[] r9 = r7.f27748l
            r9 = r9[r2]
            int r10 = r11.y
            if (r9 <= r10) goto L_0x021a
            r1 = r2
        L_0x021a:
            r7.f27750n = r1
            int r9 = r7.f27738b
            int r8 = r8.getHeight()
            int r9 = r9 - r8
            r7.f27749m = r9
        L_0x0225:
            return
        L_0x0226:
            x3.a r8 = r7.f27752p
            r8.c0(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lzf.easyfloat.widget.appfloat.d.h(android.view.View, android.view.MotionEvent, android.view.WindowManager, android.view.WindowManager$LayoutParams):void");
    }
}

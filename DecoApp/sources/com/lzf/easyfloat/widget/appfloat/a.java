package com.lzf.easyfloat.widget.appfloat;

import android.animation.Animator;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.core.app.NotificationCompat;
import com.lzf.easyfloat.enums.ShowPattern;
import com.lzf.easyfloat.interfaces.a;
import com.lzf.easyfloat.interfaces.e;
import com.lzf.easyfloat.interfaces.f;
import com.lzf.easyfloat.interfaces.g;
import com.lzf.easyfloat.widget.appfloat.ParentFrameLayout;
import com.tplink.tpm5.component.appwidget.i;
import gm.l;
import gm.q;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00104\u001a\u00020/\u0012\u0006\u0010;\u001a\u000205¢\u0006\u0004\b<\u0010=J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0003J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0002H\u0002J\u000f\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u0002R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b,\u0010-R\u0017\u00104\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\"\u0010;\u001a\u0002058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006>"}, d2 = {"Lcom/lzf/easyfloat/widget/appfloat/a;", "", "Lkotlin/d1;", "p", "f", "Landroid/view/View;", "view", "s", "floatingView", "h", "j", "g", "()Lkotlin/d1;", "", "visible", "", "needShow", "u", "i", "Landroid/view/WindowManager;", "a", "Landroid/view/WindowManager;", "o", "()Landroid/view/WindowManager;", "w", "(Landroid/view/WindowManager;)V", "windowManager", "Landroid/view/WindowManager$LayoutParams;", "b", "Landroid/view/WindowManager$LayoutParams;", "n", "()Landroid/view/WindowManager$LayoutParams;", "t", "(Landroid/view/WindowManager$LayoutParams;)V", "params", "Lcom/lzf/easyfloat/widget/appfloat/ParentFrameLayout;", "c", "Lcom/lzf/easyfloat/widget/appfloat/ParentFrameLayout;", "m", "()Lcom/lzf/easyfloat/widget/appfloat/ParentFrameLayout;", "r", "(Lcom/lzf/easyfloat/widget/appfloat/ParentFrameLayout;)V", "frameLayout", "Lcom/lzf/easyfloat/widget/appfloat/d;", "d", "Lcom/lzf/easyfloat/widget/appfloat/d;", "touchUtils", "Landroid/content/Context;", "e", "Landroid/content/Context;", "l", "()Landroid/content/Context;", "context", "Lx3/a;", "Lx3/a;", "k", "()Lx3/a;", "q", "(Lx3/a;)V", "config", "<init>", "(Landroid/content/Context;Lx3/a;)V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public WindowManager f27719a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public WindowManager.LayoutParams f27720b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private ParentFrameLayout f27721c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public d f27722d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Context f27723e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private x3.a f27724f;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/lzf/easyfloat/widget/appfloat/a$a", "Lcom/lzf/easyfloat/interfaces/f;", "Landroid/view/MotionEvent;", "event", "Lkotlin/d1;", "a", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.lzf.easyfloat.widget.appfloat.a$a  reason: collision with other inner class name */
    public static final class C0282a implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f27725a;

        C0282a(a aVar) {
            this.f27725a = aVar;
        }

        public void a(@NotNull MotionEvent motionEvent) {
            f0.q(motionEvent, NotificationCompat.f8192u0);
            d c10 = a.c(this.f27725a);
            ParentFrameLayout m10 = this.f27725a.m();
            if (m10 == null) {
                f0.L();
            }
            c10.h(m10, motionEvent, this.f27725a.o(), this.f27725a.n());
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/lzf/easyfloat/widget/appfloat/a$b", "Lcom/lzf/easyfloat/widget/appfloat/ParentFrameLayout$a;", "Lkotlin/d1;", "a", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
    public static final class b implements ParentFrameLayout.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f27726a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f27727b;

        b(a aVar, View view) {
            this.f27726a = aVar;
            this.f27727b = view;
        }

        public void a() {
            a.C0280a a10;
            q<Boolean, String, View, d1> e10;
            a aVar = this.f27726a;
            aVar.s(aVar.m());
            x3.a k10 = this.f27726a.k();
            if (k10.E() || ((k10.S() == ShowPattern.BACKGROUND && com.lzf.easyfloat.utils.d.f27683c.g()) || (k10.S() == ShowPattern.FOREGROUND && !com.lzf.easyfloat.utils.d.f27683c.g()))) {
                a.v(this.f27726a, 8, false, 2, (Object) null);
            } else {
                a aVar2 = this.f27726a;
                View view = this.f27727b;
                f0.h(view, "floatingView");
                aVar2.h(view);
            }
            k10.n0(this.f27727b);
            g M = k10.M();
            if (M != null) {
                M.a(this.f27727b);
            }
            e B = k10.B();
            if (B != null) {
                B.d(true, (String) null, this.f27727b);
            }
            com.lzf.easyfloat.interfaces.a H = k10.H();
            if (H != null && (a10 = H.a()) != null && (e10 = a10.e()) != null) {
                d1 invoke = e10.invoke(Boolean.TRUE, null, this.f27727b);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/lzf/easyfloat/widget/appfloat/a$c", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lkotlin/d1;", "onAnimationRepeat", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
    public static final class c implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f27728a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f27729b;

        c(a aVar, View view) {
            this.f27728a = aVar;
            this.f27729b = view;
        }

        public void onAnimationCancel(@Nullable Animator animator) {
        }

        public void onAnimationEnd(@Nullable Animator animator) {
            this.f27728a.k().Y(false);
            this.f27728a.n().flags = 40;
        }

        public void onAnimationRepeat(@Nullable Animator animator) {
        }

        public void onAnimationStart(@Nullable Animator animator) {
            this.f27729b.setVisibility(0);
            this.f27728a.k().Y(true);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/lzf/easyfloat/widget/appfloat/a$d", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lkotlin/d1;", "onAnimationRepeat", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
    public static final class d implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f27730a;

        d(a aVar) {
            this.f27730a = aVar;
        }

        public void onAnimationCancel(@Nullable Animator animator) {
        }

        public void onAnimationEnd(@Nullable Animator animator) {
            this.f27730a.j();
        }

        public void onAnimationRepeat(@Nullable Animator animator) {
        }

        public void onAnimationStart(@Nullable Animator animator) {
            this.f27730a.k().Y(true);
        }
    }

    public a(@NotNull Context context, @NotNull x3.a aVar) {
        f0.q(context, "context");
        f0.q(aVar, "config");
        this.f27723e = context;
        this.f27724f = aVar;
    }

    public static final /* synthetic */ d c(a aVar) {
        d dVar = aVar.f27722d;
        if (dVar == null) {
            f0.S("touchUtils");
        }
        return dVar;
    }

    private final void f() {
        ParentFrameLayout parentFrameLayout = new ParentFrameLayout(this.f27723e, this.f27724f, (AttributeSet) null, 0, 12, (u) null);
        this.f27721c = parentFrameLayout;
        parentFrameLayout.setTag(this.f27724f.I());
        LayoutInflater from = LayoutInflater.from(this.f27723e);
        Integer N = this.f27724f.N();
        if (N == null) {
            f0.L();
        }
        View inflate = from.inflate(N.intValue(), this.f27721c, true);
        f0.h(inflate, "floatingView");
        inflate.setVisibility(4);
        WindowManager windowManager = this.f27719a;
        if (windowManager == null) {
            f0.S("windowManager");
        }
        ParentFrameLayout parentFrameLayout2 = this.f27721c;
        WindowManager.LayoutParams layoutParams = this.f27720b;
        if (layoutParams == null) {
            f0.S("params");
        }
        windowManager.addView(parentFrameLayout2, layoutParams);
        ParentFrameLayout parentFrameLayout3 = this.f27721c;
        if (parentFrameLayout3 != null) {
            parentFrameLayout3.setTouchListener(new C0282a(this));
        }
        ParentFrameLayout parentFrameLayout4 = this.f27721c;
        if (parentFrameLayout4 != null) {
            parentFrameLayout4.setLayoutListener(new b(this, inflate));
        }
    }

    /* access modifiers changed from: private */
    public final void h(View view) {
        if (this.f27721c != null && !this.f27724f.V()) {
            ParentFrameLayout parentFrameLayout = this.f27721c;
            if (parentFrameLayout == null) {
                f0.L();
            }
            WindowManager.LayoutParams layoutParams = this.f27720b;
            if (layoutParams == null) {
                f0.S("params");
            }
            WindowManager windowManager = this.f27719a;
            if (windowManager == null) {
                f0.S("windowManager");
            }
            Animator a10 = new com.lzf.easyfloat.anim.b(parentFrameLayout, layoutParams, windowManager, this.f27724f).a();
            if (a10 != null) {
                WindowManager.LayoutParams layoutParams2 = this.f27720b;
                if (layoutParams2 == null) {
                    f0.S("params");
                }
                layoutParams2.flags = 552;
                a10.addListener(new c(this, view));
                a10.start();
                return;
            }
            view.setVisibility(0);
            WindowManager windowManager2 = this.f27719a;
            if (windowManager2 == null) {
                f0.S("windowManager");
            }
            WindowManager.LayoutParams layoutParams3 = this.f27720b;
            if (layoutParams3 == null) {
                f0.S("params");
            }
            windowManager2.updateViewLayout(view, layoutParams3);
        }
    }

    /* access modifiers changed from: private */
    public final void j() {
        try {
            this.f27724f.Y(false);
            b.f27733c.h(this.f27724f.I());
            WindowManager windowManager = this.f27719a;
            if (windowManager == null) {
                f0.S("windowManager");
            }
            windowManager.removeView(this.f27721c);
        } catch (Exception e10) {
            com.lzf.easyfloat.utils.e eVar = com.lzf.easyfloat.utils.e.f27686c;
            eVar.c("浮窗关闭出现异常：" + e10);
        }
    }

    private final void p() {
        Object systemService = this.f27723e.getSystemService("window");
        if (systemService != null) {
            this.f27719a = (WindowManager) systemService;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.type = Build.VERSION.SDK_INT >= 26 ? 2038 : i.f60169r;
            layoutParams.format = 1;
            layoutParams.gravity = 8388659;
            layoutParams.flags = 40;
            int i10 = -1;
            layoutParams.width = this.f27724f.U() ? -1 : -2;
            if (!this.f27724f.L()) {
                i10 = -2;
            }
            layoutParams.height = i10;
            if (true ^ f0.g(this.f27724f.P(), new Pair(0, 0))) {
                layoutParams.x = this.f27724f.P().getFirst().intValue();
                layoutParams.y = this.f27724f.P().getSecond().intValue();
            }
            this.f27720b = layoutParams;
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0059, code lost:
        if (r0 == null) goto L_0x0077;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0070, code lost:
        if (r0 == null) goto L_0x0077;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0075, code lost:
        if (r0 == null) goto L_0x0077;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0077, code lost:
        kotlin.jvm.internal.f0.S("params");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x007a, code lost:
        r1 = r1 - r7.getHeight();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0092, code lost:
        if (r0 == null) goto L_0x00b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00a9, code lost:
        if (r0 == null) goto L_0x00b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00ae, code lost:
        if (r0 == null) goto L_0x00b0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00b0, code lost:
        kotlin.jvm.internal.f0.S("params");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00b3, code lost:
        r1 = (r1 - r7.getHeight()) >> 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00ba, code lost:
        r0.y = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00dc, code lost:
        r1.x = r0;
     */
    @android.annotation.SuppressLint({"RtlHardcoded"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void s(android.view.View r7) {
        /*
            r6 = this;
            x3.a r0 = r6.f27724f
            kotlin.Pair r0 = r0.P()
            kotlin.Pair r1 = new kotlin.Pair
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.<init>(r2, r2)
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            r0 = r0 ^ 1
            if (r0 != 0) goto L_0x0127
            if (r7 != 0) goto L_0x001c
            goto L_0x0127
        L_0x001c:
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            android.view.WindowManager r1 = r6.f27719a
            java.lang.String r2 = "windowManager"
            if (r1 != 0) goto L_0x002a
            kotlin.jvm.internal.f0.S(r2)
        L_0x002a:
            android.view.Display r1 = r1.getDefaultDisplay()
            r1.getRectSize(r0)
            int r1 = r0.bottom
            com.lzf.easyfloat.utils.b r3 = com.lzf.easyfloat.utils.b.f27678b
            int r3 = r3.q(r7)
            int r1 = r1 - r3
            x3.a r3 = r6.f27724f
            int r3 = r3.J()
            java.lang.String r4 = "params"
            switch(r3) {
                case 1: goto L_0x00cc;
                case 5: goto L_0x00bd;
                case 16: goto L_0x00ac;
                case 17: goto L_0x0095;
                case 19: goto L_0x00ac;
                case 21: goto L_0x0080;
                case 49: goto L_0x00cc;
                case 53: goto L_0x00bd;
                case 80: goto L_0x0073;
                case 81: goto L_0x005c;
                case 83: goto L_0x0073;
                case 85: goto L_0x0047;
                case 8388613: goto L_0x00bd;
                case 8388627: goto L_0x00ac;
                case 8388629: goto L_0x0080;
                case 8388661: goto L_0x00bd;
                case 8388691: goto L_0x0073;
                case 8388693: goto L_0x0047;
                default: goto L_0x0045;
            }
        L_0x0045:
            goto L_0x00de
        L_0x0047:
            android.view.WindowManager$LayoutParams r3 = r6.f27720b
            if (r3 != 0) goto L_0x004e
            kotlin.jvm.internal.f0.S(r4)
        L_0x004e:
            int r0 = r0.right
            int r5 = r7.getWidth()
            int r0 = r0 - r5
            r3.x = r0
            android.view.WindowManager$LayoutParams r0 = r6.f27720b
            if (r0 != 0) goto L_0x007a
            goto L_0x0077
        L_0x005c:
            android.view.WindowManager$LayoutParams r3 = r6.f27720b
            if (r3 != 0) goto L_0x0063
            kotlin.jvm.internal.f0.S(r4)
        L_0x0063:
            int r0 = r0.right
            int r5 = r7.getWidth()
            int r0 = r0 - r5
            int r0 = r0 >> 1
            r3.x = r0
            android.view.WindowManager$LayoutParams r0 = r6.f27720b
            if (r0 != 0) goto L_0x007a
            goto L_0x0077
        L_0x0073:
            android.view.WindowManager$LayoutParams r0 = r6.f27720b
            if (r0 != 0) goto L_0x007a
        L_0x0077:
            kotlin.jvm.internal.f0.S(r4)
        L_0x007a:
            int r3 = r7.getHeight()
            int r1 = r1 - r3
            goto L_0x00ba
        L_0x0080:
            android.view.WindowManager$LayoutParams r3 = r6.f27720b
            if (r3 != 0) goto L_0x0087
            kotlin.jvm.internal.f0.S(r4)
        L_0x0087:
            int r0 = r0.right
            int r5 = r7.getWidth()
            int r0 = r0 - r5
            r3.x = r0
            android.view.WindowManager$LayoutParams r0 = r6.f27720b
            if (r0 != 0) goto L_0x00b3
            goto L_0x00b0
        L_0x0095:
            android.view.WindowManager$LayoutParams r3 = r6.f27720b
            if (r3 != 0) goto L_0x009c
            kotlin.jvm.internal.f0.S(r4)
        L_0x009c:
            int r0 = r0.right
            int r5 = r7.getWidth()
            int r0 = r0 - r5
            int r0 = r0 >> 1
            r3.x = r0
            android.view.WindowManager$LayoutParams r0 = r6.f27720b
            if (r0 != 0) goto L_0x00b3
            goto L_0x00b0
        L_0x00ac:
            android.view.WindowManager$LayoutParams r0 = r6.f27720b
            if (r0 != 0) goto L_0x00b3
        L_0x00b0:
            kotlin.jvm.internal.f0.S(r4)
        L_0x00b3:
            int r3 = r7.getHeight()
            int r1 = r1 - r3
            int r1 = r1 >> 1
        L_0x00ba:
            r0.y = r1
            goto L_0x00de
        L_0x00bd:
            android.view.WindowManager$LayoutParams r1 = r6.f27720b
            if (r1 != 0) goto L_0x00c4
            kotlin.jvm.internal.f0.S(r4)
        L_0x00c4:
            int r0 = r0.right
            int r3 = r7.getWidth()
            int r0 = r0 - r3
            goto L_0x00dc
        L_0x00cc:
            android.view.WindowManager$LayoutParams r1 = r6.f27720b
            if (r1 != 0) goto L_0x00d3
            kotlin.jvm.internal.f0.S(r4)
        L_0x00d3:
            int r0 = r0.right
            int r3 = r7.getWidth()
            int r0 = r0 - r3
            int r0 = r0 >> 1
        L_0x00dc:
            r1.x = r0
        L_0x00de:
            android.view.WindowManager$LayoutParams r0 = r6.f27720b
            if (r0 != 0) goto L_0x00e5
            kotlin.jvm.internal.f0.S(r4)
        L_0x00e5:
            int r1 = r0.x
            x3.a r3 = r6.f27724f
            kotlin.Pair r3 = r3.R()
            java.lang.Object r3 = r3.getFirst()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            int r1 = r1 + r3
            r0.x = r1
            android.view.WindowManager$LayoutParams r0 = r6.f27720b
            if (r0 != 0) goto L_0x0101
            kotlin.jvm.internal.f0.S(r4)
        L_0x0101:
            int r1 = r0.y
            x3.a r3 = r6.f27724f
            kotlin.Pair r3 = r3.R()
            java.lang.Object r3 = r3.getSecond()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            int r1 = r1 + r3
            r0.y = r1
            android.view.WindowManager r0 = r6.f27719a
            if (r0 != 0) goto L_0x011d
            kotlin.jvm.internal.f0.S(r2)
        L_0x011d:
            android.view.WindowManager$LayoutParams r1 = r6.f27720b
            if (r1 != 0) goto L_0x0124
            kotlin.jvm.internal.f0.S(r4)
        L_0x0124:
            r0.updateViewLayout(r7, r1)
        L_0x0127:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lzf.easyfloat.widget.appfloat.a.s(android.view.View):void");
    }

    public static /* synthetic */ void v(a aVar, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        aVar.u(i10, z10);
    }

    @Nullable
    public final d1 g() {
        a.C0280a a10;
        q<Boolean, String, View, d1> e10;
        try {
            this.f27722d = new d(this.f27723e, this.f27724f);
            p();
            f();
            this.f27724f.r0(true);
            return d1.f92397a;
        } catch (Exception e11) {
            e B = this.f27724f.B();
            if (B != null) {
                B.d(false, String.valueOf(e11), (View) null);
            }
            com.lzf.easyfloat.interfaces.a H = this.f27724f.H();
            if (H == null || (a10 = H.a()) == null || (e10 = a10.e()) == null) {
                return null;
            }
            return e10.invoke(Boolean.FALSE, String.valueOf(e11), null);
        }
    }

    public final void i() {
        if (this.f27721c != null && !this.f27724f.V()) {
            ParentFrameLayout parentFrameLayout = this.f27721c;
            if (parentFrameLayout == null) {
                f0.L();
            }
            WindowManager.LayoutParams layoutParams = this.f27720b;
            if (layoutParams == null) {
                f0.S("params");
            }
            WindowManager windowManager = this.f27719a;
            if (windowManager == null) {
                f0.S("windowManager");
            }
            Animator b10 = new com.lzf.easyfloat.anim.b(parentFrameLayout, layoutParams, windowManager, this.f27724f).b();
            if (b10 == null) {
                j();
                return;
            }
            WindowManager.LayoutParams layoutParams2 = this.f27720b;
            if (layoutParams2 == null) {
                f0.S("params");
            }
            layoutParams2.flags = 552;
            b10.addListener(new d(this));
            b10.start();
        }
    }

    @NotNull
    public final x3.a k() {
        return this.f27724f;
    }

    @NotNull
    public final Context l() {
        return this.f27723e;
    }

    @Nullable
    public final ParentFrameLayout m() {
        return this.f27721c;
    }

    @NotNull
    public final WindowManager.LayoutParams n() {
        WindowManager.LayoutParams layoutParams = this.f27720b;
        if (layoutParams == null) {
            f0.S("params");
        }
        return layoutParams;
    }

    @NotNull
    public final WindowManager o() {
        WindowManager windowManager = this.f27719a;
        if (windowManager == null) {
            f0.S("windowManager");
        }
        return windowManager;
    }

    public final void q(@NotNull x3.a aVar) {
        f0.q(aVar, "<set-?>");
        this.f27724f = aVar;
    }

    public final void r(@Nullable ParentFrameLayout parentFrameLayout) {
        this.f27721c = parentFrameLayout;
    }

    public final void t(@NotNull WindowManager.LayoutParams layoutParams) {
        f0.q(layoutParams, "<set-?>");
        this.f27720b = layoutParams;
    }

    public final void u(int i10, boolean z10) {
        l<View, d1> lVar;
        a.C0280a a10;
        a.C0280a a11;
        ParentFrameLayout parentFrameLayout = this.f27721c;
        if (parentFrameLayout != null) {
            if (parentFrameLayout == null) {
                f0.L();
            }
            if (parentFrameLayout.getChildCount() >= 1) {
                this.f27724f.p0(z10);
                ParentFrameLayout parentFrameLayout2 = this.f27721c;
                if (parentFrameLayout2 == null) {
                    f0.L();
                }
                parentFrameLayout2.setVisibility(i10);
                ParentFrameLayout parentFrameLayout3 = this.f27721c;
                if (parentFrameLayout3 == null) {
                    f0.L();
                }
                View childAt = parentFrameLayout3.getChildAt(0);
                if (i10 == 0) {
                    this.f27724f.r0(true);
                    e B = this.f27724f.B();
                    if (B != null) {
                        f0.h(childAt, "view");
                        B.f(childAt);
                    }
                    com.lzf.easyfloat.interfaces.a H = this.f27724f.H();
                    if (H == null || (a11 = H.a()) == null || (lVar = a11.j()) == null) {
                        return;
                    }
                } else {
                    this.f27724f.r0(false);
                    e B2 = this.f27724f.B();
                    if (B2 != null) {
                        f0.h(childAt, "view");
                        B2.c(childAt);
                    }
                    com.lzf.easyfloat.interfaces.a H2 = this.f27724f.H();
                    if (H2 == null || (a10 = H2.a()) == null || (lVar = a10.i()) == null) {
                        return;
                    }
                }
                f0.h(childAt, "view");
                d1 invoke = lVar.invoke(childAt);
            }
        }
    }

    public final void w(@NotNull WindowManager windowManager) {
        f0.q(windowManager, "<set-?>");
        this.f27719a = windowManager;
    }
}

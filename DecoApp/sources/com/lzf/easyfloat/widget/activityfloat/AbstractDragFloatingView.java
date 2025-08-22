package com.lzf.easyfloat.widget.activityfloat;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.lzf.easyfloat.enums.ShowPattern;
import com.lzf.easyfloat.enums.SidePattern;
import com.lzf.easyfloat.interfaces.a;
import com.lzf.easyfloat.interfaces.e;
import com.lzf.easyfloat.interfaces.g;
import gm.l;
import java.util.HashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010C\u0012\b\b\u0002\u0010E\u001a\u00020\u0010¢\u0006\u0004\bF\u0010GJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0002H\u0002J$\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002J\b\u0010\u000e\u001a\u00020\u0002H\u0002J\b\u0010\u000f\u001a\u00020\u0002H\u0002J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H&J\u0010\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0004J0\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0015J\u0012\u0010\u001f\u001a\u00020\u00192\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010 \u001a\u00020\u00192\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u000f\u0010!\u001a\u00020\u0002H\u0000¢\u0006\u0004\b!\u0010\"J\b\u0010#\u001a\u00020\u0002H\u0014R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010,R\u0016\u0010/\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0016\u00101\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010,R\u0016\u00103\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u0010,R\u0016\u00104\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010,R\u0016\u00105\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010,R\u0016\u00106\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010,R\u0016\u00107\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0016\u00108\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010,R\u0016\u00109\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010,R\u0016\u0010<\u001a\u00020:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010;R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010?R\u0016\u0010B\u001a\u00020\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010A¨\u0006H"}, d2 = {"Lcom/lzf/easyfloat/widget/activityfloat/AbstractDragFloatingView;", "Landroid/widget/FrameLayout;", "Lkotlin/d1;", "i", "Landroid/view/MotionEvent;", "event", "o", "n", "l", "", "x", "y", "Lkotlin/Pair;", "m", "h", "f", "", "getLayoutId", "()Ljava/lang/Integer;", "Landroid/view/View;", "view", "k", "Landroid/content/Context;", "context", "j", "", "changed", "t", "r", "b", "onLayout", "onInterceptTouchEvent", "onTouchEvent", "g", "()V", "onDetachedFromWindow", "Lx3/a;", "a", "Lx3/a;", "getConfig", "()Lx3/a;", "setConfig", "(Lx3/a;)V", "config", "I", "parentHeight", "c", "parentWidth", "d", "lastX", "e", "lastY", "leftDistance", "rightDistance", "topDistance", "bottomDistance", "minX", "minY", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "parentRect", "floatRect", "Landroid/view/ViewGroup;", "Landroid/view/ViewGroup;", "parentView", "Z", "isCreated", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
public abstract class AbstractDragFloatingView extends FrameLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private x3.a f27687a;

    /* renamed from: b  reason: collision with root package name */
    private int f27688b;

    /* renamed from: c  reason: collision with root package name */
    private int f27689c;

    /* renamed from: d  reason: collision with root package name */
    private int f27690d;

    /* renamed from: e  reason: collision with root package name */
    private int f27691e;

    /* renamed from: f  reason: collision with root package name */
    private int f27692f;

    /* renamed from: g  reason: collision with root package name */
    private int f27693g;

    /* renamed from: h  reason: collision with root package name */
    private int f27694h;

    /* renamed from: i  reason: collision with root package name */
    private int f27695i;

    /* renamed from: j  reason: collision with root package name */
    private int f27696j;

    /* renamed from: k  reason: collision with root package name */
    private int f27697k;

    /* renamed from: l  reason: collision with root package name */
    private Rect f27698l;

    /* renamed from: m  reason: collision with root package name */
    private Rect f27699m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public ViewGroup f27700n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f27701o;

    /* renamed from: p  reason: collision with root package name */
    private HashMap f27702p;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/view/View;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "onClick", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 4, 0})
    static final class a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public static final a f27703b = new a();

        /* renamed from: a  reason: collision with root package name */
        private sb.c f27704a;

        a() {
        }

        public final void onClick(View view) {
            if (this.f27704a == null) {
                this.f27704a = new sb.c();
            }
            this.f27704a.b(sb.d.b("com/lzf/easyfloat/widget/activityfloat/AbstractDragFloatingView$1", "onClick", new Object[]{view}));
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/lzf/easyfloat/widget/activityfloat/AbstractDragFloatingView$b", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lkotlin/d1;", "onAnimationRepeat", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
    public static final class b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AbstractDragFloatingView f27705a;

        b(AbstractDragFloatingView abstractDragFloatingView) {
            this.f27705a = abstractDragFloatingView;
        }

        public void onAnimationCancel(@Nullable Animator animator) {
        }

        public void onAnimationEnd(@Nullable Animator animator) {
            this.f27705a.getConfig().Y(false);
        }

        public void onAnimationRepeat(@Nullable Animator animator) {
        }

        public void onAnimationStart(@Nullable Animator animator) {
            this.f27705a.getConfig().Y(true);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/lzf/easyfloat/widget/activityfloat/AbstractDragFloatingView$c", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lkotlin/d1;", "onAnimationRepeat", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
    public static final class c implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AbstractDragFloatingView f27706a;

        c(AbstractDragFloatingView abstractDragFloatingView) {
            this.f27706a = abstractDragFloatingView;
        }

        public void onAnimationCancel(@Nullable Animator animator) {
        }

        public void onAnimationEnd(@Nullable Animator animator) {
            this.f27706a.getConfig().Y(false);
            ViewGroup c10 = this.f27706a.f27700n;
            if (c10 != null) {
                c10.removeView(this.f27706a);
            }
        }

        public void onAnimationRepeat(@Nullable Animator animator) {
        }

        public void onAnimationStart(@Nullable Animator animator) {
            this.f27706a.getConfig().Y(true);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/lzf/easyfloat/widget/activityfloat/AbstractDragFloatingView$d", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lkotlin/d1;", "onAnimationRepeat", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "easyfloat_release"}, k = 1, mv = {1, 4, 0})
    public static final class d implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AbstractDragFloatingView f27707a;

        d(AbstractDragFloatingView abstractDragFloatingView) {
            this.f27707a = abstractDragFloatingView;
        }

        public void onAnimationCancel(@Nullable Animator animator) {
        }

        public void onAnimationEnd(@Nullable Animator animator) {
            this.f27707a.n();
        }

        public void onAnimationRepeat(@Nullable Animator animator) {
        }

        public void onAnimationStart(@Nullable Animator animator) {
            this.f27707a.getConfig().Y(true);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AbstractDragFloatingView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Context context2 = context;
        f0.q(context2, "context");
        this.f27698l = new Rect();
        this.f27699m = new Rect();
        new FrameLayout(context2, attributeSet, i10);
        this.f27687a = new x3.a((Integer) null, (View) null, (String) null, false, false, false, false, false, (SidePattern) null, (ShowPattern) null, false, false, 0, (Pair) null, (Pair) null, (g) null, (e) null, (com.lzf.easyfloat.interfaces.a) null, (com.lzf.easyfloat.interfaces.d) null, (com.lzf.easyfloat.interfaces.b) null, (com.lzf.easyfloat.interfaces.c) null, (Set) null, false, false, 16777215, (u) null);
        j(context);
        setOnClickListener(a.f27703b);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AbstractDragFloatingView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void f() {
        if (this.f27700n != null) {
            com.lzf.easyfloat.interfaces.d G = this.f27687a.G();
            ViewGroup viewGroup = this.f27700n;
            if (viewGroup == null) {
                f0.L();
            }
            Animator a10 = new com.lzf.easyfloat.anim.a(G, this, viewGroup, this.f27687a.T()).a();
            if (a10 != null) {
                a10.addListener(new b(this));
            }
            if (a10 != null) {
                a10.start();
            }
        }
    }

    private final void h() {
        getGlobalVisibleRect(this.f27699m);
        Rect rect = this.f27699m;
        int i10 = rect.left;
        Rect rect2 = this.f27698l;
        int i11 = i10 - rect2.left;
        this.f27692f = i11;
        int i12 = rect2.right - rect.right;
        this.f27693g = i12;
        this.f27694h = rect.top - rect2.top;
        this.f27695i = rect2.bottom - rect.bottom;
        this.f27696j = Math.min(i11, i12);
        this.f27697k = Math.min(this.f27694h, this.f27695i);
        com.lzf.easyfloat.utils.e eVar = com.lzf.easyfloat.utils.e.f27686c;
        eVar.e(this.f27692f + "   " + this.f27693g + "   " + this.f27694h + "   " + this.f27695i);
    }

    private final void i() {
        if (getParent() != null && (getParent() instanceof ViewGroup)) {
            ViewParent parent = getParent();
            if (parent != null) {
                ViewGroup viewGroup = (ViewGroup) parent;
                this.f27700n = viewGroup;
                this.f27688b = viewGroup.getHeight();
                ViewGroup viewGroup2 = this.f27700n;
                if (viewGroup2 == null) {
                    f0.L();
                }
                this.f27689c = viewGroup2.getWidth();
                ViewGroup viewGroup3 = this.f27700n;
                if (viewGroup3 == null) {
                    f0.L();
                }
                viewGroup3.getGlobalVisibleRect(this.f27698l);
                com.lzf.easyfloat.utils.e eVar = com.lzf.easyfloat.utils.e.f27686c;
                eVar.c("parentRect: " + this.f27698l);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0056, code lost:
        r2 = -r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0057, code lost:
        r2 = (float) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0058, code lost:
        r5 = r2 + getTranslationY();
        r2 = "translationY";
        r1 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0069, code lost:
        if (r1 < r3) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x006c, code lost:
        r1 = (float) r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x007b, code lost:
        r1 = -r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x007c, code lost:
        r1 = (float) r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x007d, code lost:
        r1 = r1 + getTranslationX();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0082, code lost:
        r0 = android.animation.ObjectAnimator.ofFloat(r6, r2, new float[]{r0, r1});
        r0.addListener(new com.lzf.easyfloat.widget.activityfloat.AbstractDragFloatingView.d(r6));
        r0.start();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x009a, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x002a, code lost:
        if (r1 < r3) goto L_0x007b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void l() {
        /*
            r6 = this;
            r6.h()
            x3.a r0 = r6.f27687a
            com.lzf.easyfloat.enums.SidePattern r0 = r0.T()
            int[] r1 = com.lzf.easyfloat.widget.activityfloat.a.f27711c
            int r0 = r0.ordinal()
            r0 = r1[r0]
            java.lang.String r1 = "translationY"
            java.lang.String r2 = "translationX"
            switch(r0) {
                case 1: goto L_0x0075;
                case 2: goto L_0x006e;
                case 3: goto L_0x0061;
                case 4: goto L_0x0050;
                case 5: goto L_0x0049;
                case 6: goto L_0x003c;
                case 7: goto L_0x001c;
                default: goto L_0x0018;
            }
        L_0x0018:
            r0 = 0
            r1 = r0
            goto L_0x0082
        L_0x001c:
            int r0 = r6.f27696j
            int r3 = r6.f27697k
            if (r0 >= r3) goto L_0x002d
            float r0 = r6.getTranslationX()
            int r1 = r6.f27692f
            int r3 = r6.f27693g
            if (r1 >= r3) goto L_0x006c
            goto L_0x006b
        L_0x002d:
            float r0 = r6.getTranslationY()
            int r2 = r6.f27694h
            int r3 = r6.f27695i
            if (r2 >= r3) goto L_0x003a
            int r2 = -r2
            float r2 = (float) r2
            goto L_0x0058
        L_0x003a:
            float r2 = (float) r3
            goto L_0x0058
        L_0x003c:
            float r0 = r6.getTranslationY()
            int r2 = r6.f27694h
            int r3 = r6.f27695i
            if (r2 >= r3) goto L_0x0047
            goto L_0x0056
        L_0x0047:
            float r2 = (float) r3
            goto L_0x0058
        L_0x0049:
            float r0 = r6.getTranslationY()
            int r2 = r6.f27695i
            goto L_0x0057
        L_0x0050:
            float r0 = r6.getTranslationY()
            int r2 = r6.f27694h
        L_0x0056:
            int r2 = -r2
        L_0x0057:
            float r2 = (float) r2
        L_0x0058:
            float r3 = r6.getTranslationY()
            float r2 = r2 + r3
            r5 = r2
            r2 = r1
            r1 = r5
            goto L_0x0082
        L_0x0061:
            float r0 = r6.getTranslationX()
            int r1 = r6.f27692f
            int r3 = r6.f27693g
            if (r1 >= r3) goto L_0x006c
        L_0x006b:
            goto L_0x007b
        L_0x006c:
            float r1 = (float) r3
            goto L_0x007d
        L_0x006e:
            float r0 = r6.getTranslationX()
            int r1 = r6.f27693g
            goto L_0x007c
        L_0x0075:
            float r0 = r6.getTranslationX()
            int r1 = r6.f27692f
        L_0x007b:
            int r1 = -r1
        L_0x007c:
            float r1 = (float) r1
        L_0x007d:
            float r3 = r6.getTranslationX()
            float r1 = r1 + r3
        L_0x0082:
            r3 = 2
            float[] r3 = new float[r3]
            r4 = 0
            r3[r4] = r0
            r0 = 1
            r3[r0] = r1
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r6, r2, r3)
            com.lzf.easyfloat.widget.activityfloat.AbstractDragFloatingView$d r1 = new com.lzf.easyfloat.widget.activityfloat.AbstractDragFloatingView$d
            r1.<init>(r6)
            r0.addListener(r1)
            r0.start()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lzf.easyfloat.widget.activityfloat.AbstractDragFloatingView.l():void");
    }

    private final Pair<Float, Float> m(float f10, float f11) {
        int i10 = this.f27696j;
        int i11 = this.f27697k;
        if (i10 < i11) {
            f10 = this.f27692f == i10 ? 0.0f : ((float) this.f27689c) - ((float) getWidth());
        } else {
            f11 = this.f27694h == i11 ? 0.0f : ((float) this.f27688b) - ((float) getHeight());
        }
        return new Pair<>(Float.valueOf(f10), Float.valueOf(f11));
    }

    /* access modifiers changed from: private */
    public final void n() {
        a.C0280a a10;
        l<View, d1> h10;
        this.f27687a.Y(false);
        this.f27687a.c0(false);
        e B = this.f27687a.B();
        if (B != null) {
            B.b(this);
        }
        com.lzf.easyfloat.interfaces.a H = this.f27687a.H();
        if (H != null && (a10 = H.a()) != null && (h10 = a10.h()) != null) {
            d1 invoke = h10.invoke(this);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0149, code lost:
        r4 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x014a, code lost:
        r6 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0158, code lost:
        setX(r6);
        setY(r4);
        r8.f27690d = r0;
        r8.f27691e = r3;
        r0 = r8.f27687a.B();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0168, code lost:
        if (r0 == null) goto L_0x016d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x016a, code lost:
        r0.a(r8, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x016d, code lost:
        r0 = r8.f27687a.H();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0173, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0175, code lost:
        r0 = r0.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0179, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x017b, code lost:
        r0 = r0.g();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x017f, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0181, code lost:
        r9 = r0.invoke(r8, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void o(android.view.MotionEvent r9) {
        /*
            r8 = this;
            x3.a r0 = r8.f27687a
            com.lzf.easyfloat.interfaces.e r0 = r0.B()
            if (r0 == 0) goto L_0x000b
            r0.e(r8, r9)
        L_0x000b:
            x3.a r0 = r8.f27687a
            com.lzf.easyfloat.interfaces.a r0 = r0.H()
            if (r0 == 0) goto L_0x0025
            com.lzf.easyfloat.interfaces.a$a r0 = r0.a()
            if (r0 == 0) goto L_0x0025
            gm.p r0 = r0.k()
            if (r0 == 0) goto L_0x0025
            java.lang.Object r0 = r0.invoke(r8, r9)
            kotlin.d1 r0 = (kotlin.d1) r0
        L_0x0025:
            x3.a r0 = r8.f27687a
            boolean r0 = r0.D()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x01cb
            x3.a r0 = r8.f27687a
            boolean r0 = r0.V()
            if (r0 == 0) goto L_0x0039
            goto L_0x01cb
        L_0x0039:
            float r0 = r9.getRawX()
            int r0 = (int) r0
            float r3 = r9.getRawY()
            int r3 = (int) r3
            int r4 = r9.getAction()
            r4 = r4 & 255(0xff, float:3.57E-43)
            if (r4 == 0) goto L_0x01b4
            if (r4 == r2) goto L_0x0189
            r5 = 2
            if (r4 == r5) goto L_0x0051
            return
        L_0x0051:
            int r4 = r8.f27688b
            if (r4 <= 0) goto L_0x0188
            int r4 = r8.f27689c
            if (r4 > 0) goto L_0x005b
            goto L_0x0188
        L_0x005b:
            int r4 = r8.f27690d
            int r4 = r0 - r4
            int r5 = r8.f27691e
            int r5 = r3 - r5
            x3.a r6 = r8.f27687a
            boolean r6 = r6.W()
            if (r6 != 0) goto L_0x0075
            int r6 = r4 * r4
            int r7 = r5 * r5
            int r6 = r6 + r7
            r7 = 81
            if (r6 >= r7) goto L_0x0075
            return
        L_0x0075:
            x3.a r6 = r8.f27687a
            r6.c0(r2)
            float r2 = r8.getX()
            float r4 = (float) r4
            float r2 = r2 + r4
            float r4 = r8.getY()
            float r5 = (float) r5
            float r4 = r4 + r5
            float r1 = (float) r1
            int r5 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            r6 = 0
            if (r5 >= 0) goto L_0x008e
            r2 = r6
            goto L_0x00a3
        L_0x008e:
            int r5 = r8.f27689c
            int r7 = r8.getWidth()
            int r5 = r5 - r7
            float r5 = (float) r5
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 <= 0) goto L_0x00a3
            int r2 = r8.f27689c
            float r2 = (float) r2
            int r5 = r8.getWidth()
            float r5 = (float) r5
            float r2 = r2 - r5
        L_0x00a3:
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 >= 0) goto L_0x00a9
            r4 = r6
            goto L_0x00bf
        L_0x00a9:
            int r1 = r8.f27688b
            int r5 = r8.getHeight()
            int r1 = r1 - r5
            float r1 = (float) r1
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x00bf
            int r1 = r8.f27688b
            float r1 = (float) r1
            int r4 = r8.getHeight()
            float r4 = (float) r4
            float r4 = r1 - r4
        L_0x00bf:
            x3.a r1 = r8.f27687a
            com.lzf.easyfloat.enums.SidePattern r1 = r1.T()
            int[] r5 = com.lzf.easyfloat.widget.activityfloat.a.f27709a
            int r1 = r1.ordinal()
            r1 = r5[r1]
            switch(r1) {
                case 1: goto L_0x0158;
                case 2: goto L_0x014c;
                case 3: goto L_0x0149;
                case 4: goto L_0x013d;
                case 5: goto L_0x0129;
                case 6: goto L_0x0114;
                case 7: goto L_0x00d2;
                default: goto L_0x00d0;
            }
        L_0x00d0:
            goto L_0x014a
        L_0x00d2:
            android.graphics.Rect r1 = r8.f27698l
            int r5 = r1.left
            int r5 = r0 - r5
            r8.f27692f = r5
            int r6 = r1.right
            int r6 = r6 - r0
            r8.f27693g = r6
            int r7 = r1.top
            int r7 = r3 - r7
            r8.f27694h = r7
            int r1 = r1.bottom
            int r1 = r1 - r3
            r8.f27695i = r1
            int r1 = java.lang.Math.min(r5, r6)
            r8.f27696j = r1
            int r1 = r8.f27694h
            int r5 = r8.f27695i
            int r1 = java.lang.Math.min(r1, r5)
            r8.f27697k = r1
            kotlin.Pair r1 = r8.m(r2, r4)
            java.lang.Object r2 = r1.getFirst()
            java.lang.Number r2 = (java.lang.Number) r2
            float r6 = r2.floatValue()
            java.lang.Object r1 = r1.getSecond()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r4 = r1
            goto L_0x0158
        L_0x0114:
            android.graphics.Rect r1 = r8.f27698l
            int r4 = r1.top
            int r4 = r3 - r4
            int r1 = r1.bottom
            int r5 = r1 - r3
            if (r4 <= r5) goto L_0x0149
            float r1 = (float) r1
            int r4 = r8.getHeight()
            float r4 = (float) r4
            float r1 = r1 - r4
            r6 = r1
            goto L_0x0149
        L_0x0129:
            int r1 = r0 * 2
            android.graphics.Rect r2 = r8.f27698l
            int r5 = r2.left
            int r1 = r1 - r5
            int r2 = r2.right
            if (r1 <= r2) goto L_0x0158
            float r1 = (float) r2
            int r2 = r8.getWidth()
            float r2 = (float) r2
            float r1 = r1 - r2
            r6 = r1
            goto L_0x0158
        L_0x013d:
            android.graphics.Rect r1 = r8.f27698l
            int r1 = r1.bottom
            float r1 = (float) r1
            int r4 = r8.getHeight()
            float r4 = (float) r4
            float r6 = r1 - r4
        L_0x0149:
            r4 = r6
        L_0x014a:
            r6 = r2
            goto L_0x0158
        L_0x014c:
            android.graphics.Rect r1 = r8.f27698l
            int r1 = r1.right
            float r1 = (float) r1
            int r2 = r8.getWidth()
            float r2 = (float) r2
            float r6 = r1 - r2
        L_0x0158:
            r8.setX(r6)
            r8.setY(r4)
            r8.f27690d = r0
            r8.f27691e = r3
            x3.a r0 = r8.f27687a
            com.lzf.easyfloat.interfaces.e r0 = r0.B()
            if (r0 == 0) goto L_0x016d
            r0.a(r8, r9)
        L_0x016d:
            x3.a r0 = r8.f27687a
            com.lzf.easyfloat.interfaces.a r0 = r0.H()
            if (r0 == 0) goto L_0x01ca
            com.lzf.easyfloat.interfaces.a$a r0 = r0.a()
            if (r0 == 0) goto L_0x01ca
            gm.p r0 = r0.g()
            if (r0 == 0) goto L_0x01ca
            java.lang.Object r9 = r0.invoke(r8, r9)
            kotlin.d1 r9 = (kotlin.d1) r9
            goto L_0x01ca
        L_0x0188:
            return
        L_0x0189:
            x3.a r9 = r8.f27687a
            boolean r9 = r9.W()
            r9 = r9 ^ r2
            r8.setPressed(r9)
            x3.a r9 = r8.f27687a
            boolean r9 = r9.W()
            if (r9 == 0) goto L_0x01ca
            x3.a r9 = r8.f27687a
            com.lzf.easyfloat.enums.SidePattern r9 = r9.T()
            int[] r0 = com.lzf.easyfloat.widget.activityfloat.a.f27710b
            int r9 = r9.ordinal()
            r9 = r0[r9]
            switch(r9) {
                case 1: goto L_0x01b0;
                case 2: goto L_0x01b0;
                case 3: goto L_0x01b0;
                case 4: goto L_0x01b0;
                case 5: goto L_0x01b0;
                case 6: goto L_0x01b0;
                case 7: goto L_0x01b0;
                default: goto L_0x01ac;
            }
        L_0x01ac:
            r8.n()
            goto L_0x01ca
        L_0x01b0:
            r8.l()
            goto L_0x01ca
        L_0x01b4:
            x3.a r9 = r8.f27687a
            r9.c0(r1)
            r8.setPressed(r2)
            r8.f27690d = r0
            r8.f27691e = r3
            android.view.ViewParent r9 = r8.getParent()
            r9.requestDisallowInterceptTouchEvent(r2)
            r8.i()
        L_0x01ca:
            return
        L_0x01cb:
            x3.a r9 = r8.f27687a
            r9.c0(r1)
            r8.setPressed(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lzf.easyfloat.widget.activityfloat.AbstractDragFloatingView.o(android.view.MotionEvent):void");
    }

    public void a() {
        HashMap hashMap = this.f27702p;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View b(int i10) {
        if (this.f27702p == null) {
            this.f27702p = new HashMap();
        }
        View view = (View) this.f27702p.get(Integer.valueOf(i10));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i10);
        this.f27702p.put(Integer.valueOf(i10), findViewById);
        return findViewById;
    }

    public final void g() {
        if (!this.f27687a.V() && this.f27700n != null) {
            com.lzf.easyfloat.interfaces.d G = this.f27687a.G();
            ViewGroup viewGroup = this.f27700n;
            if (viewGroup == null) {
                f0.L();
            }
            Animator b10 = new com.lzf.easyfloat.anim.a(G, this, viewGroup, this.f27687a.T()).b();
            if (b10 == null) {
                ViewGroup viewGroup2 = this.f27700n;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(this);
                    return;
                }
                return;
            }
            b10.addListener(new c(this));
            b10.start();
        }
    }

    @NotNull
    public final x3.a getConfig() {
        return this.f27687a;
    }

    @Nullable
    public abstract Integer getLayoutId();

    /* access modifiers changed from: protected */
    public final void j(@NotNull Context context) {
        f0.q(context, "context");
        if (getLayoutId() != null) {
            LayoutInflater from = LayoutInflater.from(context);
            Integer layoutId = getLayoutId();
            if (layoutId == null) {
                f0.L();
            }
            View inflate = from.inflate(layoutId.intValue(), this);
            f0.h(inflate, "LayoutInflater.from(cont…te(getLayoutId()!!, this)");
            k(inflate);
            g M = this.f27687a.M();
            if (M != null) {
                M.a(this);
            }
        }
    }

    public abstract void k(@NotNull View view);

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        a.C0280a a10;
        gm.a<d1> f10;
        super.onDetachedFromWindow();
        e B = this.f27687a.B();
        if (B != null) {
            B.dismiss();
        }
        com.lzf.easyfloat.interfaces.a H = this.f27687a.H();
        if (H != null && (a10 = H.a()) != null && (f10 = a10.f()) != null) {
            d1 invoke = f10.invoke();
        }
    }

    public boolean onInterceptTouchEvent(@Nullable MotionEvent motionEvent) {
        if (motionEvent != null) {
            o(motionEvent);
        }
        return this.f27687a.W() || super.onInterceptTouchEvent(motionEvent);
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"DrawAllocation"})
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        float f10;
        super.onLayout(z10, i10, i11, i12, i13);
        if (!this.f27701o) {
            this.f27701o = true;
            if (true ^ f0.g(this.f27687a.P(), new Pair(0, 0))) {
                setX((float) this.f27687a.P().getFirst().intValue());
                f10 = (float) this.f27687a.P().getSecond().intValue();
            } else {
                setX(getX() + this.f27687a.R().getFirst().floatValue());
                f10 = getY() + this.f27687a.R().getSecond().floatValue();
            }
            setY(f10);
            i();
            h();
            f();
        }
    }

    public boolean onTouchEvent(@Nullable MotionEvent motionEvent) {
        if (motionEvent != null) {
            o(motionEvent);
        }
        return this.f27687a.W() || super.onTouchEvent(motionEvent);
    }

    public final void setConfig(@NotNull x3.a aVar) {
        f0.q(aVar, "<set-?>");
        this.f27687a = aVar;
    }
}

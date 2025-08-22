package com.tplink.design.bottomsheet;

import android.content.Context;
import android.content.DialogInterface;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tplink.design.bottomsheet.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KB\u0019\b\u0016\u0012\u0006\u0010I\u001a\u00020H\u0012\u0006\u0010M\u001a\u00020L¢\u0006\u0004\bJ\u0010NJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0006\u0010\b\u001a\u00020\u0005J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0014J\u0010\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015J\u0010\u0010\u0018\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001cH\u0016R\u0018\u0010!\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\"\u00102\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b-\u0010+\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00106\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b3\u0010+\u001a\u0004\b4\u0010/\"\u0004\b5\u00101R\"\u0010:\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b7\u0010+\u001a\u0004\b8\u0010/\"\u0004\b9\u00101R\"\u0010>\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b;\u0010+\u001a\u0004\b<\u0010/\"\u0004\b=\u00101R$\u0010E\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\bF\u0010 ¨\u0006O"}, d2 = {"Lcom/tplink/design/bottomsheet/c;", "Lcom/google/android/material/bottomsheet/a;", "Lcom/tplink/design/bottomsheet/adapter/g;", "Landroid/view/View;", "sheet", "Lkotlin/d1;", "F", "C", "D", "Landroid/content/DialogInterface$OnCancelListener;", "listener", "setOnCancelListener", "cancel", "dismiss", "onStart", "Lcom/google/android/material/appbar/AppBarLayout;", "appBar", "N", "", "expand", "E", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;", "callback", "Q", "R", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/widget/FrameLayout;", "q", "Landroid/view/MenuItem;", "item", "a", "p", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;", "mCallback", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "mBehavior", "r", "Lcom/tplink/design/bottomsheet/adapter/g;", "mClickListener", "s", "Lcom/google/android/material/appbar/AppBarLayout;", "mAppBarLayout", "t", "Z", "mExpandOnStart", "u", "K", "()Z", "W", "(Z)V", "mRequestedExpand", "v", "G", "S", "mClicked", "w", "I", "U", "mRequestCancel", "x", "J", "V", "mRequestDismiss", "y", "Landroid/content/DialogInterface$OnCancelListener;", "H", "()Landroid/content/DialogInterface$OnCancelListener;", "T", "(Landroid/content/DialogInterface$OnCancelListener;)V", "mOnCancelListener", "z", "mBottomSheetCallback", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "theme", "(Landroid/content/Context;I)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class c extends com.google.android.material.bottomsheet.a implements g {
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    public BottomSheetBehavior.f f46075p;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public BottomSheetBehavior<FrameLayout> f46076q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private g f46077r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private AppBarLayout f46078s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f46079t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f46080u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f46081v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f46082w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f46083x;
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    private DialogInterface.OnCancelListener f46084y;
    @NotNull

    /* renamed from: z  reason: collision with root package name */
    private final BottomSheetBehavior.f f46085z = new b(this);

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/design/bottomsheet/c$a", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lkotlin/d1;", "onGlobalLayout", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f46086a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f46087b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f46088c;

        a(View view, c cVar, int i10) {
            this.f46086a = view;
            this.f46087b = cVar;
            this.f46088c = i10;
        }

        public void onGlobalLayout() {
            if (this.f46086a.getHeight() > 0) {
                this.f46086a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                BottomSheetBehavior A = this.f46087b.f46076q;
                if (A != null) {
                    A.g1(u.u(this.f46086a.getHeight() / 2, this.f46088c));
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/design/bottomsheet/c$b", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;", "Landroid/view/View;", "bottomSheet", "", "newState", "Lkotlin/d1;", "c", "", "slideOffset", "b", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends BottomSheetBehavior.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f46089a;

        @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/design/bottomsheet/c$b$a", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$f;", "Landroid/view/View;", "bottomSheet", "", "slideOffset", "Lkotlin/d1;", "b", "", "newState", "c", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
        public static final class a extends BottomSheetBehavior.f {
            a() {
            }

            public void b(@NotNull View view, float f10) {
                f0.p(view, "bottomSheet");
            }

            public void c(@NotNull View view, int i10) {
                f0.p(view, "bottomSheet");
            }
        }

        b(c cVar) {
            this.f46089a = cVar;
        }

        public void b(@NotNull View view, float f10) {
            f0.p(view, "bottomSheet");
            BottomSheetBehavior.f B = this.f46089a.f46075p;
            if (B != null) {
                B.b(view, f10);
            }
        }

        public void c(@NotNull View view, int i10) {
            DialogInterface.OnCancelListener H;
            f0.p(view, "bottomSheet");
            BottomSheetBehavior.f B = this.f46089a.f46075p;
            if (B != null) {
                B.c(view, i10);
            }
            if (i10 == 5) {
                BottomSheetBehavior A = this.f46089a.f46076q;
                if (A != null) {
                    A.d0(new a());
                }
                try {
                    c.super.dismiss();
                } catch (IllegalArgumentException unused) {
                }
                if (!this.f46089a.G() && !this.f46089a.J() && !this.f46089a.I() && this.f46089a.H() != null && (H = this.f46089a.H()) != null) {
                    H.onCancel(this.f46089a);
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/design/bottomsheet/c$c", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lkotlin/d1;", "onGlobalLayout", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.design.bottomsheet.c$c  reason: collision with other inner class name */
    public static final class C0408c implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f46090a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ FrameLayout f46091b;

        C0408c(c cVar, FrameLayout frameLayout) {
            this.f46090a = cVar;
            this.f46091b = frameLayout;
        }

        public void onGlobalLayout() {
            BottomSheetBehavior A = this.f46090a.f46076q;
            if (A != null) {
                A.b(3);
            }
            BottomSheetBehavior A2 = this.f46090a.f46076q;
            boolean z10 = false;
            if (A2 != null && A2.getState() == 2) {
                z10 = true;
            }
            if (z10 && this.f46090a.K()) {
                this.f46091b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
            this.f46090a.W(true);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(@NotNull Context context) {
        super(context);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(@NotNull Context context, int i10) {
        super(context, i10);
        f0.p(context, "context");
    }

    private final void C(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        f0.n(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.e eVar = (CoordinatorLayout.e) layoutParams;
        AppBarLayout appBarLayout = this.f46078s;
        if (appBarLayout != null) {
            eVar.topMargin = appBarLayout.getHeight();
        }
        view.setLayoutParams(eVar);
    }

    private final void F(View view) {
        int dimensionPixelOffset = view.getResources().getDimensionPixelOffset(b.f.tpds_bottomsheet_landscape_peek);
        if (view.getHeight() != 0) {
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f46076q;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.g1(u.u(view.getHeight() / 2, dimensionPixelOffset));
                return;
            }
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new a(view, this, dimensionPixelOffset));
    }

    /* access modifiers changed from: private */
    public static final void L(c cVar, FrameLayout frameLayout) {
        f0.p(cVar, "this$0");
        cVar.C(frameLayout);
    }

    public final void D() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f46076q;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.b(5);
        }
    }

    public final void E(boolean z10) {
        this.f46079t = z10;
    }

    public final boolean G() {
        return this.f46081v;
    }

    @Nullable
    public final DialogInterface.OnCancelListener H() {
        return this.f46084y;
    }

    public final boolean I() {
        return this.f46082w;
    }

    public final boolean J() {
        return this.f46083x;
    }

    public final boolean K() {
        return this.f46080u;
    }

    public final void N(@Nullable AppBarLayout appBarLayout) {
        this.f46078s = appBarLayout;
    }

    public final void Q(@NotNull BottomSheetBehavior.f fVar) {
        f0.p(fVar, "callback");
        this.f46075p = fVar;
    }

    public final void R(@Nullable g gVar) {
        this.f46077r = gVar;
    }

    public final void S(boolean z10) {
        this.f46081v = z10;
    }

    public final void T(@Nullable DialogInterface.OnCancelListener onCancelListener) {
        this.f46084y = onCancelListener;
    }

    public final void U(boolean z10) {
        this.f46082w = z10;
    }

    public final void V(boolean z10) {
        this.f46083x = z10;
    }

    public final void W(boolean z10) {
        this.f46080u = z10;
    }

    public void a(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (!this.f46081v) {
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f46076q;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.b(5);
            }
            g gVar = this.f46077r;
            if (gVar != null) {
                gVar.a(menuItem);
            }
            this.f46081v = true;
        }
    }

    public void cancel() {
        this.f46082w = true;
        super.cancel();
    }

    public void dismiss() {
        this.f46083x = true;
        if (this.f46082w) {
            D();
        } else {
            super.dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void onStart() {
        super.onStart();
        FrameLayout frameLayout = (FrameLayout) findViewById(b.h.design_bottom_sheet);
        if (frameLayout != null) {
            BottomSheetBehavior<FrameLayout> r02 = BottomSheetBehavior.r0(frameLayout);
            this.f46076q = r02;
            if (r02 != null) {
                r02.d0(this.f46085z);
            }
            if (getContext().getResources().getBoolean(b.d.tpds_bottomsheet_tablet_landscape)) {
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                f0.n(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                CoordinatorLayout.e eVar = (CoordinatorLayout.e) layoutParams;
                eVar.width = getContext().getResources().getDimensionPixelSize(b.f.tpds_bottomsheet_width);
                frameLayout.setLayoutParams(eVar);
            }
            AppBarLayout appBarLayout = this.f46078s;
            if (appBarLayout != null) {
                if (appBarLayout.getHeight() == 0) {
                    appBarLayout.getViewTreeObserver().addOnGlobalLayoutListener(new b(this, frameLayout));
                } else {
                    C(frameLayout);
                }
            }
            if (this.f46079t) {
                frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(new C0408c(this, frameLayout));
            } else if (getContext().getResources().getBoolean(b.d.tpds_bottomsheet_landscape)) {
                F(frameLayout);
            }
        }
    }

    @NotNull
    public BottomSheetBehavior<FrameLayout> q() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f46076q;
        f0.m(bottomSheetBehavior);
        return bottomSheetBehavior;
    }

    public void setOnCancelListener(@Nullable DialogInterface.OnCancelListener onCancelListener) {
        super.setOnCancelListener(onCancelListener);
        this.f46084y = onCancelListener;
    }
}

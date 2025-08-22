package com.tplink.design.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.StringRes;
import b4.f;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import z3.c;
import z3.d;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0014J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0014J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0012\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\u000e\u001a\u00020\bH\u0016J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0012\u001a\u00020\u00042\b\b\u0001\u0010\u000e\u001a\u00020\bH\u0016J\u0012\u0010\u0012\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018¨\u0006 "}, d2 = {"Lcom/tplink/design/layout/TPRefreshLayout;", "Lcom/scwang/smart/refresh/layout/SmartRefreshLayout;", "", "P0", "Lkotlin/d1;", "onAttachedToWindow", "notify", "setStateRefreshing", "", "delayed", "success", "noMoreData", "Lz3/f;", "O0", "resId", "setRefreshContentDescription", "", "refreshContentDescription", "setRefreshFinishContentDescription", "refreshFinishContentDescription", "Lb4/f;", "listener", "l0", "xd", "Ljava/lang/CharSequence;", "yd", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public class TPRefreshLayout extends SmartRefreshLayout {
    @Nullable

    /* renamed from: xd  reason: collision with root package name */
    private CharSequence f46378xd;
    @Nullable

    /* renamed from: yd  reason: collision with root package name */
    private CharSequence f46379yd;

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/tplink/design/layout/TPRefreshLayout$a", "Lcom/scwang/smart/refresh/layout/simple/b;", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.scwang.smart.refresh.layout.simple.b {
        a() {
        }
    }

    @Metadata(d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J \u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J:\u0010\u0015\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\"\u0010\u0016\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\"\u0010\u0017\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u00020\rH\u0016J:\u0010\u001d\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\"\u0010\u001e\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\"\u0010\u001f\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u001a\u0010 \u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0018\u001a\u00020\rH\u0016¨\u0006!"}, d2 = {"com/tplink/design/layout/TPRefreshLayout$b", "Lb4/f;", "Lz3/f;", "refreshLayout", "Lkotlin/d1;", "b", "m", "Lcom/scwang/smart/refresh/layout/constant/RefreshState;", "oldState", "newState", "g", "Lz3/d;", "header", "", "isDragging", "", "percent", "", "offset", "headerHeight", "maxDragHeight", "e", "d", "j", "success", "c", "Lz3/c;", "footer", "footerHeight", "r", "s", "i", "k", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f46380a;

        b(f fVar) {
            this.f46380a = fVar;
        }

        public void b(@NotNull z3.f fVar) {
            f0.p(fVar, "refreshLayout");
            this.f46380a.b(fVar);
        }

        public void c(@Nullable d dVar, boolean z10) {
            this.f46380a.c(dVar, z10);
        }

        public void d(@Nullable d dVar, int i10, int i11) {
            this.f46380a.d(dVar, i10, i11);
        }

        public void e(@Nullable d dVar, boolean z10, float f10, int i10, int i11, int i12) {
            this.f46380a.e(dVar, z10, f10, i10, i11, i12);
        }

        public void g(@NotNull z3.f fVar, @NotNull RefreshState refreshState, @NotNull RefreshState refreshState2) {
            View view;
            View view2;
            f0.p(fVar, "refreshLayout");
            f0.p(refreshState, "oldState");
            f0.p(refreshState2, "newState");
            d refreshHeader = fVar.getRefreshHeader();
            if (!(refreshHeader == null || (view2 = refreshHeader.getView()) == null)) {
                if (refreshState2 == RefreshState.PullDownToRefresh) {
                    view2.setVisibility(0);
                } else if (refreshState2 == RefreshState.PullDownCanceled || refreshState2 == RefreshState.None) {
                    view2.setVisibility(4);
                }
            }
            c refreshFooter = fVar.getRefreshFooter();
            if (!(refreshFooter == null || (view = refreshFooter.getView()) == null)) {
                if (refreshState2 == RefreshState.PullUpToLoad) {
                    view.setVisibility(0);
                } else if (refreshState2 == RefreshState.PullUpCanceled || refreshState2 == RefreshState.None) {
                    view.setVisibility(4);
                }
            }
            this.f46380a.g(fVar, refreshState, refreshState2);
        }

        public void i(@Nullable c cVar, int i10, int i11) {
            this.f46380a.i(cVar, i10, i11);
        }

        public void j(@Nullable d dVar, int i10, int i11) {
            this.f46380a.j(dVar, i10, i11);
        }

        public void k(@Nullable c cVar, boolean z10) {
            this.f46380a.k(cVar, z10);
        }

        public void m(@NotNull z3.f fVar) {
            f0.p(fVar, "refreshLayout");
            this.f46380a.m(fVar);
        }

        public void r(@Nullable c cVar, boolean z10, float f10, int i10, int i11, int i12) {
            this.f46380a.r(cVar, z10, f10, i10, i11, i12);
        }

        public void s(@Nullable c cVar, int i10, int i11) {
            this.f46380a.s(cVar, i10, i11);
        }
    }

    @JvmOverloads
    public TPRefreshLayout(@Nullable Context context) {
        this(context, (AttributeSet) null, 2, (u) null);
    }

    @JvmOverloads
    public TPRefreshLayout(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, b.q.TPRefreshLayout);
        f0.o(obtainStyledAttributes, "getContext().obtainStyle…tyleable.TPRefreshLayout)");
        this.f46378xd = obtainStyledAttributes.getText(b.q.TPRefreshLayout_refreshContentDescription);
        this.f46379yd = obtainStyledAttributes.getText(b.q.TPRefreshLayout_refreshFinishContentDescription);
        obtainStyledAttributes.recycle();
        l0(new a());
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPRefreshLayout(Context context, AttributeSet attributeSet, int i10, u uVar) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    private final boolean P0() {
        Object systemService = getContext().getSystemService("accessibility");
        f0.n(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        return accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    public /* bridge */ /* synthetic */ z3.f O(int i10, boolean z10, Boolean bool) {
        return O0(i10, z10, bool.booleanValue());
    }

    @NotNull
    public z3.f O0(int i10, boolean z10, boolean z11) {
        CharSequence charSequence;
        if (P0() && (charSequence = this.f46379yd) != null) {
            announceForAccessibility(charSequence);
        }
        z3.f O = super.O(i10, z10, Boolean.valueOf(z11));
        f0.o(O, "super.finishRefresh(delayed, success, noMoreData)");
        return O;
    }

    @NotNull
    public final z3.f l0(@Nullable f fVar) {
        z3.f l02;
        String str;
        if (fVar == null) {
            l02 = super.l0((f) null);
            str = "super.setOnMultiListener(null)";
        } else {
            l02 = super.l0(new b(fVar));
            str = "listener: OnMultiListene…\n            }\n        })";
        }
        f0.o(l02, str);
        return l02;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        d refreshHeader = getRefreshHeader();
        View view = refreshHeader != null ? refreshHeader.getView() : null;
        if (view != null) {
            view.setVisibility(4);
        }
    }

    public void setRefreshContentDescription(@StringRes int i10) {
        setRefreshContentDescription(getContext().getText(i10));
    }

    public void setRefreshContentDescription(@Nullable CharSequence charSequence) {
        this.f46378xd = charSequence;
    }

    public void setRefreshFinishContentDescription(@StringRes int i10) {
        setRefreshFinishContentDescription(getContext().getText(i10));
    }

    public void setRefreshFinishContentDescription(@Nullable CharSequence charSequence) {
        this.f46379yd = charSequence;
    }

    /* access modifiers changed from: protected */
    public void setStateRefreshing(boolean z10) {
        CharSequence charSequence;
        super.setStateRefreshing(z10);
        if (P0() && (charSequence = this.f46378xd) != null) {
            announceForAccessibility(charSequence);
        }
    }
}

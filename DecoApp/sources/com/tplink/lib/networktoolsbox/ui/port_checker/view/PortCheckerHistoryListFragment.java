package com.tplink.lib.networktoolsbox.ui.port_checker.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.y;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.common.utils.ui.b;
import com.tplink.lib.networktoolsbox.ui.port_checker.PortCheckerHistoryListAdapter;
import com.tplink.lib.networktoolsbox.ui.port_checker.viewModel.PortCheckerHistoryViewModel;
import gm.a;
import gm.l;
import ic.m0;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\u0004\b(\u0010)J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J2\u0010\u000f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\rH\u0002J$\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0014\u0010\u0019\u001a\u00020\u00032\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\rR\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001b\u0010\"\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8FX\u0002¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/view/PortCheckerHistoryListFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/m0;", "Lkotlin/d1;", "R0", "Q0", "X0", "T0", "Landroid/view/View;", "parentView", "", "touchX", "touchY", "Lkotlin/Function0;", "deleteBlock", "U0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "N0", "G0", "block", "S0", "f", "Lgm/a;", "itemClickBlock", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/viewModel/PortCheckerHistoryViewModel;", "g", "Lkotlin/p;", "P0", "()Lcom/tplink/lib/networktoolsbox/ui/port_checker/viewModel/PortCheckerHistoryViewModel;", "mViewModel", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortCheckerHistoryListAdapter;", "h", "O0", "()Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortCheckerHistoryListAdapter;", "adapter", "<init>", "(Lgm/a;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PortCheckerHistoryListFragment extends BaseFragment<m0> {
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public a<d1> f54583f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f54584g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f54585h;

    public PortCheckerHistoryListFragment() {
        this((a) null, 1, (u) null);
    }

    public PortCheckerHistoryListFragment(@Nullable a<d1> aVar) {
        this.f54583f = aVar;
        this.f54584g = r.a(new PortCheckerHistoryListFragment$mViewModel$2(this));
        this.f54585h = r.a(new PortCheckerHistoryListFragment$adapter$2(this));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PortCheckerHistoryListFragment(a aVar, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : aVar);
    }

    public static final /* synthetic */ m0 K0(PortCheckerHistoryListFragment portCheckerHistoryListFragment) {
        return (m0) portCheckerHistoryListFragment.u0();
    }

    /* access modifiers changed from: private */
    public final PortCheckerHistoryViewModel P0() {
        return (PortCheckerHistoryViewModel) this.f54584g.getValue();
    }

    private final void Q0() {
        y.a(this).d(new PortCheckerHistoryListFragment$initData$1(this, (c<? super PortCheckerHistoryListFragment$initData$1>) null));
    }

    private final void R0() {
        ((m0) u0()).f66561d.setAdapter(O0());
        ((m0) u0()).f66563f.setStartContentDescription(c.r.common_close);
    }

    private final void T0() {
        ((m0) u0()).f66563f.setActionListener(new PortCheckerHistoryListFragment$setOnClick$1(this));
    }

    /* access modifiers changed from: private */
    public final void U0(View view, float f10, float f11, a<d1> aVar) {
        b bVar = new b(getActivity());
        bVar.b(getString(c.r.tools_action_delete), new m(aVar));
        bVar.f(view, (int) f10, (int) f11);
    }

    static /* synthetic */ void V0(PortCheckerHistoryListFragment portCheckerHistoryListFragment, View view, float f10, float f11, a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f11 = 0.0f;
        }
        portCheckerHistoryListFragment.U0(view, f10, f11, aVar);
    }

    /* access modifiers changed from: private */
    public static final void W0(a aVar) {
        f0.p(aVar, "$deleteBlock");
        aVar.invoke();
    }

    private final void X0() {
        P0().getHistoryItemList().j(getViewLifecycleOwner(), new n(new PortCheckerHistoryListFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void Y0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        R0();
        T0();
        Q0();
        X0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: N0 */
    public m0 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        m0 d10 = m0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    @NotNull
    public final PortCheckerHistoryListAdapter O0() {
        return (PortCheckerHistoryListAdapter) this.f54585h.getValue();
    }

    public final void S0(@NotNull a<d1> aVar) {
        f0.p(aVar, "block");
        this.f54583f = aVar;
    }
}

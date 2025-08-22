package com.tplink.lib.networktoolsbox.ui.pingTest.view;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.ui.b;
import com.tplink.lib.networktoolsbox.ui.pingTest.PingTestHistoryListAdapter;
import com.tplink.lib.networktoolsbox.ui.pingTest.model.PingTestHistoryItem;
import com.tplink.lib.networktoolsbox.ui.pingTest.viewModel.PingTestHistoryViewModel;
import ec.a;
import gm.l;
import ic.k0;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J2\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0002J\u001a\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestHistoryModalFragment;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "Lkotlin/d1;", "N2", "O2", "Landroid/view/View;", "parentView", "", "touchX", "touchY", "Lkotlin/Function0;", "deleteBlock", "S2", "view", "Landroid/os/Bundle;", "savedInstanceState", "L1", "onCreate", "Lic/k0;", "X", "Lic/k0;", "mBinding", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/viewModel/PingTestHistoryViewModel;", "Y", "Lkotlin/p;", "M2", "()Lcom/tplink/lib/networktoolsbox/ui/pingTest/viewModel/PingTestHistoryViewModel;", "mViewModel", "<init>", "()V", "Z", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PingTestHistoryModalFragment extends TPModalBottomSheet {
    @NotNull
    public static final a Z = new a((u) null);
    /* access modifiers changed from: private */
    public k0 X;
    @NotNull
    private final p Y = r.a(new PingTestHistoryModalFragment$mViewModel$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestHistoryModalFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/pingTest/view/PingTestHistoryModalFragment;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final PingTestHistoryModalFragment a() {
            return new PingTestHistoryModalFragment();
        }
    }

    /* access modifiers changed from: private */
    public final PingTestHistoryViewModel M2() {
        return (PingTestHistoryViewModel) this.Y.getValue();
    }

    private final void N2() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        X1(false);
        Z1(Integer.valueOf(c.s.ThemeOverlay_NetworkTools_BottomSheetDialog));
        S1(Integer.valueOf(c.l.tools_fragment_ping_test_history));
    }

    private final void O2() {
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        PingTestHistoryListAdapter pingTestHistoryListAdapter = new PingTestHistoryListAdapter(requireContext, new g(this));
        k0 k0Var = this.X;
        k0 k0Var2 = null;
        if (k0Var == null) {
            f0.S("mBinding");
            k0Var = null;
        }
        k0Var.f66495c.setAdapter(pingTestHistoryListAdapter);
        k0 k0Var3 = this.X;
        if (k0Var3 == null) {
            f0.S("mBinding");
            k0Var3 = null;
        }
        k0Var3.f66498f.setActionListener(new PingTestHistoryModalFragment$initView$1(this));
        M2().getShowEmptyView().j(this, new h(new PingTestHistoryModalFragment$initView$2(this)));
        M2().getHistoryList().j(this, new i(new PingTestHistoryModalFragment$initView$3(pingTestHistoryListAdapter)));
        M2().getPingTestHistory();
        sk.c.k().w(a.b.f66006l, "ActionHistoryEnter", "HistoryCount", Long.valueOf((long) M2().getOriginalHistoryList().size()));
        k0 k0Var4 = this.X;
        if (k0Var4 == null) {
            f0.S("mBinding");
        } else {
            k0Var2 = k0Var4;
        }
        k0Var2.f66498f.setStartContentDescription(c.r.common_close);
    }

    /* access modifiers changed from: private */
    public static final void P2(PingTestHistoryModalFragment pingTestHistoryModalFragment, View view, float f10, float f11, PingTestHistoryItem pingTestHistoryItem) {
        f0.p(pingTestHistoryModalFragment, "this$0");
        f0.p(view, "fragment");
        f0.p(pingTestHistoryItem, "item");
        pingTestHistoryModalFragment.S2(view, f10, f11, new PingTestHistoryModalFragment$initView$adapter$1$1(pingTestHistoryModalFragment, pingTestHistoryItem));
    }

    /* access modifiers changed from: private */
    public static final void Q2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void R2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void S2(View view, float f10, float f11, gm.a<d1> aVar) {
        b bVar = new b(getActivity());
        bVar.b(getString(c.r.tools_action_delete), new f(aVar));
        bVar.f(view, (int) f10, (int) f11);
    }

    static /* synthetic */ void T2(PingTestHistoryModalFragment pingTestHistoryModalFragment, View view, float f10, float f11, gm.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f11 = 0.0f;
        }
        pingTestHistoryModalFragment.S2(view, f10, f11, aVar);
    }

    /* access modifiers changed from: private */
    public static final void U2(gm.a aVar) {
        f0.p(aVar, "$deleteBlock");
        aVar.invoke();
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.L1(view, bundle);
        k0 a10 = k0.a(view);
        f0.o(a10, "bind(view)");
        this.X = a10;
        O2();
    }

    public void onCreate(@Nullable Bundle bundle) {
        N2();
        super.onCreate(bundle);
    }
}

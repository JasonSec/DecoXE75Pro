package com.tplink.lib.networktoolsbox.ui.macLookup.view;

import android.os.Bundle;
import android.view.View;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.ui.b;
import com.tplink.lib.networktoolsbox.ui.macLookup.MacLookupHistoryListAdapter;
import com.tplink.lib.networktoolsbox.ui.macLookup.viewModel.MacLookupHistoryViewModel;
import gm.l;
import ic.g0;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b#\u0010$J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J2\u0010\u000e\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0002J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u001a\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014R\u0016\u0010\u0017\u001a\u00020\u00028\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8FX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/macLookup/view/MacLookupHistoryFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lic/g0;", "Lkotlin/d1;", "B3", "A3", "F3", "Landroid/view/View;", "parentView", "", "touchX", "touchY", "Lkotlin/Function0;", "deleteBlock", "C3", "Landroid/os/Bundle;", "savedInstanceState", "L2", "container", "x3", "q3", "V1", "Lic/g0;", "mBinding", "Lcom/tplink/lib/networktoolsbox/ui/macLookup/viewModel/MacLookupHistoryViewModel;", "b2", "Lkotlin/p;", "z3", "()Lcom/tplink/lib/networktoolsbox/ui/macLookup/viewModel/MacLookupHistoryViewModel;", "mViewModel", "Lcom/tplink/lib/networktoolsbox/ui/macLookup/MacLookupHistoryListAdapter;", "i2", "y3", "()Lcom/tplink/lib/networktoolsbox/ui/macLookup/MacLookupHistoryListAdapter;", "adapter", "<init>", "()V", "v2", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class MacLookupHistoryFragment extends BaseMvvmModalSheet<g0> {
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    public static final a f54383v2 = new a((u) null);
    /* access modifiers changed from: private */
    public g0 V1;
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    private final p f54384b2 = r.a(new MacLookupHistoryFragment$mViewModel$2(this));
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    private final p f54385i2 = r.a(new MacLookupHistoryFragment$adapter$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/macLookup/view/MacLookupHistoryFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/macLookup/view/MacLookupHistoryFragment;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final MacLookupHistoryFragment a() {
            return new MacLookupHistoryFragment();
        }
    }

    private final void A3() {
        z3().getLookupHistory();
    }

    private final void B3() {
        g0 g0Var = this.V1;
        g0 g0Var2 = null;
        if (g0Var == null) {
            f0.S("mBinding");
            g0Var = null;
        }
        g0Var.f66408c.setAdapter(y3());
        g0 g0Var3 = this.V1;
        if (g0Var3 == null) {
            f0.S("mBinding");
            g0Var3 = null;
        }
        g0Var3.f66411f.setStartContentDescription(c.r.common_close);
        g0 g0Var4 = this.V1;
        if (g0Var4 == null) {
            f0.S("mBinding");
        } else {
            g0Var2 = g0Var4;
        }
        g0Var2.f66411f.setActionListener(new MacLookupHistoryFragment$initView$1(this));
    }

    /* access modifiers changed from: private */
    public final void C3(View view, float f10, float f11, gm.a<d1> aVar) {
        b bVar = new b(getActivity());
        bVar.b(getString(c.r.tools_action_delete), new e(aVar));
        bVar.f(view, (int) f10, (int) f11);
    }

    static /* synthetic */ void D3(MacLookupHistoryFragment macLookupHistoryFragment, View view, float f10, float f11, gm.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f11 = 0.0f;
        }
        macLookupHistoryFragment.C3(view, f10, f11, aVar);
    }

    /* access modifiers changed from: private */
    public static final void E3(gm.a aVar) {
        f0.p(aVar, "$deleteBlock");
        aVar.invoke();
    }

    private final void F3() {
        z3().getHistoryList().j(this, new f(new MacLookupHistoryFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void G3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final MacLookupHistoryViewModel z3() {
        return (MacLookupHistoryViewModel) this.f54384b2.getValue();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        X1(false);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Z1(Integer.valueOf(c.s.ThemeOverlay_NetworkTools_BottomSheetDialog));
        S1(Integer.valueOf(c.l.tools_fragment_mac_lookup_history_list));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        B3();
        A3();
        F3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: x3 */
    public g0 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        g0 a10 = g0.a(view);
        f0.o(a10, "bind(container)");
        this.V1 = a10;
        if (a10 != null) {
            return a10;
        }
        f0.S("mBinding");
        return null;
    }

    @NotNull
    public final MacLookupHistoryListAdapter y3() {
        return (MacLookupHistoryListAdapter) this.f54385i2.getValue();
    }
}

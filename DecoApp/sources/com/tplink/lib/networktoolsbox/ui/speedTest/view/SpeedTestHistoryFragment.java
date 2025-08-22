package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.e;
import com.tplink.lib.networktoolsbox.common.utils.ui.b;
import com.tplink.lib.networktoolsbox.ui.speedTest.SpeedTestHistoryListAdapter;
import com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestHistoryItem;
import com.tplink.lib.networktoolsbox.ui.speedTest.viewModel.SpeedTestHistoryViewModel;
import gm.l;
import ic.o0;
import kc.a;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.p;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b#\u0010$J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J2\u0010\u000f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0002J\u0012\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001b\u0010\"\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/speedTest/view/SpeedTestHistoryFragment;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "Lkotlin/d1;", "P2", "Q2", "O2", "S2", "W2", "Landroid/view/View;", "parentView", "", "touchX", "touchY", "Lkotlin/Function0;", "deleteBlock", "T2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "view", "L1", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/SpeedTestHistoryListAdapter;", "X", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/SpeedTestHistoryListAdapter;", "adapter", "Lic/o0;", "Y", "Lic/o0;", "mBinding", "Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestHistoryViewModel;", "Z", "Lkotlin/p;", "N2", "()Lcom/tplink/lib/networktoolsbox/ui/speedTest/viewModel/SpeedTestHistoryViewModel;", "mViewModel", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class SpeedTestHistoryFragment extends TPModalBottomSheet {
    /* access modifiers changed from: private */
    public SpeedTestHistoryListAdapter X;
    /* access modifiers changed from: private */
    public o0 Y;
    @NotNull
    private final p Z = r.a(new SpeedTestHistoryFragment$mViewModel$2(this));

    /* access modifiers changed from: private */
    public final SpeedTestHistoryViewModel N2() {
        return (SpeedTestHistoryViewModel) this.Z.getValue();
    }

    private final void O2() {
        N2().getSpeedTestHistory();
    }

    private final void P2() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        X1(false);
        Z1(Integer.valueOf(c.s.ThemeOverlay_NetworkTools_BottomSheetDialog));
        S1(Integer.valueOf(c.l.tools_fragment_speed_test_history));
    }

    private final void Q2() {
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        this.X = new SpeedTestHistoryListAdapter(requireContext, new SpeedTestHistoryFragment$initView$1(this), new q(this));
        o0 o0Var = this.Y;
        o0 o0Var2 = null;
        if (o0Var == null) {
            f0.S("mBinding");
            o0Var = null;
        }
        RecyclerView recyclerView = o0Var.f66621d;
        SpeedTestHistoryListAdapter speedTestHistoryListAdapter = this.X;
        if (speedTestHistoryListAdapter == null) {
            f0.S("adapter");
            speedTestHistoryListAdapter = null;
        }
        recyclerView.setAdapter(speedTestHistoryListAdapter);
        e.b bVar = new e.b();
        Context requireContext2 = requireContext();
        f0.o(requireContext2, "requireContext()");
        e.b l10 = bVar.l(a.b(requireContext2, 16));
        Context requireContext3 = requireContext();
        f0.o(requireContext3, "requireContext()");
        e h10 = l10.i(a.b(requireContext3, 16)).h();
        o0 o0Var3 = this.Y;
        if (o0Var3 == null) {
            f0.S("mBinding");
        } else {
            o0Var2 = o0Var3;
        }
        o0Var2.f66621d.addItemDecoration(h10);
        S2();
    }

    /* access modifiers changed from: private */
    public static final void R2(SpeedTestHistoryFragment speedTestHistoryFragment, View view, float f10, float f11, SpeedTestHistoryItem speedTestHistoryItem) {
        f0.p(speedTestHistoryFragment, "this$0");
        f0.p(view, "view");
        f0.p(speedTestHistoryItem, "item");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y.a(speedTestHistoryFragment), (CoroutineContext) null, (CoroutineStart) null, new SpeedTestHistoryFragment$initView$2$1(speedTestHistoryFragment, view, f10, f11, speedTestHistoryItem, (kotlin.coroutines.c<? super SpeedTestHistoryFragment$initView$2$1>) null), 3, (Object) null);
    }

    private final void S2() {
        o0 o0Var = this.Y;
        if (o0Var == null) {
            f0.S("mBinding");
            o0Var = null;
        }
        o0Var.f66623f.setActionListener(new SpeedTestHistoryFragment$setOnClick$1(this));
    }

    /* access modifiers changed from: private */
    public final void T2(View view, float f10, float f11, gm.a<d1> aVar) {
        b bVar = new b(getActivity());
        bVar.b(getString(c.r.tools_action_delete), new r(aVar));
        bVar.f(view, (int) f10, (int) f11);
    }

    static /* synthetic */ void U2(SpeedTestHistoryFragment speedTestHistoryFragment, View view, float f10, float f11, gm.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f11 = 0.0f;
        }
        speedTestHistoryFragment.T2(view, f10, f11, aVar);
    }

    /* access modifiers changed from: private */
    public static final void V2(gm.a aVar) {
        f0.p(aVar, "$deleteBlock");
        aVar.invoke();
    }

    private final void W2() {
        N2().getHistoryItemList().j(this, new p(new SpeedTestHistoryFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void X2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.L1(view, bundle);
        o0 a10 = o0.a(view);
        f0.o(a10, "bind(view)");
        this.Y = a10;
        Q2();
        O2();
        W2();
    }

    public void onCreate(@Nullable Bundle bundle) {
        P2();
        super.onCreate(bundle);
    }
}

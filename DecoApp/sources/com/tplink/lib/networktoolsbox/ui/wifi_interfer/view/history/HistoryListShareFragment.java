package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view.history;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.h;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.adapter.wifi_interfer.InterferHistoryListAdapter;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.common.utils.e;
import com.tplink.lib.networktoolsbox.common.utils.ui.b;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.viewModel.WifiInterferHistoryViewModel;
import gm.l;
import ic.f0;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b)\u0010*J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J$\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J0\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006-"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/history/HistoryListShareFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/f0;", "Lkotlin/d1;", "P0", "R0", "V0", "Q0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "N0", "G0", "Landroid/content/Context;", "context", "onAttach", "Landroid/view/View;", "parentView", "", "touchX", "touchY", "Lkotlin/Function0;", "deleteBlock", "S0", "Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_interfer/InterferHistoryListAdapter;", "f", "Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_interfer/InterferHistoryListAdapter;", "adapter", "Llc/a;", "g", "Llc/a;", "historyCallBack", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/viewModel/WifiInterferHistoryViewModel;", "h", "Lkotlin/p;", "O0", "()Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/viewModel/WifiInterferHistoryViewModel;", "mViewModel", "<init>", "()V", "i", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class HistoryListShareFragment extends BaseFragment<f0> {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f54874i = new a((u) null);
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public InterferHistoryListAdapter f54875f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public lc.a f54876g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f54877h = r.a(new HistoryListShareFragment$mViewModel$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/history/HistoryListShareFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/history/HistoryListShareFragment;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final HistoryListShareFragment a() {
            return new HistoryListShareFragment();
        }
    }

    public static final /* synthetic */ f0 L0(HistoryListShareFragment historyListShareFragment) {
        return (f0) historyListShareFragment.u0();
    }

    /* access modifiers changed from: private */
    public final WifiInterferHistoryViewModel O0() {
        return (WifiInterferHistoryViewModel) this.f54877h.getValue();
    }

    private final void P0() {
        y.a(this).d(new HistoryListShareFragment$initData$1(this, (c<? super HistoryListShareFragment$initData$1>) null));
    }

    private final void Q0() {
        this.f54875f = new InterferHistoryListAdapter(new HistoryListShareFragment$initList$1(this));
        RecyclerView recyclerView = ((f0) u0()).f66397d;
        InterferHistoryListAdapter interferHistoryListAdapter = this.f54875f;
        if (interferHistoryListAdapter == null) {
            kotlin.jvm.internal.f0.S("adapter");
            interferHistoryListAdapter = null;
        }
        recyclerView.setAdapter(interferHistoryListAdapter);
        Resources resources = getResources();
        int i10 = c.g.tools_dp_10;
        ((f0) u0()).f66397d.addItemDecoration(new e.b().j((int) resources.getDimension(i10), h.e(getResources(), c.f.tools_transparent, (Resources.Theme) null), (int) getResources().getDimension(i10)).l((int) getResources().getDimension(i10)).i((int) getResources().getDimension(i10)).h());
        ((f0) u0()).f66397d.setLayoutManager(new LinearLayoutManager(getActivity()));
        R0();
        ((f0) u0()).f66399f.setStartContentDescription(c.r.common_close);
    }

    private final void R0() {
        ((f0) u0()).f66399f.setActionListener(new HistoryListShareFragment$setOnClick$1(this));
    }

    public static /* synthetic */ void T0(HistoryListShareFragment historyListShareFragment, View view, float f10, float f11, gm.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f11 = 0.0f;
        }
        historyListShareFragment.S0(view, f10, f11, aVar);
    }

    /* access modifiers changed from: private */
    public static final void U0(gm.a aVar) {
        kotlin.jvm.internal.f0.p(aVar, "$deleteBlock");
        aVar.invoke();
    }

    private final void V0() {
        O0().getHistoryList().j(this, new b(new HistoryListShareFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void W0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        Q0();
        P0();
        V0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: N0 */
    public f0 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        kotlin.jvm.internal.f0.p(layoutInflater, "inflater");
        f0 d10 = f0.d(layoutInflater, viewGroup, false);
        kotlin.jvm.internal.f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    public final void S0(@NotNull View view, float f10, float f11, @NotNull gm.a<d1> aVar) {
        kotlin.jvm.internal.f0.p(view, "parentView");
        kotlin.jvm.internal.f0.p(aVar, "deleteBlock");
        b bVar = new b(getActivity());
        bVar.b(getString(c.r.tools_action_delete), new a(aVar));
        bVar.f(view, (int) f10, (int) f11);
    }

    public void onAttach(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        super.onAttach(context);
        Fragment parentFragment = getParentFragment();
        kotlin.jvm.internal.f0.n(parentFragment, "null cannot be cast to non-null type com.tplink.lib.networktoolsbox.ui.wifi_interfer.InterferHistoryCallBack");
        this.f54876g = (lc.a) parentFragment;
    }
}

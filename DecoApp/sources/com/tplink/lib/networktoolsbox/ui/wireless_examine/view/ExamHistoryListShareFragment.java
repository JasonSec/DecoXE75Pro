package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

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
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.adapter.wifi_exam.ExamHistoryListAdapter;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.common.utils.e;
import com.tplink.lib.networktoolsbox.common.utils.ui.b;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineHistoryViewModel;
import gm.l;
import ic.e0;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b*\u0010+J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J2\u0010\u0010\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0002J$\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0019H\u0016R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006."}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryListShareFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/e0;", "Lkotlin/d1;", "S0", "Q0", "T0", "X0", "R0", "Landroid/view/View;", "parentView", "", "touchX", "touchY", "Lkotlin/Function0;", "deleteBlock", "U0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "O0", "G0", "Landroid/content/Context;", "context", "onAttach", "Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_exam/ExamHistoryListAdapter;", "f", "Lcom/tplink/lib/networktoolsbox/common/adapter/wifi_exam/ExamHistoryListAdapter;", "adapter", "Lmc/a;", "g", "Lmc/a;", "historyCallBack", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/viewModel/WirelessExamineHistoryViewModel;", "h", "Lkotlin/p;", "P0", "()Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/viewModel/WirelessExamineHistoryViewModel;", "mViewModel", "<init>", "()V", "i", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class ExamHistoryListShareFragment extends BaseFragment<e0> {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f55058i = new a((u) null);
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public ExamHistoryListAdapter f55059f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public mc.a f55060g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f55061h = r.a(new ExamHistoryListShareFragment$mViewModel$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryListShareFragment$a;", "", "Lcom/tplink/lib/networktoolsbox/ui/wireless_examine/view/ExamHistoryListShareFragment;", "a", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final ExamHistoryListShareFragment a() {
            return new ExamHistoryListShareFragment();
        }
    }

    public static final /* synthetic */ e0 L0(ExamHistoryListShareFragment examHistoryListShareFragment) {
        return (e0) examHistoryListShareFragment.u0();
    }

    /* access modifiers changed from: private */
    public final WirelessExamineHistoryViewModel P0() {
        return (WirelessExamineHistoryViewModel) this.f55061h.getValue();
    }

    private final void Q0() {
        y.a(this).d(new ExamHistoryListShareFragment$initData$1(this, (c<? super ExamHistoryListShareFragment$initData$1>) null));
    }

    private final void R0() {
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        this.f55059f = new ExamHistoryListAdapter(requireContext, new ExamHistoryListShareFragment$initList$1(this));
        RecyclerView recyclerView = ((e0) u0()).f66382c;
        ExamHistoryListAdapter examHistoryListAdapter = this.f55059f;
        if (examHistoryListAdapter == null) {
            f0.S("adapter");
            examHistoryListAdapter = null;
        }
        recyclerView.setAdapter(examHistoryListAdapter);
        Resources resources = getResources();
        int i10 = c.g.tools_dp_10;
        ((e0) u0()).f66382c.addItemDecoration(new e.b().j((int) resources.getDimension(i10), h.e(getResources(), c.f.tools_transparent, (Resources.Theme) null), (int) getResources().getDimension(i10)).l((int) getResources().getDimension(i10)).i((int) getResources().getDimension(i10)).h());
        ((e0) u0()).f66382c.setLayoutManager(new LinearLayoutManager(getActivity()));
        g.g(((e0) u0()).f66384e.getStartOptionView()).r(new ExamHistoryListShareFragment$initList$2(this));
    }

    private final void S0() {
        R0();
    }

    private final void T0() {
        ((e0) u0()).f66384e.setActionListener(new ExamHistoryListShareFragment$setOnClick$1(this));
    }

    /* access modifiers changed from: private */
    public final void U0(View view, float f10, float f11, gm.a<d1> aVar) {
        b bVar = new b(getActivity());
        bVar.b(getString(c.r.tools_action_delete), new j(aVar));
        bVar.f(view, (int) f10, (int) f11);
    }

    static /* synthetic */ void V0(ExamHistoryListShareFragment examHistoryListShareFragment, View view, float f10, float f11, gm.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f11 = 0.0f;
        }
        examHistoryListShareFragment.U0(view, f10, f11, aVar);
    }

    /* access modifiers changed from: private */
    public static final void W0(gm.a aVar) {
        f0.p(aVar, "$deleteBlock");
        aVar.invoke();
    }

    private final void X0() {
        P0().getHistoryListLiveData().j(this, new k(new ExamHistoryListShareFragment$subscribeToViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void Y0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        S0();
        T0();
        Q0();
        X0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: O0 */
    public e0 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        e0 d10 = e0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    public void onAttach(@NotNull Context context) {
        f0.p(context, "context");
        super.onAttach(context);
        Fragment parentFragment = getParentFragment();
        f0.n(parentFragment, "null cannot be cast to non-null type com.tplink.lib.networktoolsbox.ui.wireless_examine.HistoryCallBack");
        this.f55060g = (mc.a) parentFragment;
    }
}

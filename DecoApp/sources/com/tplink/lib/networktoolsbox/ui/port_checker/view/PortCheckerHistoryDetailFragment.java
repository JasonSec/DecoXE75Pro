package com.tplink.lib.networktoolsbox.ui.port_checker.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tplink.base.entity.operator.PortScanResult;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseFragment;
import com.tplink.lib.networktoolsbox.ui.port_checker.PortCheckerPortListAdapter;
import com.tplink.lib.networktoolsbox.ui.port_checker.model.PortCheckRecord;
import com.tplink.lib.networktoolsbox.ui.port_checker.viewModel.PortCheckerHistoryViewModel;
import ic.l0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0010¢\u0006\u0004\b#\u0010$J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J$\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0016R\u001c\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8FX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002XD¢\u0006\u0006\n\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/port_checker/view/PortCheckerHistoryDetailFragment;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseFragment;", "Lic/l0;", "Lkotlin/d1;", "O0", "N0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "K0", "G0", "", "m", "Lkotlin/Function0;", "f", "Lgm/a;", "backClickBlock", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/viewModel/PortCheckerHistoryViewModel;", "g", "Lkotlin/p;", "M0", "()Lcom/tplink/lib/networktoolsbox/ui/port_checker/viewModel/PortCheckerHistoryViewModel;", "mViewModel", "Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortCheckerPortListAdapter;", "h", "L0", "()Lcom/tplink/lib/networktoolsbox/ui/port_checker/PortCheckerPortListAdapter;", "adapter", "", "i", "Ljava/lang/String;", "IP_REGULAR_EXPRESSION", "<init>", "(Lgm/a;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PortCheckerHistoryDetailFragment extends BaseFragment<l0> {
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public final gm.a<d1> f54577f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f54578g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f54579h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final String f54580i;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/lib/networktoolsbox/ui/port_checker/view/PortCheckerHistoryDetailFragment$a", "Lcom/tplink/design/topbar/TPTopBar$e;", "Lkotlin/d1;", "b", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TPTopBar.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortCheckerHistoryDetailFragment f54581a;

        a(PortCheckerHistoryDetailFragment portCheckerHistoryDetailFragment) {
            this.f54581a = portCheckerHistoryDetailFragment;
        }

        public void b() {
            gm.a H0 = this.f54581a.f54577f;
            if (H0 != null) {
                H0.invoke();
            }
        }
    }

    public PortCheckerHistoryDetailFragment() {
        this((gm.a) null, 1, (u) null);
    }

    public PortCheckerHistoryDetailFragment(@Nullable gm.a<d1> aVar) {
        this.f54577f = aVar;
        this.f54578g = r.a(new PortCheckerHistoryDetailFragment$mViewModel$2(this));
        this.f54579h = r.a(PortCheckerHistoryDetailFragment$adapter$2.f54582a);
        this.f54580i = "^[0-9.]+$";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PortCheckerHistoryDetailFragment(gm.a aVar, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : aVar);
    }

    public static final /* synthetic */ l0 J0(PortCheckerHistoryDetailFragment portCheckerHistoryDetailFragment) {
        return (l0) portCheckerHistoryDetailFragment.u0();
    }

    private final PortCheckerHistoryViewModel M0() {
        return (PortCheckerHistoryViewModel) this.f54578g.getValue();
    }

    private final void N0() {
        ArrayList<PortScanResult> openPortList;
        PortCheckRecord selectedItem = M0().getSelectedItem();
        Integer num = null;
        ((l0) u0()).f66540f.setTitle(selectedItem != null ? selectedItem.getHostName() : null);
        String string = getString(c.r.tools_port_checker_no_open_ports_found);
        f0.o(string, "getString(R.string.tools…cker_no_open_ports_found)");
        if (!(selectedItem == null || (openPortList = selectedItem.getOpenPortList()) == null)) {
            num = Integer.valueOf(openPortList.size());
        }
        if (num != null && num.intValue() > 0) {
            string = getString(c.r.tools_port_checker_open_ports_found, num.toString());
            f0.o(string, "getString(\n             ….toString()\n            )");
        }
        ((l0) u0()).f66541g.setText(string);
        ArrayList arrayList = new ArrayList();
        if (selectedItem != null) {
            Iterator<PortScanResult> it2 = selectedItem.getOpenPortList().iterator();
            while (it2.hasNext()) {
                PortScanResult next = it2.next();
                f0.o(next, "it.openPortList");
                arrayList.add(M0().convertToPortInfoItem(next));
            }
        }
        L0().e(arrayList);
    }

    private final void O0() {
        ((l0) u0()).f66537c.setAdapter(L0());
        ((l0) u0()).f66540f.setStartActionListener(new a(this));
        ((l0) u0()).f66540f.setStartContentDescription(c.r.talkback_back);
        g.g(((l0) u0()).f66540f.getTitleView()).r(new PortCheckerHistoryDetailFragment$initView$2(this));
    }

    /* access modifiers changed from: protected */
    public void G0(@Nullable Bundle bundle) {
        O0();
        N0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: K0 */
    public l0 o0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        l0 d10 = l0.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    @NotNull
    public final PortCheckerPortListAdapter L0() {
        return (PortCheckerPortListAdapter) this.f54579h.getValue();
    }

    public boolean m() {
        gm.a<d1> aVar = this.f54577f;
        if (aVar == null) {
            return true;
        }
        aVar.invoke();
        return true;
    }
}

package com.tplink.apps.feature.iptv.wan.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.iptv.model.PortItem;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.iptv.c;
import com.tplink.apps.feature.iptv.wan.adapter.e;
import com.tplink.apps.feature.iptv.wan.view.IPTVPortFragment;
import com.tplink.apps.feature.iptv.wan.viewmodel.IPTVViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import sb.d;
import t7.j;
import x2.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001/B\u0007¢\u0006\u0004\b,\u0010-J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u001a\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0012\u0010\u0010\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u00060"}, d2 = {"Lcom/tplink/apps/feature/iptv/wan/view/IPTVPortSelectFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lt7/j;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lkotlin/d1;", "C3", "D3", "K3", "J3", "G3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "z3", "q3", "L2", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "Lcom/tplink/apps/feature/iptv/wan/view/IPTVPortFragment$b;", "listener", "F3", "Lcom/tplink/apps/feature/iptv/wan/viewmodel/IPTVViewModel;", "x2", "Lkotlin/p;", "B3", "()Lcom/tplink/apps/feature/iptv/wan/viewmodel/IPTVViewModel;", "mViewModel", "Lcom/tplink/apps/feature/iptv/wan/adapter/e;", "y2", "A3", "()Lcom/tplink/apps/feature/iptv/wan/adapter/e;", "mAdapter", "", "O2", "Ljava/lang/String;", "deviceId", "V2", "Lcom/tplink/apps/feature/iptv/wan/view/IPTVPortFragment$b;", "", "w3", "I", "selectedCount", "<init>", "()V", "E3", "a", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class IPTVPortSelectFragment extends Hilt_IPTVPortSelectFragment<j> implements TPModalBottomSheet.b {
    @NotNull
    public static final a E3 = new a((u) null);
    private static c E4 = null;
    @NotNull
    private static final String M3 = "iptv_device_id";
    @Nullable
    private String O2;
    @Nullable
    private IPTVPortFragment.b V2;

    /* renamed from: w3  reason: collision with root package name */
    private int f31902w3;
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f31903x2 = FragmentViewModelLazyKt.h(this, n0.d(IPTVViewModel.class), new IPTVPortSelectFragment$special$$inlined$activityViewModels$default$1(this), new IPTVPortSelectFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new IPTVPortSelectFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    private final p f31904y2 = r.a(IPTVPortSelectFragment$mAdapter$2.f31905a);

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/iptv/wan/view/IPTVPortSelectFragment$a;", "", "", "deviceId", "Lcom/tplink/apps/feature/iptv/wan/view/IPTVPortSelectFragment;", "a", "IPTV_DEVICE_ID", "Ljava/lang/String;", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final IPTVPortSelectFragment a(@NotNull String str) {
            f0.p(str, "deviceId");
            Bundle bundle = new Bundle();
            bundle.putSerializable(IPTVPortSelectFragment.M3, str);
            IPTVPortSelectFragment iPTVPortSelectFragment = new IPTVPortSelectFragment();
            iPTVPortSelectFragment.setArguments(bundle);
            return iPTVPortSelectFragment;
        }
    }

    private final e A3() {
        return (e) this.f31904y2.getValue();
    }

    private final IPTVViewModel B3() {
        return (IPTVViewModel) this.f31903x2.getValue();
    }

    private final void C3() {
        if (getArguments() != null) {
            this.O2 = requireArguments().getString(M3);
        }
    }

    private final void D3() {
        ((j) Y2()).f35046f.setAdapter(A3());
        ArrayList<PortItem> arrayList = new ArrayList<>();
        for (Object next : B3().o()) {
            if (f0.g(((PortItem) next).getDeviceId(), this.O2)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(v.Z(arrayList, 10));
        for (PortItem port : arrayList) {
            Integer port2 = port.getPort();
            f0.m(port2);
            arrayList2.add(Integer.valueOf(port2.intValue()));
        }
        List Q5 = CollectionsKt___CollectionsKt.Q5(arrayList2);
        ArrayList<com.tplink.apps.data.iptv.model.a> arrayList3 = new ArrayList<>();
        Iterator it2 = B3().l().iterator();
        while (true) {
            boolean z10 = true;
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            com.tplink.apps.data.iptv.model.a aVar = (com.tplink.apps.data.iptv.model.a) next2;
            if (!f0.g(aVar.v(), this.O2) || aVar.A() == null) {
                z10 = false;
            }
            if (z10) {
                arrayList3.add(next2);
            }
        }
        for (com.tplink.apps.data.iptv.model.a aVar2 : arrayList3) {
            ArrayList arrayList4 = new ArrayList();
            PortItem i10 = B3().m().i();
            if (f0.g(i10 != null ? i10.getDeviceId() : null, this.O2)) {
                List<PortItem> A = aVar2.A();
                if (A != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (Object next3 : A) {
                        if (!f0.g(((PortItem) next3).getPort(), B3().m().j())) {
                            arrayList5.add(next3);
                        }
                    }
                    arrayList4.addAll(arrayList5);
                }
            } else {
                List<PortItem> A2 = aVar2.A();
                f0.m(A2);
                arrayList4.addAll(A2);
            }
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                PortItem portItem = (PortItem) it3.next();
                List<Integer> u10 = aVar2.u();
                if (u10 != null) {
                    portItem.setBackhaulPort(Boolean.valueOf(CollectionsKt___CollectionsKt.R1(u10, portItem.getPort())));
                }
                portItem.setComboPort(Boolean.valueOf(f0.g(aVar2.t(), portItem.getPort())));
                portItem.setInUse(Boolean.valueOf(CollectionsKt___CollectionsKt.R1(Q5, portItem.getPort())));
            }
            A3().l(arrayList4);
            ((j) Y2()).f35045e.setImageResource(aVar2.z());
        }
        List list = B3().k().get(this.O2);
        if (list != null) {
            A3().n(list);
        }
        A3().m(new o(this));
    }

    /* access modifiers changed from: private */
    public static final void E3(IPTVPortSelectFragment iPTVPortSelectFragment, View view) {
        if (E4 == null) {
            E4 = new c();
        }
        int i10 = 0;
        if (!E4.b(d.b("com/tplink/apps/feature/iptv/wan/view/IPTVPortSelectFragment", "initView$lambda$8", new Object[]{view}))) {
            f0.p(iPTVPortSelectFragment, "this$0");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.iptv.model.PortItem");
            PortItem portItem = (PortItem) tag;
            Boolean isComboPort = portItem.isComboPort();
            Boolean bool = Boolean.TRUE;
            if (f0.g(isComboPort, bool)) {
                iPTVPortSelectFragment.G3();
            }
            TextView textView = ((j) iPTVPortSelectFragment.Y2()).f35042b;
            f0.o(textView, "viewBinding.deviceIptvComboTv");
            if (!f0.g(portItem.isComboPort(), bool)) {
                i10 = 8;
            }
            textView.setVisibility(i10);
            iPTVPortSelectFragment.K3();
        }
    }

    private final void G3() {
        new b(requireContext()).B(c.k.common_ok, new m(this)).r(c.k.common_cancel, new n(this)).J(c.C0298c.mp_wl_iptv_combo_title).m(c.C0298c.mp_wl_iptv_combo_tip).O();
    }

    /* access modifiers changed from: private */
    public static final void H3(IPTVPortSelectFragment iPTVPortSelectFragment, DialogInterface dialogInterface, int i10) {
        f0.p(iPTVPortSelectFragment, "this$0");
        iPTVPortSelectFragment.A3().k();
        TextView textView = ((j) iPTVPortSelectFragment.Y2()).f35042b;
        f0.o(textView, "viewBinding.deviceIptvComboTv");
        textView.setVisibility(8);
        dialogInterface.dismiss();
        iPTVPortSelectFragment.K3();
    }

    /* access modifiers changed from: private */
    public static final void I3(IPTVPortSelectFragment iPTVPortSelectFragment, DialogInterface dialogInterface, int i10) {
        f0.p(iPTVPortSelectFragment, "this$0");
        dialogInterface.dismiss();
        iPTVPortSelectFragment.K3();
    }

    private final void J3() {
        String str;
        b w02 = new b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog).B(c.k.common_ok, (DialogInterface.OnClickListener) null);
        if (B3().n() > 1) {
            str = getString(c.C0298c.mp_wl_iptv_lan_ports_count_maximum, Integer.valueOf(B3().n()));
        } else {
            str = getString(c.C0298c.mp_wl_iptv_lan_port_count_maximum);
        }
        w02.n(str).O();
    }

    private final void K3() {
        this.f31902w3 = A3().f();
        n2(requireContext().getString(c.C0298c.mp_wl_iptv_menu_add, new Object[]{Integer.valueOf(this.f31902w3)}));
        h2(Boolean.TRUE);
    }

    public final void F3(@NotNull IPTVPortFragment.b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.V2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.d.mp_wl_common_back));
        C2(Integer.valueOf(c.C0298c.mp_wl_iptv_port_select_title));
        o2(Integer.valueOf(c.k.common_add));
        V1(this);
        S1(Integer.valueOf(c.b.mp_wl_fragment_iptv_port_select));
        h2(Boolean.FALSE);
    }

    public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        if (this.f31902w3 + B3().o().size() > B3().n()) {
            J3();
            return;
        }
        if (B3().s()) {
            B3().i(A3().g());
        } else {
            IPTVViewModel B3 = B3();
            String str = this.O2;
            if (str == null) {
                str = "";
            }
            B3.u(str, A3().g());
        }
        IPTVPortFragment.b bVar = this.V2;
        if (bVar != null) {
            bVar.a();
        }
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        C3();
        D3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: z3 */
    public j G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        j a10 = j.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}

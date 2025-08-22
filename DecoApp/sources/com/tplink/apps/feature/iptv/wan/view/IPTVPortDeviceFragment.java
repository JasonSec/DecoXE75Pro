package com.tplink.apps.feature.iptv.wan.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.data.iptv.model.PortItem;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.internet.c;
import com.tplink.apps.feature.iptv.c;
import com.tplink.apps.feature.iptv.wan.view.IPTVPortFragment;
import com.tplink.apps.feature.iptv.wan.view.IPTVPortSelectFragment;
import com.tplink.apps.feature.iptv.wan.viewmodel.IPTVViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import t7.i;
import x2.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001/B\u0007¢\u0006\u0004\b,\u0010-J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u001a\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\tH\u0002J\u001a\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u0012\u0010\u0013\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u0012\u0010\u0014\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u000e\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018R\u001b\u0010 \u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u00060"}, d2 = {"Lcom/tplink/apps/feature/iptv/wan/view/IPTVPortDeviceFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lt7/i;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lkotlin/d1;", "C3", "D3", "I3", "H3", "", "", "", "Lcom/tplink/apps/data/iptv/model/PortItem;", "z3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "y3", "L2", "q3", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "Lcom/tplink/apps/feature/iptv/wan/view/IPTVPortFragment$b;", "listener", "G3", "Lcom/tplink/apps/feature/iptv/wan/viewmodel/IPTVViewModel;", "x2", "Lkotlin/p;", "B3", "()Lcom/tplink/apps/feature/iptv/wan/viewmodel/IPTVViewModel;", "mViewModel", "Lcom/tplink/apps/feature/iptv/wan/adapter/c;", "y2", "A3", "()Lcom/tplink/apps/feature/iptv/wan/adapter/c;", "mAdapter", "O2", "Lcom/tplink/apps/feature/iptv/wan/view/IPTVPortFragment$b;", "", "V2", "I", "selectedCount", "<init>", "()V", "w3", "a", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class IPTVPortDeviceFragment extends Hilt_IPTVPortDeviceFragment<i> implements TPModalBottomSheet.b {
    private static c E3;
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    public static final a f31893w3 = new a((u) null);
    @Nullable
    private IPTVPortFragment.b O2;
    private int V2;
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f31894x2 = FragmentViewModelLazyKt.h(this, n0.d(IPTVViewModel.class), new IPTVPortDeviceFragment$special$$inlined$activityViewModels$default$1(this), new IPTVPortDeviceFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new IPTVPortDeviceFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    private final p f31895y2 = r.a(IPTVPortDeviceFragment$mAdapter$2.f31896a);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/feature/iptv/wan/view/IPTVPortDeviceFragment$a;", "", "Lcom/tplink/apps/feature/iptv/wan/view/IPTVPortDeviceFragment;", "a", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final IPTVPortDeviceFragment a() {
            return new IPTVPortDeviceFragment();
        }
    }

    private final com.tplink.apps.feature.iptv.wan.adapter.c A3() {
        return (com.tplink.apps.feature.iptv.wan.adapter.c) this.f31895y2.getValue();
    }

    private final IPTVViewModel B3() {
        return (IPTVViewModel) this.f31894x2.getValue();
    }

    private final void C3() {
        B3().j();
    }

    private final void D3() {
        ((i) Y2()).f35040c.setAdapter(A3());
        A3().g(B3().l());
        A3().k(z3());
        A3().j(new c(this));
        I3();
    }

    /* access modifiers changed from: private */
    public static final void E3(IPTVPortDeviceFragment iPTVPortDeviceFragment, View view) {
        if (E3 == null) {
            E3 = new c();
        }
        if (!E3.b(d.b("com/tplink/apps/feature/iptv/wan/view/IPTVPortDeviceFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(iPTVPortDeviceFragment, "this$0");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.iptv.model.IPTVPortDeviceItem");
            IPTVPortSelectFragment.a aVar = IPTVPortSelectFragment.E3;
            String v10 = ((com.tplink.apps.data.iptv.model.a) tag).v();
            if (v10 == null) {
                v10 = "";
            }
            IPTVPortSelectFragment a10 = aVar.a(v10);
            a10.F3(new d(iPTVPortDeviceFragment));
            FragmentManager childFragmentManager = iPTVPortDeviceFragment.getChildFragmentManager();
            f0.o(childFragmentManager, "childFragmentManager");
            a10.show(childFragmentManager, IPTVPortSelectFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public static final void F3(IPTVPortDeviceFragment iPTVPortDeviceFragment) {
        f0.p(iPTVPortDeviceFragment, "this$0");
        iPTVPortDeviceFragment.A3().k(iPTVPortDeviceFragment.z3());
        iPTVPortDeviceFragment.I3();
    }

    private final void H3() {
        String str;
        b w02 = new b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog).B(c.k.common_ok, (DialogInterface.OnClickListener) null);
        if (B3().n() > 1) {
            str = getString(c.C0298c.mp_wl_iptv_lan_ports_count_maximum, Integer.valueOf(B3().n()));
        } else {
            str = getString(c.C0298c.mp_wl_iptv_lan_port_count_maximum);
        }
        w02.n(str).O();
    }

    private final void I3() {
        Boolean bool;
        this.V2 = 0;
        for (List size : CollectionsKt___CollectionsKt.Q5(B3().k().values())) {
            this.V2 += size.size();
        }
        if (this.V2 > 0) {
            n2(requireContext().getString(c.C0298c.mp_wl_iptv_menu_done, new Object[]{Integer.valueOf(this.V2)}));
            bool = Boolean.TRUE;
        } else {
            S1(Integer.valueOf(c.b.mp_wl_fragment_iptv_port_device));
            bool = Boolean.FALSE;
        }
        h2(bool);
    }

    private final Map<String, List<PortItem>> z3() {
        ArrayList arrayList;
        HashMap hashMap = new HashMap();
        for (PortItem portItem : B3().o()) {
            if (hashMap.containsKey(portItem.getDeviceId())) {
                arrayList = (ArrayList) hashMap.get(portItem.getDeviceId());
                if (arrayList == null) {
                }
            } else {
                String deviceId = portItem.getDeviceId();
                if (deviceId == null) {
                    deviceId = "";
                }
                hashMap.put(deviceId, new ArrayList());
                arrayList = (ArrayList) hashMap.get(portItem.getDeviceId());
                if (arrayList == null) {
                }
            }
            arrayList.add(portItem);
        }
        for (Map.Entry next : B3().k().entrySet()) {
            if (hashMap.containsKey(next.getKey())) {
                ArrayList arrayList2 = (ArrayList) hashMap.get(next.getKey());
                if (arrayList2 != null) {
                    arrayList2.addAll((Collection) next.getValue());
                }
            } else {
                hashMap.put(next.getKey(), new ArrayList((Collection) next.getValue()));
            }
        }
        return hashMap;
    }

    public final void G3(@NotNull IPTVPortFragment.b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.O2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.d.mp_wl_common_back));
        C2(Integer.valueOf(c.C0298c.mp_wl_iptv_port_select_title));
        o2(Integer.valueOf(c.k.common_done));
        V1(this);
        S1(Integer.valueOf(c.b.mp_wl_fragment_iptv_port_device));
        h2(Boolean.FALSE);
    }

    public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        if (this.V2 + B3().o().size() > B3().n()) {
            H3();
            return;
        }
        for (List<PortItem> i10 : B3().k().values()) {
            B3().i(i10);
        }
        IPTVPortFragment.b bVar = this.O2;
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
    /* renamed from: y3 */
    public i G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        i a10 = i.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}

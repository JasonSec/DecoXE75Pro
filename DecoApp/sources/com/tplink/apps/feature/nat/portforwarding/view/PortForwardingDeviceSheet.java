package com.tplink.apps.feature.nat.portforwarding.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.portforwarding.adapter.PortForwardingDeviceAdapter;
import com.tplink.apps.feature.nat.portforwarding.viewmodel.PortForwardingEditViewModel;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import y7.b0;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000234B\u0007¢\u0006\u0004\b0\u00101J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0018\u0010\u000e\u001a\u00020\u00032\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002J\u001a\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014J\u0010\u0010\u0018\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001b\u0010\"\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010/¨\u00065"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingDeviceSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Ly7/b0;", "Lkotlin/d1;", "A3", "", "res", "D3", "(Ljava/lang/Boolean;)V", "E3", "F3", "", "Lcom/tplink/apps/data/nat/portforwarding/model/a;", "portDevices", "I3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "z3", "L2", "q3", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingDeviceSheet$b;", "listener", "H3", "", "x2", "Ljava/lang/String;", "srcSelectedIP", "Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingEditViewModel;", "y2", "Lkotlin/p;", "C3", "()Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingEditViewModel;", "viewModel", "Lcom/tplink/apps/feature/nat/portforwarding/adapter/PortForwardingDeviceAdapter;", "O2", "Lcom/tplink/apps/feature/nat/portforwarding/adapter/PortForwardingDeviceAdapter;", "deviceAdapter", "", "Lc8/a;", "V2", "Ljava/util/List;", "deviceList", "w3", "Lc8/a;", "selectedItem", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingDeviceSheet$b;", "<init>", "()V", "M3", "a", "b", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class PortForwardingDeviceSheet extends Hilt_PortForwardingDeviceSheet<b0> {
    @NotNull
    private static final String E4 = "selected_ip";
    @NotNull
    public static final a M3 = new a((u) null);
    private static c M4;
    @Nullable
    private b E3;
    private PortForwardingDeviceAdapter O2;
    @NotNull
    private final List<c8.a> V2 = new ArrayList();
    @Nullable

    /* renamed from: w3  reason: collision with root package name */
    private c8.a f32757w3;
    @Nullable

    /* renamed from: x2  reason: collision with root package name */
    private String f32758x2;
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    private final p f32759y2 = FragmentViewModelLazyKt.h(this, n0.d(PortForwardingEditViewModel.class), new PortForwardingDeviceSheet$special$$inlined$activityViewModels$default$1(this), new PortForwardingDeviceSheet$special$$inlined$activityViewModels$default$2((gm.a) null, this), new PortForwardingDeviceSheet$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingDeviceSheet$a;", "", "", "string", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingDeviceSheet;", "a", "SELECTED_IP", "Ljava/lang/String;", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final PortForwardingDeviceSheet a(@Nullable String str) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(PortForwardingDeviceSheet.E4, str);
            PortForwardingDeviceSheet portForwardingDeviceSheet = new PortForwardingDeviceSheet();
            portForwardingDeviceSheet.setArguments(bundle);
            return portForwardingDeviceSheet;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingDeviceSheet$b;", "", "", "ip", "mac", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@Nullable String str, @Nullable String str2);
    }

    private final void A3() {
        C3().C().j(this, new e0(new PortForwardingDeviceSheet$doSubscribeViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void B3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final PortForwardingEditViewModel C3() {
        return (PortForwardingEditViewModel) this.f32759y2.getValue();
    }

    /* access modifiers changed from: private */
    public final void D3(Boolean bool) {
        if (f0.g(bool, Boolean.TRUE)) {
            I3(CollectionsKt___CollectionsKt.Q5(C3().B()));
        }
    }

    private final void E3() {
        if (getArguments() != null) {
            this.f32758x2 = requireArguments().getString(E4);
        }
    }

    private final void F3() {
        String string = getString(C3().Z());
        f0.o(string, "getString(viewModel.getTitleRes())");
        TPBlankView tPBlankView = ((b0) Y2()).f35288d;
        String string2 = getString(c.e.mp_wl_port_forwarding_list_empty_tip, string);
        f0.o(string2, "getString(\n             …   titleStr\n            )");
        tPBlankView.setBlankLabel((CharSequence) string2);
        ((b0) Y2()).f35286b.getTitle().setSingleLine(false);
        PortForwardingDeviceAdapter portForwardingDeviceAdapter = null;
        this.O2 = new PortForwardingDeviceAdapter((Boolean) null, 1, (u) null);
        I3(CollectionsKt___CollectionsKt.Q5(C3().B()));
        RecyclerView recyclerView = ((b0) Y2()).f35287c;
        PortForwardingDeviceAdapter portForwardingDeviceAdapter2 = this.O2;
        if (portForwardingDeviceAdapter2 == null) {
            f0.S("deviceAdapter");
            portForwardingDeviceAdapter2 = null;
        }
        recyclerView.setAdapter(portForwardingDeviceAdapter2);
        PortForwardingDeviceAdapter portForwardingDeviceAdapter3 = this.O2;
        if (portForwardingDeviceAdapter3 == null) {
            f0.S("deviceAdapter");
        } else {
            portForwardingDeviceAdapter = portForwardingDeviceAdapter3;
        }
        portForwardingDeviceAdapter.m(new f0(this));
    }

    /* access modifiers changed from: private */
    public static final void G3(PortForwardingDeviceSheet portForwardingDeviceSheet, View view) {
        com.tplink.apps.data.nat.portforwarding.model.a e10;
        com.tplink.apps.data.nat.portforwarding.model.a e11;
        com.tplink.apps.data.nat.portforwarding.model.a e12;
        c8.a d10;
        if (M4 == null) {
            M4 = new sb.c();
        }
        if (!M4.b(d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingDeviceSheet", "initView$lambda$4", new Object[]{view}))) {
            f0.p(portForwardingDeviceSheet, "this$0");
            Object tag = view.getTag();
            String str = null;
            portForwardingDeviceSheet.f32757w3 = tag instanceof c8.a ? (c8.a) tag : null;
            List T5 = CollectionsKt___CollectionsKt.T5(portForwardingDeviceSheet.V2);
            int i10 = 0;
            for (Object next : T5) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt__CollectionsKt.X();
                }
                c8.a aVar = (c8.a) next;
                if (aVar.f()) {
                    d10 = c8.a.d(aVar, (com.tplink.apps.data.nat.portforwarding.model.a) null, false, 1, (Object) null);
                } else {
                    com.tplink.apps.data.nat.portforwarding.model.a e13 = aVar.e();
                    c8.a aVar2 = portForwardingDeviceSheet.f32757w3;
                    if (f0.g(e13, aVar2 != null ? aVar2.e() : null)) {
                        d10 = c8.a.d(aVar, (com.tplink.apps.data.nat.portforwarding.model.a) null, true, 1, (Object) null);
                        portForwardingDeviceSheet.f32757w3 = d10;
                        if (d10 == null) {
                        }
                    }
                    i10 = i11;
                }
                T5.set(i10, d10);
                i10 = i11;
            }
            PortForwardingDeviceAdapter portForwardingDeviceAdapter = portForwardingDeviceSheet.O2;
            if (portForwardingDeviceAdapter == null) {
                f0.S("deviceAdapter");
                portForwardingDeviceAdapter = null;
            }
            portForwardingDeviceAdapter.h(T5);
            b bVar = portForwardingDeviceSheet.E3;
            if (bVar != null) {
                c8.a aVar3 = portForwardingDeviceSheet.f32757w3;
                String h10 = (aVar3 == null || (e12 = aVar3.e()) == null) ? null : e12.h();
                c8.a aVar4 = portForwardingDeviceSheet.f32757w3;
                bVar.a(h10, (aVar4 == null || (e11 = aVar4.e()) == null) ? null : e11.i());
            }
            String str2 = portForwardingDeviceSheet.f32758x2;
            c8.a aVar5 = portForwardingDeviceSheet.f32757w3;
            if (!(aVar5 == null || (e10 = aVar5.e()) == null)) {
                str = e10.h();
            }
            portForwardingDeviceSheet.h2(Boolean.valueOf(!f0.g(str2, str)));
        }
    }

    private final void I3(List<com.tplink.apps.data.nat.portforwarding.model.a> list) {
        this.V2.clear();
        int i10 = 0;
        if (list != null) {
            boolean z10 = false;
            for (com.tplink.apps.data.nat.portforwarding.model.a next : list) {
                if (!TextUtils.equals(next.h(), this.f32758x2) || z10) {
                    this.V2.add(new c8.a(next, false));
                } else {
                    c8.a aVar = new c8.a(next, true);
                    this.f32757w3 = aVar;
                    this.V2.add(aVar);
                    z10 = true;
                }
            }
        }
        PortForwardingDeviceAdapter portForwardingDeviceAdapter = this.O2;
        if (portForwardingDeviceAdapter == null) {
            f0.S("deviceAdapter");
            portForwardingDeviceAdapter = null;
        }
        portForwardingDeviceAdapter.h(CollectionsKt___CollectionsKt.Q5(this.V2));
        ((b0) Y2()).f35287c.setVisibility(this.V2.isEmpty() ? 4 : 0);
        TPBlankView tPBlankView = ((b0) Y2()).f35288d;
        if (!this.V2.isEmpty()) {
            i10 = 8;
        }
        tPBlankView.setVisibility(i10);
    }

    public final void H3(@Nullable b bVar) {
        this.E3 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.k.common_background));
        C2(Integer.valueOf(c.e.mp_wl_port_forwarding_select_device));
        S1(Integer.valueOf(c.C0303c.mp_wl_sheet_port_forwarding_device));
        super.L2(bundle);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        E3();
        F3();
        A3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: z3 */
    public b0 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        b0 a10 = b0.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}

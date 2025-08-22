package com.tplink.apps.feature.nat.portforwarding.view;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import c8.d;
import com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingServiceType;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.portforwarding.adapter.h;
import com.tplink.apps.feature.nat.portforwarding.viewmodel.PortForwardingEditViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.Serializable;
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
import y7.d0;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002)*B\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u001a\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\r\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0014\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006+"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingServiceSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Ly7/d0;", "Lkotlin/d1;", "B3", "z3", "A3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "x3", "Landroid/app/Dialog;", "onCreateDialog", "q3", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingServiceSheet$b;", "listener", "D3", "", "Lc8/d;", "x2", "Ljava/util/List;", "serviceList", "Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;", "y2", "Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;", "selectedServiceType", "O2", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingServiceSheet$b;", "Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingEditViewModel;", "V2", "Lkotlin/p;", "y3", "()Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingEditViewModel;", "editViewModel", "<init>", "()V", "w3", "a", "b", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class PortForwardingServiceSheet extends Hilt_PortForwardingServiceSheet<d0> {
    @NotNull
    public static final String E3 = "selected_service";
    private static c M3;
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    public static final a f32789w3 = new a((u) null);
    @Nullable
    private b O2;
    @NotNull
    private final p V2 = FragmentViewModelLazyKt.h(this, n0.d(PortForwardingEditViewModel.class), new PortForwardingServiceSheet$special$$inlined$activityViewModels$default$1(this), new PortForwardingServiceSheet$special$$inlined$activityViewModels$default$2((gm.a) null, this), new PortForwardingServiceSheet$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final List<d> f32790x2 = new ArrayList();
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    private EnumPortForwardingServiceType f32791y2;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingServiceSheet$a;", "", "Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;", "mServiceType", "Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingServiceSheet;", "a", "", "SELECTED_SERVICE", "Ljava/lang/String;", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final PortForwardingServiceSheet a(@Nullable EnumPortForwardingServiceType enumPortForwardingServiceType) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("selected_service", enumPortForwardingServiceType);
            PortForwardingServiceSheet portForwardingServiceSheet = new PortForwardingServiceSheet();
            portForwardingServiceSheet.setArguments(bundle);
            return portForwardingServiceSheet;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/view/PortForwardingServiceSheet$b;", "", "Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;", "serviceType", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@NotNull EnumPortForwardingServiceType enumPortForwardingServiceType);
    }

    private final void A3() {
        EnumPortForwardingServiceType[] values = EnumPortForwardingServiceType.values();
        int length = values.length;
        for (int i10 = 0; i10 < length; i10++) {
            EnumPortForwardingServiceType enumPortForwardingServiceType = values[i10];
            this.f32790x2.add(new d(enumPortForwardingServiceType, enumPortForwardingServiceType == this.f32791y2));
        }
    }

    private final void B3() {
        A3();
        h hVar = new h(y3().W());
        hVar.l(new g1(this, hVar));
        ((d0) Y2()).f35315b.setAdapter(hVar);
        hVar.h(CollectionsKt___CollectionsKt.Q5(this.f32790x2));
    }

    /* access modifiers changed from: private */
    public static final void C3(PortForwardingServiceSheet portForwardingServiceSheet, h hVar, View view) {
        if (M3 == null) {
            M3 = new c();
        }
        if (!M3.b(sb.d.b("com/tplink/apps/feature/nat/portforwarding/view/PortForwardingServiceSheet", "initView$lambda$1", new Object[]{view}))) {
            f0.p(portForwardingServiceSheet, "this$0");
            f0.p(hVar, "$mPortServiceAdapter");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.feature.nat.portforwarding.bean.PortForwardingServiceBean");
            d dVar = (d) tag;
            int i10 = 0;
            for (Object next : portForwardingServiceSheet.f32790x2) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt__CollectionsKt.X();
                }
                d dVar2 = (d) next;
                if (f0.g(dVar2, dVar)) {
                    portForwardingServiceSheet.f32790x2.set(i10, d.d(dVar, (EnumPortForwardingServiceType) null, true, 1, (Object) null));
                } else if (dVar2.f()) {
                    portForwardingServiceSheet.f32790x2.set(i10, d.d(dVar2, (EnumPortForwardingServiceType) null, false, 1, (Object) null));
                }
                i10 = i11;
            }
            portForwardingServiceSheet.f32791y2 = dVar.e();
            hVar.h(CollectionsKt___CollectionsKt.Q5(portForwardingServiceSheet.f32790x2));
        }
    }

    private final PortForwardingEditViewModel y3() {
        return (PortForwardingEditViewModel) this.V2.getValue();
    }

    private final void z3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("selected_service");
            EnumPortForwardingServiceType enumPortForwardingServiceType = serializable instanceof EnumPortForwardingServiceType ? (EnumPortForwardingServiceType) serializable : null;
            if (enumPortForwardingServiceType == null) {
                enumPortForwardingServiceType = this.f32791y2;
            }
            this.f32791y2 = enumPortForwardingServiceType;
        }
        PortForwardingEditViewModel y32 = y3();
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        y32.b0(requireContext);
    }

    public final void D3(@Nullable b bVar) {
        this.O2 = bVar;
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(c.e.mp_wl_port_forwarding_service_type));
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.e.mp_wl_port_forwarding_back));
        S1(Integer.valueOf(c.C0303c.mp_wl_sheet_port_forwarding_recycler_view));
        return super.onCreateDialog(bundle);
    }

    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        b bVar;
        f0.p(dialogInterface, "dialog");
        EnumPortForwardingServiceType enumPortForwardingServiceType = this.f32791y2;
        if (!(enumPortForwardingServiceType == null || (bVar = this.O2) == null)) {
            bVar.a(enumPortForwardingServiceType);
        }
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        z3();
        B3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: x3 */
    public d0 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        d0 a10 = d0.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}

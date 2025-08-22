package com.tplink.apps.feature.nat.addressreservation.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.addressreservation.adapter.SelectDeviceForReservationAdapter;
import com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.c;
import v2.a;
import x2.b;
import y7.h0;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u00012B\u0007¢\u0006\u0004\b/\u00100J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002J\u001a\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u0012\u0010\u0011\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u0012\u0010\u0012\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J1\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R&\u0010.\u001a\u0012\u0012\u0004\u0012\u00020*0)j\b\u0012\u0004\u0012\u00020*`+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00063"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/view/SelectClientsSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Ly7/h0;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$c;", "Lcom/tplink/apps/feature/nat/addressreservation/adapter/SelectDeviceForReservationAdapter$a;", "Lkotlin/d1;", "z3", "y3", "", "max", "A3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "w3", "L2", "q3", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "x", "", "mac", "ip", "", "isChecked", "isReachLimit", "B", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;)V", "Lcom/tplink/apps/feature/nat/addressreservation/adapter/SelectDeviceForReservationAdapter;", "x2", "Lcom/tplink/apps/feature/nat/addressreservation/adapter/SelectDeviceForReservationAdapter;", "adapter", "Lcom/tplink/apps/feature/nat/addressreservation/viewmodel/AddressReservationViewModel;", "y2", "Lkotlin/p;", "x3", "()Lcom/tplink/apps/feature/nat/addressreservation/viewmodel/AddressReservationViewModel;", "viewModel", "Ljava/util/ArrayList;", "Ls5/c;", "Lkotlin/collections/ArrayList;", "O2", "Ljava/util/ArrayList;", "selectList", "<init>", "()V", "V2", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class SelectClientsSheet extends Hilt_SelectClientsSheet<h0> implements TPModalBottomSheet.b, TPModalBottomSheet.c, SelectDeviceForReservationAdapter.a {
    @NotNull
    public static final a V2 = new a((u) null);
    @NotNull
    private ArrayList<c> O2 = new ArrayList<>();
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final SelectDeviceForReservationAdapter f32408x2 = new SelectDeviceForReservationAdapter();
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    private final p f32409y2 = FragmentViewModelLazyKt.h(this, n0.d(AddressReservationViewModel.class), new SelectClientsSheet$special$$inlined$activityViewModels$default$1(this), new SelectClientsSheet$special$$inlined$activityViewModels$default$2((gm.a) null, this), new SelectClientsSheet$special$$inlined$activityViewModels$default$3(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/view/SelectClientsSheet$a;", "", "Lcom/tplink/apps/feature/nat/addressreservation/view/SelectClientsSheet;", "a", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final SelectClientsSheet a() {
            return new SelectClientsSheet();
        }
    }

    private final void A3(int i10) {
        new b(requireContext()).n(getString(c.e.mp_wl_address_reservation_up_to_devices_can_be_added_to_owner, Integer.valueOf(i10))).r(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private final AddressReservationViewModel x3() {
        return (AddressReservationViewModel) this.f32409y2.getValue();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v0, resolved type: s5.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: s5.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: s5.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: s5.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: s5.c} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void y3() {
        /*
            r11 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel r1 = r11.x3()
            java.util.List r1 = r1.J()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L_0x0013:
            boolean r2 = r1.hasNext()
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0089
            java.lang.Object r2 = r1.next()
            s5.a r2 = (s5.a) r2
            com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel r5 = r11.x3()
            androidx.lifecycle.f0 r5 = r5.O()
            java.lang.Object r5 = r5.f()
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            r6 = 0
            if (r5 == 0) goto L_0x006c
            java.lang.String r7 = "value"
            kotlin.jvm.internal.f0.o(r5, r7)
            java.util.Iterator r5 = r5.iterator()
        L_0x003b:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x006a
            java.lang.Object r7 = r5.next()
            r8 = r7
            s5.c r8 = (s5.c) r8
            java.lang.String r9 = r8.i()
            java.lang.String r10 = r2.j()
            boolean r9 = kotlin.jvm.internal.f0.g(r9, r10)
            if (r9 == 0) goto L_0x0066
            java.lang.String r8 = r8.k()
            java.lang.String r9 = r2.k()
            boolean r8 = kotlin.jvm.internal.f0.g(r8, r9)
            if (r8 == 0) goto L_0x0066
            r8 = r3
            goto L_0x0067
        L_0x0066:
            r8 = r4
        L_0x0067:
            if (r8 == 0) goto L_0x003b
            r6 = r7
        L_0x006a:
            s5.c r6 = (s5.c) r6
        L_0x006c:
            if (r6 != 0) goto L_0x0013
            com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel r3 = r11.x3()
            android.content.Context r4 = r11.getContext()
            java.lang.String r5 = r2.k()
            java.lang.String r6 = r2.j()
            boolean r3 = r3.a0(r4, r5, r6)
            r2.p(r3)
            r0.add(r2)
            goto L_0x0013
        L_0x0089:
            com.tplink.apps.feature.nat.addressreservation.adapter.SelectDeviceForReservationAdapter r1 = r11.f32408x2
            r1.h(r0)
            t1.c r1 = r11.Y2()
            y7.h0 r1 = (y7.h0) r1
            com.tplink.design.blank.TPBlankView r1 = r1.f35378b
            r1.setLoading(r4)
            t1.c r1 = r11.Y2()
            y7.h0 r1 = (y7.h0) r1
            com.tplink.design.blank.TPBlankView r1 = r1.f35378b
            java.lang.String r2 = "viewBinding.blankView"
            kotlin.jvm.internal.f0.o(r1, r2)
            int r2 = r0.size()
            if (r2 > 0) goto L_0x00ae
            r2 = r3
            goto L_0x00af
        L_0x00ae:
            r2 = r4
        L_0x00af:
            r5 = 8
            if (r2 == 0) goto L_0x00b5
            r2 = r4
            goto L_0x00b6
        L_0x00b5:
            r2 = r5
        L_0x00b6:
            r1.setVisibility(r2)
            t1.c r1 = r11.Y2()
            y7.h0 r1 = (y7.h0) r1
            androidx.recyclerview.widget.RecyclerView r1 = r1.f35379c
            java.lang.String r2 = "viewBinding.recyclerView"
            kotlin.jvm.internal.f0.o(r1, r2)
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x00cd
            goto L_0x00ce
        L_0x00cd:
            r3 = r4
        L_0x00ce:
            if (r3 == 0) goto L_0x00d1
            goto L_0x00d2
        L_0x00d1:
            r4 = r5
        L_0x00d2:
            r1.setVisibility(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.addressreservation.view.SelectClientsSheet.y3():void");
    }

    private final void z3() {
        Menu menu;
        Window window;
        View decorView;
        View findViewById;
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null || (findViewById = decorView.findViewById(a.h.touch_outside)) == null)) {
            findViewById.setOnClickListener((View.OnClickListener) null);
        }
        y3();
        Toolbar toolbar = (Toolbar) ((h0) Y2()).getRoot().findViewById(c.g.toolbar);
        if (!(toolbar == null || (menu = toolbar.getMenu()) == null)) {
            menu.add(getString(c.k.common_add));
        }
        this.f32408x2.r(requireContext());
        this.f32408x2.t(x3().Q());
        ((h0) Y2()).f35379c.setAdapter(this.f32408x2);
        this.f32408x2.q(this);
    }

    public void B(@NotNull String str, @NotNull String str2, boolean z10, @Nullable Boolean bool) {
        f0.p(str, "mac");
        f0.p(str2, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        if (f0.g(bool, Boolean.TRUE)) {
            A3(x3().R());
            return;
        }
        if (z10) {
            this.O2.add(new s5.c(str2, str, (String) null, (String) null, (Boolean) null, 28, (u) null));
        } else {
            this.O2.remove(new s5.c(str2, str, (String) null, (String) null, (Boolean) null, 28, (u) null));
        }
        h2(Boolean.valueOf(!this.O2.isEmpty()));
        n2(getString(this.O2.isEmpty() ^ true ? c.e.mp_wl_address_reservation_add_with_num_placeholder : c.k.common_add, Integer.valueOf(this.O2.size())));
        f2(getString(this.O2.size() == 1 ? c.k.mp_accessibility_add_one_selected : this.O2.size() > 1 ? c.k.mp_accessibility_add_num_selected : c.k.common_add, Integer.valueOf(this.O2.size())));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(c.C0303c.mp_wl_sheet_reservation_select_device));
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(c.k.blacklist_add_client_select_clients));
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        o2(Integer.valueOf(c.k.common_add));
        b2(this);
        V1(this);
        h2(Boolean.FALSE);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0085, code lost:
        if (r11 != null) goto L_0x0051;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x004f, code lost:
        if (r11 != null) goto L_0x0051;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void i0(@org.jetbrains.annotations.NotNull com.tplink.design.bottomsheet.TPModalBottomSheet r11) {
        /*
            r10 = this;
            java.lang.String r0 = "sheet"
            kotlin.jvm.internal.f0.p(r11, r0)
            com.tplink.design.topbar.TPTopBar r11 = r10.W0()
            if (r11 == 0) goto L_0x000f
            r0 = 1
            r11.setEndOptionLoadingIndicatorVisible(r0)
        L_0x000f:
            java.util.ArrayList<s5.c> r11 = r10.O2
            java.util.Iterator r11 = r11.iterator()
        L_0x0015:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L_0x00a2
            java.lang.Object r0 = r11.next()
            s5.c r0 = (s5.c) r0
            com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel r1 = r10.x3()
            java.lang.String r2 = r0.i()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            boolean r1 = r1.Y(r2)
            r2 = 0
            java.lang.String r3 = "requireContext()"
            if (r1 == 0) goto L_0x005a
            com.tplink.design.dialog.b$a r4 = com.tplink.design.dialog.b.f46261a
            android.content.Context r5 = r10.requireContext()
            kotlin.jvm.internal.f0.o(r5, r3)
            int r11 = com.tplink.apps.feature.nat.c.e.mp_wl_address_reservation_ip_exists_notice
            java.lang.Integer r6 = java.lang.Integer.valueOf(r11)
            r7 = 0
            r8 = 4
            r9 = 0
            com.tplink.design.dialog.b.a.v(r4, r5, r6, r7, r8, r9)
            com.tplink.design.topbar.TPTopBar r11 = r10.W0()
            if (r11 == 0) goto L_0x0054
        L_0x0051:
            r11.setEndOptionLoadingIndicatorVisible(r2)
        L_0x0054:
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            r10.h2(r11)
            goto L_0x00a2
        L_0x005a:
            com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel r1 = r10.x3()
            java.lang.String r4 = r0.k()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            boolean r1 = r1.b0(r4)
            if (r1 == 0) goto L_0x0088
            com.tplink.design.dialog.b$a r4 = com.tplink.design.dialog.b.f46261a
            android.content.Context r5 = r10.requireContext()
            kotlin.jvm.internal.f0.o(r5, r3)
            int r11 = com.tplink.apps.feature.nat.c.e.mp_wl_address_reservation_mac_exists_notice
            java.lang.Integer r6 = java.lang.Integer.valueOf(r11)
            r7 = 0
            r8 = 4
            r9 = 0
            com.tplink.design.dialog.b.a.v(r4, r5, r6, r7, r8, r9)
            com.tplink.design.topbar.TPTopBar r11 = r10.W0()
            if (r11 == 0) goto L_0x0054
            goto L_0x0051
        L_0x0088:
            java.util.ArrayList<s5.c> r1 = r10.O2
            java.lang.Object r1 = kotlin.collections.CollectionsKt___CollectionsKt.k3(r1)
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x0015
            com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel r0 = r10.x3()
            java.util.ArrayList<s5.c> r1 = r10.O2
            r0.A(r1)
            r10.dismiss()
            goto L_0x0015
        L_0x00a2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.addressreservation.view.SelectClientsSheet.i0(com.tplink.design.bottomsheet.TPModalBottomSheet):void");
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        z3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: w3 */
    public h0 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        h0 a10 = h0.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    public void x(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        tPModalBottomSheet.dismiss();
    }
}

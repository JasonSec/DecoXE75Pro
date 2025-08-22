package com.tplink.apps.feature.nat.dmz.view;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.dmz.viewmodel.DmzSettingViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y7.j0;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002./B\u0007¢\u0006\u0004\b,\u0010-J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0016\u0010\u000b\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\b\u0010\f\u001a\u00020\u0004H\u0002J\u001a\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0012\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0012\u0010\u0013\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u000e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001a8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u001b\u0010%\u001a\u00020 8BX\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u00060"}, d2 = {"Lcom/tplink/apps/feature/nat/dmz/view/SelectDeviceSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Ly7/j0;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "Lkotlin/d1;", "I3", "J3", "F3", "", "Lw5/a;", "clientList", "N3", "E3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "D3", "L2", "q3", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "sheet", "i0", "Lcom/tplink/apps/feature/nat/dmz/view/SelectDeviceSheet$b;", "listener", "M3", "Lz7/b;", "x2", "Lz7/b;", "mAdapter", "y2", "mSearchAdapter", "Lcom/tplink/apps/feature/nat/dmz/viewmodel/DmzSettingViewModel;", "O2", "Lkotlin/p;", "H3", "()Lcom/tplink/apps/feature/nat/dmz/viewmodel/DmzSettingViewModel;", "viewModel", "V2", "Lcom/tplink/apps/feature/nat/dmz/view/SelectDeviceSheet$b;", "", "w3", "Ljava/lang/String;", "originalIp", "<init>", "()V", "a", "b", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class SelectDeviceSheet extends Hilt_SelectDeviceSheet<j0> implements TPModalBottomSheet.b {
    @NotNull
    public static final a E3 = new a((u) null);
    private static sb.c E4 = null;
    @NotNull
    private static final String M3 = "selected_ip";
    @NotNull
    private final p O2 = FragmentViewModelLazyKt.h(this, n0.d(DmzSettingViewModel.class), new SelectDeviceSheet$special$$inlined$activityViewModels$default$1(this), new SelectDeviceSheet$special$$inlined$activityViewModels$default$2((gm.a) null, this), new SelectDeviceSheet$special$$inlined$activityViewModels$default$3(this));
    @Nullable
    private b V2;
    @Nullable

    /* renamed from: w3  reason: collision with root package name */
    private String f32511w3;
    /* access modifiers changed from: private */

    /* renamed from: x2  reason: collision with root package name */
    public z7.b f32512x2;
    /* access modifiers changed from: private */

    /* renamed from: y2  reason: collision with root package name */
    public z7.b f32513y2;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/nat/dmz/view/SelectDeviceSheet$a;", "", "", "string", "Lcom/tplink/apps/feature/nat/dmz/view/SelectDeviceSheet;", "a", "SELECTED_IP", "Ljava/lang/String;", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final SelectDeviceSheet a(@Nullable String str) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(SelectDeviceSheet.M3, str);
            SelectDeviceSheet selectDeviceSheet = new SelectDeviceSheet();
            selectDeviceSheet.setArguments(bundle);
            return selectDeviceSheet;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/nat/dmz/view/SelectDeviceSheet$b;", "", "", "ip", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@Nullable String str);
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/apps/feature/nat/dmz/view/SelectDeviceSheet$c", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$g;", "Lkotlin/d1;", "b", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements TPMaterialSearchView.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SelectDeviceSheet f32514a;

        c(SelectDeviceSheet selectDeviceSheet) {
            this.f32514a = selectDeviceSheet;
        }

        public void a() {
            Window window;
            Dialog dialog = this.f32514a.getDialog();
            if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                window.setDimAmount(0.3f);
            }
            z7.b A3 = this.f32514a.f32512x2;
            z7.b bVar = null;
            if (A3 == null) {
                f0.S("mAdapter");
                A3 = null;
            }
            z7.b B3 = this.f32514a.f32513y2;
            if (B3 == null) {
                f0.S("mSearchAdapter");
            } else {
                bVar = B3;
            }
            A3.u(bVar.o());
            this.f32514a.E3();
        }

        public void b() {
            Window window;
            Dialog dialog = this.f32514a.getDialog();
            if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                window.setDimAmount(0.0f);
            }
            z7.b B3 = this.f32514a.f32513y2;
            z7.b bVar = null;
            if (B3 == null) {
                f0.S("mSearchAdapter");
                B3 = null;
            }
            z7.b A3 = this.f32514a.f32512x2;
            if (A3 == null) {
                f0.S("mAdapter");
            } else {
                bVar = A3;
            }
            B3.u(bVar.o());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/apps/feature/nat/dmz/view/SelectDeviceSheet$d", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$f;", "", "query", "", "onQueryTextSubmit", "newText", "onQueryTextChange", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TPMaterialSearchView.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SelectDeviceSheet f32515a;

        d(SelectDeviceSheet selectDeviceSheet) {
            this.f32515a = selectDeviceSheet;
        }

        public boolean onQueryTextChange(@Nullable String str) {
            return false;
        }

        public boolean onQueryTextSubmit(@Nullable String str) {
            z7.b B3 = this.f32515a.f32513y2;
            if (B3 == null) {
                f0.S("mSearchAdapter");
                B3 = null;
            }
            Context requireContext = this.f32515a.requireContext();
            f0.o(requireContext, "requireContext()");
            B3.v(requireContext, str);
            return true;
        }
    }

    /* access modifiers changed from: private */
    public final void E3() {
        boolean z10;
        z7.b bVar = this.f32512x2;
        z7.b bVar2 = null;
        if (bVar == null) {
            f0.S("mAdapter");
            bVar = null;
        }
        if (bVar.n() != null) {
            z7.b bVar3 = this.f32512x2;
            if (bVar3 == null) {
                f0.S("mAdapter");
            } else {
                bVar2 = bVar3;
            }
            if (!f0.g(bVar2.n(), this.f32511w3)) {
                z10 = true;
                h2(Boolean.valueOf(z10));
            }
        }
        z10 = false;
        h2(Boolean.valueOf(z10));
    }

    private final void F3() {
        H3().r().j(this, new s(new SelectDeviceSheet$doSubscribeViewModel$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void G3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final DmzSettingViewModel H3() {
        return (DmzSettingViewModel) this.O2.getValue();
    }

    private final void I3() {
        if (getArguments() != null) {
            this.f32511w3 = requireArguments().getString(M3);
        }
        H3().q();
    }

    private final void J3() {
        ((j0) Y2()).f35398c.getTitle().setSingleLine(false);
        ((j0) Y2()).f35400e.setVisibility(0);
        boolean S = H3().S();
        TPListSectionView tPListSectionView = ((j0) Y2()).f35398c;
        f0.o(tPListSectionView, "viewBinding.lvNotes");
        tPListSectionView.setVisibility(S ^ true ? 0 : 8);
        if (S) {
            C2(Integer.valueOf(c.e.mp_wl_dmz_client_sheet_title));
        }
        z7.b bVar = new z7.b(CollectionsKt__CollectionsKt.F(), 0);
        this.f32512x2 = bVar;
        bVar.t(new q(this));
        RecyclerView recyclerView = ((j0) Y2()).f35399d;
        z7.b bVar2 = this.f32512x2;
        z7.b bVar3 = null;
        if (bVar2 == null) {
            f0.S("mAdapter");
            bVar2 = null;
        }
        recyclerView.setAdapter(bVar2);
        this.f32513y2 = new z7.b(CollectionsKt__CollectionsKt.F(), 1);
        TPSearchBar tPSearchBar = ((j0) Y2()).f35400e;
        FragmentManager B0 = requireActivity().B0();
        f0.o(B0, "requireActivity().supportFragmentManager");
        tPSearchBar.setManager(B0);
        z7.b bVar4 = this.f32513y2;
        if (bVar4 == null) {
            f0.S("mSearchAdapter");
        } else {
            bVar3 = bVar4;
        }
        tPSearchBar.setSearchViewAdapter(bVar3);
        tPSearchBar.setSearchViewListener(new c(this));
        tPSearchBar.setTextChangeListener(new r(this));
        tPSearchBar.setOnQueryTextListener(new d(this));
        List f10 = H3().r().f();
        if (f10 == null) {
            f10 = CollectionsKt__CollectionsKt.F();
        }
        N3(f10);
    }

    /* access modifiers changed from: private */
    public static final void K3(SelectDeviceSheet selectDeviceSheet, View view) {
        if (E4 == null) {
            E4 = new sb.c();
        }
        if (!E4.b(sb.d.b("com/tplink/apps/feature/nat/dmz/view/SelectDeviceSheet", "initView$lambda$1", new Object[]{view}))) {
            f0.p(selectDeviceSheet, "this$0");
            selectDeviceSheet.E3();
        }
    }

    /* access modifiers changed from: private */
    public static final void L3(SelectDeviceSheet selectDeviceSheet, String str) {
        f0.p(selectDeviceSheet, "this$0");
        z7.b bVar = selectDeviceSheet.f32513y2;
        if (bVar == null) {
            f0.S("mSearchAdapter");
            bVar = null;
        }
        Context requireContext = selectDeviceSheet.requireContext();
        f0.o(requireContext, "requireContext()");
        bVar.v(requireContext, str);
    }

    /* access modifiers changed from: private */
    public final void N3(List<w5.a> list) {
        if (list.isEmpty()) {
            ((j0) Y2()).f35397b.setVisibility(0);
            ((j0) Y2()).f35400e.setVisibility(8);
            ((j0) Y2()).f35399d.setVisibility(8);
            return;
        }
        Iterator<w5.a> it2 = list.iterator();
        int i10 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i10 = -1;
                break;
            } else if (f0.g(it2.next().g(), this.f32511w3)) {
                break;
            } else {
                i10++;
            }
        }
        z7.b bVar = this.f32512x2;
        z7.b bVar2 = null;
        if (bVar == null) {
            f0.S("mAdapter");
            bVar = null;
        }
        bVar.s(list);
        z7.b bVar3 = this.f32512x2;
        if (bVar3 == null) {
            f0.S("mAdapter");
            bVar3 = null;
        }
        bVar3.u(i10);
        z7.b bVar4 = this.f32513y2;
        if (bVar4 == null) {
            f0.S("mSearchAdapter");
            bVar4 = null;
        }
        bVar4.s(list);
        z7.b bVar5 = this.f32513y2;
        if (bVar5 == null) {
            f0.S("mSearchAdapter");
        } else {
            bVar2 = bVar5;
        }
        bVar2.u(i10);
        ((j0) Y2()).f35397b.setVisibility(8);
        ((j0) Y2()).f35400e.setVisibility(0);
        ((j0) Y2()).f35399d.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: D3 */
    public j0 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        j0 a10 = j0.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.k.talkback_back));
        o2(Integer.valueOf(c.k.common_done));
        V1(this);
        S1(Integer.valueOf(c.C0303c.mp_wl_sheet_select_device));
        h2(Boolean.FALSE);
    }

    public final void M3(@NotNull b bVar) {
        f0.p(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.V2 = bVar;
    }

    public void i0(@NotNull TPModalBottomSheet tPModalBottomSheet) {
        f0.p(tPModalBottomSheet, "sheet");
        DmzSettingViewModel H3 = H3();
        z7.b bVar = this.f32512x2;
        z7.b bVar2 = null;
        if (bVar == null) {
            f0.S("mAdapter");
            bVar = null;
        }
        H3.d0(bVar.n());
        H3().C().n(Boolean.TRUE);
        b bVar3 = this.V2;
        if (bVar3 != null) {
            z7.b bVar4 = this.f32512x2;
            if (bVar4 == null) {
                f0.S("mAdapter");
            } else {
                bVar2 = bVar4;
            }
            bVar3.a(bVar2.n());
        }
        tPModalBottomSheet.dismiss();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        I3();
        J3();
        F3();
    }
}

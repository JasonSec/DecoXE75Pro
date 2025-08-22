package com.tplink.apps.feature.nat.ipmacbinding.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.navigation.fragment.f;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingItem;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.ipmacbinding.adapter.IpMacBindingAdapter;
import com.tplink.apps.feature.nat.ipmacbinding.bean.IpMacBindingCategoryBean;
import com.tplink.apps.feature.nat.ipmacbinding.viewmodel.IpMacBindingViewModel;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;
import y7.l;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b4\u00105J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0019\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\b\u0010\u0013\u001a\u00020\u0003H\u0002J\u001a\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002J$\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014J\u0012\u0010 \u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014J\u0018\u0010$\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020#H\u0016J\u0010\u0010&\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020%H\u0016R\u001b\u0010,\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00066"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/view/IpMacBindingFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ly7/l;", "Lkotlin/d1;", "K1", "V1", "Lb8/a;", "info", "I1", "", "result", "J1", "(Ljava/lang/Boolean;)V", "", "key", "N1", "L1", "Q1", "U1", "M1", "Landroid/view/View;", "v", "Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingItem;", "item", "S1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "G1", "l1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "onOptionsItemSelected", "Lcom/tplink/apps/feature/nat/ipmacbinding/viewmodel/IpMacBindingViewModel;", "o", "Lkotlin/p;", "H1", "()Lcom/tplink/apps/feature/nat/ipmacbinding/viewmodel/IpMacBindingViewModel;", "viewModel", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter;", "p", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter;", "ipMacBindingAdapter", "q", "Landroid/view/MenuItem;", "menuItem", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class IpMacBindingFragment extends Hilt_IpMacBindingFragment<l> {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f32633o = FragmentViewModelLazyKt.h(this, n0.d(IpMacBindingViewModel.class), new IpMacBindingFragment$special$$inlined$activityViewModels$default$1(this), new IpMacBindingFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new IpMacBindingFragment$special$$inlined$activityViewModels$default$3(this));
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public IpMacBindingAdapter f32634p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private MenuItem f32635q;

    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\"\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016¨\u0006\u000f"}, d2 = {"com/tplink/apps/feature/nat/ipmacbinding/view/IpMacBindingFragment$a", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/IpMacBindingAdapter$d;", "Lcom/tplink/apps/feature/nat/ipmacbinding/bean/IpMacBindingCategoryBean;", "bindingCategory", "Lkotlin/d1;", "c", "Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingItem;", "item", "b", "Landroid/view/View;", "view", "", "isShowMenu", "d", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements IpMacBindingAdapter.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IpMacBindingFragment f32636a;

        a(IpMacBindingFragment ipMacBindingFragment) {
            this.f32636a = ipMacBindingFragment;
        }

        public void a() {
            BaseMvvmFragment.W0(this.f32636a, "tplink://modular.platform/feature/lan/nat/address_reservation", (Bundle) null, (Integer) null, 6, (Object) null);
        }

        public void b(@Nullable IpMacBindingItem ipMacBindingItem) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(BindingDetailFragment.f32604v, ipMacBindingItem != null ? IpMacBindingItem.copy$default(ipMacBindingItem, (Boolean) null, (String) null, (String) null, (String) null, (String) null, 31, (Object) null) : null);
            f.a(this.f32636a).W(c.b.mp_wl_action_ipMacBindingFragment_to_bindingDetailFragment, bundle);
        }

        public void c(@NotNull IpMacBindingCategoryBean ipMacBindingCategoryBean) {
            f0.p(ipMacBindingCategoryBean, "bindingCategory");
            this.f32636a.H1().Z(ipMacBindingCategoryBean.isCustom());
            IpMacBindingAdapter y12 = this.f32636a.f32634p;
            if (y12 == null) {
                f0.S("ipMacBindingAdapter");
                y12 = null;
            }
            y12.y(this.f32636a.H1().w());
        }

        public void d(@NotNull View view, @Nullable IpMacBindingItem ipMacBindingItem, boolean z10) {
            String ipAddress;
            f0.p(view, "view");
            if (z10) {
                this.f32636a.S1(view, ipMacBindingItem);
            } else if (ipMacBindingItem != null && (ipAddress = ipMacBindingItem.getIpAddress()) != null) {
                this.f32636a.N1(ipAddress);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/nat/ipmacbinding/view/IpMacBindingFragment$b", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IpMacBindingFragment f32637a;

        b(IpMacBindingFragment ipMacBindingFragment) {
            this.f32637a = ipMacBindingFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            if (z11) {
                this.f32637a.H1().Y(z10);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/ipmacbinding/view/IpMacBindingFragment$c", "Lcom/tplink/design/extentions/a;", "Landroidx/appcompat/app/c;", "dialog", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements com.tplink.design.extentions.a {

        /* renamed from: b  reason: collision with root package name */
        private static sb.c f32638b;

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IpMacBindingFragment f32639a;

        c(IpMacBindingFragment ipMacBindingFragment) {
            this.f32639a = ipMacBindingFragment;
        }

        /* access modifiers changed from: private */
        public static final void d(androidx.appcompat.app.c cVar, IpMacBindingFragment ipMacBindingFragment, View view) {
            if (f32638b == null) {
                f32638b = new sb.c();
            }
            if (!f32638b.b(d.b("com/tplink/apps/feature/nat/ipmacbinding/view/IpMacBindingFragment$showBottomBarMenu$selectDeviceTypeDialog$1", "onShow$lambda$0", new Object[]{view}))) {
                f0.p(cVar, "$dialog");
                f0.p(ipMacBindingFragment, "this$0");
                cVar.dismiss();
                ipMacBindingFragment.U1();
            }
        }

        /* access modifiers changed from: private */
        public static final void e(androidx.appcompat.app.c cVar, IpMacBindingFragment ipMacBindingFragment, View view) {
            if (f32638b == null) {
                f32638b = new sb.c();
            }
            if (!f32638b.b(d.b("com/tplink/apps/feature/nat/ipmacbinding/view/IpMacBindingFragment$showBottomBarMenu$selectDeviceTypeDialog$1", "onShow$lambda$1", new Object[]{view}))) {
                f0.p(cVar, "$dialog");
                f0.p(ipMacBindingFragment, "this$0");
                cVar.dismiss();
                ipMacBindingFragment.M1();
            }
        }

        public void a(@NotNull androidx.appcompat.app.c cVar) {
            f0.p(cVar, "dialog");
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) cVar.findViewById(c.b.select_from_client_tv);
            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) cVar.findViewById(c.b.custom_tv);
            if (tPSingleLineItemView2 != null) {
                tPSingleLineItemView2.setTitleText(this.f32639a.getString(c.e.mp_wl_custom_ip_and_mac));
            }
            if (tPSingleLineItemView != null) {
                tPSingleLineItemView.setOnClickListener(new v(cVar, this.f32639a));
            }
            if (tPSingleLineItemView2 != null) {
                tPSingleLineItemView2.setOnClickListener(new w(cVar, this.f32639a));
            }
        }
    }

    /* access modifiers changed from: private */
    public final IpMacBindingViewModel H1() {
        return (IpMacBindingViewModel) this.f32633o.getValue();
    }

    /* access modifiers changed from: private */
    public final void I1(b8.a aVar) {
        ((l) N0()).f35416c.getActionSwitch().setStateLoading(aVar.l());
        ((l) N0()).f35416c.setActionChecked(aVar.i());
        MenuItem menuItem = this.f32635q;
        if (menuItem != null) {
            menuItem.setVisible(aVar.i());
        }
        if (!aVar.i()) {
            ((l) N0()).f35418e.setVisibility(8);
        } else if (aVar.k()) {
            ((l) N0()).f35418e.setVisibility(0);
        } else {
            ((l) N0()).f35418e.setVisibility(8);
            ((l) N0()).f35415b.setVisibility(0);
            List<IpMacBindingCategoryBean> h10 = aVar.h();
            if (h10 == null) {
                h10 = CollectionsKt__CollectionsKt.F();
            }
            IpMacBindingAdapter ipMacBindingAdapter = this.f32634p;
            if (ipMacBindingAdapter != null) {
                if (ipMacBindingAdapter == null) {
                    f0.S("ipMacBindingAdapter");
                    ipMacBindingAdapter = null;
                }
                ipMacBindingAdapter.y(h10);
                return;
            }
            IpMacBindingAdapter ipMacBindingAdapter2 = new IpMacBindingAdapter(h10);
            this.f32634p = ipMacBindingAdapter2;
            ipMacBindingAdapter2.x(new a(this));
            RecyclerView recyclerView = ((l) N0()).f35415b;
            IpMacBindingAdapter ipMacBindingAdapter3 = this.f32634p;
            if (ipMacBindingAdapter3 == null) {
                f0.S("ipMacBindingAdapter");
                ipMacBindingAdapter3 = null;
            }
            recyclerView.setAdapter(ipMacBindingAdapter3);
            ((l) N0()).f35415b.setItemAnimator((RecyclerView.ItemAnimator) null);
            return;
        }
        ((l) N0()).f35415b.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public final void J1(Boolean bool) {
        if (f0.g(bool, Boolean.FALSE)) {
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            String string = getString(c.k.common_failed);
            f0.o(string, "getString(com.tplink.app…n.R.string.common_failed)");
            ConstraintLayout b10 = ((l) N0()).getRoot();
            f0.o(b10, "viewBinding.root");
            companion.h(string, b10);
        }
    }

    private final void K1() {
        setHasOptionsMenu(true);
        ((l) N0()).f35419f.f22378b.setTitle(getString(c.e.mp_wl_ip_mac_binding_title));
        j1(((l) N0()).f35419f.f22378b);
        if (this.f32634p != null) {
            RecyclerView recyclerView = ((l) N0()).f35415b;
            IpMacBindingAdapter ipMacBindingAdapter = this.f32634p;
            if (ipMacBindingAdapter == null) {
                f0.S("ipMacBindingAdapter");
                ipMacBindingAdapter = null;
            }
            recyclerView.setAdapter(ipMacBindingAdapter);
        }
        ((l) N0()).f35416c.getActionSwitch().setOnUserCheckedChangeListener(new b(this));
    }

    private final void L1() {
        x2.b F0 = new x2.b(requireContext()).L(c.C0303c.mp_wl_sheet_address_add_bottom_bar);
        f0.o(F0, "MaterialAlertDialogBuild…t_address_add_bottom_bar)");
        com.tplink.design.extentions.f.o(F0, new c(this)).show();
    }

    /* access modifiers changed from: private */
    public final void M1() {
        AddCustomBindingItemSheet a10 = AddCustomBindingItemSheet.f32599y2.a();
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, AddCustomBindingItemSheet.class.getSimpleName());
    }

    /* access modifiers changed from: private */
    public final void N1(String str) {
        new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Positive).m(c.e.mp_wl_ip_mac_binding_delete_rule_notice).B(c.k.common_delete, new p(this, str)).r(c.k.common_cancel, new q()).O();
    }

    /* access modifiers changed from: private */
    public static final void O1(IpMacBindingFragment ipMacBindingFragment, String str, DialogInterface dialogInterface, int i10) {
        f0.p(ipMacBindingFragment, "this$0");
        f0.p(str, "$key");
        ipMacBindingFragment.H1().U(str);
    }

    /* access modifiers changed from: private */
    public static final void P1(DialogInterface dialogInterface, int i10) {
    }

    private final void Q1() {
        new x2.b(requireContext()).n(getString(c.e.mp_wl_reached_clients_max_count, Integer.valueOf(H1().G()))).B(c.k.common_ok, new r()).O();
    }

    /* access modifiers changed from: private */
    public static final void R1(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public final void S1(View view, IpMacBindingItem ipMacBindingItem) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem(c.k.common_delete, 0));
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        TPListPopupWindow tPListPopupWindow = new TPListPopupWindow(requireContext, view);
        Context requireContext2 = requireContext();
        f0.o(requireContext2, "requireContext()");
        tPListPopupWindow.k(new TPSimplePopupAdapter(requireContext2, arrayList)).o(new s(ipMacBindingItem, this)).l(d0.f9815c).s();
    }

    /* access modifiers changed from: private */
    public static final void T1(IpMacBindingItem ipMacBindingItem, IpMacBindingFragment ipMacBindingFragment, AdapterView adapterView, View view, int i10, long j10) {
        String ipAddress;
        f0.p(ipMacBindingFragment, "this$0");
        if (i10 == 0 && ipMacBindingItem != null && (ipAddress = ipMacBindingItem.getIpAddress()) != null) {
            ipMacBindingFragment.N1(ipAddress);
        }
    }

    /* access modifiers changed from: private */
    public final void U1() {
        AddClientBindingItemsSheet a10 = AddClientBindingItemsSheet.f32592w3.a();
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, AddClientBindingItemsSheet.class.getSimpleName());
    }

    private final void V1() {
        H1().E().j(getViewLifecycleOwner(), new t(new IpMacBindingFragment$subscribeToViewModel$1(this)));
        H1().H().j(getViewLifecycleOwner(), new u(new IpMacBindingFragment$subscribeToViewModel$2(this)));
    }

    /* access modifiers changed from: private */
    public static final void W1(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void X1(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: G1 */
    public l q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        l c10 = l.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        K1();
        V1();
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(c.i.mp_menu_add, menu);
        MenuItem findItem = menu.findItem(c.g.common_add);
        this.f32635q = findItem;
        if (findItem != null) {
            findItem.setVisible(H1().D().i());
        }
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != c.g.common_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (H1().T()) {
            Q1();
            return true;
        }
        L1();
        return true;
    }
}

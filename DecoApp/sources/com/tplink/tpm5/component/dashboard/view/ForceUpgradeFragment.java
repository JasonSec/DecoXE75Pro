package com.tplink.tpm5.component.dashboard.view;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import androidx.annotation.NonNull;
import androidx.core.view.d0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.f0;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.b;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.dashboard.viewmodel.d1;
import com.tplink.tpm5.component.dashboard.viewmodel.q;
import com.tplink.tpm5.component.more.firmware.view.FirmwareFragment;
import com.tplink.tpm5.component.more.firmware.viewmodel.e0;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import gk.a9;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ForceUpgradeFragment extends BaseFragment<a9> {

    /* renamed from: l  reason: collision with root package name */
    private d1 f60724l = null;

    /* renamed from: m  reason: collision with root package name */
    private q f60725m = null;

    /* renamed from: n  reason: collision with root package name */
    private e0 f60726n = null;

    /* access modifiers changed from: private */
    public void A1(Boolean bool) {
        TPMaterialToolBar tPMaterialToolBar;
        String str;
        if (Boolean.TRUE.equals(bool)) {
            ((a9) this.f21616j).f80471c.f81576g.setNavigationIcon((int) R.drawable.layer_svg_nav_drawer_message_new);
            tPMaterialToolBar = ((a9) this.f21616j).f80471c.f81576g;
            str = g.s(getString(R.string.sidebar_app_settings), getString(R.string.dashboard_network_unread));
        } else {
            ((a9) this.f21616j).f80471c.f81576g.setNavigationIcon((int) R.drawable.mp_svg_nav_drawer);
            tPMaterialToolBar = ((a9) this.f21616j).f80471c.f81576g;
            str = getString(R.string.sidebar_app_settings);
        }
        tPMaterialToolBar.setNavigationContentDescription((CharSequence) str);
    }

    private void B1(GenericNetwork genericNetwork) {
        this.f60724l.a2(this, ((a9) this.f21616j).f80471c, genericNetwork);
        ((a9) this.f21616j).f80471c.f81572c.setTitleEnabled(false);
    }

    private void C1() {
        this.f60724l.r0().j(getViewLifecycleOwner(), new o0(this));
        this.f60724l.B0().j(getViewLifecycleOwner(), new p0(this));
        this.f60726n.V().j(getViewLifecycleOwner(), new q0(this));
    }

    private void u1() {
        TypedValue typedValue = new TypedValue();
        requireActivity().getTheme().resolveAttribute(16843499, typedValue, true);
        int complexToDimensionPixelSize = TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
        ViewGroup.LayoutParams layoutParams = ((a9) this.f21616j).f80471c.f81571b.getLayoutParams();
        layoutParams.height = complexToDimensionPixelSize;
        ((a9) this.f21616j).f80471c.f81571b.setLayoutParams(layoutParams);
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0 u10 = childFragmentManager.u();
        Class<FirmwareFragment> cls = FirmwareFragment.class;
        Fragment a10 = childFragmentManager.G0().a(requireActivity().getClassLoader(), cls.getName());
        u10.D(R.id.firmware_content, a10, cls.getName());
        u10.r();
        ((FirmwareFragment) a10).z2(new m0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v1(boolean z10) {
        this.f60724l.j2(true, false);
        this.f60725m.B();
        this.f60724l.d2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w1(AdapterView adapterView, View view, int i10, long j10) {
        if (isAdded()) {
            d.h(requireActivity());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x1(GenericNetwork genericNetwork) {
        if (genericNetwork != null) {
            B1(genericNetwork);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            ((a9) this.f21616j).f80471c.f81576g.getMenu().setGroupVisible(0, false);
            ((a9) this.f21616j).f80471c.f81576g.setNavigationIcon((Drawable) null);
            return;
        }
        ((a9) this.f21616j).f80471c.f81576g.getMenu().setGroupVisible(0, true);
        A1(this.f60724l.B0().f());
    }

    private void z1() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.network_menu_create_network, (int) R.drawable.svg_create_network));
        new TPListPopupWindow(requireContext(), ((a9) this.f21616j).f80471c.f81576g.findViewById(R.id.common_add)).k(new TPSimplePopupAdapter(requireContext(), arrayList)).l(d0.f9815c).o(new n0(this)).m(-getResources().getDimensionPixelSize(R.dimen.tpds_card_view_margin_horizontal)).f().a();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        j1(((a9) this.f21616j).f80471c.f81576g);
        ((a9) this.f21616j).f80471c.f81576g.setNavigationContentDescription((CharSequence) getString(R.string.sidebar_app_settings));
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f60724l = (d1) new w0((a1) requireActivity(), (w0.b) new b(requireActivity())).a(d1.class);
        this.f60725m = (q) new w0((a1) requireParentFragment(), (w0.b) new i(requireParentFragment())).a(q.class);
        this.f60726n = (e0) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(e0.class);
        u1();
        C1();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        menu.clear();
        menuInflater.inflate(R.menu.mp_menu_add, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    public void onDestroyView() {
        super.onDestroyView();
        d1 d1Var = this.f60724l;
        if (d1Var != null) {
            d1Var.V(this);
        }
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        z1();
        return true;
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: t1 */
    public a9 q0(@NotNull LayoutInflater layoutInflater, @androidx.annotation.Nullable ViewGroup viewGroup, @androidx.annotation.Nullable Bundle bundle) {
        return a9.d(layoutInflater, viewGroup, false);
    }
}

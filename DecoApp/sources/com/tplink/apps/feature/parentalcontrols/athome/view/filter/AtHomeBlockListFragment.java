package com.tplink.apps.feature.parentalcontrols.athome.view.filter;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.k3;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlFeatureMovementGuideFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.dialog.b;
import dagger.hilt.android.AndroidEntryPoint;
import g8.m;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import pb.b;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class AtHomeBlockListFragment extends j0<m, AtHomeProfileDetailViewModel> {

    /* renamed from: t  reason: collision with root package name */
    private m f36619t;

    /* renamed from: u  reason: collision with root package name */
    protected k3 f36620u;

    /* renamed from: v  reason: collision with root package name */
    protected List<String> f36621v = new ArrayList();

    /* renamed from: w  reason: collision with root package name */
    protected List<String> f36622w = new ArrayList();

    /* renamed from: x  reason: collision with root package name */
    private String f36623x = "";

    /* renamed from: y  reason: collision with root package name */
    private c f36624y;

    /* access modifiers changed from: private */
    public void U1(boolean z10) {
        if (z10) {
            ParentControlFeatureMovementGuideFragment.f36217v2.a(this.f36478j, true).show(getChildFragmentManager(), ParentControlFeatureMovementGuideFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(View view) {
        if (this.f36624y == null) {
            this.f36624y = new c();
        }
        if (!this.f36624y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/filter/AtHomeBlockListFragment", "lambda$initEditView$1", new Object[]{view}))) {
            d2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(Boolean bool) {
        c2(false);
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            r1();
            return;
        }
        com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(c.k.common_failed_to_save_changes, getString(c.h.family_care_blocked_websites)), ((m) this.f28066b).getRoot());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(String str) {
        this.f36623x = str;
        S1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(String str, DialogInterface dialogInterface, int i10) {
        this.f36622w.remove(str);
        if (this.f36620u.h().contains(str)) {
            b.k(requireContext(), (Integer) null, getString(c.h.parent_control_block_website_already_exist, str));
        } else {
            this.f36620u.g(str);
        }
        p1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(String str, DialogInterface dialogInterface, int i10) {
        this.f36621v.remove(str);
        this.f36620u.o(this.f36621v);
        p1();
    }

    private boolean a2(String str) {
        return !str.contains(AppInfo.f17638o) && Pattern.compile("^\\S+$").matcher(str).matches();
    }

    public static AtHomeBlockListFragment b2(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        AtHomeBlockListFragment atHomeBlockListFragment = new AtHomeBlockListFragment();
        atHomeBlockListFragment.setArguments(bundle);
        return atHomeBlockListFragment;
    }

    private void e2(String str) {
        new x2.b(requireContext()).m(c.h.family_care_add_block_website_tip).B(c.k.common_move, new l(this, str)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    public void A1() {
        boolean z10;
        a aVar = new a(this.f36478j);
        if (com.tplink.apps.feature.parentalcontrols.athome.utils.d.p(this.f36479k.x0(), this.f36620u.h())) {
            aVar.c1(this.f36620u.h());
            z10 = true;
        } else {
            z10 = false;
        }
        if (com.tplink.apps.feature.parentalcontrols.athome.utils.d.p(this.f36479k.z0(), this.f36622w)) {
            aVar.e1(this.f36622w);
            z10 = true;
        }
        if (z10) {
            c2(true);
            ((AtHomeProfileDetailViewModel) this.f36480l).n(aVar);
            return;
        }
        r1();
    }

    /* access modifiers changed from: protected */
    public void B1() {
        this.f36619t.f47408e.setVisibility(0);
        this.f36619t.f47405b.setOnClickListener(new k(this));
    }

    /* access modifiers changed from: protected */
    public void C1() {
        this.f36619t.f47411h.setText(c.h.mp_hs_parent_control_block_website_description);
        this.f36619t.f47406c.setVisibility(8);
        k3 k3Var = new k3();
        this.f36620u = k3Var;
        k3Var.o(this.f36621v);
        this.f36620u.n(new j(this));
        this.f36619t.f47412i.setAdapter(this.f36620u);
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((AtHomeProfileDetailViewModel) this.f36480l).T1();
        ((AtHomeProfileDetailViewModel) this.f36480l).a0().j(getViewLifecycleOwner(), new m(this));
        ((AtHomeProfileDetailViewModel) this.f36480l).v2().j(getViewLifecycleOwner(), new n(this));
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        MenuItem menuItem = this.f36481m;
        if (menuItem == null || menuItem.getActionView() == null) {
            return com.tplink.apps.feature.parentalcontrols.athome.utils.d.p(this.f36479k.x0(), this.f36620u.h()) || com.tplink.apps.feature.parentalcontrols.athome.utils.d.p(this.f36479k.z0(), this.f36622w);
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void S1() {
        if (this.f36620u.h().size() >= ((AtHomeProfileDetailViewModel) this.f36480l).i()) {
            b.k(requireContext(), (Integer) null, getString(c.h.family_care_website_msg_over, Integer.valueOf(((AtHomeProfileDetailViewModel) this.f36480l).i())));
            return;
        }
        if (!a2(this.f36623x)) {
            b.k(requireContext(), Integer.valueOf(c.k.common_invalid_format), (CharSequence) null);
        } else if (this.f36622w.contains(this.f36623x)) {
            e2(this.f36623x);
        } else if (this.f36620u.h().contains(this.f36623x)) {
            b.k(requireContext(), (Integer) null, getString(c.h.parent_control_block_website_already_exist, this.f36623x));
        } else {
            this.f36620u.g(this.f36623x);
        }
        p1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: T1 */
    public m q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        m d10 = m.d(layoutInflater, viewGroup, false);
        this.f36619t = d10;
        d10.f47409f.f22378b.setTitle(c.h.family_care_blocked_websites);
        setHasOptionsMenu(true);
        return this.f36619t;
    }

    /* access modifiers changed from: protected */
    public void c2(boolean z10) {
        MenuItem menuItem = this.f36481m;
        if (menuItem != null) {
            if (z10) {
                menuItem.setActionView(b.k.tpds_menu_action_view_toolbar_loading);
            } else {
                menuItem.setActionView((View) null);
            }
        }
        this.f36620u.m(z10);
        ((m) this.f28066b).f47405b.setClickable(!z10);
        ((m) this.f28066b).f47407d.setClickable(!z10);
    }

    /* access modifiers changed from: protected */
    public void d2() {
        CommonAddWebsiteFragment F3 = CommonAddWebsiteFragment.F3((ArrayList) this.f36620u.h(), ((AtHomeProfileDetailViewModel) this.f36480l).i());
        F3.G3(new h(this));
        F3.show(getChildFragmentManager(), CommonAddWebsiteFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void f2(View view) {
        if (this.f36624y == null) {
            this.f36624y = new sb.c();
        }
        if (!this.f36624y.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/filter/AtHomeBlockListFragment", "showRemoveDlg", new Object[]{view}))) {
            String str = (String) view.getTag();
            new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).n(str).B(c.k.common_remove, new i(this, str)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
        }
    }

    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @CallSuper
    @MainThread
    public /* bridge */ /* synthetic */ void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @CallSuper
    public /* bridge */ /* synthetic */ void onAttach(Context context) {
        super.onAttach(context);
    }

    public /* bridge */ /* synthetic */ LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return super.onGetLayoutInflater(bundle);
    }

    /* access modifiers changed from: protected */
    public void p1() {
        MenuItem menuItem = this.f36481m;
        if (menuItem != null) {
            menuItem.setEnabled(com.tplink.apps.feature.parentalcontrols.athome.utils.d.p(this.f36479k.x0(), this.f36620u.h()) || com.tplink.apps.feature.parentalcontrols.athome.utils.d.p(this.f36479k.z0(), this.f36622w));
        }
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        this.f36621v.clear();
        if (this.f36479k.x0() != null) {
            this.f36621v.addAll(this.f36479k.x0());
        }
        this.f36622w.clear();
        if (this.f36479k.z0() != null) {
            this.f36622w.addAll(this.f36479k.z0());
        }
    }

    /* access modifiers changed from: protected */
    public int t1() {
        return c.i.mp_menu_save;
    }

    /* access modifiers changed from: protected */
    public int u1() {
        return c.g.common_save;
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> v1() {
        return AtHomeProfileDetailViewModel.class;
    }
}

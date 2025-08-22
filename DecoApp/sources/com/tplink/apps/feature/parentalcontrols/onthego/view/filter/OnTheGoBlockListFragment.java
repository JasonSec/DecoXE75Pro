package com.tplink.apps.feature.parentalcontrols.onthego.view.filter;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.libtputility.platform.a;
import dagger.hilt.android.AndroidEntryPoint;
import g8.m;
import java.util.ArrayList;
import pb.b;
import x2.b;

@AndroidEntryPoint
public class OnTheGoBlockListFragment extends a {
    private ProfileSummaryBean C;

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(String str) {
        if (k2(str)) {
            p2(str);
            return;
        }
        this.f36620u.g(str);
        p1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(String str, DialogInterface dialogInterface, int i10) {
        o2(str);
    }

    private boolean k2(String str) {
        return this.f36479k.z0() != null && this.f36479k.z0().contains(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(String str, DialogInterface dialogInterface, int i10) {
        this.f36622w.remove(str);
        this.f36620u.g(str);
        p1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m2(String str, DialogInterface dialogInterface, int i10) {
        a.p(getContext(), String.format("https://www.google.com/search?q=%s&ie=utf-8&oe=utf-8", new Object[]{str}));
    }

    public static OnTheGoBlockListFragment n2(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(OnTheGoProfileCreateFragment.M3, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        OnTheGoBlockListFragment onTheGoBlockListFragment = new OnTheGoBlockListFragment();
        onTheGoBlockListFragment.setArguments(bundle);
        return onTheGoBlockListFragment;
    }

    private void o2(String str) {
        this.f36621v.remove(str);
        this.f36620u.o(this.f36621v);
        p1();
    }

    private void p2(String str) {
        new b(requireContext()).J(c.f.kid_shield_blocked_website_conflict_title).m(c.f.kid_shield_blocked_website_conflict_message).B(c.f.kid_shield_add_anyway, new d(this, str)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    public void A1() {
        com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a(this.f36478j);
        if (d.p(this.f36479k.x0(), this.f36620u.h())) {
            aVar.c1(this.f36620u.h());
            aVar.e1(this.f36622w);
        }
        com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
        ((AtHomeProfileDetailViewModel) this.f36480l).n(aVar);
    }

    /* access modifiers changed from: protected */
    public void C1() {
        super.C1();
        ProfileSummaryBean profileSummaryBean = this.C;
        if (profileSummaryBean == null || !profileSummaryBean.isShowAdvanced()) {
            ((m) this.f28066b).f47406c.setVisibility(8);
        } else {
            ((m) this.f28066b).f47406c.setVisibility(0);
            ((OnTheGoProfileDetailViewModel) this.f36480l).a5(getChildFragmentManager(), this.C.getAdvancedStatus());
        }
        ((m) this.f28066b).f47411h.setText(c.h.parent_control_website_block_description);
        ((m) this.f28066b).f47405b.setTitleText(c.h.security_whitelist_add_title);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return KidShieldAnalysis.CATEGORY_KSP_BLOCK_WEBSITES;
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        ProfileSummaryBean profileSummaryBean = this.C;
        if (profileSummaryBean == null || !profileSummaryBean.isShowAdvanced()) {
            return super.Q0();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void d2() {
        ProfileSummaryBean profileSummaryBean = this.C;
        if (profileSummaryBean == null || !profileSummaryBean.isShowAdvanced()) {
            OnTheGoWebsiteFragment H3 = OnTheGoWebsiteFragment.H3((ArrayList) this.f36620u.h(), ((AtHomeProfileDetailViewModel) this.f36480l).i(), true);
            H3.G3(new g(this));
            H3.show(getChildFragmentManager(), OnTheGoWebsiteFragment.class.getName());
            return;
        }
        n0.g(requireActivity());
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        String L0 = L0();
        if (L0 != null) {
            X0(L0, KidShieldAnalysis.ACTION_KSP_EXIT);
        }
    }

    /* access modifiers changed from: protected */
    public void f2(View view) {
        String str = (String) view.getTag();
        new b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).n(str).B(c.k.common_remove, new e(this, str)).r(c.h.m6_monthly_report_search_title, new f(this, str)).O();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        String L0 = L0();
        if (L0 != null) {
            X0(L0, KidShieldAnalysis.ACTION_KSP_ENTRY);
        }
    }

    /* access modifiers changed from: protected */
    public void p1() {
        MenuItem menuItem;
        ProfileSummaryBean profileSummaryBean = this.C;
        if (profileSummaryBean == null || !profileSummaryBean.isShowAdvanced() || (menuItem = this.f36481m) == null) {
            super.p1();
        } else {
            menuItem.setEnabled(false);
        }
    }

    /* access modifiers changed from: protected */
    public void s1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f36478j = arguments.getString(OnTheGoProfileCreateFragment.M3);
            String string = arguments.getString(OnTheGoBaseFragment.f37725o);
            this.f36479k = ((AtHomeProfileDetailViewModel) this.f36480l).c0(this.f36478j);
            ((OnTheGoProfileDetailViewModel) this.f36480l).e5(string);
            this.C = ((OnTheGoProfileDetailViewModel) this.f36480l).P4(this.f36478j);
        }
        if (this.f36479k != null) {
            this.f36621v.clear();
            if (this.f36479k.x0() != null) {
                this.f36621v.addAll(this.f36479k.x0());
            }
            this.f36622w.clear();
            if (this.f36479k.z0() != null) {
                this.f36622w.addAll(this.f36479k.z0());
                return;
            }
            return;
        }
        r1();
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> v1() {
        return OnTheGoProfileDetailViewModel.class;
    }
}

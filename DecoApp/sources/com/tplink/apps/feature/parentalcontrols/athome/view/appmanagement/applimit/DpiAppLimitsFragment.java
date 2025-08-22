package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.athome.model.e;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.i;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.dialog.b;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import dagger.hilt.android.AndroidEntryPoint;
import g8.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import pb.b;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class DpiAppLimitsFragment extends d1<o, AtHomeProfileDetailViewModel> {

    /* renamed from: x  reason: collision with root package name */
    protected static final String f36376x = "ProfileDpiAppLimitRule";

    /* renamed from: t  reason: collision with root package name */
    protected o f36377t;

    /* renamed from: u  reason: collision with root package name */
    protected i f36378u;

    /* renamed from: v  reason: collision with root package name */
    protected e f36379v;

    /* renamed from: w  reason: collision with root package name */
    private c f36380w;

    /* access modifiers changed from: private */
    public /* synthetic */ void b2(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        e eVar = new e(this.f36479k.R());
        this.f36379v = eVar;
        this.f36378u.p(eVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2(View view) {
        if (this.f36380w == null) {
            this.f36380w = new c();
        }
        if (!this.f36380w.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiAppLimitsFragment", "lambda$initAppLimitView$5", new Object[]{view}))) {
            x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_APP_TIME_LIMITS);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (!((AtHomeProfileDetailViewModel) this.f36480l).m()) {
            this.f36377t.f47464h.F(false);
            this.f36377t.f47464h.getActionSwitch().setChecked(!z10);
            x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_APP_TIME_LIMITS);
            return;
        }
        this.f36379v.h(Boolean.valueOf(z10));
        this.f36377t.f47464h.getActionSwitch().setStateLoading(true);
        if (!z10) {
            new e().h(Boolean.FALSE);
            ((AtHomeProfileDetailViewModel) this.f36480l).E3(this.f36478j, (List<ProfileDpiAppLimitRule>) null, false);
            return;
        }
        ((AtHomeProfileDetailViewModel) this.f36480l).E3(this.f36478j, (List<ProfileDpiAppLimitRule>) null, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(View view) {
        if (this.f36380w == null) {
            this.f36380w = new c();
        }
        if (!this.f36380w.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiAppLimitsFragment", "lambda$initView$0", new Object[]{view}))) {
            Y1((ProfileDpiAppLimitRule) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean f2(View view) {
        p2(view, (ProfileDpiAppLimitRule) view.getTag());
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2(View view) {
        if (this.f36380w == null) {
            this.f36380w = new c();
        }
        if (!this.f36380w.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiAppLimitsFragment", "lambda$initView$2", new Object[]{view}))) {
            Z1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h2(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            b.d();
            com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(c.k.common_failed_to_save_changes, getString(c.h.parent_control_app_limits)), ((o) this.f28066b).getRoot());
        } else {
            b.t(requireContext(), Integer.valueOf(c.k.common_succeeded));
        }
        n2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i2(List list) {
        a aVar;
        if (list != null && (aVar = this.f36479k) != null && aVar.R() != null) {
            a c02 = ((AtHomeProfileDetailViewModel) this.f36480l).c0(this.f36478j);
            this.f36479k = c02;
            e eVar = new e(c02.R());
            this.f36379v = eVar;
            this.f36377t.f47465i.setVisibility((eVar.f() == null || this.f36379v.f().isEmpty()) ? 8 : 0);
            this.f36377t.f47464h.setActionChecked(this.f36379v.g());
            n2();
            this.f36378u.p(this.f36379v);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2(ProfileDpiAppLimitRule profileDpiAppLimitRule, DialogInterface dialogInterface, int i10) {
        if (((AtHomeProfileDetailViewModel) this.f36480l).m()) {
            m2(profileDpiAppLimitRule);
            b.l(requireContext());
            return;
        }
        x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_APP_TIME_LIMITS);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(ProfileDpiAppLimitRule profileDpiAppLimitRule, AdapterView adapterView, View view, int i10, long j10) {
        o2(profileDpiAppLimitRule);
    }

    public static DpiAppLimitsFragment l2(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        DpiAppLimitsFragment dpiAppLimitsFragment = new DpiAppLimitsFragment();
        dpiAppLimitsFragment.setArguments(bundle);
        return dpiAppLimitsFragment;
    }

    private void n2() {
        int i10 = 0;
        if (this.f36377t.f47464h.getActionSwitch().r()) {
            this.f36377t.f47464h.getActionSwitch().setStateLoading(false);
            this.f36379v.h(Boolean.valueOf(this.f36479k.R() != null && this.f36479k.R().g()));
            this.f36377t.f47464h.getActionSwitch().setChecked(this.f36379v.g());
        }
        this.f36377t.f47458b.setVisibility((this.f36379v.g() || this.f36379v.f() == null || this.f36379v.f().isEmpty()) ? 0 : 8);
        MaterialCardView materialCardView = this.f36377t.f47462f;
        if (!this.f36379v.g()) {
            i10 = 8;
        }
        materialCardView.setVisibility(i10);
    }

    private void o2(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).m(c.h.kid_shield_delete_limit).B(c.k.common_delete, new b(this, profileDpiAppLimitRule)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void p2(View view, ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem(c.k.common_delete, 0));
        new TPListPopupWindow(requireContext(), view).k(new TPSimplePopupAdapter(requireContext(), arrayList)).o(new h(this, profileDpiAppLimitRule)).l(d0.f9815c).s();
    }

    /* access modifiers changed from: protected */
    public void C1() {
        a2();
        this.f36377t.f47463g.setAdapter(this.f36378u);
        this.f36378u.m(new e(this));
        this.f36378u.n(new f(this));
        this.f36377t.f47464h.setActionChecked(this.f36379v.g());
        this.f36377t.f47459c.setOnClickListener(new g(this));
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((AtHomeProfileDetailViewModel) this.f36480l).a0().j(this, new a(this));
        ((AtHomeProfileDetailViewModel) this.f36480l).p2().j(this, new c(this));
        ((AtHomeProfileDetailViewModel) this.f36480l).d0().j(this, new d(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: W1 */
    public o q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        o d10 = o.d(layoutInflater, viewGroup, false);
        this.f36377t = d10;
        d10.f47466j.f22378b.setTitle(c.h.parent_control_app_limits);
        this.f36377t.f47466j.f22378b.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
        setHasOptionsMenu(true);
        j1(this.f36377t.f47466j.f22378b);
        return this.f36377t;
    }

    /* access modifiers changed from: protected */
    public void X1(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        Intent intent = new Intent(requireContext(), DpiEditLimitsActivity.class);
        intent.putExtra(AtHomeBaseActivity.S, this.f36478j);
        intent.putExtra(f36376x, profileDpiAppLimitRule);
        startActivity(intent);
    }

    /* access modifiers changed from: protected */
    public void Y1(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        X1(profileDpiAppLimitRule);
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        e eVar = this.f36379v;
        if (eVar == null || eVar.f() == null || ((AtHomeProfileDetailViewModel) this.f36480l).Y() > this.f36379v.f().size()) {
            DpiLimitsSelectCategoryFragment j42 = DpiLimitsSelectCategoryFragment.j4(this.f36478j);
            j42.k4(new k(this));
            j42.show(getParentFragmentManager(), DpiLimitsSelectCategoryFragment.class.getName());
            return;
        }
        new x2.b(requireContext()).n(getString(c.h.parent_control_dpi_app_limit_reach_max, Integer.valueOf(((AtHomeProfileDetailViewModel) this.f36480l).Y()))).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    public void a2() {
        int i10 = 8;
        this.f36377t.f47467k.setVisibility(((AtHomeProfileDetailViewModel) this.f36480l).m() ? 8 : 0);
        this.f36377t.f47467k.setText(H0(((AtHomeProfileDetailViewModel) this.f36480l).m0()));
        MaterialCardView materialCardView = this.f36377t.f47465i;
        if (this.f36379v.f() != null && !this.f36379v.f().isEmpty()) {
            i10 = 0;
        }
        materialCardView.setVisibility(i10);
        this.f36377t.f47461e.setText(getString(c.h.parent_control_dpi_app_limits_tip, this.f36479k.getName()));
        this.f36378u = new i(this.f36379v);
        q2(((AtHomeProfileDetailViewModel) this.f36480l).r2());
        this.f36377t.f47467k.setOnClickListener(new i(this));
        this.f36377t.f47464h.setActionCheckedChangeListener(new j(this));
        n2();
    }

    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    /* access modifiers changed from: protected */
    public void m2(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        ((AtHomeProfileDetailViewModel) this.f36480l).L3(this.f36478j, Collections.singletonList(profileDpiAppLimitRule.getIdInt()));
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
    public void q2(Map<String, CategoryAndAppBean> map) {
        HashMap hashMap = new HashMap();
        ArrayList<ProfileAppMetadata> arrayList = new ArrayList<>();
        Iterator it2 = new ArrayList(map.values()).iterator();
        while (it2.hasNext()) {
            arrayList.addAll(((CategoryAndAppBean) it2.next()).getAppList());
        }
        for (ProfileAppMetadata profileAppMetadata : arrayList) {
            hashMap.put(profileAppMetadata.getAppId(), profileAppMetadata);
        }
        this.f36378u.q(hashMap);
    }

    /* access modifiers changed from: protected */
    public void s1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(AtHomeBaseActivity.S);
            this.f36478j = string;
            this.f36479k = ((AtHomeProfileDetailViewModel) this.f36480l).c0(string);
        }
        if (this.f36479k.R() == null) {
            e eVar = new e();
            this.f36379v = eVar;
            eVar.h(Boolean.FALSE);
            this.f36379v.i(new ArrayList());
            return;
        }
        this.f36379v = new e(this.f36479k.R());
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> v1() {
        return AtHomeProfileDetailViewModel.class;
    }
}

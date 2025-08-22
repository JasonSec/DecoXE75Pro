package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.alwaysallowed;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.g;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.dialog.b;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import g8.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import pb.b;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class DpiAlwaysAllowedFragment extends m0<n, AtHomeProfileDetailViewModel> {

    /* renamed from: t  reason: collision with root package name */
    protected g f36264t;

    /* renamed from: u  reason: collision with root package name */
    protected ProfileDpiAppAllow f36265u;

    /* renamed from: v  reason: collision with root package name */
    protected ProfileDpiAppAllow f36266v;

    /* renamed from: w  reason: collision with root package name */
    private c f36267w;

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(ProfileDpiAppAllow profileDpiAppAllow) {
        this.f36266v = new ProfileDpiAppAllow(new ArrayList(), new ArrayList());
        if (!(profileDpiAppAllow.getCategoryList() == null || this.f36266v.getCategoryList() == null)) {
            this.f36266v.getCategoryList().addAll(profileDpiAppAllow.getCategoryList());
        }
        if (!(profileDpiAppAllow.getAppList() == null || this.f36266v.getAppList() == null)) {
            this.f36266v.getAppList().addAll(profileDpiAppAllow.getAppList());
        }
        this.f36265u.setCategoryList(profileDpiAppAllow.getCategoryList());
        this.f36265u.setAppList(profileDpiAppAllow.getAppList());
        this.f36264t.n(((AtHomeProfileDetailViewModel) this.f36480l).W1(this.f36265u), this.f36265u);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b2(ProfileDpiAppAllow profileDpiAppAllow) {
        this.f36266v = new ProfileDpiAppAllow(new ArrayList(), new ArrayList());
        if (!(profileDpiAppAllow.getCategoryList() == null || this.f36266v.getCategoryList() == null)) {
            this.f36266v.getCategoryList().addAll(profileDpiAppAllow.getCategoryList());
        }
        if (!(profileDpiAppAllow.getAppList() == null || this.f36266v.getAppList() == null)) {
            this.f36266v.getAppList().addAll(profileDpiAppAllow.getAppList());
        }
        this.f36265u.setCategoryList(profileDpiAppAllow.getCategoryList());
        this.f36265u.setAppList(profileDpiAppAllow.getAppList());
        this.f36264t.n(((AtHomeProfileDetailViewModel) this.f36480l).W1(this.f36265u), this.f36265u);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c2(View view) {
        if (this.f36267w == null) {
            this.f36267w = new c();
        }
        if (!this.f36267w.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/alwaysallowed/DpiAlwaysAllowedFragment", "lambda$initView$0", new Object[]{view})) && q1()) {
            X1((CategoryAndAppBean) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean d2(View view) {
        o2(view, (CategoryAndAppBean) view.getTag());
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(View view) {
        if (this.f36267w == null) {
            this.f36267w = new c();
        }
        if (!this.f36267w.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/alwaysallowed/DpiAlwaysAllowedFragment", "lambda$initView$2", new Object[]{view})) && q1()) {
            Y1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f2(View view) {
        if (this.f36267w == null) {
            this.f36267w = new c();
        }
        if (!this.f36267w.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/alwaysallowed/DpiAlwaysAllowedFragment", "lambda$initView$3", new Object[]{view}))) {
            x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_ALWAYS_ALLOWED);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2(Map map) {
        this.f36264t.n(((AtHomeProfileDetailViewModel) this.f36480l).W1(this.f36265u), this.f36265u);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h2(Boolean bool) {
        if (bool != null) {
            b.d();
            if (!bool.booleanValue()) {
                TPSnackBar.u(getString(c.k.common_failed_to_save_changes, getString(c.h.kid_shield_always_allowed_title)), ((n) this.f28066b).getRoot());
                m2();
                return;
            }
            this.f36264t.n(((AtHomeProfileDetailViewModel) this.f36480l).W1(this.f36265u), this.f36265u);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i2(CategoryAndAppBean categoryAndAppBean, DialogInterface dialogInterface, int i10) {
        l2(categoryAndAppBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2(CategoryAndAppBean categoryAndAppBean, AdapterView adapterView, View view, int i10, long j10) {
        n2(categoryAndAppBean);
    }

    public static DpiAlwaysAllowedFragment k2(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        DpiAlwaysAllowedFragment dpiAlwaysAllowedFragment = new DpiAlwaysAllowedFragment();
        dpiAlwaysAllowedFragment.setArguments(bundle);
        return dpiAlwaysAllowedFragment;
    }

    private void m2() {
        this.f36265u.setCategoryList(this.f36266v.getCategoryList());
        this.f36265u.setAppList(this.f36266v.getAppList());
        this.f36264t.n(((AtHomeProfileDetailViewModel) this.f36480l).W1(this.f36265u), this.f36265u);
    }

    private void o2(View view, CategoryAndAppBean categoryAndAppBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem(c.k.common_delete, 0));
        new TPListPopupWindow(requireContext(), view).k(new TPSimplePopupAdapter(requireContext(), arrayList)).o(new e0(this, categoryAndAppBean)).l(d0.f9815c).s();
    }

    /* access modifiers changed from: protected */
    public void C1() {
        Z1();
        ((n) this.f28066b).f47428f.setAdapter(this.f36264t);
        this.f36264t.l(new f0(this));
        this.f36264t.m(new g0(this));
        ((n) this.f28066b).f47429g.setOnClickListener(new h0(this));
        ((n) this.f28066b).f47431i.setText(H0(((AtHomeProfileDetailViewModel) this.f36480l).m0()));
        ((n) this.f28066b).f47431i.setOnClickListener(new i0(this));
        ((n) this.f28066b).f47431i.setVisibility(((AtHomeProfileDetailViewModel) this.f36480l).m() ? 8 : 0);
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((AtHomeProfileDetailViewModel) this.f36480l).p2().j(this, new a0(this));
        ((AtHomeProfileDetailViewModel) this.f36480l).a0().j(this, new b0(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: W1 */
    public n q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        n d10 = n.d(layoutInflater, viewGroup, false);
        d10.f47430h.f22378b.setTitle(c.h.kid_shield_always_allowed_title);
        d10.f47430h.f22378b.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
        setHasOptionsMenu(true);
        j1(d10.f47430h.f22378b);
        return d10;
    }

    /* access modifiers changed from: protected */
    public void X1(CategoryAndAppBean categoryAndAppBean) {
        DpiAllowSelectAppFragment w42 = DpiAllowSelectAppFragment.w4(((AtHomeProfileDetailViewModel) this.f36480l).s2(categoryAndAppBean.getCategoryId()), this.f36265u, this.f36478j);
        w42.show(getChildFragmentManager(), AtHomeBaseFragment.f36477n);
        w42.x4(new d0(this));
    }

    /* access modifiers changed from: protected */
    public void Y1() {
        DpiAllowSelectCategoryFragment l42 = DpiAllowSelectCategoryFragment.l4(this.f36265u, this.f36478j);
        l42.show(getChildFragmentManager(), AtHomeBaseFragment.f36477n);
        l42.m4(new z(this));
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        g gVar = new g(this.f36265u);
        this.f36264t = gVar;
        gVar.n(((AtHomeProfileDetailViewModel) this.f36480l).W1(this.f36265u), this.f36265u);
    }

    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    /* access modifiers changed from: protected */
    public void l2(CategoryAndAppBean categoryAndAppBean) {
        String categoryId = categoryAndAppBean.getCategoryId();
        ProfileDpiAppAllow profileDpiAppAllow = this.f36265u;
        if (profileDpiAppAllow != null) {
            if (profileDpiAppAllow.getCategoryList() == null) {
                this.f36265u.setCategoryList(new ArrayList());
            }
            if (this.f36265u.getAppList() == null) {
                this.f36265u.setAppList(new ArrayList());
            }
            this.f36266v = new ProfileDpiAppAllow(new ArrayList(this.f36265u.getCategoryList()), new ArrayList(this.f36265u.getAppList()));
            if (this.f36265u.getCategoryList().contains(categoryId)) {
                this.f36265u.getCategoryList().remove(categoryId);
            } else {
                CategoryAndAppBean s22 = ((AtHomeProfileDetailViewModel) this.f36480l).s2(categoryId);
                if (s22 != null) {
                    this.f36265u.getAppList().removeAll(s22.getAppIdList());
                }
            }
            Collections.sort(this.f36265u.getCategoryList());
            Collections.sort(this.f36265u.getAppList());
            ProfileDpiAppAllow profileDpiAppAllow2 = new ProfileDpiAppAllow();
            List<String> categoryList = this.f36265u.getCategoryList();
            List<String> appList = this.f36265u.getAppList();
            profileDpiAppAllow2.setCategoryList(categoryList);
            profileDpiAppAllow2.setAppList(appList);
            a aVar = new a(this.f36478j);
            aVar.P0(profileDpiAppAllow2);
            ((AtHomeProfileDetailViewModel) this.f36480l).n(aVar);
            b.l(requireContext());
        }
    }

    /* access modifiers changed from: protected */
    public void n2(CategoryAndAppBean categoryAndAppBean) {
        if (categoryAndAppBean != null) {
            new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).m(c.h.parent_control_dpi_delete_rule).B(c.k.common_delete, new c0(this, categoryAndAppBean)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
        }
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
            menuItem.setEnabled(((AtHomeProfileDetailViewModel) this.f36480l).z0());
        }
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        ProfileDpiAppAllow Q = this.f36479k.Q();
        this.f36265u = new ProfileDpiAppAllow(new ArrayList(), new ArrayList());
        if (Q != null) {
            if (!(Q.getCategoryList() == null || this.f36265u.getCategoryList() == null)) {
                this.f36265u.getCategoryList().addAll(Q.getCategoryList());
            }
            if (Q.getAppList() != null && this.f36265u.getAppList() != null) {
                this.f36265u.getAppList().addAll(Q.getAppList());
            }
        }
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> v1() {
        return AtHomeProfileDetailViewModel.class;
    }
}

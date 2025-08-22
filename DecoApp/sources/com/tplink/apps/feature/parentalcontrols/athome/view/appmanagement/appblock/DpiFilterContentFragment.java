package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.appblock;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiFilterCategory;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.b0;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.m;
import com.tplink.apps.feature.parentalcontrols.athome.b;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlFeatureMovementGuideFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import dagger.hilt.android.AndroidEntryPoint;
import g8.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sb.c;

@AndroidEntryPoint
public class DpiFilterContentFragment extends g0<p, AtHomeProfileDetailViewModel> {

    /* renamed from: t  reason: collision with root package name */
    protected final List<ProfileAppMetadata> f36318t = new ArrayList();

    /* renamed from: u  reason: collision with root package name */
    protected final List<ProfileAppMetadata> f36319u = new ArrayList();

    /* renamed from: v  reason: collision with root package name */
    protected b0 f36320v;

    /* renamed from: w  reason: collision with root package name */
    protected m f36321w;

    /* renamed from: x  reason: collision with root package name */
    protected ProfileDpiFilterCategory f36322x;

    /* renamed from: y  reason: collision with root package name */
    private c f36323y;

    class a implements TPMaterialSearchView.f {
        a() {
        }

        public boolean onQueryTextChange(String str) {
            return false;
        }

        public boolean onQueryTextSubmit(String str) {
            List<Fragment> I0 = DpiFilterContentFragment.this.getChildFragmentManager().I0();
            if (I0.isEmpty() || I0.get(0) == null || I0.get(0).getView() == null) {
                return true;
            }
            d.m(DpiFilterContentFragment.this.requireContext(), I0.get(0).getView().getWindowToken());
            return true;
        }
    }

    /* access modifiers changed from: private */
    public void Y1(String str) {
        q2(str);
        this.f36320v.v(this.f36319u);
    }

    private ProfileDpiFilterCategory Z1() {
        return this.f36322x;
    }

    /* access modifiers changed from: private */
    public void c2(boolean z10) {
        if (z10) {
            ParentControlFeatureMovementGuideFragment.f36217v2.a(this.f36478j, false).show(getChildFragmentManager(), ParentControlFeatureMovementGuideFragment.class.getName());
        }
    }

    private boolean f2(List<String> list, List<String> list2) {
        if (this.f36479k.S() == null) {
            return h2((List<String>) null, list) || h2((List<String>) null, list2);
        }
        ProfileDpiFilterCategory S = this.f36479k.S();
        List<String> categoryList = S.getCategoryList();
        List<String> appList = S.getAppList();
        if (categoryList != null) {
            Collections.sort(categoryList);
        }
        if (appList != null) {
            Collections.sort(appList);
        }
        Collections.sort(list);
        Collections.sort(list2);
        return h2(categoryList, list) || h2(appList, list2);
    }

    private boolean h2(List<String> list, List<String> list2) {
        if (list == null && list2 == null) {
            return false;
        }
        if (list == null || list2 == null) {
            return true;
        }
        return !list.equals(list2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i2(ProfileDpiFilterCategory profileDpiFilterCategory) {
        ProfileDpiFilterCategory Z1 = Z1();
        Z1.setCategoryList(profileDpiFilterCategory.getCategoryList());
        Z1.setAppList(profileDpiFilterCategory.getAppList());
        this.f36321w.t(this.f36322x);
        q2((String) null);
        this.f36320v.u(this.f36319u, this.f36322x.getCategoryList(), this.f36322x.getAppList());
        p1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j2(View view) {
        if (this.f36323y == null) {
            this.f36323y = new c();
        }
        if (!this.f36323y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/appblock/DpiFilterContentFragment", "lambda$initView$0", new Object[]{view}))) {
            W1((ProfileAppMetadata) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(View view) {
        if (this.f36323y == null) {
            this.f36323y = new c();
        }
        if (!this.f36323y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/appblock/DpiFilterContentFragment", "lambda$initView$1", new Object[]{view}))) {
            X1((CategoryAndAppBean) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(View view) {
        if (this.f36323y == null) {
            this.f36323y = new c();
        }
        if (!this.f36323y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/appblock/DpiFilterContentFragment", "lambda$initView$2", new Object[]{view})) && q1()) {
            b2((CategoryAndAppBean) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m2(View view) {
        if (this.f36323y == null) {
            this.f36323y = new c();
        }
        if (!this.f36323y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/appblock/DpiFilterContentFragment", "lambda$initView$3", new Object[]{view}))) {
            com.tplink.libtputility.platform.a.p(requireContext(), b.f36135d);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n2(View view) {
        if (this.f36323y == null) {
            this.f36323y = new c();
        }
        if (!this.f36323y.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/appblock/DpiFilterContentFragment", "lambda$initView$4", new Object[]{view}))) {
            x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_APP_BLOCK);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(Boolean bool) {
        if (bool != null) {
            com.tplink.design.dialog.b.d();
            if (bool.booleanValue()) {
                r1();
                return;
            }
            d.w(getString(c.k.common_failed_to_save_changes, getString(a2())), ((p) this.f28066b).getRoot());
        }
    }

    public static DpiFilterContentFragment p2(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        DpiFilterContentFragment dpiFilterContentFragment = new DpiFilterContentFragment();
        dpiFilterContentFragment.setArguments(bundle);
        return dpiFilterContentFragment;
    }

    /* access modifiers changed from: protected */
    public void A1() {
        if (((AtHomeProfileDetailViewModel) this.f36480l).m() || ((AtHomeProfileDetailViewModel) this.f36480l).x0()) {
            ProfileDpiFilterCategory profileDpiFilterCategory = new ProfileDpiFilterCategory();
            ProfileDpiFilterCategory Z1 = Z1();
            List<String> categoryList = Z1.getCategoryList();
            List<String> appList = Z1.getAppList();
            if (categoryList != null) {
                Collections.sort(categoryList);
            }
            if (appList != null) {
                Collections.sort(appList);
            }
            profileDpiFilterCategory.setCategoryList(categoryList);
            profileDpiFilterCategory.setAppList(appList);
            if (f2(categoryList, appList)) {
                com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
                ((AtHomeProfileDetailViewModel) this.f36480l).G3(this.f36478j, profileDpiFilterCategory);
                return;
            }
            r1();
            return;
        }
        x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_APP_BLOCK);
    }

    /* access modifiers changed from: protected */
    public void C1() {
        d2();
        ((p) this.f28066b).f47492i.setSearchViewAdapter(this.f36320v);
        this.f36320v.s(new a(this));
        ((p) this.f28066b).f47487d.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((p) this.f28066b).f47487d.setAdapter(this.f36321w);
        this.f36321w.r(new b(this));
        this.f36321w.q(new c(this));
        ((p) this.f28066b).f47492i.setManager(getChildFragmentManager());
        ((p) this.f28066b).f47492i.setTextChangeListener(new d(this));
        ((p) this.f28066b).f47492i.setOnQueryTextListener(new a());
        ((p) this.f28066b).f47492i.setEmptyActionBtnClickListener(new e(this));
        ((p) this.f28066b).f47494k.setText(H0(((AtHomeProfileDetailViewModel) this.f36480l).m0()));
        ((p) this.f28066b).f47494k.setVisibility((((AtHomeProfileDetailViewModel) this.f36480l).m() || ((AtHomeProfileDetailViewModel) this.f36480l).x0()) ? 8 : 0);
        ((p) this.f28066b).f47494k.setOnClickListener(new f(this));
        ((p) this.f28066b).f47492i.L(true);
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((AtHomeProfileDetailViewModel) this.f36480l).T1();
        ((AtHomeProfileDetailViewModel) this.f36480l).p2().j(this, new g(this));
        ((AtHomeProfileDetailViewModel) this.f36480l).a0().j(this, new h(this));
        ((AtHomeProfileDetailViewModel) this.f36480l).v2().j(getViewLifecycleOwner(), new i(this));
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        return f2(Z1().getCategoryList(), Z1().getAppList());
    }

    /* access modifiers changed from: protected */
    /* renamed from: V1 */
    public p q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        p d10 = p.d(layoutInflater, viewGroup, false);
        d10.f47493j.f22378b.setTitle(a2());
        setHasOptionsMenu(true);
        j1(d10.f47493j.f22378b);
        return d10;
    }

    /* access modifiers changed from: protected */
    public void W1(ProfileAppMetadata profileAppMetadata) {
        boolean z10;
        if (profileAppMetadata != null) {
            String categoryId = profileAppMetadata.getCategoryId();
            String appId = profileAppMetadata.getAppId();
            CategoryAndAppBean s22 = ((AtHomeProfileDetailViewModel) this.f36480l).s2(categoryId);
            if (s22 != null) {
                ProfileDpiFilterCategory Z1 = Z1();
                if (Z1.getCategoryList() != null && Z1.getCategoryList().contains(categoryId)) {
                    Z1.getCategoryList().remove(categoryId);
                    if (Z1.getAppList() != null) {
                        Z1.getAppList().addAll(s22.getAppIdList());
                    }
                    this.f36321w.t(this.f36322x);
                    this.f36320v.w(this.f36322x.getCategoryList(), this.f36322x.getAppList());
                    p1();
                } else if (Z1.getAppList() == null || !Z1.getAppList().contains(appId)) {
                    if (Z1.getAppList() == null) {
                        Z1.setAppList(new ArrayList());
                    }
                    Z1.getAppList().add(appId);
                    Iterator<String> it2 = s22.getAppIdList().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z10 = true;
                            break;
                        }
                        if (!Z1.getAppList().contains(it2.next())) {
                            z10 = false;
                            break;
                        }
                    }
                    if (z10) {
                        if (Z1.getCategoryList() == null) {
                            Z1.setCategoryList(new ArrayList());
                        }
                        Z1.getCategoryList().add(categoryId);
                        Z1.getAppList().removeAll(s22.getAppIdList());
                    }
                    this.f36321w.t(this.f36322x);
                    this.f36320v.w(this.f36322x.getCategoryList(), this.f36322x.getAppList());
                    p1();
                }
                Z1.getAppList().remove(appId);
                this.f36321w.t(this.f36322x);
                this.f36320v.w(this.f36322x.getCategoryList(), this.f36322x.getAppList());
                p1();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void X1(CategoryAndAppBean categoryAndAppBean) {
        if (this.f36322x == null) {
            this.f36322x = new ProfileDpiFilterCategory(new ArrayList(), new ArrayList());
        }
        String categoryId = categoryAndAppBean.getCategoryId();
        ProfileDpiFilterCategory Z1 = Z1();
        if (Z1.getCategoryList() == null || !Z1.getCategoryList().contains(categoryId)) {
            CategoryAndAppBean s22 = ((AtHomeProfileDetailViewModel) this.f36480l).s2(categoryId);
            ArrayList arrayList = new ArrayList();
            if (s22 != null) {
                arrayList.addAll(s22.getAppIdList());
            }
            if (Z1.getAppList() != null) {
                arrayList.retainAll(Z1.getAppList());
            }
            if (!arrayList.isEmpty()) {
                Z1.getAppList().removeAll(arrayList);
            } else {
                if (Z1.getCategoryList() == null) {
                    Z1.setCategoryList(new ArrayList());
                }
                Z1.getCategoryList().add(categoryId);
            }
        } else {
            Z1.getCategoryList().remove(categoryId);
        }
        this.f36321w.t(this.f36322x);
        q2((String) null);
        this.f36320v.u(this.f36319u, this.f36322x.getCategoryList(), this.f36322x.getAppList());
        p1();
    }

    /* access modifiers changed from: protected */
    public int a2() {
        return c.h.parent_control_blocked_apps;
    }

    /* access modifiers changed from: protected */
    public void b2(CategoryAndAppBean categoryAndAppBean) {
        DpiFilterSelectAppFragment X3 = DpiFilterSelectAppFragment.X3(((AtHomeProfileDetailViewModel) this.f36480l).s2(categoryAndAppBean.getCategoryId()), this.f36322x);
        X3.show(getChildFragmentManager(), AtHomeBaseFragment.f36477n);
        X3.Y3(new j(this));
    }

    /* access modifiers changed from: protected */
    public void d2() {
        this.f36320v = new b0(this.f36319u, this.f36322x.getCategoryList(), this.f36322x.getAppList(), true);
        this.f36321w = new m(this.f36322x);
        this.f36320v.setHasStableIds(true);
        this.f36321w.setHasStableIds(true);
        e2(((AtHomeProfileDetailViewModel) this.f36480l).r2());
    }

    /* access modifiers changed from: protected */
    public void e2(Map<String, CategoryAndAppBean> map) {
        this.f36318t.clear();
        ArrayList arrayList = new ArrayList();
        for (CategoryAndAppBean next : map.values()) {
            this.f36318t.addAll(next.getAppList());
            arrayList.add(next);
        }
        Collections.sort(this.f36318t);
        Collections.sort(arrayList);
        q2("");
        this.f36321w.s(arrayList);
        this.f36320v.v(this.f36319u);
    }

    /* access modifiers changed from: protected */
    public boolean g2(ProfileAppMetadata profileAppMetadata) {
        String categoryId = profileAppMetadata.getCategoryId();
        String appId = profileAppMetadata.getAppId();
        ProfileDpiFilterCategory Z1 = Z1();
        boolean z10 = false;
        if (Z1 == null) {
            return false;
        }
        if (Z1.getCategoryList() != null) {
            z10 = Z1.getCategoryList().contains(categoryId);
        }
        return Z1.getAppList() != null ? z10 | Z1.getAppList().contains(appId) : z10;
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
        if (this.f36481m != null) {
            ProfileDpiFilterCategory Z1 = Z1();
            this.f36481m.setEnabled(f2(Z1.getCategoryList(), Z1.getAppList()));
        }
    }

    /* access modifiers changed from: protected */
    public void q2(String str) {
        this.f36319u.clear();
        ArrayList arrayList = new ArrayList();
        for (ProfileAppMetadata next : this.f36318t) {
            if (str == null || ((next.getLocalizeAppName() != null && next.getLocalizeAppName().toLowerCase().contains(str.toLowerCase())) || (next.getCategoryName() != null && next.getCategoryName().toLowerCase().contains(str.toLowerCase())))) {
                if (g2(next)) {
                    this.f36319u.add(next);
                } else {
                    arrayList.add(next);
                }
            }
        }
        this.f36319u.addAll(arrayList);
    }

    /* access modifiers changed from: protected */
    public void s1() {
        super.s1();
        this.f36322x = new ProfileDpiFilterCategory(new ArrayList(), new ArrayList());
        ProfileDpiFilterCategory S = this.f36479k.S();
        if (S != null) {
            if (!(S.getCategoryList() == null || this.f36322x.getCategoryList() == null)) {
                this.f36322x.getCategoryList().addAll(S.getCategoryList());
            }
            if (S.getAppList() != null && this.f36322x.getAppList() != null) {
                this.f36322x.getAppList().addAll(S.getAppList());
            }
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

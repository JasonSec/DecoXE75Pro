package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiFilterCategory;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.b0;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.x;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import dagger.hilt.android.AndroidEntryPoint;
import g8.r1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import sb.c;

@AndroidEntryPoint
public class DpiLimitsSelectCategoryFragment extends f1<r1, AtHomeProfileDetailViewModel> {
    protected static final String G6 = "ProfileDpiAppLimitRule";
    protected static final String P7 = "isEdited";
    protected x E3;
    protected ProfileDpiAppLimitRule E4;
    private b G5;
    protected b0 M3;
    protected ProfileDpiAppLimitRule M4;
    private c M5;
    protected final List<ProfileAppMetadata> O2 = new ArrayList();
    protected boolean S4;
    protected final Set<String> V2 = new HashSet();

    /* renamed from: w3  reason: collision with root package name */
    protected final Set<String> f36396w3 = new HashSet();

    class a implements TPMaterialSearchView.f {
        a() {
        }

        public boolean onQueryTextChange(String str) {
            return false;
        }

        public boolean onQueryTextSubmit(String str) {
            List<Fragment> I0 = DpiLimitsSelectCategoryFragment.this.getChildFragmentManager().I0();
            if (I0.isEmpty() || I0.get(0) == null || I0.get(0).getView() == null) {
                return true;
            }
            d.m(DpiLimitsSelectCategoryFragment.this.requireContext(), I0.get(0).getView().getWindowToken());
            return true;
        }
    }

    public interface b {
        void a(ProfileDpiAppLimitRule profileDpiAppLimitRule);
    }

    private void S3() {
        b bVar = this.G5;
        if (bVar != null) {
            bVar.a(this.E4);
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public void T3(String str) {
        l4(str);
        this.M3.v(this.O2);
    }

    private void W3() {
        if (getArguments() != null) {
            this.S4 = getArguments().getBoolean(P7);
        }
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        h2(bool);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        o2(Integer.valueOf(this.S4 ? c.k.common_done : c.k.common_next));
        V1(new h0(this));
        D2(getString(c.h.parent_control_select_apps));
        S1(Integer.valueOf(c.e.sheet_parent_control_dpi_select_category));
        a2(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b4(ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        if (profileDpiAppLimitRule.getCategoryList() != null) {
            if (this.E4.getCategoryList() == null) {
                this.E4.setCategoryList(new ArrayList());
            }
            this.E4.getCategoryList().clear();
            this.E4.getCategoryList().addAll(profileDpiAppLimitRule.getCategoryList());
        }
        if (profileDpiAppLimitRule.getAppList() != null) {
            if (this.E4.getAppList() == null) {
                this.E4.setAppList(new ArrayList());
            }
            this.E4.getAppList().clear();
            this.E4.getAppList().addAll(profileDpiAppLimitRule.getAppList());
        }
        this.E3.s(this.E4);
        l4((String) null);
        this.M3.u(this.O2, this.E4.getCategoryList(), this.E4.getAppList());
        ((r1) this.Y).f47562e.setVisibility(Z3() ? 0 : 8);
        Q3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(TPModalBottomSheet tPModalBottomSheet) {
        if (this.S4) {
            S3();
        } else {
            R3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(View view) {
        if (this.M5 == null) {
            this.M5 = new sb.c();
        }
        if (!this.M5.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiLimitsSelectCategoryFragment", "lambda$initView$0", new Object[]{view}))) {
            P3((CategoryAndAppBean) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(View view) {
        if (this.M5 == null) {
            this.M5 = new sb.c();
        }
        if (!this.M5.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiLimitsSelectCategoryFragment", "lambda$initView$1", new Object[]{view})) && s3(getChildFragmentManager())) {
            U3((CategoryAndAppBean) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(View view) {
        if (this.M5 == null) {
            this.M5 = new sb.c();
        }
        if (!this.M5.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiLimitsSelectCategoryFragment", "lambda$initView$2", new Object[]{view}))) {
            com.tplink.libtputility.platform.a.p(requireContext(), com.tplink.apps.feature.parentalcontrols.athome.b.f36135d);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(View view) {
        if (this.M5 == null) {
            this.M5 = new sb.c();
        }
        if (!this.M5.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiLimitsSelectCategoryFragment", "lambda$initView$3", new Object[]{view}))) {
            O3((ProfileAppMetadata) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
            return;
        }
        boolean booleanValue = bool.booleanValue();
        com.tplink.design.dialog.b.d();
        if (booleanValue) {
            dismiss();
            return;
        }
        d.v(getDialog(), getString(c.k.common_failed_to_save_changes, getString(c.h.parent_control_app_limits)));
    }

    public static DpiLimitsSelectCategoryFragment i4(ProfileDpiAppLimitRule profileDpiAppLimitRule, String str) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(G6, profileDpiAppLimitRule);
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putBoolean(P7, true);
        DpiLimitsSelectCategoryFragment dpiLimitsSelectCategoryFragment = new DpiLimitsSelectCategoryFragment();
        dpiLimitsSelectCategoryFragment.setArguments(bundle);
        return dpiLimitsSelectCategoryFragment;
    }

    public static DpiLimitsSelectCategoryFragment j4(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        bundle.putBoolean(P7, false);
        DpiLimitsSelectCategoryFragment dpiLimitsSelectCategoryFragment = new DpiLimitsSelectCategoryFragment();
        dpiLimitsSelectCategoryFragment.setArguments(bundle);
        return dpiLimitsSelectCategoryFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        W3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: N3 */
    public r1 G2(@NonNull View view, @Nullable Bundle bundle) {
        return r1.a(view);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00dd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void O3(com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L_0x0003
            return
        L_0x0003:
            java.lang.String r0 = r6.getCategoryId()
            java.lang.String r6 = r6.getAppId()
            R r1 = r5.V1
            com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel r1 = (com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel) r1
            com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean r1 = r1.s2(r0)
            if (r1 != 0) goto L_0x0016
            return
        L_0x0016:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r5.E4
            java.util.List r2 = r2.getCategoryList()
            if (r2 != 0) goto L_0x0028
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r5.E4
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.setCategoryList(r3)
        L_0x0028:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r5.E4
            java.util.List r2 = r2.getAppList()
            if (r2 != 0) goto L_0x003a
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r5.E4
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.setAppList(r3)
        L_0x003a:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r5.E4
            java.util.List r2 = r2.getCategoryList()
            boolean r2 = r2.contains(r0)
            r3 = 0
            if (r2 == 0) goto L_0x0067
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r5.E4
            java.util.List r2 = r2.getCategoryList()
            r2.remove(r0)
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.E4
            java.util.List r0 = r0.getAppList()
            java.util.List r1 = r1.getAppIdList()
            r0.addAll(r1)
        L_0x005d:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.E4
            java.util.List r0 = r0.getAppList()
            r0.remove(r6)
            goto L_0x00b8
        L_0x0067:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r5.E4
            java.util.List r2 = r2.getAppList()
            boolean r2 = r2.contains(r6)
            if (r2 == 0) goto L_0x0074
            goto L_0x005d
        L_0x0074:
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r2 = r5.E4
            java.util.List r2 = r2.getAppList()
            r2.add(r6)
            java.util.List r6 = r1.getAppIdList()
            java.util.Iterator r6 = r6.iterator()
        L_0x0085:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L_0x009f
            java.lang.Object r2 = r6.next()
            java.lang.String r2 = (java.lang.String) r2
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r4 = r5.E4
            java.util.List r4 = r4.getAppList()
            boolean r2 = r4.contains(r2)
            if (r2 != 0) goto L_0x0085
            r6 = r3
            goto L_0x00a0
        L_0x009f:
            r6 = 1
        L_0x00a0:
            if (r6 == 0) goto L_0x00b8
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r6 = r5.E4
            java.util.List r6 = r6.getCategoryList()
            r6.add(r0)
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r6 = r5.E4
            java.util.List r6 = r6.getAppList()
            java.util.List r0 = r1.getAppIdList()
            r6.removeAll(r0)
        L_0x00b8:
            com.tplink.apps.feature.parentalcontrols.athome.adapter.x r6 = r5.E3
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.E4
            r6.s(r0)
            com.tplink.apps.feature.parentalcontrols.athome.adapter.b0 r6 = r5.M3
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r0 = r5.E4
            java.util.List r0 = r0.getCategoryList()
            com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule r1 = r5.E4
            java.util.List r1 = r1.getAppList()
            r6.w(r0, r1)
            T r6 = r5.Y
            g8.r1 r6 = (g8.r1) r6
            android.widget.TextView r6 = r6.f47562e
            boolean r0 = r5.Z3()
            if (r0 == 0) goto L_0x00dd
            goto L_0x00df
        L_0x00dd:
            r3 = 8
        L_0x00df:
            r6.setVisibility(r3)
            r5.Q3()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiLimitsSelectCategoryFragment.O3(com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata):void");
    }

    /* access modifiers changed from: protected */
    public void P3(CategoryAndAppBean categoryAndAppBean) {
        if (this.E4 == null) {
            this.E4 = new ProfileDpiAppLimitRule((List<String>) new ArrayList(), (List<String>) new ArrayList());
        }
        if (this.E4.getCategoryList() == null) {
            this.E4.setCategoryList(new ArrayList());
        }
        if (this.E4.getAppList() == null) {
            this.E4.setAppList(new ArrayList());
        }
        String categoryId = categoryAndAppBean.getCategoryId();
        if (this.E4.getCategoryList().contains(categoryId)) {
            this.E4.getCategoryList().remove(categoryId);
        } else {
            CategoryAndAppBean s22 = ((AtHomeProfileDetailViewModel) this.V1).s2(categoryId);
            ArrayList arrayList = new ArrayList();
            if (s22 != null) {
                arrayList.addAll(s22.getAppIdList());
            }
            arrayList.retainAll(this.E4.getAppList());
            if (!arrayList.isEmpty()) {
                this.E4.getAppList().removeAll(arrayList);
            } else {
                this.E4.getCategoryList().add(categoryId);
            }
        }
        this.E3.s(this.E4);
        l4((String) null);
        this.M3.u(this.O2, this.E4.getCategoryList(), this.E4.getAppList());
        ((r1) this.Y).f47562e.setVisibility(Z3() ? 0 : 8);
        Q3();
    }

    /* access modifiers changed from: protected */
    public void Q3() {
        boolean z10 = false;
        if (this.S4) {
            h2(Boolean.valueOf(!Objects.equals(this.M4.getAppList(), this.E4.getAppList()) || !Objects.equals(this.M4.getCategoryList(), this.E4.getCategoryList())));
        }
        ProfileDpiAppLimitRule profileDpiAppLimitRule = this.E4;
        if (profileDpiAppLimitRule == null || ((profileDpiAppLimitRule.getCategoryList() == null || this.E4.getCategoryList().isEmpty()) && (this.E4.getAppList() == null || this.E4.getAppList().isEmpty()))) {
            z10 = true;
        }
        h2(Boolean.valueOf(!z10));
    }

    /* access modifiers changed from: protected */
    public void R3() {
        ProfileDpiAppLimitRule profileDpiAppLimitRule = new ProfileDpiAppLimitRule();
        List<String> categoryList = this.E4.getCategoryList();
        List<String> appList = this.E4.getAppList();
        if (categoryList != null) {
            Collections.sort(categoryList);
        }
        if (appList != null) {
            Collections.sort(appList);
        }
        profileDpiAppLimitRule.setEnable(this.E4.getEnable());
        profileDpiAppLimitRule.setCategoryList(categoryList);
        profileDpiAppLimitRule.setAppList(appList);
        DpiTimeLimitsFragment c42 = DpiTimeLimitsFragment.c4(profileDpiAppLimitRule, this.f36482b2, false);
        c42.d4(new f0(this));
        c42.show(getParentFragmentManager(), DpiTimeLimitsFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void U3(CategoryAndAppBean categoryAndAppBean) {
        DpiLimitsSelectAppFragment X3 = DpiLimitsSelectAppFragment.X3(((AtHomeProfileDetailViewModel) this.V1).s2(categoryAndAppBean.getCategoryId()), this.E4);
        X3.show(getChildFragmentManager(), AtHomeBaseFragment.f36477n);
        X3.Y3(new g0(this));
    }

    /* access modifiers changed from: protected */
    public void V3() {
        ArrayList arrayList = new ArrayList(((AtHomeProfileDetailViewModel) this.V1).r2().values());
        Collections.sort(arrayList);
        this.E3 = new x(arrayList, this.E4);
        b0 b0Var = new b0(this.O2, this.E4.getCategoryList(), this.E4.getAppList(), true);
        this.M3 = b0Var;
        b0Var.setHasStableIds(true);
    }

    /* access modifiers changed from: protected */
    public void X3() {
        if (!this.S4) {
            h2(Boolean.FALSE);
        }
        com.tplink.apps.data.parentalcontrols.athome.model.a c02 = ((AtHomeProfileDetailViewModel) this.V1).c0(this.f36482b2);
        ProfileDpiFilterCategory S = c02.S();
        ProfileDpiAppAllow Q = c02.Q();
        this.V2.clear();
        this.f36396w3.clear();
        if (S != null) {
            if (S.getCategoryList() != null) {
                this.V2.addAll(S.getCategoryList());
            }
            if (S.getAppList() != null) {
                this.f36396w3.addAll(S.getAppList());
            }
        }
        if (Q != null) {
            if (Q.getCategoryList() != null) {
                this.V2.addAll(Q.getCategoryList());
            }
            if (Q.getAppList() != null) {
                this.f36396w3.addAll(Q.getAppList());
            }
        }
        Iterator it2 = new ArrayList(((AtHomeProfileDetailViewModel) this.V1).r2().values()).iterator();
        while (it2.hasNext()) {
            CategoryAndAppBean categoryAndAppBean = (CategoryAndAppBean) it2.next();
            if (categoryAndAppBean != null) {
                if (this.V2.contains(categoryAndAppBean.getCategoryId())) {
                    this.f36396w3.addAll(categoryAndAppBean.getAppIdList());
                } else if (!Collections.disjoint(categoryAndAppBean.getAppIdList(), this.f36396w3)) {
                    this.V2.add(categoryAndAppBean.getCategoryId());
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void Y3() {
        h2(Boolean.valueOf(((AtHomeProfileDetailViewModel) this.V1).m()));
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f36482b2 = arguments.getString(AtHomeBaseActivity.S);
            if (this.S4) {
                ProfileDpiAppLimitRule profileDpiAppLimitRule = new ProfileDpiAppLimitRule((ProfileDpiAppLimitRule) arguments.getSerializable(G6));
                this.E4 = profileDpiAppLimitRule;
                this.M4 = (ProfileDpiAppLimitRule) com.tplink.libtputility.serialize.a.a(profileDpiAppLimitRule);
                return;
            }
            ProfileDpiAppLimitRule profileDpiAppLimitRule2 = new ProfileDpiAppLimitRule();
            this.E4 = profileDpiAppLimitRule2;
            profileDpiAppLimitRule2.setEnable(Boolean.TRUE);
            this.E4.setCategoryList(new ArrayList());
            this.E4.setAppList(new ArrayList());
        }
    }

    /* access modifiers changed from: protected */
    public boolean Z3() {
        if (Collections.disjoint(this.E4.getCategoryList() == null ? Collections.emptyList() : this.E4.getCategoryList(), this.V2)) {
            return !Collections.disjoint(this.E4.getAppList() == null ? Collections.emptyList() : this.E4.getAppList(), this.f36396w3);
        }
    }

    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    public void k4(b bVar) {
        this.G5 = bVar;
    }

    /* access modifiers changed from: protected */
    public void l4(String str) {
        this.O2.clear();
        this.O2.addAll(((AtHomeProfileDetailViewModel) this.V1).Y1(this.E4, str));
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
    public void t3() {
        Y3();
        X3();
        l4((String) null);
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> u3() {
        return AtHomeProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public a1 v3() {
        return getParentFragment() != null ? getParentFragment() : getActivity() != null ? getActivity() : super.v3();
    }

    /* access modifiers changed from: protected */
    public void x3() {
        V3();
        this.E3.setHasStableIds(true);
        ((r1) this.Y).f47561d.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((r1) this.Y).f47561d.setAdapter(this.E3);
        this.E3.p(new j0(this));
        this.E3.q(new k0(this));
        ((r1) this.Y).f47566i.setManager(getChildFragmentManager());
        ((r1) this.Y).f47566i.setSearchViewAdapter(this.M3);
        ((r1) this.Y).f47566i.setTextChangeListener(new l0(this));
        ((r1) this.Y).f47566i.setOnQueryTextListener(new a());
        ((r1) this.Y).f47566i.setEmptyActionBtnClickListener(new m0(this));
        this.M3.s(new n0(this));
        ((r1) this.Y).f47562e.setVisibility(Z3() ? 0 : 8);
        ((r1) this.Y).f47566i.L(true);
    }

    /* access modifiers changed from: protected */
    public void z3() {
        ((AtHomeProfileDetailViewModel) this.V1).a0().j(this, new i0(this));
    }
}

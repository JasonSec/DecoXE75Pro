package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.alwaysallowed;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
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
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.b0;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.e;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import dagger.hilt.android.AndroidEntryPoint;
import g8.r1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import sb.c;

@AndroidEntryPoint
public class DpiAllowSelectCategoryFragment extends l0<r1, AtHomeProfileDetailViewModel> {
    protected static final String M4 = "AppAllowBean";
    protected static final String S4 = "OwnerId";
    protected ProfileDpiAppAllow E3;
    private c E4;
    private b M3;
    protected final List<ProfileAppMetadata> O2 = new ArrayList();
    protected e V2;

    /* renamed from: w3  reason: collision with root package name */
    protected b0 f36262w3;

    class a implements TPMaterialSearchView.f {
        a() {
        }

        public boolean onQueryTextChange(String str) {
            return false;
        }

        public boolean onQueryTextSubmit(String str) {
            List<Fragment> I0 = DpiAllowSelectCategoryFragment.this.getChildFragmentManager().I0();
            if (I0.isEmpty() || I0.get(0) == null || I0.get(0).getView() == null) {
                return true;
            }
            d.m(DpiAllowSelectCategoryFragment.this.requireContext(), I0.get(0).getView().getWindowToken());
            return true;
        }
    }

    public interface b {
        void a(ProfileDpiAppAllow profileDpiAppAllow);
    }

    private void R3() {
        h2(Boolean.valueOf(Z3(this.E3.getCategoryList(), this.E3.getAppList())));
    }

    /* access modifiers changed from: private */
    public void T3(String str) {
        n4(str);
        this.f36262w3.v(this.O2);
    }

    private boolean Z3(List<String> list, List<String> list2) {
        com.tplink.apps.data.parentalcontrols.athome.model.a c02 = ((AtHomeProfileDetailViewModel) this.V1).c0(this.f36482b2);
        if (c02.Q() == null) {
            return b4((List<String>) null, list) || b4((List<String>) null, list2);
        }
        ProfileDpiAppAllow Q = c02.Q();
        List<String> categoryList = Q.getCategoryList();
        List<String> appList = Q.getAppList();
        if (categoryList != null) {
            Collections.sort(categoryList);
        }
        if (appList != null) {
            Collections.sort(appList);
        }
        Collections.sort(list);
        Collections.sort(list2);
        return b4(categoryList, list) || b4(appList, list2);
    }

    private boolean b4(List<String> list, List<String> list2) {
        if (list == null && list2 == null) {
            return false;
        }
        if (list == null || list2 == null) {
            return true;
        }
        return !list.equals(list2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(ProfileDpiAppAllow profileDpiAppAllow) {
        this.E3.setCategoryList(profileDpiAppAllow.getCategoryList());
        this.E3.setAppList(profileDpiAppAllow.getAppList());
        this.V2.p(this.E3);
        n4((String) null);
        this.f36262w3.u(this.O2, this.E3.getCategoryList(), this.E3.getAppList());
        R3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(DialogInterface dialogInterface, int i10) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(TPModalBottomSheet tPModalBottomSheet) {
        S3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(TPModalBottomSheet tPModalBottomSheet) {
        V3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(View view) {
        if (this.E4 == null) {
            this.E4 = new c();
        }
        if (!this.E4.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/alwaysallowed/DpiAllowSelectCategoryFragment", "lambda$initView$0", new Object[]{view}))) {
            Q3((CategoryAndAppBean) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(View view) {
        if (this.E4 == null) {
            this.E4 = new c();
        }
        if (!this.E4.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/alwaysallowed/DpiAllowSelectCategoryFragment", "lambda$initView$1", new Object[]{view}))) {
            U3((CategoryAndAppBean) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i4(View view) {
        if (this.E4 == null) {
            this.E4 = new c();
        }
        if (!this.E4.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/alwaysallowed/DpiAllowSelectCategoryFragment", "lambda$initView$2", new Object[]{view}))) {
            com.tplink.libtputility.platform.a.p(requireContext(), com.tplink.apps.feature.parentalcontrols.athome.b.f36135d);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(View view) {
        if (this.E4 == null) {
            this.E4 = new c();
        }
        if (!this.E4.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/alwaysallowed/DpiAllowSelectCategoryFragment", "lambda$initView$3", new Object[]{view}))) {
            P3((ProfileAppMetadata) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
        } else if (bool.booleanValue()) {
            b bVar = this.M3;
            if (bVar != null) {
                bVar.a(this.E3);
            }
            com.tplink.design.dialog.b.d();
            dismiss();
        } else {
            com.tplink.design.dialog.b.d();
            d.v(getDialog(), getString(c.k.common_failed_to_save_changes, getString(c.h.kid_shield_always_allowed_title)));
        }
    }

    public static DpiAllowSelectCategoryFragment l4(ProfileDpiAppAllow profileDpiAppAllow, String str) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(M4, profileDpiAppAllow);
        bundle.putString(S4, str);
        DpiAllowSelectCategoryFragment dpiAllowSelectCategoryFragment = new DpiAllowSelectCategoryFragment();
        dpiAllowSelectCategoryFragment.setArguments(bundle);
        return dpiAllowSelectCategoryFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        X3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: O3 */
    public r1 G2(@NonNull View view, @Nullable Bundle bundle) {
        return r1.a(view);
    }

    /* access modifiers changed from: protected */
    public void P3(ProfileAppMetadata profileAppMetadata) {
        boolean z10;
        if (profileAppMetadata != null) {
            String categoryId = profileAppMetadata.getCategoryId();
            String appId = profileAppMetadata.getAppId();
            CategoryAndAppBean s22 = ((AtHomeProfileDetailViewModel) this.V1).s2(categoryId);
            if (s22 != null) {
                if (this.E3.getCategoryList() == null) {
                    this.E3.setCategoryList(new ArrayList());
                }
                if (this.E3.getAppList() == null) {
                    this.E3.setAppList(new ArrayList());
                }
                if (this.E3.getCategoryList().contains(categoryId)) {
                    this.E3.getCategoryList().remove(categoryId);
                    this.E3.getAppList().addAll(s22.getAppIdList());
                } else if (!this.E3.getAppList().contains(appId)) {
                    this.E3.getAppList().add(appId);
                    Iterator<String> it2 = s22.getAppIdList().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z10 = true;
                            break;
                        }
                        if (!this.E3.getAppList().contains(it2.next())) {
                            z10 = false;
                            break;
                        }
                    }
                    if (z10) {
                        this.E3.getCategoryList().add(categoryId);
                        this.E3.getAppList().removeAll(s22.getAppIdList());
                    }
                    this.V2.p(this.E3);
                    this.f36262w3.w(this.E3.getCategoryList(), this.E3.getAppList());
                    R3();
                }
                this.E3.getAppList().remove(appId);
                this.V2.p(this.E3);
                this.f36262w3.w(this.E3.getCategoryList(), this.E3.getAppList());
                R3();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void Q3(CategoryAndAppBean categoryAndAppBean) {
        String categoryId = categoryAndAppBean.getCategoryId();
        if (this.E3 == null) {
            this.E3 = new ProfileDpiAppAllow(new ArrayList(), new ArrayList());
        }
        if (this.E3.getCategoryList() == null) {
            this.E3.setCategoryList(new ArrayList());
        }
        if (this.E3.getAppList() == null) {
            this.E3.setAppList(new ArrayList());
        }
        if (this.E3.getCategoryList().contains(categoryId)) {
            this.E3.getCategoryList().remove(categoryId);
        } else {
            CategoryAndAppBean s22 = ((AtHomeProfileDetailViewModel) this.V1).s2(categoryId);
            ArrayList arrayList = new ArrayList();
            if (s22 != null) {
                arrayList.addAll(s22.getAppIdList());
            }
            arrayList.retainAll(this.E3.getAppList());
            if (!arrayList.isEmpty()) {
                this.E3.getAppList().removeAll(arrayList);
            } else {
                this.E3.getCategoryList().add(categoryId);
            }
        }
        this.V2.p(this.E3);
        n4((String) null);
        this.f36262w3.u(this.O2, this.E3.getCategoryList(), this.E3.getAppList());
        R3();
    }

    /* access modifiers changed from: protected */
    public void S3() {
        if (!((AtHomeProfileDetailViewModel) this.V1).m()) {
            w3(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_ALWAYS_ALLOWED);
            return;
        }
        ProfileDpiAppAllow profileDpiAppAllow = new ProfileDpiAppAllow();
        List<String> categoryList = this.E3.getCategoryList();
        List<String> appList = this.E3.getAppList();
        if (categoryList != null) {
            Collections.sort(categoryList);
        }
        if (appList != null) {
            Collections.sort(appList);
        }
        profileDpiAppAllow.setCategoryList(categoryList);
        profileDpiAppAllow.setAppList(appList);
        if (Z3(categoryList, appList)) {
            com.tplink.design.dialog.b.n(requireContext(), (Integer) null, (CharSequence) null);
            ((AtHomeProfileDetailViewModel) this.V1).F3(this.f36482b2, profileDpiAppAllow);
            return;
        }
        dismiss();
    }

    /* access modifiers changed from: protected */
    public void U3(CategoryAndAppBean categoryAndAppBean) {
        DpiAllowSelectAppFragment v42 = DpiAllowSelectAppFragment.v4(((AtHomeProfileDetailViewModel) this.V1).s2(categoryAndAppBean.getCategoryId()), this.E3);
        v42.show(getChildFragmentManager(), AtHomeBaseFragment.f36477n);
        v42.x4(new x(this));
    }

    /* access modifiers changed from: protected */
    public void V3() {
        if (Z3(this.E3.getCategoryList(), this.E3.getAppList())) {
            new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).m(c.h.parent_control_discard_change_message).r(c.h.parent_control_discard, new p(this)).B(c.h.parent_control_keep_editing, (DialogInterface.OnClickListener) null).O();
        } else {
            dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void W3() {
        ArrayList arrayList = new ArrayList(((AtHomeProfileDetailViewModel) this.V1).r2().values());
        Collections.sort(arrayList);
        this.V2 = new e(arrayList, this.E3);
        b0 b0Var = new b0(this.O2, this.E3.getCategoryList(), this.E3.getAppList(), true);
        this.f36262w3 = b0Var;
        b0Var.setHasStableIds(true);
    }

    /* access modifiers changed from: protected */
    public void X3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        h2(bool);
        U1(bool);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        o2(Integer.valueOf(c.k.common_add));
        V1(new q(this));
        b2(new r(this));
        D2(getString(c.h.parent_control_select_apps));
        S1(Integer.valueOf(c.e.sheet_parent_control_dpi_select_category));
        a2(false);
    }

    /* access modifiers changed from: protected */
    public void Y3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            ProfileDpiAppAllow profileDpiAppAllow = (ProfileDpiAppAllow) arguments.getSerializable(M4);
            this.E3 = new ProfileDpiAppAllow(new ArrayList(), new ArrayList());
            if (!(profileDpiAppAllow == null || profileDpiAppAllow.getCategoryList() == null || this.E3.getCategoryList() == null)) {
                this.E3.getCategoryList().addAll(profileDpiAppAllow.getCategoryList());
            }
            if (!(profileDpiAppAllow == null || profileDpiAppAllow.getAppList() == null || this.E3.getAppList() == null)) {
                this.E3.getAppList().addAll(profileDpiAppAllow.getAppList());
            }
            this.f36482b2 = arguments.getString(S4);
        }
    }

    /* access modifiers changed from: protected */
    public boolean a4(ProfileAppMetadata profileAppMetadata) {
        String categoryId = profileAppMetadata.getCategoryId();
        String appId = profileAppMetadata.getAppId();
        ProfileDpiAppAllow profileDpiAppAllow = this.E3;
        boolean z10 = false;
        if (profileDpiAppAllow == null) {
            return false;
        }
        if (profileDpiAppAllow.getCategoryList() != null) {
            z10 = this.E3.getCategoryList().contains(categoryId);
        }
        return this.E3.getAppList() != null ? z10 | this.E3.getAppList().contains(appId) : z10;
    }

    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        V3();
        return true;
    }

    public void m4(b bVar) {
        this.M3 = bVar;
    }

    /* access modifiers changed from: protected */
    public void n4(String str) {
        this.O2.clear();
        this.O2.addAll(((AtHomeProfileDetailViewModel) this.V1).X1(this.E3, str));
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
        n4((String) null);
        R3();
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> u3() {
        return AtHomeProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public a1 v3() {
        return getParentFragment() != null ? getParentFragment() : super.v3();
    }

    /* access modifiers changed from: protected */
    public void x3() {
        W3();
        this.V2.setHasStableIds(true);
        ((r1) this.Y).f47561d.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((r1) this.Y).f47561d.setAdapter(this.V2);
        this.V2.n(new s(this));
        this.V2.o(new t(this));
        ((r1) this.Y).f47566i.setManager(getChildFragmentManager());
        ((r1) this.Y).f47566i.setSearchViewAdapter(this.f36262w3);
        ((r1) this.Y).f47566i.setTextChangeListener(new u(this));
        ((r1) this.Y).f47566i.setOnQueryTextListener(new a());
        ((r1) this.Y).f47566i.setEmptyActionBtnClickListener(new v(this));
        this.f36262w3.s(new w(this));
        ((r1) this.Y).f47566i.L(true);
    }

    /* access modifiers changed from: protected */
    public void z3() {
        ((AtHomeProfileDetailViewModel) this.V1).a0().j(this, new o(this));
    }
}

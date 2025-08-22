package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.appblock;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiFilterCategory;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.b0;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.d0;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.design.util.accessibility.g;
import g8.q1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class DpiFilterSelectAppFragment extends BaseMvvmModalSheet<q1> {
    protected static final String E3 = "FilterCategoryBean";

    /* renamed from: w3  reason: collision with root package name */
    protected static final String f36325w3 = "DpiBlockListByCategoryBean";
    private c O2;
    protected final List<ProfileAppMetadata> V1 = new ArrayList();
    private sb.c V2;

    /* renamed from: b2  reason: collision with root package name */
    protected final List<ProfileAppMetadata> f36326b2 = new ArrayList();

    /* renamed from: i2  reason: collision with root package name */
    protected d0 f36327i2;

    /* renamed from: v2  reason: collision with root package name */
    protected b0 f36328v2;

    /* renamed from: w2  reason: collision with root package name */
    protected CategoryAndAppBean f36329w2;

    /* renamed from: x2  reason: collision with root package name */
    protected ProfileDpiFilterCategory f36330x2;

    /* renamed from: y2  reason: collision with root package name */
    protected boolean f36331y2 = false;

    class a implements TPMaterialSearchView.f {
        a() {
        }

        public boolean onQueryTextChange(String str) {
            return false;
        }

        public boolean onQueryTextSubmit(String str) {
            List<Fragment> I0 = DpiFilterSelectAppFragment.this.getChildFragmentManager().I0();
            if (I0.isEmpty() || I0.get(0) == null || I0.get(0).getView() == null) {
                return true;
            }
            d.m(DpiFilterSelectAppFragment.this.requireContext(), I0.get(0).getView().getWindowToken());
            return true;
        }
    }

    class b implements TPMaterialSearchView.g {
        b() {
        }

        public void a() {
            DpiFilterSelectAppFragment dpiFilterSelectAppFragment = DpiFilterSelectAppFragment.this;
            if (dpiFilterSelectAppFragment.f36331y2) {
                dpiFilterSelectAppFragment.C3();
            }
        }

        public void b() {
        }
    }

    public interface c {
        void a(ProfileDpiFilterCategory profileDpiFilterCategory);
    }

    /* access modifiers changed from: private */
    public void C3() {
        this.f36331y2 = !this.f36331y2;
        b4();
        this.f36327i2.n(this.V1);
        a4();
        int i10 = 0;
        ((q1) this.Y).f47524h.setVisibility(this.V1.isEmpty() ? 0 : 8);
        ((q1) this.Y).f47520d.setVisibility(this.V1.isEmpty() ? 8 : 0);
        TPUnderlineButton tPUnderlineButton = ((q1) this.Y).f47529m;
        if (this.V1.isEmpty()) {
            i10 = 8;
        }
        tPUnderlineButton.setVisibility(i10);
    }

    private void D3() {
        if (((q1) this.Y).f47525i.getVisibility() == 0) {
            ((q1) this.Y).f47527k.setFocusable(true);
            ((q1) this.Y).f47527k.setFocusableInTouchMode(true);
            ((q1) this.Y).f47527k.setImportantForAccessibility(1);
            ((q1) this.Y).f47521e.setFocusable(false);
            ((q1) this.Y).f47521e.setFocusableInTouchMode(false);
            ((q1) this.Y).f47521e.setImportantForAccessibility(2);
            g.g(((q1) this.Y).f47527k).r(new r(this));
            return;
        }
        ((q1) this.Y).f47521e.setFocusable(true);
        ((q1) this.Y).f47521e.setFocusableInTouchMode(true);
        ((q1) this.Y).f47521e.setImportantForAccessibility(1);
        ((q1) this.Y).f47527k.setFocusable(false);
        ((q1) this.Y).f47527k.setFocusableInTouchMode(false);
        ((q1) this.Y).f47527k.setImportantForAccessibility(2);
    }

    private void F3(ProfileAppMetadata profileAppMetadata) {
        if (profileAppMetadata != null && this.f36329w2 != null) {
            B3(profileAppMetadata);
            int i10 = 0;
            this.f36331y2 = false;
            b4();
            this.f36328v2.w(this.f36330x2.getCategoryList(), this.f36330x2.getAppList());
            this.f36327i2.m(this.V1, this.f36330x2.getCategoryList(), this.f36330x2.getAppList());
            a4();
            ((q1) this.Y).f47524h.setVisibility(this.V1.isEmpty() ? 0 : 8);
            ((q1) this.Y).f47520d.setVisibility(this.V1.isEmpty() ? 8 : 0);
            TPUnderlineButton tPUnderlineButton = ((q1) this.Y).f47529m;
            if (this.V1.isEmpty()) {
                i10 = 8;
            }
            tPUnderlineButton.setVisibility(i10);
        }
    }

    private void H3() {
        c cVar = this.O2;
        if (cVar != null) {
            cVar.a(this.f36330x2);
        }
    }

    /* access modifiers changed from: private */
    public void I3(String str) {
        Z3(str);
        this.f36328v2.v(this.f36326b2);
    }

    private ProfileDpiFilterCategory K3() {
        return this.f36330x2;
    }

    private void M3() {
        Y1(TPModalBottomSheet.ScreenType.NO_TITLE_FULL_SCREEN);
        U1(Boolean.FALSE);
        h2(Boolean.TRUE);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.k.talkback_back));
        S1(Integer.valueOf(c.e.sheet_parent_control_dpi_select_app));
    }

    private void O3() {
        D2(this.f36329w2.getCategoryName());
        N3();
        this.f36327i2.setHasStableIds(true);
        ((q1) this.Y).f47522f.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((q1) this.Y).f47522f.setAdapter(this.f36327i2);
        this.f36327i2.k(new l(this));
        a4();
        ((q1) this.Y).f47529m.setOnClickListener(new m(this));
        ((q1) this.Y).f47526j.setOnClickListener(new n(this));
        ((q1) this.Y).f47528l.setManager(getChildFragmentManager());
        ((q1) this.Y).f47528l.setPreSearchViewText(getString(c.k.kid_shield_search_in_category, this.f36329w2.getCategoryName()));
        ((q1) this.Y).f47528l.setSearchViewAdapter(this.f36328v2);
        ((q1) this.Y).f47528l.setTextChangeListener(new o(this));
        ((q1) this.Y).f47528l.setOnQueryTextListener(new a());
        ((q1) this.Y).f47528l.setEmptyActionBtnClickListener(new p(this));
        ((q1) this.Y).f47528l.setSearchViewListener(new b());
        this.f36328v2.s(new q(this));
        ((q1) this.Y).f47528l.L(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String R3() {
        return g.s(((q1) this.Y).f47525i.getText().toString(), ((q1) this.Y).f47521e.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(View view) {
        if (this.V2 == null) {
            this.V2 = new sb.c();
        }
        if (!this.V2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/appblock/DpiFilterSelectAppFragment", "lambda$initView$0", new Object[]{view}))) {
            G3((ProfileAppMetadata) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(View view) {
        if (this.V2 == null) {
            this.V2 = new sb.c();
        }
        if (!this.V2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/appblock/DpiFilterSelectAppFragment", "lambda$initView$1", new Object[]{view}))) {
            E3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3(View view) {
        if (this.V2 == null) {
            this.V2 = new sb.c();
        }
        if (!this.V2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/appblock/DpiFilterSelectAppFragment", "lambda$initView$2", new Object[]{view}))) {
            C3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(View view) {
        if (this.V2 == null) {
            this.V2 = new sb.c();
        }
        if (!this.V2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/appblock/DpiFilterSelectAppFragment", "lambda$initView$3", new Object[]{view}))) {
            com.tplink.libtputility.platform.a.p(requireContext(), com.tplink.apps.feature.parentalcontrols.athome.b.f36135d);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(View view) {
        if (this.V2 == null) {
            this.V2 = new sb.c();
        }
        if (!this.V2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/appblock/DpiFilterSelectAppFragment", "lambda$initView$4", new Object[]{view}))) {
            F3((ProfileAppMetadata) view.getTag());
        }
    }

    public static DpiFilterSelectAppFragment X3(CategoryAndAppBean categoryAndAppBean, ProfileDpiFilterCategory profileDpiFilterCategory) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f36325w3, categoryAndAppBean);
        bundle.putSerializable(E3, profileDpiFilterCategory);
        DpiFilterSelectAppFragment dpiFilterSelectAppFragment = new DpiFilterSelectAppFragment();
        dpiFilterSelectAppFragment.setArguments(bundle);
        return dpiFilterSelectAppFragment;
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: A3 */
    public q1 G2(@NonNull View view, @Nullable Bundle bundle) {
        return q1.a(view);
    }

    /* access modifiers changed from: protected */
    public void B3(ProfileAppMetadata profileAppMetadata) {
        boolean z10;
        String categoryId = profileAppMetadata.getCategoryId();
        String appId = profileAppMetadata.getAppId();
        ProfileDpiFilterCategory K3 = K3();
        if (K3.getCategoryList() == null) {
            K3.setCategoryList(new ArrayList());
        }
        if (K3.getAppList() == null) {
            K3.setAppList(new ArrayList());
        }
        if (K3.getCategoryList().contains(categoryId)) {
            K3.getCategoryList().remove(categoryId);
            K3.getAppList().addAll(this.f36329w2.getAppIdList());
        } else if (!K3.getAppList().contains(appId)) {
            K3.getAppList().add(appId);
            Iterator<String> it2 = this.f36329w2.getAppIdList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = true;
                    break;
                }
                if (!K3.getAppList().contains(it2.next())) {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                K3.getCategoryList().add(categoryId);
                K3.getAppList().removeAll(this.f36329w2.getAppIdList());
                return;
            }
            return;
        }
        K3.getAppList().remove(appId);
    }

    /* access modifiers changed from: protected */
    public void E3() {
        boolean z10;
        ProfileDpiFilterCategory K3 = K3();
        if (K3.getCategoryList() == null) {
            K3.setCategoryList(new ArrayList());
        }
        if (K3.getAppList() == null) {
            K3.setAppList(new ArrayList());
        }
        if (L3() == this.V1.size()) {
            if (this.V1.size() > 0 && K3.getCategoryList().contains(this.f36329w2.getCategoryId())) {
                K3.getCategoryList().remove(this.f36329w2.getCategoryId());
                K3.getAppList().addAll(this.f36329w2.getAppIdList());
            }
            for (ProfileAppMetadata appId : this.V1) {
                K3.getAppList().remove(appId.getAppId());
            }
        } else {
            for (ProfileAppMetadata next : this.V1) {
                if (!K3.getAppList().contains(next.getAppId())) {
                    K3.getAppList().add(next.getAppId());
                }
            }
            Iterator<String> it2 = this.f36329w2.getAppIdList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = true;
                    break;
                }
                if (!K3.getAppList().contains(it2.next())) {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                K3.getCategoryList().add(this.f36329w2.getCategoryId());
                K3.getAppList().removeAll(this.f36329w2.getAppIdList());
            }
        }
        this.f36327i2.o(this.f36330x2.getCategoryList(), this.f36330x2.getAppList());
        a4();
        Z3((String) null);
        this.f36328v2.u(this.f36326b2, this.f36330x2.getCategoryList(), this.f36330x2.getAppList());
    }

    /* access modifiers changed from: protected */
    public void G3(ProfileAppMetadata profileAppMetadata) {
        if (profileAppMetadata != null && this.f36329w2 != null) {
            B3(profileAppMetadata);
            this.f36327i2.o(this.f36330x2.getCategoryList(), this.f36330x2.getAppList());
            a4();
            Z3((String) null);
            this.f36328v2.u(this.f36326b2, this.f36330x2.getCategoryList(), this.f36330x2.getAppList());
        }
    }

    /* access modifiers changed from: protected */
    public void J3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f36329w2 = (CategoryAndAppBean) arguments.getSerializable(f36325w3);
            ProfileDpiFilterCategory profileDpiFilterCategory = (ProfileDpiFilterCategory) arguments.getSerializable(E3);
            ProfileDpiFilterCategory profileDpiFilterCategory2 = new ProfileDpiFilterCategory(new ArrayList(), new ArrayList());
            if (!(profileDpiFilterCategory == null || profileDpiFilterCategory.getCategoryList() == null || profileDpiFilterCategory2.getCategoryList() == null)) {
                profileDpiFilterCategory2.getCategoryList().addAll(profileDpiFilterCategory.getCategoryList());
            }
            if (!(profileDpiFilterCategory == null || profileDpiFilterCategory.getAppList() == null || profileDpiFilterCategory2.getAppList() == null)) {
                profileDpiFilterCategory2.getAppList().addAll(profileDpiFilterCategory.getAppList());
            }
            this.f36330x2 = profileDpiFilterCategory2;
        }
        this.f36331y2 = false;
        b4();
        Z3((String) null);
    }

    public void L1(@NonNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        super.L1(view, bundle);
        J3();
        O3();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        M3();
    }

    /* access modifiers changed from: protected */
    public int L3() {
        ProfileDpiFilterCategory K3 = K3();
        if (K3.getCategoryList() != null && K3.getCategoryList().contains(this.f36329w2.getCategoryId())) {
            return this.f36329w2.getAppList().size();
        }
        ArrayList arrayList = new ArrayList();
        if (K3.getAppList() != null) {
            arrayList.addAll(K3.getAppList());
        }
        arrayList.retainAll(this.f36329w2.getAppIdList());
        return arrayList.size();
    }

    /* access modifiers changed from: protected */
    public void N3() {
        this.f36327i2 = new d0(this.V1, this.f36330x2.getCategoryList(), this.f36330x2.getAppList());
        b0 b0Var = new b0(this.f36326b2, this.f36330x2.getCategoryList(), this.f36330x2.getAppList(), false);
        this.f36328v2 = b0Var;
        b0Var.setHasStableIds(true);
    }

    /* access modifiers changed from: protected */
    public boolean P3(ProfileAppMetadata profileAppMetadata) {
        String categoryId = profileAppMetadata.getCategoryId();
        String appId = profileAppMetadata.getAppId();
        boolean z10 = false;
        if (K3() == null) {
            return false;
        }
        if (K3().getCategoryList() != null) {
            z10 = K3().getCategoryList().contains(categoryId);
        }
        return K3().getAppList() != null ? z10 | K3().getAppList().contains(appId) : z10;
    }

    /* access modifiers changed from: protected */
    public boolean Q3(ProfileAppMetadata profileAppMetadata) {
        return K3().getAppList() != null && K3().getAppList().contains(profileAppMetadata.getAppId());
    }

    public void Y3(c cVar) {
        this.O2 = cVar;
    }

    /* access modifiers changed from: protected */
    public void Z3(String str) {
        this.f36326b2.clear();
        ArrayList arrayList = new ArrayList();
        for (ProfileAppMetadata next : this.f36329w2.getAppList()) {
            if (str == null || next.getLocalizeAppName() == null || next.getLocalizeAppName().toLowerCase().contains(str.toLowerCase())) {
                if (P3(next)) {
                    this.f36326b2.add(next);
                } else {
                    arrayList.add(next);
                }
            }
        }
        this.f36326b2.addAll(arrayList);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0040, code lost:
        if (L3() == r7.V1.size()) goto L_0x0042;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a4() {
        /*
            r7 = this;
            boolean r0 = r7.f36331y2
            r1 = 0
            if (r0 == 0) goto L_0x0058
            T r0 = r7.Y
            g8.q1 r0 = (g8.q1) r0
            android.widget.TextView r0 = r0.f47525i
            r0.setVisibility(r1)
            r7.D3()
            T r0 = r7.Y
            g8.q1 r0 = (g8.q1) r0
            android.widget.ImageButton r0 = r0.f47526j
            int r1 = com.tplink.apps.design.c.f.mp_svg_app_filtered_select_highlight
            r0.setImageResource(r1)
            T r0 = r7.Y
            g8.q1 r0 = (g8.q1) r0
            android.widget.ImageButton r0 = r0.f47526j
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.h.mp_hs_parent_control_app_filter_hide_selected_label
            java.lang.String r1 = r7.getString(r1)
            r0.setContentDescription(r1)
            T r0 = r7.Y
            g8.q1 r0 = (g8.q1) r0
            android.widget.TextView r0 = r0.f47521e
            int r1 = com.tplink.apps.feature.parentalcontrols.athome.c.h.family_care_owner_blocked
            r0.setText(r1)
            int r0 = r7.L3()
            java.util.List<com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata> r1 = r7.V1
            int r1 = r1.size()
            if (r0 != r1) goto L_0x004b
        L_0x0042:
            T r0 = r7.Y
            g8.q1 r0 = (g8.q1) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f47529m
            int r1 = com.tplink.apps.design.c.k.m6_automation_add_new_task_trigger_deselect_all
            goto L_0x0053
        L_0x004b:
            T r0 = r7.Y
            g8.q1 r0 = (g8.q1) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f47529m
            int r1 = com.tplink.apps.design.c.k.m6_automation_add_new_task_trigger_select_all
        L_0x0053:
            r0.setText(r1)
            goto L_0x0132
        L_0x0058:
            T r0 = r7.Y
            g8.q1 r0 = (g8.q1) r0
            android.widget.TextView r0 = r0.f47525i
            r2 = 8
            r0.setVisibility(r2)
            r7.D3()
            T r0 = r7.Y
            g8.q1 r0 = (g8.q1) r0
            android.widget.ImageButton r0 = r0.f47526j
            int r2 = com.tplink.apps.design.c.f.mp_svg_app_filtered_select
            r0.setImageResource(r2)
            T r0 = r7.Y
            g8.q1 r0 = (g8.q1) r0
            android.widget.ImageButton r0 = r0.f47526j
            int r2 = com.tplink.apps.feature.parentalcontrols.athome.c.h.mp_hs_parent_control_app_filter_show_selected_label
            java.lang.String r2 = r7.getString(r2)
            r0.setContentDescription(r2)
            int r0 = r7.L3()
            com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean r2 = r7.f36329w2
            java.util.List r2 = r2.getAppList()
            int r2 = r2.size()
            r3 = 1
            if (r0 != r2) goto L_0x00e7
            com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean r0 = r7.f36329w2
            java.util.List r0 = r0.getAppList()
            int r0 = r0.size()
            if (r0 <= r3) goto L_0x00c0
            T r0 = r7.Y
            g8.q1 r0 = (g8.q1) r0
            android.widget.TextView r0 = r0.f47521e
            android.content.Context r2 = r7.requireContext()
            int r4 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_apps_blocked
            java.lang.Object[] r3 = new java.lang.Object[r3]
            com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean r5 = r7.f36329w2
            java.util.List r5 = r5.getAppList()
            int r5 = r5.size()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r3[r1] = r5
            java.lang.String r1 = r2.getString(r4, r3)
            goto L_0x00e2
        L_0x00c0:
            T r0 = r7.Y
            g8.q1 r0 = (g8.q1) r0
            android.widget.TextView r0 = r0.f47521e
            android.content.Context r2 = r7.requireContext()
            int r4 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_1_app_blocked
            java.lang.Object[] r3 = new java.lang.Object[r3]
            com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean r5 = r7.f36329w2
            java.util.List r5 = r5.getAppList()
            int r5 = r5.size()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r3[r1] = r5
            java.lang.String r1 = r2.getString(r4, r3)
        L_0x00e2:
            r0.setText(r1)
            goto L_0x0042
        L_0x00e7:
            com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean r0 = r7.f36329w2
            java.util.List r0 = r0.getAppList()
            int r0 = r0.size()
            if (r0 != r3) goto L_0x010a
            android.content.Context r0 = r7.requireContext()
            int r2 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_part_of_app_blocked
            java.lang.Object[] r3 = new java.lang.Object[r3]
            int r4 = r7.L3()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3[r1] = r4
            java.lang.String r0 = r0.getString(r2, r3)
            goto L_0x0127
        L_0x010a:
            android.content.Context r2 = r7.requireContext()
            int r4 = com.tplink.apps.feature.parentalcontrols.athome.c.h.parent_control_part_of_apps_blocked
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]
            int r6 = r7.L3()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5[r1] = r6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5[r3] = r0
            java.lang.String r0 = r2.getString(r4, r5)
        L_0x0127:
            T r1 = r7.Y
            g8.q1 r1 = (g8.q1) r1
            android.widget.TextView r1 = r1.f47521e
            r1.setText(r0)
            goto L_0x004b
        L_0x0132:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.appblock.DpiFilterSelectAppFragment.a4():void");
    }

    /* access modifiers changed from: protected */
    public void b4() {
        Collections.sort(this.f36329w2.getAppList());
        this.V1.clear();
        if (this.f36330x2.getCategoryList() == null || !this.f36330x2.getCategoryList().contains(this.f36329w2.getCategoryId())) {
            ArrayList arrayList = new ArrayList();
            for (ProfileAppMetadata next : this.f36329w2.getAppList()) {
                if (Q3(next)) {
                    this.V1.add(next);
                } else {
                    arrayList.add(next);
                }
            }
            if (!this.f36331y2) {
                this.V1.addAll(arrayList);
                return;
            }
            return;
        }
        this.V1.addAll(this.f36329w2.getAppList());
    }

    public void dismiss() {
        H3();
        super.dismiss();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
    }
}

package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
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

public class DpiLimitsSelectAppFragment extends BaseMvvmModalSheet<q1> {
    protected static final String E3 = "ProfileDpiAppLimitRule";

    /* renamed from: w3  reason: collision with root package name */
    protected static final String f36387w3 = "DpiBlockListByCategoryBean";
    private c O2;
    protected final List<ProfileAppMetadata> V1 = new ArrayList();
    private sb.c V2;

    /* renamed from: b2  reason: collision with root package name */
    protected final List<ProfileAppMetadata> f36388b2 = new ArrayList();

    /* renamed from: i2  reason: collision with root package name */
    protected d0 f36389i2;

    /* renamed from: v2  reason: collision with root package name */
    protected b0 f36390v2;

    /* renamed from: w2  reason: collision with root package name */
    protected CategoryAndAppBean f36391w2;

    /* renamed from: x2  reason: collision with root package name */
    protected ProfileDpiAppLimitRule f36392x2;

    /* renamed from: y2  reason: collision with root package name */
    protected boolean f36393y2 = false;

    class a implements TPMaterialSearchView.f {
        a() {
        }

        public boolean onQueryTextChange(String str) {
            return false;
        }

        public boolean onQueryTextSubmit(String str) {
            List<Fragment> I0 = DpiLimitsSelectAppFragment.this.getChildFragmentManager().I0();
            if (I0.isEmpty() || I0.get(0) == null || I0.get(0).getView() == null) {
                return true;
            }
            d.m(DpiLimitsSelectAppFragment.this.requireContext(), I0.get(0).getView().getWindowToken());
            return true;
        }
    }

    class b implements TPMaterialSearchView.g {
        b() {
        }

        public void a() {
            DpiLimitsSelectAppFragment dpiLimitsSelectAppFragment = DpiLimitsSelectAppFragment.this;
            if (dpiLimitsSelectAppFragment.f36393y2) {
                dpiLimitsSelectAppFragment.D3();
            }
        }

        public void b() {
        }
    }

    public interface c {
        void a(ProfileDpiAppLimitRule profileDpiAppLimitRule);
    }

    /* access modifiers changed from: private */
    public void D3() {
        this.f36393y2 = !this.f36393y2;
        b4();
        this.f36389i2.n(this.V1);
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

    private void E3() {
        if (((q1) this.Y).f47525i.getVisibility() == 0) {
            ((q1) this.Y).f47527k.setFocusable(true);
            ((q1) this.Y).f47527k.setFocusableInTouchMode(true);
            ((q1) this.Y).f47527k.setImportantForAccessibility(1);
            ((q1) this.Y).f47521e.setFocusable(false);
            ((q1) this.Y).f47521e.setFocusableInTouchMode(false);
            ((q1) this.Y).f47521e.setImportantForAccessibility(2);
            g.g(((q1) this.Y).f47527k).r(new x(this));
            return;
        }
        ((q1) this.Y).f47521e.setFocusable(true);
        ((q1) this.Y).f47521e.setFocusableInTouchMode(true);
        ((q1) this.Y).f47521e.setImportantForAccessibility(1);
        ((q1) this.Y).f47527k.setFocusable(false);
        ((q1) this.Y).f47527k.setFocusableInTouchMode(false);
        ((q1) this.Y).f47527k.setImportantForAccessibility(2);
    }

    private void G3(ProfileAppMetadata profileAppMetadata) {
        if (profileAppMetadata != null && this.f36391w2 != null) {
            C3(profileAppMetadata);
            int i10 = 0;
            this.f36393y2 = false;
            b4();
            this.f36390v2.w(this.f36392x2.getCategoryList(), this.f36392x2.getAppList());
            this.f36389i2.m(this.V1, this.f36392x2.getCategoryList(), this.f36392x2.getAppList());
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

    private void I3() {
        c cVar = this.O2;
        if (cVar != null) {
            cVar.a(this.f36392x2);
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public void J3(String str) {
        Z3(str);
        this.f36390v2.v(this.f36388b2);
    }

    private void N3() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        h2(bool);
        u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(c.k.talkback_back));
        o2((Integer) null);
        b2(new y(this));
        S1(Integer.valueOf(c.e.sheet_parent_control_dpi_select_app));
    }

    private void O3() {
        D2(this.f36391w2.getCategoryName());
        M3();
        this.f36389i2.setHasStableIds(true);
        ((q1) this.Y).f47522f.setAdapter(this.f36389i2);
        ((q1) this.Y).f47522f.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.f36389i2.k(new z(this));
        a4();
        ((q1) this.Y).f47529m.setOnClickListener(new a0(this));
        ((q1) this.Y).f47526j.setOnClickListener(new b0(this));
        ((q1) this.Y).f47528l.setManager(getChildFragmentManager());
        ((q1) this.Y).f47528l.setPreSearchViewText(getString(c.k.kid_shield_search_in_category, this.f36391w2.getCategoryName()));
        ((q1) this.Y).f47528l.setSearchViewAdapter(this.f36390v2);
        ((q1) this.Y).f47528l.setTextChangeListener(new c0(this));
        ((q1) this.Y).f47528l.setOnQueryTextListener(new a());
        ((q1) this.Y).f47528l.setSearchViewListener(new b());
        ((q1) this.Y).f47528l.setEmptyActionBtnClickListener(new d0(this));
        this.f36390v2.s(new e0(this));
        ((q1) this.Y).f47528l.L(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Q3() {
        return g.s(((q1) this.Y).f47525i.getText().toString(), ((q1) this.Y).f47521e.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(TPModalBottomSheet tPModalBottomSheet) {
        I3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(View view) {
        if (this.V2 == null) {
            this.V2 = new sb.c();
        }
        if (!this.V2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiLimitsSelectAppFragment", "lambda$initView$1", new Object[]{view}))) {
            H3((ProfileAppMetadata) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(View view) {
        if (this.V2 == null) {
            this.V2 = new sb.c();
        }
        if (!this.V2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiLimitsSelectAppFragment", "lambda$initView$2", new Object[]{view}))) {
            F3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3(View view) {
        if (this.V2 == null) {
            this.V2 = new sb.c();
        }
        if (!this.V2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiLimitsSelectAppFragment", "lambda$initView$3", new Object[]{view}))) {
            D3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V3(View view) {
        if (this.V2 == null) {
            this.V2 = new sb.c();
        }
        if (!this.V2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiLimitsSelectAppFragment", "lambda$initView$4", new Object[]{view}))) {
            com.tplink.libtputility.platform.a.p(requireContext(), com.tplink.apps.feature.parentalcontrols.athome.b.f36135d);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(View view) {
        if (this.V2 == null) {
            this.V2 = new sb.c();
        }
        if (!this.V2.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/applimit/DpiLimitsSelectAppFragment", "lambda$initView$5", new Object[]{view}))) {
            G3((ProfileAppMetadata) view.getTag());
        }
    }

    public static DpiLimitsSelectAppFragment X3(CategoryAndAppBean categoryAndAppBean, ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f36387w3, categoryAndAppBean);
        bundle.putSerializable(E3, profileDpiAppLimitRule);
        DpiLimitsSelectAppFragment dpiLimitsSelectAppFragment = new DpiLimitsSelectAppFragment();
        dpiLimitsSelectAppFragment.setArguments(bundle);
        return dpiLimitsSelectAppFragment;
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: B3 */
    public q1 G2(@NonNull View view, @Nullable Bundle bundle) {
        return q1.a(view);
    }

    /* access modifiers changed from: protected */
    public void C3(ProfileAppMetadata profileAppMetadata) {
        boolean z10;
        String categoryId = profileAppMetadata.getCategoryId();
        String appId = profileAppMetadata.getAppId();
        if (this.f36392x2.getCategoryList() == null) {
            this.f36392x2.setCategoryList(new ArrayList());
        }
        if (this.f36392x2.getAppList() == null) {
            this.f36392x2.setAppList(new ArrayList());
        }
        if (this.f36392x2.getCategoryList().contains(categoryId)) {
            this.f36392x2.getCategoryList().remove(categoryId);
            this.f36392x2.getAppList().addAll(this.f36391w2.getAppIdList());
        } else if (!this.f36392x2.getAppList().contains(appId)) {
            this.f36392x2.getAppList().add(appId);
            Iterator<String> it2 = this.f36391w2.getAppIdList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = true;
                    break;
                }
                if (!this.f36392x2.getAppList().contains(it2.next())) {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                this.f36392x2.getCategoryList().add(categoryId);
                this.f36392x2.getAppList().removeAll(this.f36391w2.getAppIdList());
                return;
            }
            return;
        }
        this.f36392x2.getAppList().remove(appId);
    }

    /* access modifiers changed from: protected */
    public void F3() {
        boolean z10;
        if (this.f36392x2.getCategoryList() == null) {
            this.f36392x2.setCategoryList(new ArrayList());
        }
        if (this.f36392x2.getAppList() == null) {
            this.f36392x2.setAppList(new ArrayList());
        }
        if (L3() == this.V1.size()) {
            if (this.V1.size() > 0 && this.f36392x2.getCategoryList().contains(this.f36391w2.getCategoryId())) {
                this.f36392x2.getCategoryList().remove(this.f36391w2.getCategoryId());
                this.f36392x2.getAppList().addAll(this.f36391w2.getAppIdList());
            }
            for (ProfileAppMetadata appId : this.V1) {
                this.f36392x2.getAppList().remove(appId.getAppId());
            }
        } else {
            for (ProfileAppMetadata next : this.V1) {
                if (!this.f36392x2.getAppList().contains(next.getAppId())) {
                    this.f36392x2.getAppList().add(next.getAppId());
                }
            }
            Iterator<String> it2 = this.f36391w2.getAppIdList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = true;
                    break;
                }
                if (!this.f36392x2.getAppList().contains(it2.next())) {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                this.f36392x2.getCategoryList().add(this.f36391w2.getCategoryId());
                this.f36392x2.getAppList().removeAll(this.f36391w2.getAppIdList());
            }
        }
        this.f36389i2.o(this.f36392x2.getCategoryList(), this.f36392x2.getAppList());
        a4();
        Z3((String) null);
        this.f36390v2.u(this.f36388b2, this.f36392x2.getCategoryList(), this.f36392x2.getAppList());
    }

    /* access modifiers changed from: protected */
    public void H3(ProfileAppMetadata profileAppMetadata) {
        if (profileAppMetadata != null && this.f36391w2 != null) {
            C3(profileAppMetadata);
            this.f36389i2.o(this.f36392x2.getCategoryList(), this.f36392x2.getAppList());
            a4();
            Z3((String) null);
            this.f36390v2.u(this.f36388b2, this.f36392x2.getCategoryList(), this.f36392x2.getAppList());
        }
    }

    /* access modifiers changed from: protected */
    public void K3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f36391w2 = (CategoryAndAppBean) arguments.getSerializable(f36387w3);
            this.f36392x2 = new ProfileDpiAppLimitRule((ProfileDpiAppLimitRule) arguments.getSerializable(E3));
        }
        this.f36393y2 = false;
        b4();
        Z3((String) null);
    }

    public void L1(@NonNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        super.L1(view, bundle);
        O3();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        K3();
        N3();
    }

    /* access modifiers changed from: protected */
    public int L3() {
        List arrayList;
        if (this.f36392x2.getCategoryList() == null || !this.f36392x2.getCategoryList().contains(this.f36391w2.getCategoryId())) {
            arrayList = new ArrayList();
            if (this.f36392x2.getAppList() != null) {
                arrayList.addAll(this.f36392x2.getAppList());
            }
            arrayList.retainAll(this.f36391w2.getAppIdList());
        } else {
            arrayList = this.f36391w2.getAppList();
        }
        return arrayList.size();
    }

    /* access modifiers changed from: protected */
    public void M3() {
        this.f36389i2 = new d0(this.V1, this.f36392x2.getCategoryList(), this.f36392x2.getAppList());
        b0 b0Var = new b0(this.f36388b2, this.f36392x2.getCategoryList(), this.f36392x2.getAppList(), false);
        this.f36390v2 = b0Var;
        b0Var.setHasStableIds(true);
    }

    /* access modifiers changed from: protected */
    public boolean P3() {
        return this.f36392x2.getCategoryList() != null && this.f36392x2.getCategoryList().contains(this.f36391w2.getCategoryId());
    }

    public void Y3(c cVar) {
        this.O2 = cVar;
    }

    /* access modifiers changed from: protected */
    public void Z3(String str) {
        this.f36388b2.clear();
        ArrayList arrayList = new ArrayList();
        for (ProfileAppMetadata next : this.f36391w2.getAppList()) {
            if (str == null || next.getLocalizeAppName() == null || next.getLocalizeAppName().toLowerCase().contains(str.toLowerCase())) {
                if (next.isAppSelect(this.f36392x2)) {
                    this.f36388b2.add(next);
                } else {
                    arrayList.add(next);
                }
            }
        }
        this.f36388b2.addAll(arrayList);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0040, code lost:
        if (L3() == r7.V1.size()) goto L_0x0097;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a4() {
        /*
            r7 = this;
            boolean r0 = r7.f36393y2
            r1 = 0
            if (r0 == 0) goto L_0x004c
            T r0 = r7.Y
            g8.q1 r0 = (g8.q1) r0
            android.widget.TextView r0 = r0.f47525i
            r0.setVisibility(r1)
            r7.E3()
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
            int r1 = com.tplink.apps.design.c.k.talkback_selected
            r0.setText(r1)
            int r0 = r7.L3()
            java.util.List<com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata> r1 = r7.V1
            int r1 = r1.size()
            if (r0 != r1) goto L_0x0043
            goto L_0x0097
        L_0x0043:
            T r0 = r7.Y
            g8.q1 r0 = (g8.q1) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f47529m
            int r1 = com.tplink.apps.design.c.k.m6_automation_add_new_task_trigger_select_all
            goto L_0x009f
        L_0x004c:
            T r0 = r7.Y
            g8.q1 r0 = (g8.q1) r0
            android.widget.TextView r0 = r0.f47525i
            r2 = 8
            r0.setVisibility(r2)
            r7.E3()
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
            com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean r2 = r7.f36391w2
            java.util.List r2 = r2.getAppList()
            int r2 = r2.size()
            if (r0 != r2) goto L_0x00a3
            T r0 = r7.Y
            g8.q1 r0 = (g8.q1) r0
            android.widget.TextView r0 = r0.f47521e
            android.content.Context r1 = r7.requireContext()
            int r2 = com.tplink.apps.design.c.k.parent_control_all_apps_selected
            java.lang.String r1 = r1.getString(r2)
            r0.setText(r1)
        L_0x0097:
            T r0 = r7.Y
            g8.q1 r0 = (g8.q1) r0
            com.tplink.design.button.TPUnderlineButton r0 = r0.f47529m
            int r1 = com.tplink.apps.design.c.k.m6_automation_add_new_task_trigger_deselect_all
        L_0x009f:
            r0.setText(r1)
            goto L_0x00ef
        L_0x00a3:
            com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean r0 = r7.f36391w2
            java.util.List r0 = r0.getAppList()
            int r0 = r0.size()
            r2 = 1
            if (r0 != r2) goto L_0x00c7
            android.content.Context r0 = r7.requireContext()
            int r3 = com.tplink.apps.design.c.k.parent_control_part_of_app_selected
            java.lang.Object[] r2 = new java.lang.Object[r2]
            int r4 = r7.L3()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r2[r1] = r4
            java.lang.String r0 = r0.getString(r3, r2)
            goto L_0x00e4
        L_0x00c7:
            android.content.Context r3 = r7.requireContext()
            int r4 = com.tplink.apps.design.c.k.parent_control_part_of_apps_selected
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]
            int r6 = r7.L3()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5[r1] = r6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5[r2] = r0
            java.lang.String r0 = r3.getString(r4, r5)
        L_0x00e4:
            T r1 = r7.Y
            g8.q1 r1 = (g8.q1) r1
            android.widget.TextView r1 = r1.f47521e
            r1.setText(r0)
            goto L_0x0043
        L_0x00ef:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiLimitsSelectAppFragment.a4():void");
    }

    /* access modifiers changed from: protected */
    public void b4() {
        Collections.sort(this.f36391w2.getAppList());
        this.V1.clear();
        if (P3()) {
            this.V1.addAll(this.f36391w2.getAppList());
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ProfileAppMetadata next : this.f36391w2.getAppList()) {
            if (this.f36392x2.getAppList() == null || !this.f36392x2.getAppList().contains(next.getAppId())) {
                arrayList.add(next);
            } else {
                this.V1.add(next);
            }
        }
        if (!this.f36393y2) {
            this.V1.addAll(arrayList);
        }
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        I3();
        return true;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
    }
}

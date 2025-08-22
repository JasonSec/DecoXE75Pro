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
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.b0;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.d0;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import g8.q1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import pb.b;

@AndroidEntryPoint
public class DpiAllowSelectAppFragment extends k0<q1, AtHomeProfileDetailViewModel> {
    protected static final String P7 = "DpiBlockListByCategoryBean";
    protected static final String P9 = "isModify";
    protected static final String S7 = "AppAllowBean";
    protected b0 E3;
    protected ProfileDpiAppAllow E4;
    protected boolean G5 = false;
    private sb.c G6;
    protected CategoryAndAppBean M3;
    protected ProfileDpiAppAllow M4;
    private c M5;
    protected final List<ProfileAppMetadata> O2 = new ArrayList();
    protected boolean S4 = false;
    protected final List<ProfileAppMetadata> V2 = new ArrayList();

    /* renamed from: w3  reason: collision with root package name */
    protected d0 f36259w3;

    class a implements TPMaterialSearchView.f {
        a() {
        }

        public boolean onQueryTextChange(String str) {
            return false;
        }

        public boolean onQueryTextSubmit(String str) {
            List<Fragment> I0 = DpiAllowSelectAppFragment.this.getChildFragmentManager().I0();
            if (I0.isEmpty() || I0.get(0) == null || I0.get(0).getView() == null) {
                return true;
            }
            d.m(DpiAllowSelectAppFragment.this.requireContext(), I0.get(0).getView().getWindowToken());
            return true;
        }
    }

    class b implements TPMaterialSearchView.g {
        b() {
        }

        public void a() {
            DpiAllowSelectAppFragment dpiAllowSelectAppFragment = DpiAllowSelectAppFragment.this;
            if (dpiAllowSelectAppFragment.S4) {
                dpiAllowSelectAppFragment.U3();
            }
        }

        public void b() {
        }
    }

    public interface c {
        void a(ProfileDpiAppAllow profileDpiAppAllow);
    }

    /* access modifiers changed from: private */
    public void U3() {
        this.S4 = !this.S4;
        A4();
        this.f36259w3.n(this.O2);
        z4();
        int i10 = 0;
        ((q1) this.Y).f47524h.setVisibility(this.O2.isEmpty() ? 0 : 8);
        ((q1) this.Y).f47520d.setVisibility(this.O2.isEmpty() ? 8 : 0);
        TPUnderlineButton tPUnderlineButton = ((q1) this.Y).f47529m;
        if (this.O2.isEmpty()) {
            i10 = 8;
        }
        tPUnderlineButton.setVisibility(i10);
    }

    private void V3() {
        if (((q1) this.Y).f47525i.getVisibility() == 0) {
            ((q1) this.Y).f47527k.setFocusable(true);
            ((q1) this.Y).f47527k.setFocusableInTouchMode(true);
            ((q1) this.Y).f47527k.setImportantForAccessibility(1);
            ((q1) this.Y).f47521e.setFocusable(false);
            ((q1) this.Y).f47521e.setFocusableInTouchMode(false);
            ((q1) this.Y).f47521e.setImportantForAccessibility(2);
            g.g(((q1) this.Y).f47527k).r(new j(this));
            return;
        }
        ((q1) this.Y).f47521e.setFocusable(true);
        ((q1) this.Y).f47521e.setFocusableInTouchMode(true);
        ((q1) this.Y).f47521e.setImportantForAccessibility(1);
        ((q1) this.Y).f47527k.setFocusable(false);
        ((q1) this.Y).f47527k.setFocusableInTouchMode(false);
        ((q1) this.Y).f47527k.setImportantForAccessibility(2);
    }

    private void Y3(ProfileAppMetadata profileAppMetadata) {
        if (profileAppMetadata != null && this.M3 != null) {
            T3(profileAppMetadata);
            int i10 = 0;
            this.S4 = false;
            A4();
            this.E3.w(this.E4.getCategoryList(), this.E4.getAppList());
            this.f36259w3.m(this.O2, this.E4.getCategoryList(), this.E4.getAppList());
            z4();
            ((q1) this.Y).f47524h.setVisibility(this.O2.isEmpty() ? 0 : 8);
            ((q1) this.Y).f47520d.setVisibility(this.O2.isEmpty() ? 8 : 0);
            TPUnderlineButton tPUnderlineButton = ((q1) this.Y).f47529m;
            if (this.O2.isEmpty()) {
                i10 = 8;
            }
            tPUnderlineButton.setVisibility(i10);
            X3();
        }
    }

    private void a4() {
        if (this.G5 && !((AtHomeProfileDetailViewModel) this.V1).m()) {
            w3(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_ALWAYS_ALLOWED);
        } else if (!this.G5) {
            c cVar = this.M5;
            if (cVar != null) {
                cVar.a(this.E4);
            }
            dismiss();
        } else if (c4() == 0) {
            new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog_Error).m(c.h.parent_control_dpi_delete_item_tip).B(c.k.common_continue_anyway, new k(this)).r(c.k.common_cancel, (DialogInterface.OnClickListener) null).O();
        } else {
            u4();
        }
    }

    /* access modifiers changed from: private */
    public void b4(String str) {
        y4(str);
        this.E3.v(this.V2);
    }

    private void f4() {
        TPModalBottomSheet.c cVar;
        Y1(this.G5 ? TPModalBottomSheet.ScreenType.NO_TITLE_FULL_SCREEN : TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        if (this.G5) {
            h2(bool);
            u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
            q2(Integer.valueOf(c.k.talkback_back));
            o2(Integer.valueOf(c.k.common_save));
            V1(new b(this));
            cVar = new c(this);
        } else {
            u2(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
            q2(Integer.valueOf(c.k.talkback_back));
            cVar = new d(this);
        }
        b2(cVar);
        S1(Integer.valueOf(c.e.sheet_parent_control_dpi_select_app));
    }

    private boolean g4(List<String> list, List<String> list2) {
        List<String> categoryList = this.M4.getCategoryList();
        List<String> appList = this.M4.getAppList();
        if (categoryList != null) {
            Collections.sort(categoryList);
        }
        if (appList != null) {
            Collections.sort(appList);
        }
        Collections.sort(list);
        Collections.sort(list2);
        return d.o(categoryList, list) || d.o(appList, list2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String i4() {
        return g.s(((q1) this.Y).f47525i.getText().toString(), ((q1) this.Y).f47521e.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(DialogInterface dialogInterface, int i10) {
        u4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k4(DialogInterface dialogInterface, int i10) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l4(TPModalBottomSheet tPModalBottomSheet) {
        a4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m4(TPModalBottomSheet tPModalBottomSheet) {
        d4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n4(TPModalBottomSheet tPModalBottomSheet) {
        a4();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4(View view) {
        if (this.G6 == null) {
            this.G6 = new sb.c();
        }
        if (!this.G6.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/alwaysallowed/DpiAllowSelectAppFragment", "lambda$initView$3", new Object[]{view}))) {
            Z3((ProfileAppMetadata) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p4(View view) {
        if (this.G6 == null) {
            this.G6 = new sb.c();
        }
        if (!this.G6.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/alwaysallowed/DpiAllowSelectAppFragment", "lambda$initView$4", new Object[]{view}))) {
            W3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q4(View view) {
        if (this.G6 == null) {
            this.G6 = new sb.c();
        }
        if (!this.G6.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/alwaysallowed/DpiAllowSelectAppFragment", "lambda$initView$5", new Object[]{view}))) {
            U3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r4(View view) {
        if (this.G6 == null) {
            this.G6 = new sb.c();
        }
        if (!this.G6.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/alwaysallowed/DpiAllowSelectAppFragment", "lambda$initView$6", new Object[]{view}))) {
            com.tplink.libtputility.platform.a.p(requireContext(), com.tplink.apps.feature.parentalcontrols.athome.b.f36135d);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s4(View view) {
        if (this.G6 == null) {
            this.G6 = new sb.c();
        }
        if (!this.G6.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/athome/view/appmanagement/alwaysallowed/DpiAllowSelectAppFragment", "lambda$initView$7", new Object[]{view}))) {
            Y3((ProfileAppMetadata) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(Boolean bool) {
        com.tplink.design.dialog.b.d();
        if (bool == null || !bool.booleanValue()) {
            d.v(getDialog(), getString(c.k.common_failed_to_save_changes, getString(c.h.kid_shield_always_allowed_title)));
            return;
        }
        c cVar = this.M5;
        if (cVar != null) {
            cVar.a(this.E4);
        }
        dismiss();
    }

    public static DpiAllowSelectAppFragment v4(CategoryAndAppBean categoryAndAppBean, ProfileDpiAppAllow profileDpiAppAllow) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(P7, categoryAndAppBean);
        bundle.putSerializable(S7, profileDpiAppAllow);
        bundle.putBoolean(P9, false);
        DpiAllowSelectAppFragment dpiAllowSelectAppFragment = new DpiAllowSelectAppFragment();
        dpiAllowSelectAppFragment.setArguments(bundle);
        return dpiAllowSelectAppFragment;
    }

    public static DpiAllowSelectAppFragment w4(CategoryAndAppBean categoryAndAppBean, ProfileDpiAppAllow profileDpiAppAllow, String str) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(P7, categoryAndAppBean);
        bundle.putSerializable(S7, profileDpiAppAllow);
        bundle.putBoolean(P9, true);
        bundle.putString(AtHomeBaseActivity.S, str);
        DpiAllowSelectAppFragment dpiAllowSelectAppFragment = new DpiAllowSelectAppFragment();
        dpiAllowSelectAppFragment.setArguments(bundle);
        return dpiAllowSelectAppFragment;
    }

    /* access modifiers changed from: protected */
    public void A4() {
        Collections.sort(this.M3.getAppList());
        this.O2.clear();
        if (this.E4.getCategoryList() == null || !this.E4.getCategoryList().contains(this.M3.getCategoryId())) {
            ArrayList arrayList = new ArrayList();
            for (ProfileAppMetadata next : this.M3.getAppList()) {
                if (this.E4.getAppList() == null || !this.E4.getAppList().contains(next.getAppId())) {
                    arrayList.add(next);
                } else {
                    this.O2.add(next);
                }
            }
            if (!this.S4) {
                this.O2.addAll(arrayList);
                return;
            }
            return;
        }
        this.O2.addAll(this.M3.getAppList());
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            boolean z10 = arguments.getBoolean(P9);
            this.G5 = z10;
            if (z10) {
                this.f36482b2 = arguments.getString(AtHomeBaseActivity.S);
            }
        }
        f4();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: S3 */
    public q1 G2(@NonNull View view, @Nullable Bundle bundle) {
        return q1.a(view);
    }

    /* access modifiers changed from: protected */
    public void T3(ProfileAppMetadata profileAppMetadata) {
        boolean z10;
        String categoryId = profileAppMetadata.getCategoryId();
        String appId = profileAppMetadata.getAppId();
        if (this.E4.getCategoryList() == null) {
            this.E4.setCategoryList(new ArrayList());
        }
        if (this.E4.getAppList() == null) {
            this.E4.setAppList(new ArrayList());
        }
        if (this.E4.getCategoryList().contains(categoryId)) {
            this.E4.getCategoryList().remove(categoryId);
            this.E4.getAppList().addAll(this.M3.getAppIdList());
        } else if (!this.E4.getAppList().contains(appId)) {
            this.E4.getAppList().add(appId);
            Iterator<String> it2 = this.M3.getAppIdList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = true;
                    break;
                }
                if (!this.E4.getAppList().contains(it2.next())) {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                this.E4.getCategoryList().add(categoryId);
                this.E4.getAppList().removeAll(this.M3.getAppIdList());
                return;
            }
            return;
        }
        this.E4.getAppList().remove(appId);
    }

    /* access modifiers changed from: protected */
    public void W3() {
        boolean z10;
        if (this.E4.getCategoryList() == null) {
            this.E4.setCategoryList(new ArrayList());
        }
        if (this.E4.getAppList() == null) {
            this.E4.setAppList(new ArrayList());
        }
        if (c4() == this.O2.size()) {
            if (this.O2.size() > 0 && this.E4.getCategoryList().contains(this.M3.getCategoryId())) {
                this.E4.getCategoryList().remove(this.M3.getCategoryId());
                this.E4.getAppList().addAll(this.M3.getAppIdList());
            }
            for (ProfileAppMetadata appId : this.O2) {
                this.E4.getAppList().remove(appId.getAppId());
            }
        } else {
            for (ProfileAppMetadata next : this.O2) {
                if (!this.E4.getAppList().contains(next.getAppId())) {
                    this.E4.getAppList().add(next.getAppId());
                }
            }
            Iterator<String> it2 = this.M3.getAppIdList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z10 = true;
                    break;
                }
                if (!this.E4.getAppList().contains(it2.next())) {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                this.E4.getCategoryList().add(this.M3.getCategoryId());
                this.E4.getAppList().removeAll(this.M3.getAppIdList());
            }
        }
        this.f36259w3.o(this.E4.getCategoryList(), this.E4.getAppList());
        z4();
        y4((String) null);
        this.E3.u(this.V2, this.E4.getCategoryList(), this.E4.getAppList());
        X3();
    }

    /* access modifiers changed from: protected */
    public void X3() {
        if (this.G5) {
            h2(Boolean.valueOf(g4(this.E4.getCategoryList(), this.E4.getAppList())));
        }
    }

    /* access modifiers changed from: protected */
    public void Z3(ProfileAppMetadata profileAppMetadata) {
        if (profileAppMetadata != null && this.M3 != null) {
            T3(profileAppMetadata);
            this.f36259w3.o(this.E4.getCategoryList(), this.E4.getAppList());
            z4();
            y4((String) null);
            this.E3.u(this.V2, this.E4.getCategoryList(), this.E4.getAppList());
            X3();
        }
    }

    /* access modifiers changed from: protected */
    public int c4() {
        List arrayList;
        if (this.E4.getCategoryList() == null || !this.E4.getCategoryList().contains(this.M3.getCategoryId())) {
            arrayList = new ArrayList();
            if (this.E4.getAppList() != null) {
                arrayList.addAll(this.E4.getAppList());
            }
            arrayList.retainAll(this.M3.getAppIdList());
        } else {
            arrayList = this.M3.getAppList();
        }
        return arrayList.size();
    }

    /* access modifiers changed from: protected */
    public void d4() {
        if (g4(this.E4.getCategoryList(), this.E4.getAppList())) {
            new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).m(c.h.parent_control_discard_change_message).r(c.h.parent_control_discard, new m(this)).B(c.h.parent_control_keep_editing, (DialogInterface.OnClickListener) null).O();
        } else {
            dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void e4() {
        this.f36259w3 = new d0(this.O2, this.E4.getCategoryList(), this.E4.getAppList());
        b0 b0Var = new b0(this.V2, this.E4.getCategoryList(), this.E4.getAppList(), false);
        this.E3 = b0Var;
        b0Var.setHasStableIds(true);
    }

    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    /* access modifiers changed from: protected */
    public boolean h4(ProfileAppMetadata profileAppMetadata) {
        String categoryId = profileAppMetadata.getCategoryId();
        String appId = profileAppMetadata.getAppId();
        ProfileDpiAppAllow profileDpiAppAllow = this.E4;
        boolean z10 = false;
        if (profileDpiAppAllow == null) {
            return false;
        }
        if (profileDpiAppAllow.getCategoryList() != null) {
            z10 = this.E4.getCategoryList().contains(categoryId);
        }
        return this.E4.getAppList() != null ? z10 | this.E4.getAppList().contains(appId) : z10;
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        if (this.G5) {
            d4();
            return true;
        }
        a4();
        return true;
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
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.M3 = (CategoryAndAppBean) arguments.getSerializable(P7);
            ProfileDpiAppAllow profileDpiAppAllow = (ProfileDpiAppAllow) arguments.getSerializable(S7);
            this.E4 = new ProfileDpiAppAllow(new ArrayList(), new ArrayList());
            this.M4 = new ProfileDpiAppAllow(new ArrayList(), new ArrayList());
            if (!(profileDpiAppAllow == null || profileDpiAppAllow.getCategoryList() == null)) {
                List<String> categoryList = this.E4.getCategoryList();
                Objects.requireNonNull(categoryList);
                categoryList.addAll(profileDpiAppAllow.getCategoryList());
                List<String> categoryList2 = this.M4.getCategoryList();
                Objects.requireNonNull(categoryList2);
                categoryList2.addAll(profileDpiAppAllow.getCategoryList());
            }
            if (!(profileDpiAppAllow == null || profileDpiAppAllow.getAppList() == null)) {
                List<String> appList = this.E4.getAppList();
                Objects.requireNonNull(appList);
                appList.addAll(profileDpiAppAllow.getAppList());
                List<String> appList2 = this.M4.getAppList();
                Objects.requireNonNull(appList2);
                appList2.addAll(profileDpiAppAllow.getAppList());
            }
        }
        this.S4 = false;
        A4();
        y4((String) null);
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> u3() {
        return AtHomeProfileDetailViewModel.class;
    }

    /* access modifiers changed from: protected */
    public void u4() {
        ProfileDpiAppAllow profileDpiAppAllow = new ProfileDpiAppAllow();
        List<String> categoryList = this.E4.getCategoryList();
        List<String> appList = this.E4.getAppList();
        profileDpiAppAllow.setCategoryList(categoryList);
        profileDpiAppAllow.setAppList(appList);
        ((AtHomeProfileDetailViewModel) this.V1).F3(this.f36482b2, profileDpiAppAllow);
        com.tplink.design.dialog.b.l(requireContext());
    }

    /* access modifiers changed from: protected */
    public a1 v3() {
        return getParentFragment() != null ? getParentFragment() : super.v3();
    }

    /* access modifiers changed from: protected */
    public void x3() {
        D2(this.M3.getCategoryName());
        e4();
        ((q1) this.Y).f47522f.setAdapter(this.f36259w3);
        this.f36259w3.k(new a(this));
        z4();
        ((q1) this.Y).f47529m.setOnClickListener(new e(this));
        ((q1) this.Y).f47526j.setOnClickListener(new f(this));
        ((q1) this.Y).f47528l.setManager(getChildFragmentManager());
        ((q1) this.Y).f47528l.setPreSearchViewText(getString(c.k.kid_shield_search_in_category, this.M3.getCategoryName()));
        ((q1) this.Y).f47528l.setSearchViewAdapter(this.E3);
        ((q1) this.Y).f47528l.setTextChangeListener(new g(this));
        ((q1) this.Y).f47528l.setOnQueryTextListener(new a());
        ((q1) this.Y).f47528l.setSearchViewListener(new b());
        ((q1) this.Y).f47528l.setEmptyActionBtnClickListener(new h(this));
        this.E3.s(new i(this));
        X3();
        ((q1) this.Y).f47528l.L(true);
    }

    public void x4(c cVar) {
        this.M5 = cVar;
    }

    /* access modifiers changed from: protected */
    public void y4(String str) {
        this.V2.clear();
        ArrayList arrayList = new ArrayList();
        for (ProfileAppMetadata next : this.M3.getAppList()) {
            if (str == null || next.getLocalizeAppName() == null || next.getLocalizeAppName().toLowerCase().contains(str.toLowerCase())) {
                if (h4(next)) {
                    this.V2.add(next);
                } else {
                    arrayList.add(next);
                }
            }
        }
        this.V2.addAll(arrayList);
    }

    /* access modifiers changed from: protected */
    public void z3() {
        ((AtHomeProfileDetailViewModel) this.V1).a0().j(this, new l(this));
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0040, code lost:
        if (c4() == r7.O2.size()) goto L_0x0097;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void z4() {
        /*
            r7 = this;
            boolean r0 = r7.S4
            r1 = 0
            if (r0 == 0) goto L_0x004c
            T r0 = r7.Y
            g8.q1 r0 = (g8.q1) r0
            android.widget.TextView r0 = r0.f47525i
            r0.setVisibility(r1)
            r7.V3()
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
            int r0 = r7.c4()
            java.util.List<com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata> r1 = r7.O2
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
            r7.V3()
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
            int r0 = r7.c4()
            com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean r2 = r7.M3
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
            com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean r0 = r7.M3
            java.util.List r0 = r0.getAppList()
            int r0 = r0.size()
            r2 = 1
            if (r0 != r2) goto L_0x00c7
            android.content.Context r0 = r7.requireContext()
            int r3 = com.tplink.apps.design.c.k.parent_control_part_of_app_selected
            java.lang.Object[] r2 = new java.lang.Object[r2]
            int r4 = r7.c4()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r2[r1] = r4
            java.lang.String r0 = r0.getString(r3, r2)
            goto L_0x00e4
        L_0x00c7:
            android.content.Context r3 = r7.requireContext()
            int r4 = com.tplink.apps.design.c.k.parent_control_part_of_apps_selected
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]
            int r6 = r7.c4()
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.alwaysallowed.DpiAllowSelectAppFragment.z4():void");
    }
}

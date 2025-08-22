package com.tplink.apps.feature.parentalcontrols.scaffold.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.core.view.d0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.w0;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.AtHomeProfileFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.ParentControlProfileUpdateFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.family.ParentControlFamilyTimeGuideFragment;
import com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeProfileSettingFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.OnTheGoProfileFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.apps.feature.parentalcontrols.scaffold.c;
import com.tplink.apps.feature.parentalcontrols.scaffold.viewmodel.ParentControlAviraScaffoldViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.design.util.accessibility.g;
import com.tplink.nbu.bean.kidshield.ServiceVersionInfo;
import com.tplink.tpm5.component.account.iac.bean.IAMPageId;
import dagger.hilt.android.AndroidEntryPoint;
import i8.z;
import j8.b;
import j8.e;
import java.util.ArrayList;
import java.util.List;
import pb.b;
import sb.c;

@AndroidEntryPoint
public class ParentalControlAviraScaffoldFragment extends a<b> {

    /* renamed from: s  reason: collision with root package name */
    private static final String f38205s = "CREATE_PROFILE_AT_HOME";

    /* renamed from: t  reason: collision with root package name */
    private static final String f38206t = "CREATE_PROFILE_ON_THE_GO";

    /* renamed from: u  reason: collision with root package name */
    private static final String f38207u = "CREATE_FAMILY_TIME";

    /* renamed from: v  reason: collision with root package name */
    private static final String f38208v = "widget_create_profile_dialog";

    /* renamed from: o  reason: collision with root package name */
    private ParentControlAviraScaffoldViewModel f38209o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f38210p = false;

    /* renamed from: q  reason: collision with root package name */
    private MenuItem f38211q;

    /* renamed from: r  reason: collision with root package name */
    private c f38212r;

    class a extends FragmentStateAdapter {
        a(Fragment fragment) {
            super(fragment);
        }

        @NonNull
        public Fragment g(int i10) {
            return i10 != 1 ? new AtHomeProfileFragment() : new OnTheGoProfileFragment();
        }

        public int getItemCount() {
            return 2;
        }
    }

    private SpannableStringBuilder G1(Context context, int i10, int i11) {
        return com.tplink.apps.extensions.spannable.a.H().y(context, context.getString(i10), i11, B0(b.c.colorPrimary), true);
    }

    private List<n<TPSimplePopupMenuItem, String>> H1() {
        n nVar;
        ArrayList arrayList = new ArrayList();
        if (this.f38209o.M1()) {
            arrayList.add(new n(new TPSimplePopupMenuItem(c.f.at_home_menu_title, c.a.svg_create_profile_home), f38205s));
            nVar = new n(new TPSimplePopupMenuItem(c.f.on_the_go_menu_title, c.a.svg_create_profile_kid), f38206t);
        } else {
            nVar = new n(new TPSimplePopupMenuItem(c.f.parental_control_create_profile, c.a.svg_create_profile), f38205s);
        }
        arrayList.add(nVar);
        if (this.f38209o.J1()) {
            arrayList.add(new n(new TPSimplePopupMenuItem(c.f.parental_control_set_up_family_time, c.a.svg_setup_family_time), f38207u));
        }
        return arrayList;
    }

    private void I1(String str) {
        if (f38205s.equals(str)) {
            M1();
        } else {
            N1();
        }
    }

    private void J1() {
        new ParentControlFamilyTimeGuideFragment().show(getChildFragmentManager(), ParentControlFamilyTimeGuideFragment.class.getName());
    }

    private void L1(@NonNull e eVar, TPModalBottomSheet tPModalBottomSheet) {
        eVar.f48250d.setOnClickListener(new p(this, tPModalBottomSheet));
        eVar.f48248b.setVisibility(this.f38209o.K1() ? 0 : 8);
        if (!this.f38209o.m() && !this.f38209o.K1()) {
            eVar.f48255i.setText(G1(requireContext(), c.f.on_the_go_create_profile, c.b.svg_lock_device));
        }
        eVar.f48255i.setOnClickListener(new e(this, tPModalBottomSheet));
    }

    private void M1() {
        if (!this.f38209o.y0()) {
            K1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_HOMEPAGE);
        } else if (this.f38209o.B1().size() >= this.f38209o.x1()) {
            i2(this.f38209o.x1());
        } else {
            AtHomeProfileSettingFragment.A4((String) null).show(getChildFragmentManager(), AtHomeProfileSettingFragment.class.getName());
        }
    }

    private void N1() {
        if (!this.f38209o.L1() && !this.f38209o.K1()) {
            new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.FULL_SCREEN).h(false).A(c.f.mp_svg_nav_cross).x(c.k.common_close).f(c.d.sheet_parent_control_avira_guide_info_kid).g(new g(this)).L(getParentFragmentManager(), "TPModalBottomSheet");
        } else if (this.f38209o.v1() < this.f38209o.z1()) {
            new OnTheGoProfileCreateFragment().show(getChildFragmentManager(), OnTheGoProfileCreateFragment.class.getName());
        } else {
            i2(this.f38209o.z1());
        }
    }

    /* access modifiers changed from: private */
    public void O1(Boolean bool) {
        if (isAdded() && Boolean.TRUE.equals(bool) && R0()) {
            Class<ParentControlProfileUpdateFragment> cls = ParentControlProfileUpdateFragment.class;
            if (getChildFragmentManager().s0(cls.getSimpleName()) == null) {
                new ParentControlProfileUpdateFragment().show(getChildFragmentManager(), cls.getSimpleName());
                ParentControlAviraScaffoldViewModel parentControlAviraScaffoldViewModel = this.f38209o;
                if (parentControlAviraScaffoldViewModel != null) {
                    parentControlAviraScaffoldViewModel.W1();
                }
            }
        }
    }

    private void P1() {
        ((j8.b) this.f28066b).f48237c.setAdapter(new a(this));
    }

    private void Q1() {
        View g10;
        View g11;
        f2();
        P1();
        T t10 = this.f28066b;
        new d(((j8.b) t10).f48236b, ((j8.b) t10).f48237c, new f()).a();
        TabLayout.g D = ((j8.b) this.f28066b).f48236b.D(0);
        if (D != null && (g10 = D.g()) != null) {
            int i10 = c.b.kid_tab_tv;
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) g10.findViewById(i10);
            int i11 = c.f.at_home_title;
            tPTextViewDrawable.setText(getString(i11));
            tPTextViewDrawable.setContentDescription(getString(i11));
            g.g(tPTextViewDrawable).g();
            TabLayout.g D2 = ((j8.b) this.f28066b).f48236b.D(1);
            if (D2 != null && (g11 = D2.g()) != null) {
                g.g((TPTextViewDrawable) g11.findViewById(i10)).g();
                if (((j8.b) this.f28066b).f48236b.D(0) != null) {
                    ((j8.b) this.f28066b).f48236b.D(0).D(getString(i11));
                    T t11 = this.f28066b;
                    ((j8.b) t11).f48236b.a0(((j8.b) t11).f48236b.D(0));
                }
                if (((j8.b) this.f28066b).f48236b.D(1) != null) {
                    ((j8.b) this.f28066b).f48236b.D(1).D(getString(c.f.on_the_go_title));
                    T t12 = this.f28066b;
                    ((j8.b) t12).f48236b.a0(((j8.b) t12).f48236b.D(1));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (this.f38212r == null) {
            this.f38212r = new sb.c();
        }
        if (!this.f38212r.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/scaffold/view/ParentalControlAviraScaffoldFragment", "lambda$handleAviraGuideView$8", new Object[]{view}))) {
            I1(f38205s);
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(TPModalBottomSheet tPModalBottomSheet, View view) {
        if (this.f38212r == null) {
            this.f38212r = new sb.c();
        }
        if (!this.f38212r.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/scaffold/view/ParentalControlAviraScaffoldFragment", "lambda$handleAviraGuideView$9", new Object[]{view}))) {
            if (this.f38209o.m() || this.f38209o.K1()) {
                I1(f38206t);
            } else {
                g2();
                this.f38209o.X1("CategoryKSPOnboarding", "ActionKSPProfileCreate");
            }
            tPModalBottomSheet.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(View view) {
        if (this.f38212r == null) {
            this.f38212r = new sb.c();
        }
        if (!this.f38212r.b(sb.d.b("com/tplink/apps/feature/parentalcontrols/scaffold/view/ParentalControlAviraScaffoldFragment", "lambda$handleCreateOnTheGoProfile$4", new Object[]{view}))) {
            g2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(TPModalBottomSheet tPModalBottomSheet, View view) {
        z a10 = z.a(view);
        a10.f48202b.setOnClickListener(new h(this));
        tPModalBottomSheet.C0(a10.f48206f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W1(TPModalBottomSheet tPModalBottomSheet, View view) {
        e a10 = e.a(view);
        L1(a10, tPModalBottomSheet);
        g.g(a10.f48251e).t().n("");
        g.g(a10.f48256j).t().n("");
        tPModalBottomSheet.C0(a10.f48249c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(List list, AdapterView adapterView, View view, int i10, long j10) {
        String str = (String) ((n) list.get(i10)).f9453b;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case 873961021:
                if (str.equals(f38206t)) {
                    c10 = 0;
                    break;
                }
                break;
            case 1832258565:
                if (str.equals(f38207u)) {
                    c10 = 1;
                    break;
                }
                break;
            case 2071288690:
                if (str.equals(f38205s)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                I1(f38206t);
                return;
            case 1:
                J1();
                return;
            case 2:
                I1(f38205s);
                return;
            default:
                return;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(Boolean bool) {
        c2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(Integer num) {
        if (num != null) {
            ((j8.b) this.f28066b).f48237c.setCurrentItem(num.intValue());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(ServiceVersionInfo serviceVersionInfo) {
        e2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b2(Boolean bool) {
        f2();
    }

    private void c2() {
        MenuItem menuItem = this.f38211q;
        if (menuItem != null) {
            menuItem.setVisible(this.f38209o.M1());
        }
    }

    /* access modifiers changed from: private */
    public void d2(boolean z10) {
        T t10 = this.f28066b;
        TPConstraintCardView tPConstraintCardView = ((j8.b) t10).f48238d;
        j8.b bVar = (j8.b) t10;
        if (z10) {
            bVar.f48239e.setBackgroundResource(c.a.bitmap_ill_family);
            if (tPConstraintCardView.getChildCount() != 0) {
                tPConstraintCardView.setVisibility(0);
            }
        } else {
            bVar.f48239e.setBackgroundResource(0);
            tPConstraintCardView.setVisibility(8);
        }
        this.f38209o.G1(getString(c.k.unknown_client_name));
    }

    private void e2() {
        View g10;
        TabLayout.g D = ((j8.b) this.f28066b).f48236b.D(1);
        if (D != null && (g10 = D.g()) != null) {
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) g10.findViewById(c.b.kid_tab_tv);
            if (this.f38209o.K1()) {
                tPTextViewDrawable.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, c.b.svg_kid_shield_beta, 0);
                int i10 = c.f.on_the_go_title;
                int i11 = c.h.mp_hs_parent_control_on_the_go_beta_feature;
                tPTextViewDrawable.setContentDescription(g.s(getString(i10), getString(i11)));
                if (((j8.b) this.f28066b).f48236b.D(1) != null && requireContext().getResources().getConfiguration().fontScale > 1.0f) {
                    com.tplink.design.tooltip.c.h(((j8.b) this.f28066b).f48236b.D(1).f25122i, g.s(getString(i10), getString(i11)));
                    return;
                }
                return;
            }
            tPTextViewDrawable.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
        }
    }

    private void f2() {
        ViewPager2 viewPager2;
        ParentControlAviraScaffoldViewModel parentControlAviraScaffoldViewModel = this.f38209o;
        if (parentControlAviraScaffoldViewModel != null) {
            boolean z10 = false;
            if (parentControlAviraScaffoldViewModel.M1()) {
                ((j8.b) this.f28066b).f48236b.setVisibility(0);
                viewPager2 = ((j8.b) this.f28066b).f48237c;
                z10 = true;
            } else {
                ((j8.b) this.f28066b).f48236b.setVisibility(8);
                viewPager2 = ((j8.b) this.f28066b).f48237c;
            }
            viewPager2.setUserInputEnabled(z10);
        }
    }

    private void g2() {
        if (isAdded()) {
            n<String, Bundle> g22 = AtHomeBaseActivity.g2(this.f38209o.T(), "");
            U0((String) g22.f9452a, (Bundle) g22.f9453b);
        }
    }

    private void h2() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.FULL_SCREEN).h(false).A(c.f.mp_svg_nav_cross).x(c.k.common_close).f(c.C0335c.sheet_parent_control_avira_guide_info).g(new o(this)).L(getChildFragmentManager(), "TPModalBottomSheet");
    }

    private void i2(int i10) {
        new x2.b(requireContext()).n(getString(c.h.family_care_owner_max_allowed, Integer.valueOf(i10))).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void j2() {
        List<n<TPSimplePopupMenuItem, String>> H1 = H1();
        ArrayList arrayList = new ArrayList();
        for (n<TPSimplePopupMenuItem, String> nVar : H1) {
            arrayList.add((TPSimplePopupMenuItem) nVar.f9452a);
        }
        new TPListPopupWindow(requireContext(), ((j8.b) this.f28066b).f48240f.f22382d.findViewById(c.g.common_add)).k(new TPSimplePopupAdapter(requireContext(), arrayList)).o(new d(this, H1)).m(-getResources().getDimensionPixelSize(b.f.tpds_card_view_margin_horizontal)).l(d0.f9815c).f().a();
    }

    private void k2() {
        this.f38209o.y1().j(this, new i(this));
        this.f38209o.F1().j(this, new j(this));
        this.f38209o.E1().j(this, new k(this));
        this.f38209o.y1().j(this, new l(this));
        this.f38209o.D1().j(getViewLifecycleOwner(), new m(this));
        this.f38209o.C1().j(getViewLifecycleOwner(), new n(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: F1 */
    public j8.b q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        boolean z10 = false;
        T d10 = j8.b.d(layoutInflater, viewGroup, false);
        this.f28066b = d10;
        d10.f48240f.f22382d.setTitle(c.f.m6_setting_setting_parent_control);
        setHasOptionsMenu(true);
        j1(((j8.b) this.f28066b).f48240f.f22382d);
        ((j8.b) this.f28066b).f48240f.f22382d.setNavigationIcon(c.f.mp_svg_nav_drawer);
        if (getArguments() != null && getArguments().getBoolean("widget_create_profile_dialog", false)) {
            z10 = true;
        }
        this.f38210p = z10;
        return (j8.b) this.f28066b;
    }

    /* access modifiers changed from: protected */
    public void K1(String str) {
        n<String, Bundle> h22 = AtHomeBaseActivity.h2(this.f38209o.T(), str);
        U0((String) h22.f9452a, (Bundle) h22.f9453b);
    }

    public boolean b1(Intent intent) {
        boolean z10 = false;
        if (!(intent == null || intent.getExtras() == null || !intent.getExtras().getBoolean("widget_create_profile_dialog", false))) {
            z10 = true;
        }
        this.f38210p = z10;
        return super.b1(intent);
    }

    /* access modifiers changed from: protected */
    public void f1() {
        super.f1();
        if (this.f38209o.M1()) {
            ParentControlAviraScaffoldViewModel parentControlAviraScaffoldViewModel = this.f38209o;
            boolean z10 = true;
            if (((j8.b) this.f28066b).f48236b.getSelectedTabPosition() != 1) {
                z10 = false;
            }
            parentControlAviraScaffoldViewModel.V1(z10);
        }
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        c2();
        f2();
        ParentControlAviraScaffoldViewModel parentControlAviraScaffoldViewModel = this.f38209o;
        if (parentControlAviraScaffoldViewModel != null) {
            parentControlAviraScaffoldViewModel.A1();
            this.f38209o.G1(getString(c.k.unknown_client_name));
        }
        if (this.f38210p) {
            I1(f38205s);
            this.f38210p = false;
            if (getArguments() != null) {
                getArguments().remove("widget_create_profile_dialog");
            }
            if (getParentFragment() != null && getParentFragment().getArguments() != null) {
                getParentFragment().getArguments().remove("widget_create_profile_dialog");
            }
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f38209o = (ParentControlAviraScaffoldViewModel) new w0(this).a(ParentControlAviraScaffoldViewModel.class);
        if (I0() != null) {
            I0().a(((j8.b) this.f28066b).f48238d, IAMPageId.PAGE_HOME_SHIELD);
        }
        k2();
        Q1();
        ((j8.b) this.f28066b).f48240f.f22382d.setNavigationContentDescription((CharSequence) getString(c.f.mp_parent_control_dashboard_network_app_settings));
        g.g(((j8.b) this.f28066b).f48240f.f22382d).t();
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menu.clear();
        menuInflater.inflate(c.d.common_add_help, menu);
        this.f38211q = menu.findItem(c.b.common_help);
        c2();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == c.b.common_add) {
            j2();
            return true;
        } else if (menuItem.getItemId() != c.b.common_help) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            h2();
            return true;
        }
    }
}

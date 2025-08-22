package com.tplink.tpm5.component.antivirus.tm.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.antivirus.tm.adapter.SecurityItemAdapter;
import com.tplink.tpm5.component.antivirus.tm.adapter.j;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityHistoryItemType;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.EnumTMPSecurityModuleStatus;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.SettingModulesStatusBean;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.CategoryOrRuleListResult;
import com.tplink.tpm5.component.antivirus.tm.repository.bo.result.SettingInfoResult;
import com.tplink.tpm5.component.antivirus.tm.viewmodel.k0;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.widget.AppBarStateChangeListener;
import gk.x5;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.d1;
import sb.c;
import sb.d;
import z3.f;

public class SecurityDetailActivity extends BaseActivity {

    /* renamed from: b1  reason: collision with root package name */
    public static final String f59970b1 = "type";
    /* access modifiers changed from: private */
    public x5 Q;
    private k0 S;
    /* access modifiers changed from: private */
    public MenuItem W = null;
    private SecurityItemAdapter X;
    private j Y;
    private c Z;

    class a implements j.b {
        a() {
        }

        public void a() {
            SecurityDetailActivity.this.K1(SecurityInfoSettingActivity.class);
        }

        public void b(int i10) {
            SecurityDetailActivity.this.R2(i10);
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        public void onGlobalLayout() {
            SecurityDetailActivity.this.Q.f86366p.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            SecurityDetailActivity.this.L2();
        }
    }

    private void D2() {
        g.g(this.Q.f86353c).t().r(new r(this));
    }

    private void E2() {
        this.X = new SecurityItemAdapter(this);
        this.Y = new j(this);
        ConcatAdapter concatAdapter = new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[]{this.Y, this.X});
        this.Q.f86357g.setLayoutManager(new LinearLayoutManager(this));
        this.Q.f86357g.setAdapter(concatAdapter);
        this.X.C(new h(this));
        this.Q.f86364n.setOnClickListener(new k(this));
        this.Y.y(new a());
        this.Q.f86352b.e(new AppBarStateChangeListener() {
            public void onStateChanged(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i10) {
                if (SecurityDetailActivity.this.Q.f86357g.isNestedScrollingEnabled()) {
                    float abs = 1.0f - (((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange()));
                    if (abs == 0.0f) {
                        SecurityDetailActivity.this.Q.f86366p.setNavigationIcon((int) R.drawable.mp_svg_nav_arrow_start);
                        if (SecurityDetailActivity.this.W != null) {
                            SecurityDetailActivity.this.W.setIcon(R.drawable.mp_svg_nav_more);
                        }
                        SecurityDetailActivity.this.Q.f86366p.setTitleTextColor(ContextCompat.getColor(SecurityDetailActivity.this, R.color.tpds_text_color_primary));
                        SecurityDetailActivity.this.Q.f86366p.setTitle((int) R.string.home_care_scan_network_security);
                    } else {
                        if (SecurityDetailActivity.this.W != null) {
                            SecurityDetailActivity.this.W.setIcon(R.drawable.mp_svg_nav_more_surface);
                        }
                        SecurityDetailActivity.this.Q.f86366p.setTitle("");
                        SecurityDetailActivity.this.Q.f86366p.setTitleTextColor(ContextCompat.getColor(SecurityDetailActivity.this, R.color.tpds_color_surface));
                        SecurityDetailActivity.this.Q.f86366p.setNavigationIcon((int) R.drawable.mp_svg_nav_arrow_start_surface);
                    }
                    SecurityDetailActivity.this.Q.f86365o.setAlpha(abs);
                    SecurityDetailActivity.this.Q.f86359i.setAlpha(abs);
                }
            }
        });
        this.Q.f86366p.getViewTreeObserver().addOnGlobalLayoutListener(new b());
        this.Q.f86358h.P(new l(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String F2() {
        return g.s(this.Q.f86362l.getText().toString(), this.Q.f86361k.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/antivirus/tm/view/SecurityDetailActivity", "lambda$initView$0", new Object[]{view}))) {
            sk.c.k().v("CategoryButtonClicks", "ActionSecurity", a.c.Y2);
            this.S.i0(true, true, true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(f fVar) {
        this.S.F();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(wf.a aVar, AdapterView adapterView, View view, int i10, long j10) {
        if (aVar != null) {
            M2(i10, aVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(AdapterView adapterView, View view, int i10, long j10) {
        P2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(DialogInterface dialogInterface, int i10) {
        sk.c.k().v("CategoryButtonClicks", a.C0470a.B0, a.c.f59346c3);
        this.S.x();
    }

    /* access modifiers changed from: private */
    public void L2() {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(16843499, typedValue, true);
        int complexToDimensionPixelSize = TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
        float y10 = this.Q.f86366p.getY();
        ((ViewGroup.MarginLayoutParams) this.Q.f86365o.getLayoutParams()).setMargins(0, (int) (((float) complexToDimensionPixelSize) + y10), 0, 0);
        this.Q.f86365o.requestLayout();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.Q.f86355e.getLayoutParams();
        if (y10 != 0.0f) {
            complexToDimensionPixelSize = getResources().getDimensionPixelOffset(R.dimen.tpds_all_dp_16);
        }
        marginLayoutParams.setMargins(0, complexToDimensionPixelSize, 0, 0);
        this.Q.f86355e.requestLayout();
    }

    private void M2(int i10, wf.a aVar) {
        if (i10 == 0) {
            if (this.S.M() && (aVar.j() == EnumTMPSecurityHistoryItemType.BLOCK || aVar.j() == EnumTMPSecurityHistoryItemType.BLOCK_AUC)) {
                if (this.S.L(aVar.a())) {
                    this.S.h0(aVar.a());
                    return;
                } else {
                    this.S.v(aVar.a());
                    return;
                }
            }
        } else if (i10 != 1) {
            return;
        }
        this.S.g0(aVar.f());
    }

    /* access modifiers changed from: private */
    public void N2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/antivirus/tm/view/SecurityDetailActivity", "showBlockOrDeletePopupMenu", new Object[]{view}))) {
            wf.a aVar = (wf.a) view.getTag();
            ArrayList arrayList = new ArrayList();
            if (this.S.M() && (aVar.j() == EnumTMPSecurityHistoryItemType.BLOCK || aVar.j() == EnumTMPSecurityHistoryItemType.BLOCK_AUC)) {
                arrayList.add(this.S.L(aVar.a()) ? new TPSimplePopupMenuItem((int) R.string.common_block, 0) : new TPSimplePopupMenuItem((int) R.string.unblock, 0));
            }
            arrayList.add(new TPSimplePopupMenuItem((int) R.string.common_delete, 0));
            new TPListPopupWindow(this, view).k(new TPSimplePopupAdapter(this, arrayList)).l(d0.f9815c).o(new i(this, aVar)).f().a();
        }
    }

    private void O2() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem((int) R.string.clear_all_threats_records, 0));
        new TPListPopupWindow(this, this.Q.f86366p.findViewById(R.id.common_option_more)).k(new TPSimplePopupAdapter(this, arrayList)).l(d0.f9815c).o(new s(this)).m(-getResources().getDimensionPixelSize(R.dimen.tpds_card_view_margin_horizontal)).f().a();
    }

    private void P2() {
        new x2.b(this).m(R.string.security_history_clear_all_message).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_clear_all, new j(this)).O();
    }

    /* access modifiers changed from: private */
    public void Q2(Boolean bool) {
        if (bool == null) {
            com.tplink.design.dialog.b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            return;
        }
        boolean booleanValue = bool.booleanValue();
        com.tplink.design.dialog.b.d();
        if (!booleanValue) {
            nk.b.D(getString(R.string.common_failed), this.Q.getRoot());
        }
    }

    private void S2() {
        new x2.b(this).m(R.string.security_allow_list_conflict_with_parent_control_tip).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public void T2(Integer num) {
        CoordinatorLayout coordinatorLayout;
        String str;
        if (num == null) {
            com.tplink.design.dialog.b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            return;
        }
        com.tplink.design.dialog.b.d();
        int intValue = num.intValue();
        if (intValue != 0) {
            switch (intValue) {
                case s.a.K0:
                    S2();
                    return;
                case s.a.J0:
                    coordinatorLayout = this.Q.f86360j;
                    str = getString(R.string.security_allow_list_item_exists_tip);
                    break;
                case s.a.I0:
                    coordinatorLayout = this.Q.f86360j;
                    str = getString(R.string.security_whitelist_up_to_max_tip, new Object[]{Integer.valueOf(this.S.I())});
                    break;
                default:
                    nk.b.D(getString(R.string.common_failed), this.Q.getRoot());
                    return;
            }
            TPSnackBar.p(coordinatorLayout, str, (l<? super TPSnackBar.a, d1>) null);
        }
    }

    private void U2() {
        this.S.G();
        this.S.F();
        this.S.E();
        this.S.H().j(this, new m(this));
        this.S.C().j(this, new n(this));
        this.S.D().j(this, new o(this));
        this.S.y().j(this, new p(this));
        this.S.J().j(this, new q(this));
    }

    /* access modifiers changed from: private */
    public void V2(Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            SecurityItemAdapter securityItemAdapter = this.X;
            securityItemAdapter.B(securityItemAdapter.o(), this.S.A(), this.S.B());
        }
    }

    private void W2(SettingInfoResult settingInfoResult, boolean z10, boolean z11, boolean z12) {
        int i10;
        TextView textView;
        TextView textView2;
        String str;
        if (!z10 || !z11 || !z12) {
            this.Q.f86362l.setText(R.string.network_security_at_risk);
            this.Q.f86364n.setVisibility(0);
            if (z10 || z11 || z12) {
                this.Q.f86363m.setImageResource(R.mipmap.ic_security_shield_limited);
                this.Q.f86359i.setBackgroundResource(R.drawable.mp_shape_rect_enable_bg);
                this.Q.f86359i.setBackgroundResourceHighContrast(R.drawable.mp_color_primary_high_contrast_bg);
                textView = this.Q.f86361k;
                i10 = R.string.network_antivirus_protection_limited;
            } else {
                this.Q.f86363m.setImageResource(R.mipmap.ic_security_shield_disabled);
                this.Q.f86359i.setBackgroundResource(R.drawable.shape_rect_disabled_bg);
                this.Q.f86359i.setBackgroundResourceHighContrast(R.drawable.shape_rect_disabled_high_contrast_bg);
                textView = this.Q.f86361k;
                i10 = R.string.network_security_protection_disabled;
            }
            textView.setText(i10);
            return;
        }
        if (settingInfoResult.getProtectedDays() > 1) {
            textView2 = this.Q.f86361k;
            str = getString(R.string.network_antivirus_network_be_protected, new Object[]{getString(R.string.home_care_days_unit, new Object[]{String.valueOf(settingInfoResult.getProtectedDays())})});
        } else {
            textView2 = this.Q.f86361k;
            str = getString(R.string.network_antivirus_network_be_protected, new Object[]{getString(R.string.home_care_day_unit, new Object[]{String.valueOf(settingInfoResult.getProtectedDays())})});
        }
        textView2.setText(str);
        this.Q.f86362l.setText(R.string.network_antivirus_network_safe);
        this.Q.f86364n.setVisibility(8);
        this.Q.f86363m.setImageResource(R.mipmap.ic_security_shield_normal);
        this.Q.f86359i.setBackgroundResource(R.drawable.mp_shape_rect_enable_bg);
        this.Q.f86359i.setBackgroundResourceHighContrast(R.drawable.mp_color_primary_high_contrast_bg);
    }

    /* access modifiers changed from: private */
    public void X2(List<wf.a> list) {
        this.Q.f86358h.w();
        boolean z10 = list == null || list.isEmpty();
        if (list == null) {
            list = new ArrayList<>();
        }
        wf.a aVar = new wf.a();
        if (z10) {
            MenuItem menuItem = this.W;
            if (menuItem != null) {
                menuItem.setVisible(false);
            }
            aVar.r(true);
            list.add(aVar);
            this.X.B(list, (CategoryOrRuleListResult) null, (CategoryOrRuleListResult) null);
            return;
        }
        MenuItem menuItem2 = this.W;
        if (menuItem2 != null) {
            menuItem2.setVisible(true);
        }
        if (!list.get(0).l()) {
            aVar.w(true);
            list.add(0, aVar);
        }
        this.X.B(list, this.S.A(), this.S.B());
    }

    /* access modifiers changed from: private */
    public void Y2(SettingInfoResult settingInfoResult) {
        SettingModulesStatusBean modulesStatus;
        if (settingInfoResult != null && (modulesStatus = settingInfoResult.getModulesStatus()) != null) {
            EnumTMPSecurityModuleStatus maliciousSitesBlocking = modulesStatus.getMaliciousSitesBlocking();
            EnumTMPSecurityModuleStatus intrusionPreventionSystem = modulesStatus.getIntrusionPreventionSystem();
            EnumTMPSecurityModuleStatus infectedDevicePreventionBlocking = modulesStatus.getInfectedDevicePreventionBlocking();
            EnumTMPSecurityModuleStatus enumTMPSecurityModuleStatus = EnumTMPSecurityModuleStatus.ENABLE;
            boolean equals = maliciousSitesBlocking.equals(enumTMPSecurityModuleStatus);
            boolean equals2 = intrusionPreventionSystem.equals(enumTMPSecurityModuleStatus);
            boolean equals3 = infectedDevicePreventionBlocking.equals(enumTMPSecurityModuleStatus);
            this.Y.z(equals, equals2, equals3);
            W2(settingInfoResult, equals, equals2, equals3);
        }
    }

    /* access modifiers changed from: package-private */
    public void R2(int i10) {
        FragmentManager B0 = B0();
        Class<SecurityGuideFragment> cls = SecurityGuideFragment.class;
        SecurityGuideFragment securityGuideFragment = (SecurityGuideFragment) B0.G0().a(getClassLoader(), cls.getName());
        Bundle bundle = new Bundle();
        bundle.putInt("type", i10);
        bundle.putBoolean(SecurityGuideFragment.f59974b2, false);
        securityGuideFragment.setArguments(bundle);
        securityGuideFragment.show(B0, cls.getName());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (k0) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(k0.class);
        U2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_more, menu);
        MenuItem findItem = menu.findItem(R.id.common_option_more);
        this.W = findItem;
        findItem.setIcon(R.drawable.mp_svg_nav_more_surface);
        this.W.setVisible(this.X.r());
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_option_more) {
            return super.onOptionsItemSelected(menuItem);
        }
        O2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        x5 c10 = x5.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        E2();
        D2();
    }
}

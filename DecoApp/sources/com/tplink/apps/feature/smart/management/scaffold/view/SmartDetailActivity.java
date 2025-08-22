package com.tplink.apps.feature.smart.management.scaffold.view;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.core.view.d0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f0;
import androidx.lifecycle.w0;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.scaffold.viewmodel.SmartScaffoldViewModel;
import com.tplink.apps.feature.smart.smartaction.shortcut.view.SmartShortcutSettingFragment;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.component.account.iac.bean.IAMPageId;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import pb.b;
import sb.c;
import sb.d;
import v8.k;
import z3.f;

@AndroidEntryPoint
public class SmartDetailActivity extends d<k> {
    private static final String Y = SmartActionMainFragment.class.getName();
    private static final String Z = SmartClientListFragment.class.getName();

    /* renamed from: b1  reason: collision with root package name */
    private static final String f40528b1 = "pag/smart/smart_empty_guide.pag";
    private SmartScaffoldViewModel S;
    private PAGView W;
    private c X;

    class a implements PAGView.PAGViewListener {
        a() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b() {
            ((k) SmartDetailActivity.this.J).f52336k.setBackground((Drawable) null);
        }

        public void onAnimationCancel(PAGView pAGView) {
        }

        public void onAnimationEnd(PAGView pAGView) {
        }

        public void onAnimationRepeat(PAGView pAGView) {
        }

        public void onAnimationStart(PAGView pAGView) {
            SmartDetailActivity.this.z1().postDelayed(new k0(this), 3830);
        }

        public void onAnimationUpdate(PAGView pAGView) {
        }
    }

    private void A2() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem(c.h.mp_iot_smart_guide_popup_menu_add_device, c.d.mp_iot_svg_smart_add_device));
        arrayList.add(new TPSimplePopupMenuItem(c.h.mp_iot_smart_shortcut_add, c.d.mp_iot_svg_smart_add_shortcut));
        arrayList.add(new TPSimplePopupMenuItem(c.h.mp_iot_smart_automation_add, c.d.mp_iot_svg_smart_add_automation));
        new TPListPopupWindow(this, ((k) this.J).f52341p.f22382d.findViewById(c.g.common_add)).k(new TPSimplePopupAdapter(this, arrayList)).l(d0.f9815c).o(new h0(this)).m(-getResources().getDimensionPixelSize(b.f.tpds_card_view_margin_horizontal)).f().a();
    }

    private void B2(boolean z10) {
        ((k) this.J).f52341p.f22380b.setExpanded(!z10);
        ((k) this.J).f52341p.f22382d.setTitle(z10 ? "" : getString(c.k.homecare_network_scanner_type_smart_home));
        ((k) this.J).f52337l.setBackgroundResource(z10 ? c.d.mp_iot_bitmap_bg_smart_empty : c.d.mp_iot_bitmap_ill_smart);
        ((k) this.J).f52330e.setVisibility(z10 ? 0 : 8);
        ((k) this.J).f52334i.setVisibility((!z10 || !this.S.o()) ? 8 : 0);
        ((k) this.J).f52329d.setText(String.format(getString(c.h.mp_iot_smart_add_tips_place_holder), new Object[]{e7.c.b(this)}));
        ((k) this.J).f52336k.setVisibility(z10 ? 0 : 8);
        ((k) this.J).f52335j.setVisibility(z10 ? 8 : 0);
        if (z10 && !this.W.isPlaying()) {
            this.W.play();
            ((k) this.J).f52336k.setBackgroundResource(c.d.mp_iot_bitmap_bg_smart_house);
        }
        if (z10 || ((k) this.J).f52327b.getChildCount() == 0) {
            ((k) this.J).f52327b.setVisibility(8);
        } else {
            ((k) this.J).f52327b.setVisibility(0);
        }
    }

    private void C2(String str) {
        new x2.b(this).n(str).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void D2() {
        F2(Y, new SmartActionMainFragment(), c.e.smart_action_fcv);
    }

    private void E2() {
        F2(Z, new SmartClientListFragment(), c.e.iot_client_fcv);
    }

    private void F2(String str, Fragment fragment, int i10) {
        f0 u10 = B0().u();
        Fragment s02 = B0().s0(str);
        if (s02 == null || !s02.isAdded()) {
            u10.g(i10, fragment, str);
        } else {
            u10.T(s02);
        }
        u10.r();
    }

    private void G2() {
        this.S.k().j(this, new g0(this));
    }

    private void q2() {
        if (this.S.n()) {
            C2(String.format(getString(c.h.mp_iot_smart_automation_and_schedule_max_tip), new Object[]{25}));
            return;
        }
        new Bundle().putString("automation_mode", "automation_mode_create");
        Q1("tplink://modular.platform/feature/iotsmartaction/automation_setting");
        overridePendingTransition(0, 0);
    }

    private void r2() {
        if (this.S.r()) {
            C2(getString(c.h.mp_iot_m6_shortcut_create_normal_max, new Object[]{25}));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(SmartShortcutSettingFragment.S4, SmartShortcutSettingFragment.G5);
        bundle.putString(SmartShortcutSettingFragment.G6, (String) null);
        Q1("tplink://modular.platform/feature/iotsmartaction/shortcut_setting");
        overridePendingTransition(0, 0);
    }

    private void t2() {
        PAGFile i10 = w8.a.i(this, f40528b1);
        PAGView pAGView = new PAGView(this);
        this.W = pAGView;
        pAGView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        ((k) this.J).f52336k.addView(this.W);
        this.W.setComposition(i10);
        this.W.setRepeatCount(1);
        this.W.addListener(new a());
    }

    private void u2() {
        boolean z10 = true;
        g.g(((k) this.J).f52331f).m(true);
        d2(((k) this.J).f52327b, IAMPageId.PAGE_SMART);
        t2();
        ((k) this.J).f52340o.P(new i0(this));
        ((k) this.J).f52328c.setOnClickListener(new j0(this));
        if (!this.S.p() || !this.S.s() || !this.S.m()) {
            z10 = false;
        }
        B2(z10);
        D2();
        E2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(f fVar) {
        z2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(View view) {
        if (this.X == null) {
            this.X = new sb.c();
        }
        if (!this.X.b(d.b("com/tplink/apps/feature/smart/management/scaffold/view/SmartDetailActivity", "lambda$initView$1", new Object[]{view}))) {
            new SmartGuideFragment().show(B0(), SmartGuideFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(AdapterView adapterView, View view, int i10, long j10) {
        if (this.S.o()) {
            onPageReadOnly(((k) this.J).getRoot());
        } else if (i10 == 0) {
            Q1("tplink://modular.platform/feature/iotonboarding/brand_select");
        } else if (i10 == 1) {
            r2();
        } else {
            q2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(Void voidR) {
        B2(this.S.p() && this.S.s() && this.S.m());
        if (this.S.q()) {
            ((k) this.J).f52340o.w();
        }
    }

    private void z2() {
        for (Fragment next : B0().I0()) {
            if (next instanceof SmartBaseFragment) {
                ((SmartBaseFragment) next).o1();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (SmartScaffoldViewModel) new w0(this).a(SmartScaffoldViewModel.class);
        u2();
        G2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_add, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != c.g.common_add) {
            return super.onOptionsItemSelected(menuItem);
        }
        A2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        if (((k) this.J).f52330e.getVisibility() == 0 && !this.W.isPlaying()) {
            this.W.play();
            ((k) this.J).f52336k.setBackgroundResource(c.d.mp_iot_bitmap_bg_smart_house);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: s2 */
    public k t1(@Nullable Bundle bundle) {
        return k.c(getLayoutInflater());
    }
}

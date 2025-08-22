package com.tplink.tpm5.component.more.camerasecurity.view;

import android.os.Bundle;
import android.util.Pair;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.BlockPeriodBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.CameraSecurityBean;
import com.tplink.tpm5.component.more.camerasecurity.repository.bo.TimeIntervalBean;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.e;
import com.tplink.tpm5.component.more.camerasecurity.viewmodel.y;
import gk.o0;
import java.util.ArrayList;
import java.util.List;
import kotlin.d1;
import sb.c;
import sb.d;
import z3.f;

public class CameraSecurityActivity extends BaseActivity {
    private static final int V1 = 4;

    /* renamed from: b2  reason: collision with root package name */
    private static final int f61563b2 = 5;

    /* renamed from: i1  reason: collision with root package name */
    private static final int f61564i1 = 0;

    /* renamed from: v1  reason: collision with root package name */
    private static final int f61565v1 = 1;

    /* renamed from: x1  reason: collision with root package name */
    private static final int f61566x1 = 2;

    /* renamed from: y1  reason: collision with root package name */
    private static final int f61567y1 = 3;
    private int Q = 1;
    private int S = 4;
    private o0 W;
    private e X;
    private y Y;
    private int Z;

    /* renamed from: b1  reason: collision with root package name */
    private c f61568b1;

    private void M2() {
        this.Z = this.X.p();
        this.X.i();
    }

    private Pair<List<Integer>, List<Integer>> N2(BlockPeriodBean blockPeriodBean) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (TimeIntervalBean next : blockPeriodBean.getBlockPeriod()) {
            if (next != null) {
                arrayList.add(Integer.valueOf(next.getFrom()));
                arrayList2.add(Integer.valueOf(next.getTo()));
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(86400);
            arrayList2.add(86400);
        }
        return Pair.create(arrayList, arrayList2);
    }

    private void O2() {
        this.W.f84009e.setClickable(false);
        this.W.f84021q.setClickable(false);
        g.g(this.W.f84011g).r(new p1(this));
        g.g(this.W.f84019o).r(new q1(this));
    }

    private void P2() {
        View.OnClickListener onClickListener;
        View view;
        l2(R.string.camera_security_title);
        this.W.f84029y.P(new e2(this));
        if (!g.q(this)) {
            this.W.f84014j.setOnClickListener(new f2(this));
            view = this.W.f84022r;
            onClickListener = new g2(this);
        } else {
            this.W.f84014j.setOnClickListener(new h2(this));
            this.W.f84007c.setOnClickListener(new i2(this));
            this.W.f84022r.setOnClickListener(new j2(this));
            view = this.W.f84008d;
            onClickListener = new k2(this);
        }
        view.setOnClickListener(onClickListener);
        this.W.f84010f.setOnClickListener(new l2(this));
        this.W.f84013i.setMeshDevice(this.X.n());
        this.W.f84026v.setOnClickListener(new o1(this));
        this.W.f84028x.setMeshDevice(this.X.n());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Q2() {
        return g.s(getString(R.string.mp_iot_quicksetup_switch_three_way_color_orange), getString(R.string.family_care_owner_blocked));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String R2() {
        return g.s(getString(R.string.mp_iot_quicksetup_switch_three_way_color_grey), getString(R.string.common_unblocked));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(f fVar) {
        this.X.k();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        if (this.f61568b1 == null) {
            this.f61568b1 = new c();
        }
        if (!this.f61568b1.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/CameraSecurityActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.Q == 0) {
                n3();
            } else {
                K1(HomeModeActivity.class);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        if (this.f61568b1 == null) {
            this.f61568b1 = new c();
        }
        if (!this.f61568b1.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/CameraSecurityActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.S == 3) {
                o3();
            } else {
                K1(LocalOnlyModeActivity.class);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view) {
        if (this.f61568b1 == null) {
            this.f61568b1 = new c();
        }
        if (!this.f61568b1.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/CameraSecurityActivity", "lambda$initView$3", new Object[]{view}))) {
            n3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(View view) {
        if (this.f61568b1 == null) {
            this.f61568b1 = new c();
        }
        if (!this.f61568b1.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/CameraSecurityActivity", "lambda$initView$4", new Object[]{view}))) {
            K1(HomeModeActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        if (this.f61568b1 == null) {
            this.f61568b1 = new c();
        }
        if (!this.f61568b1.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/CameraSecurityActivity", "lambda$initView$5", new Object[]{view}))) {
            o3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        if (this.f61568b1 == null) {
            this.f61568b1 = new c();
        }
        if (!this.f61568b1.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/CameraSecurityActivity", "lambda$initView$6", new Object[]{view}))) {
            K1(LocalOnlyModeActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(View view) {
        if (this.f61568b1 == null) {
            this.f61568b1 = new c();
        }
        if (!this.f61568b1.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/CameraSecurityActivity", "lambda$initView$7", new Object[]{view}))) {
            p3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        if (this.f61568b1 == null) {
            this.f61568b1 = new c();
        }
        boolean z10 = true;
        if (!this.f61568b1.b(d.b("com/tplink/tpm5/component/more/camerasecurity/view/CameraSecurityActivity", "lambda$initView$8", new Object[]{view}))) {
            e eVar = this.X;
            if (this.S != 5) {
                z10 = false;
            }
            eVar.v(z10);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 b3(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.Q(-1);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(Integer num) {
        boolean z10;
        TPIndeterminateProgressButton tPIndeterminateProgressButton;
        if (num == null) {
            tPIndeterminateProgressButton = this.W.f84026v;
            z10 = true;
        } else {
            z10 = false;
            if (num.intValue() == 0) {
                tPIndeterminateProgressButton = this.W.f84026v;
            } else {
                this.W.f84026v.setInProgress(false);
                TPSnackBar.p(this.W.getRoot(), getString(R.string.advanced_setting_failed), new z1());
                return;
            }
        }
        tPIndeterminateProgressButton.setInProgress(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d3(Void voidR) {
        this.W.f84029y.w();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String e3() {
        return g.t(new String[]{getString(R.string.common_turn_off), getString(R.string.camera_security_local_only_mode)}, Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String f3() {
        return g.t(new String[]{getString(R.string.common_turn_on), getString(R.string.camera_security_local_only_mode)}, Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String g3() {
        return g.s(this.W.f84017m.getText().toString(), this.W.f84018n.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String h3() {
        return getString(R.string.camera_security_add_camera_in_mode);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String i3() {
        return g.s(getString(R.string.camera_security_home_mode), getString(R.string.camera_security_home_mode_description));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String j3() {
        return g.s(this.W.f84025u.getText().toString(), this.W.f84027w.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String k3() {
        return getString(R.string.camera_security_activate_to_view_details);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String l3() {
        return getString(R.string.camera_security_add_camera_in_mode);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String m3() {
        return g.s(getString(R.string.camera_security_local_only_mode), getString(R.string.camera_security_local_only_description));
    }

    private void n3() {
        sk.c.k().u(a.b.f59315t0, a.C0470a.f59217t3);
        new HomeModeGuideFragment().show(B0(), HomeModeGuideFragment.class.getName());
    }

    private void o3() {
        HomeModeAddFragment.H3(1).show(B0(), HomeModeAddFragment.class.getName());
    }

    private void p3() {
        new HomeModeBlockTimeFragment().show(B0(), HomeModeBlockTimeFragment.class.getName());
    }

    private void q3() {
        this.X.l().j(this, new a2(this));
        this.X.j().j(this, new b2(this));
        this.X.o().j(this, new c2(this));
        this.X.m().j(this, new d2(this));
        M2();
    }

    /* access modifiers changed from: private */
    public void r3(k<BlockPeriodBean> kVar) {
        if (kVar != null && kVar.c() != null) {
            this.W.f84012h.h((List) N2(kVar.c()).first, (List) N2(kVar.c()).second, this.Z, this);
        }
    }

    /* access modifiers changed from: private */
    public void s3(k<CameraSecurityBean> kVar) {
        String str;
        com.tplink.design.util.accessibility.d g10;
        gm.a y1Var;
        String str2;
        String str3;
        String str4;
        if (kVar != null && kVar.c() != null) {
            CameraSecurityBean c10 = kVar.c();
            this.Y.y();
            if (c10.isHomeModeOn()) {
                if (c10.isHomeEffective()) {
                    this.Q = 1;
                    TextView textView = this.W.f84018n;
                    if (c10.getHomeMode().getCameraList().size() == 1) {
                        str4 = getString(R.string.camera_security_home_mode_status_unavailable_single);
                    } else {
                        str4 = getString(R.string.camera_security_home_mode_status_unavailable, new Object[]{Integer.valueOf(c10.getHomeMode().getCameraList().size())});
                    }
                    textView.setText(str4);
                    this.W.f84013i.setAccessInternetEnable(false);
                } else if (c10.isHomeModeSetBlockSchedule()) {
                    this.Q = 1;
                    TextView textView2 = this.W.f84018n;
                    if (c10.getHomeMode().getCameraList().size() == 1) {
                        str3 = getString(R.string.camera_security_home_mode_status_available_single);
                    } else {
                        str3 = getString(R.string.camera_security_home_mode_status_available, new Object[]{Integer.valueOf(c10.getHomeMode().getCameraList().size())});
                    }
                    textView2.setText(str3);
                    this.W.f84013i.setAccessInternetEnable(true);
                } else {
                    this.Q = 2;
                    this.W.f84018n.setText(R.string.camera_security_home_mode_status_off);
                    this.W.f84013i.setVisibility(0);
                    this.W.f84013i.setAccessInternetEnable(true);
                    this.W.f84010f.setVisibility(0);
                    this.W.f84015k.setVisibility(8);
                    this.W.f84006b.setVisibility(8);
                    this.W.f84009e.setVisibility(8);
                    this.W.f84016l.setVisibility(8);
                    this.W.f84017m.setVisibility(0);
                    this.W.f84017m.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.mp_svg_arrow_end, 0);
                }
                this.W.f84017m.setVisibility(0);
                this.W.f84013i.setVisibility(0);
                this.W.f84015k.setVisibility(0);
                this.W.f84015k.setText(R.string.camera_security_last_24_hour);
                this.W.f84006b.setVisibility(0);
                this.W.f84016l.setVisibility(8);
                this.W.f84010f.setVisibility(8);
                this.W.f84009e.setVisibility(8);
                this.W.f84017m.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.mp_svg_arrow_end, 0);
            } else {
                this.Q = 0;
                this.W.f84017m.setVisibility(8);
                this.W.f84018n.setText(R.string.camera_security_home_mode);
                this.W.f84015k.setVisibility(0);
                this.W.f84015k.setText(R.string.camera_security_home_mode_description);
                this.W.f84009e.setVisibility(0);
                this.W.f84016l.setVisibility(0);
                this.W.f84010f.setVisibility(8);
                this.W.f84006b.setVisibility(8);
                this.W.f84013i.setVisibility(8);
                this.W.f84017m.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
            }
            if (c10.isLocalOnlyOn() && c10.getLocalOnlyClients() != null && !c10.getLocalOnlyClients().isEmpty()) {
                this.S = 4;
                TextView textView3 = this.W.f84027w;
                if (c10.getLocalOnlyClients().size() == 1) {
                    str2 = getString(R.string.camera_security_home_mode_status_unavailable_single);
                } else {
                    str2 = getString(R.string.camera_security_home_mode_status_unavailable, new Object[]{Integer.valueOf(c10.getLocalOnlyClients().size())});
                }
                textView3.setText(str2);
                this.W.f84025u.setVisibility(0);
                this.W.f84028x.setVisibility(0);
                this.W.f84028x.setAccessInternetEnable(false);
                this.W.f84026v.setVisibility(0);
                this.W.f84026v.setDefaultText((int) R.string.common_turn_off);
                this.W.f84023s.setVisibility(8);
                this.W.f84021q.setVisibility(8);
                this.W.f84024t.setVisibility(8);
                this.W.f84025u.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.mp_svg_arrow_end, 0);
                g10 = g.g(this.W.f84026v);
                y1Var = new n1(this);
            } else if (c10.isLocalOnlyOn() || c10.getLocalOnlyClients() == null || c10.getLocalOnlyClients().isEmpty()) {
                this.S = 3;
                this.W.f84027w.setText(R.string.camera_security_local_only_mode);
                this.W.f84025u.setVisibility(8);
                this.W.f84023s.setVisibility(0);
                this.W.f84024t.setVisibility(0);
                this.W.f84021q.setVisibility(0);
                this.W.f84028x.setVisibility(8);
                this.W.f84026v.setVisibility(8);
                this.W.f84025u.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
                t3();
            } else {
                this.S = 5;
                TextView textView4 = this.W.f84027w;
                if (c10.getLocalOnlyClients().size() == 1) {
                    str = getString(R.string.camera_security_home_mode_status_available_single);
                } else {
                    str = getString(R.string.camera_security_home_mode_status_available, new Object[]{Integer.valueOf(c10.getLocalOnlyClients().size())});
                }
                textView4.setText(str);
                this.W.f84025u.setVisibility(0);
                this.W.f84028x.setVisibility(0);
                this.W.f84028x.setAccessInternetEnable(true);
                this.W.f84026v.setVisibility(0);
                this.W.f84026v.setDefaultText((int) R.string.common_turn_on);
                this.W.f84023s.setVisibility(8);
                this.W.f84021q.setVisibility(8);
                this.W.f84024t.setVisibility(8);
                this.W.f84025u.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, R.drawable.mp_svg_arrow_end, 0);
                g10 = g.g(this.W.f84026v);
                y1Var = new y1(this);
            }
            g10.r(y1Var);
            t3();
        }
    }

    private void t3() {
        gm.a aVar;
        com.tplink.design.util.accessibility.d dVar;
        if (this.W.f84017m.getVisibility() == 0) {
            this.W.f84014j.setImportantForAccessibility(2);
            this.W.f84007c.setImportantForAccessibility(1);
            this.W.f84007c.setFocusable(true);
            this.W.f84007c.setFocusableInTouchMode(true);
            dVar = g.g(this.W.f84007c).g();
            aVar = new r1(this);
        } else {
            this.W.f84014j.setImportantForAccessibility(1);
            this.W.f84007c.setImportantForAccessibility(2);
            this.W.f84007c.setFocusable(false);
            this.W.f84007c.setFocusableInTouchMode(false);
            dVar = g.g(this.W.f84014j).g().h(new s1(this));
            aVar = new t1(this);
        }
        dVar.r(aVar);
        if (this.W.f84025u.getVisibility() == 0) {
            this.W.f84022r.setImportantForAccessibility(2);
            this.W.f84008d.setImportantForAccessibility(1);
            this.W.f84008d.setFocusable(true);
            this.W.f84008d.setFocusableInTouchMode(true);
            g.g(this.W.f84008d).g().r(new u1(this)).h(new v1(this));
            return;
        }
        this.W.f84022r.setImportantForAccessibility(1);
        this.W.f84008d.setImportantForAccessibility(2);
        this.W.f84008d.setFocusable(false);
        this.W.f84008d.setFocusableInTouchMode(false);
        g.g(this.W.f84022r).g().h(new w1(this)).r(new x1(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.X = (e) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(e.class);
        this.Y = (y) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(y.class);
        P2();
        q3();
        this.X.k();
        O2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_help, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_item_help) {
            CameraSecurityHelpFragment.x3(0).show(B0(), CameraSecurityHelpFragment.class.getName());
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        o0 c10 = o0.c(getLayoutInflater());
        this.W = c10;
        setContentView((View) c10.getRoot());
        if (getIntent().getData() != null) {
            sk.c.k().u(a.b.f59315t0, "ActionEntry");
        }
    }
}

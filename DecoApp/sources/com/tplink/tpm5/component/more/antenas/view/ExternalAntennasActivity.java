package com.tplink.tpm5.component.more.antenas.view;

import ai.d;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.more.antenas.repository.bo.AntennaSwitchBean;
import com.tplink.tpm5.component.more.antenas.viewmodel.f;
import com.tplink.tpm5.component.network.device.view.DeviceRebootActivity;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.v2;
import java.util.ArrayList;
import java.util.List;
import nk.b;
import org.jetbrains.annotations.Nullable;
import sb.c;

public class ExternalAntennasActivity extends BaseActivity<v2> {
    private static final String Z = "working_mode_reboot_time";

    /* renamed from: b1  reason: collision with root package name */
    private static final String f61177b1 = "is_working_mode_reboot";

    /* renamed from: i1  reason: collision with root package name */
    private static final String f61178i1 = "reboot_time";
    private f Q;
    private d S;
    private v2 W;
    private MenuItem X = null;
    private c Y;

    private void A2(Integer num) {
        if (this.Q.n()) {
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra(f61177b1, true);
            intent.putExtra(Z, num);
            intent.addFlags(67108864);
            startActivity(intent);
            finish();
        } else {
            Intent intent2 = new Intent(this, DeviceRebootActivity.class);
            intent2.putExtra(f61178i1, num);
            startActivity(intent2);
        }
        this.Q.A(new ArrayList());
    }

    /* access modifiers changed from: private */
    public void B2(Boolean bool) {
        if (bool != null) {
            K2(false);
            if (Boolean.TRUE.equals(bool)) {
                M2();
            } else {
                b.D(getString(R.string.common_failed), this.W.getRoot());
            }
        } else {
            K2(true);
        }
    }

    private void C2() {
        l2(R.string.advanced_notify_antennas_title);
        this.W.f85831e.getActionRadio().setClickable(false);
        this.W.f85829c.setOnClickListener(new c(this));
        this.W.f85829c.getActionRadio().setClickable(false);
        this.W.f85831e.setOnClickListener(new d(this));
        this.W.f85829c.getContent().setSingleLine(false);
        this.W.f85829c.setContentText(getString(R.string.advanced_notify_external_antennas_tip, new Object[]{getString(R.string.common_lte)}));
        this.W.f85829c.getDetail().setOnClickListener(new e(this));
        g.g(this.W.f85829c.getDetail()).g();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/tpm5/component/more/antenas/view/ExternalAntennasActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.Q.o()) {
                onPageReadOnly(this.W.getRoot());
            } else {
                S2(true);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/tpm5/component/more/antenas/view/ExternalAntennasActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.Q.o()) {
                onPageReadOnly(this.W.getRoot());
            } else {
                S2(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(sb.d.b("com/tplink/tpm5/component/more/antenas/view/ExternalAntennasActivity", "lambda$initView$2", new Object[]{view}))) {
            N2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2() {
        O2(this.Q.m());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(List list, boolean z10) {
        this.Q.A(list);
        this.S.m(list, z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(Boolean bool) {
        R2(bool != null && bool.booleanValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(View view) {
        ExtensionsKt.w(this);
    }

    private void K2(boolean z10) {
        MenuItem menuItem = this.X;
        if (menuItem == null) {
            return;
        }
        if (z10) {
            ExtensionsKt.a0(menuItem, true);
            this.W.f85831e.setEnabled(false);
            this.W.f85829c.setEnabled(false);
            return;
        }
        ExtensionsKt.a0(menuItem, false);
        this.W.f85831e.setEnabled(true);
        this.W.f85829c.setEnabled(true);
    }

    /* access modifiers changed from: private */
    public void L2(Integer num) {
        if (num == null) {
            com.tplink.design.dialog.b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            return;
        }
        com.tplink.design.dialog.b.d();
        if (num.intValue() != 1) {
            A2(num);
        } else {
            b.D(getString(R.string.device_aria_reboot_fail), this.W.getRoot());
        }
    }

    private void M2() {
        if (!this.W.f85829c.getActionRadio().isChecked() || !this.Q.q()) {
            O2(this.Q.m());
            return;
        }
        N2();
        this.Q.z(false);
    }

    private void N2() {
        Class<ExternalAntennasInstallGuideFragment> cls = ExternalAntennasInstallGuideFragment.class;
        if (B0().s0(cls.getName()) == null) {
            ExternalAntennasInstallGuideFragment v32 = ExternalAntennasInstallGuideFragment.v3();
            v32.w3(new b(this));
            v32.show(B0(), cls.getName());
        }
    }

    private void O2(List<String> list) {
        if (list != null && !list.isEmpty()) {
            Class<RebootDeviceDialogFragment> cls = RebootDeviceDialogFragment.class;
            if (B0().s0(cls.getName()) == null) {
                RebootDeviceDialogFragment C3 = RebootDeviceDialogFragment.C3(list);
                C3.D3(new f(this));
                C3.show(B0(), cls.getName());
            }
        }
    }

    private void P2() {
        this.Q.k().j(this, new g(this));
        this.Q.i().j(this, new h(this));
        this.Q.j().j(this, new i(this));
        this.S.g().j(this, new j(this));
    }

    /* access modifiers changed from: private */
    public void Q2(AntennaSwitchBean antennaSwitchBean) {
        if (antennaSwitchBean != null) {
            String string = getString(antennaSwitchBean.isEnhanced() ? R.string.common_5g : R.string.common_lte);
            String str = "";
            if (antennaSwitchBean.isOnlySupport5g() && antennaSwitchBean.getSupport5gBand() != null) {
                StringBuilder sb2 = new StringBuilder();
                for (String append : antennaSwitchBean.getSupport5gBand()) {
                    sb2.append(com.tplink.tpm5.component.more.wan.b.K);
                    sb2.append(append);
                }
                sb2.replace(0, 1, str);
                str = getString(R.string.advanced_notify_external_antennas_support_5g_tip);
            }
            this.W.f85829c.getContent().setText(str + getString(R.string.advanced_notify_external_antennas_tip, new Object[]{string}));
            S2(antennaSwitchBean.isEnable());
        }
    }

    private void R2(boolean z10) {
        int i10;
        TextView textView;
        if (this.Q.o()) {
            this.W.f85832f.getRoot().setVisibility(0);
            this.W.f85828b.setVisibility(8);
            return;
        }
        this.W.f85832f.getRoot().setVisibility(8);
        if (this.Q.r()) {
            this.W.f85828b.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.advanced_feature_local_connection_un_support_tdp_ver_hint, getString(R.string.common_update_now), true, b.r(this), b.u(this), new a(this)));
            this.W.f85828b.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        } else {
            if (this.Q.s()) {
                textView = this.W.f85828b;
                i10 = R.string.advanced_notify_antennas_connect_to_wifi_tip;
            } else {
                textView = this.W.f85828b;
                i10 = R.string.manager_permission_tip;
            }
            textView.setText(i10);
        }
        if (z10) {
            this.W.f85828b.setVisibility(8);
            this.W.f85829c.setEnabled(true);
            this.W.f85831e.setEnabled(true);
            return;
        }
        this.W.f85828b.setVisibility(0);
        this.W.f85829c.setEnabled(false);
        this.W.f85831e.setEnabled(false);
    }

    private void S2(boolean z10) {
        if (z10) {
            this.W.f85831e.setActionChecked(false);
            this.W.f85829c.setActionChecked(true);
        } else {
            this.W.f85831e.setActionChecked(true);
            this.W.f85829c.setActionChecked(false);
        }
        y2(O1());
    }

    private void y2(boolean z10) {
        MenuItem menuItem = this.X;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return this.W.f85829c.getActionRadio().isChecked() != this.Q.p();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Q = (f) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(z2());
        this.S = (d) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(d.class);
        C2();
        P2();
        this.Q.h();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        this.X = menu.findItem(R.id.common_save);
        y2(O1());
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            if (this.Q.o()) {
                onPageReadOnly(this.W.getRoot());
            } else {
                this.Q.y(new AntennaSwitchBean(this.W.f85829c.getActionRadio().isChecked()));
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: x2 */
    public v2 t1(@androidx.annotation.Nullable Bundle bundle) {
        v2 c10 = v2.c(getLayoutInflater());
        this.W = c10;
        return c10;
    }

    /* access modifiers changed from: protected */
    public Class<? extends f> z2() {
        return f.class;
    }
}

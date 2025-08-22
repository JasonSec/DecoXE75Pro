package com.tplink.tpm5.component.network.qos.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestBean;
import com.tplink.tpm5.component.more.speedtest.viewmodel.q;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.repository.bo.EnumBandwidthMode;
import com.tplink.tpm5.component.network.qos.viewmodel.y;
import gk.l5;
import gm.l;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import kotlin.d1;
import sb.c;
import sb.d;

public class QosBandwidthSetActivity extends BaseActivity {

    /* renamed from: b2  reason: collision with root package name */
    private static final int f74410b2 = 1024;

    /* renamed from: i2  reason: collision with root package name */
    public static final int f74411i2 = 1048576000;

    /* renamed from: v2  reason: collision with root package name */
    public static final int f74412v2 = 10240000;

    /* renamed from: w2  reason: collision with root package name */
    public static final int f74413w2 = 307200;
    /* access modifiers changed from: private */
    public l5 Q;
    private int S = -1;
    private c V1;
    private int W = -1;
    private long X = 5120;
    private long Y = 10240;
    private boolean Z = false;

    /* renamed from: b1  reason: collision with root package name */
    private boolean f74414b1 = false;

    /* renamed from: i1  reason: collision with root package name */
    private MenuItem f74415i1;

    /* renamed from: v1  reason: collision with root package name */
    private y f74416v1;

    /* renamed from: x1  reason: collision with root package name */
    private q f74417x1;

    /* renamed from: y1  reason: collision with root package name */
    private boolean f74418y1 = true;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            QosBandwidthSetActivity qosBandwidthSetActivity = QosBandwidthSetActivity.this;
            qosBandwidthSetActivity.j3(editable, qosBandwidthSetActivity.Q.f83402h);
            QosBandwidthSetActivity.this.Q.f83402h.setError((CharSequence) null);
            QosBandwidthSetActivity.this.G2();
            QosBandwidthSetActivity.this.Q.f83412r.setVisibility(8);
            QosBandwidthSetActivity.this.h3();
            QosBandwidthSetActivity.this.i3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            QosBandwidthSetActivity qosBandwidthSetActivity = QosBandwidthSetActivity.this;
            qosBandwidthSetActivity.j3(charSequence, qosBandwidthSetActivity.Q.f83402h);
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            QosBandwidthSetActivity qosBandwidthSetActivity = QosBandwidthSetActivity.this;
            qosBandwidthSetActivity.j3(editable, qosBandwidthSetActivity.Q.f83401g);
            QosBandwidthSetActivity.this.Q.f83401g.setError((CharSequence) null);
            QosBandwidthSetActivity.this.Q.f83397c.setVisibility(8);
            QosBandwidthSetActivity.this.G2();
            QosBandwidthSetActivity.this.e3();
            QosBandwidthSetActivity.this.f3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            QosBandwidthSetActivity qosBandwidthSetActivity = QosBandwidthSetActivity.this;
            qosBandwidthSetActivity.j3(charSequence, qosBandwidthSetActivity.Q.f83401g);
        }
    }

    private void F2() {
        for (SpeedTestBean next : this.f74416v1.s()) {
            if (this.X < next.getUploadSpeed()) {
                this.X = next.getUploadSpeed();
            }
            if (this.Y < next.getDownloadSpeed()) {
                this.Y = next.getDownloadSpeed();
            }
        }
    }

    /* access modifiers changed from: private */
    public void G2() {
        MenuItem menuItem = this.f74415i1;
        if (menuItem != null) {
            menuItem.setEnabled(Q2() && O2());
        }
    }

    private long I2(String str) {
        float f10;
        try {
            f10 = Float.parseFloat(str);
        } catch (Exception unused) {
            f10 = 0.0f;
        }
        return (long) (f10 * 1024.0f);
    }

    private void K2() {
        long I2 = I2(this.Q.f83402h.getText().trim());
        long I22 = I2(this.Q.f83401g.getText().trim());
        d3();
        f3();
        g3();
        i3();
        if (R2() && P2()) {
            if (I22 <= this.Y || I2 <= this.X) {
                l3((int) I2, (int) I22);
            } else {
                k3((int) I2, (int) I22);
            }
        }
    }

    private void L2() {
        com.tplink.libtputility.platform.a.p(this, "http://www.speedtest.net/privacy");
    }

    private void M2() {
        t3(this.f74416v1.o());
        if (this.f74416v1.E()) {
            F2();
            this.f74417x1.G();
        }
    }

    private void N2() {
        int i10;
        Group group;
        if (this.f74416v1.E()) {
            this.Q.f83407m.setText(this.f74416v1.u() ? R.string.qos_connectivity_check_tips : R.string.speed_test_empty_tip);
            this.Q.f83408n.setText(this.f74416v1.u() ? R.string.connectivity_check_title : R.string.m6_setting_setting_speedtest);
        }
        this.Q.f83410p.setText(R.string.qos_bandwidth_set_tip);
        this.Q.f83405k.setOnClickListener(new h3(this));
        if (this.f74416v1.A()) {
            group = this.Q.f83406l;
            i10 = 0;
        } else {
            group = this.Q.f83406l;
            i10 = 8;
        }
        group.setVisibility(i10);
        this.Q.f83402h.addTextChangedListener(new a());
        this.Q.f83402h.getEditText().setOnFocusChangeListener(new i3(this));
        this.Q.f83401g.addTextChangedListener(new b());
        this.Q.f83401g.getEditText().setOnFocusChangeListener(new j3(this));
        g.g(this.Q.f83405k).g().r(new k3(this));
    }

    private boolean O2() {
        return !this.Q.f83402h.getText().trim().isEmpty() && !this.Q.f83401g.getText().trim().isEmpty();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x001d, code lost:
        r2 = r4.W;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean P2() {
        /*
            r4 = this;
            gk.l5 r0 = r4.Q
            com.tplink.design.text.TPTextField r0 = r0.f83401g
            java.lang.String r0 = r0.getText()
            java.lang.String r0 = r0.trim()
            long r0 = r4.I2(r0)
            r2 = 1024(0x400, double:5.06E-321)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x0029
            r2 = 1048576000(0x3e800000, double:5.180653787E-315)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L_0x0029
            int r2 = r4.W
            r3 = -1
            if (r2 == r3) goto L_0x0027
            long r2 = (long) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L_0x0029
        L_0x0027:
            r0 = 1
            goto L_0x002a
        L_0x0029:
            r0 = 0
        L_0x002a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.qos.view.QosBandwidthSetActivity.P2():boolean");
    }

    private boolean Q2() {
        return this.f74416v1.z((int) I2(this.Q.f83402h.getText().trim()), (int) I2(this.Q.f83401g.getText().trim()));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x001d, code lost:
        r2 = r4.S;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean R2() {
        /*
            r4 = this;
            gk.l5 r0 = r4.Q
            com.tplink.design.text.TPTextField r0 = r0.f83402h
            java.lang.String r0 = r0.getText()
            java.lang.String r0 = r0.trim()
            long r0 = r4.I2(r0)
            r2 = 1024(0x400, double:5.06E-321)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x0029
            r2 = 1048576000(0x3e800000, double:5.180653787E-315)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L_0x0029
            int r2 = r4.S
            r3 = -1
            if (r2 == r3) goto L_0x0027
            long r2 = (long) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L_0x0029
        L_0x0027:
            r0 = 1
            goto L_0x002a
        L_0x0029:
            r0 = 0
        L_0x002a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.qos.view.QosBandwidthSetActivity.R2():boolean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(View view) {
        if (this.V1 == null) {
            this.V1 = new c();
        }
        if (!this.V1.b(d.b("com/tplink/tpm5/component/network/qos/view/QosBandwidthSetActivity", "lambda$initView$0", new Object[]{view}))) {
            p3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view, boolean z10) {
        if (!z10) {
            g3();
            i3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view, boolean z10) {
        if (!z10) {
            d3();
            f3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String V2() {
        return this.Q.f83408n.getText().toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(int i10, int i11, DialogInterface dialogInterface, int i12) {
        k3(i10, i11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(View view) {
        L2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(DialogInterface dialogInterface, int i10) {
        this.f74417x1.p();
        n3();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(Boolean bool) {
        this.f74418y1 = true;
        MenuItem menuItem = this.f74415i1;
        if (menuItem != null) {
            menuItem.setActionView((View) null);
        }
        if (Boolean.TRUE.equals(bool)) {
            finish();
        } else {
            nk.b.D(getString(R.string.qos_bandwidth_set_fail_alert), this.Q.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(Boolean bool) {
        this.f74414b1 = bool != null && bool.booleanValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(k kVar) {
        if (kVar != null) {
            t3((BandWidthBean) kVar.c());
            G2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(SpeedTestBean speedTestBean) {
        if (speedTestBean != null) {
            u3(speedTestBean);
            G2();
        }
    }

    private void d3() {
        TPTextField tPTextField;
        String string;
        long I2 = I2(this.Q.f83401g.getText().trim());
        if (!this.Q.f83401g.getText().trim().isEmpty()) {
            if (I2 < 1024) {
                tPTextField = this.Q.f83401g;
                string = getString(R.string.network_qos_bandwidth_at_least, new Object[]{1});
            } else {
                int i10 = this.W;
                if (i10 == -1 && I2 > 1048576000) {
                    tPTextField = this.Q.f83401g;
                    string = getString(R.string.qos_bandwidth_max_tips_with_placeholder, new Object[]{mj.a.f87195d + getString(R.string.common_unit_mbps_title)});
                } else if (i10 != -1 && I2 > ((long) i10)) {
                    tPTextField = this.Q.f83401g;
                    string = getString(R.string.qos_bandwidth_max_tips_with_placeholder, new Object[]{(this.W / 1024) + getString(R.string.common_unit_mbps_title)});
                } else {
                    return;
                }
            }
            tPTextField.setError((CharSequence) string);
        }
    }

    /* access modifiers changed from: private */
    public void e3() {
        String str;
        TPTextField tPTextField;
        long I2 = I2(this.Q.f83401g.getText().trim());
        if (!this.Q.f83401g.getText().trim().isEmpty() && I2 > 1024) {
            int i10 = this.W;
            if (i10 == -1 && I2 > 1048576000) {
                tPTextField = this.Q.f83401g;
                str = getString(R.string.qos_bandwidth_max_tips_with_placeholder, new Object[]{mj.a.f87195d + getString(R.string.common_unit_mbps_title)});
            } else if (i10 == -1 || I2 <= ((long) i10)) {
                tPTextField = this.Q.f83401g;
                str = null;
            } else {
                tPTextField = this.Q.f83401g;
                str = getString(R.string.qos_bandwidth_max_tips_with_placeholder, new Object[]{(this.W / 1024) + getString(R.string.common_unit_mbps_title)});
            }
            tPTextField.setError((CharSequence) str);
        }
    }

    /* access modifiers changed from: private */
    public void f3() {
        if (this.Q.f83401g.getError() == null) {
            long I2 = I2(this.Q.f83401g.getText().trim());
            if (I2 > this.Y || I2 < 1024) {
                this.Q.f83397c.setVisibility(8);
                return;
            }
            this.Q.f83398d.setText(R.string.network_qos_min_bandwidth);
            this.Q.f83397c.setVisibility(0);
            this.Q.getRoot().announceForAccessibility(getString(R.string.network_qos_min_bandwidth));
        }
    }

    private void g3() {
        TPTextField tPTextField;
        String string;
        long I2 = I2(this.Q.f83402h.getText().trim());
        if (!this.Q.f83402h.getText().trim().isEmpty()) {
            if (I2 < 1024) {
                tPTextField = this.Q.f83402h;
                string = getString(R.string.network_qos_bandwidth_at_least, new Object[]{1});
            } else {
                int i10 = this.S;
                if (i10 == -1 && I2 > 1048576000) {
                    tPTextField = this.Q.f83402h;
                    string = getString(R.string.qos_bandwidth_max_tips_with_placeholder, new Object[]{mj.a.f87195d + getString(R.string.common_unit_mbps_title)});
                } else if (i10 != -1 && I2 > ((long) i10)) {
                    tPTextField = this.Q.f83402h;
                    string = getString(R.string.qos_bandwidth_max_tips_with_placeholder, new Object[]{(this.S / 1024) + getString(R.string.common_unit_mbps_title)});
                } else {
                    return;
                }
            }
            tPTextField.setError((CharSequence) string);
        }
    }

    /* access modifiers changed from: private */
    public void h3() {
        String str;
        TPTextField tPTextField;
        long I2 = I2(this.Q.f83402h.getText().trim());
        if (!this.Q.f83402h.getText().trim().isEmpty() && I2 > 1024) {
            int i10 = this.S;
            if (i10 == -1 && I2 > 1048576000) {
                tPTextField = this.Q.f83402h;
                str = getString(R.string.qos_bandwidth_max_tips_with_placeholder, new Object[]{mj.a.f87195d + getString(R.string.common_unit_mbps_title)});
            } else if (i10 == -1 || I2 <= ((long) i10)) {
                tPTextField = this.Q.f83402h;
                str = null;
            } else {
                tPTextField = this.Q.f83402h;
                str = getString(R.string.qos_bandwidth_max_tips_with_placeholder, new Object[]{(this.S / 1024) + getString(R.string.common_unit_mbps_title)});
            }
            tPTextField.setError((CharSequence) str);
        }
    }

    /* access modifiers changed from: private */
    public void i3() {
        if (this.Q.f83402h.getError() == null) {
            long I2 = I2(this.Q.f83402h.getText().trim());
            if (I2 > this.X || I2 < 1024) {
                this.Q.f83412r.setVisibility(8);
                return;
            }
            this.Q.f83413s.setText(R.string.network_qos_min_bandwidth);
            this.Q.f83412r.setVisibility(0);
            this.Q.getRoot().announceForAccessibility(getString(R.string.network_qos_min_bandwidth));
        }
    }

    /* access modifiers changed from: private */
    public void j3(CharSequence charSequence, TPTextField tPTextField) {
        if (charSequence != null && charSequence.length() != 0) {
            if (charSequence.toString().contains(com.alibaba.android.arouter.utils.b.f17338h) && charSequence.length() - charSequence.toString().indexOf(46) > 3) {
                charSequence = charSequence.toString().subSequence(0, charSequence.toString().indexOf(46) + 3);
                tPTextField.getEditText().setText(charSequence);
                tPTextField.getEditText().setSelection(tPTextField.getText().length());
            }
            if (com.alibaba.android.arouter.utils.b.f17338h.equals(charSequence.toString().trim())) {
                charSequence = "0" + charSequence;
                tPTextField.getEditText().setText(charSequence);
                tPTextField.getEditText().setSelection(2);
            }
            if (charSequence.toString().startsWith("0") && charSequence.toString().trim().length() > 1 && charSequence.toString().charAt(1) != '.') {
                tPTextField.getEditText().setText(charSequence.subSequence(0, 1));
                tPTextField.getEditText().setSelection(1);
            }
        }
    }

    private void k3(int i10, int i11) {
        com.tplink.libtputility.platform.a.m(this);
        BandWidthBean bandWidthBean = new BandWidthBean();
        bandWidthBean.setEnable(true);
        bandWidthBean.setHasSetBandwidth(true);
        bandWidthBean.setBandwidthMode(EnumBandwidthMode.CUSTOM);
        bandWidthBean.setUpstreamBandwidth(i10);
        bandWidthBean.setDownstreamBandwidth(i11);
        this.f74416v1.P(bandWidthBean);
        this.f74418y1 = false;
        MenuItem menuItem = this.f74415i1;
        if (menuItem != null) {
            menuItem.setActionView(R.layout.tpds_menu_action_view_toolbar_loading);
        }
    }

    private void l3(int i10, int i11) {
        new x2.b(this).m(R.string.network_qos_set_lower_bandwidth_tip).B(R.string.common_continue_anyway, new g3(this, i10, i11)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void m3() {
        TPSnackBar.p(this.Q.getRoot(), getString(R.string.qos_bandwidth_no_internet_message), (l<? super TPSnackBar.a, d1>) null);
    }

    private void n3() {
        this.Z = true;
        startActivity(new Intent(this, QoSSpeedTestContainerActivity.class));
    }

    private void o3() {
        androidx.appcompat.app.c a10 = new x2.b(this).J(R.string.m6_speed_test_privacy_title).n(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.m6_speed_test_privacy_message_v2, getString(R.string.about_item_title_privacy), true, nk.b.r(this), nk.b.u(this), new d3(this))).B(R.string.iot_lights_device_not_compatible_continue_text, new f3(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).d(false).a();
        a10.show();
        TextView textView = (TextView) a10.findViewById(16908299);
        if (textView != null) {
            textView.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        }
    }

    private void p3() {
        if (!this.f74414b1) {
            m3();
        } else if (!this.f74417x1.K()) {
            o3();
        } else {
            n3();
        }
    }

    private void q3() {
        this.f74416v1.n().j(this, new l3(this));
        this.f74416v1.p().j(this, new m3(this));
        this.f74417x1.D().j(this, new n3(this));
        this.f74416v1.q().j(this, new e3(this));
    }

    private void r3(BandWidthBean bandWidthBean) {
        if (bandWidthBean != null && bandWidthBean.isHasSetBandwidth()) {
            this.Q.f83402h.setText(J2(bandWidthBean));
            this.Q.f83401g.setText(H2(bandWidthBean));
            this.Q.f83402h.getEditText().setSelection(this.Q.f83402h.getText().length());
            this.Q.f83401g.getEditText().setSelection(this.Q.f83401g.getText().length());
        }
    }

    private void s3(BandWidthBean bandWidthBean) {
        if (bandWidthBean != null) {
            if (this.f74416v1.v()) {
                bandWidthBean.setUpstreamBandwidthMax(10240000);
                bandWidthBean.setDownstreamBandwidthMax(10240000);
            }
            this.S = bandWidthBean.getUpstreamBandwidthMax() == 0 ? -1 : bandWidthBean.getUpstreamBandwidthMax();
            int downstreamBandwidthMax = bandWidthBean.getDownstreamBandwidthMax() == 0 ? -1 : bandWidthBean.getDownstreamBandwidthMax();
            this.W = downstreamBandwidthMax;
            if (this.S != -1 && downstreamBandwidthMax != -1) {
                this.Q.f83402h.setPlaceholderText(getString(R.string.advanced_vlan_error_range_hint_format, new Object[]{1, Integer.valueOf(this.S / 1024)}));
                this.Q.f83401g.setPlaceholderText(getString(R.string.advanced_vlan_error_range_hint_format, new Object[]{1, Integer.valueOf(this.W / 1024)}));
            }
        }
    }

    private void t3(BandWidthBean bandWidthBean) {
        if (bandWidthBean != null) {
            r3(bandWidthBean);
        }
        s3(bandWidthBean);
    }

    private void u3(SpeedTestBean speedTestBean) {
        if (this.f74416v1.B(speedTestBean) && this.Z) {
            this.Q.f83402h.getEditText().setText(this.f74416v1.t(speedTestBean));
            this.Q.f83401g.getEditText().setText(this.f74416v1.r(speedTestBean));
        }
    }

    public String H2(BandWidthBean bandWidthBean) {
        return bandWidthBean != null ? new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.US)).format((double) (((float) bandWidthBean.getDownstreamBandwidth()) / 1024.0f)) : "";
    }

    public String J2(BandWidthBean bandWidthBean) {
        return bandWidthBean != null ? new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.US)).format((double) (((float) bandWidthBean.getUpstreamBandwidth()) / 1024.0f)) : "";
    }

    public boolean O1() {
        return Q2();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.f74416v1 = (y) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(y.class);
        this.f74417x1 = (q) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(q.class);
        N2();
        M2();
        q3();
    }

    public void onBackPressed() {
        if (this.f74418y1) {
            super.onBackPressed();
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.f74415i1 = findItem;
        findItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            K2();
            return true;
        }
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        l5 c10 = l5.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        l2(R.string.qos_bandwidth_total_bandwidth_title);
    }
}

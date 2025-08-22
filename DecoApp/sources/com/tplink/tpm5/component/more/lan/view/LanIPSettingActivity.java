package com.tplink.tpm5.component.more.lan.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.design.text.TPTextField;
import com.tplink.libtputility.platform.a;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.more.ipreservation.repository.bo.ReservationBean;
import com.tplink.tpm5.component.more.lan.repository.bo.IPv6LanIPBean;
import com.tplink.tpm5.component.more.lan.repository.bo.LanIPBean;
import com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import gk.t3;
import java.util.ArrayList;
import java.util.List;
import mh.p;
import sb.c;
import sb.d;

public class LanIPSettingActivity extends BaseActivity<t3> implements TextWatcher {
    private static final String O2 = "subnetMask";
    private static final String V1 = "255.255.255.0";

    /* renamed from: b2  reason: collision with root package name */
    private static final String f63612b2 = "10.0.0.1";

    /* renamed from: i2  reason: collision with root package name */
    private static final String f63613i2 = "172.16.0.1";

    /* renamed from: v2  reason: collision with root package name */
    private static final String f63614v2 = "192.168.0.1";

    /* renamed from: w2  reason: collision with root package name */
    private static final String f63615w2 = "10.255.255.255";

    /* renamed from: x2  reason: collision with root package name */
    private static final String f63616x2 = "172.31.255.255";

    /* renamed from: y2  reason: collision with root package name */
    private static final String f63617y2 = "192.168.255.255";
    private MenuItem Q;
    private LanIPResult S;
    private IPv4WanBean W;
    private LanIPBean X;
    private IPv6LanIPBean Y = null;
    private CharSequence Z = "";

    /* renamed from: b1  reason: collision with root package name */
    private CharSequence f63618b1 = "";

    /* renamed from: i1  reason: collision with root package name */
    private final List<ReservationBean> f63619i1 = new ArrayList();

    /* renamed from: v1  reason: collision with root package name */
    private p f63620v1;

    /* renamed from: x1  reason: collision with root package name */
    private t3 f63621x1;

    /* renamed from: y1  reason: collision with root package name */
    private c f63622y1;

    private void B2() {
        m2(getString(R.string.advanced_lan_ip_title));
        if (this.f63620v1.v()) {
            this.f63621x1.f85424j.getRoot().setVisibility(0);
            this.f63621x1.f85425k.setOnClickListener(new k(this));
            return;
        }
        this.f63621x1.f85424j.getRoot().setVisibility(8);
        this.f63621x1.f85422h.addTextChangedListener(this);
        if (this.f63621x1.f85422h.getEditText() != null) {
            this.f63621x1.f85422h.getEditText().setOnFocusChangeListener(new p(this));
        }
        this.f63621x1.f85425k.setOnClickListener(new r(this, registerForActivityResult(new b.n(), new q(this))));
    }

    private void D2() {
        MenuItem menuItem = this.Q;
        if (menuItem != null) {
            menuItem.setEnabled(F2());
        }
    }

    private void E2() {
        TPTextField tPTextField;
        int i10;
        if (TextUtils.isEmpty(this.f63621x1.f85422h.getText())) {
            tPTextField = this.f63621x1.f85422h;
            i10 = R.string.advanced_lan_ip_ip_empty;
        } else if (!vd.b.j(this.f63621x1.f85422h.getText())) {
            tPTextField = this.f63621x1.f85422h;
            i10 = R.string.advanced_lan_ip_ip_error;
        } else {
            return;
        }
        tPTextField.setError((CharSequence) getString(i10));
    }

    private boolean F2() {
        if (!TextUtils.isEmpty(this.Z) && !TextUtils.isEmpty(this.f63618b1) && this.f63621x1.f85422h.getError() == null) {
            return L2();
        }
        return false;
    }

    private void G2() {
        Intent intent = new Intent(this, MainActivity.class);
        String s10 = this.f63620v1.s();
        intent.putExtra("is_lan_ip_setup", true);
        intent.putExtra("reconnect_device_id", s10);
        intent.addFlags(67108864);
        startActivity(intent);
        finish();
    }

    private void H2(@NonNull g<Intent> gVar) {
        Intent intent = new Intent(this, SubnetMaskSelectActivity.class);
        intent.putExtra(O2, this.f63621x1.f85425k.getContent().getText().toString());
        gVar.b(intent);
    }

    private void I2() {
        if (this.X == null) {
            this.X = new LanIPBean();
        }
        this.X.setIp(this.f63621x1.f85422h.getText());
        this.X.setMask(this.f63621x1.f85425k.getContent().getText().toString());
        if (this.f63620v1.w()) {
            d3();
        } else {
            b3();
        }
    }

    private void J2() {
        String str;
        LanIPBean lanIPBean = this.X;
        if (lanIPBean != null) {
            this.Z = lanIPBean.getIp();
            str = this.X.getMask();
        } else {
            this.Z = "";
            str = "255.255.255.0";
        }
        this.f63618b1 = str;
        this.f63621x1.f85422h.setText(this.Z.toString());
        if (this.f63621x1.f85422h.getEditText() != null) {
            this.f63621x1.f85422h.getEditText().setSelection(this.Z.length());
            this.f63621x1.f85422h.getEditText().setImeOptions(6);
            this.f63621x1.f85422h.getEditText().setImeActionLabel(getString(R.string.common_save), 6);
            this.f63621x1.f85422h.getEditText().setOnEditorActionListener(new n(this));
            this.f63621x1.f85422h.getEditText().setOnFocusChangeListener(new o(this));
        }
        this.f63621x1.f85425k.setContentText(this.f63618b1);
        if (this.f63620v1.v()) {
            this.f63621x1.f85422h.setEnabled(false);
            MenuItem menuItem = this.Q;
            if (menuItem != null) {
                menuItem.setVisible(false);
            }
        } else {
            this.f63621x1.f85422h.setEnabled(true);
            MenuItem menuItem2 = this.Q;
            if (menuItem2 != null) {
                menuItem2.setVisible(true);
            }
        }
        if (this.Y != null) {
            this.f63621x1.f85417c.setVisibility(0);
            this.f63621x1.f85420f.setContentText(this.Y.getPrefix());
            this.f63621x1.f85418d.setContentText(this.Y.getIp());
            this.f63621x1.f85418d.getContent().setMaxLines(2);
            return;
        }
        this.f63621x1.f85417c.setVisibility(8);
    }

    private static boolean K2(int i10, int i11) {
        if (i10 > i11) {
            int i12 = i11;
            i11 = i10;
            i10 = i12;
        }
        if (i10 >= vd.b.a(f63612b2) && i11 <= vd.b.a(f63615w2)) {
            return true;
        }
        if (i10 < vd.b.a(f63613i2) || i11 > vd.b.a(f63616x2)) {
            return i10 >= vd.b.a(f63614v2) && i11 <= vd.b.a(f63617y2);
        }
        return true;
    }

    private boolean L2() {
        if (this.X == null) {
            return !TextUtils.isEmpty(this.f63621x1.f85422h.getText()) && !TextUtils.isEmpty(this.f63621x1.f85425k.getContent().getText());
        }
        String n10 = this.f63620v1.n();
        String o10 = this.f63620v1.o();
        String charSequence = this.Z.toString();
        String charSequence2 = this.f63618b1.toString();
        if (TextUtils.isEmpty(n10) || TextUtils.isEmpty(o10) || !n10.equals(charSequence)) {
            return true;
        }
        return !o10.equals(charSequence2);
    }

    private boolean M2(String str, String str2, List<ReservationBean> list) {
        if (list == null) {
            return true;
        }
        for (ReservationBean ip2 : list) {
            if (!vd.b.c(str, ip2.getIp(), str2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00f3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean N2() {
        /*
            r8 = this;
            java.lang.CharSequence r0 = r8.Z
            java.lang.String r0 = r0.toString()
            boolean r0 = vd.b.j(r0)
            r1 = 2131952052(0x7f1301b4, float:1.9540536E38)
            r2 = 0
            if (r0 != 0) goto L_0x0023
        L_0x0010:
            gk.t3 r0 = r8.f63621x1
            com.tplink.design.text.TPTextField r0 = r0.f85422h
        L_0x0014:
            java.lang.String r1 = r8.getString(r1)
        L_0x0018:
            r0.setError((java.lang.CharSequence) r1)
            gk.t3 r0 = r8.f63621x1
            com.tplink.design.text.TPTextField r0 = r0.f85422h
            r0.requestAccessibilityFocus()
            return r2
        L_0x0023:
            java.lang.CharSequence r0 = r8.Z
            java.lang.String r0 = r0.toString()
            boolean r0 = vd.b.m(r0)
            if (r0 != 0) goto L_0x0030
            goto L_0x0010
        L_0x0030:
            java.lang.CharSequence r0 = r8.Z
            java.lang.String r0 = r0.toString()
            java.lang.CharSequence r3 = r8.f63618b1
            java.lang.String r3 = r3.toString()
            boolean r0 = vd.b.d(r0, r3)
            if (r0 != 0) goto L_0x0043
            goto L_0x0010
        L_0x0043:
            com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult r0 = r8.S
            r1 = 1
            if (r0 == 0) goto L_0x012e
            java.lang.String r0 = r0.getWanIP()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x012e
            com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult r0 = r8.S
            java.lang.String r0 = r0.getWanIP()
            boolean r0 = vd.b.j(r0)
            if (r0 == 0) goto L_0x012e
            java.lang.CharSequence r0 = r8.Z
            java.lang.String r0 = r0.toString()
            java.lang.CharSequence r3 = r8.f63618b1
            java.lang.String r3 = r3.toString()
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean r4 = r8.W
            if (r4 == 0) goto L_0x00b6
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r4 = r4.getWanConnectType()
            if (r5 == r4) goto L_0x0099
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r4 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean r5 = r8.W
            com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r5 = r5.getWanConnectType()
            if (r4 == r5) goto L_0x0099
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean r4 = r8.W
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r4 = r4.getIpInfoBean()
            if (r4 == 0) goto L_0x00b6
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean r4 = r8.W
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r4 = r4.getIpInfoBean()
            java.lang.String r4 = r4.getIp()
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean r5 = r8.W
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r5 = r5.getIpInfoBean()
            goto L_0x00b1
        L_0x0099:
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean r4 = r8.W
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r4 = r4.getIpInfoBean2()
            if (r4 == 0) goto L_0x00b6
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean r4 = r8.W
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r4 = r4.getIpInfoBean2()
            java.lang.String r4 = r4.getIp()
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean r5 = r8.W
            com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean r5 = r5.getIpInfoBean2()
        L_0x00b1:
            java.lang.String r5 = r5.getMask()
            goto L_0x00b9
        L_0x00b6:
            java.lang.String r4 = ""
            r5 = r4
        L_0x00b9:
            boolean r6 = android.text.TextUtils.isEmpty(r4)
            if (r6 == 0) goto L_0x00c5
            com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult r4 = r8.S
            java.lang.String r4 = r4.getWanIP()
        L_0x00c5:
            boolean r6 = android.text.TextUtils.isEmpty(r5)
            if (r6 != 0) goto L_0x00d6
            int r6 = vd.b.a(r5)
            int r7 = vd.b.a(r3)
            if (r6 >= r7) goto L_0x00d6
            r3 = r5
        L_0x00d6:
            boolean r4 = vd.b.c(r0, r4, r3)
            if (r4 == 0) goto L_0x00f3
            gk.t3 r0 = r8.f63621x1
            com.tplink.design.text.TPTextField r0 = r0.f85422h
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult r3 = r8.S
            java.lang.String r3 = r3.getWanIP()
            r1[r2] = r3
            r3 = 2131952060(0x7f1301bc, float:1.9540552E38)
            java.lang.String r1 = r8.getString(r3, r1)
            goto L_0x0018
        L_0x00f3:
            com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult r4 = r8.S
            java.lang.String r4 = r4.getDnsIP()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x012e
            com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult r4 = r8.S
            java.lang.String r4 = r4.getDnsIP()
            boolean r4 = vd.b.j(r4)
            if (r4 == 0) goto L_0x012e
            com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult r4 = r8.S
            java.lang.String r4 = r4.getDnsIP()
            boolean r0 = vd.b.c(r0, r4, r3)
            if (r0 == 0) goto L_0x012e
            gk.t3 r0 = r8.f63621x1
            com.tplink.design.text.TPTextField r0 = r0.f85422h
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.tplink.tpm5.component.more.lan.repository.bo.results.LanIPResult r3 = r8.S
            java.lang.String r3 = r3.getDnsIP()
            r1[r2] = r3
            r3 = 2131952050(0x7f1301b2, float:1.9540532E38)
            java.lang.String r1 = r8.getString(r3, r1)
            goto L_0x0018
        L_0x012e:
            java.lang.CharSequence r0 = r8.Z
            java.lang.String r0 = r0.toString()
            int r0 = vd.b.a(r0)
            java.lang.CharSequence r3 = r8.f63618b1
            java.lang.String r3 = r3.toString()
            int r3 = vd.b.a(r3)
            r0 = r0 & r3
            int r3 = ~r3
            r3 = r3 | r0
            int r0 = r0 + r1
            int r3 = r3 - r1
            boolean r0 = K2(r0, r3)
            if (r0 != 0) goto L_0x0156
            gk.t3 r0 = r8.f63621x1
            com.tplink.design.text.TPTextField r0 = r0.f85422h
            r1 = 2131952058(0x7f1301ba, float:1.9540548E38)
            goto L_0x0014
        L_0x0156:
            mh.p r0 = r8.f63620v1
            java.lang.String r0 = r0.n()
            if (r0 == 0) goto L_0x0164
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L_0x016a
        L_0x0164:
            java.lang.CharSequence r0 = r8.Z
            java.lang.String r0 = r0.toString()
        L_0x016a:
            java.lang.CharSequence r3 = r8.f63618b1
            java.lang.String r3 = r3.toString()
            java.util.List<com.tplink.tpm5.component.more.ipreservation.repository.bo.ReservationBean> r4 = r8.f63619i1
            boolean r0 = r8.M2(r0, r3, r4)
            if (r0 != 0) goto L_0x017c
            r8.e3()
            return r2
        L_0x017c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.lan.view.LanIPSettingActivity.N2():boolean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(View view) {
        if (this.f63622y1 == null) {
            this.f63622y1 = new c();
        }
        if (!this.f63622y1.b(d.b("com/tplink/tpm5/component/more/lan/view/LanIPSettingActivity", "lambda$attachView$0", new Object[]{view}))) {
            onPageReadOnly(this.f63621x1.getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(View view, boolean z10) {
        if (!z10) {
            E2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null) {
            String stringExtra = activityResult.b().getStringExtra(O2);
            this.f63618b1 = stringExtra;
            this.f63621x1.f85425k.setContentText((CharSequence) stringExtra);
            D2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(g gVar, View view) {
        if (this.f63622y1 == null) {
            this.f63622y1 = new c();
        }
        if (!this.f63622y1.b(d.b("com/tplink/tpm5/component/more/lan/view/LanIPSettingActivity", "lambda$attachView$3", new Object[]{view}))) {
            H2(gVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean S2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        this.f63621x1.f85422h.getEditText().clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view, boolean z10) {
        if (!z10) {
            N2();
            D2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(DialogInterface dialogInterface, int i10) {
        b3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(DialogInterface dialogInterface, int i10) {
        I2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(LanIPResult lanIPResult) {
        LanIPResult lanIPResult2;
        if (!L2()) {
            this.S = lanIPResult;
            if (this.X == null && lanIPResult != null) {
                this.X = lanIPResult.getLanIPBean();
            }
            if (this.Y == null && (lanIPResult2 = this.S) != null) {
                this.Y = lanIPResult2.getIpv6LanIPBean();
            }
            J2();
            D2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(IPv4WanBean iPv4WanBean) {
        this.W = iPv4WanBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(List list) {
        this.f63619i1.clear();
        this.f63619i1.addAll(list);
    }

    private void b3() {
        this.f63620v1.H(this.X);
        com.tplink.design.dialog.b.o(this, Integer.valueOf(R.string.common_waiting), (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
    }

    private void c3() {
        this.Z = this.f63621x1.f85422h.getText();
        if (N2()) {
            I2();
        }
    }

    private void d3() {
        new x2.b(this).B(R.string.iot_lights_device_not_compatible_continue_text, new s(this)).r(R.string.common_cancel, new t()).m(R.string.advanced_lan_ip_reconnect_message).O();
    }

    private void e3() {
        new x2.b(this).B(R.string.common_change, new l(this)).r(R.string.common_cancel, new m()).m(R.string.advanced_lan_ip_mask_disable_reserved_ip).O();
    }

    /* access modifiers changed from: private */
    public void f3(Integer num) {
        int i10;
        com.tplink.design.dialog.b.d();
        if (num != null) {
            if (num.intValue() != 0) {
                D2();
            }
            int intValue = num.intValue();
            if (intValue == -4202) {
                i10 = R.string.lan_ip_conflict_with_vpn_subnet_tip;
            } else if (intValue == -4201) {
                i10 = R.string.lan_ip_conflict_with_reserved_ip_tip;
            } else if (intValue != 0) {
                i10 = R.string.common_save_failed;
            } else {
                if (this.f63620v1.w()) {
                    G2();
                }
                finish();
                return;
            }
            nk.b.D(getString(i10), this.f63621x1.getRoot());
        }
    }

    private void g3() {
        this.f63620v1.q().j(this, new u(this));
        this.f63620v1.u().j(this, new v(this));
        this.f63620v1.t().j(this, new w(this));
        this.f63620v1.r().j(this, new x(this));
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: C2 */
    public t3 t1(@Nullable Bundle bundle) {
        t3 c10 = t3.c(getLayoutInflater());
        this.f63621x1 = c10;
        return c10;
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        if (L2()) {
            return true;
        }
        return super.O1();
    }

    public void afterTextChanged(Editable editable) {
        this.Z = this.f63621x1.f85422h.getText();
        if (this.f63621x1.f85422h.getError() != null) {
            this.f63621x1.f85422h.setError((CharSequence) null);
        }
        D2();
    }

    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    /* access modifiers changed from: protected */
    public void e2(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.f63620v1 = (p) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(p.class);
        B2();
        g3();
        this.f63620v1.p();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.Q = findItem;
        findItem.setVisible(!this.f63620v1.v());
        D2();
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        a.m(this);
        c3();
        return false;
    }

    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}

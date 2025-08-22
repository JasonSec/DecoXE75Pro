package com.tplink.tpm5.component.more.usb.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.switchmaterial.TPSwitch;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSInfoBean;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean;
import com.tplink.tpm5.component.more.ddns.view.DDNSActivity;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbServerBean;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbServerInfoBean;
import com.tplink.tpm5.component.more.usb.viewmodel.l;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.spannable.d;
import gk.s6;
import java.util.Objects;
import nk.b;
import sb.c;

public class UsbSettingDetailActivity extends BaseActivity {
    private static final String V1 = "0.0.0.0";

    /* renamed from: b2  reason: collision with root package name */
    private static final String f65692b2 = "21";

    /* renamed from: i2  reason: collision with root package name */
    private static final String f65693i2 = "\\\\";
    private String Q;
    /* access modifiers changed from: private */
    public String S = "";
    private String W = "";
    /* access modifiers changed from: private */
    public MenuItem X;
    private boolean Y;
    private Boolean Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private UsbServerInfoBean f65694b1;
    /* access modifiers changed from: private */

    /* renamed from: i1  reason: collision with root package name */
    public s6 f65695i1;

    /* renamed from: v1  reason: collision with root package name */
    private l f65696v1;

    /* renamed from: x1  reason: collision with root package name */
    private g<Intent> f65697x1;

    /* renamed from: y1  reason: collision with root package name */
    private c f65698y1;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (UsbSettingDetailActivity.this.S == null) {
                String unused = UsbSettingDetailActivity.this.S = "";
            }
            if (!UsbSettingDetailActivity.this.D2()) {
                tPTextField = UsbSettingDetailActivity.this.f65695i1.f85219h;
                str = UsbSettingDetailActivity.this.getString(R.string.usb_server_name_check);
            } else {
                tPTextField = UsbSettingDetailActivity.this.f65695i1.f85219h;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            if (UsbSettingDetailActivity.this.X != null) {
                UsbSettingDetailActivity.this.X.setEnabled(UsbSettingDetailActivity.this.D2() && !UsbSettingDetailActivity.this.S.equals(UsbSettingDetailActivity.this.f65695i1.f85219h.getText().trim()));
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public boolean D2() {
        return this.f65695i1.f85219h.getText().matches("[a-zA-Z0-9_-]{1,15}");
    }

    private SpannableString E2() {
        String string = getString(R.string.vpn_server_ddns_message_v2);
        String string2 = getString(R.string.ddns_title);
        int indexOf = string.indexOf(string2);
        return d.H().q(this, string, indexOf, indexOf + string2.length(), true, b.r(this), b.u(this), new o0(this));
    }

    private void F2(String str) {
        Intent intent = new Intent(this, UsbSettingDetailMoreActivity.class);
        intent.putExtra(UsbSettingDetailMoreActivity.X, str);
        this.f65697x1.b(intent);
    }

    private void G2() {
        Integer port;
        String str = this.Q;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1866890234:
                if (str.equals(UsbSettingActivity.f65687b1)) {
                    c10 = 0;
                    break;
                }
                break;
            case -21949351:
                if (str.equals(UsbSettingActivity.f65690x1)) {
                    c10 = 1;
                    break;
                }
                break;
            case 94239550:
                if (str.equals(UsbSettingActivity.f65688i1)) {
                    c10 = 2;
                    break;
                }
                break;
            case 264595795:
                if (str.equals(UsbSettingActivity.f65689v1)) {
                    c10 = 3;
                    break;
                }
                break;
            case 2015727321:
                if (str.equals(UsbSettingActivity.Z)) {
                    c10 = 4;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.f65696v1.L(this.f65695i1.f85218g.getActionSwitch().isChecked());
                break;
            case 1:
                UsbServerBean usbServerBean = new UsbServerBean();
                usbServerBean.setEnable(this.f65695i1.f85220i.getActionSwitch().isChecked());
                if (this.f65695i1.f85220i.getActionSwitch().isChecked()) {
                    if (!this.W.isEmpty()) {
                        port = Integer.valueOf(Integer.parseInt(this.W));
                    }
                    this.f65696v1.I(usbServerBean);
                    break;
                } else {
                    UsbServerInfoBean usbServerInfoBean = this.f65694b1;
                    if (!(usbServerInfoBean == null || usbServerInfoBean.getFtpInternet() == null || this.f65694b1.getFtpInternet().getPort() == null)) {
                        port = this.f65694b1.getFtpInternet().getPort();
                    }
                    this.f65696v1.I(usbServerBean);
                }
                usbServerBean.setPort(port);
                this.f65696v1.I(usbServerBean);
            case 2:
                this.f65696v1.M(this.f65695i1.f85220i.getActionSwitch().isChecked());
                break;
            case 3:
                this.f65696v1.J(this.f65695i1.f85220i.getActionSwitch().isChecked());
                break;
            case 4:
                if (!this.f65696v1.v(this.f65695i1.f85219h.getText().trim())) {
                    this.f65696v1.setServerName(this.f65695i1.f85219h.getText().trim());
                    break;
                } else {
                    c3();
                    return;
                }
            default:
                return;
        }
        ExtensionsKt.a0(this.X, true);
    }

    private void H2() {
        l2(R.string.usb_ftp_internet);
        boolean z10 = false;
        this.f65695i1.f85220i.setVisibility(0);
        this.f65695i1.f85220i.setContentText("");
        this.f65695i1.f85220i.getTitle().setText(R.string.usb_ftp_internet);
        this.f65695i1.f85215d.setTitleText((int) R.string.advanced_ipv6_firewall_port);
        this.f65695i1.f85215d.setContentText("");
        this.f65695i1.f85217f.setVisibility(0);
        this.f65695i1.f85217f.setText(R.string.usb_ftp_internet_text);
        if (this.f65694b1.getFtpInternet() != null && this.f65694b1.getFtpInternet().isEnable()) {
            z10 = true;
        }
        this.Y = z10;
        this.f65695i1.f85216e.setText(E2());
        this.f65695i1.f85216e.setMovementMethod(d.H().I());
        this.f65695i1.f85220i.getActionSwitch().setOnUserCheckedChangeListener(new q0(this));
        this.f65695i1.f85215d.setOnClickListener(new h0(this));
    }

    private void I2() {
        l2(R.string.usb_ftp_local);
        boolean z10 = false;
        this.f65695i1.f85220i.setVisibility(0);
        this.f65695i1.f85220i.setContentText("");
        this.f65695i1.f85215d.setEndIcon((Drawable) null);
        this.f65695i1.f85220i.getTitle().setText(R.string.usb_ftp_local);
        this.f65695i1.f85217f.setVisibility(0);
        this.f65695i1.f85217f.setText(R.string.usb_ftp_local_text);
        if (this.f65694b1.getFtpLocal() != null) {
            Z2(this.f65694b1);
        } else {
            this.f65695i1.f85220i.setContentText(this.f65695i1.f85220i.getContent().getContext().getString(R.string.usb_ftp_tip, new Object[]{V1, f65692b2}));
        }
        if (this.f65694b1.getFtpLocal() != null && this.f65694b1.getFtpLocal().isEnable()) {
            z10 = true;
        }
        this.Y = z10;
        this.f65695i1.f85220i.getActionSwitch().setOnUserCheckedChangeListener(new m0(this));
    }

    private void J2() {
        if (getIntent() != null) {
            this.f65694b1 = (UsbServerInfoBean) getIntent().getSerializableExtra(UsbSettingActivity.V1);
            this.Q = getIntent().getStringExtra(UsbSettingActivity.Y);
            if (this.f65694b1 == null) {
                this.f65694b1 = new UsbServerInfoBean();
            }
            if (this.Q == null) {
                this.Q = "";
            }
            this.f65696v1.H(this.f65694b1.getDeviceId());
        }
    }

    private void K2() {
        l2(R.string.usb_media_server);
        this.f65695i1.f85219h.setVisibility(0);
        if (this.f65694b1.getServerName() != null) {
            this.f65695i1.f85219h.setText(this.f65694b1.getServerName());
            EditText editText = this.f65695i1.f85219h.getEditText();
            Objects.requireNonNull(editText);
            editText.setSelection(this.f65694b1.getServerName().length());
        }
        this.S = this.f65694b1.getServerName() == null ? "" : this.f65694b1.getServerName();
        this.f65695i1.f85219h.addTextChangedListener(new a());
        EditText editText2 = this.f65695i1.f85219h.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeOptions(6);
        EditText editText3 = this.f65695i1.f85219h.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText4 = this.f65695i1.f85219h.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setOnEditorActionListener(new p0(this));
    }

    private void L2() {
        l2(R.string.usb_media_sharing);
        boolean z10 = false;
        this.f65695i1.f85218g.setVisibility(0);
        this.f65695i1.f85217f.setVisibility(0);
        if (this.f65694b1.getMediaServer() != null) {
            TPSwitch actionSwitch = this.f65695i1.f85218g.getActionSwitch();
            Boolean bool = this.Z;
            actionSwitch.setChecked(bool != null ? bool.booleanValue() : this.f65694b1.getMediaServer().isEnable());
        }
        if (this.f65694b1.getMediaServer() != null && this.f65694b1.getMediaServer().isEnable()) {
            z10 = true;
        }
        this.Y = z10;
        this.f65695i1.f85218g.getActionSwitch().setOnUserCheckedChangeListener(new n0(this));
    }

    private void M2() {
        l2(R.string.usb_network_neighborhood);
        boolean z10 = false;
        this.f65695i1.f85220i.setVisibility(0);
        this.f65695i1.f85217f.setVisibility(0);
        this.f65695i1.f85217f.setText(R.string.usb_network_neighborhood_text);
        if (this.f65694b1.getNetworkNeighbor() != null) {
            TPSwitch actionSwitch = this.f65695i1.f85220i.getActionSwitch();
            Boolean bool = this.Z;
            actionSwitch.setChecked(bool != null ? bool.booleanValue() : this.f65694b1.getNetworkNeighbor().isEnable());
        }
        if (this.f65694b1.getServerName() != null && !this.f65694b1.getServerName().isEmpty()) {
            TPThreeLineItemView tPThreeLineItemView = this.f65695i1.f85220i;
            tPThreeLineItemView.setContentText(f65693i2 + this.f65694b1.getServerName());
        }
        if (this.f65694b1.getNetworkNeighbor() != null && this.f65694b1.getNetworkNeighbor().isEnable()) {
            z10 = true;
        }
        this.Y = z10;
        this.f65695i1.f85220i.getActionSwitch().setOnUserCheckedChangeListener(new j0(this));
    }

    private void N2() {
        String str = this.Q;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1866890234:
                if (str.equals(UsbSettingActivity.f65687b1)) {
                    c10 = 0;
                    break;
                }
                break;
            case -21949351:
                if (str.equals(UsbSettingActivity.f65690x1)) {
                    c10 = 1;
                    break;
                }
                break;
            case 94239550:
                if (str.equals(UsbSettingActivity.f65688i1)) {
                    c10 = 2;
                    break;
                }
                break;
            case 264595795:
                if (str.equals(UsbSettingActivity.f65689v1)) {
                    c10 = 3;
                    break;
                }
                break;
            case 2015727321:
                if (str.equals(UsbSettingActivity.Z)) {
                    c10 = 4;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                L2();
                return;
            case 1:
                H2();
                return;
            case 2:
                M2();
                return;
            case 3:
                I2();
                return;
            case 4:
                K2();
                return;
            default:
                return;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(View view) {
        K1(DDNSActivity.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (this.f65696v1.t() && z10) {
                b3();
            }
            this.Z = Boolean.valueOf(z10);
            this.f65695i1.f85215d.setVisibility(z10 ? 0 : 8);
            a3(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(View view) {
        if (this.f65698y1 == null) {
            this.f65698y1 = new c();
        }
        if (!this.f65698y1.b(sb.d.b("com/tplink/tpm5/component/more/usb/view/UsbSettingDetailActivity", "lambda$initFtpInternetView$7", new Object[]{view}))) {
            F2(this.f65695i1.f85215d.getContent().getText().toString());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.Z = Boolean.valueOf(z10);
            a3(z10);
            this.f65695i1.f85215d.setVisibility(z10 ? 0 : 8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean S2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        this.f65695i1.f85219h.clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.Z = Boolean.valueOf(z10);
            a3(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.Z = Boolean.valueOf(z10);
            a3(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(DialogInterface dialogInterface, int i10) {
        K1(DDNSActivity.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(Integer num) {
        int i10;
        ExtensionsKt.a0(this.X, false);
        if (num.intValue() == -4701) {
            i10 = R.string.usb_port_rewrite_check;
        } else if (num.intValue() == 0) {
            finish();
            return;
        } else {
            i10 = R.string.common_failed;
        }
        b.D(getString(i10), this.f65695i1.getRoot());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1) {
            f3(b10);
        }
    }

    private void Y2(UsbServerInfoBean usbServerInfoBean, DDNSInfoBean dDNSInfoBean) {
        TPSwitch actionSwitch = this.f65695i1.f85220i.getActionSwitch();
        Boolean bool = this.Z;
        actionSwitch.setChecked(bool != null ? bool.booleanValue() : usbServerInfoBean.getFtpInternet().isEnable());
        this.W = usbServerInfoBean.getFtpInternet().getPort() == null ? f65692b2 : String.valueOf(usbServerInfoBean.getFtpInternet().getPort());
        s6 s6Var = this.f65695i1;
        s6Var.f85215d.setVisibility(s6Var.f85220i.getActionSwitch().isChecked() ? 0 : 8);
        this.f65695i1.f85215d.setContentText(this.W);
        this.f65695i1.f85220i.setContentText((usbServerInfoBean.getFtpInternet() == null || usbServerInfoBean.getFtpInternet().getAddress() == null) ? this.f65695i1.f85220i.getContent().getContext().getString(R.string.usb_ftp_tip, new Object[]{V1, f65692b2}) : this.f65695i1.f85220i.getContent().getContext().getString(R.string.usb_ftp_tip, new Object[]{usbServerInfoBean.getFtpInternet().getAddress(), this.W}));
        if (dDNSInfoBean == null) {
            this.f65695i1.f85220i.getDetail().setVisibility(8);
        } else if (this.f65696v1.u() && dDNSInfoBean.isDdnsStatus()) {
            Object[] objArr = new Object[2];
            objArr[0] = dDNSInfoBean.getDomainName() == null ? "" : dDNSInfoBean.getDomainName();
            objArr[1] = this.W;
            this.f65695i1.f85220i.getDetail().setText(getString(R.string.usb_ftp_tip, objArr));
        }
    }

    private void Z2(UsbServerInfoBean usbServerInfoBean) {
        TPSwitch actionSwitch = this.f65695i1.f85220i.getActionSwitch();
        Boolean bool = this.Z;
        actionSwitch.setChecked(bool != null ? bool.booleanValue() : usbServerInfoBean.getFtpLocal().isEnable());
        this.f65695i1.f85215d.setVisibility(usbServerInfoBean.getFtpLocal().isEnable() ? 0 : 8);
        if (usbServerInfoBean.getFtpLocal().getAddress() != null) {
            String valueOf = usbServerInfoBean.getFtpLocal().getPort() == null ? f65692b2 : String.valueOf(usbServerInfoBean.getFtpLocal().getPort());
            this.f65695i1.f85220i.setContentText(this.f65695i1.f85220i.getContent().getContext().getString(R.string.usb_ftp_tip, new Object[]{usbServerInfoBean.getFtpLocal().getAddress(), valueOf}));
            this.f65695i1.f85215d.setContentText(valueOf);
        }
    }

    private void a3(boolean z10) {
        MenuItem menuItem = this.X;
        if (menuItem != null) {
            menuItem.setEnabled(this.Y != z10);
        }
    }

    private void b3() {
        new x2.b(this).m(R.string.vpn_server_ddns_dialog_v2).J(R.string.vpn_server_enable_ddns).B(R.string.vpn_server_enable_ddns_positive, new l0(this)).r(R.string.home_care_antivirus_not_now, (DialogInterface.OnClickListener) null).O();
    }

    private void c3() {
        new x2.b(this).m(R.string.usb_storage_server_name_repeat).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void d3() {
        this.f65696v1.s().j(this, new g0(this));
        this.f65696v1.m().j(this, new i0(this));
    }

    /* access modifiers changed from: private */
    public void e3(k<DDNSSettingBean> kVar) {
        TextView textView;
        DDNSInfoBean dDNSInfoBean = null;
        if (kVar == null) {
            this.f65695i1.f85220i.getDetail().setVisibility(8);
            if (UsbSettingActivity.f65690x1.equals(this.Q)) {
                Y2(this.f65694b1, (DDNSInfoBean) null);
            }
        } else if (!UsbSettingActivity.f65690x1.equals(this.Q)) {
            this.f65695i1.f85220i.getDetail().setVisibility(8);
        } else {
            if (!this.f65696v1.u()) {
                textView = this.f65695i1.f85216e;
            } else if (kVar.c() == null || kVar.c().getDDNSInfo() == null || !kVar.c().getDDNSInfo().isDdnsStatus()) {
                this.f65695i1.f85216e.setVisibility(0);
                textView = this.f65695i1.f85220i.getDetail();
            } else {
                this.f65695i1.f85216e.setVisibility(8);
                this.f65695i1.f85220i.getDetail().setVisibility(0);
                dDNSInfoBean = kVar.c().getDDNSInfo();
                Y2(this.f65694b1, dDNSInfoBean);
            }
            textView.setVisibility(8);
            Y2(this.f65694b1, dDNSInfoBean);
        }
    }

    private void f3(Intent intent) {
        if (intent != null) {
            this.f65695i1.f85215d.setContentText(intent.getStringExtra(UsbSettingDetailMoreActivity.X));
            MenuItem menuItem = this.X;
            if (menuItem != null) {
                menuItem.setEnabled(!Objects.equals(this.W, intent.getStringExtra(UsbSettingDetailMoreActivity.X)));
            }
            this.W = intent.getStringExtra(UsbSettingDetailMoreActivity.X);
        }
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        MenuItem menuItem = this.X;
        if (menuItem != null) {
            return menuItem.isEnabled();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.f65696v1 = (l) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(l.class);
        J2();
        d3();
        N2();
        this.f65697x1 = registerForActivityResult(new b.n(), new k0(this));
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.X = findItem;
        findItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        G2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        s6 c10 = s6.c(getLayoutInflater());
        this.f65695i1 = c10;
        setContentView((View) c10.getRoot());
    }
}

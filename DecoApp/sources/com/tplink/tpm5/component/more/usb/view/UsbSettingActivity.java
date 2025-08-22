package com.tplink.tpm5.component.more.usb.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.switchmaterial.TPSwitch;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbServerBean;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbServerInfoBean;
import com.tplink.tpm5.component.more.usb.viewmodel.l;
import gk.r6;
import java.util.Objects;
import nk.b;
import sb.c;
import sb.d;

public class UsbSettingActivity extends BaseActivity {
    public static final String V1 = "server_bean";
    public static final String Y = "setting_name";
    public static final String Z = "usb_media_server";

    /* renamed from: b1  reason: collision with root package name */
    public static final String f65687b1 = "usb_media_sharing";

    /* renamed from: i1  reason: collision with root package name */
    public static final String f65688i1 = "usb_network_neighbor";

    /* renamed from: v1  reason: collision with root package name */
    public static final String f65689v1 = "usb_ftp_local";

    /* renamed from: x1  reason: collision with root package name */
    public static final String f65690x1 = "usb_ftp_internet";

    /* renamed from: y1  reason: collision with root package name */
    public static final String f65691y1 = "device_id";
    private r6 Q;
    private l S;
    private UsbServerInfoBean W;
    private c X;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/usb/view/UsbSettingActivity", "lambda$intiView$4", new Object[]{view}))) {
            v2(f65688i1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/usb/view/UsbSettingActivity", "lambda$intiView$5", new Object[]{view}))) {
            v2(f65689v1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/usb/view/UsbSettingActivity", "lambda$intiView$6", new Object[]{view}))) {
            v2(f65690x1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(Integer num) {
        if (num.intValue() == 1) {
            b.D(getString(R.string.common_failed), this.Q.getRoot());
            E2();
        }
        this.Q.f84944d.getActionSwitch().setStateLoading(false);
    }

    private void E2() {
        boolean z10;
        TPSwitch tPSwitch;
        UsbServerInfoBean usbServerInfoBean = this.W;
        if (usbServerInfoBean == null || usbServerInfoBean.getInterferenceReduction() == null) {
            tPSwitch = this.Q.f84944d.getActionSwitch();
            z10 = true;
        } else {
            tPSwitch = this.Q.f84944d.getActionSwitch();
            z10 = this.W.getInterferenceReduction().isEnable();
        }
        tPSwitch.setChecked(z10);
    }

    private int F2(Boolean bool) {
        return (bool == null || !bool.booleanValue()) ? R.string.common_off : R.string.common_on;
    }

    private void G2() {
        if (getIntent() != null) {
            this.S.H(getIntent().getStringExtra("device_id"));
        }
        int i10 = 8;
        if (this.S.x()) {
            this.Q.f84944d.setVisibility(8);
        } else {
            this.Q.f84944d.setVisibility(0);
        }
        this.S.q().j(this, new e0(this));
        this.S.s().j(this, new f0(this));
        this.Q.f84942b.setText(getString(R.string.usb_ftp_internet_setting_tips, new Object[]{this.S.p()}));
        this.Q.f84945e.setEnabled(Objects.equals(this.S.n(), this.S.o()));
        TextView textView = this.Q.f84942b;
        if (!Objects.equals(this.S.n(), this.S.o())) {
            i10 = 0;
        }
        textView.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public void H2(k<UsbServerInfoBean> kVar) {
        TPTwoLineItemView tPTwoLineItemView;
        String str;
        TPTwoLineItemView tPTwoLineItemView2;
        if (kVar != null) {
            this.W = kVar.c();
        }
        UsbServerInfoBean usbServerInfoBean = this.W;
        if (usbServerInfoBean != null) {
            if (usbServerInfoBean.getServerName() != null) {
                tPTwoLineItemView = this.Q.f84949i;
                str = this.W.getServerName();
            } else {
                tPTwoLineItemView = this.Q.f84949i;
                str = "";
            }
            tPTwoLineItemView.setContentText(str);
            UsbServerBean mediaServer = this.W.getMediaServer();
            int i10 = R.string.common_off;
            if (mediaServer != null) {
                this.Q.f84947g.setContentText(F2(Boolean.valueOf(this.W.getMediaServer().isEnable())));
            } else {
                this.Q.f84947g.setContentText((int) R.string.common_off);
            }
            if (this.W.getNetworkNeighbor() != null) {
                this.Q.f84948h.setContentText(F2(Boolean.valueOf(this.W.getNetworkNeighbor().isEnable())));
            } else {
                this.Q.f84948h.setContentText((int) R.string.common_off);
            }
            if (this.W.getFtpLocal() != null) {
                tPTwoLineItemView2 = this.Q.f84946f;
                i10 = F2(Boolean.valueOf(this.W.getFtpLocal().isEnable()));
            } else {
                tPTwoLineItemView2 = this.Q.f84946f;
            }
            tPTwoLineItemView2.setContentText(i10);
            if (this.W.getFtpInternet() != null) {
                this.Q.f84945e.setContentText(F2(Boolean.valueOf(this.W.getFtpInternet().isEnable())));
            } else {
                this.Q.f84945e.setVisibility(8);
                this.Q.f84942b.setVisibility(8);
            }
            if (this.W.getInterferenceReduction() != null) {
                this.Q.f84944d.setVisibility(0);
                this.Q.f84944d.getActionSwitch().setChecked(this.W.getInterferenceReduction().isEnable());
                return;
            }
            this.Q.f84944d.setVisibility(8);
        }
    }

    private void v2(String str) {
        Intent intent = new Intent(this, UsbSettingDetailActivity.class);
        intent.putExtra(V1, this.W);
        intent.putExtra(Y, str);
        startActivity(intent);
    }

    private void w2() {
        l2(R.string.usb_usb_setting);
        this.Q.f84944d.getActionSwitch().setOnUserCheckedChangeListener(new y(this));
        this.Q.f84949i.setOnClickListener(new z(this));
        this.Q.f84947g.setOnClickListener(new a0(this));
        this.Q.f84948h.setOnClickListener(new b0(this));
        this.Q.f84946f.setOnClickListener(new c0(this));
        this.Q.f84945e.setOnClickListener(new d0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.Q.f84944d.getActionSwitch().setStateLoading(true);
            this.S.K(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/usb/view/UsbSettingActivity", "lambda$intiView$2", new Object[]{view}))) {
            v2(Z);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.X == null) {
            this.X = new c();
        }
        if (!this.X.b(d.b("com/tplink/tpm5/component/more/usb/view/UsbSettingActivity", "lambda$intiView$3", new Object[]{view}))) {
            v2(f65687b1);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (l) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(l.class);
        G2();
    }

    /* access modifiers changed from: protected */
    public void u1(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        r6 c10 = r6.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        w2();
    }
}

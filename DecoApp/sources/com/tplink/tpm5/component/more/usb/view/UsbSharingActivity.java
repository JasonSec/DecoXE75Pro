package com.tplink.tpm5.component.more.usb.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.dialog.b;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.usb.adapter.j;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbDeviceBean;
import com.tplink.tpm5.component.more.usb.repository.bo.result.TimeMachineListResult;
import com.tplink.tpm5.component.more.usb.repository.bo.result.UsbDeviceListResult;
import com.tplink.tpm5.component.more.usb.viewmodel.v;
import gk.u6;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class UsbSharingActivity extends BaseActivity {
    private u6 Q;
    private v S;
    private j W;
    private boolean X = false;
    private c Y;

    /* access modifiers changed from: private */
    public /* synthetic */ void A2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/usb/view/UsbSharingActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.S.u()) {
                onPageReadOnly(this.Q.getRoot());
                return;
            }
            Intent intent = new Intent(this, UsbSettingActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("device_id", (String) view.getTag());
            intent.putExtras(bundle);
            startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/usb/view/UsbSharingActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.S.u()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                K1(AccessAuthenticationActivity.class);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/usb/view/UsbSharingActivity", "lambda$initView$3", new Object[]{view}))) {
            K1(TimeMachineActivity.class);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/usb/view/UsbSharingActivity", "lambda$initView$4", new Object[]{view}))) {
            if (this.S.u()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                I2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/usb/view/UsbSharingActivity", "lambda$initView$5", new Object[]{view}))) {
            if (this.S.u()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                I2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(String str, String str2, DialogInterface dialogInterface, int i10) {
        this.S.l(str, str2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(k kVar) {
        this.Q.f85643k.setContentText((kVar == null || kVar.c() == null || !((TimeMachineListResult) kVar.c()).isEnable()) ? R.string.common_disabled : R.string.common_enabled);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(Boolean bool) {
        if (bool == null) {
            b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
        } else if (bool.booleanValue()) {
            b.u(this, Integer.valueOf(R.string.usb_remove_device_success), (CharSequence) null);
        } else {
            b.d();
            nk.b.D(getString(R.string.usb_remove_device_failed), this.Q.getRoot());
        }
    }

    private void I2() {
        this.Q.f85640h.setVisibility(0);
        this.Q.f85640h.setLoading(true);
        this.Q.f85638f.setEnabled(false);
        this.Q.f85643k.setEnabled(false);
        this.Q.f85634b.setVisibility(8);
        this.S.D();
        this.X = true;
    }

    private void J2(String str, String str2) {
        new x2.b(this, 2132017987).m(R.string.usb_remove_device).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).B(R.string.common_remove, new w0(this, str, str2)).d(false).O();
    }

    private void K2() {
        TPSingleLineItemView tPSingleLineItemView;
        boolean z10 = false;
        if (this.S.s()) {
            this.Q.f85643k.setVisibility(0);
            tPSingleLineItemView = this.Q.f85638f;
            z10 = true;
        } else {
            this.Q.f85643k.setVisibility(8);
            tPSingleLineItemView = this.Q.f85638f;
        }
        tPSingleLineItemView.K(z10);
        this.S.q().j(this, new t0(this));
        this.S.o().j(this, new u0(this));
        this.S.p().j(this, new v0(this));
    }

    /* access modifiers changed from: private */
    public void x2(k<UsbDeviceListResult> kVar) {
        List<UsbDeviceBean> list;
        if (kVar != null) {
            UsbDeviceListResult c10 = kVar.c();
            if (c10 != null) {
                list = c10.getUsbDeviceList();
                this.W.i(this.S.E(list));
            } else {
                list = null;
            }
            if (kVar.h() || (c10 != null && "scanning".equals(c10.getState()) && this.X)) {
                this.Q.f85640h.setVisibility(0);
                this.Q.f85640h.setLoading(true);
                this.Q.f85634b.setVisibility(8);
                this.Q.f85638f.setEnabled(false);
                this.Q.f85643k.setEnabled(false);
                return;
            }
            this.Q.f85640h.setLoading(false);
            this.Q.f85638f.setEnabled(true);
            this.Q.f85643k.setEnabled(true);
            if (list == null || list.isEmpty()) {
                this.Q.f85634b.setVisibility(8);
                this.Q.f85640h.setVisibility(0);
                return;
            }
            this.Q.f85634b.setVisibility(0);
            this.Q.f85640h.setVisibility(8);
        }
    }

    private void y2() {
        l2(R.string.usb_sharing);
        if (this.S.u()) {
            this.Q.f85635c.getRoot().setVisibility(0);
        }
        j jVar = new j();
        this.W = jVar;
        jVar.g(new x0(this));
        this.Q.f85641i.setAdapter(this.W);
        this.W.h(new y0(this));
        this.Q.f85638f.setOnClickListener(new z0(this));
        this.Q.f85643k.setOnClickListener(new a1(this));
        this.Q.f85640h.setBlankActionClickListener(new b1(this));
        this.Q.f85637e.setOnClickListener(new c1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/usb/view/UsbSharingActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.S.u()) {
                onPageReadOnly(this.Q.getRoot());
            } else {
                J2(((UsbDeviceBean) view.getTag()).getId(), ((UsbDeviceBean) view.getTag()).getDeviceId());
            }
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (v) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(v.class);
        K2();
        y2();
        this.S.n();
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        u6 c10 = u6.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}

package com.tplink.tpm5.component.network.client.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.adapter.l1;
import com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean;
import com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean;
import com.tplink.tpm5.component.network.client.viewmodel.b4;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import com.tplink.tpm5.component.smart.repository.x;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.m1;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import nk.b;
import sb.c;
import sb.d;

public class ClientSpeedLimitActivity extends BaseActivity {
    public static final String V1 = "HIGH_PRIORITY_INFO";

    /* renamed from: x1  reason: collision with root package name */
    public static final String f72619x1 = "NETWORK_DEVICE";

    /* renamed from: y1  reason: collision with root package name */
    public static final String f72620y1 = "SPEED_LIMIT_INFO";
    private m1 Q;
    private b4 S;
    private MenuItem W;
    private NetworkDeviceBean X;
    private SpeedLimitInfoBean Y;
    private boolean Z;

    /* renamed from: b1  reason: collision with root package name */
    private l1 f72621b1;

    /* renamed from: i1  reason: collision with root package name */
    private l1 f72622i1;

    /* renamed from: v1  reason: collision with root package name */
    private c f72623v1;

    private void A2() {
        if (getIntent() != null) {
            if (getIntent().hasExtra("iot_device")) {
                this.X = new NetworkDeviceBean((IotClientBean) getIntent().getSerializableExtra("iot_device"));
            }
            if (this.X == null && getIntent().hasExtra("NETWORK_DEVICE")) {
                this.X = (NetworkDeviceBean) getIntent().getSerializableExtra("NETWORK_DEVICE");
            }
            this.Y = this.X.isIotDevice() ? x.o(this.X.getIotClient().getSpeedLimit()) : this.X.getClientBean().getSpeedLimit();
            this.Z = getIntent().getBooleanExtra("HIGH_PRIORITY_INFO", false);
        }
    }

    private void B2() {
        l2(R.string.client_speed_limit);
        this.Q.f83627f.setActionCheckedChangeListener(new y6(this));
        List asList = Arrays.asList(new Integer[]{-1, 1000, 10000, Integer.MIN_VALUE});
        HashMap hashMap = new HashMap();
        hashMap.put(1000, Integer.valueOf(R.string.client_speed_limit_download_1_mbps_content_new));
        hashMap.put(10000, Integer.valueOf(R.string.client_speed_limit_download_10_mbps_content));
        l1 l1Var = new l1(asList, hashMap);
        this.f72621b1 = l1Var;
        l1Var.p(new z6(this));
        this.f72621b1.o(new a7(this));
        this.Q.f83624c.setAdapter(this.f72621b1);
        List asList2 = Arrays.asList(new Integer[]{-1, 200, 2000, Integer.MIN_VALUE});
        l1 l1Var2 = new l1(asList2, (Map<Integer, Integer>) null);
        this.f72622i1 = l1Var2;
        l1Var2.p(new q6(this));
        this.f72622i1.o(new r6(this));
        this.Q.f83630i.setAdapter(this.f72622i1);
        if (this.Y == null) {
            this.Y = new SpeedLimitInfoBean(false);
        }
        if (this.Y.getDownload() == null || this.Y.getDownload().getSpeed() == 0) {
            this.Y.setDownload(new SpeedLimitBean(1000, false));
        }
        if (this.Y.getUpload() == null || this.Y.getUpload().getSpeed() == 0) {
            this.Y.setUpload(new SpeedLimitBean(200, false));
        }
        int indexOf = asList.indexOf(Integer.valueOf(this.Y.getDownload().getSpeed()));
        if (this.Y.getDownload().isCustom() || indexOf == -1) {
            indexOf = asList.size() - 1;
            asList.set(indexOf, Integer.valueOf(this.Y.getDownload().getSpeed()));
        }
        this.f72621b1.r(Integer.valueOf(indexOf));
        int indexOf2 = asList2.indexOf(Integer.valueOf(this.Y.getUpload().getSpeed()));
        if (this.Y.getUpload().isCustom() || indexOf2 == -1) {
            indexOf2 = asList2.size() - 1;
            asList2.set(indexOf2, Integer.valueOf(this.Y.getUpload().getSpeed()));
        }
        this.f72622i1.r(Integer.valueOf(indexOf2));
        this.Q.f83627f.setActionChecked(this.Y.isEnable());
        this.Q.f83625d.setVisibility(this.Y.isEnable() ? 0 : 8);
        Q2(false);
        g.g(this.Q.f83623b).t();
        g.g(this.Q.f83629h).t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (z10) {
            z2();
            return;
        }
        this.Q.f83625d.setVisibility(8);
        Q2(O1());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        if (this.f72623v1 == null) {
            this.f72623v1 = new c();
        }
        if (!this.f72623v1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientSpeedLimitActivity", "lambda$initView$1", new Object[]{view}))) {
            R2(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.f72623v1 == null) {
            this.f72623v1 = new c();
        }
        if (!this.f72623v1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientSpeedLimitActivity", "lambda$initView$2", new Object[]{view}))) {
            int intValue = ((Integer) view.getTag()).intValue();
            if (intValue == 0 && this.f72622i1.h() == -1) {
                T2();
                return;
            }
            this.f72621b1.r(Integer.valueOf(intValue));
            Q2(O1());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.f72623v1 == null) {
            this.f72623v1 = new c();
        }
        if (!this.f72623v1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientSpeedLimitActivity", "lambda$initView$3", new Object[]{view}))) {
            R2(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G2(View view) {
        if (this.f72623v1 == null) {
            this.f72623v1 = new c();
        }
        if (!this.f72623v1.b(d.b("com/tplink/tpm5/component/network/client/view/ClientSpeedLimitActivity", "lambda$initView$4", new Object[]{view}))) {
            int intValue = ((Integer) view.getTag()).intValue();
            if (intValue == 0 && this.f72621b1.h() == -1) {
                T2();
                return;
            }
            this.f72622i1.r(Integer.valueOf(intValue));
            Q2(O1());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H2(boolean z10, int i10) {
        (z10 ? this.f72621b1 : this.f72622i1).s(i10);
        Q2(O1());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(DialogInterface dialogInterface, int i10) {
        new ClientSpeedLimitFragment().show(B0(), ClientSpeedLimitFragment.class.getName());
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(DialogInterface dialogInterface, int i10) {
        if (this.S.u()) {
            S2();
        } else {
            this.Q.f83627f.setActionChecked(true);
            this.Q.f83625d.setVisibility(0);
            Q2(O1());
        }
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(Boolean bool) {
        if (bool == null) {
            P2(true);
        } else if (bool.booleanValue()) {
            O2();
        } else {
            P2(false);
            b.D(getString(R.string.common_save_failed), this.Q.getRoot());
        }
    }

    private void O2() {
        Intent intent = new Intent();
        this.Y.setEnable(this.Q.f83627f.I());
        this.Y.getDownload().setSpeed(this.f72621b1.h());
        boolean z10 = true;
        this.Y.getDownload().setCustom(this.f72621b1.g() == this.f72621b1.getItemCount() - 1);
        this.Y.getUpload().setSpeed(this.f72622i1.h());
        SpeedLimitBean upload = this.Y.getUpload();
        if (this.f72622i1.g() != this.f72622i1.getItemCount() - 1) {
            z10 = false;
        }
        upload.setCustom(z10);
        intent.putExtra("SPEED_LIMIT_INFO", this.Y);
        setResult(-1, intent);
        finish();
    }

    private void P2(boolean z10) {
        MenuItem menuItem = this.W;
        if (menuItem == null) {
            return;
        }
        if (z10) {
            ExtensionsKt.a0(menuItem, true);
            this.Q.f83627f.setEnabled(false);
            this.f72621b1.q(false);
            this.f72622i1.q(false);
            return;
        }
        ExtensionsKt.a0(menuItem, false);
        this.Q.f83627f.setEnabled(true);
        this.f72621b1.q(true);
        this.f72622i1.q(true);
    }

    private void Q2(boolean z10) {
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    private void R2(boolean z10) {
        ClientSpeedLimitCustomFragment S3 = ClientSpeedLimitCustomFragment.S3(z10, (z10 ? this.f72621b1 : this.f72622i1).f());
        S3.V3(new s6(this, z10));
        S3.show(B0(), ClientSpeedLimitCustomFragment.class.getName());
    }

    private void S2() {
        new x2.b(this).n(getString(R.string.client_speed_limit_up_to_limit_message, new Object[]{Integer.valueOf(this.S.o())})).B(R.string.client_speed_limit_manage_devices, new t6(this)).r(R.string.common_cancel, new u6()).O();
    }

    private void T2() {
        new x2.b(this).m(R.string.client_speed_limit_no_limit_alert).B(R.string.common_got_it_lowercase, new v6()).O();
    }

    private void U2() {
        new x2.b(this).m(R.string.client_speed_limit_turn_on_message).B(R.string.client_speed_limit_turn_on_anyway, new w6(this)).r(R.string.common_cancel, new x6()).O();
    }

    private void V2() {
        this.S.s().j(this, new p6(this));
    }

    private void z2() {
        if (this.Z) {
            this.Q.f83627f.setActionChecked(false);
            U2();
        } else if (this.S.u()) {
            this.Q.f83627f.setActionChecked(false);
            S2();
        } else {
            this.Q.f83625d.setVisibility(0);
            Q2(O1());
        }
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return (this.Q.f83627f.I() == this.Y.isEnable() && this.f72621b1.h() == this.Y.getDownload().getSpeed() && this.f72621b1.k() == this.Y.getDownload().isCustom() && this.f72622i1.h() == this.Y.getUpload().getSpeed() && this.f72622i1.k() == this.Y.getUpload().isCustom()) ? false : true;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (b4) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(b4.class);
        A2();
        B2();
        V2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        this.W = menu.findItem(R.id.common_save);
        Q2(O1());
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem != this.W) {
            return super.onOptionsItemSelected(menuItem);
        }
        SpeedLimitInfoBean speedLimitInfoBean = new SpeedLimitInfoBean(this.Q.f83627f.I());
        if (speedLimitInfoBean.isEnable()) {
            boolean z10 = false;
            speedLimitInfoBean.setDownload(new SpeedLimitBean(this.f72621b1.h(), this.f72621b1.g() == this.f72621b1.getItemCount() - 1));
            int h10 = this.f72622i1.h();
            if (this.f72622i1.g() == this.f72622i1.getItemCount() - 1) {
                z10 = true;
            }
            speedLimitInfoBean.setUpload(new SpeedLimitBean(h10, z10));
        }
        this.S.G(this.X, speedLimitInfoBean);
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        m1 c10 = m1.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}

package com.tplink.tpm5.component.more.vlan.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.more.vlan.bean.DevicePortItem;
import com.tplink.tpm5.component.network.device.view.x4;
import gk.p3;
import oi.d;
import x2.b;

public class IPTVPortActivity extends BaseActivity {
    private p3 Q;
    private DevicePortItem S;
    private DevicePortItem W;
    private d X;

    private void p2() {
        DevicePortItem devicePortItem;
        Intent intent = new Intent();
        DevicePortItem f10 = this.X.f();
        this.W = f10;
        if (!(f10 == null || f10.getPort() == null || (devicePortItem = this.S) == null || devicePortItem.getDevice() == null)) {
            f10.getPort().setDeviceId(this.S.getDevice().getDeviceId());
        }
        intent.putExtra(VlanWithIPTVSettingFragment.M, f10);
        setResult(-1, intent);
        finish();
    }

    private void q2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.S = (DevicePortItem) extras.getSerializable(VlanWithIPTVSettingFragment.M);
            this.W = (DevicePortItem) extras.getSerializable(VlanWithIPTVSettingFragment.L);
        }
    }

    private void r2(String str) {
        this.Q.f84342e.setImageResource(x4.c(str));
        d dVar = new d(this.S.getDevice(), this, this.S.getPortIds(), this.W);
        this.X = dVar;
        this.Q.f84339b.setVisibility(dVar.g() ? 0 : 8);
        this.Q.f84343f.setAdapter(this.X);
        this.X.l(new b(this));
    }

    private void s2() {
        l2(R.string.port_select_title);
        DevicePortItem devicePortItem = this.S;
        if (devicePortItem != null) {
            r2(devicePortItem.getDevice() != null ? this.S.getDevice().getDeviceModel() : null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(View view, boolean z10) {
        if (z10) {
            v2((DevicePortItem) view.getTag());
        }
        this.Q.f84339b.setVisibility(this.X.g() ? 0 : 8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(int i10, DevicePortItem devicePortItem, DialogInterface dialogInterface, int i11) {
        this.X.k(i10, devicePortItem.getDevice());
        this.Q.f84339b.setVisibility(0);
        dialogInterface.dismiss();
    }

    private void v2(DevicePortItem devicePortItem) {
        if (devicePortItem != null) {
            new b(this).B(R.string.common_ok, new a(this, devicePortItem.getDeviceComboBean() != null ? devicePortItem.getDeviceComboBean().getIndex() : -1, devicePortItem)).J(R.string.advanced_iptv_combo_title).m(R.string.advanced_iptv_combo_tip).O();
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        q2();
        s2();
    }

    public void onBackPressed() {
        p2();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        p2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        p3 c10 = p3.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
    }
}

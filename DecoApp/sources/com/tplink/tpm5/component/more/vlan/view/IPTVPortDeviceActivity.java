package com.tplink.tpm5.component.more.vlan.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import b.b;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.more.vlan.bean.DevicePortItem;
import gk.q3;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import sb.c;
import sb.d;

public class IPTVPortDeviceActivity extends BaseActivity {
    private q3 Q;
    private DevicePortItem S;
    private final List<DevicePortItem> W = new ArrayList();
    private final g<Intent> X = s2();
    private c Y;

    private void q2() {
        if (this.Q.f84626d.I()) {
            Intent intent = getIntent();
            if (this.S != null) {
                DevicePortItem devicePortItem = new DevicePortItem();
                devicePortItem.setIndex(this.S.getIndex());
                intent.putExtra(VlanWithIPTVSettingFragment.M, devicePortItem);
            }
            setResult(-1, intent);
        }
        finish();
    }

    private void r2() {
        Bundle extras;
        if (!(getIntent() == null || (extras = getIntent().getExtras()) == null)) {
            List list = (List) extras.getSerializable(VlanWithIPTVSettingFragment.K);
            if (list != null) {
                this.W.addAll(list);
            }
            this.S = (DevicePortItem) extras.getSerializable(VlanWithIPTVSettingFragment.L);
        }
        DevicePortItem devicePortItem = this.S;
        if (devicePortItem != null && devicePortItem.getDevice() != null) {
            for (DevicePortItem next : this.W) {
                if (next.getDevice() != null && Objects.equals(next.getDevice().getDeviceId(), this.S.getDevice().getDeviceId())) {
                    next.setPort(this.S.getPort());
                }
            }
        }
    }

    private g<Intent> s2() {
        return registerForActivityResult(new b.n(), new e(this));
    }

    private void t2(DevicePortItem devicePortItem) {
        this.Q.f84626d.setActionChecked(false);
        Intent intent = new Intent(this, IPTVPortActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable(VlanWithIPTVSettingFragment.M, devicePortItem);
        bundle.putSerializable(VlanWithIPTVSettingFragment.L, this.S);
        intent.putExtras(bundle);
        this.X.b(intent);
    }

    private void u2(Intent intent) {
        DevicePortItem devicePortItem = (DevicePortItem) intent.getSerializableExtra(VlanWithIPTVSettingFragment.M);
        if (devicePortItem != null && devicePortItem.getDevice() != null) {
            Intent intent2 = new Intent();
            intent2.putExtra(VlanWithIPTVSettingFragment.M, devicePortItem);
            setResult(-1, intent2);
            finish();
        }
    }

    private void v2() {
        l2(R.string.port_device_select_title);
        List<DevicePortItem> list = this.W;
        DevicePortItem devicePortItem = this.S;
        oi.b bVar = new oi.b(this, list, devicePortItem == null ? null : devicePortItem.getDevice());
        this.Q.f84627e.setAdapter(bVar);
        TPSingleLineItemView tPSingleLineItemView = this.Q.f84626d;
        DevicePortItem devicePortItem2 = this.S;
        tPSingleLineItemView.setActionChecked(devicePortItem2 == null || devicePortItem2.getDevice() == null);
        bVar.k(new c(this));
        this.Q.f84626d.setOnClickListener(new d(this, bVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(ActivityResult activityResult) {
        int c10 = activityResult.c();
        Intent b10 = activityResult.b();
        if (c10 == -1 && b10 != null) {
            u2(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(View view) {
        DevicePortItem devicePortItem;
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/vlan/view/IPTVPortDeviceActivity", "lambda$initView$0", new Object[]{view})) && (devicePortItem = (DevicePortItem) view.getTag()) != null) {
            t2(devicePortItem);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y2(oi.b bVar, View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/vlan/view/IPTVPortDeviceActivity", "lambda$initView$1", new Object[]{view}))) {
            this.Q.f84626d.setActionChecked(true);
            bVar.l(this.W, (GenericDevice) null);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    public void onBackPressed() {
        q2();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        q2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        q3 c10 = q3.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        r2();
        v2();
    }
}

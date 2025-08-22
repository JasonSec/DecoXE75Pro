package com.tplink.apps.feature.smart.management.client.view;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.network.SimpleLinkedDeviceBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.client.viewmodel.SmartClientViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import org.slf4j.Marker;
import sb.c;
import sb.d;
import v8.i;
import y4.a;

@AndroidEntryPoint
public class SmartClientInfoEditActivity extends c<i> {
    private SmartClientViewModel S;
    private IotClientBean W;
    private final g<Intent> X = p2();
    private c Y;

    private void m2() {
        Intent intent = getIntent();
        intent.putExtra("device_device_name", this.W.getName());
        setResult(-1, intent);
        finish();
    }

    private void o2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.W = (IotClientBean) extras.getSerializable("iot_device");
        }
    }

    private g<Intent> p2() {
        return registerForActivityResult(new b.n(), new z0(this));
    }

    private void q2(g<Intent> gVar) {
        Intent intent = new Intent(this, SmartClientNameSettingActivity.class);
        Bundle bundle = new Bundle();
        IotClientBean iotClientBean = this.W;
        if (iotClientBean != null) {
            bundle.putSerializable("iot_device", iotClientBean);
        }
        intent.putExtras(bundle);
        gVar.b(intent);
    }

    private void r2(Intent intent) {
        String stringExtra = intent.getStringExtra("device_device_name");
        if (!TextUtils.isEmpty(stringExtra)) {
            IotClientBean iotClientBean = this.W;
            if (iotClientBean != null) {
                iotClientBean.setName(stringExtra);
            }
            ((i) this.J).f52286i.setContentText(stringExtra);
        }
    }

    private void s2() {
        if (this.W instanceof a) {
            ((i) this.J).f52295r.setVisibility(0);
            ((i) this.J).f52294q.setVisibility(0);
            ((i) this.J).f52295r.setContentText(((a) this.W).getHwVer());
            ((i) this.J).f52294q.setContentText(((a) this.W).getFwVer());
            return;
        }
        ((i) this.J).f52295r.setVisibility(8);
        ((i) this.J).f52294q.setVisibility(8);
        ((i) this.J).f52283f.K(false);
    }

    private void t2() {
        x2(c.k.smart_iot_device_info);
        if (this.W != null) {
            ((i) this.J).f52288k.getEndIcon().setImportantForAccessibility(2);
            ((i) this.J).f52288k.setEndIcon(w8.a.b(this.W));
            ((i) this.J).f52288k.setContentText(this.W.getCategory().getDisplayName());
            ((i) this.J).f52286i.setContentText(this.W.getName());
            if (!this.W.isOnline()) {
                ((i) this.J).f52286i.setEndIcon((Drawable) null);
            } else {
                ((i) this.J).f52286i.setEndIcon(c.f.mp_svg_arrow_end);
                ((i) this.J).f52286i.setOnClickListener(new a1(this));
            }
            s2();
            u2();
        }
    }

    private void u2() {
        if (!this.W.isOnline() || this.W.getLinked_device_info() == null) {
            ((i) this.J).f52291n.setVisibility(8);
            ((i) this.J).f52279b.setVisibility(8);
            return;
        }
        SimpleLinkedDeviceBean linked_device_info = this.W.getLinked_device_info();
        if (TextUtils.isEmpty(linked_device_info.getWirelessVer())) {
            ((i) this.J).f52293p.setVisibility(8);
        } else {
            ((i) this.J).f52293p.setContentText(linked_device_info.getWirelessVer());
        }
        if (TextUtils.isEmpty(linked_device_info.getWifiBandwidth())) {
            ((i) this.J).f52289l.setVisibility(8);
        } else {
            ((i) this.J).f52289l.setContentText(getString(c.h.mp_iot_unit_mhz, new Object[]{linked_device_info.getWifiBandwidth().replace("_", Marker.ANY_NON_NULL_MARKER)}));
        }
        if (linked_device_info.getWifiMIMO() == null || linked_device_info.getWifiMIMO().intValue() == 0) {
            ((i) this.J).f52292o.setVisibility(8);
        } else {
            ((i) this.J).f52292o.setContentText(getString(c.h.mp_iot_client_mimo_times, new Object[]{linked_device_info.getWifiMIMO(), linked_device_info.getWifiMIMO()}));
        }
        if (TextUtils.isEmpty(linked_device_info.getWifiEncryption())) {
            ((i) this.J).f52290m.setVisibility(8);
            ((i) this.J).f52292o.K(false);
        } else {
            ((i) this.J).f52290m.setContentText(linked_device_info.getWifiEncryption());
        }
        ((i) this.J).f52279b.setVisibility(0);
        ((i) this.J).f52285h.setContentText(this.W.getMac());
        if (TextUtils.isEmpty(this.W.getIp())) {
            ((i) this.J).f52284g.setVisibility(8);
            ((i) this.J).f52285h.K(false);
            return;
        }
        ((i) this.J).f52284g.setContentText(this.W.getIp());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            r2(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(View view) {
        if (this.Y == null) {
            this.Y = new sb.c();
        }
        if (!this.Y.b(d.b("com/tplink/apps/feature/smart/management/client/view/SmartClientInfoEditActivity", "lambda$initView$0", new Object[]{view}))) {
            if (this.S.e0()) {
                onPageReadOnly(((i) this.J).getRoot());
            } else {
                q2(this.X);
            }
        }
    }

    private void x2(int i10) {
        View findViewById = findViewById(c.e.toolbar);
        if (findViewById instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) findViewById;
            toolbar.setTitle(i10);
            toolbar.setNavigationContentDescription(c.k.talkback_back);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.S = (SmartClientViewModel) new w0(this).a(SmartClientViewModel.class);
        o2();
        t2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: n2 */
    public i t1(@Nullable Bundle bundle) {
        return i.c(getLayoutInflater());
    }

    public void onBackPressed() {
        m2();
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        m2();
        return true;
    }
}

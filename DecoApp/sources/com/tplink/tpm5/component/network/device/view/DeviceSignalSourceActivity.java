package com.tplink.tpm5.component.network.device.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.design.dialog.b;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceIdParams;
import com.tplink.libtpnetwork.mesh.repository.bo.device.params.DeviceTopologyParams;
import com.tplink.libtpnetwork.mesh.repository.bo.device.result.SignalLevelListResult;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.device.adapter.w;
import com.tplink.tpm5.component.network.device.viewmodel.x3;
import gk.l2;
import java.util.List;
import lj.e;
import org.jetbrains.annotations.Nullable;

public class DeviceSignalSourceActivity extends BaseMvvmActivity<l2> {
    private MenuItem M = null;
    private x3 P;
    private w Q;

    private void m2() {
        MenuItem menuItem = this.M;
        if (menuItem != null) {
            menuItem.setEnabled(p2());
        }
    }

    private void n2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            String string = extras.getString("current_signal_source");
            TextView content = ((l2) this.J).f83346c.getContent();
            if (string == null) {
                string = getString(R.string.common_no_info);
            }
            content.setText(string);
            this.P.l(new DeviceIdParams(extras.getString("device_id")));
        }
    }

    private void o2() {
        ((l2) this.J).f83353j.f22378b.setTitle((int) R.string.device_signal_source);
        w wVar = new w(this, (List<e>) null);
        this.Q = wVar;
        ((l2) this.J).f83348e.setAdapter(wVar);
        ((l2) this.J).f83348e.setLayoutManager(new LinearLayoutManager(this));
        this.Q.l(new m5(this));
        ((l2) this.J).f83350g.setActionCheckedChangeListener(new n5(this));
    }

    private boolean p2() {
        if (this.P.m() == null) {
            return true;
        }
        DeviceTopologyBean m10 = this.P.m();
        if (m10.isAuto() == ((l2) this.J).f83350g.I()) {
            return !((l2) this.J).f83350g.I() && !this.Q.f().equals(m10.getDeviceId());
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(View view) {
        m2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(CompoundButton compoundButton, boolean z10, boolean z11) {
        ((l2) this.J).f83352i.setText(z10 ? R.string.signal_source_enable_illusion : R.string.signal_source_disable_illusion);
        ((l2) this.J).f83347d.setVisibility(z10 ? 8 : 0);
        if (z11) {
            m2();
        }
    }

    private void s2() {
        DeviceTopologyBean deviceTopologyBean = new DeviceTopologyBean();
        deviceTopologyBean.setAuto(Boolean.valueOf(((l2) this.J).f83350g.I()));
        if (!((l2) this.J).f83350g.I()) {
            deviceTopologyBean.setDeviceId(this.Q.f());
        }
        this.P.t(new DeviceTopologyParams(this.P.i(), deviceTopologyBean));
    }

    /* access modifiers changed from: private */
    public void t2(Integer num) {
        if (num == null) {
            b.o(this, (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            return;
        }
        b.d();
        if (num.intValue() == 0) {
            finish();
        } else {
            nk.b.D(getString(num.intValue() == -5001 ? R.string.signal_source_conflict_tips : R.string.common_save_failed), ((l2) this.J).getRoot());
        }
    }

    private void u2() {
        this.P.h().j(this, new j5(this));
        this.P.k().j(this, new k5(this));
        this.P.n().j(this, new l5(this));
    }

    /* access modifiers changed from: private */
    public void v2(GenericNetwork genericNetwork) {
        if (genericNetwork != null && this.Q.g().isEmpty()) {
            this.Q.n(this.P.j(genericNetwork), false);
            x2();
        }
    }

    /* access modifiers changed from: private */
    public void w2(SignalLevelListResult signalLevelListResult) {
        w wVar;
        if (signalLevelListResult != null && signalLevelListResult.getDeviceList() != null && (wVar = this.Q) != null && wVar.g() != null) {
            this.Q.p(signalLevelListResult.getDeviceList());
        }
    }

    private void x2() {
        DeviceTopologyBean m10 = this.P.m();
        if (m10 != null) {
            ((l2) this.J).f83350g.setActionChecked(m10.isAuto());
            this.Q.m(m10.getDeviceId());
        }
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return p2() && this.M.isVisible();
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.P = (x3) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(x3.class);
        n2();
        o2();
        u2();
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: l2 */
    public l2 t1(@androidx.annotation.Nullable Bundle bundle) {
        return l2.c(getLayoutInflater());
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.M = findItem;
        findItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        s2();
        return false;
    }
}

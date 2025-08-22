package com.tplink.tpm5.component.network.qos.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.c;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.libtputility.platform.a;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.speedtest.repository.bo.params.SpeedTestServerParams;
import com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult;
import com.tplink.tpm5.component.more.speedtest.view.SpeedTestAnimFragment;
import com.tplink.tpm5.component.more.speedtest.viewmodel.q;
import com.tplink.tpm5.util.spannable.d;
import gk.m5;
import x2.b;

public class QoSSpeedTestContainerActivity extends BaseMvvmActivity<m5> {
    private q M;
    private final SpeedTestServerParams P = new SpeedTestServerParams();

    private void o2() {
        a.p(this, "http://www.speedtest.net/privacy");
    }

    /* access modifiers changed from: private */
    public void p2(Integer num) {
        if (num != null && 3 == num.intValue() && !this.M.O()) {
            this.M.l0(this.P);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(View view) {
        o2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r2(DialogInterface dialogInterface, int i10) {
        this.M.p();
        w2();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(DialogInterface dialogInterface, int i10) {
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(Void voidR) {
        finish();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2(Boolean bool) {
        v2();
    }

    private void v2() {
        if (!this.M.P()) {
            TPSnackBar.u(getString(R.string.qos_bandwidth_no_internet_message), ((m5) this.J).getRoot());
        } else if (!this.M.K()) {
            x2();
        } else {
            w2();
        }
    }

    private void w2() {
        SpeedTestAnimFragment speedTestAnimFragment = (SpeedTestAnimFragment) B0().r0(R.id.speed_test_animator_layout);
        if (speedTestAnimFragment == null) {
            speedTestAnimFragment = SpeedTestAnimFragment.w1(Boolean.TRUE);
        }
        if (!speedTestAnimFragment.isAdded() || !speedTestAnimFragment.isVisible()) {
            B0().u().f(R.id.speed_test_animator_layout, speedTestAnimFragment).o((String) null).q();
        }
    }

    private void x2() {
        c a10 = new b(this).J(R.string.m6_speed_test_privacy_title).n(d.H().p(this, R.string.m6_speed_test_privacy_message_v2, getString(R.string.about_item_title_privacy), true, nk.b.r(this), nk.b.u(this), new g1(this))).B(R.string.iot_lights_device_not_compatible_continue_text, new h1(this)).r(R.string.common_cancel, new i1(this)).d(false).a();
        a10.show();
        TextView textView = (TextView) a10.findViewById(16908299);
        if (textView != null) {
            textView.setMovementMethod(d.H().I());
        }
    }

    private void y2() {
        this.M.B().j(this, new c1(this));
        this.M.E().j(this, new d1(this));
        this.M.I().j(this, new e1(this));
        this.M.C().j(this, new f1(this));
    }

    /* access modifiers changed from: private */
    public void z2(SpeedTestServerResult speedTestServerResult) {
        if (speedTestServerResult == null) {
            return;
        }
        if (this.M.R() && speedTestServerResult.getSingleServerList() != null) {
            this.P.setSelectServerIdList(speedTestServerResult.getSelectServerIdList());
            this.P.setAutoSelect(Boolean.valueOf(speedTestServerResult.isAutoSelect()));
            this.P.setModeType(speedTestServerResult.getModeType() != null ? speedTestServerResult.getModeType() : "single");
        } else if (this.M.T() && speedTestServerResult.getServerList() != null) {
            this.P.setServerId(speedTestServerResult.getServerId());
            this.P.setAutoSelect(Boolean.valueOf(speedTestServerResult.isAutoSelect()));
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.M = (q) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(q.class);
        y2();
        this.M.t();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: n2 */
    public m5 t1(@Nullable Bundle bundle) {
        return m5.c(getLayoutInflater());
    }
}

package com.tplink.tpm5.component.account.security.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.cloud.bean.mfa.TerminalInfoQueryType;
import com.tplink.cloud.bean.mfa.result.TerminalInfo;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.e;
import com.tplink.tpm5.component.account.login.view.LoginActivity;
import com.tplink.tpm5.component.account.security.viewmodel.y0;
import gk.q6;
import java.util.ArrayList;
import java.util.List;
import nk.b;
import qf.l;

public class TrustedDevicesActivity extends BaseMvvmActivity<q6> {
    private y0 M;
    private l P;

    /* access modifiers changed from: private */
    public void m2(@NonNull Integer num) {
        int intValue = num.intValue();
        if (intValue == -20651) {
            K1(LoginActivity.class);
            finish();
        } else if (intValue != 0) {
            b.D(getString(R.string.common_failed), ((q6) this.J).getRoot());
        }
    }

    private void n2() {
        setTitle(R.string.mfa_trusted_devices);
        ((q6) this.J).f84649d.setVisibility(8);
        ((q6) this.J).f84647b.setLoading(true);
        l lVar = new l(this.M.h(), new ArrayList());
        this.P = lVar;
        lVar.p(new l1(this));
        ((q6) this.J).f84650e.setAdapter(this.P);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o2(TerminalInfo terminalInfo, int i10, DialogInterface dialogInterface, int i11) {
        r2(terminalInfo.getTerminalUUID(), i10);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(List list) {
        ((q6) this.J).f84649d.setVisibility(0);
        ((q6) this.J).f84647b.setLoading(false);
        this.P.o(list);
    }

    private void r2(@NonNull String str, int i10) {
        if (PlatformUtils.t(this)) {
            this.P.n(i10);
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            this.M.w(e.s().u(), arrayList);
            return;
        }
        s2();
    }

    private void s2() {
        b.D(getString(R.string.internet_unavailable_notice), ((q6) this.J).getRoot());
    }

    /* access modifiers changed from: private */
    public void t2(int i10) {
        TerminalInfo terminalInfo = this.P.h().get(i10);
        View inflate = getLayoutInflater().inflate(R.layout.dialog_alert_custom_title, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.title)).setText(getString(R.string.mfa_remove_trusted_device_title, new Object[]{terminalInfo.getTerminalName()}));
        new x2.b(this).f(inflate).m(R.string.mfa_remove_trusted_device_message).B(R.string.common_remove, new o1(this, terminalInfo, i10)).s(getString(R.string.common_cancel), new p1()).O();
    }

    private void u2() {
        this.M.t().j(this, new m1(this));
        this.M.s().j(this, new n1(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.M = (y0) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((FragmentActivity) this)).a(y0.class);
        n2();
        u2();
        this.M.g(TerminalInfoQueryType.TRUSTED_DEVICES);
    }

    public void finish() {
        Intent intent = new Intent();
        l lVar = this.P;
        if (lVar != null) {
            intent.putExtra("num", String.valueOf(lVar.getItemCount()));
        }
        setResult(-1, intent);
        super.finish();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: l2 */
    public q6 t1(@Nullable Bundle bundle) {
        return q6.c(getLayoutInflater());
    }
}

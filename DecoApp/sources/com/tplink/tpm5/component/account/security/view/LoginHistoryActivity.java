package com.tplink.tpm5.component.account.security.view;

import android.content.DialogInterface;
import android.os.Bundle;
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
import com.tplink.tpm5.component.account.security.view.LoginHistorySheetFragment;
import com.tplink.tpm5.component.account.security.viewmodel.c;
import gk.a4;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import nk.b;
import qf.d;

public class LoginHistoryActivity extends BaseMvvmActivity<a4> {
    private c M;
    private d P;
    private boolean Q = false;

    class a implements LoginHistorySheetFragment.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f58786a;

        a(int i10) {
            this.f58786a = i10;
        }

        public void a() {
            LoginHistoryActivity.this.setResult(-1);
            LoginHistoryActivity.this.finish();
        }

        public void b() {
            LoginHistoryActivity.this.w2(this.f58786a);
        }
    }

    @NonNull
    private String n2(String str, Long l10) {
        return getString(R.string.mfa_operation_title_new, new Object[]{str, new SimpleDateFormat(PlatformUtils.h(this) ? "yyyy/M/d, H:mm" : "yyyy/M/d, h:mm a", Locale.US).format(l10)});
    }

    /* access modifiers changed from: private */
    public void o2(int i10) {
        TerminalInfo terminalInfo = this.P.h().get(i10);
        LoginHistorySheetFragment G3 = LoginHistorySheetFragment.G3(this.Q, terminalInfo.isTerminalBound(), n2(terminalInfo.getTerminalName(), terminalInfo.getLastLoginTimestamp()));
        G3.H3(new a(i10));
        G3.show(B0(), LoginHistorySheetFragment.class.getSimpleName());
    }

    private void p2() {
        setTitle(R.string.mfa_login_activity);
        ((a4) this.J).f80426d.setVisibility(8);
        ((a4) this.J).f80424b.setLoading(true);
        this.Q = getIntent().getBooleanExtra("MfaFeatureEnabled", false);
        d dVar = new d(this.M.h(), new ArrayList());
        this.P = dVar;
        dVar.p(new h(this));
        ((a4) this.J).f80427e.setAdapter(this.P);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q2(TerminalInfo terminalInfo, int i10, DialogInterface dialogInterface, int i11) {
        u2(terminalInfo.getTerminalUUID(), i10);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(List list) {
        ((a4) this.J).f80426d.setVisibility(0);
        ((a4) this.J).f80424b.setLoading(false);
        this.P.o(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t2(Integer num) {
        if (num != null && -1 == num.intValue()) {
            b.D(getString(R.string.common_failed), ((a4) this.J).getRoot());
        }
    }

    private void u2(@NonNull String str, int i10) {
        if (PlatformUtils.t(this)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            this.M.w(arrayList);
            this.P.q(i10);
            return;
        }
        v2();
    }

    private void v2() {
        b.D(getString(R.string.internet_unavailable_notice), ((a4) this.J).getRoot());
    }

    /* access modifiers changed from: private */
    public void w2(int i10) {
        TerminalInfo terminalInfo = this.P.h().get(i10);
        new x2.b(this).K(getString(R.string.mfa_untrusted_device_title, new Object[]{terminalInfo.getTerminalName()})).m(R.string.mfa_remove_trusted_device_message).B(R.string.mfa_untrust, new d(this, terminalInfo, i10)).s(getString(R.string.common_cancel), new e()).O();
    }

    private void x2() {
        this.M.t().j(this, new f(this));
        this.M.s().j(this, new g(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.M = (c) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((FragmentActivity) this)).a(c.class);
        p2();
        x2();
        this.M.g(TerminalInfoQueryType.LOGIN_ACTIVITY);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: m2 */
    public a4 t1(@Nullable Bundle bundle) {
        return a4.c(getLayoutInflater());
    }
}

package com.tplink.tpm5.component.core.lifecycle;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.lifecycle.i0;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.tpm5.base.lifecycle.e;
import com.tplink.tpm5.component.account.login.view.LoginActivity;
import com.tplink.tpm5.component.account.security.view.AbnormalLoginActivity;
import com.tplink.tpm5.component.account.security.view.NotificationCodeActivity;
import com.tplink.tpm5.component.account.welcome.view.WelcomeActivity;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.network.message.repository.bo.content.AbnormalLoginContent;

public class b implements a.C0285a {

    /* renamed from: c  reason: collision with root package name */
    private static final String f60598c = "AccountSecurityObserver";

    /* renamed from: a  reason: collision with root package name */
    private String f60599a;

    /* renamed from: b  reason: collision with root package name */
    private AbnormalLoginContent f60600b;

    private void d(Activity activity, AbnormalLoginContent abnormalLoginContent) {
        if (abnormalLoginContent != null && !xd.b.i(abnormalLoginContent.getTerminalMeta())) {
            Intent intent = new Intent(activity, AbnormalLoginActivity.class);
            intent.putExtra(AbnormalLoginActivity.P, abnormalLoginContent);
            activity.startActivity(intent);
        }
    }

    private void k(Activity activity, String str) {
        if (!xd.b.i(str)) {
            Intent intent = new Intent(activity, NotificationCodeActivity.class);
            intent.putExtra(NotificationCodeActivity.P, str);
            activity.startActivity(intent);
        }
    }

    /* access modifiers changed from: private */
    public void m(yf.a<?> aVar) {
        Activity p10;
        if (aVar != null && aVar.b() != null && aVar.a() != null && (p10 = e.p()) != null) {
            td.a.e(f60598c, "## show notification page: " + aVar.b());
            String b10 = aVar.b();
            b10.hashCode();
            if (b10.equals(yf.e.B)) {
                d(p10, (AbnormalLoginContent) aVar.a());
            } else if (b10.equals(yf.e.f68416z)) {
                k(p10, (String) aVar.a());
            }
        }
    }

    public void e() {
        td.a.B(f60598c, "onRegister");
        yf.b.m().l().p(i0.h());
        yf.b.m().l().j(i0.h(), new a(this));
    }

    public void f(@NonNull BaseMvvmActivity<?> baseMvvmActivity) {
        if ((baseMvvmActivity instanceof WelcomeActivity) && baseMvvmActivity.getIntent() != null) {
            if (baseMvvmActivity.getIntent().hasExtra(NotificationCodeActivity.P)) {
                this.f60599a = baseMvvmActivity.getIntent().getStringExtra(NotificationCodeActivity.P);
                baseMvvmActivity.getIntent().removeExtra(NotificationCodeActivity.P);
            }
            if (baseMvvmActivity.getIntent().hasExtra(AbnormalLoginActivity.P)) {
                this.f60600b = (AbnormalLoginContent) baseMvvmActivity.getIntent().getSerializableExtra(AbnormalLoginActivity.P);
                baseMvvmActivity.getIntent().removeExtra(AbnormalLoginActivity.P);
            }
        } else if ((baseMvvmActivity instanceof LoginActivity) || (baseMvvmActivity instanceof MainActivity)) {
            String str = this.f60599a;
            if (str != null) {
                k(baseMvvmActivity, str);
                this.f60599a = null;
            }
            AbnormalLoginContent abnormalLoginContent = this.f60600b;
            if (abnormalLoginContent != null) {
                d(baseMvvmActivity, abnormalLoginContent);
                this.f60600b = null;
            }
        }
    }

    public void j() {
        td.a.B(f60598c, "onUnregister");
        this.f60599a = null;
        this.f60600b = null;
        yf.b.m().l().p(i0.h());
    }
}

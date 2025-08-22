package com.tplink.tpm5.component.account.security.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.detail.view.AccountChangePasswordActivity;
import com.tplink.tpm5.component.network.message.repository.bo.content.AbnormalLoginContent;
import gk.a;
import java.io.Serializable;
import sb.c;
import sb.d;
import yf.b;

public class AbnormalLoginActivity extends BaseMvvmActivity<a> {
    public static final String P = "EXTRA_NEW_CLIENT";
    private c M;

    private void j2() {
        finish();
        b.m().g();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k2(View view) {
        if (this.M == null) {
            this.M = new c();
        }
        if (!this.M.b(d.b("com/tplink/tpm5/component/account/security/view/AbnormalLoginActivity", "lambda$subscribeViewModel$0", new Object[]{view}))) {
            j2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l2(View view) {
        if (this.M == null) {
            this.M = new c();
        }
        if (!this.M.b(d.b("com/tplink/tpm5/component/account/security/view/AbnormalLoginActivity", "lambda$subscribeViewModel$1", new Object[]{view}))) {
            K1(AccountChangePasswordActivity.class);
            j2();
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void m2(@androidx.annotation.NonNull com.tplink.tpm5.component.network.message.repository.bo.content.AbnormalLoginContent r6) {
        /*
            r5 = this;
            T r0 = r5.J
            gk.a r0 = (gk.a) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f80379h
            java.lang.String r1 = r6.getTerminalName()
            r0.setContentText((java.lang.String) r1)
            T r0 = r5.J
            gk.a r0 = (gk.a) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f80378g
            java.lang.String r1 = r6.getTerminalModel()
            r0.setContentText((java.lang.String) r1)
            T r0 = r5.J
            gk.a r0 = (gk.a) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f80375d
            java.lang.String r1 = r6.getIpAddress()
            r0.setContentText((java.lang.String) r1)
            T r0 = r5.J
            gk.a r0 = (gk.a) r0
            com.tplink.design.list.TPTwoLineItemView r0 = r0.f80377f
            java.lang.String r1 = r6.getLocation()
            r0.setContentText((java.lang.String) r1)
            java.lang.String r0 = r6.getTerminalMeta()
            r1 = 2131233572(0x7f080b24, float:1.8083285E38)
            if (r0 != 0) goto L_0x0048
        L_0x003d:
            T r6 = r5.J
            gk.a r6 = (gk.a) r6
            android.widget.ImageView r6 = r6.f80376e
            r6.setImageResource(r1)
            goto L_0x00bd
        L_0x0048:
            java.lang.String r6 = r6.getTerminalMeta()
            int r0 = r6.hashCode()
            r2 = 3
            r3 = 2
            r4 = 1
            switch(r0) {
                case 48: goto L_0x007f;
                case 49: goto L_0x0075;
                case 50: goto L_0x006b;
                case 51: goto L_0x0061;
                case 52: goto L_0x0057;
                default: goto L_0x0056;
            }
        L_0x0056:
            goto L_0x0089
        L_0x0057:
            java.lang.String r0 = "4"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0089
            r6 = r2
            goto L_0x008a
        L_0x0061:
            java.lang.String r0 = "3"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0089
            r6 = r3
            goto L_0x008a
        L_0x006b:
            java.lang.String r0 = "2"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0089
            r6 = r4
            goto L_0x008a
        L_0x0075:
            java.lang.String r0 = "1"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0089
            r6 = 0
            goto L_0x008a
        L_0x007f:
            java.lang.String r0 = "0"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0089
            r6 = 4
            goto L_0x008a
        L_0x0089:
            r6 = -1
        L_0x008a:
            if (r6 == 0) goto L_0x00b1
            if (r6 == r4) goto L_0x00a7
            if (r6 == r3) goto L_0x009d
            if (r6 == r2) goto L_0x0093
            goto L_0x003d
        L_0x0093:
            T r6 = r5.J
            gk.a r6 = (gk.a) r6
            android.widget.ImageView r6 = r6.f80376e
            r0 = 2131233632(0x7f080b60, float:1.8083407E38)
            goto L_0x00ba
        L_0x009d:
            T r6 = r5.J
            gk.a r6 = (gk.a) r6
            android.widget.ImageView r6 = r6.f80376e
            r0 = 2131233806(0x7f080c0e, float:1.808376E38)
            goto L_0x00ba
        L_0x00a7:
            T r6 = r5.J
            gk.a r6 = (gk.a) r6
            android.widget.ImageView r6 = r6.f80376e
            r0 = 2131233560(0x7f080b18, float:1.808326E38)
            goto L_0x00ba
        L_0x00b1:
            T r6 = r5.J
            gk.a r6 = (gk.a) r6
            android.widget.ImageView r6 = r6.f80376e
            r0 = 2131233805(0x7f080c0d, float:1.8083758E38)
        L_0x00ba:
            r6.setImageResource(r0)
        L_0x00bd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.account.security.view.AbnormalLoginActivity.m2(com.tplink.tpm5.component.network.message.repository.bo.content.AbnormalLoginContent):void");
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        setTitle(R.string.security_optimization_new_device);
        ((a) this.J).f80381j.f22378b.setNavigationOnClickListener(new a(this));
        ((a) this.J).f80373b.setOnClickListener(new b(this));
        Serializable serializableExtra = getIntent().getSerializableExtra(P);
        if (serializableExtra instanceof AbnormalLoginContent) {
            m2((AbnormalLoginContent) serializableExtra);
        }
        ((a) this.J).f80377f.getContent().setSingleLine(false);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: i2 */
    public a t1(@Nullable Bundle bundle) {
        return a.c(getLayoutInflater());
    }

    public void onBackPressed() {
        super.onBackPressed();
        b.m().g();
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Serializable serializableExtra = intent.getSerializableExtra(P);
        if (serializableExtra instanceof AbnormalLoginContent) {
            m2((AbnormalLoginContent) serializableExtra);
        }
    }
}

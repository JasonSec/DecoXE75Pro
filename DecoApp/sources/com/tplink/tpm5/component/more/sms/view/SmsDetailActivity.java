package com.tplink.tpm5.component.more.sms.view;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.sms.repository.bo.BoxType;
import com.tplink.tpm5.component.more.sms.repository.bo.SmsBean;
import com.tplink.tpm5.component.more.sms.viewmodel.y;
import gk.f6;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;
import td.a;

public class SmsDetailActivity extends BaseActivity {
    private static final String Z = "SmsDetailActivity";

    /* renamed from: b1  reason: collision with root package name */
    private static final String f65041b1 = "boxType";

    /* renamed from: i1  reason: collision with root package name */
    private static final String f65042i1 = "smsDetail";

    /* renamed from: v1  reason: collision with root package name */
    private static final String f65043v1 = "mark result:";
    private SmsBean Q;
    private y S;
    private f6 W;
    private String X;
    private c Y;

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x009e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void r2() {
        /*
            r3 = this;
            android.content.Intent r0 = r3.getIntent()
            java.lang.String r1 = "inbox"
            if (r0 == 0) goto L_0x0044
            java.lang.String r2 = "smsDetail"
            android.os.Parcelable r2 = r0.getParcelableExtra(r2)
            com.tplink.tpm5.component.more.sms.repository.bo.SmsBean r2 = (com.tplink.tpm5.component.more.sms.repository.bo.SmsBean) r2
            r3.Q = r2
            java.lang.String r2 = "boxType"
            java.lang.String r0 = r0.getStringExtra(r2)
            r3.X = r0
            gk.f6 r2 = r3.W
            com.google.android.material.button.MaterialButton r2 = r2.f81810b
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0028
            r0 = 2131953239(0x7f130657, float:1.9542943E38)
            goto L_0x002b
        L_0x0028:
            r0 = 2131959537(0x7f131ef1, float:1.9555717E38)
        L_0x002b:
            r2.setText(r0)
            gk.f6 r0 = r3.W
            com.google.android.material.button.MaterialButton r0 = r0.f81810b
            java.lang.String r2 = r3.X
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x003e
            r2 = 2131233955(0x7f080ca3, float:1.8084062E38)
            goto L_0x0041
        L_0x003e:
            r2 = 2131232909(0x7f08088d, float:1.808194E38)
        L_0x0041:
            r0.setIconResource(r2)
        L_0x0044:
            com.tplink.tpm5.component.more.sms.repository.bo.SmsBean r0 = r3.Q
            if (r0 == 0) goto L_0x00ba
            java.lang.String r0 = r3.X
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x005f
            com.tplink.tpm5.component.more.sms.repository.bo.SmsBean r0 = r3.Q
            java.lang.String r0 = r0.getFrom()
            if (r0 == 0) goto L_0x0070
            com.tplink.tpm5.component.more.sms.repository.bo.SmsBean r0 = r3.Q
            java.lang.String r0 = r0.getFrom()
            goto L_0x006d
        L_0x005f:
            com.tplink.tpm5.component.more.sms.repository.bo.SmsBean r0 = r3.Q
            java.lang.String r0 = r0.getTo()
            if (r0 == 0) goto L_0x0070
            com.tplink.tpm5.component.more.sms.repository.bo.SmsBean r0 = r3.Q
            java.lang.String r0 = r0.getTo()
        L_0x006d:
            r3.m2(r0)
        L_0x0070:
            gk.f6 r0 = r3.W
            android.widget.TextView r0 = r0.f81812d
            com.tplink.tpm5.component.more.sms.repository.bo.SmsBean r1 = r3.Q
            long r1 = r1.getTime()
            java.lang.String r1 = jk.a.n0(r3, r1)
            r0.setText(r1)
            com.tplink.tpm5.component.more.sms.repository.bo.SmsBean r0 = r3.Q
            java.lang.String r0 = r0.getContent()
            if (r0 == 0) goto L_0x0096
            gk.f6 r0 = r3.W
            android.widget.TextView r0 = r0.f81813e
            com.tplink.tpm5.component.more.sms.repository.bo.SmsBean r1 = r3.Q
            java.lang.String r1 = r1.getContent()
            r0.setText(r1)
        L_0x0096:
            com.tplink.tpm5.component.more.sms.repository.bo.SmsBean r0 = r3.Q
            boolean r0 = r0.getUnread()
            if (r0 == 0) goto L_0x00ba
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            com.tplink.tpm5.component.more.sms.repository.bo.SmsBean r1 = r3.Q
            int r1 = r1.getId()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            com.tplink.tpm5.component.more.sms.repository.bo.params.SmsMarkParams r1 = new com.tplink.tpm5.component.more.sms.repository.bo.params.SmsMarkParams
            r1.<init>(r0)
            com.tplink.tpm5.component.more.sms.viewmodel.y r0 = r3.S
            r0.D(r1)
        L_0x00ba:
            gk.f6 r0 = r3.W
            com.google.android.material.button.MaterialButton r0 = r0.f81810b
            com.tplink.tpm5.component.more.sms.view.a r1 = new com.tplink.tpm5.component.more.sms.view.a
            r1.<init>(r3)
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.sms.view.SmsDetailActivity.r2():void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s2(View view) {
        String str;
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/sms/view/SmsDetailActivity", "lambda$initView$0", new Object[]{view}))) {
            String str2 = this.X;
            if (!(str2 == null || this.Q == null)) {
                if (BoxType.IN_BOX.equals(str2)) {
                    if (this.Q.getFrom() != null) {
                        str = this.Q.getFrom();
                        p2(this.X, str).show(B0(), SmsEditFragment.class.getName());
                    }
                } else if (this.Q.getTo() != null) {
                    str = this.Q.getTo();
                    p2(this.X, str).show(B0(), SmsEditFragment.class.getName());
                }
            }
            str = null;
            p2(this.X, str).show(B0(), SmsEditFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void t2(Boolean bool) {
        String str = Z;
        a.e(str, f65043v1 + bool);
    }

    private void u2() {
        this.S.o().j(this, new b());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (y) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(q2());
        r2();
        u2();
    }

    /* access modifiers changed from: protected */
    public SmsEditFragment p2(String str, String str2) {
        return SmsEditFragment.N3(str, str2);
    }

    /* access modifiers changed from: protected */
    public Class<? extends y> q2() {
        return y.class;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        f6 c10 = f6.c(getLayoutInflater());
        this.W = c10;
        setContentView((View) c10.getRoot());
    }
}

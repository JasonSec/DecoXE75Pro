package com.tplink.tpm5.component.account.security.notification;

import android.content.Context;
import android.content.Intent;
import com.google.firebase.messaging.RemoteMessage;
import com.tplink.apps.network.notification.h;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.security.view.NotificationCodeActivity;
import com.tplink.tpm5.component.account.welcome.view.WelcomeActivity;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import td.a;
import yf.e;

public class b extends h {

    /* renamed from: c  reason: collision with root package name */
    public static final b f58781c = new b();

    /* renamed from: d  reason: collision with root package name */
    public static final String f58782d = "verification";

    private b() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0005, code lost:
        r2 = r2.get(r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String j(java.util.Map<java.lang.String, java.lang.String> r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = ""
            if (r2 != 0) goto L_0x0005
            return r0
        L_0x0005:
            java.lang.Object r2 = r2.get(r3)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L_0x000e
            goto L_0x000f
        L_0x000e:
            r0 = r2
        L_0x000f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.account.security.notification.b.j(java.util.Map, java.lang.String):java.lang.String");
    }

    /* access modifiers changed from: protected */
    public void a(CloudMessageBean cloudMessageBean, boolean z10, boolean z11) {
        if (z11) {
            a.c("## LoginSecurityVerificationHandler: " + cloudMessageBean.getTag());
            yf.b.m().n(new yf.a(e.f68416z, (String) cloudMessageBean.getTag(), cloudMessageBean.getMessageId()), 1500);
        }
    }

    /* access modifiers changed from: protected */
    public CloudMessageBean b(RemoteMessage remoteMessage) {
        Map<String, String> data = remoteMessage.getData();
        return new CloudMessageBean(j(data, "msgId"), (String) null, j(data, "msgType"), j(data, "time"), j(data, "content"), j(data, "title"), j(data, "networkname"), (String) null, j(data, e.f17505f));
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        return new ya.a(f58782d, R.string.mfa_login_security, R.string.mfa_notification_title);
    }

    public Intent d(Context context, CloudMessageBean cloudMessageBean, boolean z10) {
        Intent intent = new Intent();
        intent.putExtra(NotificationCodeActivity.P, (String) cloudMessageBean.getTag());
        intent.setClass(context, z10 ? NotificationCodeActivity.class : WelcomeActivity.class);
        return intent;
    }

    public List<String> f() {
        return Collections.singletonList(f58782d);
    }

    /* access modifiers changed from: protected */
    public void g(CloudMessageBean cloudMessageBean) {
    }
}

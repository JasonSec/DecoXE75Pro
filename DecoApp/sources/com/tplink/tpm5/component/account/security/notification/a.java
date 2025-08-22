package com.tplink.tpm5.component.account.security.notification;

import android.content.Context;
import android.content.Intent;
import com.google.firebase.messaging.RemoteMessage;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.notification.h;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.security.view.AbnormalLoginActivity;
import com.tplink.tpm5.component.account.welcome.view.WelcomeActivity;
import com.tplink.tpm5.component.network.message.repository.bo.content.AbnormalLoginContent;
import com.tplink.tpm5.component.network.message.repository.p;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import yf.b;
import yf.e;

public class a extends h {

    /* renamed from: c  reason: collision with root package name */
    public static final a f58779c = new a();

    /* renamed from: d  reason: collision with root package name */
    private static final String f58780d = "abnormalLogin";

    private a() {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.account.security.notification.a.j(java.util.Map, java.lang.String):java.lang.String");
    }

    /* access modifiers changed from: protected */
    public void a(CloudMessageBean cloudMessageBean, boolean z10, boolean z11) {
        if (z11) {
            b.m().n(new yf.a(e.B, (AbnormalLoginContent) cloudMessageBean.getTag(), cloudMessageBean.getMessageId()), e.U);
        }
        c T2 = ((MeshNetworkManager) com.tplink.apps.network.cloud.c.a(AppCloudNetworkService.o(), MeshNetworkManager.class)).T2();
        if (T2 != null && T2.f6()) {
            ((p) t.a(T2, p.class)).H(true).subscribe();
        }
    }

    /* access modifiers changed from: protected */
    public CloudMessageBean b(RemoteMessage remoteMessage) {
        Map<String, String> data = remoteMessage.getData();
        return new CloudMessageBean(j(data, "msgId"), (String) null, j(data, "msgType"), j(data, "time"), j(data, "content"), j(data, "title"), j(data, "networkname"), (String) null, new AbnormalLoginContent(j(data, "terminalMeta"), j(data, "terminalName"), j(data, "terminalModel"), j(data, "ipAddress"), j(data, "location")));
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        return new ya.a("abnormalLogin", R.string.security_optimization_new_device, R.string.security_optimization_new_device);
    }

    public Intent d(Context context, CloudMessageBean cloudMessageBean, boolean z10) {
        Intent intent = new Intent();
        intent.putExtra(AbnormalLoginActivity.P, cloudMessageBean.getTag());
        intent.setClass(context, z10 ? AbnormalLoginActivity.class : WelcomeActivity.class);
        return intent;
    }

    public List<String> f() {
        return Collections.singletonList("abnormalLogin");
    }

    /* access modifiers changed from: protected */
    public void g(CloudMessageBean cloudMessageBean) {
    }
}

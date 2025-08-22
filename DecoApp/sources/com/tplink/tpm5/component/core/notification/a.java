package com.tplink.tpm5.component.core.notification;

import android.content.Context;
import android.content.Intent;
import com.google.firebase.messaging.RemoteMessage;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.notification.h;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.tpm5.component.account.welcome.view.WelcomeActivity;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.network.message.repository.p;
import com.tplink.tpm5.component.network.message.view.MessageCenterActivity;
import java.io.Serializable;
import java.util.Map;

public abstract class a extends h {
    protected static Intent l(Context context, c cVar) {
        TCAccountBean d10;
        Intent intent = new Intent();
        Class<WelcomeActivity> cls = WelcomeActivity.class;
        if (cVar == null || cVar.g() == null || (d10 = cVar.g().d()) == null || !d10.isAccountInfoFullValid()) {
            intent.setClass(context, cls);
        } else {
            intent.setClass(context, MainActivity.class);
        }
        intent.addFlags(67108864);
        return intent;
    }

    /* access modifiers changed from: protected */
    public final void a(CloudMessageBean cloudMessageBean, boolean z10, boolean z11) {
        c T2;
        if (z10 && (T2 = ((MeshNetworkManager) com.tplink.apps.network.cloud.c.a(AppCloudNetworkService.o(), MeshNetworkManager.class)).T2()) != null) {
            j(cloudMessageBean, T2, z11);
        }
    }

    /* access modifiers changed from: protected */
    public CloudMessageBean b(RemoteMessage remoteMessage) {
        Map<String, String> data = remoteMessage.getData();
        return new CloudMessageBean(m(data, "msgId"), (String) null, m(data, "msgType"), m(data, "time"), m(data, "content"), m(data, "title"), m(data, "networkname"), m(data, "deviceId"), (Serializable) null);
    }

    public Intent d(Context context, CloudMessageBean cloudMessageBean, boolean z10) {
        if (z10) {
            c T2 = ((MeshNetworkManager) com.tplink.apps.network.cloud.c.a(AppCloudNetworkService.o(), MeshNetworkManager.class)).T2();
            if (T2 != null) {
                return k(context, cloudMessageBean, T2);
            }
            return null;
        }
        Intent intent = new Intent();
        intent.setClass(context, WelcomeActivity.class);
        return intent;
    }

    /* access modifiers changed from: protected */
    public void g(CloudMessageBean cloudMessageBean) {
    }

    /* access modifiers changed from: protected */
    public void j(CloudMessageBean cloudMessageBean, c cVar, boolean z10) {
        if (cVar.f6()) {
            ((p) t.a(cVar, p.class)).H(true).subscribe();
        }
    }

    public Intent k(Context context, CloudMessageBean cloudMessageBean, c cVar) {
        Intent intent = new Intent();
        intent.setClass(context, MessageCenterActivity.class);
        return intent;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0005, code lost:
        r2 = r2.get(r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String m(java.util.Map<java.lang.String, java.lang.String> r2, java.lang.String r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.core.notification.a.m(java.util.Map, java.lang.String):java.lang.String");
    }
}

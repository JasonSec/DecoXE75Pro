package com.tplink.tpm5.component.antivirus.avira.notification;

import android.content.Context;
import android.content.Intent;
import com.google.firebase.messaging.RemoteMessage;
import com.tplink.apps.network.notification.h;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import java.util.Collections;
import java.util.List;
import xd.b;

public class a extends com.tplink.tpm5.component.core.notification.a {

    /* renamed from: c  reason: collision with root package name */
    public static final a f59702c = new a();

    private a() {
    }

    /* access modifiers changed from: protected */
    public CloudMessageBean b(RemoteMessage remoteMessage) {
        CloudMessageBean b10 = super.b(remoteMessage);
        String m10 = m(remoteMessage.getData(), "nbuMsgType");
        if (!b.i(m10) && String.valueOf(9).equals(m10)) {
            b10.setMessageType(EnumMsgSubscribeType.SECURITY_EVENTS.getName());
        }
        return b10;
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        return new ya.a(EnumMsgSubscribeType.SECURITY_ALERT.getName(), R.string.m6_advanced_notify_security_alert_title, R.string.m6_advanced_notify_security_alert_content);
    }

    public List<String> f() {
        return Collections.singletonList(EnumMsgSubscribeType.SECURITY_EVENTS.getName());
    }

    public Intent k(Context context, CloudMessageBean cloudMessageBean, c cVar) {
        Intent intent = new Intent();
        intent.setClass(context, MainActivity.class);
        intent.putExtra(h.f44658b, cloudMessageBean);
        intent.addFlags(67108864);
        return intent;
    }
}

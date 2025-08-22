package com.tplink.tpm5.component.antivirus.tm.notification;

import android.content.Context;
import android.content.Intent;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.antivirus.tm.view.SecurityDetailActivity;
import java.util.Collections;
import java.util.List;

public class a extends com.tplink.tpm5.component.core.notification.a {

    /* renamed from: c  reason: collision with root package name */
    public static final a f59911c = new a();

    private a() {
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        return new ya.a(EnumMsgSubscribeType.SECURITY_ALERT.getName(), R.string.m6_advanced_notify_security_alert_title, R.string.m6_advanced_notify_security_alert_content);
    }

    public List<String> f() {
        return Collections.singletonList(EnumMsgSubscribeType.SECURITY_ALERT.getName());
    }

    public Intent k(Context context, CloudMessageBean cloudMessageBean, c cVar) {
        Intent intent = new Intent();
        intent.setClass(context, SecurityDetailActivity.class);
        return intent;
    }
}

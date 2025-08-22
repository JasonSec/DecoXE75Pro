package com.tplink.tpm5.component.parentalcontrol.tm.notification;

import android.content.Context;
import android.content.Intent;
import com.tplink.apps.network.notification.h;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import java.util.Collections;
import java.util.List;

public class a extends com.tplink.tpm5.component.core.notification.a {

    /* renamed from: c  reason: collision with root package name */
    public static final a f75789c = new a();

    private a() {
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        return new ya.a(EnumMsgSubscribeType.PARENTAL_INSIGHT_WEBSITE.getName(), R.string.m6_setting_setting_parent_control, R.string.m6_advanced_notify_parental_insight_content);
    }

    public List<String> f() {
        return Collections.singletonList(EnumMsgSubscribeType.PARENTAL_INSIGHT_WEBSITE.getName());
    }

    public Intent k(Context context, CloudMessageBean cloudMessageBean, c cVar) {
        Intent intent = new Intent();
        intent.setClass(context, MainActivity.class);
        intent.putExtra(h.f44658b, cloudMessageBean);
        intent.addFlags(67108864);
        return intent;
    }
}

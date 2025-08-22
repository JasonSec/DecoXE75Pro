package com.tplink.tpm5.component.more.datasetting.notification;

import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.tpm5.R;
import java.util.Collections;
import java.util.List;

public class a extends com.tplink.tpm5.component.core.notification.a {

    /* renamed from: c  reason: collision with root package name */
    public static final a f62324c = new a();

    private a() {
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        return new ya.a(EnumMsgSubscribeType.USAGE_ALERT.getName(), R.string.advanced_data_setting_usage_alerts, R.string.advanced_data_setting_notify_usage_alert_illusion);
    }

    public List<String> f() {
        return Collections.singletonList(EnumMsgSubscribeType.USAGE_ALERT.getName());
    }
}

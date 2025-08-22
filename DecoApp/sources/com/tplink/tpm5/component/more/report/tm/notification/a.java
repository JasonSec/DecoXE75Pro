package com.tplink.tpm5.component.more.report.tm.notification;

import android.content.Context;
import android.content.Intent;
import com.google.firebase.messaging.RemoteMessage;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.welcome.view.WelcomeActivity;
import com.tplink.tpm5.component.more.report.tm.view.TMMonthlyReportActivity;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import xd.b;

public class a extends com.tplink.tpm5.component.core.notification.a {

    /* renamed from: c  reason: collision with root package name */
    private static final String f64498c = "homeshield";

    /* renamed from: d  reason: collision with root package name */
    private static final String f64499d = "monthly_report";

    /* renamed from: e  reason: collision with root package name */
    public static final a f64500e = new a();

    private a() {
    }

    /* access modifiers changed from: protected */
    public CloudMessageBean b(RemoteMessage remoteMessage) {
        CloudMessageBean b10 = super.b(remoteMessage);
        Map<String, String> data = remoteMessage.getData();
        String m10 = m(data, "serviceType");
        String m11 = m(data, "reportType");
        if (b10 != null) {
            if ("homeshield".equals(m10)) {
                b10.setMessageType(EnumMsgSubscribeType.HOMESHIELD_MONTHLY_REPORT_NOTIFY.getName());
            } else {
                if (b.i(m11) || b.i(m10)) {
                    m11 = null;
                }
                b10.setTag(m11);
            }
        }
        return b10;
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        return new ya.a(EnumMsgSubscribeType.MONTHLY_REPORT_NOTIFY.getName(), R.string.m6_advanced_notify_monthly_report_title, R.string.m6_advanced_notify_monthly_report_content);
    }

    public List<String> f() {
        return Collections.singletonList(EnumMsgSubscribeType.MONTHLY_REPORT_NOTIFY.getName());
    }

    public Intent k(Context context, CloudMessageBean cloudMessageBean, c cVar) {
        Intent intent = new Intent();
        intent.setClass(context, (!cVar.n6() || !f64499d.equals((String) cloudMessageBean.getTag())) ? WelcomeActivity.class : TMMonthlyReportActivity.class);
        return intent;
    }
}

package com.tplink.tpm5.component.more.report.avira.notification;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.firebase.messaging.RemoteMessage;
import com.tplink.apps.feature.report.view.HomeCareAviraReportActivity;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.R;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class a extends com.tplink.tpm5.component.core.notification.a {

    /* renamed from: c  reason: collision with root package name */
    private static final String f64445c = "homeshield";

    /* renamed from: d  reason: collision with root package name */
    public static final a f64446d = new a();

    private a() {
    }

    /* access modifiers changed from: protected */
    public CloudMessageBean b(RemoteMessage remoteMessage) {
        CloudMessageBean b10 = super.b(remoteMessage);
        Map<String, String> data = remoteMessage.getData();
        String m10 = m(data, "reportType");
        if ("homeshield".equals(m(data, "serviceType")) && b10 != null) {
            b10.setMessageType(EnumMsgSubscribeType.HOMESHIELD_MONTHLY_REPORT_NOTIFY.getName());
            b10.setTag(m10);
        }
        return b10;
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        return new ya.a(EnumMsgSubscribeType.MONTHLY_REPORT_NOTIFY.getName(), R.string.m6_advanced_notify_monthly_report_title, R.string.m6_advanced_notify_monthly_report_content);
    }

    public List<String> f() {
        return Collections.singletonList(EnumMsgSubscribeType.HOMESHIELD_MONTHLY_REPORT_NOTIFY.getName());
    }

    public Intent k(Context context, CloudMessageBean cloudMessageBean, c cVar) {
        Intent intent = new Intent(context.getPackageName() + ".apps.intent.action.VIEW", Uri.parse(cVar.m1() ? "tplink://modular.platform/feature/report/dpi_report" : "tplink://modular.platform/feature/report/avira_report"));
        intent.setPackage(context.getPackageName());
        intent.putExtra(HomeCareAviraReportActivity.Z, "weekly_report".equals(cloudMessageBean.getTag()) ? "weekly" : "monthly");
        return intent;
    }
}

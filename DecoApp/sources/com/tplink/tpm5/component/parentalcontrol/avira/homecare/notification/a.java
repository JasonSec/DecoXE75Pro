package com.tplink.tpm5.component.parentalcontrol.avira.homecare.notification;

import android.content.Context;
import android.content.Intent;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.dashboard.bean.ExtraTimeRequestBean;
import com.tplink.tpm5.component.dashboard.bean.WebsiteAccessRequestBean;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import yf.b;
import yf.e;

public class a extends com.tplink.tpm5.component.core.notification.a {

    /* renamed from: c  reason: collision with root package name */
    public static final a f75521c = new a();

    /* JADX WARNING: type inference failed for: r10v16, types: [com.tplink.tpm5.component.dashboard.bean.ExtraTimeRequestBean] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.tplink.apps.network.notification.model.CloudMessageBean b(com.google.firebase.messaging.RemoteMessage r10) {
        /*
            r9 = this;
            com.tplink.apps.network.notification.model.CloudMessageBean r0 = super.b(r10)
            java.util.Map r10 = r10.getData()
            java.lang.String r1 = "nbuMsgType"
            java.lang.String r1 = r9.m(r10, r1)
            boolean r2 = xd.b.i(r1)
            if (r2 != 0) goto L_0x0086
            java.lang.String r2 = "deviceId"
            java.lang.String r4 = r9.m(r10, r2)
            java.lang.String r2 = "profileId"
            java.lang.String r5 = r9.m(r10, r2)
            java.lang.String r2 = "ownerName"
            java.lang.String r6 = r9.m(r10, r2)
            java.lang.String r2 = "todayTotalAllowTime"
            java.lang.String r2 = r9.m(r10, r2)
            java.lang.String r3 = "url"
            java.lang.String r8 = r9.m(r10, r3)
            java.lang.String r3 = "urlType"
            java.lang.String r7 = r9.m(r10, r3)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r3 = "OKHTTP buildCloudMessage"
            r10.append(r3)
            r10.append(r1)
            java.lang.String r10 = r10.toString()
            td.a.c(r10)
            r10 = 10
            java.lang.String r10 = java.lang.String.valueOf(r10)
            boolean r10 = r10.equals(r1)
            if (r10 == 0) goto L_0x006a
            com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r10 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.HOME_CARE_MORE_INTERNET_TIME
            java.lang.String r10 = r10.getName()
            r0.setMessageType(r10)
            com.tplink.tpm5.component.dashboard.bean.ExtraTimeRequestBean r10 = new com.tplink.tpm5.component.dashboard.bean.ExtraTimeRequestBean
            r10.<init>(r4, r5, r6, r2)
        L_0x0066:
            r0.setTag(r10)
            goto L_0x0086
        L_0x006a:
            r10 = 11
            java.lang.String r10 = java.lang.String.valueOf(r10)
            boolean r10 = r10.equals(r1)
            if (r10 == 0) goto L_0x0086
            com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType r10 = com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType.HOME_CARE_WEBSITE_ACCESS_REQUEST
            java.lang.String r10 = r10.getName()
            r0.setMessageType(r10)
            com.tplink.tpm5.component.dashboard.bean.WebsiteAccessRequestBean r10 = new com.tplink.tpm5.component.dashboard.bean.WebsiteAccessRequestBean
            r3 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            goto L_0x0066
        L_0x0086:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.parentalcontrol.avira.homecare.notification.a.b(com.google.firebase.messaging.RemoteMessage):com.tplink.apps.network.notification.model.CloudMessageBean");
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        return new ya.a(EnumMsgSubscribeType.PARENTAL_INSIGHT_WEBSITE.getName(), R.string.m6_setting_setting_parent_control, R.string.m6_advanced_notify_parental_insight_content);
    }

    public List<String> f() {
        return Arrays.asList(new String[]{EnumMsgSubscribeType.HOME_CARE_MORE_INTERNET_TIME.getName(), EnumMsgSubscribeType.HOME_CARE_WEBSITE_ACCESS_REQUEST.getName()});
    }

    /* access modifiers changed from: protected */
    public void g(CloudMessageBean cloudMessageBean) {
        super.g(cloudMessageBean);
        Serializable tag = cloudMessageBean.getTag();
        if (tag instanceof ExtraTimeRequestBean) {
            b.m().n(new yf.a(e.f68406u, (ExtraTimeRequestBean) tag, cloudMessageBean.getMessageId()), 900);
        } else if (tag instanceof WebsiteAccessRequestBean) {
            b.m().n(new yf.a(e.f68408v, (WebsiteAccessRequestBean) tag, cloudMessageBean.getMessageId()), 900);
        } else {
            b.m().n(new yf.a(e.f68406u, null, cloudMessageBean.getMessageId()), 900);
            b.m().n(new yf.a(e.f68408v, null, cloudMessageBean.getMessageId()), 900);
        }
    }

    /* access modifiers changed from: protected */
    public void j(CloudMessageBean cloudMessageBean, c cVar, boolean z10) {
        b m10;
        yf.a aVar;
        super.j(cloudMessageBean, cVar, z10);
        if (z10) {
            if (cloudMessageBean.getTag() instanceof ExtraTimeRequestBean) {
                m10 = b.m();
                aVar = new yf.a(e.f68406u, (ExtraTimeRequestBean) cloudMessageBean.getTag(), cloudMessageBean.getMessageId());
            } else if (cloudMessageBean.getTag() instanceof WebsiteAccessRequestBean) {
                m10 = b.m();
                aVar = new yf.a(e.f68408v, (WebsiteAccessRequestBean) cloudMessageBean.getTag(), cloudMessageBean.getMessageId());
            } else {
                return;
            }
            m10.n(aVar, 900);
        }
    }

    public Intent k(Context context, CloudMessageBean cloudMessageBean, c cVar) {
        return com.tplink.tpm5.component.core.notification.a.l(context, cVar);
    }
}

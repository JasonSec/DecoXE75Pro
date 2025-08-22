package com.tplink.tpm5.component.network.message.repository;

import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplink.cloud.bean.push.result.NotificationMsgListResult;
import ol.o;

public final /* synthetic */ class l implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f74136a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Long f74137b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ NotificationMsgParam f74138c;

    public /* synthetic */ l(p pVar, Long l10, NotificationMsgParam notificationMsgParam) {
        this.f74136a = pVar;
        this.f74137b = l10;
        this.f74138c = notificationMsgParam;
    }

    public final Object apply(Object obj) {
        return this.f74136a.T(this.f74137b, this.f74138c, (NotificationMsgListResult) obj);
    }
}

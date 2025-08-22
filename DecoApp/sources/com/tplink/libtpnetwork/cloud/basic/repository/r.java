package com.tplink.libtpnetwork.cloud.basic.repository;

import com.tplink.cloud.context.TCAccountBean;
import ol.o;

public final /* synthetic */ class r implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TCMessagePushRepository f56047a;

    public /* synthetic */ r(TCMessagePushRepository tCMessagePushRepository) {
        this.f56047a = tCMessagePushRepository;
    }

    public final Object apply(Object obj) {
        return TCMessagePushRepository.w3(this.f56047a, (TCAccountBean) obj);
    }
}

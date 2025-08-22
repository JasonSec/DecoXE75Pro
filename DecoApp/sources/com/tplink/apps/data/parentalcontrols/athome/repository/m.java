package com.tplink.apps.data.parentalcontrols.athome.repository;

import java.util.List;
import java.util.concurrent.Callable;

public final /* synthetic */ class m implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f28809a;

    public /* synthetic */ m(List list) {
        this.f28809a = list;
    }

    public final Object call() {
        return AtHomeInsightsIntegratedCloudRepository.V2(this.f28809a);
    }
}

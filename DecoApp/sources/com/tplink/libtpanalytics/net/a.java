package com.tplink.libtpanalytics.net;

import com.tplink.cloud.bean.webservice.params.DataCollectRequestParams;
import ol.o;

public final /* synthetic */ class a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPCloudManager f55251a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f55252b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DataCollectRequestParams f55253c;

    public /* synthetic */ a(TPCloudManager tPCloudManager, String str, DataCollectRequestParams dataCollectRequestParams) {
        this.f55251a = tPCloudManager;
        this.f55252b = str;
        this.f55253c = dataCollectRequestParams;
    }

    public final Object apply(Object obj) {
        return this.f55251a.t2(this.f55252b, this.f55253c, (String) obj);
    }
}

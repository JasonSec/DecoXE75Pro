package com.tplink.apps.network.tapo.repository;

import com.tplink.apps.network.tapo.bean.quicksetup.params.WirelessScanInfoParams;
import com.tplink.apps.network.tapo.bean.quicksetup.result.WirelessScanInfoResult;
import java.util.List;
import ol.o;

public final /* synthetic */ class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f44788a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WirelessScanInfoParams f44789b;

    public /* synthetic */ b(List list, WirelessScanInfoParams wirelessScanInfoParams) {
        this.f44788a = list;
        this.f44789b = wirelessScanInfoParams;
    }

    public final Object apply(Object obj) {
        return i.z(this.f44788a, this.f44789b, (WirelessScanInfoResult) obj);
    }
}

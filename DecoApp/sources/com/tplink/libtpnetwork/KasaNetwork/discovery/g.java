package com.tplink.libtpnetwork.KasaNetwork.discovery;

import com.tplink.apps.network.tdp.bean.TDPIoTDevice;
import oa.c;

public final /* synthetic */ class g implements ol.g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f55953a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f55954b;

    public /* synthetic */ g(i iVar, c cVar) {
        this.f55953a = iVar;
        this.f55954b = cVar;
    }

    public final void accept(Object obj) {
        this.f55953a.y(this.f55954b, (TDPIoTDevice) obj);
    }
}

package com.tplink.tpresourceupdate;

import com.tplink.cloud.bean.ota.result.OtaResult;
import java.util.List;
import ol.g;
import pk.b;

public final /* synthetic */ class o implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f80032a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f80033b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f80034c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ b f80035d;

    public /* synthetic */ o(p pVar, List list, long j10, b bVar) {
        this.f80032a = pVar;
        this.f80033b = list;
        this.f80034c = j10;
        this.f80035d = bVar;
    }

    public final void accept(Object obj) {
        p.u(this.f80032a, this.f80033b, this.f80034c, this.f80035d, (OtaResult) obj);
    }
}

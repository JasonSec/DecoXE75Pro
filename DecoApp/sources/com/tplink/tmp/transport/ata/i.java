package com.tplink.tmp.transport.ata;

import com.tplink.tmp.transport.TransportLayerException;
import com.tplink.tmp.transport.a;
import mb.d;
import xd.b;

public class i extends a {

    /* renamed from: g  reason: collision with root package name */
    private String f57989g;

    /* renamed from: h  reason: collision with root package name */
    private String f57990h;

    /* renamed from: i  reason: collision with root package name */
    private d f57991i;

    public i(String str, String str2, d dVar) {
        super(g.f57986n, -1);
        this.f57989g = str;
        this.f57990h = str2;
        this.f57991i = dVar;
    }

    public void h() throws TransportLayerException {
        if (b.i(this.f57989g)) {
            throw new ATATransportLayerException(ATATransportLayerException.ERR_INVALID_TRANSPORT_PARAMS_HOST_EMPTY);
        } else if (b.i(this.f57990h)) {
            throw new ATATransportLayerException(-1301);
        }
    }

    public d n() {
        return this.f57991i;
    }

    public String o() {
        return this.f57990h;
    }

    public String p() {
        return this.f57989g;
    }

    public void q(d dVar) {
        this.f57991i = dVar;
    }

    public void r(String str) {
        this.f57990h = str;
    }

    public void s(String str) {
        this.f57989g = str;
    }
}

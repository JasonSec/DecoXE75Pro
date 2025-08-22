package com.tplink.apps.network.kasa.base.client;

import com.tplink.apps.network.kasa.base.client.tcp.TCPResponse;
import com.tplink.apps.network.kasa.base.client.tcp.c;
import com.tplink.apps.network.kasa.base.client.tcp.d;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.base.protocol.IOTResponse;
import oa.e;

public class g extends a {

    /* renamed from: d  reason: collision with root package name */
    public static final int f44094d = 9999;

    /* renamed from: e  reason: collision with root package name */
    public static final int f44095e = 10000;

    /* renamed from: f  reason: collision with root package name */
    public static final int f44096f = 20000;

    public g(IOTRequest iOTRequest, Object obj) {
        super(iOTRequest, obj);
    }

    private e b() {
        return d.c();
    }

    /* renamed from: c */
    public TPDeviceResponse e() {
        TPDeviceResponse tPDeviceResponse;
        try {
            String s02 = com.tplink.apps.network.kasa.util.g.s0(this.f44091c);
            e b10 = b();
            DeviceContext Z = com.tplink.apps.network.kasa.util.d.Z(this.f44089a);
            if (Z == null) {
                Z = com.tplink.apps.network.kasa.util.d.B(this.f44089a);
            }
            c cVar = new c(this.f44089a.getRequestId(), Z.getIPAddress(), 9999, f.i(s02.getBytes()), b10);
            cVar.k(20000);
            cVar.h(10000);
            TCPResponse g10 = cVar.g();
            if (g10.getData() != null) {
                return new TPDeviceResponse((IOTResponse) null, (Exception) null, new String(f.h(g10.getData())));
            }
            if (g10.getException() == null) {
                return new TPDeviceResponse();
            }
            tPDeviceResponse = new TPDeviceResponse((IOTResponse) null, g10.getException(), (String) null);
            return tPDeviceResponse;
        } catch (Exception e10) {
            tPDeviceResponse = new TPDeviceResponse((IOTResponse) null, e10, (String) null);
        }
    }
}

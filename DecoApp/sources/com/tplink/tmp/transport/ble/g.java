package com.tplink.tmp.transport.ble;

import com.tplink.tmp.transport.TransportLayerException;
import com.tplink.tmp.transport.a;

public class g extends a {

    /* renamed from: g  reason: collision with root package name */
    private String f58005g;

    /* renamed from: h  reason: collision with root package name */
    private String f58006h;

    /* renamed from: i  reason: collision with root package name */
    private String f58007i;

    /* renamed from: j  reason: collision with root package name */
    private String f58008j;

    /* renamed from: k  reason: collision with root package name */
    private int f58009k;

    public g(String str, String str2, String str3, String str4, int i10) {
        super(e.f58000n, -1);
        this.f58005g = str;
        this.f58006h = str2;
        this.f58007i = str3;
        this.f58008j = str4;
        this.f58009k = i10;
    }

    public void h() throws TransportLayerException {
        if (this.f58005g == null || this.f58006h == null || this.f58007i == null || this.f58008j == null || this.f58009k < 20) {
            throw new BLETransportLayerException(BLETransportLayerException.ERR_TRANSPORT_PARAMS_BLE_DEVICE_ADDRESS_EMPTY);
        }
    }

    public String n() {
        return this.f58005g;
    }

    public int o() {
        return this.f58009k;
    }

    public String p() {
        return this.f58007i;
    }

    public String q() {
        return this.f58006h;
    }

    public String r() {
        return this.f58008j;
    }

    public void s(String str) {
        this.f58005g = str;
    }

    public void t(int i10) {
        this.f58009k = i10;
    }

    public void u(String str) {
        this.f58007i = str;
    }

    public void v(String str) {
        this.f58006h = str;
    }

    public void w(String str) {
        this.f58008j = str;
    }
}

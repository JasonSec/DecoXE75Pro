package jd;

import com.tplink.libtpnetwork.IoTNetwork.TPIoTDeviceContext;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private int f67058a;

    /* renamed from: b  reason: collision with root package name */
    private TPIoTDeviceContext f67059b;

    public a() {
        this.f67058a = -1;
    }

    public a(int i10) {
        this.f67058a = i10;
    }

    public a(int i10, TPIoTDeviceContext tPIoTDeviceContext) {
        this.f67058a = i10;
        this.f67059b = tPIoTDeviceContext;
    }

    public a(boolean z10, TPIoTDeviceContext tPIoTDeviceContext) {
        int i10 = -1;
        this.f67058a = -1;
        this.f67058a = z10 ? 0 : i10;
        this.f67059b = tPIoTDeviceContext;
    }

    public String a() {
        TPIoTDeviceContext tPIoTDeviceContext = this.f67059b;
        if (tPIoTDeviceContext == null) {
            return null;
        }
        return tPIoTDeviceContext.getDeviceIdMD5();
    }

    public String b() {
        TPIoTDeviceContext tPIoTDeviceContext = this.f67059b;
        if (tPIoTDeviceContext == null) {
            return null;
        }
        return tPIoTDeviceContext.getMac();
    }

    public int c() {
        return this.f67058a;
    }

    public TPIoTDeviceContext d() {
        return this.f67059b;
    }

    public boolean e() {
        return this.f67058a == 0;
    }

    public void f(TPIoTDeviceContext tPIoTDeviceContext) {
        this.f67059b = tPIoTDeviceContext;
    }
}

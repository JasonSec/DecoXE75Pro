package com.tplink.base.util.wireless.ssdp;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private int f45808a = 1;

    /* renamed from: b  reason: collision with root package name */
    private String f45809b;

    public b(String str) {
        this.f45809b = str;
    }

    public int a() {
        return this.f45808a;
    }

    public String b() {
        return this.f45809b;
    }

    public void c(int i10) {
        this.f45808a = i10;
    }

    public void d(String str) {
        this.f45809b = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a.f45794d);
        sb2.append("\r\n");
        sb2.append(a.f45795e);
        sb2.append("\r\n");
        sb2.append(a.f45796f);
        sb2.append("\r\n");
        sb2.append("MX:" + this.f45808a);
        sb2.append("\r\n");
        sb2.append(this.f45809b);
        sb2.append("\r\n");
        sb2.append("\r\n");
        return sb2.toString();
    }
}

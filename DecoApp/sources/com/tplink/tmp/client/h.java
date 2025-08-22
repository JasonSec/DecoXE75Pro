package com.tplink.tmp.client;

import com.tplink.tmp.exception.TPGeneralNetworkException;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private int f57902a;

    /* renamed from: b  reason: collision with root package name */
    private String f57903b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f57904c;

    public h(int i10) {
        this.f57902a = i10;
        this.f57903b = TPGeneralNetworkException.getErrMsg(i10);
    }

    public h(int i10, String str) {
        this.f57902a = i10;
        this.f57903b = str;
    }

    public h(int i10, String str, byte[] bArr) {
        this.f57902a = i10;
        this.f57903b = str;
        this.f57904c = bArr;
    }

    public h(int i10, byte[] bArr) {
        this.f57902a = i10;
        this.f57903b = TPGeneralNetworkException.getErrMsg(i10);
        this.f57904c = bArr;
    }

    public int a() {
        return this.f57902a;
    }

    public String b() {
        return this.f57903b;
    }

    public byte[] c() {
        return this.f57904c;
    }

    public void d(int i10) {
        this.f57902a = i10;
    }

    public void e(String str) {
        this.f57903b = str;
    }

    public void f(byte[] bArr) {
        this.f57904c = bArr;
    }
}

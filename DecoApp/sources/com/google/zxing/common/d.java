package com.google.zxing.common;

import java.util.List;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f26999a;

    /* renamed from: b  reason: collision with root package name */
    private int f27000b;

    /* renamed from: c  reason: collision with root package name */
    private final String f27001c;

    /* renamed from: d  reason: collision with root package name */
    private final List<byte[]> f27002d;

    /* renamed from: e  reason: collision with root package name */
    private final String f27003e;

    /* renamed from: f  reason: collision with root package name */
    private Integer f27004f;

    /* renamed from: g  reason: collision with root package name */
    private Integer f27005g;

    /* renamed from: h  reason: collision with root package name */
    private Object f27006h;

    /* renamed from: i  reason: collision with root package name */
    private final int f27007i;

    /* renamed from: j  reason: collision with root package name */
    private final int f27008j;

    public d(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    public d(byte[] bArr, String str, List<byte[]> list, String str2, int i10, int i11) {
        this.f26999a = bArr;
        this.f27000b = bArr == null ? 0 : bArr.length * 8;
        this.f27001c = str;
        this.f27002d = list;
        this.f27003e = str2;
        this.f27007i = i11;
        this.f27008j = i10;
    }

    public List<byte[]> a() {
        return this.f27002d;
    }

    public String b() {
        return this.f27003e;
    }

    public Integer c() {
        return this.f27005g;
    }

    public Integer d() {
        return this.f27004f;
    }

    public int e() {
        return this.f27000b;
    }

    public Object f() {
        return this.f27006h;
    }

    public byte[] g() {
        return this.f26999a;
    }

    public int h() {
        return this.f27007i;
    }

    public int i() {
        return this.f27008j;
    }

    public String j() {
        return this.f27001c;
    }

    public boolean k() {
        return this.f27007i >= 0 && this.f27008j >= 0;
    }

    public void l(Integer num) {
        this.f27005g = num;
    }

    public void m(Integer num) {
        this.f27004f = num;
    }

    public void n(int i10) {
        this.f27000b = i10;
    }

    public void o(Object obj) {
        this.f27006h = obj;
    }
}

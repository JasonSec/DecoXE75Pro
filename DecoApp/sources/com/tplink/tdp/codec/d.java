package com.tplink.tdp.codec;

import pe.j;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private final String f57621a;

    /* renamed from: b  reason: collision with root package name */
    private final j f57622b;

    public d(String str, j jVar) {
        this.f57621a = str;
        this.f57622b = jVar;
    }

    public byte[] a() {
        byte[] a10;
        String str = this.f57621a;
        if (str == null && this.f57622b == null) {
            return new byte[0];
        }
        byte[] bytes = str == null ? new byte[0] : str.getBytes();
        int length = 1008 - bytes.length;
        if (length <= 0 || (a10 = this.f57622b.a(length)) == null || a10.length == 0) {
            return bytes;
        }
        byte[] bArr = new byte[(bytes.length + a10.length)];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        System.arraycopy(a10, 0, bArr, bytes.length, a10.length);
        return bArr;
    }
}

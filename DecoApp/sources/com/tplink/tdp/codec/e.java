package com.tplink.tdp.codec;

import com.tplink.libtputility.tlv.a;
import pe.g;
import pe.i;
import pe.j;

public class e<T extends i> implements c<T> {

    /* renamed from: d  reason: collision with root package name */
    private static final a f57623d = new a();

    /* renamed from: a  reason: collision with root package name */
    protected final Class<T> f57624a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f57625b;

    /* renamed from: c  reason: collision with root package name */
    protected byte[] f57626c = null;

    public e(Class<T> cls, String str) {
        this.f57624a = cls;
        this.f57625b = str;
    }

    public T decode(g<T> gVar, byte[] bArr) {
        try {
            T t10 = (i) f57623d.c(bArr, this.f57624a);
            if (t10 != null) {
                t10.setTtl(System.currentTimeMillis());
            }
            return t10;
        } catch (Exception unused) {
            return null;
        }
    }

    public byte[] encode(g<T> gVar) {
        if (this.f57626c == null) {
            this.f57626c = new d(this.f57625b, (j) null).a();
        }
        return this.f57626c;
    }
}

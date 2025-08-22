package org.bouncycastle.asn1.eac;

import java.io.UnsupportedEncodingException;

public class e {

    /* renamed from: d  reason: collision with root package name */
    private static final String f96146d = "ISO-8859-1";

    /* renamed from: a  reason: collision with root package name */
    private String f96147a;

    /* renamed from: b  reason: collision with root package name */
    private String f96148b;

    /* renamed from: c  reason: collision with root package name */
    private String f96149c;

    public e(String str, String str2, String str3) {
        this.f96147a = str;
        this.f96148b = str2;
        this.f96149c = str3;
    }

    e(byte[] bArr) {
        try {
            String str = new String(bArr, "ISO-8859-1");
            this.f96147a = str.substring(0, 2);
            this.f96148b = str.substring(2, str.length() - 5);
            this.f96149c = str.substring(str.length() - 5);
        } catch (UnsupportedEncodingException e10) {
            throw new IllegalStateException(e10.toString());
        }
    }

    public String a() {
        return this.f96147a;
    }

    public byte[] b() {
        try {
            return (this.f96147a + this.f96148b + this.f96149c).getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e10) {
            throw new IllegalStateException(e10.toString());
        }
    }

    public String c() {
        return this.f96148b;
    }

    public String d() {
        return this.f96149c;
    }
}

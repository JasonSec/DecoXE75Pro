package org.bouncycastle.cert.dane;

import java.io.IOException;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.util.a;

public class b {

    /* renamed from: d  reason: collision with root package name */
    public static final int f97922d = 0;

    /* renamed from: e  reason: collision with root package name */
    public static final int f97923e = 1;

    /* renamed from: f  reason: collision with root package name */
    public static final int f97924f = 2;

    /* renamed from: g  reason: collision with root package name */
    public static final int f97925g = 3;

    /* renamed from: h  reason: collision with root package name */
    static final int f97926h = 0;

    /* renamed from: i  reason: collision with root package name */
    static final int f97927i = 1;

    /* renamed from: j  reason: collision with root package name */
    static final int f97928j = 2;

    /* renamed from: a  reason: collision with root package name */
    private final String f97929a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f97930b;

    /* renamed from: c  reason: collision with root package name */
    private final X509CertificateHolder f97931c;

    public b(String str, byte[] bArr) throws IOException {
        this(str, a.W(bArr, 0, 3), new X509CertificateHolder(a.W(bArr, 3, bArr.length)));
    }

    b(String str, byte[] bArr, X509CertificateHolder x509CertificateHolder) {
        this.f97930b = bArr;
        this.f97929a = str;
        this.f97931c = x509CertificateHolder;
    }

    public static boolean e(byte[] bArr) {
        byte b10 = bArr[0];
        return (b10 >= 0 || b10 <= 3) && bArr[1] == 0 && bArr[2] == 0;
    }

    public X509CertificateHolder a() {
        return this.f97931c;
    }

    public String b() {
        return this.f97929a;
    }

    public byte[] c() {
        return a.p(this.f97930b);
    }

    public byte[] d() throws IOException {
        byte[] encoded = this.f97931c.getEncoded();
        byte[] bArr = this.f97930b;
        byte[] bArr2 = new byte[(bArr.length + encoded.length)];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        System.arraycopy(encoded, 0, bArr2, this.f97930b.length, encoded.length);
        return bArr2;
    }
}

package org.bouncycastle.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.nist.d;
import org.bouncycastle.asn1.x9.r;

public class m implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private final String f99475a;

    /* renamed from: b  reason: collision with root package name */
    private final int f99476b;

    /* renamed from: c  reason: collision with root package name */
    private final AlgorithmParameterSpec f99477c;

    /* renamed from: d  reason: collision with root package name */
    private final org.bouncycastle.asn1.x509.b f99478d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f99479e;

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f99480a;

        /* renamed from: b  reason: collision with root package name */
        private final int f99481b;

        /* renamed from: c  reason: collision with root package name */
        private AlgorithmParameterSpec f99482c;

        /* renamed from: d  reason: collision with root package name */
        private org.bouncycastle.asn1.x509.b f99483d;

        /* renamed from: e  reason: collision with root package name */
        private byte[] f99484e;

        public b(String str, int i10) {
            this(str, i10, (byte[]) null);
        }

        public b(String str, int i10, byte[] bArr) {
            this.f99480a = str;
            this.f99481b = i10;
            this.f99483d = new org.bouncycastle.asn1.x509.b(r.Z9, new org.bouncycastle.asn1.x509.b(d.f96586c));
            this.f99484e = bArr == null ? new byte[0] : org.bouncycastle.util.a.p(bArr);
        }

        public m a() {
            return new m(this.f99480a, this.f99481b, this.f99482c, this.f99483d, this.f99484e);
        }

        public b b(org.bouncycastle.asn1.x509.b bVar) {
            this.f99483d = bVar;
            return this;
        }

        public b c(AlgorithmParameterSpec algorithmParameterSpec) {
            this.f99482c = algorithmParameterSpec;
            return this;
        }
    }

    private m(String str, int i10, AlgorithmParameterSpec algorithmParameterSpec, org.bouncycastle.asn1.x509.b bVar, byte[] bArr) {
        this.f99475a = str;
        this.f99476b = i10;
        this.f99477c = algorithmParameterSpec;
        this.f99478d = bVar;
        this.f99479e = bArr;
    }

    public org.bouncycastle.asn1.x509.b a() {
        return this.f99478d;
    }

    public String b() {
        return this.f99475a;
    }

    public int c() {
        return this.f99476b;
    }

    public byte[] d() {
        return org.bouncycastle.util.a.p(this.f99479e);
    }

    public AlgorithmParameterSpec e() {
        return this.f99477c;
    }
}

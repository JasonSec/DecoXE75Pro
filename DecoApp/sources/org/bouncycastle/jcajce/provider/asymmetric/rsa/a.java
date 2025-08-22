package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.io.IOException;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.bouncycastle.asn1.d2;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.pkcs.a0;
import org.bouncycastle.asn1.pkcs.s;
import org.bouncycastle.asn1.pkcs.w;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.jcajce.provider.util.d;
import org.bouncycastle.jcajce.util.f;

public abstract class a extends AlgorithmParametersSpi {

    /* renamed from: org.bouncycastle.jcajce.provider.asymmetric.rsa.a$a  reason: collision with other inner class name */
    public static class C0632a extends a {

        /* renamed from: a  reason: collision with root package name */
        OAEPParameterSpec f99018a;

        /* access modifiers changed from: protected */
        public AlgorithmParameterSpec b(Class cls) throws InvalidParameterSpecException {
            if (cls == OAEPParameterSpec.class || cls == AlgorithmParameterSpec.class) {
                return this.f99018a;
            }
            throw new InvalidParameterSpecException("unknown parameter spec passed to OAEP parameters object.");
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded() {
            y b10 = d.b(this.f99018a.getDigestAlgorithm());
            d2 d2Var = d2.f96091b;
            try {
                return new w(new org.bouncycastle.asn1.x509.b(b10, d2Var), new org.bouncycastle.asn1.x509.b(s.f96810g5, new org.bouncycastle.asn1.x509.b(d.b(((MGF1ParameterSpec) this.f99018a.getMGFParameters()).getDigestAlgorithm()), d2Var)), new org.bouncycastle.asn1.x509.b(s.f96813h5, new f2(((PSource.PSpecified) this.f99018a.getPSource()).getValue()))).G(j.f96487a);
            } catch (IOException unused) {
                throw new RuntimeException("Error encoding OAEPParameters");
            }
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded(String str) {
            if (a(str) || str.equalsIgnoreCase("X.509")) {
                return engineGetEncoded();
            }
            return null;
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (algorithmParameterSpec instanceof OAEPParameterSpec) {
                this.f99018a = (OAEPParameterSpec) algorithmParameterSpec;
                return;
            }
            throw new InvalidParameterSpecException("OAEPParameterSpec required to initialise an OAEP algorithm parameters object");
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr) throws IOException {
            try {
                w K = w.K(bArr);
                if (K.L().J().T(s.f96810g5)) {
                    this.f99018a = new OAEPParameterSpec(f.a(K.J().J()), OAEPParameterSpec.DEFAULT.getMGFAlgorithm(), new MGF1ParameterSpec(f.a(org.bouncycastle.asn1.x509.b.K(K.L().Q()).J())), new PSource.PSpecified(z.Z(K.Q().Q()).b0()));
                    return;
                }
                throw new IOException("unknown mask generation function: " + K.L().J());
            } catch (ClassCastException unused) {
                throw new IOException("Not a valid OAEP Parameter encoding.");
            } catch (ArrayIndexOutOfBoundsException unused2) {
                throw new IOException("Not a valid OAEP Parameter encoding.");
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr, String str) throws IOException {
            if (str.equalsIgnoreCase("X.509") || str.equalsIgnoreCase("ASN.1")) {
                engineInit(bArr);
                return;
            }
            throw new IOException("Unknown parameter format " + str);
        }

        /* access modifiers changed from: protected */
        public String engineToString() {
            return "OAEP Parameters";
        }
    }

    public static class b extends a {

        /* renamed from: a  reason: collision with root package name */
        PSSParameterSpec f99019a;

        /* access modifiers changed from: protected */
        public AlgorithmParameterSpec b(Class cls) throws InvalidParameterSpecException {
            if (cls == PSSParameterSpec.class || cls == AlgorithmParameterSpec.class) {
                return this.f99019a;
            }
            throw new InvalidParameterSpecException("unknown parameter spec passed to PSS parameters object.");
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded() throws IOException {
            PSSParameterSpec pSSParameterSpec = this.f99019a;
            y b10 = d.b(pSSParameterSpec.getDigestAlgorithm());
            d2 d2Var = d2.f96091b;
            org.bouncycastle.asn1.x509.b bVar = new org.bouncycastle.asn1.x509.b(b10, d2Var);
            MGF1ParameterSpec mGF1ParameterSpec = (MGF1ParameterSpec) pSSParameterSpec.getMGFParameters();
            if (mGF1ParameterSpec != null) {
                return new a0(bVar, new org.bouncycastle.asn1.x509.b(s.f96810g5, new org.bouncycastle.asn1.x509.b(d.b(mGF1ParameterSpec.getDigestAlgorithm()), d2Var)), new t((long) pSSParameterSpec.getSaltLength()), new t((long) pSSParameterSpec.getTrailerField())).G(j.f96487a);
            }
            return new a0(bVar, new org.bouncycastle.asn1.x509.b(pSSParameterSpec.getMGFAlgorithm().equals("SHAKE128") ? org.bouncycastle.asn1.nist.d.f96606m : org.bouncycastle.asn1.nist.d.f96608n), new t((long) pSSParameterSpec.getSaltLength()), new t((long) pSSParameterSpec.getTrailerField())).G(j.f96487a);
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded(String str) throws IOException {
            if (str.equalsIgnoreCase("X.509") || str.equalsIgnoreCase("ASN.1")) {
                return engineGetEncoded();
            }
            return null;
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (algorithmParameterSpec instanceof PSSParameterSpec) {
                this.f99019a = (PSSParameterSpec) algorithmParameterSpec;
                return;
            }
            throw new InvalidParameterSpecException("PSSParameterSpec required to initialise an PSS algorithm parameters object");
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr) throws IOException {
            try {
                a0 K = a0.K(bArr);
                y J = K.L().J();
                if (J.T(s.f96810g5)) {
                    this.f99019a = new PSSParameterSpec(f.a(K.J().J()), PSSParameterSpec.DEFAULT.getMGFAlgorithm(), new MGF1ParameterSpec(f.a(org.bouncycastle.asn1.x509.b.K(K.L().Q()).J())), K.Q().intValue(), K.S().intValue());
                    return;
                }
                y yVar = org.bouncycastle.asn1.nist.d.f96606m;
                if (!J.T(yVar)) {
                    if (!J.T(org.bouncycastle.asn1.nist.d.f96608n)) {
                        throw new IOException("unknown mask generation function: " + K.L().J());
                    }
                }
                this.f99019a = new PSSParameterSpec(f.a(K.J().J()), J.T(yVar) ? "SHAKE128" : "SHAKE256", (AlgorithmParameterSpec) null, K.Q().intValue(), K.S().intValue());
            } catch (ClassCastException unused) {
                throw new IOException("Not a valid PSS Parameter encoding.");
            } catch (ArrayIndexOutOfBoundsException unused2) {
                throw new IOException("Not a valid PSS Parameter encoding.");
            }
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr, String str) throws IOException {
            if (a(str) || str.equalsIgnoreCase("X.509")) {
                engineInit(bArr);
                return;
            }
            throw new IOException("Unknown parameter format " + str);
        }

        /* access modifiers changed from: protected */
        public String engineToString() {
            return "PSS Parameters";
        }
    }

    /* access modifiers changed from: protected */
    public boolean a(String str) {
        return str == null || str.equals("ASN.1");
    }

    /* access modifiers changed from: protected */
    public abstract AlgorithmParameterSpec b(Class cls) throws InvalidParameterSpecException;

    /* access modifiers changed from: protected */
    public AlgorithmParameterSpec engineGetParameterSpec(Class cls) throws InvalidParameterSpecException {
        if (cls != null) {
            return b(cls);
        }
        throw new NullPointerException("argument to getParameterSpec must not be null");
    }
}

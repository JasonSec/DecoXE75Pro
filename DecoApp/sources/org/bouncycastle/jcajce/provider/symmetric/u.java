package org.bouncycastle.jcajce.provider.symmetric;

import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.pkcs.o;
import org.bouncycastle.asn1.pkcs.s;

public class u {

    public static class a extends org.bouncycastle.jcajce.provider.symmetric.util.b {

        /* renamed from: a  reason: collision with root package name */
        o f99319a;

        /* access modifiers changed from: protected */
        public AlgorithmParameterSpec b(Class cls) throws InvalidParameterSpecException {
            if (cls == PBEParameterSpec.class || cls == AlgorithmParameterSpec.class) {
                return new PBEParameterSpec(this.f99319a.L(), this.f99319a.K().intValue());
            }
            throw new InvalidParameterSpecException("unknown parameter spec passed to PBKDF1 PBE parameters object.");
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded() {
            try {
                return this.f99319a.G(j.f96487a);
            } catch (IOException e10) {
                throw new RuntimeException("Oooops! " + e10.toString());
            }
        }

        /* access modifiers changed from: protected */
        public byte[] engineGetEncoded(String str) {
            if (a(str)) {
                return engineGetEncoded();
            }
            return null;
        }

        /* access modifiers changed from: protected */
        public void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            if (algorithmParameterSpec instanceof PBEParameterSpec) {
                PBEParameterSpec pBEParameterSpec = (PBEParameterSpec) algorithmParameterSpec;
                this.f99319a = new o(pBEParameterSpec.getSalt(), pBEParameterSpec.getIterationCount());
                return;
            }
            throw new InvalidParameterSpecException("PBEParameterSpec required to initialise a PBKDF1 PBE parameters algorithm parameters object");
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr) throws IOException {
            this.f99319a = o.J(bArr);
        }

        /* access modifiers changed from: protected */
        public void engineInit(byte[] bArr, String str) throws IOException {
            if (a(str)) {
                engineInit(bArr);
                return;
            }
            throw new IOException("Unknown parameters format in PBKDF2 parameters object");
        }

        /* access modifiers changed from: protected */
        public String engineToString() {
            return "PBKDF1 Parameters";
        }
    }

    public static class b extends org.bouncycastle.jcajce.provider.util.a {

        /* renamed from: a  reason: collision with root package name */
        private static final String f99320a = u.class.getName();

        public void a(qo.a aVar) {
            aVar.addAlgorithm("AlgorithmParameters.PBKDF1", f99320a + "$AlgParams");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters." + s.f96846s5, "PBKDF1");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters." + s.f96852u5, "PBKDF1");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters." + s.f96855v5, "PBKDF1");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters." + s.f96858w5, "PBKDF1");
            aVar.addAlgorithm("Alg.Alias.AlgorithmParameters." + s.f96861x5, "PBKDF1");
        }
    }

    private u() {
    }
}

package cp;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.pqc.crypto.lms.LMOtsParameters;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters;

public class c implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private final LMSigParameters f98642a;

    /* renamed from: b  reason: collision with root package name */
    private final LMOtsParameters f98643b;

    public c(LMSigParameters lMSigParameters, LMOtsParameters lMOtsParameters) {
        this.f98642a = lMSigParameters;
        this.f98643b = lMOtsParameters;
    }

    public LMOtsParameters a() {
        return this.f98643b;
    }

    public LMSigParameters b() {
        return this.f98642a;
    }
}

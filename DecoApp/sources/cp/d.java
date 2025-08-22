package cp;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.pqc.crypto.lms.LMOtsParameters;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters;

public class d implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private final LMSigParameters f98644a;

    /* renamed from: b  reason: collision with root package name */
    private final LMOtsParameters f98645b;

    public d(LMSigParameters lMSigParameters, LMOtsParameters lMOtsParameters) {
        this.f98644a = lMSigParameters;
        this.f98645b = lMOtsParameters;
    }

    public LMOtsParameters a() {
        return this.f98645b;
    }

    public LMSigParameters b() {
        return this.f98644a;
    }
}

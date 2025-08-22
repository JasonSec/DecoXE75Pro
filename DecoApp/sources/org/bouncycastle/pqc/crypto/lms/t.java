package org.bouncycastle.pqc.crypto.lms;

public class t {

    /* renamed from: a  reason: collision with root package name */
    private final LMSigParameters f101493a;

    /* renamed from: b  reason: collision with root package name */
    private final LMOtsParameters f101494b;

    public t(LMSigParameters lMSigParameters, LMOtsParameters lMOtsParameters) {
        this.f101493a = lMSigParameters;
        this.f101494b = lMOtsParameters;
    }

    public LMOtsParameters a() {
        return this.f101494b;
    }

    public LMSigParameters b() {
        return this.f101493a;
    }
}

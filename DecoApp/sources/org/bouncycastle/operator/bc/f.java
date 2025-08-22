package org.bouncycastle.operator.bc;

import java.io.OutputStream;
import java.security.SecureRandom;
import org.bouncycastle.asn1.x509.b;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.e0;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.RuntimeOperatorException;

public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    private SecureRandom f101017a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public b f101018b;

    /* renamed from: c  reason: collision with root package name */
    private b f101019c;

    /* renamed from: d  reason: collision with root package name */
    protected l f101020d = j.f101034b;

    class a implements org.bouncycastle.operator.f {

        /* renamed from: a  reason: collision with root package name */
        private t f101021a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e0 f101022b;

        a(e0 e0Var) {
            this.f101022b = e0Var;
            this.f101021a = new t(e0Var);
        }

        public b a() {
            return f.this.f101018b;
        }

        public OutputStream getOutputStream() {
            return this.f101021a;
        }

        public byte[] getSignature() {
            try {
                return this.f101021a.a();
            } catch (CryptoException e10) {
                throw new RuntimeOperatorException("exception obtaining signature: " + e10.getMessage(), e10);
            }
        }
    }

    public f(b bVar, b bVar2) {
        this.f101018b = bVar;
        this.f101019c = bVar2;
    }

    public org.bouncycastle.operator.f b(c cVar) throws OperatorCreationException {
        e0 c10 = c(this.f101018b, this.f101019c);
        SecureRandom secureRandom = this.f101017a;
        if (secureRandom != null) {
            c10.a(true, new w1(cVar, secureRandom));
        } else {
            c10.a(true, cVar);
        }
        return new a(c10);
    }

    /* access modifiers changed from: protected */
    public abstract e0 c(b bVar, b bVar2) throws OperatorCreationException;

    public f d(SecureRandom secureRandom) {
        this.f101017a = secureRandom;
        return this;
    }
}

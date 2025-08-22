package org.bouncycastle.tsp.ers;

import java.io.IOException;
import java.util.Date;
import org.bouncycastle.asn1.tsp.b;
import org.bouncycastle.asn1.tsp.c;
import org.bouncycastle.asn1.tsp.g;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.f2;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.p;
import org.bouncycastle.tsp.TSPException;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private final g f102323a;

    /* renamed from: b  reason: collision with root package name */
    private final p f102324b;

    /* renamed from: c  reason: collision with root package name */
    private final c f102325c;

    public j(g gVar, p pVar) throws TSPException, ERSException {
        this.f102323a = gVar;
        this.f102324b = pVar;
        c[] K = gVar.K().K();
        b[] K2 = K[K.length - 1].K();
        this.f102325c = new c(K2[K2.length - 1], pVar);
    }

    public j(byte[] bArr, p pVar) throws TSPException, ERSException {
        this(g.Q(bArr), pVar);
    }

    public byte[] a() throws IOException {
        return this.f102323a.getEncoded();
    }

    public c b() {
        return this.f102325c;
    }

    public X509CertificateHolder c() {
        return this.f102325c.g();
    }

    public void d(f2 f2Var) throws TSPException {
        this.f102325c.j(f2Var);
    }

    public void e(g gVar, Date date) throws ERSException, OperatorCreationException {
        this.f102325c.k(gVar, date);
    }

    public void f(byte[] bArr, Date date) throws ERSException, OperatorCreationException {
        this.f102325c.l(bArr, date);
    }
}

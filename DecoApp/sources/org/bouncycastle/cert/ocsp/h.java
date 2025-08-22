package org.bouncycastle.cert.ocsp;

import java.io.IOException;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.ocsp.e;
import org.bouncycastle.asn1.ocsp.g;
import org.bouncycastle.asn1.ocsp.k;

public class h {

    /* renamed from: a  reason: collision with root package name */
    public static final int f97997a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f97998b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f97999c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f98000d = 3;

    /* renamed from: e  reason: collision with root package name */
    public static final int f98001e = 5;

    /* renamed from: f  reason: collision with root package name */
    public static final int f98002f = 6;

    public g a(int i10, Object obj) throws OCSPException {
        if (obj == null) {
            return new g(new g(new org.bouncycastle.asn1.ocsp.h(i10), (k) null));
        }
        if (obj instanceof a) {
            try {
                return new g(new g(new org.bouncycastle.asn1.ocsp.h(i10), new k(e.f96640b, new f2(((a) obj).getEncoded()))));
            } catch (IOException e10) {
                throw new OCSPException("can't encode object.", e10);
            }
        } else {
            throw new OCSPException("unknown response object");
        }
    }
}

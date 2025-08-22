package zl;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.security.auth.kerberos.KerberosKey;
import jcifs.pac.PACDecodingException;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.s1;
import org.bouncycastle.asn1.y;
import yl.a;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private a f98618a;

    public i(byte[] bArr) throws PACDecodingException {
        this(bArr, (KerberosKey[]) null);
    }

    public i(byte[] bArr, KerberosKey[] kerberosKeyArr) throws PACDecodingException {
        Class cls = s1.class;
        if (bArr.length > 0) {
            try {
                s sVar = new s((InputStream) new ByteArrayInputStream(bArr));
                s1 s1Var = (s1) a.c(cls, sVar);
                if (s1Var == null || !s1Var.h0()) {
                    throw new PACDecodingException("Malformed kerberos token");
                }
                sVar.close();
                s sVar2 = new s((InputStream) new ByteArrayInputStream(s1Var.a0()));
                if (((y) a.c(y.class, sVar2)).d0().equals("1.2.840.113554.1.2.2")) {
                    if (((sVar2.read() & 255) << 8) + (sVar2.read() & 255) == 1) {
                        s1 s1Var2 = (s1) a.c(cls, sVar2);
                        if (s1Var2 == null || !s1Var2.h0()) {
                            throw new PACDecodingException("Malformed kerberos token");
                        }
                        sVar2.close();
                        this.f98618a = new a(s1Var2.a0(), kerberosKeyArr);
                        return;
                    }
                    throw new PACDecodingException("Malformed kerberos token");
                }
                throw new PACDecodingException("Not a kerberos token");
            } catch (IOException e10) {
                throw new PACDecodingException("Malformed kerberos token", e10);
            }
        } else {
            throw new PACDecodingException("Empty kerberos token");
        }
    }

    public a a() {
        return this.f98618a;
    }

    public h b() {
        return this.f98618a.b();
    }
}

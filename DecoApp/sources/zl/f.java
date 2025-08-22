package zl;

import java.util.Map;
import javax.security.auth.kerberos.KerberosKey;
import jcifs.pac.PACDecodingException;
import yl.b;

public class f extends b {

    /* renamed from: a  reason: collision with root package name */
    private b f98613a;

    public f(byte[] bArr, Map<Integer, KerberosKey> map) throws PACDecodingException {
        this.f98613a = new b(bArr, map);
    }

    public b b() {
        return this.f98613a;
    }
}

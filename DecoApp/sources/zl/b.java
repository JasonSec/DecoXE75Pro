package zl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.security.auth.kerberos.KerberosKey;
import jcifs.pac.PACDecodingException;

public abstract class b {
    public static List<b> a(int i10, byte[] bArr, Map<Integer, KerberosKey> map) throws PACDecodingException {
        ArrayList arrayList = new ArrayList();
        if (i10 == 1) {
            return new g(bArr, map).b();
        }
        if (i10 != 128) {
            return arrayList;
        }
        arrayList.add(new f(bArr, map));
        return arrayList;
    }
}

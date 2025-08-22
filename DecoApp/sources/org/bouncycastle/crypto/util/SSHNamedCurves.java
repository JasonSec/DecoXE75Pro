package org.bouncycastle.crypto.util;

import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.nist.c;
import org.bouncycastle.asn1.sec.d;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.ec.a;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.k0;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.util.Strings;

public class SSHNamedCurves {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<y, String> f67696a = Collections.unmodifiableMap(new HashMap<y, String>() {
        {
            for (String str : SSHNamedCurves.f67697b.keySet()) {
                put(SSHNamedCurves.f67697b.get(str), str);
            }
        }
    });
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final Map<String, y> f67697b = Collections.unmodifiableMap(new HashMap<String, y>() {
        {
            put("nistp256", d.H);
            put("nistp384", d.A);
            put("nistp521", d.B);
            put("nistk163", d.f96959b);
            put("nistp192", d.G);
            put("nistp224", d.f96983z);
            put("nistk233", d.f96976s);
            put("nistb233", d.f96977t);
            put("nistk283", d.f96970m);
            put("nistk409", d.C);
            put("nistb409", d.D);
            put("nistt571", d.E);
        }
    });

    /* renamed from: c  reason: collision with root package name */
    private static final Map<String, String> f67698c = Collections.unmodifiableMap(new HashMap<String, String>() {
        {
            String[][] strArr = {new String[]{"secp256r1", "nistp256"}, new String[]{"secp384r1", "nistp384"}, new String[]{"secp521r1", "nistp521"}, new String[]{"sect163k1", "nistk163"}, new String[]{"secp192r1", "nistp192"}, new String[]{"secp224r1", "nistp224"}, new String[]{"sect233k1", "nistk233"}, new String[]{"sect233r1", "nistb233"}, new String[]{"sect283k1", "nistk283"}, new String[]{"sect409k1", "nistk409"}, new String[]{"sect409r1", "nistb409"}, new String[]{"sect571k1", "nistt571"}};
            for (int i10 = 0; i10 != 12; i10++) {
                String[] strArr2 = strArr[i10];
                put(strArr2[0], strArr2[1]);
            }
        }
    });

    /* renamed from: d  reason: collision with root package name */
    private static HashMap<e, String> f67699d = new HashMap<e, String>() {
        {
            Enumeration m10 = a.m();
            while (m10.hasMoreElements()) {
                String str = (String) m10.nextElement();
                put(a.j(str).K(), str);
            }
        }
    };

    public static y b(String str) {
        return f67697b.get(str);
    }

    public static String c(y yVar) {
        return f67696a.get(yVar);
    }

    public static String d(g0 g0Var) {
        return g0Var instanceof k0 ? c(((k0) g0Var).j()) : e(g0Var.a());
    }

    public static String e(e eVar) {
        return f67698c.get(f67699d.get(eVar));
    }

    public static l f(String str) {
        return c.c(f67697b.get(Strings.k(str)));
    }

    public static l g(y yVar) {
        return c.c(yVar);
    }
}

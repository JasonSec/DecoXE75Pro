package org.bouncycastle.pqc.jcajce.provider;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.security.AccessController;
import java.security.PrivateKey;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.asn1.x509.c1;
import org.bouncycastle.asn1.y;
import qo.c;

public class BouncyCastlePQCProvider extends Provider implements qo.a {
    private static final String[] ALGORITHMS = {"Rainbow", "McEliece", "SPHINCS", "LMS", "NH", "XMSS", "QTESLA"};
    private static final String ALGORITHM_PACKAGE = "org.bouncycastle.pqc.jcajce.provider.";
    public static final c CONFIGURATION = null;
    public static String PROVIDER_NAME = "BCPQC";
    private static String info = "BouncyCastle Post-Quantum Security Provider v1.70";
    private static final Map keyInfoConverters = new HashMap();

    class a implements PrivilegedAction {
        a() {
        }

        public Object run() {
            BouncyCastlePQCProvider.this.setup();
            return null;
        }
    }

    static class b implements PrivilegedAction {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f102109a;

        b(String str) {
            this.f102109a = str;
        }

        public Object run() {
            try {
                return Class.forName(this.f102109a);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public BouncyCastlePQCProvider() {
        super(PROVIDER_NAME, 1.7d, info);
        AccessController.doPrivileged(new a());
    }

    private static org.bouncycastle.jcajce.provider.util.c getAsymmetricKeyInfoConverter(y yVar) {
        org.bouncycastle.jcajce.provider.util.c cVar;
        Map map = keyInfoConverters;
        synchronized (map) {
            cVar = (org.bouncycastle.jcajce.provider.util.c) map.get(yVar);
        }
        return cVar;
    }

    public static PrivateKey getPrivateKey(u uVar) throws IOException {
        org.bouncycastle.jcajce.provider.util.c asymmetricKeyInfoConverter = getAsymmetricKeyInfoConverter(uVar.S().J());
        if (asymmetricKeyInfoConverter == null) {
            return null;
        }
        return asymmetricKeyInfoConverter.a(uVar);
    }

    public static PublicKey getPublicKey(c1 c1Var) throws IOException {
        org.bouncycastle.jcajce.provider.util.c asymmetricKeyInfoConverter = getAsymmetricKeyInfoConverter(c1Var.J().J());
        if (asymmetricKeyInfoConverter == null) {
            return null;
        }
        return asymmetricKeyInfoConverter.b(c1Var);
    }

    private void loadAlgorithms(String str, String[] strArr) {
        for (int i10 = 0; i10 != strArr.length; i10++) {
            Class loadClass = loadClass(BouncyCastlePQCProvider.class, str + strArr[i10] + "$Mappings");
            if (loadClass != null) {
                try {
                    ((org.bouncycastle.jcajce.provider.util.a) loadClass.newInstance()).a(this);
                } catch (Exception e10) {
                    throw new InternalError("cannot create instance of " + str + strArr[i10] + "$Mappings : " + e10);
                }
            }
        }
    }

    static Class loadClass(Class cls, String str) {
        try {
            ClassLoader classLoader = cls.getClassLoader();
            return classLoader != null ? classLoader.loadClass(str) : (Class) AccessController.doPrivileged(new b(str));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* access modifiers changed from: private */
    public void setup() {
        loadAlgorithms(ALGORITHM_PACKAGE, ALGORITHMS);
    }

    public void addAlgorithm(String str, String str2) {
        if (!containsKey(str)) {
            put(str, str2);
            return;
        }
        throw new IllegalStateException("duplicate provider key (" + str + ") found");
    }

    public void addAlgorithm(String str, y yVar, String str2) {
        if (containsKey(str + com.alibaba.android.arouter.utils.b.f17338h + str2)) {
            addAlgorithm(str + com.alibaba.android.arouter.utils.b.f17338h + yVar, str2);
            addAlgorithm(str + ".OID." + yVar, str2);
            return;
        }
        throw new IllegalStateException("primary key (" + str + com.alibaba.android.arouter.utils.b.f17338h + str2 + ") not found");
    }

    public void addAttributes(String str, Map<String, String> map) {
        for (String next : map.keySet()) {
            String str2 = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + next;
            if (!containsKey(str2)) {
                put(str2, map.get(next));
            } else {
                throw new IllegalStateException("duplicate provider attribute key (" + str2 + ") found");
            }
        }
    }

    public void addKeyInfoConverter(y yVar, org.bouncycastle.jcajce.provider.util.c cVar) {
        Map map = keyInfoConverters;
        synchronized (map) {
            map.put(yVar, cVar);
        }
    }

    public org.bouncycastle.jcajce.provider.util.c getKeyInfoConverter(y yVar) {
        return (org.bouncycastle.jcajce.provider.util.c) keyInfoConverters.get(yVar);
    }

    public boolean hasAlgorithm(String str, String str2) {
        if (!containsKey(str + com.alibaba.android.arouter.utils.b.f17338h + str2)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Alg.Alias.");
            sb2.append(str);
            sb2.append(com.alibaba.android.arouter.utils.b.f17338h);
            sb2.append(str2);
            return containsKey(sb2.toString());
        }
    }

    public void setParameter(String str, Object obj) {
        synchronized (CONFIGURATION) {
        }
    }
}

package org.bouncycastle.jce.provider;

import java.security.Permission;
import java.security.spec.DSAParameterSpec;
import java.security.spec.ECParameterSpec;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.crypto.n;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.crypto.params.z;
import org.bouncycastle.jcajce.provider.asymmetric.util.h;
import org.bouncycastle.jcajce.provider.config.ProviderConfigurationPermission;
import org.bouncycastle.jce.spec.e;
import qo.c;

class a implements c {

    /* renamed from: g  reason: collision with root package name */
    private static Permission f99610g = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, qo.a.Ba);

    /* renamed from: h  reason: collision with root package name */
    private static Permission f99611h = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, qo.a.Ca);

    /* renamed from: i  reason: collision with root package name */
    private static Permission f99612i = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, qo.a.Da);

    /* renamed from: j  reason: collision with root package name */
    private static Permission f99613j = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, qo.a.Ea);

    /* renamed from: k  reason: collision with root package name */
    private static Permission f99614k = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, qo.a.Fa);

    /* renamed from: l  reason: collision with root package name */
    private static Permission f99615l = new ProviderConfigurationPermission(BouncyCastleProvider.PROVIDER_NAME, qo.a.Ga);

    /* renamed from: a  reason: collision with root package name */
    private ThreadLocal f99616a = new ThreadLocal();

    /* renamed from: b  reason: collision with root package name */
    private ThreadLocal f99617b = new ThreadLocal();

    /* renamed from: c  reason: collision with root package name */
    private volatile e f99618c;

    /* renamed from: d  reason: collision with root package name */
    private volatile Object f99619d;

    /* renamed from: e  reason: collision with root package name */
    private volatile Set f99620e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    private volatile Map f99621f = new HashMap();

    a() {
    }

    public Map a() {
        return Collections.unmodifiableMap(this.f99621f);
    }

    public DSAParameterSpec b(int i10) {
        z zVar = (z) n.h(n.b.f34668e, i10);
        if (zVar != null) {
            return new DSAParameterSpec(zVar.b(), zVar.c(), zVar.a());
        }
        return null;
    }

    public e c() {
        e eVar = (e) this.f99616a.get();
        return eVar != null ? eVar : this.f99618c;
    }

    public Set d() {
        return Collections.unmodifiableSet(this.f99620e);
    }

    public DHParameterSpec e(int i10) {
        Object obj = this.f99617b.get();
        if (obj == null) {
            obj = this.f99619d;
        }
        if (obj instanceof DHParameterSpec) {
            DHParameterSpec dHParameterSpec = (DHParameterSpec) obj;
            if (dHParameterSpec.getP().bitLength() == i10) {
                return dHParameterSpec;
            }
        } else if (obj instanceof DHParameterSpec[]) {
            DHParameterSpec[] dHParameterSpecArr = (DHParameterSpec[]) obj;
            for (int i11 = 0; i11 != dHParameterSpecArr.length; i11++) {
                if (dHParameterSpecArr[i11].getP().bitLength() == i10) {
                    return dHParameterSpecArr[i11];
                }
            }
        }
        q qVar = (q) n.h(n.b.f34667d, i10);
        if (qVar != null) {
            return new org.bouncycastle.jcajce.spec.c(qVar);
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void f(String str, Object obj) {
        ThreadLocal threadLocal;
        SecurityManager securityManager = System.getSecurityManager();
        if (str.equals(qo.a.Ba)) {
            if (securityManager != null) {
                securityManager.checkPermission(f99610g);
            }
            e h10 = ((obj instanceof e) || obj == null) ? (e) obj : h.h((ECParameterSpec) obj);
            if (h10 == null) {
                threadLocal = this.f99616a;
            } else {
                this.f99616a.set(h10);
                return;
            }
        } else if (str.equals(qo.a.Ca)) {
            if (securityManager != null) {
                securityManager.checkPermission(f99611h);
            }
            if ((obj instanceof e) || obj == null) {
                this.f99618c = (e) obj;
                return;
            } else {
                this.f99618c = h.h((ECParameterSpec) obj);
                return;
            }
        } else if (str.equals(qo.a.Da)) {
            if (securityManager != null) {
                securityManager.checkPermission(f99612i);
            }
            if ((obj instanceof DHParameterSpec) || (obj instanceof DHParameterSpec[]) || obj == null) {
                threadLocal = this.f99617b;
                if (obj != null) {
                    threadLocal.set(obj);
                    return;
                }
            } else {
                throw new IllegalArgumentException("not a valid DHParameterSpec");
            }
        } else if (str.equals(qo.a.Ea)) {
            if (securityManager != null) {
                securityManager.checkPermission(f99613j);
            }
            if ((obj instanceof DHParameterSpec) || (obj instanceof DHParameterSpec[]) || obj == null) {
                this.f99619d = obj;
                return;
            }
            throw new IllegalArgumentException("not a valid DHParameterSpec or DHParameterSpec[]");
        } else if (str.equals(qo.a.Fa)) {
            if (securityManager != null) {
                securityManager.checkPermission(f99614k);
            }
            this.f99620e = (Set) obj;
            return;
        } else if (str.equals(qo.a.Ga)) {
            if (securityManager != null) {
                securityManager.checkPermission(f99615l);
            }
            this.f99621f = (Map) obj;
            return;
        } else {
            return;
        }
        threadLocal.remove();
    }
}

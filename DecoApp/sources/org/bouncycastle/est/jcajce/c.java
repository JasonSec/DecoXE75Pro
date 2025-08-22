package org.bouncycastle.est.jcajce;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import org.bouncycastle.est.h;
import org.bouncycastle.est.s;
import org.bouncycastle.util.Strings;

class c implements h {

    /* renamed from: a  reason: collision with root package name */
    private final SSLSocketFactory f98130a;

    /* renamed from: b  reason: collision with root package name */
    private final i f98131b;

    /* renamed from: c  reason: collision with root package name */
    private final int f98132c;

    /* renamed from: d  reason: collision with root package name */
    private final a f98133d;

    /* renamed from: e  reason: collision with root package name */
    private final Set<String> f98134e;

    /* renamed from: f  reason: collision with root package name */
    private final Long f98135f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f98136g;

    public c(SSLSocketFactory sSLSocketFactory, i iVar, int i10, a aVar, Set<String> set, Long l10, boolean z10) throws GeneralSecurityException {
        this.f98130a = sSLSocketFactory;
        this.f98131b = iVar;
        this.f98132c = i10;
        this.f98133d = aVar;
        this.f98134e = set;
        this.f98135f = l10;
        this.f98136g = z10;
    }

    public s a(String str, int i10) throws IOException {
        SSLSocket sSLSocket = (SSLSocket) this.f98130a.createSocket(str, i10);
        sSLSocket.setSoTimeout(this.f98132c);
        Set<String> set = this.f98134e;
        if (set != null && !set.isEmpty()) {
            if (this.f98136g) {
                HashSet hashSet = new HashSet();
                String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
                for (int i11 = 0; i11 != supportedCipherSuites.length; i11++) {
                    hashSet.add(supportedCipherSuites[i11]);
                }
                ArrayList arrayList = new ArrayList();
                for (String next : this.f98134e) {
                    if (hashSet.contains(next)) {
                        arrayList.add(next);
                    }
                }
                if (!arrayList.isEmpty()) {
                    sSLSocket.setEnabledCipherSuites((String[]) arrayList.toArray(new String[arrayList.size()]));
                } else {
                    throw new IllegalStateException("No supplied cipher suite is supported by the provider.");
                }
            } else {
                Set<String> set2 = this.f98134e;
                sSLSocket.setEnabledCipherSuites((String[]) set2.toArray(new String[set2.size()]));
            }
        }
        sSLSocket.startHandshake();
        i iVar = this.f98131b;
        if (iVar == null || iVar.a(str, sSLSocket.getSession())) {
            String k10 = Strings.k(sSLSocket.getSession().getCipherSuite());
            if (k10.contains("_des_") || k10.contains("_des40_") || k10.contains("_3des_")) {
                throw new IOException("EST clients must not use DES ciphers");
            } else if (Strings.k(sSLSocket.getSession().getCipherSuite()).contains("null")) {
                throw new IOException("EST clients must not use NULL ciphers");
            } else if (Strings.k(sSLSocket.getSession().getCipherSuite()).contains("anon")) {
                throw new IOException("EST clients must not use anon ciphers");
            } else if (Strings.k(sSLSocket.getSession().getCipherSuite()).contains("export")) {
                throw new IOException("EST clients must not use export ciphers");
            } else if (!sSLSocket.getSession().getProtocol().equalsIgnoreCase("tlsv1")) {
                i iVar2 = this.f98131b;
                if (iVar2 == null || iVar2.a(str, sSLSocket.getSession())) {
                    return new j(sSLSocket, this.f98133d, this.f98135f);
                }
                throw new IOException("Hostname was not verified: " + str);
            } else {
                try {
                    sSLSocket.close();
                } catch (Exception unused) {
                }
                throw new IOException("EST clients must not use TLSv1");
            }
        } else {
            throw new IOException("Host name could not be verified.");
        }
    }
}

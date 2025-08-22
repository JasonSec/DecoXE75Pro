package org.bouncycastle.jce.provider;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URI;
import java.security.cert.CRL;
import java.security.cert.CRLException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509CRL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import javax.naming.NamingException;
import javax.naming.directory.InitialDirContext;
import org.bouncycastle.jcajce.d;
import org.bouncycastle.util.e;
import org.bouncycastle.util.k;
import org.bouncycastle.util.q;
import org.bouncycastle.util.s;

class h {

    /* renamed from: a  reason: collision with root package name */
    private static final int f99705a = 15000;

    /* renamed from: b  reason: collision with root package name */
    private static Map<URI, WeakReference<d>> f99706b = Collections.synchronizedMap(new WeakHashMap());

    private static class a<T extends CRL> implements d, k<CRL> {

        /* renamed from: a  reason: collision with root package name */
        private Collection<CRL> f99707a;

        public a(s<CRL> sVar) {
            this.f99707a = new ArrayList(sVar.b((q<CRL>) null));
        }

        public Collection b(q qVar) {
            if (qVar == null) {
                return new ArrayList(this.f99707a);
            }
            ArrayList arrayList = new ArrayList();
            for (CRL next : this.f99707a) {
                if (qVar.h8(next)) {
                    arrayList.add(next);
                }
            }
            return arrayList;
        }

        public Iterator<CRL> iterator() {
            return b((q) null).iterator();
        }
    }

    h() {
    }

    static synchronized d a(CertificateFactory certificateFactory, Date date, URI uri) throws IOException, CRLException {
        boolean z10;
        synchronized (h.class) {
            WeakReference weakReference = f99706b.get(uri);
            d dVar = weakReference != null ? (d) weakReference.get() : null;
            if (dVar != null) {
                Iterator it2 = dVar.b((q) null).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z10 = false;
                        break;
                    }
                    Date nextUpdate = ((X509CRL) it2.next()).getNextUpdate();
                    if (nextUpdate != null && nextUpdate.before(date)) {
                        z10 = true;
                        break;
                    }
                }
                if (!z10) {
                    return dVar;
                }
            }
            a aVar = new a(new e(uri.getScheme().equals("ldap") ? c(certificateFactory, uri) : b(certificateFactory, uri)));
            f99706b.put(uri, new WeakReference(aVar));
            return aVar;
        }
    }

    private static Collection b(CertificateFactory certificateFactory, URI uri) throws IOException, CRLException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) uri.toURL().openConnection();
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        InputStream inputStream = httpURLConnection.getInputStream();
        Collection<? extends CRL> generateCRLs = certificateFactory.generateCRLs(inputStream);
        inputStream.close();
        return generateCRLs;
    }

    private static Collection c(CertificateFactory certificateFactory, URI uri) throws IOException, CRLException {
        Hashtable hashtable = new Hashtable();
        hashtable.put("java.naming.factory.initial", "com.sun.jndi.ldap.LdapCtxFactory");
        hashtable.put("java.naming.provider.url", uri.toString());
        try {
            byte[] bArr = (byte[]) new InitialDirContext(hashtable).getAttributes("").get("certificateRevocationList;binary").get();
            if (bArr != null && bArr.length != 0) {
                return certificateFactory.generateCRLs(new ByteArrayInputStream(bArr));
            }
            throw new CRLException("no CRL returned from: " + uri);
        } catch (NamingException e10) {
            throw new CRLException("issue connecting to: " + uri.toString(), e10);
        }
    }
}

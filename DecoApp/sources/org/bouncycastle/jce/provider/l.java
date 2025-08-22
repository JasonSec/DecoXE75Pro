package org.bouncycastle.jce.provider;

import dp.c;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Extension;
import java.security.cert.X509Certificate;
import java.text.ParseException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.o;
import org.bouncycastle.asn1.ocsp.a;
import org.bouncycastle.asn1.ocsp.b;
import org.bouncycastle.asn1.ocsp.e;
import org.bouncycastle.asn1.ocsp.f;
import org.bouncycastle.asn1.ocsp.g;
import org.bouncycastle.asn1.ocsp.k;
import org.bouncycastle.asn1.ocsp.p;
import org.bouncycastle.asn1.ocsp.q;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.jcajce.util.d;

class l {

    /* renamed from: a  reason: collision with root package name */
    private static final int f99727a = 15000;

    /* renamed from: b  reason: collision with root package name */
    private static final int f99728b = 32768;

    /* renamed from: c  reason: collision with root package name */
    private static Map<URI, WeakReference<Map<b, g>>> f99729c = Collections.synchronizedMap(new WeakHashMap());

    l() {
    }

    static g a(b bVar, org.bouncycastle.jcajce.g gVar, URI uri, X509Certificate x509Certificate, List<Extension> list, d dVar) throws CertPathValidatorException {
        g gVar2;
        o S;
        b bVar2 = bVar;
        URI uri2 = uri;
        WeakReference weakReference = f99729c.get(uri2);
        Map map = weakReference != null ? (Map) weakReference.get() : null;
        boolean z10 = false;
        if (!(map == null || (gVar2 = (g) map.get(bVar2)) == null)) {
            f0 T = org.bouncycastle.asn1.ocsp.l.J(a.K(z.Z(gVar2.L().L()).b0()).T()).T();
            for (int i10 = 0; i10 != T.size(); i10++) {
                p L = p.L(T.c0(i10));
                if (bVar2.equals(L.J()) && (S = L.S()) != null) {
                    try {
                        if (gVar.e().after(S.c0())) {
                            map.remove(bVar2);
                            gVar2 = null;
                        }
                    } catch (ParseException unused) {
                        map.remove(bVar2);
                    }
                }
            }
            if (gVar2 != null) {
                return gVar2;
            }
        }
        try {
            URL url = uri.toURL();
            i iVar = new i();
            iVar.a(new org.bouncycastle.asn1.ocsp.i(bVar2, (org.bouncycastle.asn1.x509.z) null));
            i iVar2 = new i();
            byte[] bArr = null;
            for (int i11 = 0; i11 != list.size(); i11++) {
                Extension extension = list.get(i11);
                byte[] value = extension.getValue();
                if (e.f96641c.d0().equals(extension.getId())) {
                    bArr = value;
                }
                iVar2.a(new y(new org.bouncycastle.asn1.y(extension.getId()), extension.isCritical(), value));
            }
            try {
                byte[] encoded = new f(new q((b0) null, (f0) new j2(iVar), org.bouncycastle.asn1.x509.z.X(new j2(iVar2))), (org.bouncycastle.asn1.ocsp.o) null).getEncoded();
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Content-type", OcspHttpHandler.OCSP_REQUEST_TYPE);
                httpURLConnection.setRequestProperty("Content-length", String.valueOf(encoded.length));
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(encoded);
                outputStream.flush();
                InputStream inputStream = httpURLConnection.getInputStream();
                int contentLength = httpURLConnection.getContentLength();
                if (contentLength < 0) {
                    contentLength = 32768;
                }
                g J = g.J(c.f(inputStream, contentLength));
                if (J.Q().K() == 0) {
                    k J2 = k.J(J.L());
                    if (J2.Q().T(e.f96640b)) {
                        try {
                            z10 = z.o(a.K(J2.L().b0()), gVar, bArr, x509Certificate, dVar);
                        } catch (IOException e10) {
                            e = e10;
                            throw new CertPathValidatorException("configuration error: " + e.getMessage(), e, gVar.a(), gVar.b());
                        }
                    } else {
                        org.bouncycastle.jcajce.g gVar3 = gVar;
                    }
                    if (z10) {
                        WeakReference weakReference2 = f99729c.get(uri2);
                        if (weakReference2 != null) {
                            ((Map) weakReference2.get()).put(bVar2, J);
                        } else {
                            HashMap hashMap = new HashMap();
                            hashMap.put(bVar2, J);
                            f99729c.put(uri2, new WeakReference(hashMap));
                        }
                        return J;
                    }
                    throw new CertPathValidatorException("OCSP response failed to validate", (Throwable) null, gVar.a(), gVar.b());
                }
                org.bouncycastle.jcajce.g gVar4 = gVar;
                throw new CertPathValidatorException("OCSP responder failed: " + J.Q().L(), (Throwable) null, gVar.a(), gVar.b());
            } catch (IOException e11) {
                e = e11;
                org.bouncycastle.jcajce.g gVar5 = gVar;
                throw new CertPathValidatorException("configuration error: " + e.getMessage(), e, gVar.a(), gVar.b());
            }
        } catch (MalformedURLException e12) {
            org.bouncycastle.jcajce.g gVar6 = gVar;
            MalformedURLException malformedURLException = e12;
            throw new CertPathValidatorException("configuration error: " + malformedURLException.getMessage(), malformedURLException, gVar.a(), gVar.b());
        }
    }
}

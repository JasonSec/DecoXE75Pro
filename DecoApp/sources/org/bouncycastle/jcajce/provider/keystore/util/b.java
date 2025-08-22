package org.bouncycastle.jcajce.provider.keystore.util;

import dp.c;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Map;
import org.bouncycastle.crypto.s;
import org.bouncycastle.jcajce.util.d;
import org.bouncycastle.util.Strings;

public class b extends KeyStoreSpi {

    /* renamed from: c  reason: collision with root package name */
    private static final String f99243c = "BC JKS store is read-only and only supports certificate entries";

    /* renamed from: a  reason: collision with root package name */
    private final Hashtable<String, a> f99244a = new Hashtable<>();

    /* renamed from: b  reason: collision with root package name */
    private final d f99245b;

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        final Date f99246a;

        /* renamed from: b  reason: collision with root package name */
        final Certificate f99247b;

        public a(Date date, Certificate certificate) {
            this.f99246a = date;
            this.f99247b = certificate;
        }
    }

    /* renamed from: org.bouncycastle.jcajce.provider.keystore.util.b$b  reason: collision with other inner class name */
    private static final class C0647b extends ByteArrayInputStream {
        public C0647b(byte[] bArr, int i10, int i11) {
            super(bArr, i10, i11);
        }

        public void a() {
            org.bouncycastle.util.a.d0(this.buf, (byte) 0);
        }
    }

    public b(d dVar) {
        this.f99245b = dVar;
    }

    private void a(s sVar, char[] cArr) throws IOException {
        for (int i10 = 0; i10 < cArr.length; i10++) {
            sVar.update((byte) (cArr[i10] >> 8));
            sVar.update((byte) cArr[i10]);
        }
        sVar.update(Strings.i("Mighty Aphrodite"), 0, 16);
    }

    private CertificateFactory b(String str) throws CertificateException {
        d dVar = this.f99245b;
        if (dVar == null) {
            return CertificateFactory.getInstance(str);
        }
        try {
            return dVar.l(str);
        } catch (NoSuchProviderException e10) {
            throw new CertificateException(e10.toString());
        }
    }

    private C0647b c(InputStream inputStream, char[] cArr) throws IOException {
        s a10 = org.bouncycastle.jcajce.provider.util.d.a("SHA-1");
        byte[] e10 = c.e(inputStream);
        if (cArr == null) {
            return new C0647b(e10, 0, e10.length - a10.e());
        }
        a(a10, cArr);
        a10.update(e10, 0, e10.length - a10.e());
        int e11 = a10.e();
        byte[] bArr = new byte[e11];
        a10.doFinal(bArr, 0);
        byte[] bArr2 = new byte[e11];
        System.arraycopy(e10, e10.length - e11, bArr2, 0, e11);
        if (org.bouncycastle.util.a.I(bArr, bArr2)) {
            return new C0647b(e10, 0, e10.length - e11);
        }
        org.bouncycastle.util.a.d0(e10, (byte) 0);
        throw new IOException("password incorrect or store tampered with");
    }

    public Enumeration<String> engineAliases() {
        Enumeration<String> keys;
        synchronized (this.f99244a) {
            keys = this.f99244a.keys();
        }
        return keys;
    }

    public boolean engineContainsAlias(String str) {
        boolean containsKey;
        if (str != null) {
            synchronized (this.f99244a) {
                containsKey = this.f99244a.containsKey(str);
            }
            return containsKey;
        }
        throw new NullPointerException("alias value is null");
    }

    public void engineDeleteEntry(String str) throws KeyStoreException {
        throw new KeyStoreException(f99243c);
    }

    public Certificate engineGetCertificate(String str) {
        synchronized (this.f99244a) {
            a aVar = this.f99244a.get(str);
            if (aVar == null) {
                return null;
            }
            Certificate certificate = aVar.f99247b;
            return certificate;
        }
    }

    public String engineGetCertificateAlias(Certificate certificate) {
        synchronized (this.f99244a) {
            for (Map.Entry next : this.f99244a.entrySet()) {
                if (((a) next.getValue()).f99247b.equals(certificate)) {
                    String str = (String) next.getKey();
                    return str;
                }
            }
            return null;
        }
    }

    public Certificate[] engineGetCertificateChain(String str) {
        return null;
    }

    public Date engineGetCreationDate(String str) {
        synchronized (this.f99244a) {
            a aVar = this.f99244a.get(str);
            if (aVar == null) {
                return null;
            }
            Date date = aVar.f99246a;
            return date;
        }
    }

    public Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
        return null;
    }

    public boolean engineIsCertificateEntry(String str) {
        boolean containsKey;
        synchronized (this.f99244a) {
            containsKey = this.f99244a.containsKey(str);
        }
        return containsKey;
    }

    public boolean engineIsKeyEntry(String str) {
        return false;
    }

    public void engineLoad(InputStream inputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
        Hashtable hashtable;
        C0647b bVar;
        if (inputStream != null) {
            C0647b c10 = c(inputStream, cArr);
            synchronized (this.f99244a) {
                try {
                    DataInputStream dataInputStream = new DataInputStream(c10);
                    int readInt = dataInputStream.readInt();
                    int readInt2 = dataInputStream.readInt();
                    if (readInt == -17957139) {
                        CertificateFactory certificateFactory = null;
                        int i10 = 2;
                        if (readInt2 == 1) {
                            hashtable = null;
                            certificateFactory = b("X.509");
                        } else if (readInt2 == 2) {
                            hashtable = new Hashtable();
                        } else {
                            throw new IllegalStateException("unable to discern store version");
                        }
                        int readInt3 = dataInputStream.readInt();
                        int i11 = 0;
                        while (i11 < readInt3) {
                            int readInt4 = dataInputStream.readInt();
                            if (readInt4 == 1) {
                                throw new IOException(f99243c);
                            } else if (readInt4 == i10) {
                                String readUTF = dataInputStream.readUTF();
                                Date date = new Date(dataInputStream.readLong());
                                if (readInt2 == i10) {
                                    String readUTF2 = dataInputStream.readUTF();
                                    if (hashtable.containsKey(readUTF2)) {
                                        certificateFactory = (CertificateFactory) hashtable.get(readUTF2);
                                    } else {
                                        CertificateFactory b10 = b(readUTF2);
                                        hashtable.put(readUTF2, b10);
                                        certificateFactory = b10;
                                    }
                                }
                                int readInt5 = dataInputStream.readInt();
                                byte[] bArr = new byte[readInt5];
                                dataInputStream.readFully(bArr);
                                bVar = new C0647b(bArr, 0, readInt5);
                                Certificate generateCertificate = certificateFactory.generateCertificate(bVar);
                                if (bVar.available() == 0) {
                                    bVar.a();
                                    this.f99244a.put(readUTF, new a(date, generateCertificate));
                                    i11++;
                                    i10 = 2;
                                } else {
                                    throw new IOException("password incorrect or store tampered with");
                                }
                            } else {
                                throw new IllegalStateException("unable to discern entry type");
                            }
                        }
                    }
                    if (c10.available() == 0) {
                        c10.a();
                    } else {
                        throw new IOException("password incorrect or store tampered with");
                    }
                } catch (Throwable th2) {
                    c10.a();
                    throw th2;
                }
            }
        }
    }

    public void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws IOException, NoSuchAlgorithmException, CertificateException {
        if (loadStoreParameter == null) {
            engineLoad((InputStream) null, (char[]) null);
        } else if (loadStoreParameter instanceof org.bouncycastle.jcajce.b) {
            engineLoad(((org.bouncycastle.jcajce.b) loadStoreParameter).a(), c.a(loadStoreParameter));
        } else {
            throw new IllegalArgumentException("no support for 'param' of type " + loadStoreParameter.getClass().getName());
        }
    }

    public boolean engineProbe(InputStream inputStream) throws IOException {
        DataInputStream dataInputStream = inputStream instanceof DataInputStream ? (DataInputStream) inputStream : new DataInputStream(inputStream);
        int readInt = dataInputStream.readInt();
        int readInt2 = dataInputStream.readInt();
        return readInt == -17957139 && (readInt2 == 1 || readInt2 == 2);
    }

    public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        throw new KeyStoreException(f99243c);
    }

    public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        throw new KeyStoreException(f99243c);
    }

    public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
        throw new KeyStoreException(f99243c);
    }

    public int engineSize() {
        return this.f99244a.size();
    }

    public void engineStore(OutputStream outputStream, char[] cArr) throws IOException, NoSuchAlgorithmException, CertificateException {
        throw new IOException(f99243c);
    }
}

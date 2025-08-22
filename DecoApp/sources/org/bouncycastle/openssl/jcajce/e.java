package org.bouncycastle.openssl.jcajce;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import org.bouncycastle.asn1.pkcs.u;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.openssl.g;
import org.bouncycastle.openssl.i;
import org.bouncycastle.pkix.jcajce.b;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private b f100939a = new b();

    /* renamed from: b  reason: collision with root package name */
    private JcaX509CertificateConverter f100940b = new JcaX509CertificateConverter();

    private void c(File file) throws IOException {
        if (!file.canRead()) {
            return;
        }
        if (file.exists()) {
            throw new IOException("Unable to open file " + file.getPath() + " for reading.");
        }
        throw new FileNotFoundException("Unable to open " + file.getPath() + ": it does not exist.");
    }

    public b a(File file, File file2) throws IOException, CertificateException {
        c(file);
        c(file2);
        FileInputStream fileInputStream = new FileInputStream(file);
        FileInputStream fileInputStream2 = new FileInputStream(file2);
        b b10 = b(fileInputStream, fileInputStream2);
        fileInputStream.close();
        fileInputStream2.close();
        return b10;
    }

    public b b(InputStream inputStream, InputStream inputStream2) throws IOException, CertificateException {
        b bVar;
        u uVar;
        Object readObject = new i(new InputStreamReader(inputStream)).readObject();
        if (readObject instanceof g) {
            bVar = this.f100939a;
            uVar = ((g) readObject).a();
        } else if (readObject instanceof u) {
            bVar = this.f100939a;
            uVar = (u) readObject;
        } else {
            throw new IOException("unrecognised private key file");
        }
        PrivateKey c10 = bVar.c(uVar);
        i iVar = new i(new InputStreamReader(inputStream2));
        ArrayList arrayList = new ArrayList();
        while (true) {
            Object readObject2 = iVar.readObject();
            if (readObject2 == null) {
                return new b(c10, (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]));
            }
            arrayList.add(this.f100940b.a((X509CertificateHolder) readObject2));
        }
    }

    public e d(String str) {
        this.f100939a = this.f100939a.e(str);
        this.f100940b = this.f100940b.b(str);
        return this;
    }

    public e e(Provider provider) {
        this.f100939a = this.f100939a.f(provider);
        this.f100940b = this.f100940b.c(provider);
        return this;
    }
}

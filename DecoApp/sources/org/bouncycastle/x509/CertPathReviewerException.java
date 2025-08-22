package org.bouncycastle.x509;

import java.security.cert.CertPath;
import org.bouncycastle.i18n.LocalizedException;
import org.bouncycastle.i18n.a;

public class CertPathReviewerException extends LocalizedException {
    private CertPath certPath = null;
    private int index = -1;

    public CertPathReviewerException(a aVar) {
        super(aVar);
    }

    public CertPathReviewerException(a aVar, Throwable th2) {
        super(aVar, th2);
    }

    public CertPathReviewerException(a aVar, Throwable th2, CertPath certPath2, int i10) {
        super(aVar, th2);
        if (certPath2 == null || i10 == -1) {
            throw new IllegalArgumentException();
        } else if (i10 < -1 || i10 >= certPath2.getCertificates().size()) {
            throw new IndexOutOfBoundsException();
        } else {
            this.certPath = certPath2;
            this.index = i10;
        }
    }

    public CertPathReviewerException(a aVar, CertPath certPath2, int i10) {
        super(aVar);
        if (certPath2 == null || i10 == -1) {
            throw new IllegalArgumentException();
        } else if (i10 < -1 || i10 >= certPath2.getCertificates().size()) {
            throw new IndexOutOfBoundsException();
        } else {
            this.certPath = certPath2;
            this.index = i10;
        }
    }

    public CertPath getCertPath() {
        return this.certPath;
    }

    public int getIndex() {
        return this.index;
    }
}

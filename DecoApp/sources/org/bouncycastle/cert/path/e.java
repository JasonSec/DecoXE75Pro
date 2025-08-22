package org.bouncycastle.cert.path;

import java.util.Collections;
import java.util.Set;
import org.bouncycastle.util.a;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f98018a;

    /* renamed from: b  reason: collision with root package name */
    private final CertPathValidationException f98019b;

    /* renamed from: c  reason: collision with root package name */
    private final Set f98020c;

    /* renamed from: d  reason: collision with root package name */
    private final int f98021d;

    /* renamed from: e  reason: collision with root package name */
    private final int f98022e;

    /* renamed from: f  reason: collision with root package name */
    private CertPathValidationException[] f98023f;

    /* renamed from: g  reason: collision with root package name */
    private int[] f98024g;

    /* renamed from: h  reason: collision with root package name */
    private int[] f98025h;

    public e(d dVar) {
        Set unmodifiableSet = Collections.unmodifiableSet(dVar.b());
        this.f98020c = unmodifiableSet;
        this.f98018a = unmodifiableSet.isEmpty();
        this.f98021d = -1;
        this.f98022e = -1;
        this.f98019b = null;
    }

    public e(d dVar, int i10, int i11, CertPathValidationException certPathValidationException) {
        this.f98020c = Collections.unmodifiableSet(dVar.b());
        this.f98018a = false;
        this.f98021d = i10;
        this.f98022e = i11;
        this.f98019b = certPathValidationException;
    }

    public e(d dVar, int[] iArr, int[] iArr2, CertPathValidationException[] certPathValidationExceptionArr) {
        this.f98020c = Collections.unmodifiableSet(dVar.b());
        this.f98018a = false;
        this.f98019b = certPathValidationExceptionArr[0];
        this.f98021d = iArr[0];
        this.f98022e = iArr2[0];
        this.f98023f = certPathValidationExceptionArr;
        this.f98024g = iArr;
        this.f98025h = iArr2;
    }

    public CertPathValidationException a() {
        CertPathValidationException certPathValidationException = this.f98019b;
        if (certPathValidationException != null) {
            return certPathValidationException;
        }
        if (!this.f98020c.isEmpty()) {
            return new CertPathValidationException("Unhandled Critical Extensions");
        }
        return null;
    }

    public CertPathValidationException[] b() {
        CertPathValidationException[] certPathValidationExceptionArr = this.f98023f;
        if (certPathValidationExceptionArr != null) {
            CertPathValidationException[] certPathValidationExceptionArr2 = new CertPathValidationException[certPathValidationExceptionArr.length];
            System.arraycopy(certPathValidationExceptionArr, 0, certPathValidationExceptionArr2, 0, certPathValidationExceptionArr.length);
            return certPathValidationExceptionArr2;
        } else if (this.f98020c.isEmpty()) {
            return null;
        } else {
            return new CertPathValidationException[]{new CertPathValidationException("Unhandled Critical Extensions")};
        }
    }

    public int c() {
        return this.f98021d;
    }

    public int[] d() {
        return a.s(this.f98024g);
    }

    public int e() {
        return this.f98022e;
    }

    public int[] f() {
        return a.s(this.f98025h);
    }

    public Set g() {
        return this.f98020c;
    }

    public boolean h() {
        return this.f98024g != null;
    }

    public boolean i() {
        return this.f98018a;
    }
}

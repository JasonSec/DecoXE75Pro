package org.bouncycastle.jce.provider;

import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.x500.d;
import org.bouncycastle.asn1.x509.NameConstraintValidatorException;
import org.bouncycastle.asn1.x509.b0;
import org.bouncycastle.asn1.x509.e0;
import org.bouncycastle.asn1.x509.q0;

public class v {

    /* renamed from: a  reason: collision with root package name */
    q0 f99765a = new q0();

    public void a(e0 e0Var) {
        this.f99765a.b(e0Var);
    }

    public void b(b0 b0Var) throws PKIXNameConstraintValidatorException {
        try {
            this.f99765a.f(b0Var);
        } catch (NameConstraintValidatorException e10) {
            throw new PKIXNameConstraintValidatorException(e10.getMessage(), e10);
        }
    }

    public void c(f0 f0Var) throws PKIXNameConstraintValidatorException {
        try {
            this.f99765a.i(d.L(f0Var));
        } catch (NameConstraintValidatorException e10) {
            throw new PKIXNameConstraintValidatorException(e10.getMessage(), e10);
        }
    }

    public void d(b0 b0Var) throws PKIXNameConstraintValidatorException {
        try {
            this.f99765a.a(b0Var);
        } catch (NameConstraintValidatorException e10) {
            throw new PKIXNameConstraintValidatorException(e10.getMessage(), e10);
        }
    }

    public void e(f0 f0Var) throws PKIXNameConstraintValidatorException {
        try {
            this.f99765a.p(d.L(f0Var));
        } catch (NameConstraintValidatorException e10) {
            throw new PKIXNameConstraintValidatorException(e10.getMessage(), e10);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        return this.f99765a.equals(((v) obj).f99765a);
    }

    public void f(int i10) {
        this.f99765a.d(i10);
    }

    public void g(e0 e0Var) {
        this.f99765a.c(e0Var);
    }

    public void h(e0[] e0VarArr) {
        this.f99765a.e(e0VarArr);
    }

    public int hashCode() {
        return this.f99765a.hashCode();
    }

    public String toString() {
        return this.f99765a.toString();
    }
}

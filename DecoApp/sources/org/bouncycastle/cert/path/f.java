package org.bouncycastle.cert.path;

import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.util.j;

class f {

    /* renamed from: a  reason: collision with root package name */
    private final d f98026a;

    /* renamed from: b  reason: collision with root package name */
    private final List<Integer> f98027b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final List<Integer> f98028c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final List<CertPathValidationException> f98029d = new ArrayList();

    f(d dVar) {
        this.f98026a = dVar;
    }

    private int[] c(List<Integer> list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 != size; i10++) {
            iArr[i10] = list.get(i10).intValue();
        }
        return iArr;
    }

    public void a(int i10, int i11, CertPathValidationException certPathValidationException) {
        this.f98027b.add(j.g(i10));
        this.f98028c.add(j.g(i11));
        this.f98029d.add(certPathValidationException);
    }

    public e b() {
        if (this.f98029d.isEmpty()) {
            return new e(this.f98026a);
        }
        d dVar = this.f98026a;
        int[] c10 = c(this.f98027b);
        int[] c11 = c(this.f98028c);
        List<CertPathValidationException> list = this.f98029d;
        return new e(dVar, c10, c11, (CertPathValidationException[]) list.toArray(new CertPathValidationException[list.size()]));
    }
}

package org.bouncycastle.cert.path;

import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.y;
import org.bouncycastle.util.m;

public class d implements m {

    /* renamed from: a  reason: collision with root package name */
    private Set f98014a;

    /* renamed from: b  reason: collision with root package name */
    private Set f98015b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private boolean f98016c;

    /* renamed from: d  reason: collision with root package name */
    private int f98017d;

    public d(Set set) {
        this.f98014a = set;
    }

    public void a(y yVar) {
        this.f98015b.add(yVar);
    }

    public Set b() {
        HashSet hashSet = new HashSet(this.f98014a);
        hashSet.removeAll(this.f98015b);
        return hashSet;
    }

    public boolean c() {
        return this.f98016c;
    }

    public m copy() {
        return null;
    }

    public void e(boolean z10) {
        this.f98016c = z10;
    }

    public void i(m mVar) {
    }
}

package org.bouncycastle.openssl;

import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.n0;
import org.bouncycastle.asn1.n2;
import org.bouncycastle.asn1.p2;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.y;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private f0 f100879a;

    /* renamed from: b  reason: collision with root package name */
    private f0 f100880b;

    /* renamed from: c  reason: collision with root package name */
    private String f100881c;

    public a(String str, Set<y> set) {
        this(str, set, (Set<y>) null);
    }

    public a(String str, Set<y> set, Set<y> set2) {
        this.f100881c = str;
        this.f100879a = e(set);
        this.f100880b = e(set2);
    }

    public a(Set<y> set) {
        this((String) null, set, (Set<y>) null);
    }

    a(byte[] bArr) {
        Enumeration d02 = f0.a0(bArr).d0();
        while (d02.hasMoreElements()) {
            h hVar = (h) d02.nextElement();
            if (hVar instanceof f0) {
                this.f100879a = f0.a0(hVar);
            } else if (hVar instanceof n0) {
                this.f100880b = f0.b0((n0) hVar, false);
            } else if (hVar instanceof r0) {
                this.f100881c = r0.Z(hVar).getString();
            }
        }
    }

    private f0 e(Set<y> set) {
        if (set == null || set.isEmpty()) {
            return null;
        }
        i iVar = new i();
        for (y a10 : set) {
            iVar.a(a10);
        }
        return new j2(iVar);
    }

    private Set<y> f(f0 f0Var) {
        if (f0Var == null) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(f0Var.size());
        Enumeration d02 = f0Var.d0();
        while (d02.hasMoreElements()) {
            hashSet.add(y.e0(d02.nextElement()));
        }
        return hashSet;
    }

    public String a() {
        return this.f100881c;
    }

    public Set<y> b() {
        return f(this.f100880b);
    }

    public Set<y> c() {
        return f(this.f100879a);
    }

    /* access modifiers changed from: package-private */
    public f0 d() {
        i iVar = new i();
        f0 f0Var = this.f100879a;
        if (f0Var != null) {
            iVar.a(f0Var);
        }
        f0 f0Var2 = this.f100880b;
        if (f0Var2 != null) {
            iVar.a(new n2(false, 0, (h) f0Var2));
        }
        if (this.f100881c != null) {
            iVar.a(new p2(this.f100881c));
        }
        return new j2(iVar);
    }
}

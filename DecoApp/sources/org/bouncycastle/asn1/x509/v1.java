package org.bouncycastle.asn1.x509;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;

public class v1 {

    /* renamed from: a  reason: collision with root package name */
    private Hashtable f97583a = new Hashtable();

    /* renamed from: b  reason: collision with root package name */
    private Vector f97584b = new Vector();

    public void a(y yVar, boolean z10, h hVar) {
        try {
            b(yVar, z10, hVar.o().G(j.f96487a));
        } catch (IOException e10) {
            throw new IllegalArgumentException("error encoding value: " + e10);
        }
    }

    public void b(y yVar, boolean z10, byte[] bArr) {
        if (!this.f97583a.containsKey(yVar)) {
            this.f97584b.addElement(yVar);
            this.f97583a.put(yVar, new t1(z10, (z) new f2(bArr)));
            return;
        }
        throw new IllegalArgumentException("extension " + yVar + " already added");
    }

    public u1 c() {
        return new u1(this.f97584b, this.f97583a);
    }

    public boolean d() {
        return this.f97584b.isEmpty();
    }

    public void e() {
        this.f97583a = new Hashtable();
        this.f97584b = new Vector();
    }
}

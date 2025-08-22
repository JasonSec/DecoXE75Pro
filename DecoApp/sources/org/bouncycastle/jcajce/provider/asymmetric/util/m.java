package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.y;
import to.g;

public class m implements g {

    /* renamed from: a  reason: collision with root package name */
    private Hashtable f99078a;

    /* renamed from: b  reason: collision with root package name */
    private Vector f99079b;

    public m() {
        this(new Hashtable(), new Vector());
    }

    m(Hashtable hashtable, Vector vector) {
        this.f99078a = hashtable;
        this.f99079b = vector;
    }

    /* access modifiers changed from: package-private */
    public Hashtable a() {
        return this.f99078a;
    }

    /* access modifiers changed from: package-private */
    public Vector b() {
        return this.f99079b;
    }

    public void c(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        Object readObject = objectInputStream.readObject();
        if (readObject instanceof Hashtable) {
            this.f99078a = (Hashtable) readObject;
            this.f99079b = (Vector) objectInputStream.readObject();
            return;
        }
        s sVar = new s((byte[]) readObject);
        while (true) {
            y yVar = (y) sVar.r();
            if (yVar != null) {
                setBagAttribute(yVar, sVar.r());
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return this.f99079b.size();
    }

    public void e(ObjectOutputStream objectOutputStream) throws IOException {
        if (this.f99079b.size() == 0) {
            objectOutputStream.writeObject(new Hashtable());
            objectOutputStream.writeObject(new Vector());
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        b0 b10 = b0.b(byteArrayOutputStream);
        Enumeration bagAttributeKeys = getBagAttributeKeys();
        while (bagAttributeKeys.hasMoreElements()) {
            y e02 = y.e0(bagAttributeKeys.nextElement());
            b10.y(e02);
            b10.x((h) this.f99078a.get(e02));
        }
        objectOutputStream.writeObject(byteArrayOutputStream.toByteArray());
    }

    public h getBagAttribute(y yVar) {
        return (h) this.f99078a.get(yVar);
    }

    public Enumeration getBagAttributeKeys() {
        return this.f99079b.elements();
    }

    public void setBagAttribute(y yVar, h hVar) {
        if (this.f99078a.containsKey(yVar)) {
            this.f99078a.put(yVar, hVar);
            return;
        }
        this.f99078a.put(yVar, hVar);
        this.f99079b.addElement(yVar);
    }
}

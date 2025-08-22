package org.bouncycastle.pqc.crypto.gmss;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.lang.reflect.Array;
import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.a;
import org.bouncycastle.util.encoders.h;
import org.bouncycastle.util.j;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private int f101356a;

    /* renamed from: b  reason: collision with root package name */
    private int f101357b;

    /* renamed from: c  reason: collision with root package name */
    private n[] f101358c;

    /* renamed from: d  reason: collision with root package name */
    private Vector[] f101359d = new Vector[(this.f101362g - 1)];

    /* renamed from: e  reason: collision with root package name */
    private byte[] f101360e = new byte[this.f101357b];

    /* renamed from: f  reason: collision with root package name */
    private byte[][] f101361f;

    /* renamed from: g  reason: collision with root package name */
    private int f101362g;

    /* renamed from: h  reason: collision with root package name */
    private Vector f101363h;

    /* renamed from: i  reason: collision with root package name */
    private Vector f101364i;

    /* renamed from: j  reason: collision with root package name */
    private s f101365j;

    /* renamed from: k  reason: collision with root package name */
    private a f101366k;

    /* renamed from: l  reason: collision with root package name */
    private int[] f101367l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f101368m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f101369n;

    /* renamed from: o  reason: collision with root package name */
    private int f101370o;

    /* renamed from: p  reason: collision with root package name */
    private int f101371p;

    public i(int i10, int i11, a aVar) {
        this.f101356a = i10;
        this.f101366k = aVar;
        s sVar = aVar.get();
        this.f101365j = sVar;
        int e10 = sVar.e();
        this.f101357b = e10;
        this.f101362g = i11;
        this.f101367l = new int[i10];
        int[] iArr = new int[2];
        iArr[1] = e10;
        iArr[0] = i10;
        this.f101361f = (byte[][]) Array.newInstance(Byte.TYPE, iArr);
        for (int i12 = 0; i12 < i11 - 1; i12++) {
            this.f101359d[i12] = new Vector();
        }
    }

    public byte[][] a() {
        return m.f(this.f101361f);
    }

    public Vector[] b() {
        return m.a(this.f101359d);
    }

    public byte[] c() {
        return a.p(this.f101360e);
    }

    public Vector d() {
        Vector vector = new Vector();
        Enumeration elements = this.f101363h.elements();
        while (elements.hasMoreElements()) {
            vector.addElement(elements.nextElement());
        }
        return vector;
    }

    public byte[][] e() {
        Vector vector = this.f101363h;
        int size = vector == null ? 0 : vector.size();
        int[] iArr = new int[2];
        iArr[1] = 64;
        iArr[0] = this.f101356a + 1 + size;
        byte[][] bArr = (byte[][]) Array.newInstance(Byte.TYPE, iArr);
        bArr[0] = this.f101360e;
        int i10 = 0;
        while (i10 < this.f101356a) {
            int i11 = i10 + 1;
            bArr[i11] = this.f101361f[i10];
            i10 = i11;
        }
        for (int i12 = 0; i12 < size; i12++) {
            bArr[this.f101356a + 1 + i12] = (byte[]) this.f101363h.elementAt(i12);
        }
        return bArr;
    }

    public int[] f() {
        Vector vector = this.f101363h;
        int size = vector == null ? 0 : vector.size();
        int i10 = this.f101356a;
        int[] iArr = new int[(i10 + 8 + size)];
        iArr[0] = i10;
        iArr[1] = this.f101357b;
        iArr[2] = this.f101362g;
        iArr[3] = this.f101370o;
        iArr[4] = this.f101371p;
        if (this.f101369n) {
            iArr[5] = 1;
        } else {
            iArr[5] = 0;
        }
        if (this.f101368m) {
            iArr[6] = 1;
        } else {
            iArr[6] = 0;
        }
        iArr[7] = size;
        for (int i11 = 0; i11 < this.f101356a; i11++) {
            iArr[i11 + 8] = this.f101367l[i11];
        }
        for (int i12 = 0; i12 < size; i12++) {
            iArr[this.f101356a + 8 + i12] = ((Integer) this.f101364i.elementAt(i12)).intValue();
        }
        return iArr;
    }

    public n[] g() {
        return m.e(this.f101358c);
    }

    public void h(Vector vector) {
        int i10;
        this.f101358c = new n[(this.f101356a - this.f101362g)];
        int i11 = 0;
        while (true) {
            i10 = this.f101356a;
            if (i11 >= i10 - this.f101362g) {
                break;
            }
            this.f101358c[i11] = new n(vector, i11, this.f101366k.get());
            i11++;
        }
        this.f101367l = new int[i10];
        int[] iArr = new int[2];
        iArr[1] = this.f101357b;
        iArr[0] = i10;
        this.f101361f = (byte[][]) Array.newInstance(Byte.TYPE, iArr);
        this.f101360e = new byte[this.f101357b];
        this.f101363h = new Vector();
        this.f101364i = new Vector();
        this.f101368m = true;
        this.f101369n = false;
        for (int i12 = 0; i12 < this.f101356a; i12++) {
            this.f101367l[i12] = -1;
        }
        this.f101359d = new Vector[(this.f101362g - 1)];
        for (int i13 = 0; i13 < this.f101362g - 1; i13++) {
            this.f101359d[i13] = new Vector();
        }
        this.f101370o = 3;
        this.f101371p = 0;
    }

    public void i(byte[] bArr, int i10) {
        this.f101358c[i10].j(bArr);
    }

    public void j(byte[] bArr) {
        if (this.f101369n) {
            System.out.print("Too much updates for Tree!!");
        } else if (!this.f101368m) {
            System.err.println("GMSSRootCalc not initialized!");
        } else {
            int[] iArr = this.f101367l;
            int i10 = iArr[0] + 1;
            iArr[0] = i10;
            if (i10 == 1) {
                System.arraycopy(bArr, 0, this.f101361f[0], 0, this.f101357b);
            } else if (i10 == 3 && this.f101356a > this.f101362g) {
                this.f101358c[0].k(bArr);
            }
            int i11 = this.f101367l[0];
            if ((i11 - 3) % 2 == 0 && i11 >= 3 && this.f101356a == this.f101362g) {
                this.f101359d[0].insertElementAt(bArr, 0);
            }
            if (this.f101367l[0] == 0) {
                this.f101363h.addElement(bArr);
                this.f101364i.addElement(j.g(0));
                return;
            }
            int i12 = this.f101357b;
            byte[] bArr2 = new byte[i12];
            int i13 = i12 << 1;
            byte[] bArr3 = new byte[i13];
            System.arraycopy(bArr, 0, bArr2, 0, i12);
            int i14 = 0;
            while (this.f101363h.size() > 0 && i14 == ((Integer) this.f101364i.lastElement()).intValue()) {
                System.arraycopy(this.f101363h.lastElement(), 0, bArr3, 0, this.f101357b);
                Vector vector = this.f101363h;
                vector.removeElementAt(vector.size() - 1);
                Vector vector2 = this.f101364i;
                vector2.removeElementAt(vector2.size() - 1);
                int i15 = this.f101357b;
                System.arraycopy(bArr2, 0, bArr3, i15, i15);
                this.f101365j.update(bArr3, 0, i13);
                bArr2 = new byte[this.f101365j.e()];
                this.f101365j.doFinal(bArr2, 0);
                i14++;
                if (i14 < this.f101356a) {
                    int[] iArr2 = this.f101367l;
                    int i16 = iArr2[i14] + 1;
                    iArr2[i14] = i16;
                    if (i16 == 1) {
                        System.arraycopy(bArr2, 0, this.f101361f[i14], 0, this.f101357b);
                    }
                    if (i14 >= this.f101356a - this.f101362g) {
                        if (i14 == 0) {
                            System.out.println("M���P");
                        }
                        int i17 = this.f101367l[i14];
                        if ((i17 - 3) % 2 == 0 && i17 >= 3) {
                            this.f101359d[i14 - (this.f101356a - this.f101362g)].insertElementAt(bArr2, 0);
                        }
                    } else if (this.f101367l[i14] == 3) {
                        this.f101358c[i14].k(bArr2);
                    }
                }
            }
            this.f101363h.addElement(bArr2);
            this.f101364i.addElement(j.g(i14));
            if (i14 == this.f101356a) {
                this.f101369n = true;
                this.f101368m = false;
                this.f101360e = (byte[]) this.f101363h.lastElement();
            }
        }
    }

    public void k(byte[] bArr, byte[] bArr2) {
        int i10 = this.f101371p;
        if (i10 < this.f101356a - this.f101362g && this.f101370o - 2 == this.f101367l[0]) {
            i(bArr, i10);
            this.f101371p++;
            this.f101370o *= 2;
        }
        j(bArr2);
    }

    public boolean l() {
        return this.f101369n;
    }

    public boolean m() {
        return this.f101368m;
    }

    public String toString() {
        Vector vector = this.f101363h;
        int size = vector == null ? 0 : vector.size();
        String str = "";
        for (int i10 = 0; i10 < this.f101356a + 8 + size; i10++) {
            str = str + f()[i10] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        }
        for (int i11 = 0; i11 < this.f101356a + 1 + size; i11++) {
            str = str + new String(h.h(e()[i11])) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        }
        return str + "  " + this.f101366k.get().e();
    }
}

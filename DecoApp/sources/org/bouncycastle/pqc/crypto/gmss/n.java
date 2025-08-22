package org.bouncycastle.pqc.crypto.gmss;

import ap.a;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.Vector;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.encoders.h;
import org.bouncycastle.util.j;

public class n {

    /* renamed from: a  reason: collision with root package name */
    private int f101411a;

    /* renamed from: b  reason: collision with root package name */
    private Vector f101412b;

    /* renamed from: c  reason: collision with root package name */
    private Vector f101413c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f101414d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f101415e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f101416f;

    /* renamed from: g  reason: collision with root package name */
    private int f101417g;

    /* renamed from: h  reason: collision with root package name */
    private int f101418h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f101419i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f101420j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f101421k;

    /* renamed from: l  reason: collision with root package name */
    private s f101422l;

    public n(Vector vector, int i10, s sVar) {
        this.f101412b = vector;
        this.f101411a = i10;
        this.f101414d = null;
        this.f101419i = false;
        this.f101420j = false;
        this.f101421k = false;
        this.f101422l = sVar;
        this.f101416f = new byte[sVar.e()];
        this.f101415e = new byte[this.f101422l.e()];
    }

    public n(s sVar, byte[][] bArr, int[] iArr) {
        this.f101422l = sVar;
        this.f101411a = iArr[0];
        this.f101417g = iArr[1];
        this.f101418h = iArr[2];
        if (iArr[3] == 1) {
            this.f101420j = true;
        } else {
            this.f101420j = false;
        }
        if (iArr[4] == 1) {
            this.f101419i = true;
        } else {
            this.f101419i = false;
        }
        if (iArr[5] == 1) {
            this.f101421k = true;
        } else {
            this.f101421k = false;
        }
        this.f101413c = new Vector();
        for (int i10 = 0; i10 < this.f101417g; i10++) {
            this.f101413c.addElement(j.g(iArr[i10 + 6]));
        }
        this.f101414d = bArr[0];
        this.f101415e = bArr[1];
        this.f101416f = bArr[2];
        this.f101412b = new Vector();
        for (int i11 = 0; i11 < this.f101417g; i11++) {
            this.f101412b.addElement(bArr[i11 + 3]);
        }
    }

    public void a() {
        this.f101419i = false;
        this.f101420j = false;
        this.f101414d = null;
        this.f101417g = 0;
        this.f101418h = -1;
    }

    public byte[] b() {
        return this.f101414d;
    }

    public int c() {
        return this.f101414d == null ? this.f101411a : this.f101418h;
    }

    public int d() {
        return this.f101414d == null ? this.f101411a : this.f101417g == 0 ? this.f101418h : Math.min(this.f101418h, ((Integer) this.f101413c.lastElement()).intValue());
    }

    public byte[] e() {
        return this.f101415e;
    }

    public byte[][] f() {
        int[] iArr = new int[2];
        iArr[1] = this.f101422l.e();
        iArr[0] = this.f101417g + 3;
        byte[][] bArr = (byte[][]) Array.newInstance(Byte.TYPE, iArr);
        bArr[0] = this.f101414d;
        bArr[1] = this.f101415e;
        bArr[2] = this.f101416f;
        for (int i10 = 0; i10 < this.f101417g; i10++) {
            bArr[i10 + 3] = (byte[]) this.f101412b.elementAt(i10);
        }
        return bArr;
    }

    public int[] g() {
        int i10 = this.f101417g;
        int[] iArr = new int[(i10 + 6)];
        iArr[0] = this.f101411a;
        iArr[1] = i10;
        iArr[2] = this.f101418h;
        if (this.f101420j) {
            iArr[3] = 1;
        } else {
            iArr[3] = 0;
        }
        if (this.f101419i) {
            iArr[4] = 1;
        } else {
            iArr[4] = 0;
        }
        if (this.f101421k) {
            iArr[5] = 1;
        } else {
            iArr[5] = 0;
        }
        for (int i11 = 0; i11 < this.f101417g; i11++) {
            iArr[i11 + 6] = ((Integer) this.f101413c.elementAt(i11)).intValue();
        }
        return iArr;
    }

    public Vector h() {
        return this.f101412b;
    }

    public void i() {
        if (this.f101421k) {
            this.f101413c = new Vector();
            this.f101417g = 0;
            this.f101414d = null;
            this.f101418h = -1;
            this.f101419i = true;
            System.arraycopy(this.f101416f, 0, this.f101415e, 0, this.f101422l.e());
            return;
        }
        throw new IllegalStateException("Seed " + this.f101411a + " not initialized");
    }

    public void j(byte[] bArr) {
        System.arraycopy(bArr, 0, this.f101416f, 0, this.f101422l.e());
        this.f101421k = true;
    }

    public void k(byte[] bArr) {
        if (!this.f101419i) {
            i();
        }
        this.f101414d = bArr;
        this.f101418h = this.f101411a;
        this.f101420j = true;
    }

    public void l(a aVar, byte[] bArr) {
        PrintStream printStream;
        String str;
        if (this.f101420j) {
            printStream = System.err;
            str = "No more update possible for treehash instance!";
        } else if (!this.f101419i) {
            printStream = System.err;
            str = "Treehash instance not initialized before update";
        } else {
            byte[] bArr2 = new byte[this.f101422l.e()];
            aVar.c(this.f101415e);
            if (this.f101414d == null) {
                this.f101414d = bArr;
                this.f101418h = 0;
            } else {
                int i10 = 0;
                while (this.f101417g > 0 && i10 == ((Integer) this.f101413c.lastElement()).intValue()) {
                    int e10 = this.f101422l.e() << 1;
                    byte[] bArr3 = new byte[e10];
                    System.arraycopy(this.f101412b.lastElement(), 0, bArr3, 0, this.f101422l.e());
                    Vector vector = this.f101412b;
                    vector.removeElementAt(vector.size() - 1);
                    Vector vector2 = this.f101413c;
                    vector2.removeElementAt(vector2.size() - 1);
                    System.arraycopy(bArr, 0, bArr3, this.f101422l.e(), this.f101422l.e());
                    this.f101422l.update(bArr3, 0, e10);
                    bArr = new byte[this.f101422l.e()];
                    this.f101422l.doFinal(bArr, 0);
                    i10++;
                    this.f101417g--;
                }
                this.f101412b.addElement(bArr);
                this.f101413c.addElement(j.g(i10));
                this.f101417g++;
                if (((Integer) this.f101413c.lastElement()).intValue() == this.f101418h) {
                    int e11 = this.f101422l.e() << 1;
                    byte[] bArr4 = new byte[e11];
                    System.arraycopy(this.f101414d, 0, bArr4, 0, this.f101422l.e());
                    System.arraycopy(this.f101412b.lastElement(), 0, bArr4, this.f101422l.e(), this.f101422l.e());
                    Vector vector3 = this.f101412b;
                    vector3.removeElementAt(vector3.size() - 1);
                    Vector vector4 = this.f101413c;
                    vector4.removeElementAt(vector4.size() - 1);
                    this.f101422l.update(bArr4, 0, e11);
                    byte[] bArr5 = new byte[this.f101422l.e()];
                    this.f101414d = bArr5;
                    this.f101422l.doFinal(bArr5, 0);
                    this.f101418h++;
                    this.f101417g = 0;
                }
            }
            if (this.f101418h == this.f101411a) {
                this.f101420j = true;
                return;
            }
            return;
        }
        printStream.println(str);
    }

    public void m(a aVar) {
        aVar.c(this.f101416f);
    }

    public boolean n() {
        return this.f101420j;
    }

    public boolean o() {
        return this.f101419i;
    }

    public String toString() {
        StringBuilder sb2;
        String str = "Treehash    : ";
        for (int i10 = 0; i10 < this.f101417g + 6; i10++) {
            str = str + g()[i10] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        }
        for (int i11 = 0; i11 < this.f101417g + 3; i11++) {
            if (f()[i11] != null) {
                sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(new String(h.h(f()[i11])));
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            } else {
                sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("null ");
            }
            str = sb2.toString();
        }
        return str + "  " + this.f101422l.e();
    }
}

package org.bouncycastle.pqc.crypto.gmss;

import ap.a;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.encoders.h;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private s f101314a;

    /* renamed from: b  reason: collision with root package name */
    private int f101315b;

    /* renamed from: c  reason: collision with root package name */
    private int f101316c;

    /* renamed from: d  reason: collision with root package name */
    private a f101317d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f101318e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f101319f;

    /* renamed from: g  reason: collision with root package name */
    private int f101320g;

    /* renamed from: h  reason: collision with root package name */
    private int f101321h;

    /* renamed from: i  reason: collision with root package name */
    private int f101322i;

    /* renamed from: j  reason: collision with root package name */
    private int f101323j;

    /* renamed from: k  reason: collision with root package name */
    private int f101324k;

    /* renamed from: l  reason: collision with root package name */
    private byte[] f101325l;

    /* renamed from: m  reason: collision with root package name */
    byte[] f101326m;

    e(s sVar, int i10, int i11) {
        this.f101323j = i10;
        this.f101314a = sVar;
        this.f101317d = new a(sVar);
        int e10 = this.f101314a.e();
        this.f101315b = e10;
        double d10 = (double) i10;
        int ceil = (int) Math.ceil(((double) (e10 << 3)) / d10);
        int ceil2 = ceil + ((int) Math.ceil(((double) b((ceil << i10) + 1)) / d10));
        this.f101316c = ceil2;
        int i12 = 1 << i10;
        this.f101322i = i12;
        this.f101324k = (int) Math.ceil(((double) ((((i12 - 1) * ceil2) + 1) + ceil2)) / ((double) i11));
        int i13 = this.f101315b;
        this.f101325l = new byte[i13];
        this.f101318e = new byte[i13];
        this.f101326m = new byte[i13];
        this.f101319f = new byte[(i13 * this.f101316c)];
    }

    public e(s sVar, int i10, int i11, byte[] bArr) {
        this.f101323j = i10;
        this.f101314a = sVar;
        this.f101317d = new a(sVar);
        int e10 = this.f101314a.e();
        this.f101315b = e10;
        double d10 = (double) i10;
        int ceil = (int) Math.ceil(((double) (e10 << 3)) / d10);
        int ceil2 = ceil + ((int) Math.ceil(((double) b((ceil << i10) + 1)) / d10));
        this.f101316c = ceil2;
        int i12 = 1 << i10;
        this.f101322i = i12;
        this.f101324k = (int) Math.ceil(((double) ((((i12 - 1) * ceil2) + 1) + ceil2)) / ((double) i11));
        int i13 = this.f101315b;
        this.f101325l = new byte[i13];
        this.f101318e = new byte[i13];
        this.f101326m = new byte[i13];
        this.f101319f = new byte[(i13 * this.f101316c)];
        e(bArr);
    }

    public e(s sVar, byte[][] bArr, int[] iArr) {
        this.f101320g = iArr[0];
        this.f101321h = iArr[1];
        this.f101324k = iArr[2];
        this.f101323j = iArr[3];
        this.f101314a = sVar;
        this.f101317d = new a(sVar);
        int e10 = this.f101314a.e();
        this.f101315b = e10;
        int ceil = (int) Math.ceil(((double) (e10 << 3)) / ((double) this.f101323j));
        this.f101316c = ceil + ((int) Math.ceil(((double) b((ceil << this.f101323j) + 1)) / ((double) this.f101323j)));
        this.f101322i = 1 << this.f101323j;
        this.f101326m = bArr[0];
        this.f101325l = bArr[1];
        this.f101319f = bArr[2];
        this.f101318e = bArr[3];
    }

    private e(e eVar) {
        this.f101314a = eVar.f101314a;
        this.f101315b = eVar.f101315b;
        this.f101316c = eVar.f101316c;
        this.f101317d = eVar.f101317d;
        this.f101318e = org.bouncycastle.util.a.p(eVar.f101318e);
        this.f101319f = org.bouncycastle.util.a.p(eVar.f101319f);
        this.f101320g = eVar.f101320g;
        this.f101321h = eVar.f101321h;
        this.f101322i = eVar.f101322i;
        this.f101323j = eVar.f101323j;
        this.f101324k = eVar.f101324k;
        this.f101325l = org.bouncycastle.util.a.p(eVar.f101325l);
        this.f101326m = org.bouncycastle.util.a.p(eVar.f101326m);
    }

    private int b(int i10) {
        int i11 = 1;
        int i12 = 2;
        while (i12 < i10) {
            i12 <<= 1;
            i11++;
        }
        return i11;
    }

    private void g() {
        byte[] bArr = new byte[this.f101314a.e()];
        for (int i10 = 0; i10 < this.f101324k + 10000; i10++) {
            int i11 = this.f101320g;
            if (i11 == this.f101316c && this.f101321h == this.f101322i - 1) {
                s sVar = this.f101314a;
                byte[] bArr2 = this.f101319f;
                sVar.update(bArr2, 0, bArr2.length);
                byte[] bArr3 = new byte[this.f101314a.e()];
                this.f101318e = bArr3;
                this.f101314a.doFinal(bArr3, 0);
                return;
            }
            if (i11 == 0 || this.f101321h == this.f101322i - 1) {
                this.f101320g = i11 + 1;
                this.f101321h = 0;
                this.f101326m = this.f101317d.c(this.f101325l);
            } else {
                s sVar2 = this.f101314a;
                byte[] bArr4 = this.f101326m;
                sVar2.update(bArr4, 0, bArr4.length);
                this.f101326m = bArr;
                this.f101314a.doFinal(bArr, 0);
                int i12 = this.f101321h + 1;
                this.f101321h = i12;
                if (i12 == this.f101322i - 1) {
                    byte[] bArr5 = this.f101326m;
                    byte[] bArr6 = this.f101319f;
                    int i13 = this.f101315b;
                    System.arraycopy(bArr5, 0, bArr6, (this.f101320g - 1) * i13, i13);
                }
            }
        }
        throw new IllegalStateException("unable to updateLeaf in steps: " + this.f101324k + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f101320g + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f101321h);
    }

    public byte[] a() {
        return org.bouncycastle.util.a.p(this.f101318e);
    }

    public byte[][] c() {
        return new byte[][]{this.f101326m, this.f101325l, this.f101319f, this.f101318e};
    }

    public int[] d() {
        return new int[]{this.f101320g, this.f101321h, this.f101324k, this.f101323j};
    }

    /* access modifiers changed from: package-private */
    public void e(byte[] bArr) {
        this.f101320g = 0;
        this.f101321h = 0;
        byte[] bArr2 = new byte[this.f101315b];
        System.arraycopy(bArr, 0, bArr2, 0, this.f101325l.length);
        this.f101325l = this.f101317d.c(bArr2);
    }

    /* access modifiers changed from: package-private */
    public e f() {
        e eVar = new e(this);
        eVar.g();
        return eVar;
    }

    public String toString() {
        StringBuilder sb2;
        String str = "";
        for (int i10 = 0; i10 < 4; i10++) {
            str = str + d()[i10] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        }
        String str2 = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f101315b + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f101316c + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f101322i + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        byte[][] c10 = c();
        for (int i11 = 0; i11 < 4; i11++) {
            if (c10[i11] != null) {
                sb2 = new StringBuilder();
                sb2.append(str2);
                sb2.append(new String(h.h(c10[i11])));
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            } else {
                sb2 = new StringBuilder();
                sb2.append(str2);
                sb2.append("null ");
            }
            str2 = sb2.toString();
        }
        return str2;
    }
}

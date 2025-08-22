package jcifs.netbios;

import jcifs.internal.smb1.c;
import jcifs.util.e;
import jcifs.util.f;
import tl.g;
import tl.q;

public class b implements q {

    /* renamed from: f  reason: collision with root package name */
    private static final int f91601f = 31;

    /* renamed from: g  reason: collision with root package name */
    private static final int f91602g = 33;

    /* renamed from: a  reason: collision with root package name */
    public String f91603a;

    /* renamed from: b  reason: collision with root package name */
    public String f91604b;

    /* renamed from: c  reason: collision with root package name */
    public int f91605c;

    /* renamed from: d  reason: collision with root package name */
    int f91606d;

    /* renamed from: e  reason: collision with root package name */
    private g f91607e;

    b(g gVar) {
        this.f91607e = gVar;
    }

    public b(g gVar, String str, int i10, String str2) {
        this.f91607e = gVar;
        this.f91603a = (str.length() > 15 ? str.substring(0, 15) : str).toUpperCase();
        this.f91605c = i10;
        this.f91604b = (str2 == null || str2.length() <= 0) ? gVar.Q() : str2;
        this.f91606d = 0;
    }

    public b(g gVar, q qVar) {
        this.f91607e = gVar;
        this.f91603a = qVar.getName();
        this.f91605c = qVar.a();
        this.f91604b = qVar.b();
        if (qVar instanceof b) {
            this.f91606d = ((b) qVar).f91606d;
        }
    }

    public int a() {
        return this.f91605c;
    }

    public String b() {
        return this.f91604b;
    }

    public boolean c() {
        return "0.0.0.0".equals(this.f91603a) && this.f91605c == 0 && this.f91604b == null;
    }

    /* access modifiers changed from: package-private */
    public int d(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = bArr[i10] & 255;
        if (i12 == 0) {
            this.f91604b = null;
            return 1;
        }
        StringBuffer stringBuffer = new StringBuffer(f.c(bArr, i11, i12, this.f91607e));
        while (true) {
            int i13 = i11 + i12;
            i12 = i13 + 1;
            i11 = bArr[i13] & 255;
            if (i11 != 0) {
                stringBuffer.append('.');
                stringBuffer.append(f.c(bArr, i12, i11, this.f91607e));
            } else {
                this.f91604b = stringBuffer.toString();
                return i12 - i10;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public int e(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[33];
        int i11 = 15;
        for (int i12 = 0; i12 < 15; i12++) {
            int i13 = i12 * 2;
            byte b10 = (byte) (((bArr[(i13 + 1) + i10] & 255) - 65) << 4);
            bArr2[i12] = b10;
            byte b11 = (byte) (((byte) (((bArr[(i13 + 2) + i10] & 255) - 65) & 15)) | b10);
            bArr2[i12] = b11;
            if (b11 != 32) {
                i11 = i12 + 1;
            }
        }
        this.f91603a = f.c(bArr2, 0, i11, this.f91607e);
        int i14 = i10 + 31;
        this.f91605c = (((bArr[i14 + 1] & 255) - 65) & 15) | (((bArr[i14] & 255) - 65) << 4);
        return d(bArr, i10 + 33) + 33;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return (this.f91604b == null && bVar.f91604b == null) ? this.f91603a.equals(bVar.f91603a) && this.f91605c == bVar.f91605c : this.f91603a.equals(bVar.f91603a) && this.f91605c == bVar.f91605c && this.f91604b.equals(bVar.f91604b);
    }

    /* access modifiers changed from: package-private */
    public int f(byte[] bArr, int i10) {
        String str = this.f91604b;
        if (str == null) {
            bArr[i10] = 0;
            return 1;
        }
        int i11 = i10 + 1;
        bArr[i10] = c.f91088g1;
        System.arraycopy(f.g(str, this.f91607e), 0, bArr, i11, this.f91604b.length());
        int length = i11 + this.f91604b.length();
        bArr[length] = 0;
        int i12 = (length + 1) - 2;
        int length2 = i12 - this.f91604b.length();
        int i13 = 0;
        while (true) {
            if (bArr[i12] == 46) {
                bArr[i12] = (byte) i13;
                i13 = 0;
            } else {
                i13++;
            }
            int i14 = i12 - 1;
            if (i12 <= length2) {
                return this.f91604b.length() + 2;
            }
            i12 = i14;
        }
    }

    /* access modifiers changed from: package-private */
    public int g(byte[] bArr, int i10) {
        bArr[i10] = 32;
        byte[] g10 = f.g(this.f91603a, this.f91607e);
        int i11 = 0;
        while (i11 < g10.length) {
            int i12 = i11 * 2;
            bArr[i12 + 1 + i10] = (byte) (((g10[i11] & 240) >> 4) + 65);
            bArr[i12 + 2 + i10] = (byte) ((15 & g10[i11]) + 65);
            i11++;
        }
        while (i11 < 15) {
            int i13 = i11 * 2;
            bArr[i13 + 1 + i10] = 67;
            bArr[i13 + 2 + i10] = 65;
            i11++;
        }
        int i14 = i10 + 31;
        int i15 = this.f91605c;
        bArr[i14] = (byte) (((i15 & 240) >> 4) + 65);
        bArr[i14 + 1] = (byte) ((i15 & 15) + 65);
        return f(bArr, i10 + 33) + 33;
    }

    public String getName() {
        return this.f91603a;
    }

    public int hashCode() {
        int hashCode = this.f91603a.hashCode() + (this.f91605c * 65599) + (this.f91606d * 65599);
        String str = this.f91604b;
        return (str == null || str.length() == 0) ? hashCode : hashCode + this.f91604b.hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String str = this.f91603a;
        if (str == null) {
            str = "null";
        } else if (str.charAt(0) == 1) {
            char[] charArray = str.toCharArray();
            charArray[0] = '.';
            charArray[1] = '.';
            charArray[14] = '.';
            str = new String(charArray);
        }
        stringBuffer.append(str);
        stringBuffer.append("<");
        stringBuffer.append(e.c(this.f91605c, 2));
        stringBuffer.append(">");
        if (this.f91604b != null) {
            stringBuffer.append(com.alibaba.android.arouter.utils.b.f17338h);
            stringBuffer.append(this.f91604b);
        }
        return stringBuffer.toString();
    }
}

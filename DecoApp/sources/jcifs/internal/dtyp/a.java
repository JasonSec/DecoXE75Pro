package jcifs.internal.dtyp;

import jcifs.smb.u;
import jcifs.util.e;
import tl.i;

public class a implements tl.a, i {

    /* renamed from: j0  reason: collision with root package name */
    boolean f91053j0;

    /* renamed from: k0  reason: collision with root package name */
    int f91054k0;

    /* renamed from: l0  reason: collision with root package name */
    int f91055l0;

    /* renamed from: m0  reason: collision with root package name */
    u f91056m0;

    public String a() {
        int i10 = this.f91054k0 & 11;
        if (i10 == 0) {
            return "This folder only";
        }
        if (i10 == 1) {
            return "This folder and files";
        }
        if (i10 == 2) {
            return "This folder and subfolders";
        }
        if (i10 == 3) {
            return "This folder, subfolders and files";
        }
        switch (i10) {
            case 9:
                return "Files only";
            case 10:
                return "Subfolders only";
            case 11:
                return "Subfolders and files only";
            default:
                return "Invalid";
        }
    }

    public int d() {
        return this.f91055l0;
    }

    public int f(byte[] bArr, int i10, int i11) {
        int i12 = i10 + 1;
        this.f91053j0 = bArr[i10] == 0;
        int i13 = i12 + 1;
        this.f91054k0 = bArr[i12] & 255;
        int a10 = wl.a.a(bArr, i13);
        int i14 = i13 + 2;
        this.f91055l0 = wl.a.b(bArr, i14);
        this.f91056m0 = new u(bArr, i14 + 4);
        return a10;
    }

    public int getFlags() {
        return this.f91054k0;
    }

    public boolean h() {
        return this.f91053j0;
    }

    public boolean k() {
        return (this.f91054k0 & 16) != 0;
    }

    /* access modifiers changed from: package-private */
    public void l(StringBuffer stringBuffer, String str, int i10) {
        stringBuffer.append(str);
        int length = i10 - str.length();
        for (int i11 = 0; i11 < length; i11++) {
            stringBuffer.append(' ');
        }
    }

    /* renamed from: m */
    public u g() {
        return this.f91056m0;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(h() ? "Allow " : "Deny  ");
        l(stringBuffer, this.f91056m0.e(), 25);
        stringBuffer.append(" 0x");
        stringBuffer.append(e.c(this.f91055l0, 8));
        stringBuffer.append(' ');
        stringBuffer.append(k() ? "Inherited " : "Direct    ");
        l(stringBuffer, a(), 34);
        return stringBuffer.toString();
    }
}

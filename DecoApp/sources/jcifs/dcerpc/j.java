package jcifs.dcerpc;

import jcifs.dcerpc.k;

public class j extends k.c {

    /* renamed from: d  reason: collision with root package name */
    boolean f90712d;

    public j(String str, boolean z10) {
        this.f90712d = z10;
        int length = str.length();
        int i10 = length + (z10 ? 1 : 0);
        short s10 = (short) (i10 * 2);
        this.f90720b = s10;
        this.f90719a = s10;
        this.f90721c = new short[i10];
        int i11 = 0;
        while (i11 < length) {
            this.f90721c[i11] = (short) str.charAt(i11);
            i11++;
        }
        if (z10) {
            this.f90721c[i11] = 0;
        }
    }

    public j(k.c cVar, boolean z10) {
        this.f90719a = cVar.f90719a;
        this.f90720b = cVar.f90720b;
        this.f90721c = cVar.f90721c;
        this.f90712d = z10;
    }

    public j(boolean z10) {
        this.f90712d = z10;
    }

    public String toString() {
        int i10 = (this.f90719a / 2) - (this.f90712d ? 1 : 0);
        char[] cArr = new char[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            cArr[i11] = (char) this.f90721c[i11];
        }
        return new String(cArr, 0, i10);
    }
}

package jcifs.smb;

class x {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f92093a = new byte[0];

    x() {
    }

    x(byte[] bArr) {
        c(bArr);
    }

    /* access modifiers changed from: package-private */
    public byte[] a() {
        return this.f92093a;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        byte[] bArr = this.f92093a;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    /* access modifiers changed from: package-private */
    public void c(byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        this.f92093a = bArr;
    }

    /* access modifiers changed from: protected */
    public Object clone() throws CloneNotSupportedException {
        return new x((byte[]) this.f92093a.clone());
    }

    public boolean equals(Object obj) {
        try {
            x xVar = (x) obj;
            int i10 = 0;
            while (true) {
                byte[] bArr = this.f92093a;
                if (i10 >= bArr.length) {
                    return true;
                }
                if (bArr[i10] != xVar.f92093a[i10]) {
                    return false;
                }
                i10++;
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    public int hashCode() {
        return this.f92093a.hashCode();
    }

    public String toString() {
        String str = "";
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f92093a;
            if (i10 >= bArr.length) {
                return str;
            }
            byte b10 = bArr[i10] & 255;
            if (b10 <= 15) {
                str = str + "0";
            }
            str = str + Integer.toHexString(b10);
            i10++;
        }
    }
}

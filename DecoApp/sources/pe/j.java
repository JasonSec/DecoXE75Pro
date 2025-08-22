package pe;

import java.util.ArrayList;
import java.util.List;
import vd.a;
import xd.b;

public class j {

    /* renamed from: a  reason: collision with root package name */
    private String f67838a;

    /* renamed from: b  reason: collision with root package name */
    private byte f67839b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f67840c;

    /* renamed from: d  reason: collision with root package name */
    private List<String> f67841d;

    /* renamed from: e  reason: collision with root package name */
    private List<String> f67842e;

    public j(String str, byte b10, boolean z10) {
        this(str, b10, z10, (List<String>) null);
    }

    public j(String str, byte b10, boolean z10, List<String> list) {
        this(str, b10, z10, list, (List<String>) null);
    }

    public j(String str, byte b10, boolean z10, List<String> list, List<String> list2) {
        this.f67838a = str;
        this.f67839b = b10;
        this.f67840c = z10;
        this.f67841d = list;
        this.f67842e = list2;
    }

    private short b() {
        if (!b.i(this.f67838a)) {
            try {
                return a.c(xd.a.v(this.f67838a));
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    private byte[] d(int i10) {
        byte b10;
        int i11;
        byte[] bArr;
        List<String> list = this.f67842e;
        if (list == null || list.isEmpty() || i10 < 7) {
            return new byte[0];
        }
        int i12 = 4;
        int i13 = (i10 - 3) - 4;
        int a10 = vd.b.a(this.f67842e.get(0));
        List<String> list2 = this.f67842e;
        int a11 = vd.b.a(list2.get(list2.size() - 1)) - a10;
        if (i13 <= 0 || a11 <= 0 || a11 > 65535) {
            i11 = 4;
            b10 = 2;
        } else if (a11 > 255) {
            b10 = 3;
            i11 = 2;
        } else {
            b10 = 4;
            i11 = 1;
        }
        int i14 = i13 / i11;
        if (i14 == 0) {
            i11 = 4;
            b10 = 2;
        }
        int size = this.f67842e.size();
        int min = Math.min(i14, this.f67842e.size() - 1);
        if (size > 1) {
            i12 = 4 + (i11 * min);
        }
        byte[] bArr2 = new byte[(i12 + 3)];
        System.arraycopy(new byte[]{b10}, 0, bArr2, 0, 1);
        byte[] f10 = a.f((short) i12);
        System.arraycopy(f10, 0, bArr2, 1, f10.length);
        int length = f10.length + 1;
        int a12 = vd.b.a(this.f67842e.get(0));
        byte[] e10 = a.e(a12);
        System.arraycopy(e10, 0, bArr2, length, e10.length);
        int length2 = length + e10.length;
        for (int i15 = 1; i15 <= min; i15++) {
            int a13 = vd.b.a(this.f67842e.get(i15));
            if (b10 == 2) {
                bArr = a.e(a13);
            } else if (b10 == 3) {
                bArr = a.f((short) (a13 - a12));
            } else {
                bArr = new byte[]{(byte) (a13 - a12)};
            }
            System.arraycopy(bArr, 0, bArr2, length2, bArr.length);
            length2 += bArr.length;
        }
        return bArr2;
    }

    private byte[] g(int i10) {
        List<String> list = this.f67841d;
        if (list == null || list.isEmpty() || i10 < 9) {
            return new byte[0];
        }
        int i11 = i10 - 3;
        ArrayList<byte[]> arrayList = new ArrayList<>();
        int i12 = 0;
        for (String b10 : this.f67841d) {
            byte[] b11 = re.a.b(b10);
            if (b11 != null) {
                i11 -= b11.length;
                if (i11 < 0) {
                    break;
                }
                arrayList.add(b11);
                i12 += b11.length;
            }
        }
        if (arrayList.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = new byte[(i12 + 3)];
        System.arraycopy(new byte[]{1}, 0, bArr, 0, 1);
        byte[] f10 = a.f((short) i12);
        System.arraycopy(f10, 0, bArr, 1, f10.length);
        int length = 1 + f10.length;
        for (byte[] bArr2 : arrayList) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public byte[] a(int i10) {
        int i11 = i10 - 12;
        byte b10 = 0;
        if (i11 <= 0) {
            return new byte[0];
        }
        List<String> list = this.f67841d;
        byte[] d10 = (list == null || list.isEmpty()) ? d(i11) : g(i11);
        if (d10.length == 0) {
            return d10;
        }
        if (!this.f67840c) {
            b10 = Byte.MIN_VALUE;
        }
        List<String> list2 = this.f67841d;
        if (list2 == null || list2.isEmpty()) {
            b10 = (byte) (b10 | h.J);
        }
        return new com.tplink.tdp.packet.a(b(), this.f67839b, b10, d10).i();
    }

    public byte c() {
        return this.f67839b;
    }

    public List<String> e() {
        return this.f67842e;
    }

    public List<String> f() {
        return this.f67841d;
    }

    public String h() {
        return this.f67838a;
    }

    public boolean i() {
        return this.f67840c;
    }

    public void j(boolean z10) {
        this.f67840c = z10;
    }

    public void k(byte b10) {
        this.f67839b = b10;
    }

    public void l(List<String> list) {
        this.f67842e = list;
    }

    public void m(List<String> list) {
        this.f67841d = list;
    }

    public void n(String str) {
        this.f67838a = str;
    }
}

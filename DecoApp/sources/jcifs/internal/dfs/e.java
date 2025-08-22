package jcifs.internal.dfs;

import java.util.ArrayList;
import jcifs.RuntimeCIFSException;
import jcifs.util.f;
import tl.i;
import wl.a;

public class e implements i {

    /* renamed from: j0  reason: collision with root package name */
    int f91042j0;

    /* renamed from: k0  reason: collision with root package name */
    int f91043k0;

    /* renamed from: l0  reason: collision with root package name */
    int f91044l0;

    /* renamed from: m0  reason: collision with root package name */
    int f91045m0;

    /* renamed from: n0  reason: collision with root package name */
    int f91046n0;

    /* renamed from: o0  reason: collision with root package name */
    String f91047o0;

    /* renamed from: p0  reason: collision with root package name */
    int f91048p0;

    /* renamed from: q0  reason: collision with root package name */
    String f91049q0 = null;

    /* renamed from: r0  reason: collision with root package name */
    String f91050r0 = null;

    /* renamed from: s0  reason: collision with root package name */
    String f91051s0 = null;

    /* renamed from: t0  reason: collision with root package name */
    String[] f91052t0 = new String[0];

    private static String r(byte[] bArr, int i10, int i11) {
        if (i10 % 2 != 0) {
            i10++;
        }
        return f.d(bArr, i10, f.b(bArr, i10, i11));
    }

    public final String a() {
        return this.f91047o0;
    }

    public final String[] d() {
        return this.f91052t0;
    }

    public int f(byte[] bArr, int i10, int i11) {
        int a10 = a.a(bArr, i10);
        this.f91042j0 = a10;
        if (a10 == 3 || a10 == 1) {
            int i12 = i10 + 2;
            this.f91043k0 = a.a(bArr, i12);
            int i13 = i12 + 2;
            this.f91044l0 = a.a(bArr, i13);
            int i14 = i13 + 2;
            this.f91045m0 = a.a(bArr, i14);
            int i15 = i14 + 2;
            int i16 = this.f91042j0;
            if (i16 == 3) {
                this.f91046n0 = a.a(bArr, i15);
                int i17 = i15 + 2;
                this.f91048p0 = a.a(bArr, i17);
                int i18 = i17 + 2;
                if ((this.f91045m0 & 2) == 0) {
                    int a11 = a.a(bArr, i18);
                    int i19 = i18 + 2;
                    int a12 = a.a(bArr, i19);
                    int a13 = a.a(bArr, i19 + 2);
                    if (a11 > 0) {
                        this.f91049q0 = r(bArr, a11 + i10, i11);
                    }
                    if (a13 > 0) {
                        this.f91050r0 = r(bArr, a13 + i10, i11);
                    }
                    if (a12 > 0) {
                        this.f91047o0 = r(bArr, i10 + a12, i11);
                    }
                } else {
                    int a14 = a.a(bArr, i18);
                    int i20 = i18 + 2;
                    int a15 = a.a(bArr, i20);
                    int a16 = a.a(bArr, i20 + 2);
                    if (a14 > 0) {
                        this.f91051s0 = r(bArr, a14 + i10, i11);
                    }
                    if (a16 > 0) {
                        ArrayList arrayList = new ArrayList();
                        for (int i21 = 0; i21 < a15; i21++) {
                            String r10 = r(bArr, i10 + a16, i11);
                            arrayList.add(r10);
                            a16 += (r10.length() * 2) + 2;
                        }
                        this.f91052t0 = (String[]) arrayList.toArray(new String[arrayList.size()]);
                    }
                }
            } else if (i16 == 1) {
                this.f91050r0 = r(bArr, i15, i11);
            }
            return this.f91043k0;
        }
        throw new RuntimeCIFSException("Version " + this.f91042j0 + " referral not supported. Please report this to jcifs at samba dot org.");
    }

    public final String g() {
        return this.f91050r0;
    }

    public final int h() {
        return this.f91046n0;
    }

    public final int k() {
        return this.f91045m0;
    }

    public final String l() {
        return this.f91049q0;
    }

    public final int m() {
        return this.f91044l0;
    }

    public final int n() {
        return this.f91043k0;
    }

    public final String o() {
        return this.f91051s0;
    }

    public final int p() {
        return this.f91048p0;
    }

    public final int q() {
        return this.f91042j0;
    }

    public String toString() {
        return new String("Referral[version=" + this.f91042j0 + ",size=" + this.f91043k0 + ",serverType=" + this.f91044l0 + ",flags=" + this.f91045m0 + ",proximity=" + this.f91046n0 + ",ttl=" + this.f91048p0 + ",path=" + this.f91049q0 + ",altPath=" + this.f91047o0 + ",node=" + this.f91050r0 + "]");
    }
}

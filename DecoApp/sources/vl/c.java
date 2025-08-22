package vl;

import java.util.Date;
import jcifs.internal.SMBProtocolDecodingException;
import jcifs.smb.j;
import jcifs.util.f;
import tl.g;
import tl.i;
import wl.a;

public class c implements j, i {

    /* renamed from: j0  reason: collision with root package name */
    private int f98383j0;

    /* renamed from: k0  reason: collision with root package name */
    private int f98384k0;

    /* renamed from: l0  reason: collision with root package name */
    private long f98385l0;

    /* renamed from: m0  reason: collision with root package name */
    private long f98386m0;

    /* renamed from: n0  reason: collision with root package name */
    private long f98387n0;

    /* renamed from: o0  reason: collision with root package name */
    private long f98388o0;

    /* renamed from: p0  reason: collision with root package name */
    private long f98389p0;

    /* renamed from: q0  reason: collision with root package name */
    private long f98390q0;

    /* renamed from: r0  reason: collision with root package name */
    private int f98391r0;

    /* renamed from: s0  reason: collision with root package name */
    private int f98392s0;

    /* renamed from: t0  reason: collision with root package name */
    private String f98393t0;

    /* renamed from: u0  reason: collision with root package name */
    private String f98394u0;

    /* renamed from: v0  reason: collision with root package name */
    private final g f98395v0;

    /* renamed from: w0  reason: collision with root package name */
    private final boolean f98396w0;

    public c(g gVar, boolean z10) {
        this.f98395v0 = gVar;
        this.f98396w0 = z10;
    }

    public long Q() {
        return this.f98386m0;
    }

    public long S() {
        return this.f98387n0;
    }

    public int T() {
        return this.f98384k0;
    }

    public String a() {
        return this.f98394u0;
    }

    public int d() {
        return this.f98391r0;
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        String str;
        this.f98383j0 = a.b(bArr, i10);
        int i12 = i10 + 4;
        this.f98384k0 = a.b(bArr, i12);
        int i13 = i12 + 4;
        this.f98385l0 = a.d(bArr, i13);
        int i14 = i13 + 8;
        this.f98386m0 = a.d(bArr, i14);
        int i15 = i14 + 8;
        this.f98387n0 = a.d(bArr, i15);
        int i16 = i15 + 8;
        this.f98388o0 = a.d(bArr, i16);
        int i17 = i16 + 8;
        this.f98389p0 = a.c(bArr, i17);
        int i18 = i17 + 8;
        this.f98390q0 = a.c(bArr, i18);
        int i19 = i18 + 8;
        this.f98391r0 = a.b(bArr, i19);
        int i20 = i19 + 4;
        int b10 = a.b(bArr, i20);
        int i21 = i20 + 4;
        this.f98392s0 = a.b(bArr, i21);
        int i22 = i21 + 4;
        int i23 = i22 + 2;
        this.f98393t0 = f.d(bArr, i23, bArr[i22] & 255);
        int i24 = i23 + 24;
        if (this.f98396w0) {
            if (b10 > 0) {
                int i25 = i24 + b10;
                if (bArr[i25 - 1] == 0 && bArr[i25 - 2] == 0) {
                    b10 -= 2;
                }
            }
            str = f.d(bArr, i24, b10);
        } else {
            if (b10 > 0 && bArr[(i24 + b10) - 1] == 0) {
                b10--;
            }
            str = f.c(bArr, i24, b10, this.f98395v0);
        }
        this.f98394u0 = str;
        return i10 - (i24 + b10);
    }

    public int g() {
        return this.f98383j0;
    }

    public String getName() {
        return this.f98394u0;
    }

    public int getType() {
        return 1;
    }

    public long length() {
        return this.f98389p0;
    }

    public String toString() {
        return new String("SmbFindFileBothDirectoryInfo[nextEntryOffset=" + this.f98383j0 + ",fileIndex=" + this.f98384k0 + ",creationTime=" + new Date(this.f98385l0) + ",lastAccessTime=" + new Date(this.f98386m0) + ",lastWriteTime=" + new Date(this.f98387n0) + ",changeTime=" + new Date(this.f98388o0) + ",endOfFile=" + this.f98389p0 + ",allocationSize=" + this.f98390q0 + ",extFileAttributes=" + this.f98391r0 + ",eaSize=" + this.f98392s0 + ",shortName=" + this.f98393t0 + ",filename=" + this.f98394u0 + "]");
    }

    public long v() {
        return this.f98385l0;
    }
}

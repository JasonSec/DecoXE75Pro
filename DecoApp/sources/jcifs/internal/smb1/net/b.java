package jcifs.internal.smb1.net;

import jcifs.smb.j;
import jcifs.util.e;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.g;

public class b extends jcifs.internal.smb1.trans.b {
    private static final Logger V1 = LoggerFactory.getLogger((Class<?>) b.class);
    private int S1;
    private int T1;
    private String U1;

    class a implements j {

        /* renamed from: j0  reason: collision with root package name */
        String f91181j0;

        /* renamed from: k0  reason: collision with root package name */
        int f91182k0;

        /* renamed from: l0  reason: collision with root package name */
        int f91183l0;

        /* renamed from: m0  reason: collision with root package name */
        int f91184m0;

        /* renamed from: n0  reason: collision with root package name */
        String f91185n0;

        a() {
        }

        public long Q() {
            return 0;
        }

        public long S() {
            return 0;
        }

        public int T() {
            return 0;
        }

        public int d() {
            return 17;
        }

        public String getName() {
            return this.f91181j0;
        }

        public int getType() {
            return (this.f91184m0 & Integer.MIN_VALUE) != 0 ? 2 : 4;
        }

        public long length() {
            return 0;
        }

        public String toString() {
            return new String("ServerInfo1[name=" + this.f91181j0 + ",versionMajor=" + this.f91182k0 + ",versionMinor=" + this.f91183l0 + ",type=0x" + e.c(this.f91184m0, 8) + ",commentOrMasterBrowser=" + this.f91185n0 + "]");
        }

        public long v() {
            return 0;
        }
    }

    public b(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public int l1(byte[] bArr, int i10, int i11) {
        a[] aVarArr = new a[g1()];
        String str = null;
        int i12 = i10;
        a aVar = null;
        for (int i13 = 0; i13 < g1(); i13++) {
            aVar = new a();
            aVarArr[i13] = aVar;
            aVar.f91181j0 = P0(bArr, i12, 16, false);
            int i14 = i12 + 16;
            int i15 = i14 + 1;
            aVar.f91182k0 = bArr[i14] & 255;
            int i16 = i15 + 1;
            aVar.f91183l0 = bArr[i15] & 255;
            aVar.f91184m0 = wl.a.b(bArr, i16);
            int i17 = i16 + 4;
            int b10 = wl.a.b(bArr, i17);
            i12 = i17 + 4;
            aVar.f91185n0 = P0(bArr, ((b10 & 65535) - this.S1) + i10, 48, false);
            Logger logger = V1;
            if (logger.isTraceEnabled()) {
                logger.trace(aVar.toString());
            }
        }
        s1(aVarArr);
        if (aVar != null) {
            str = aVar.f91181j0;
        }
        this.U1 = str;
        return i12 - i10;
    }

    /* access modifiers changed from: protected */
    public int m1(byte[] bArr, int i10, int i11) {
        t1(wl.a.a(bArr, i10));
        int i12 = i10 + 2;
        this.S1 = wl.a.a(bArr, i12);
        int i13 = i12 + 2;
        r1(wl.a.a(bArr, i13));
        int i14 = i13 + 2;
        this.T1 = wl.a.a(bArr, i14);
        return (i14 + 2) - i10;
    }

    /* access modifiers changed from: protected */
    public int n1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    public String toString() {
        return new String("NetServerEnum2Response[" + super.toString() + ",status=" + i1() + ",converter=" + this.S1 + ",entriesReturned=" + g1() + ",totalAvailableEntries=" + this.T1 + ",lastName=" + this.U1 + "]");
    }

    /* access modifiers changed from: protected */
    public int v1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int w1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int x1(byte[] bArr, int i10) {
        return 0;
    }

    public final String y1() {
        return this.U1;
    }
}

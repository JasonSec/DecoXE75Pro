package jcifs.dcerpc;

import java.io.IOException;
import java.net.MalformedURLException;
import jcifs.CIFSException;
import jcifs.smb.i0;
import jcifs.smb.k0;
import jcifs.util.c;
import tl.d;

public class g extends e {

    /* renamed from: j  reason: collision with root package name */
    static final int f90708j = 27198979;

    /* renamed from: h  reason: collision with root package name */
    private i0 f90709h;

    /* renamed from: i  reason: collision with root package name */
    private k0 f90710i;

    public g(String str, d dVar, boolean z10) throws DcerpcException, MalformedURLException {
        super(dVar, e.A(str));
        i0 i0Var = new i0(M(), f90708j, z10, dVar);
        this.f90709h = i0Var;
        this.f90710i = (k0) i0Var.q1().unwrap(k0.class);
    }

    private String M() {
        b j10 = j();
        String str = "smb://" + j10.h() + "/IPC$/" + j10.b().substring(6);
        String str2 = (String) j10.e("server");
        String str3 = "";
        if (str2 != null) {
            str3 = str3 + "&server=" + str2;
        }
        String str4 = (String) j10.e("address");
        if (str4 != null) {
            str3 = str3 + "&address=" + str4;
        }
        if (str3.length() <= 0) {
            return str;
        }
        return str + "?" + str3.substring(1);
    }

    public byte[] H() throws CIFSException {
        return this.f90710i.H();
    }

    /* access modifiers changed from: protected */
    public int c(byte[] bArr) throws IOException {
        if (bArr.length >= q()) {
            int l22 = this.f90710i.l2(bArr, 0, bArr.length);
            if (bArr[0] == 5 && bArr[1] == 0) {
                short h10 = c.h(bArr, 8);
                if (h10 <= q()) {
                    while (l22 < h10) {
                        int l23 = this.f90710i.l2(bArr, l22, h10 - l22);
                        if (l23 != 0) {
                            l22 += l23;
                        } else {
                            throw new IOException("Unexpected EOF");
                        }
                    }
                    return l22;
                }
                throw new IOException("Unexpected fragment length: " + h10);
            }
            throw new IOException("Unexpected DCERPC PDU header");
        }
        throw new IllegalArgumentException("buffer too small");
    }

    public void close() throws IOException {
        super.close();
        try {
            this.f90710i.close();
        } finally {
            this.f90709h.close();
        }
    }

    /* access modifiers changed from: protected */
    public void e(byte[] bArr, int i10, int i11) throws IOException {
        if (!this.f90710i.Q1()) {
            this.f90710i.H3(bArr, i10, i11);
            return;
        }
        throw new IOException("DCERPC pipe is no longer open");
    }

    /* access modifiers changed from: protected */
    public int g(byte[] bArr, int i10, int i11, byte[] bArr2) throws IOException {
        if (!this.f90710i.Q1()) {
            int N1 = this.f90710i.N1(bArr, i10, i11, bArr2, q());
            short h10 = c.h(bArr2, 8);
            if (h10 <= q()) {
                while (N1 < h10) {
                    int l22 = this.f90710i.l2(bArr, N1, i11 - N1);
                    if (l22 != 0) {
                        N1 += l22;
                    } else {
                        throw new IOException("Unexpected EOF");
                    }
                }
                return N1;
            }
            throw new IOException("Unexpected fragment length: " + i11);
        }
        throw new IOException("DCERPC pipe is no longer open");
    }

    public String x() {
        return this.f90709h.D2().b();
    }

    public String y() {
        return this.f90709h.D2().h();
    }

    public d z() {
        return this.f90709h.getContext();
    }
}

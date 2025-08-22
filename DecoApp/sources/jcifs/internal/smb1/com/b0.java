package jcifs.internal.smb1.com;

import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import jcifs.RuntimeCIFSException;
import jcifs.internal.smb1.a;
import jcifs.internal.smb1.c;
import jcifs.smb.NtlmPasswordAuthentication;
import jcifs.smb.NtlmPasswordAuthenticator;
import jcifs.util.e;
import tl.d;
import tl.g;

public class b0 extends a {
    private boolean A1 = false;
    private String B1;
    private byte[] C1;
    private int D1;
    private d E1;
    private b F1;

    public b0(d dVar, b bVar, String str, String str2, c cVar) {
        super(dVar.b(), c.f91096o1, cVar);
        this.E1 = dVar;
        this.F1 = bVar;
        this.C0 = str;
        this.B1 = str2;
    }

    private static boolean k1(NtlmPasswordAuthenticator ntlmPasswordAuthenticator) {
        return (ntlmPasswordAuthenticator instanceof NtlmPasswordAuthentication) && !((NtlmPasswordAuthentication) ntlmPasswordAuthenticator).areHashesExternal() && ntlmPasswordAuthenticator.getPassword().isEmpty();
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        int i11;
        if (this.F1.f91130i != 0 || !(this.E1.d() instanceof NtlmPasswordAuthenticator)) {
            i11 = i10 + 1;
            bArr[i10] = 0;
        } else if (k1((NtlmPasswordAuthenticator) this.E1.d())) {
            i11 = i10 + 1;
            bArr[i10] = 0;
        } else {
            System.arraycopy(this.C1, 0, bArr, i10, this.D1);
            i11 = this.D1 + i10;
        }
        int d12 = i11 + d1(this.C0, bArr, i11);
        try {
            System.arraycopy(this.B1.getBytes("ASCII"), 0, bArr, d12, this.B1.length());
            int length = d12 + this.B1.length();
            bArr[length] = 0;
            return (length + 1) - i10;
        } catch (UnsupportedEncodingException unused) {
            return 0;
        }
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        int i11;
        if (this.F1.f91130i == 0 && (this.E1.d() instanceof NtlmPasswordAuthenticator)) {
            NtlmPasswordAuthenticator ntlmPasswordAuthenticator = (NtlmPasswordAuthenticator) this.E1.d();
            if (!k1(ntlmPasswordAuthenticator)) {
                b bVar = this.F1;
                if (bVar.f91131j) {
                    try {
                        byte[] ansiHash = ntlmPasswordAuthenticator.getAnsiHash(this.E1, bVar.f91139r);
                        this.C1 = ansiHash;
                        i11 = ansiHash.length;
                    } catch (GeneralSecurityException e10) {
                        throw new RuntimeCIFSException("Failed to encrypt password", e10);
                    }
                } else if (!this.E1.b().o()) {
                    this.C1 = new byte[((ntlmPasswordAuthenticator.getPassword().length() + 1) * 2)];
                    i11 = d1(ntlmPasswordAuthenticator.getPassword(), this.C1, 0);
                } else {
                    throw new RuntimeCIFSException("Plain text passwords are disabled");
                }
                this.D1 = i11;
                int i12 = i10 + 1;
                bArr[i10] = this.A1;
                bArr[i12] = 0;
                wl.a.f((long) this.D1, bArr, i12 + 1);
                return 4;
            }
        }
        this.D1 = 1;
        int i122 = i10 + 1;
        bArr[i10] = this.A1;
        bArr[i122] = 0;
        wl.a.f((long) this.D1, bArr, i122 + 1);
        return 4;
    }

    /* access modifiers changed from: protected */
    public int g1(g gVar, byte b10) {
        String str;
        byte b11 = b10 & 255;
        if (b11 == 0) {
            str = "TreeConnectAndX.CreateDirectory";
        } else if (b11 == 1) {
            str = "TreeConnectAndX.DeleteDirectory";
        } else if (b11 == 6) {
            str = "TreeConnectAndX.Delete";
        } else if (b11 == 7) {
            str = "TreeConnectAndX.Rename";
        } else if (b11 == 8) {
            str = "TreeConnectAndX.QueryInformation";
        } else if (b11 == 16) {
            str = "TreeConnectAndX.CheckDirectory";
        } else if (b11 == 37) {
            str = "TreeConnectAndX.Transaction";
        } else if (b11 != 45) {
            return 0;
        } else {
            str = "TreeConnectAndX.OpenAndX";
        }
        return gVar.w0(str);
    }

    public String toString() {
        return new String("SmbComTreeConnectAndX[" + super.toString() + ",disconnectTid=" + this.A1 + ",passwordLength=" + this.D1 + ",password=" + e.f(this.C1, this.D1, 0) + ",path=" + this.C0 + ",service=" + this.B1 + "]");
    }
}

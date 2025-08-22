package jcifs.smb;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import tl.d;

@Deprecated
public class NtlmPasswordAuthentication extends NtlmPasswordAuthenticator {
    private static final long serialVersionUID = -2832037191318016836L;
    private byte[] ansiHash;
    private d context;
    private boolean hashesExternal;
    private byte[] unicodeHash;

    private NtlmPasswordAuthentication() {
        this.hashesExternal = false;
    }

    public NtlmPasswordAuthentication(String str, String str2, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        super(str, str2, (String) null);
        this.hashesExternal = false;
        if (str == null || str2 == null || bArr2 == null || bArr3 == null) {
            throw new IllegalArgumentException("External credentials cannot be null");
        }
        this.ansiHash = bArr2;
        this.unicodeHash = bArr3;
        this.hashesExternal = true;
    }

    public NtlmPasswordAuthentication(d dVar) {
        this(dVar, "", "", "");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NtlmPasswordAuthentication(d dVar, String str) {
        super(str, dVar.b().l0(), dVar.b().n0() != null ? dVar.b().n0() : "GUEST", dVar.b().R() != null ? dVar.b().R() : "");
        this.hashesExternal = false;
        this.context = dVar;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NtlmPasswordAuthentication(d dVar, String str, String str2, String str3) {
        super(str == null ? dVar.b().l0() : str, str2 == null ? dVar.b().n0() != null ? dVar.b().n0() : "GUEST" : str2, str3 == null ? dVar.b().R() != null ? dVar.b().R() : "" : str3);
        this.hashesExternal = false;
        this.context = dVar;
    }

    protected static void cloneInternal(NtlmPasswordAuthentication ntlmPasswordAuthentication, NtlmPasswordAuthentication ntlmPasswordAuthentication2) {
        ntlmPasswordAuthentication.context = ntlmPasswordAuthentication2.context;
        if (ntlmPasswordAuthentication2.hashesExternal) {
            ntlmPasswordAuthentication.hashesExternal = true;
            byte[] bArr = ntlmPasswordAuthentication2.ansiHash;
            byte[] bArr2 = null;
            ntlmPasswordAuthentication.ansiHash = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
            byte[] bArr3 = ntlmPasswordAuthentication2.unicodeHash;
            if (bArr3 != null) {
                bArr2 = Arrays.copyOf(bArr3, bArr3.length);
            }
            ntlmPasswordAuthentication.unicodeHash = bArr2;
            return;
        }
        NtlmPasswordAuthenticator.cloneInternal(ntlmPasswordAuthentication, ntlmPasswordAuthentication2);
    }

    public boolean areHashesExternal() {
        return this.hashesExternal;
    }

    public NtlmPasswordAuthentication clone() {
        NtlmPasswordAuthentication ntlmPasswordAuthentication = new NtlmPasswordAuthentication();
        cloneInternal(ntlmPasswordAuthentication, this);
        return ntlmPasswordAuthentication;
    }

    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        if (!(obj instanceof NtlmPasswordAuthentication)) {
            return !areHashesExternal();
        }
        NtlmPasswordAuthentication ntlmPasswordAuthentication = (NtlmPasswordAuthentication) obj;
        if (!areHashesExternal() || !ntlmPasswordAuthentication.areHashesExternal()) {
            return true;
        }
        return Arrays.equals(this.ansiHash, ntlmPasswordAuthentication.ansiHash) && Arrays.equals(this.unicodeHash, ntlmPasswordAuthentication.unicodeHash);
    }

    public byte[] getAnsiHash(d dVar, byte[] bArr) throws GeneralSecurityException {
        return this.hashesExternal ? this.ansiHash : super.getAnsiHash(dVar, bArr);
    }

    /* access modifiers changed from: protected */
    public d getContext() {
        return this.context;
    }

    public byte[] getUnicodeHash(d dVar, byte[] bArr) throws GeneralSecurityException {
        return this.hashesExternal ? this.unicodeHash : super.getUnicodeHash(dVar, bArr);
    }

    public void getUserSessionKey(d dVar, byte[] bArr, byte[] bArr2, int i10) throws SmbException {
        if (!this.hashesExternal) {
            super.getUserSessionKey(dVar, bArr, bArr2, i10);
        }
    }

    public byte[] getUserSessionKey(d dVar, byte[] bArr) {
        if (this.hashesExternal) {
            return null;
        }
        return super.getUserSessionKey(dVar, bArr);
    }
}

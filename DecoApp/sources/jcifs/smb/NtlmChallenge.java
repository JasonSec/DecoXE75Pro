package jcifs.smb;

import java.io.Serializable;
import jcifs.netbios.m;
import jcifs.util.e;

public final class NtlmChallenge implements Serializable {
    private static final long serialVersionUID = 2484853610174848092L;
    public byte[] challenge;

    /* renamed from: dc  reason: collision with root package name */
    public m f91732dc;

    public NtlmChallenge(byte[] bArr, m mVar) {
        this.challenge = bArr;
        this.f91732dc = mVar;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("NtlmChallenge[challenge=0x");
        byte[] bArr = this.challenge;
        sb2.append(e.f(bArr, 0, bArr.length * 2));
        sb2.append(",dc=");
        sb2.append(this.f91732dc.toString());
        sb2.append("]");
        return sb2.toString();
    }
}

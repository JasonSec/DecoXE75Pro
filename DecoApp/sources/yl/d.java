package yl;

import jcifs.pac.PACDecodingException;

public class d {

    /* renamed from: b  reason: collision with root package name */
    private static final int f98543b = 32;

    /* renamed from: a  reason: collision with root package name */
    private byte[] f98544a;

    public d(byte[] bArr) throws PACDecodingException {
        this.f98544a = bArr;
        if (!a()) {
            throw new PACDecodingException("Invalid PAC credential type");
        }
    }

    public boolean a() {
        byte[] bArr = this.f98544a;
        return bArr != null && bArr.length < 32;
    }
}

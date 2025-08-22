package com.jcraft.jsch.jce;

public class HMACSHA512 extends HMAC {
    public HMACSHA512() {
        this.name = "hmac-sha2-512";
        this.bsize = 64;
        this.algorithm = "HmacSHA512";
    }

    public /* bridge */ /* synthetic */ void doFinal(byte[] bArr, int i10) {
        super.doFinal(bArr, i10);
    }

    public /* bridge */ /* synthetic */ int getBlockSize() {
        return super.getBlockSize();
    }

    public /* bridge */ /* synthetic */ String getName() {
        return super.getName();
    }

    public /* bridge */ /* synthetic */ void init(byte[] bArr) throws Exception {
        super.init(bArr);
    }

    public /* bridge */ /* synthetic */ void update(int i10) {
        super.update(i10);
    }

    public /* bridge */ /* synthetic */ void update(byte[] bArr, int i10, int i11) {
        super.update(bArr, i10, i11);
    }
}

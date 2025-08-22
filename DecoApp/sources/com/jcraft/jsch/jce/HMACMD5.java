package com.jcraft.jsch.jce;

import zl.c;

public class HMACMD5 extends HMAC {
    public HMACMD5() {
        this.name = "hmac-md5";
        this.bsize = 16;
        this.algorithm = c.f98605m;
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

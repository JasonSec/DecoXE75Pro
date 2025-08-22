package com.jcraft.jsch.jce;

import com.jcraft.jsch.HASH;
import java.security.MessageDigest;

public class SHA384 implements HASH {

    /* renamed from: md  reason: collision with root package name */
    MessageDigest f27635md;

    public byte[] digest() throws Exception {
        return this.f27635md.digest();
    }

    public int getBlockSize() {
        return 48;
    }

    public void init() throws Exception {
        try {
            this.f27635md = MessageDigest.getInstance("SHA-384");
        } catch (Exception e10) {
            System.err.println(e10);
        }
    }

    public void update(byte[] bArr, int i10, int i11) throws Exception {
        this.f27635md.update(bArr, i10, i11);
    }
}

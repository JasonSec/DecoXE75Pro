package com.jcraft.jsch.jce;

import com.jcraft.jsch.HASH;
import java.security.MessageDigest;

public class SHA1 implements HASH {

    /* renamed from: md  reason: collision with root package name */
    MessageDigest f27633md;

    public byte[] digest() throws Exception {
        return this.f27633md.digest();
    }

    public int getBlockSize() {
        return 20;
    }

    public void init() throws Exception {
        try {
            this.f27633md = MessageDigest.getInstance("SHA-1");
        } catch (Exception e10) {
            System.err.println(e10);
        }
    }

    public void update(byte[] bArr, int i10, int i11) throws Exception {
        this.f27633md.update(bArr, i10, i11);
    }
}

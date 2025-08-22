package com.jcraft.jsch.jce;

import com.jcraft.jsch.HASH;
import java.security.MessageDigest;

public class SHA512 implements HASH {

    /* renamed from: md  reason: collision with root package name */
    MessageDigest f27636md;

    public byte[] digest() throws Exception {
        return this.f27636md.digest();
    }

    public int getBlockSize() {
        return 64;
    }

    public void init() throws Exception {
        try {
            this.f27636md = MessageDigest.getInstance("SHA-512");
        } catch (Exception e10) {
            System.err.println(e10);
        }
    }

    public void update(byte[] bArr, int i10, int i11) throws Exception {
        this.f27636md.update(bArr, i10, i11);
    }
}

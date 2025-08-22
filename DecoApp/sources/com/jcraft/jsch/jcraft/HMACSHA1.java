package com.jcraft.jsch.jcraft;

import com.jcraft.jsch.MAC;
import java.security.MessageDigest;

public class HMACSHA1 extends HMAC implements MAC {
    private static final String name = "hmac-sha1";

    public HMACSHA1() {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("SHA-1");
        } catch (Exception e10) {
            System.err.println(e10);
            messageDigest = null;
        }
        setH(messageDigest);
    }

    public /* bridge */ /* synthetic */ void doFinal(byte[] bArr, int i10) {
        super.doFinal(bArr, i10);
    }

    public /* bridge */ /* synthetic */ int getBlockSize() {
        return super.getBlockSize();
    }

    public String getName() {
        return name;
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

package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsl;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbsm;
import java.io.IOException;

public abstract class zbsm<MessageType extends zbsm<MessageType, BuilderType>, BuilderType extends zbsl<MessageType, BuilderType>> implements zbvx {
    protected int zba = 0;

    /* access modifiers changed from: package-private */
    public int zbj(zbwj zbwj) {
        throw null;
    }

    public final zbth zbk() {
        try {
            int zbo = zbo();
            zbth zbth = zbth.zbb;
            byte[] bArr = new byte[zbo];
            zbtp zbC = zbtp.zbC(bArr, 0, zbo);
            zbL(zbC);
            return zbtc.zba(zbC, bArr);
        } catch (IOException e10) {
            String name = getClass().getName();
            throw new RuntimeException("Serializing " + name + " to a ByteString threw an IOException (should never happen).", e10);
        }
    }

    public final byte[] zbl() {
        try {
            int zbo = zbo();
            byte[] bArr = new byte[zbo];
            zbtp zbC = zbtp.zbC(bArr, 0, zbo);
            zbL(zbC);
            zbC.zbD();
            return bArr;
        } catch (IOException e10) {
            String name = getClass().getName();
            throw new RuntimeException("Serializing " + name + " to a byte array threw an IOException (should never happen).", e10);
        }
    }
}

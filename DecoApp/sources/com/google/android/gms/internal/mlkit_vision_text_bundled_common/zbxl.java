package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.fasterxml.jackson.core.base.GeneratorBase;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

final class zbxl {
    static /* bridge */ /* synthetic */ void zba(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) {
        if (zbe(b11) || (((b10 << BinaryMemcacheOpcodes.TOUCH) + (b11 + 112)) >> 30) != 0 || zbe(b12) || zbe(b13)) {
            throw zbuw.zbc();
        }
        byte b14 = ((b10 & 7) << 18) | ((b11 & 63) << 12) | ((b12 & 63) << 6) | (b13 & 63);
        cArr[i10] = (char) ((b14 >>> 10) + 55232);
        cArr[i10 + 1] = (char) ((b14 & 1023) + GeneratorBase.SURR2_FIRST);
    }

    static /* bridge */ /* synthetic */ void zbb(byte b10, byte b11, byte b12, char[] cArr, int i10) {
        if (!zbe(b11)) {
            if (b10 == -32) {
                if (b11 >= -96) {
                    b10 = -32;
                }
            }
            if (b10 == -19) {
                if (b11 < -96) {
                    b10 = -19;
                }
            }
            if (!zbe(b12)) {
                cArr[i10] = (char) (((b10 & BinaryMemcacheOpcodes.PREPEND) << 12) | ((b11 & 63) << 6) | (b12 & 63));
                return;
            }
        }
        throw zbuw.zbc();
    }

    static /* bridge */ /* synthetic */ void zbc(byte b10, byte b11, char[] cArr, int i10) {
        if (b10 < -62 || zbe(b11)) {
            throw zbuw.zbc();
        }
        cArr[i10] = (char) (((b10 & 31) << 6) | (b11 & 63));
    }

    static /* bridge */ /* synthetic */ boolean zbd(byte b10) {
        return b10 >= 0;
    }

    private static boolean zbe(byte b10) {
        return b10 > -65;
    }
}

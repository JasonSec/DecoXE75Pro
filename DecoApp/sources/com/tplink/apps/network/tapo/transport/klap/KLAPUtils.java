package com.tplink.apps.network.tapo.transport.klap;

import com.tplink.apps.network.tapo.exception.IoTException;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.text.d;

public class KLAPUtils {
    public static final Charset DEFAULT_CHARSET = d.f92868b;
    public static final String DEFAULT_CHARSET_NAME = "UTF-8";
    private static final char[] DIGITS_LOWER = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final char[] DIGITS_UPPER = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static int bytesToInt(byte[] bArr) {
        return ((bArr[0] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[3] & 255) | ((bArr[2] & 255) << 8) | ((bArr[1] & 255) << 16);
    }

    public static int bytesToInt(byte[] bArr, int i10) {
        return ((bArr[i10] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[i10 + 3] & 255) | ((bArr[i10 + 2] & 255) << 8) | ((bArr[i10 + 1] & 255) << 16);
    }

    public static byte[] decodeHex(String str) throws IoTException {
        return decodeHex(str.toCharArray());
    }

    public static byte[] decodeHex(char[] cArr) throws IoTException {
        int length = cArr.length;
        if ((length & 1) == 0) {
            byte[] bArr = new byte[(length >> 1)];
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                int i12 = i10 + 1;
                i10 = i12 + 1;
                bArr[i11] = (byte) (((toDigit(cArr[i10], i10) << 4) | toDigit(cArr[i12], i12)) & 255);
                i11++;
            }
            return bArr;
        }
        throw new IoTException(-1, "Odd number of characters.");
    }

    protected static char[] encodeHex(ByteBuffer byteBuffer, char[] cArr) {
        return encodeHex(byteBuffer.array(), cArr);
    }

    public static char[] encodeHex(byte[] bArr) {
        return encodeHex(bArr, true);
    }

    public static char[] encodeHex(byte[] bArr, boolean z10) {
        return encodeHex(bArr, z10 ? DIGITS_LOWER : DIGITS_UPPER);
    }

    protected static char[] encodeHex(byte[] bArr, char[] cArr) {
        char[] cArr2 = new char[(r0 << 1)];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            cArr2[i10] = cArr[(b10 & 240) >>> 4];
            i10 = i11 + 1;
            cArr2[i11] = cArr[b10 & BinaryMemcacheOpcodes.PREPEND];
        }
        return cArr2;
    }

    public static String encodeHexString(byte[] bArr) {
        return new String(encodeHex(bArr));
    }

    protected static int toDigit(char c10, int i10) throws IoTException {
        int digit = Character.digit(c10, 16);
        if (digit != -1) {
            return digit;
        }
        throw new IoTException(-1, "Illegal hexadecimal character " + c10 + " at index " + i10);
    }
}

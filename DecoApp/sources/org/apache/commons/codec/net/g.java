package org.apache.commons.codec.net;

import org.apache.commons.codec.DecoderException;

class g {

    /* renamed from: a  reason: collision with root package name */
    private static final int f94736a = 16;

    g() {
    }

    static int a(byte b10) throws DecoderException {
        int digit = Character.digit((char) b10, 16);
        if (digit != -1) {
            return digit;
        }
        throw new DecoderException("Invalid URL encoding: not a valid digit (radix 16): " + b10);
    }

    static char b(int i10) {
        return Character.toUpperCase(Character.forDigit(i10 & 15, 16));
    }
}

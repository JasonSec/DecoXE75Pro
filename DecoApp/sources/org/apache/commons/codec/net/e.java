package org.apache.commons.codec.net;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.binary.p;

abstract class e {

    /* renamed from: a  reason: collision with root package name */
    protected static final char f94729a = '?';

    /* renamed from: b  reason: collision with root package name */
    protected static final String f94730b = "?=";

    /* renamed from: c  reason: collision with root package name */
    protected static final String f94731c = "=?";

    e() {
    }

    /* access modifiers changed from: protected */
    public String f(String str) throws DecoderException, UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        if (!str.startsWith(f94731c) || !str.endsWith(f94730b)) {
            throw new DecoderException("RFC 1522 violation: malformed encoded content");
        }
        int length = str.length() - 2;
        int indexOf = str.indexOf(63, 2);
        if (indexOf != length) {
            String substring = str.substring(2, indexOf);
            if (!substring.equals("")) {
                int i10 = indexOf + 1;
                int indexOf2 = str.indexOf(63, i10);
                if (indexOf2 != length) {
                    String substring2 = str.substring(i10, indexOf2);
                    if (k().equalsIgnoreCase(substring2)) {
                        int i11 = indexOf2 + 1;
                        return new String(g(p.g(str.substring(i11, str.indexOf(63, i11)))), substring);
                    }
                    throw new DecoderException("This codec cannot decode " + substring2 + " encoded content");
                }
                throw new DecoderException("RFC 1522 violation: encoding token not found");
            }
            throw new DecoderException("RFC 1522 violation: charset not specified");
        }
        throw new DecoderException("RFC 1522 violation: charset token not found");
    }

    /* access modifiers changed from: protected */
    public abstract byte[] g(byte[] bArr) throws DecoderException;

    /* access modifiers changed from: protected */
    public abstract byte[] h(byte[] bArr) throws EncoderException;

    /* access modifiers changed from: protected */
    public String i(String str, String str2) throws EncoderException, UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        return j(str, Charset.forName(str2));
    }

    /* access modifiers changed from: protected */
    public String j(String str, Charset charset) throws EncoderException {
        if (str == null) {
            return null;
        }
        return f94731c + charset + f94729a + k() + f94729a + p.p(h(str.getBytes(charset))) + f94730b;
    }

    /* access modifiers changed from: protected */
    public abstract String k();
}

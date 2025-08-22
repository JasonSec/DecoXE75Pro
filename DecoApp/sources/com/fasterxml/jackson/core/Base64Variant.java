package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import java.io.Serializable;
import java.util.Arrays;
import kl.a;

public final class Base64Variant implements Serializable {
    public static final int BASE64_VALUE_INVALID = -1;
    public static final int BASE64_VALUE_PADDING = -2;
    private static final int INT_SPACE = 32;
    static final char PADDING_CHAR_NONE = '\u0000';
    private static final long serialVersionUID = 1;
    private final transient int[] _asciiToBase64;
    private final transient byte[] _base64ToAsciiB;
    private final transient char[] _base64ToAsciiC;
    protected final transient int _maxLineLength;
    protected final String _name;
    protected final transient char _paddingChar;
    protected final transient boolean _usesPadding;

    public Base64Variant(Base64Variant base64Variant, String str, int i10) {
        this(base64Variant, str, base64Variant._usesPadding, base64Variant._paddingChar, i10);
    }

    public Base64Variant(Base64Variant base64Variant, String str, boolean z10, char c10, int i10) {
        int[] iArr = new int[128];
        this._asciiToBase64 = iArr;
        char[] cArr = new char[64];
        this._base64ToAsciiC = cArr;
        byte[] bArr = new byte[64];
        this._base64ToAsciiB = bArr;
        this._name = str;
        byte[] bArr2 = base64Variant._base64ToAsciiB;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        char[] cArr2 = base64Variant._base64ToAsciiC;
        System.arraycopy(cArr2, 0, cArr, 0, cArr2.length);
        int[] iArr2 = base64Variant._asciiToBase64;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this._usesPadding = z10;
        this._paddingChar = c10;
        this._maxLineLength = i10;
    }

    public Base64Variant(String str, String str2, boolean z10, char c10, int i10) {
        int[] iArr = new int[128];
        this._asciiToBase64 = iArr;
        char[] cArr = new char[64];
        this._base64ToAsciiC = cArr;
        this._base64ToAsciiB = new byte[64];
        this._name = str;
        this._usesPadding = z10;
        this._paddingChar = c10;
        this._maxLineLength = i10;
        int length = str2.length();
        if (length == 64) {
            str2.getChars(0, length, cArr, 0);
            Arrays.fill(iArr, -1);
            for (int i11 = 0; i11 < length; i11++) {
                char c11 = this._base64ToAsciiC[i11];
                this._base64ToAsciiB[i11] = (byte) c11;
                this._asciiToBase64[c11] = i11;
            }
            if (z10) {
                this._asciiToBase64[c10] = -2;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Base64Alphabet length must be exactly 64 (was " + length + ")");
    }

    /* access modifiers changed from: protected */
    public void _reportBase64EOF() throws IllegalArgumentException {
        throw new IllegalArgumentException("Unexpected end-of-String in base64 content");
    }

    /* access modifiers changed from: protected */
    public void _reportInvalidBase64(char c10, int i10, String str) throws IllegalArgumentException {
        String str2;
        StringBuilder sb2;
        String str3;
        if (c10 <= ' ') {
            str2 = "Illegal white space character (code 0x" + Integer.toHexString(c10) + ") as character #" + (i10 + 1) + " of 4-char base64 unit: can only used between units";
        } else if (usesPaddingChar(c10)) {
            str2 = "Unexpected padding character ('" + getPaddingChar() + "') as character #" + (i10 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else {
            if (!Character.isDefined(c10) || Character.isISOControl(c10)) {
                sb2 = new StringBuilder();
                str3 = "Illegal character (code 0x";
            } else {
                sb2 = new StringBuilder();
                sb2.append("Illegal character '");
                sb2.append(c10);
                str3 = "' (code 0x";
            }
            sb2.append(str3);
            sb2.append(Integer.toHexString(c10));
            sb2.append(") in base64 content");
            str2 = sb2.toString();
        }
        if (str != null) {
            str2 = str2 + a.f87086c + str;
        }
        throw new IllegalArgumentException(str2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0022, code lost:
        _reportBase64EOF();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0025, code lost:
        r2 = r3 + 1;
        r3 = r11.charAt(r3);
        r6 = decodeBase64Char(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002f, code lost:
        if (r6 >= 0) goto L_0x0035;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0031, code lost:
        _reportInvalidBase64(r3, 1, (java.lang.String) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0035, code lost:
        r3 = (r4 << 6) | r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0038, code lost:
        if (r2 < r0) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003e, code lost:
        if (usesPadding() != false) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0040, code lost:
        r12.append(r3 >> 4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0047, code lost:
        _reportBase64EOF();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004a, code lost:
        r4 = r2 + 1;
        r2 = r11.charAt(r2);
        r6 = decodeBase64Char(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0057, code lost:
        if (r6 >= 0) goto L_0x0093;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0059, code lost:
        if (r6 == -2) goto L_0x005e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005b, code lost:
        _reportInvalidBase64(r2, 2, (java.lang.String) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x005e, code lost:
        if (r4 < r0) goto L_0x0063;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0060, code lost:
        _reportBase64EOF();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0063, code lost:
        r2 = r4 + 1;
        r4 = r11.charAt(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x006d, code lost:
        if (usesPaddingChar(r4) != false) goto L_0x008c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x006f, code lost:
        _reportInvalidBase64(r4, 3, "expected padding character '" + getPaddingChar() + "'");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x008c, code lost:
        r12.append(r3 >> 4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0093, code lost:
        r2 = (r3 << 6) | r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0096, code lost:
        if (r4 < r0) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x009c, code lost:
        if (usesPadding() != false) goto L_0x00a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x009e, code lost:
        r12.appendTwoBytes(r2 >> 2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00a4, code lost:
        _reportBase64EOF();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00a7, code lost:
        r3 = r4 + 1;
        r4 = r11.charAt(r4);
        r6 = decodeBase64Char(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00b1, code lost:
        if (r6 >= 0) goto L_0x00be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00b3, code lost:
        if (r6 == -2) goto L_0x00b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00b5, code lost:
        _reportInvalidBase64(r4, 3, (java.lang.String) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00b8, code lost:
        r12.appendTwoBytes(r2 >> 2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00be, code lost:
        r12.appendThreeBytes((r2 << 6) | r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00c4, code lost:
        r2 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0016, code lost:
        r4 = decodeBase64Char(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001b, code lost:
        if (r4 >= 0) goto L_0x0020;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001d, code lost:
        _reportInvalidBase64(r2, 0, (java.lang.String) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0020, code lost:
        if (r3 < r0) goto L_0x0025;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void decode(java.lang.String r11, com.fasterxml.jackson.core.util.ByteArrayBuilder r12) throws java.lang.IllegalArgumentException {
        /*
            r10 = this;
            int r0 = r11.length()
            r1 = 0
            r2 = r1
        L_0x0006:
            if (r2 >= r0) goto L_0x00ca
        L_0x0008:
            int r3 = r2 + 1
            char r2 = r11.charAt(r2)
            if (r3 < r0) goto L_0x0012
            goto L_0x00ca
        L_0x0012:
            r4 = 32
            if (r2 <= r4) goto L_0x00c7
            int r4 = r10.decodeBase64Char((char) r2)
            r5 = 0
            if (r4 >= 0) goto L_0x0020
            r10._reportInvalidBase64(r2, r1, r5)
        L_0x0020:
            if (r3 < r0) goto L_0x0025
            r10._reportBase64EOF()
        L_0x0025:
            int r2 = r3 + 1
            char r3 = r11.charAt(r3)
            int r6 = r10.decodeBase64Char((char) r3)
            if (r6 >= 0) goto L_0x0035
            r7 = 1
            r10._reportInvalidBase64(r3, r7, r5)
        L_0x0035:
            int r3 = r4 << 6
            r3 = r3 | r6
            if (r2 < r0) goto L_0x004a
            boolean r4 = r10.usesPadding()
            if (r4 != 0) goto L_0x0047
            int r11 = r3 >> 4
            r12.append(r11)
            goto L_0x00ca
        L_0x0047:
            r10._reportBase64EOF()
        L_0x004a:
            int r4 = r2 + 1
            char r2 = r11.charAt(r2)
            int r6 = r10.decodeBase64Char((char) r2)
            r7 = 3
            r8 = -2
            r9 = 2
            if (r6 >= 0) goto L_0x0093
            if (r6 == r8) goto L_0x005e
            r10._reportInvalidBase64(r2, r9, r5)
        L_0x005e:
            if (r4 < r0) goto L_0x0063
            r10._reportBase64EOF()
        L_0x0063:
            int r2 = r4 + 1
            char r4 = r11.charAt(r4)
            boolean r5 = r10.usesPaddingChar((char) r4)
            if (r5 != 0) goto L_0x008c
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "expected padding character '"
            r5.append(r6)
            char r6 = r10.getPaddingChar()
            r5.append(r6)
            java.lang.String r6 = "'"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r10._reportInvalidBase64(r4, r7, r5)
        L_0x008c:
            int r3 = r3 >> 4
            r12.append(r3)
            goto L_0x0006
        L_0x0093:
            int r2 = r3 << 6
            r2 = r2 | r6
            if (r4 < r0) goto L_0x00a7
            boolean r3 = r10.usesPadding()
            if (r3 != 0) goto L_0x00a4
            int r11 = r2 >> 2
            r12.appendTwoBytes(r11)
            goto L_0x00ca
        L_0x00a4:
            r10._reportBase64EOF()
        L_0x00a7:
            int r3 = r4 + 1
            char r4 = r11.charAt(r4)
            int r6 = r10.decodeBase64Char((char) r4)
            if (r6 >= 0) goto L_0x00be
            if (r6 == r8) goto L_0x00b8
            r10._reportInvalidBase64(r4, r7, r5)
        L_0x00b8:
            int r2 = r2 >> 2
            r12.appendTwoBytes(r2)
            goto L_0x00c4
        L_0x00be:
            int r2 = r2 << 6
            r2 = r2 | r6
            r12.appendThreeBytes(r2)
        L_0x00c4:
            r2 = r3
            goto L_0x0006
        L_0x00c7:
            r2 = r3
            goto L_0x0008
        L_0x00ca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.Base64Variant.decode(java.lang.String, com.fasterxml.jackson.core.util.ByteArrayBuilder):void");
    }

    public byte[] decode(String str) throws IllegalArgumentException {
        ByteArrayBuilder byteArrayBuilder = new ByteArrayBuilder();
        decode(str, byteArrayBuilder);
        return byteArrayBuilder.toByteArray();
    }

    public int decodeBase64Byte(byte b10) {
        if (b10 <= Byte.MAX_VALUE) {
            return this._asciiToBase64[b10];
        }
        return -1;
    }

    public int decodeBase64Char(char c10) {
        if (c10 <= 127) {
            return this._asciiToBase64[c10];
        }
        return -1;
    }

    public int decodeBase64Char(int i10) {
        if (i10 <= 127) {
            return this._asciiToBase64[i10];
        }
        return -1;
    }

    public String encode(byte[] bArr) {
        return encode(bArr, false);
    }

    public String encode(byte[] bArr, boolean z10) {
        int length = bArr.length;
        StringBuilder sb2 = new StringBuilder((length >> 2) + length + (length >> 3));
        if (z10) {
            sb2.append('\"');
        }
        int maxLineLength = getMaxLineLength() >> 2;
        int i10 = length - 3;
        int i11 = 0;
        while (i11 <= i10) {
            int i12 = i11 + 1;
            int i13 = i12 + 1;
            int i14 = i13 + 1;
            encodeBase64Chunk(sb2, (((bArr[i11] << 8) | (bArr[i12] & 255)) << 8) | (bArr[i13] & 255));
            maxLineLength--;
            if (maxLineLength <= 0) {
                sb2.append('\\');
                sb2.append('n');
                maxLineLength = getMaxLineLength() >> 2;
            }
            i11 = i14;
        }
        int i15 = length - i11;
        if (i15 > 0) {
            int i16 = i11 + 1;
            int i17 = bArr[i11] << 16;
            if (i15 == 2) {
                i17 |= (bArr[i16] & 255) << 8;
            }
            encodeBase64Partial(sb2, i17, i15);
        }
        if (z10) {
            sb2.append('\"');
        }
        return sb2.toString();
    }

    public byte encodeBase64BitsAsByte(int i10) {
        return this._base64ToAsciiB[i10];
    }

    public char encodeBase64BitsAsChar(int i10) {
        return this._base64ToAsciiC[i10];
    }

    public int encodeBase64Chunk(int i10, byte[] bArr, int i11) {
        int i12 = i11 + 1;
        byte[] bArr2 = this._base64ToAsciiB;
        bArr[i11] = bArr2[(i10 >> 18) & 63];
        int i13 = i12 + 1;
        bArr[i12] = bArr2[(i10 >> 12) & 63];
        int i14 = i13 + 1;
        bArr[i13] = bArr2[(i10 >> 6) & 63];
        int i15 = i14 + 1;
        bArr[i14] = bArr2[i10 & 63];
        return i15;
    }

    public int encodeBase64Chunk(int i10, char[] cArr, int i11) {
        int i12 = i11 + 1;
        char[] cArr2 = this._base64ToAsciiC;
        cArr[i11] = cArr2[(i10 >> 18) & 63];
        int i13 = i12 + 1;
        cArr[i12] = cArr2[(i10 >> 12) & 63];
        int i14 = i13 + 1;
        cArr[i13] = cArr2[(i10 >> 6) & 63];
        int i15 = i14 + 1;
        cArr[i14] = cArr2[i10 & 63];
        return i15;
    }

    public void encodeBase64Chunk(StringBuilder sb2, int i10) {
        sb2.append(this._base64ToAsciiC[(i10 >> 18) & 63]);
        sb2.append(this._base64ToAsciiC[(i10 >> 12) & 63]);
        sb2.append(this._base64ToAsciiC[(i10 >> 6) & 63]);
        sb2.append(this._base64ToAsciiC[i10 & 63]);
    }

    public int encodeBase64Partial(int i10, int i11, byte[] bArr, int i12) {
        int i13 = i12 + 1;
        byte[] bArr2 = this._base64ToAsciiB;
        bArr[i12] = bArr2[(i10 >> 18) & 63];
        int i14 = i13 + 1;
        bArr[i13] = bArr2[(i10 >> 12) & 63];
        if (this._usesPadding) {
            byte b10 = (byte) this._paddingChar;
            int i15 = i14 + 1;
            bArr[i14] = i11 == 2 ? bArr2[(i10 >> 6) & 63] : b10;
            int i16 = i15 + 1;
            bArr[i15] = b10;
            return i16;
        } else if (i11 != 2) {
            return i14;
        } else {
            bArr[i14] = bArr2[(i10 >> 6) & 63];
            return i14 + 1;
        }
    }

    public int encodeBase64Partial(int i10, int i11, char[] cArr, int i12) {
        int i13 = i12 + 1;
        char[] cArr2 = this._base64ToAsciiC;
        cArr[i12] = cArr2[(i10 >> 18) & 63];
        int i14 = i13 + 1;
        cArr[i13] = cArr2[(i10 >> 12) & 63];
        if (this._usesPadding) {
            int i15 = i14 + 1;
            cArr[i14] = i11 == 2 ? cArr2[(i10 >> 6) & 63] : this._paddingChar;
            int i16 = i15 + 1;
            cArr[i15] = this._paddingChar;
            return i16;
        } else if (i11 != 2) {
            return i14;
        } else {
            cArr[i14] = cArr2[(i10 >> 6) & 63];
            return i14 + 1;
        }
    }

    public void encodeBase64Partial(StringBuilder sb2, int i10, int i11) {
        char c10;
        sb2.append(this._base64ToAsciiC[(i10 >> 18) & 63]);
        sb2.append(this._base64ToAsciiC[(i10 >> 12) & 63]);
        if (this._usesPadding) {
            sb2.append(i11 == 2 ? this._base64ToAsciiC[(i10 >> 6) & 63] : this._paddingChar);
            c10 = this._paddingChar;
        } else if (i11 == 2) {
            c10 = this._base64ToAsciiC[(i10 >> 6) & 63];
        } else {
            return;
        }
        sb2.append(c10);
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public int getMaxLineLength() {
        return this._maxLineLength;
    }

    public String getName() {
        return this._name;
    }

    public byte getPaddingByte() {
        return (byte) this._paddingChar;
    }

    public char getPaddingChar() {
        return this._paddingChar;
    }

    public int hashCode() {
        return this._name.hashCode();
    }

    /* access modifiers changed from: protected */
    public Object readResolve() {
        return Base64Variants.valueOf(this._name);
    }

    public String toString() {
        return this._name;
    }

    public boolean usesPadding() {
        return this._usesPadding;
    }

    public boolean usesPaddingChar(char c10) {
        return c10 == this._paddingChar;
    }

    public boolean usesPaddingChar(int i10) {
        return i10 == this._paddingChar;
    }
}

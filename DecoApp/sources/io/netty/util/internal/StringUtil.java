package io.netty.util.internal;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;

public final class StringUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String[] BYTE2HEX_NOPAD = new String[256];
    private static final String[] BYTE2HEX_PAD = new String[256];
    public static final char CARRIAGE_RETURN = '\r';
    public static final char COMMA = ',';
    private static final int CSV_NUMBER_ESCAPE_CHARACTERS = 7;
    public static final char DOUBLE_QUOTE = '\"';
    public static final String EMPTY_STRING = "";
    private static final byte[] HEX2B;
    public static final char LINE_FEED = '\n';
    public static final String NEWLINE = SystemPropertyUtil.get("line.separator", "\n");
    private static final char PACKAGE_SEPARATOR_CHAR = '.';
    public static final char SPACE = ' ';
    public static final char TAB = '\t';

    static {
        String str;
        int i10 = 0;
        while (true) {
            String[] strArr = BYTE2HEX_PAD;
            if (i10 < strArr.length) {
                String hexString = Integer.toHexString(i10);
                if (i10 > 15) {
                    str = hexString;
                } else {
                    str = '0' + hexString;
                }
                strArr[i10] = str;
                BYTE2HEX_NOPAD[i10] = hexString;
                i10++;
            } else {
                byte[] bArr = new byte[65536];
                HEX2B = bArr;
                Arrays.fill(bArr, (byte) -1);
                bArr[48] = 0;
                bArr[49] = 1;
                bArr[50] = 2;
                bArr[51] = 3;
                bArr[52] = 4;
                bArr[53] = 5;
                bArr[54] = 6;
                bArr[55] = 7;
                bArr[56] = 8;
                bArr[57] = 9;
                bArr[65] = 10;
                bArr[66] = 11;
                bArr[67] = 12;
                bArr[68] = 13;
                bArr[69] = BinaryMemcacheOpcodes.APPEND;
                bArr[70] = BinaryMemcacheOpcodes.PREPEND;
                bArr[97] = 10;
                bArr[98] = 11;
                bArr[99] = 12;
                bArr[100] = 13;
                bArr[101] = BinaryMemcacheOpcodes.APPEND;
                bArr[102] = BinaryMemcacheOpcodes.PREPEND;
                return;
            }
        }
    }

    private StringUtil() {
    }

    public static <T extends Appendable> T byteToHexString(T t10, int i10) {
        try {
            t10.append(byteToHexString(i10));
        } catch (IOException e10) {
            PlatformDependent.throwException(e10);
        }
        return t10;
    }

    public static String byteToHexString(int i10) {
        return BYTE2HEX_NOPAD[i10 & 255];
    }

    public static <T extends Appendable> T byteToHexStringPadded(T t10, int i10) {
        try {
            t10.append(byteToHexStringPadded(i10));
        } catch (IOException e10) {
            PlatformDependent.throwException(e10);
        }
        return t10;
    }

    public static String byteToHexStringPadded(int i10) {
        return BYTE2HEX_PAD[i10 & 255];
    }

    public static boolean commonSuffixOfLength(String str, String str2, int i10) {
        return str != null && str2 != null && i10 >= 0 && str.regionMatches(str.length() - i10, str2, str2.length() - i10, i10);
    }

    public static byte decodeHexByte(CharSequence charSequence, int i10) {
        int decodeHexNibble = decodeHexNibble(charSequence.charAt(i10));
        int decodeHexNibble2 = decodeHexNibble(charSequence.charAt(i10 + 1));
        if (decodeHexNibble != -1 && decodeHexNibble2 != -1) {
            return (byte) ((decodeHexNibble << 4) + decodeHexNibble2);
        }
        throw new IllegalArgumentException(String.format("invalid hex byte '%s' at index %d of '%s'", new Object[]{charSequence.subSequence(i10, i10 + 2), Integer.valueOf(i10), charSequence}));
    }

    public static byte[] decodeHexDump(CharSequence charSequence) {
        return decodeHexDump(charSequence, 0, charSequence.length());
    }

    public static byte[] decodeHexDump(CharSequence charSequence, int i10, int i11) {
        if (i11 < 0 || (i11 & 1) != 0) {
            throw new IllegalArgumentException("length: " + i11);
        } else if (i11 == 0) {
            return EmptyArrays.EMPTY_BYTES;
        } else {
            byte[] bArr = new byte[(i11 >>> 1)];
            for (int i12 = 0; i12 < i11; i12 += 2) {
                bArr[i12 >>> 1] = decodeHexByte(charSequence, i10 + i12);
            }
            return bArr;
        }
    }

    public static int decodeHexNibble(byte b10) {
        return HEX2B[b10];
    }

    public static int decodeHexNibble(char c10) {
        return HEX2B[c10];
    }

    public static boolean endsWith(CharSequence charSequence, char c10) {
        int length = charSequence.length();
        return length > 0 && charSequence.charAt(length - 1) == c10;
    }

    public static CharSequence escapeCsv(CharSequence charSequence) {
        return escapeCsv(charSequence, false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00b8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.CharSequence escapeCsv(java.lang.CharSequence r7, boolean r8) {
        /*
            java.lang.String r0 = "value"
            java.lang.Object r0 = io.netty.util.internal.ObjectUtil.checkNotNull(r7, r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            r1 = 0
            r2 = 1
            if (r8 == 0) goto L_0x0019
            int r8 = indexOfFirstNonOwsChar(r7, r0)
            int r0 = indexOfLastNonOwsChar(r7, r8, r0)
            goto L_0x001b
        L_0x0019:
            int r0 = r0 - r2
            r8 = r1
        L_0x001b:
            if (r8 <= r0) goto L_0x0020
            java.lang.String r7 = ""
            return r7
        L_0x0020:
            char r3 = r7.charAt(r8)
            boolean r3 = isDoubleQuote(r3)
            r4 = -1
            if (r3 == 0) goto L_0x0043
            char r3 = r7.charAt(r0)
            boolean r3 = isDoubleQuote(r3)
            if (r3 == 0) goto L_0x0038
            if (r0 <= r8) goto L_0x0038
            r1 = r2
        L_0x0038:
            if (r1 == 0) goto L_0x003f
            int r8 = r8 + 1
            int r0 = r0 + -1
            goto L_0x0043
        L_0x003f:
            r3 = r1
            r1 = r0
            r0 = r8
            goto L_0x0047
        L_0x0043:
            r3 = r1
            r1 = r0
            r0 = r8
            r8 = r4
        L_0x0047:
            if (r8 >= 0) goto L_0x00a4
            r4 = r0
            if (r3 == 0) goto L_0x006a
        L_0x004c:
            if (r4 > r1) goto L_0x0096
            char r5 = r7.charAt(r4)
            boolean r5 = isDoubleQuote(r5)
            if (r5 == 0) goto L_0x0068
            if (r4 == r1) goto L_0x0095
            int r5 = r4 + 1
            char r6 = r7.charAt(r5)
            boolean r6 = isDoubleQuote(r6)
            if (r6 != 0) goto L_0x0067
            goto L_0x0095
        L_0x0067:
            r4 = r5
        L_0x0068:
            int r4 = r4 + r2
            goto L_0x004c
        L_0x006a:
            if (r4 > r1) goto L_0x0096
            char r5 = r7.charAt(r4)
            r6 = 10
            if (r5 == r6) goto L_0x0095
            r6 = 13
            if (r5 == r6) goto L_0x0095
            r6 = 44
            if (r5 != r6) goto L_0x007d
            goto L_0x0095
        L_0x007d:
            boolean r5 = isDoubleQuote(r5)
            if (r5 == 0) goto L_0x0093
            if (r4 == r1) goto L_0x0095
            int r5 = r4 + 1
            char r6 = r7.charAt(r5)
            boolean r6 = isDoubleQuote(r6)
            if (r6 != 0) goto L_0x0092
            goto L_0x0095
        L_0x0092:
            r4 = r5
        L_0x0093:
            int r4 = r4 + r2
            goto L_0x006a
        L_0x0095:
            r8 = r4
        L_0x0096:
            if (r8 >= 0) goto L_0x00a4
            if (r3 == 0) goto L_0x009e
            int r0 = r0 - r2
            int r1 = r1 + 2
            goto L_0x009f
        L_0x009e:
            int r1 = r1 + r2
        L_0x009f:
            java.lang.CharSequence r7 = r7.subSequence(r0, r1)
            return r7
        L_0x00a4:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r4 = r1 - r0
            int r4 = r4 + r2
            int r4 = r4 + 7
            r3.<init>(r4)
            r4 = 34
            r3.append(r4)
            r3.append(r7, r0, r8)
        L_0x00b6:
            if (r8 > r1) goto L_0x00d9
            char r0 = r7.charAt(r8)
            boolean r5 = isDoubleQuote(r0)
            if (r5 == 0) goto L_0x00d4
            r3.append(r4)
            if (r8 >= r1) goto L_0x00d4
            int r5 = r8 + 1
            char r6 = r7.charAt(r5)
            boolean r6 = isDoubleQuote(r6)
            if (r6 == 0) goto L_0x00d4
            r8 = r5
        L_0x00d4:
            r3.append(r0)
            int r8 = r8 + r2
            goto L_0x00b6
        L_0x00d9:
            r3.append(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.StringUtil.escapeCsv(java.lang.CharSequence, boolean):java.lang.CharSequence");
    }

    private static int indexOfFirstNonOwsChar(CharSequence charSequence, int i10) {
        int i11 = 0;
        while (i11 < i10 && isOws(charSequence.charAt(i11))) {
            i11++;
        }
        return i11;
    }

    private static int indexOfLastNonOwsChar(CharSequence charSequence, int i10, int i11) {
        int i12 = i11 - 1;
        while (i12 > i10 && isOws(charSequence.charAt(i12))) {
            i12--;
        }
        return i12;
    }

    public static int indexOfNonWhiteSpace(CharSequence charSequence, int i10) {
        while (i10 < charSequence.length()) {
            if (!Character.isWhitespace(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static int indexOfWhiteSpace(CharSequence charSequence, int i10) {
        while (i10 < charSequence.length()) {
            if (Character.isWhitespace(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    private static boolean isDoubleQuote(char c10) {
        return c10 == '\"';
    }

    public static boolean isNullOrEmpty(String str) {
        return str == null || str.isEmpty();
    }

    private static boolean isOws(char c10) {
        return c10 == ' ' || c10 == 9;
    }

    public static boolean isSurrogate(char c10) {
        return c10 >= 55296 && c10 <= 57343;
    }

    public static CharSequence join(CharSequence charSequence, Iterable<? extends CharSequence> iterable) {
        ObjectUtil.checkNotNull(charSequence, "separator");
        ObjectUtil.checkNotNull(iterable, "elements");
        Iterator<? extends CharSequence> it2 = iterable.iterator();
        if (!it2.hasNext()) {
            return "";
        }
        CharSequence charSequence2 = (CharSequence) it2.next();
        if (!it2.hasNext()) {
            return charSequence2;
        }
        StringBuilder sb2 = new StringBuilder(charSequence2);
        do {
            sb2.append(charSequence);
            sb2.append((CharSequence) it2.next());
        } while (it2.hasNext());
        return sb2;
    }

    public static int length(String str) {
        if (str == null) {
            return 0;
        }
        return str.length();
    }

    private static IllegalArgumentException newInvalidEscapedCsvFieldException(CharSequence charSequence, int i10) {
        return new IllegalArgumentException("invalid escaped CSV field: " + charSequence + " index: " + i10);
    }

    public static String simpleClassName(Class<?> cls) {
        String name = ((Class) ObjectUtil.checkNotNull(cls, "clazz")).getName();
        int lastIndexOf = name.lastIndexOf(46);
        return lastIndexOf > -1 ? name.substring(lastIndexOf + 1) : name;
    }

    public static String simpleClassName(Object obj) {
        return obj == null ? "null_object" : simpleClassName(obj.getClass());
    }

    public static String substringAfter(String str, char c10) {
        int indexOf = str.indexOf(c10);
        if (indexOf >= 0) {
            return str.substring(indexOf + 1);
        }
        return null;
    }

    public static String substringBefore(String str, char c10) {
        int indexOf = str.indexOf(c10);
        if (indexOf >= 0) {
            return str.substring(0, indexOf);
        }
        return null;
    }

    public static <T extends Appendable> T toHexString(T t10, byte[] bArr) {
        return toHexString(t10, bArr, 0, bArr.length);
    }

    public static <T extends Appendable> T toHexString(T t10, byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return t10;
        }
        int i12 = i11 + i10;
        int i13 = i12 - 1;
        while (i10 < i13 && bArr[i10] == 0) {
            i10++;
        }
        int i14 = i10 + 1;
        byteToHexString(t10, bArr[i10]);
        toHexStringPadded(t10, bArr, i14, i12 - i14);
        return t10;
    }

    public static String toHexString(byte[] bArr) {
        return toHexString(bArr, 0, bArr.length);
    }

    public static String toHexString(byte[] bArr, int i10, int i11) {
        return ((StringBuilder) toHexString(new StringBuilder(i11 << 1), bArr, i10, i11)).toString();
    }

    public static <T extends Appendable> T toHexStringPadded(T t10, byte[] bArr) {
        return toHexStringPadded(t10, bArr, 0, bArr.length);
    }

    public static <T extends Appendable> T toHexStringPadded(T t10, byte[] bArr, int i10, int i11) {
        int i12 = i11 + i10;
        while (i10 < i12) {
            byteToHexStringPadded(t10, bArr[i10]);
            i10++;
        }
        return t10;
    }

    public static String toHexStringPadded(byte[] bArr) {
        return toHexStringPadded(bArr, 0, bArr.length);
    }

    public static String toHexStringPadded(byte[] bArr, int i10, int i11) {
        return ((StringBuilder) toHexStringPadded(new StringBuilder(i11 << 1), bArr, i10, i11)).toString();
    }

    public static CharSequence trimOws(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return charSequence;
        }
        int indexOfFirstNonOwsChar = indexOfFirstNonOwsChar(charSequence, length);
        int indexOfLastNonOwsChar = indexOfLastNonOwsChar(charSequence, indexOfFirstNonOwsChar, length);
        return (indexOfFirstNonOwsChar == 0 && indexOfLastNonOwsChar == length + -1) ? charSequence : charSequence.subSequence(indexOfFirstNonOwsChar, indexOfLastNonOwsChar + 1);
    }

    public static CharSequence unescapeCsv(CharSequence charSequence) {
        int length = ((CharSequence) ObjectUtil.checkNotNull(charSequence, "value")).length();
        if (length == 0) {
            return charSequence;
        }
        int i10 = length - 1;
        boolean z10 = false;
        if (isDoubleQuote(charSequence.charAt(0)) && isDoubleQuote(charSequence.charAt(i10)) && length != 1) {
            z10 = true;
        }
        if (!z10) {
            validateCsvFormat(charSequence);
            return charSequence;
        }
        StringBuilder stringBuilder = InternalThreadLocalMap.get().stringBuilder();
        int i11 = 1;
        while (i11 < i10) {
            char charAt = charSequence.charAt(i11);
            if (charAt == '\"') {
                int i12 = i11 + 1;
                if (!isDoubleQuote(charSequence.charAt(i12)) || i12 == i10) {
                    throw newInvalidEscapedCsvFieldException(charSequence, i11);
                }
                i11 = i12;
            }
            stringBuilder.append(charAt);
            i11++;
        }
        return stringBuilder.toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0028, code lost:
        r0.add(r1.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002f, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List<java.lang.CharSequence> unescapeCsvFields(java.lang.CharSequence r11) {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 2
            r0.<init>(r1)
            io.netty.util.internal.InternalThreadLocalMap r1 = io.netty.util.internal.InternalThreadLocalMap.get()
            java.lang.StringBuilder r1 = r1.stringBuilder()
            int r2 = r11.length()
            r3 = 1
            int r2 = r2 - r3
            r4 = 0
            r5 = r4
            r6 = r5
        L_0x0017:
            if (r5 > r2) goto L_0x0079
            char r7 = r11.charAt(r5)
            r8 = 44
            r9 = 34
            if (r6 == 0) goto L_0x0050
            if (r7 == r9) goto L_0x0026
            goto L_0x005c
        L_0x0026:
            if (r5 != r2) goto L_0x0030
        L_0x0028:
            java.lang.String r11 = r1.toString()
            r0.add(r11)
            return r0
        L_0x0030:
            int r5 = r5 + 1
            char r7 = r11.charAt(r5)
            if (r7 != r9) goto L_0x003c
            r1.append(r9)
            goto L_0x0072
        L_0x003c:
            if (r7 != r8) goto L_0x004a
            java.lang.String r6 = r1.toString()
            r0.add(r6)
            r1.setLength(r4)
            r6 = r4
            goto L_0x0072
        L_0x004a:
            int r5 = r5 - r3
            java.lang.IllegalArgumentException r11 = newInvalidEscapedCsvFieldException(r11, r5)
            throw r11
        L_0x0050:
            r10 = 10
            if (r7 == r10) goto L_0x0074
            r10 = 13
            if (r7 == r10) goto L_0x0074
            if (r7 == r9) goto L_0x006b
            if (r7 == r8) goto L_0x0060
        L_0x005c:
            r1.append(r7)
            goto L_0x0072
        L_0x0060:
            java.lang.String r7 = r1.toString()
            r0.add(r7)
            r1.setLength(r4)
            goto L_0x0072
        L_0x006b:
            int r6 = r1.length()
            if (r6 != 0) goto L_0x0074
            r6 = r3
        L_0x0072:
            int r5 = r5 + r3
            goto L_0x0017
        L_0x0074:
            java.lang.IllegalArgumentException r11 = newInvalidEscapedCsvFieldException(r11, r5)
            throw r11
        L_0x0079:
            if (r6 != 0) goto L_0x007c
            goto L_0x0028
        L_0x007c:
            java.lang.IllegalArgumentException r11 = newInvalidEscapedCsvFieldException(r11, r2)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.util.internal.StringUtil.unescapeCsvFields(java.lang.CharSequence):java.util.List");
    }

    private static void validateCsvFormat(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = charSequence.charAt(i10);
            if (charAt == 10 || charAt == 13 || charAt == '\"' || charAt == ',') {
                throw newInvalidEscapedCsvFieldException(charSequence, i10);
            }
        }
    }
}

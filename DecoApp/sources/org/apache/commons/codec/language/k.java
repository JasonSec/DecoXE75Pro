package org.apache.commons.codec.language;

import org.apache.commons.codec.EncoderException;
import um.i;

public class k implements i {

    /* renamed from: b  reason: collision with root package name */
    public static final String f94694b = "01360240043788015936020505";

    /* renamed from: c  reason: collision with root package name */
    private static final char[] f94695c = f94694b.toCharArray();

    /* renamed from: d  reason: collision with root package name */
    public static final k f94696d = new k();

    /* renamed from: a  reason: collision with root package name */
    private final char[] f94697a;

    public k() {
        this.f94697a = f94695c;
    }

    public k(String str) {
        this.f94697a = str.toCharArray();
    }

    public k(char[] cArr) {
        char[] cArr2 = new char[cArr.length];
        this.f94697a = cArr2;
        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
    }

    public int a(String str, String str2) throws EncoderException {
        return m.b(this, str, str2);
    }

    /* access modifiers changed from: package-private */
    public char b(char c10) {
        if (!Character.isLetter(c10)) {
            return 0;
        }
        return this.f94697a[Character.toUpperCase(c10) - 'A'];
    }

    public String c(String str) {
        return d(str);
    }

    public String d(String str) {
        if (str == null) {
            return null;
        }
        String a10 = m.a(str);
        if (a10.length() == 0) {
            return a10;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a10.charAt(0));
        char c10 = '*';
        for (int i10 = 0; i10 < a10.length(); i10++) {
            char b10 = b(a10.charAt(i10));
            if (b10 != c10) {
                if (b10 != 0) {
                    sb2.append(b10);
                }
                c10 = b10;
            }
        }
        return sb2.toString();
    }

    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return d((String) obj);
        }
        throw new EncoderException("Parameter supplied to RefinedSoundex encode is not of type java.lang.String");
    }
}

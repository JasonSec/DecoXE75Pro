package org.apache.commons.codec.language;

import org.apache.commons.codec.EncoderException;
import um.i;

public class l implements i {

    /* renamed from: d  reason: collision with root package name */
    public static final char f94698d = '-';

    /* renamed from: e  reason: collision with root package name */
    public static final String f94699e = "01230120022455012623010202";

    /* renamed from: f  reason: collision with root package name */
    private static final char[] f94700f = f94699e.toCharArray();

    /* renamed from: g  reason: collision with root package name */
    public static final l f94701g = new l();

    /* renamed from: h  reason: collision with root package name */
    public static final l f94702h = new l(f94699e, false);

    /* renamed from: i  reason: collision with root package name */
    public static final l f94703i = new l("-123-12--22455-12623-1-2-2");
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    private int f94704a;

    /* renamed from: b  reason: collision with root package name */
    private final char[] f94705b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f94706c;

    public l() {
        this.f94704a = 4;
        this.f94705b = f94700f;
        this.f94706c = true;
    }

    public l(String str) {
        this.f94704a = 4;
        char[] charArray = str.toCharArray();
        this.f94705b = charArray;
        this.f94706c = !d(charArray);
    }

    public l(String str, boolean z10) {
        this.f94704a = 4;
        this.f94705b = str.toCharArray();
        this.f94706c = z10;
    }

    public l(char[] cArr) {
        this.f94704a = 4;
        char[] cArr2 = new char[cArr.length];
        this.f94705b = cArr2;
        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
        this.f94706c = !d(cArr2);
    }

    private boolean d(char[] cArr) {
        for (char c10 : cArr) {
            if (c10 == '-') {
                return true;
            }
        }
        return false;
    }

    private char f(char c10) {
        int i10 = c10 - 'A';
        if (i10 >= 0) {
            char[] cArr = this.f94705b;
            if (i10 < cArr.length) {
                return cArr[i10];
            }
        }
        throw new IllegalArgumentException("The character is not mapped: " + c10 + " (index=" + i10 + ")");
    }

    public int a(String str, String str2) throws EncoderException {
        return m.b(this, str, str2);
    }

    @Deprecated
    public int b() {
        return this.f94704a;
    }

    public String c(String str) {
        return h(str);
    }

    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return h((String) obj);
        }
        throw new EncoderException("Parameter supplied to Soundex encode is not of type java.lang.String");
    }

    @Deprecated
    public void g(int i10) {
        this.f94704a = i10;
    }

    public String h(String str) {
        char f10;
        if (str == null) {
            return null;
        }
        String a10 = m.a(str);
        if (a10.length() == 0) {
            return a10;
        }
        char[] cArr = {'0', '0', '0', '0'};
        char charAt = a10.charAt(0);
        cArr[0] = charAt;
        char f11 = f(charAt);
        int i10 = 1;
        for (int i11 = 1; i11 < a10.length() && i10 < 4; i11++) {
            char charAt2 = a10.charAt(i11);
            if ((!this.f94706c || !(charAt2 == 'H' || charAt2 == 'W')) && (f10 = f(charAt2)) != '-') {
                if (!(f10 == '0' || f10 == f11)) {
                    cArr[i10] = f10;
                    i10++;
                }
                f11 = f10;
            }
        }
        return new String(cArr);
    }
}

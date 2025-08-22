package org.apache.commons.codec.language;

import java.util.regex.Pattern;
import org.apache.commons.codec.EncoderException;
import um.i;

public class j implements i {

    /* renamed from: b  reason: collision with root package name */
    private static final char[] f94675b = {'A'};

    /* renamed from: c  reason: collision with root package name */
    private static final char[] f94676c = {'A', 'F'};

    /* renamed from: d  reason: collision with root package name */
    private static final char[] f94677d = {'C'};

    /* renamed from: e  reason: collision with root package name */
    private static final char[] f94678e = {'F', 'F'};

    /* renamed from: f  reason: collision with root package name */
    private static final char[] f94679f = {'G'};

    /* renamed from: g  reason: collision with root package name */
    private static final char[] f94680g = {'N'};

    /* renamed from: h  reason: collision with root package name */
    private static final char[] f94681h = {'N', 'N'};

    /* renamed from: i  reason: collision with root package name */
    private static final char[] f94682i = {'S'};

    /* renamed from: j  reason: collision with root package name */
    private static final char[] f94683j = {'S', 'S', 'S'};

    /* renamed from: k  reason: collision with root package name */
    private static final Pattern f94684k = Pattern.compile("^MAC");

    /* renamed from: l  reason: collision with root package name */
    private static final Pattern f94685l = Pattern.compile("^KN");

    /* renamed from: m  reason: collision with root package name */
    private static final Pattern f94686m = Pattern.compile("^K");

    /* renamed from: n  reason: collision with root package name */
    private static final Pattern f94687n = Pattern.compile("^(PH|PF)");

    /* renamed from: o  reason: collision with root package name */
    private static final Pattern f94688o = Pattern.compile("^SCH");

    /* renamed from: p  reason: collision with root package name */
    private static final Pattern f94689p = Pattern.compile("(EE|IE)$");

    /* renamed from: q  reason: collision with root package name */
    private static final Pattern f94690q = Pattern.compile("(DT|RT|RD|NT|ND)$");

    /* renamed from: r  reason: collision with root package name */
    private static final char f94691r = ' ';

    /* renamed from: s  reason: collision with root package name */
    private static final int f94692s = 6;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f94693a;

    public j() {
        this(true);
    }

    public j(boolean z10) {
        this.f94693a = z10;
    }

    private static boolean b(char c10) {
        return c10 == 'A' || c10 == 'E' || c10 == 'I' || c10 == 'O' || c10 == 'U';
    }

    private static char[] f(char c10, char c11, char c12, char c13) {
        if (c11 == 'E' && c12 == 'V') {
            return f94676c;
        }
        if (b(c11)) {
            return f94675b;
        }
        if (c11 == 'Q') {
            return f94679f;
        }
        if (c11 == 'Z') {
            return f94682i;
        }
        if (c11 == 'M') {
            return f94680g;
        }
        if (c11 == 'K') {
            return c12 == 'N' ? f94681h : f94677d;
        }
        if (c11 == 'S' && c12 == 'C' && c13 == 'H') {
            return f94683j;
        }
        if (c11 == 'P' && c12 == 'H') {
            return f94678e;
        }
        if (c11 == 'H' && (!b(c10) || !b(c12))) {
            return new char[]{c10};
        } else if (c11 != 'W' || !b(c10)) {
            return new char[]{c11};
        } else {
            return new char[]{c10};
        }
    }

    public boolean a() {
        return this.f94693a;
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
        String replaceFirst = f94690q.matcher(f94689p.matcher(f94688o.matcher(f94687n.matcher(f94686m.matcher(f94685l.matcher(f94684k.matcher(a10).replaceFirst("MCC")).replaceFirst("NN")).replaceFirst("C")).replaceFirst("FF")).replaceFirst("SSS")).replaceFirst("Y")).replaceFirst("D");
        StringBuilder sb2 = new StringBuilder(replaceFirst.length());
        sb2.append(replaceFirst.charAt(0));
        char[] charArray = replaceFirst.toCharArray();
        int length = charArray.length;
        int i10 = 1;
        while (i10 < length) {
            char c10 = ' ';
            char c11 = i10 < length + -1 ? charArray[i10 + 1] : ' ';
            if (i10 < length - 2) {
                c10 = charArray[i10 + 2];
            }
            int i11 = i10 - 1;
            char[] f10 = f(charArray[i11], charArray[i10], c11, c10);
            System.arraycopy(f10, 0, charArray, i10, f10.length);
            char c12 = charArray[i10];
            if (c12 != charArray[i11]) {
                sb2.append(c12);
            }
            i10++;
        }
        if (sb2.length() > 1) {
            char charAt = sb2.charAt(sb2.length() - 1);
            if (charAt == 'S') {
                sb2.deleteCharAt(sb2.length() - 1);
                charAt = sb2.charAt(sb2.length() - 1);
            }
            if (sb2.length() > 2 && sb2.charAt(sb2.length() - 2) == 'A' && charAt == 'Y') {
                sb2.deleteCharAt(sb2.length() - 2);
            }
            if (charAt == 'A') {
                sb2.deleteCharAt(sb2.length() - 1);
            }
        }
        String sb3 = sb2.toString();
        return a() ? sb3.substring(0, Math.min(6, sb3.length())) : sb3;
    }

    public Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return d((String) obj);
        }
        throw new EncoderException("Parameter supplied to Nysiis encode is not of type java.lang.String");
    }
}

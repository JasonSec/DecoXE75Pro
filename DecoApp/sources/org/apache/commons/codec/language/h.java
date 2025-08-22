package org.apache.commons.codec.language;

import androidx.exifinterface.media.ExifInterface;
import java.util.Locale;
import org.apache.commons.codec.EncoderException;
import um.i;

public class h implements i {

    /* renamed from: a  reason: collision with root package name */
    private static final String f94657a = " ";

    /* renamed from: b  reason: collision with root package name */
    private static final String f94658b = "";

    /* renamed from: c  reason: collision with root package name */
    private static final int f94659c = 1;

    /* renamed from: d  reason: collision with root package name */
    private static final int f94660d = 2;

    /* renamed from: e  reason: collision with root package name */
    private static final int f94661e = 3;

    /* renamed from: f  reason: collision with root package name */
    private static final int f94662f = 4;

    /* renamed from: g  reason: collision with root package name */
    private static final int f94663g = 5;

    /* renamed from: h  reason: collision with root package name */
    private static final int f94664h = 6;

    /* renamed from: i  reason: collision with root package name */
    private static final int f94665i = 7;

    /* renamed from: j  reason: collision with root package name */
    private static final int f94666j = 11;

    /* renamed from: k  reason: collision with root package name */
    private static final int f94667k = 12;

    /* renamed from: l  reason: collision with root package name */
    private static final String f94668l = "AaEeIiOoUuAaEeIiOoUuYyAaEeIiOoUuYyAaOoNnAaEeIiOoUuYyAaCcOoUu";

    /* renamed from: m  reason: collision with root package name */
    private static final String f94669m = "ÀàÈèÌìÒòÙùÁáÉéÍíÓóÚúÝýÂâÊêÎîÔôÛûŶŷÃãÕõÑñÄäËëÏïÖöÜüŸÿÅåÇçŐőŰű";

    /* renamed from: n  reason: collision with root package name */
    private static final String[] f94670n = {"BB", "CC", "DD", "FF", "GG", "HH", "JJ", "KK", "LL", "MM", "NN", "PP", "QQ", "RR", "SS", "TT", "VV", "WW", "XX", "YY", "ZZ"};

    /* access modifiers changed from: package-private */
    public String a(String str) {
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        String[] strArr = {"\\-", "[&]", "\\'", "\\.", "[\\,]"};
        for (int i10 = 0; i10 < 5; i10++) {
            upperCase = upperCase.replaceAll(strArr[i10], "");
        }
        return i(upperCase).replaceAll("\\s+", "");
    }

    /* access modifiers changed from: package-private */
    public String b(String str) {
        int length = str.length();
        if (length <= 6) {
            return str;
        }
        String substring = str.substring(0, 3);
        String substring2 = str.substring(length - 3, length);
        return substring + substring2;
    }

    public final String c(String str) {
        return (str == null || "".equalsIgnoreCase(str) || " ".equalsIgnoreCase(str) || str.length() == 1) ? "" : b(j(k(a(str))));
    }

    /* access modifiers changed from: package-private */
    public int d(int i10) {
        if (i10 <= 4) {
            return 5;
        }
        if (i10 <= 7) {
            return 4;
        }
        if (i10 <= 11) {
            return 3;
        }
        return i10 == 12 ? 2 : 1;
    }

    public final Object encode(Object obj) throws EncoderException {
        if (obj instanceof String) {
            return c((String) obj);
        }
        throw new EncoderException("Parameter supplied to Match Rating Approach encoder is not of type java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0069, code lost:
        r1 = d(java.lang.Math.abs(r5.length() + r6.length()));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean f(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L_0x0081
            java.lang.String r1 = ""
            boolean r2 = r1.equalsIgnoreCase(r5)
            if (r2 != 0) goto L_0x0081
            java.lang.String r2 = " "
            boolean r3 = r2.equalsIgnoreCase(r5)
            if (r3 == 0) goto L_0x0014
            goto L_0x0081
        L_0x0014:
            if (r6 == 0) goto L_0x0081
            boolean r1 = r1.equalsIgnoreCase(r6)
            if (r1 != 0) goto L_0x0081
            boolean r1 = r2.equalsIgnoreCase(r6)
            if (r1 == 0) goto L_0x0023
            goto L_0x0081
        L_0x0023:
            int r1 = r5.length()
            r2 = 1
            if (r1 == r2) goto L_0x0081
            int r1 = r6.length()
            if (r1 != r2) goto L_0x0031
            goto L_0x0081
        L_0x0031:
            boolean r1 = r5.equalsIgnoreCase(r6)
            if (r1 == 0) goto L_0x0038
            return r2
        L_0x0038:
            java.lang.String r5 = r4.a(r5)
            java.lang.String r6 = r4.a(r6)
            java.lang.String r5 = r4.k(r5)
            java.lang.String r6 = r4.k(r6)
            java.lang.String r5 = r4.j(r5)
            java.lang.String r6 = r4.j(r6)
            java.lang.String r5 = r4.b(r5)
            java.lang.String r6 = r4.b(r6)
            int r1 = r5.length()
            int r3 = r6.length()
            int r1 = r1 - r3
            int r1 = java.lang.Math.abs(r1)
            r3 = 3
            if (r1 < r3) goto L_0x0069
            return r0
        L_0x0069:
            int r1 = r5.length()
            int r3 = r6.length()
            int r1 = r1 + r3
            int r1 = java.lang.Math.abs(r1)
            int r1 = r4.d(r1)
            int r5 = r4.h(r5, r6)
            if (r5 < r1) goto L_0x0081
            r0 = r2
        L_0x0081:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.language.h.f(java.lang.String, java.lang.String):boolean");
    }

    /* access modifiers changed from: package-private */
    public boolean g(String str) {
        return str.equalsIgnoreCase(ExifInterface.LONGITUDE_EAST) || str.equalsIgnoreCase("A") || str.equalsIgnoreCase("O") || str.equalsIgnoreCase("I") || str.equalsIgnoreCase("U");
    }

    /* access modifiers changed from: package-private */
    public int h(String str, String str2) {
        char[] charArray = str.toCharArray();
        char[] charArray2 = str2.toCharArray();
        int length = str.length() - 1;
        int length2 = str2.length() - 1;
        int i10 = 0;
        while (i10 < charArray.length && i10 <= length2) {
            int i11 = i10 + 1;
            String substring = str.substring(i10, i11);
            int i12 = length - i10;
            String substring2 = str.substring(i12, i12 + 1);
            String substring3 = str2.substring(i10, i11);
            int i13 = length2 - i10;
            String substring4 = str2.substring(i13, i13 + 1);
            if (substring.equals(substring3)) {
                charArray[i10] = ' ';
                charArray2[i10] = ' ';
            }
            if (substring2.equals(substring4)) {
                charArray[i12] = ' ';
                charArray2[i13] = ' ';
            }
            i10 = i11;
        }
        String replaceAll = new String(charArray).replaceAll("\\s+", "");
        String replaceAll2 = new String(charArray2).replaceAll("\\s+", "");
        return Math.abs(6 - (replaceAll.length() > replaceAll2.length() ? replaceAll.length() : replaceAll2.length()));
    }

    /* access modifiers changed from: package-private */
    public String i(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            int indexOf = f94669m.indexOf(charAt);
            if (indexOf > -1) {
                charAt = f94668l.charAt(indexOf);
            }
            sb2.append(charAt);
        }
        return sb2.toString();
    }

    /* access modifiers changed from: package-private */
    public String j(String str) {
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        for (String str2 : f94670n) {
            if (upperCase.contains(str2)) {
                upperCase = upperCase.replace(str2, str2.substring(0, 1));
            }
        }
        return upperCase;
    }

    /* access modifiers changed from: package-private */
    public String k(String str) {
        String substring = str.substring(0, 1);
        String replaceAll = str.replaceAll("A", "").replaceAll(ExifInterface.LONGITUDE_EAST, "").replaceAll("I", "").replaceAll("O", "").replaceAll("U", "").replaceAll("\\s{2,}\\b", " ");
        if (!g(substring)) {
            return replaceAll;
        }
        return substring + replaceAll;
    }
}

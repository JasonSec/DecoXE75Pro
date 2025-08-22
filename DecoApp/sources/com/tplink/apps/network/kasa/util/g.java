package com.tplink.apps.network.kasa.util;

import android.text.TextUtils;
import android.util.Log;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.gson.Gson;
import com.google.gson.f;
import com.google.gson.i;
import com.google.gson.k;
import com.google.gson.l;
import com.tplink.tpm5.component.more.wan.b;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;
import javax.xml.parsers.DocumentBuilderFactory;
import kl.a;
import kotlin.text.d;

public class g {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f44304a = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();

    /* renamed from: b  reason: collision with root package name */
    public static final char[] f44305b;

    /* renamed from: c  reason: collision with root package name */
    private static final int f44306c = 16;

    /* renamed from: d  reason: collision with root package name */
    private static final int f44307d;

    /* renamed from: e  reason: collision with root package name */
    private static DocumentBuilderFactory f44308e = DocumentBuilderFactory.newInstance();

    /* renamed from: f  reason: collision with root package name */
    public static final String f44309f = "^[_A-Za-z0-9-+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";

    /* renamed from: g  reason: collision with root package name */
    public static final Pattern f44310g = Pattern.compile(f44309f);

    /* renamed from: h  reason: collision with root package name */
    private static final String f44311h = "%s must less than %d characters long";

    /* renamed from: i  reason: collision with root package name */
    private static NumberFormat f44312i = new DecimalFormat("#0.00");

    /* renamed from: j  reason: collision with root package name */
    public static final String f44313j = "HOME";

    static {
        char[] charArray = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();
        f44305b = charArray;
        f44307d = charArray.length / 16;
    }

    private g() {
    }

    public static String A(String str) {
        return String.format("%s.%s", new Object[]{str, z()});
    }

    public static double B(Double d10, double d11) {
        return d10 == null ? d11 : d10.doubleValue();
    }

    public static double C(String str, double d10) {
        return Z(str) ? d10 : Double.parseDouble(str);
    }

    public static int D(Integer num, int i10) {
        return num == null ? i10 : num.intValue();
    }

    public static int E(String str, int i10) {
        return Z(str) ? i10 : Integer.parseInt(str);
    }

    public static long F(Long l10, long j10) {
        return l10 == null ? j10 : l10.longValue();
    }

    public static Long G(String str, long j10) {
        return Z(str) ? Long.valueOf(j10) : Long.valueOf(str);
    }

    public static String H(String str, String str2) {
        return Z(str) ? str2 : str;
    }

    public static Date I(Date date, Date date2) {
        return date == null ? date2 : date;
    }

    public static boolean J(Boolean bool, boolean z10) {
        return bool == null ? z10 : bool.booleanValue();
    }

    public static boolean K(String str, boolean z10) {
        return Z(str) ? z10 : Boolean.parseBoolean(str);
    }

    public static String L(String str) {
        String n02 = n0(str);
        if (Z(n02)) {
            return null;
        }
        return o0(T(n02));
    }

    public static Boolean M(k kVar, String str) {
        if (kVar != null && kVar.d0(str)) {
            return Boolean.valueOf(kVar.Z(str).f());
        }
        return null;
    }

    public static Integer N(k kVar, String str) {
        if (kVar != null && kVar.d0(str)) {
            return Integer.valueOf(kVar.Z(str).o());
        }
        return null;
    }

    public static String O(k kVar, String str) {
        if (kVar != null && kVar.d0(str)) {
            return kVar.Z(str).G();
        }
        return null;
    }

    public static String P(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] split = str.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        return (split == null || split.length <= 0) ? str : split[0];
    }

    public static String Q(String str) {
        MessageDigest S;
        if (!Z(str) && (S = S("MD5")) != null) {
            return new String(c.m(S.digest(str.getBytes())));
        }
        return null;
    }

    public static String R(Throwable th2) {
        if (th2 == null) {
            return "null throwable";
        }
        return th2.getClass().getCanonicalName() + a.f87086c + th2.getMessage();
    }

    private static MessageDigest S(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e10) {
            Log.e(e10.getMessage(), e10.toString());
            return null;
        }
    }

    public static String T(String str) {
        MessageDigest S;
        if (!Z(str) && (S = S("SHA-256")) != null) {
            return new String(c.m(S.digest(str.getBytes())));
        }
        return null;
    }

    public static <T> boolean U(T t10, Collection<T> collection) {
        if (a0(collection)) {
            return false;
        }
        for (T r10 : collection) {
            if (r(t10, r10)) {
                return true;
            }
        }
        return false;
    }

    @SafeVarargs
    public static <T> boolean V(T t10, T... tArr) {
        if (tArr == null) {
            return false;
        }
        for (T r10 : tArr) {
            if (r(t10, r10)) {
                return true;
            }
        }
        return false;
    }

    public static boolean W(int i10) {
        return Character.isLetter(i10) || Character.getType(i10) == 10;
    }

    public static boolean X(String... strArr) {
        if (strArr == null) {
            return true;
        }
        for (String Z : strArr) {
            if (Z(Z)) {
                return true;
            }
        }
        return false;
    }

    public static boolean Y(f fVar) {
        return fVar == null || fVar.size() == 0;
    }

    public static boolean Z(String str) {
        return str == null || str.trim().length() == 0;
    }

    public static boolean a(String str, String str2) {
        return Objects.equals(str, str2);
    }

    public static boolean a0(Collection collection) {
        return collection == null || collection.size() == 0;
    }

    public static void b(boolean z10, String str) {
        if (!z10) {
            throw new RuntimeException(str);
        }
    }

    public static boolean b0(Map map) {
        return map == null || map.size() == 0;
    }

    public static String c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return new String(org.apache.commons.codec.binary.g.D(bArr));
    }

    public static boolean c0(String str) {
        if (Z(str)) {
            return false;
        }
        String trim = str.trim();
        return !d0(trim) && trim.startsWith(b.K);
    }

    public static byte[] d(String str) {
        if (Z(str)) {
            return null;
        }
        return org.apache.commons.codec.binary.g.C(str);
    }

    public static boolean d0(String str) {
        if (Z(str)) {
            return false;
        }
        String trim = str.trim();
        return trim.startsWith("http://") || trim.startsWith("https://");
    }

    public static String e(String str) {
        if (Z(str)) {
            return null;
        }
        Charset charset = d.f92868b;
        return new String(l(str.getBytes(charset)), charset);
    }

    public static boolean e0(String str) {
        return !Z(str);
    }

    public static String f(String str) {
        if (Z(str)) {
            return null;
        }
        Charset charset = um.d.f98370f;
        return new String(m(str.getBytes(charset)), charset);
    }

    public static int[] f0(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[(iArr.length + iArr2.length)];
        System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
        return iArr3;
    }

    public static boolean g(Integer num, Integer num2, Integer num3) {
        return num.intValue() >= num2.intValue() && num.intValue() <= num3.intValue();
    }

    public static long[] g0(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[(jArr.length + jArr2.length)];
        System.arraycopy(jArr, 0, jArr3, 0, jArr.length);
        System.arraycopy(jArr2, 0, jArr3, jArr.length, jArr2.length);
        return jArr3;
    }

    public static String h(String str) {
        return i(str, ':');
    }

    private static int h0(int i10) {
        return (int) (Math.random() * ((double) i10));
    }

    public static String i(String str, char c10) {
        if (Z(str)) {
            return null;
        }
        String q02 = q0(str);
        if (Z(q02)) {
            return null;
        }
        return q02.replaceAll("(.{2})", "$1" + c10).substring(0, 17);
    }

    public static f i0(String str) {
        if (Z(str)) {
            return null;
        }
        return new l().c(str).p();
    }

    public static String j(String str) {
        if (Z(str)) {
            return str;
        }
        String replaceAll = str.replace(":", "").replace("-", "").replaceAll("(.{2})", "$0:");
        if (replaceAll.endsWith(":")) {
            replaceAll = replaceAll.substring(0, replaceAll.length() - 1);
        }
        return replaceAll.toUpperCase().trim();
    }

    public static k j0(String str) {
        if (Z(str)) {
            return null;
        }
        return new l().c(str).t();
    }

    public static int k(String str, String str2) {
        String[] split = str.split("\\.");
        String[] split2 = str2.split("\\.");
        int i10 = 0;
        while (true) {
            if (i10 >= split.length && i10 >= split2.length) {
                return 0;
            }
            if (i10 >= split.length || i10 >= split2.length) {
                if (i10 < split.length) {
                    if (Integer.parseInt(split[i10]) != 0) {
                        return 1;
                    }
                } else if (i10 < split2.length && Integer.parseInt(split2[i10]) != 0) {
                    return -1;
                }
            } else if (Integer.parseInt(split[i10]) < Integer.parseInt(split2[i10])) {
                return -1;
            } else {
                if (Integer.parseInt(split[i10]) > Integer.parseInt(split2[i10])) {
                    return 1;
                }
            }
            i10++;
        }
    }

    public static int k0(int i10) {
        return l0(0, i10);
    }

    public static byte[] l(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return org.apache.commons.codec.binary.g.D(bArr);
    }

    public static int l0(int i10, int i11) {
        return h0(i11 - i10) + i10;
    }

    public static byte[] m(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return org.apache.commons.codec.binary.g.F(bArr);
    }

    public static String m0(String str, String str2) {
        if (Z(str)) {
            return null;
        }
        return str.trim().replaceAll("[^a-zA-Z0-9]+", str2);
    }

    public static boolean n(Boolean bool, Boolean bool2) {
        if (bool == null && bool2 == null) {
            return true;
        }
        if (bool == null || bool2 == null) {
            return false;
        }
        return bool.equals(bool2);
    }

    public static String n0(String str) {
        if (Z(str)) {
            return null;
        }
        return str.trim().toLowerCase();
    }

    public static boolean o(Double d10, Double d11) {
        if (d10 == null && d11 == null) {
            return true;
        }
        if (d10 == null || d11 == null) {
            return false;
        }
        return d10.equals(d11);
    }

    public static String o0(String str) {
        return Z(str) ? str : str.replaceAll("[:\\-]", "").toUpperCase();
    }

    public static boolean p(Integer num, Integer num2) {
        if (num == null && num2 == null) {
            return true;
        }
        if (num == null || num2 == null) {
            return false;
        }
        return num.equals(num2);
    }

    public static void p0(long j10) {
        try {
            Thread.sleep(j10);
        } catch (InterruptedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static boolean q(Long l10, Long l11) {
        if (l10 == null && l11 == null) {
            return true;
        }
        if (l10 == null || l11 == null) {
            return false;
        }
        return l10.equals(l11);
    }

    public static String q0(String str) {
        if (Z(str)) {
            return null;
        }
        String r02 = r0(r0(str, ":"), "-");
        if (Z(r02)) {
            return null;
        }
        return r02.toUpperCase();
    }

    public static boolean r(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public static String r0(String str, String str2) {
        if (Z(str)) {
            return null;
        }
        return str.replaceAll(str2, "");
    }

    public static boolean s(String str, String str2) {
        if (Z(str) && Z(str2)) {
            return true;
        }
        if (!Z(str) && !Z(str2)) {
            return str.equals(str2);
        }
        return false;
    }

    public static String s0(Object obj) {
        Gson d10 = new com.google.gson.d().d();
        if (obj == null) {
            return null;
        }
        try {
            return obj instanceof i ? obj.toString() : d10.z(obj);
        } catch (Error | Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static boolean t(Date date, Date date2) {
        if (date == null && date2 == null) {
            return true;
        }
        if (date == null || date2 == null) {
            return false;
        }
        return date.equals(date2);
    }

    public static String t0(String str) {
        if (Z(str)) {
            return null;
        }
        String m02 = m0(str, "-");
        if (Z(m02)) {
            return null;
        }
        return m02.toLowerCase();
    }

    public static boolean u(List list, List list2) {
        if (list == null && list2 == null) {
            return true;
        }
        if (list == null || list2 == null || list.size() - list2.size() != 0) {
            return false;
        }
        for (Object contains : list) {
            if (!list2.contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public static String u0(Class<?> cls, Object... objArr) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<");
        sb2.append(cls.getSimpleName());
        sb2.append("> |");
        boolean z10 = true;
        for (Object append : objArr) {
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(append);
            sb2.append(z10 ? ":" : " |");
            z10 = !z10;
        }
        return sb2.toString();
    }

    public static String v(Throwable th2) {
        if (th2 == null) {
            return null;
        }
        return th2.getClass().getCanonicalName() + a.f87086c + th2.getMessage();
    }

    public static String v0(String str) {
        if (Z(str)) {
            return null;
        }
        String m02 = m0(str, "_");
        if (Z(m02)) {
            return null;
        }
        return m02.toUpperCase();
    }

    public static String w(long j10, long j11, long j12, long j13, long j14) {
        if (j10 > 0) {
            return String.format("%d days, %d hours, %d minutes, %d seconds, %d millis", new Object[]{Long.valueOf(j10), Long.valueOf(j11), Long.valueOf(j12), Long.valueOf(j13), Long.valueOf(j14)});
        } else if (j11 > 0) {
            return String.format("%d hours, %d minutes, %d seconds, %d millis", new Object[]{Long.valueOf(j11), Long.valueOf(j12), Long.valueOf(j13), Long.valueOf(j14)});
        } else if (j12 > 0) {
            return String.format("%d minutes, %d seconds, %d millis", new Object[]{Long.valueOf(j12), Long.valueOf(j13), Long.valueOf(j14)});
        } else if (j13 > 0) {
            return String.format("%d seconds, %d millis", new Object[]{Long.valueOf(j13), Long.valueOf(j14)});
        } else {
            return String.format("%d millis", new Object[]{Long.valueOf(j14)});
        }
    }

    public static <T> T x(String str, Class<T> cls) {
        Gson d10 = new com.google.gson.d().d();
        if (cls == null || str == null) {
            return null;
        }
        return d10.n(str, cls);
    }

    private static String y() {
        char c10;
        String upperCase = UUID.randomUUID().toString().toUpperCase();
        StringBuilder sb2 = new StringBuilder(upperCase.length());
        for (int i10 = 0; i10 < upperCase.length(); i10++) {
            char charAt = upperCase.charAt(i10);
            if (Character.isDigit(charAt)) {
                c10 = f44305b[(k0(f44307d) * 16) + (charAt - '0')];
            } else if (W(charAt)) {
                c10 = f44305b[(k0(f44307d) * 16) + 10 + (charAt - 'A')];
            }
            sb2.append(c10);
        }
        return sb2.toString();
    }

    public static String z() {
        return y();
    }
}

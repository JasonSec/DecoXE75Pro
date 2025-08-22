package org.apache.commons.net.ftp;

import com.amazon.identity.auth.device.datastore.a;
import java.text.DateFormatSymbols;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeMap;

public class d {

    /* renamed from: i  reason: collision with root package name */
    public static final String f94796i = "UNIX";

    /* renamed from: j  reason: collision with root package name */
    public static final String f94797j = "UNIX_LTRIM";

    /* renamed from: k  reason: collision with root package name */
    public static final String f94798k = "VMS";

    /* renamed from: l  reason: collision with root package name */
    public static final String f94799l = "WINDOWS";

    /* renamed from: m  reason: collision with root package name */
    public static final String f94800m = "OS/2";

    /* renamed from: n  reason: collision with root package name */
    public static final String f94801n = "OS/400";

    /* renamed from: o  reason: collision with root package name */
    public static final String f94802o = "AS/400";

    /* renamed from: p  reason: collision with root package name */
    public static final String f94803p = "MVS";

    /* renamed from: q  reason: collision with root package name */
    public static final String f94804q = "TYPE: L8";

    /* renamed from: r  reason: collision with root package name */
    public static final String f94805r = "NETWARE";

    /* renamed from: s  reason: collision with root package name */
    public static final String f94806s = "MACOS PETER";

    /* renamed from: t  reason: collision with root package name */
    private static final Map<String, Object> f94807t;

    /* renamed from: a  reason: collision with root package name */
    private final String f94808a;

    /* renamed from: b  reason: collision with root package name */
    private String f94809b;

    /* renamed from: c  reason: collision with root package name */
    private String f94810c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f94811d;

    /* renamed from: e  reason: collision with root package name */
    private String f94812e;

    /* renamed from: f  reason: collision with root package name */
    private String f94813f;

    /* renamed from: g  reason: collision with root package name */
    private String f94814g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f94815h;

    static {
        TreeMap treeMap = new TreeMap();
        f94807t = treeMap;
        treeMap.put("en", Locale.ENGLISH);
        treeMap.put("de", Locale.GERMAN);
        treeMap.put("it", Locale.ITALIAN);
        treeMap.put("es", new Locale("es", "", ""));
        treeMap.put("pt", new Locale("pt", "", ""));
        treeMap.put("da", new Locale("da", "", ""));
        treeMap.put("sv", new Locale("sv", "", ""));
        treeMap.put(SVGParser.f20126t, new Locale(SVGParser.f20126t, "", ""));
        treeMap.put("nl", new Locale("nl", "", ""));
        treeMap.put("ro", new Locale("ro", "", ""));
        treeMap.put("sq", new Locale("sq", "", ""));
        treeMap.put("sh", new Locale("sh", "", ""));
        treeMap.put("sk", new Locale("sk", "", ""));
        treeMap.put("sl", new Locale("sl", "", ""));
        treeMap.put("fr", "jan|fév|mar|avr|mai|jun|jui|aoû|sep|oct|nov|déc");
    }

    public d() {
        this(f94796i);
    }

    public d(String str) {
        this.f94809b = null;
        this.f94810c = null;
        this.f94811d = true;
        this.f94812e = null;
        this.f94813f = null;
        this.f94814g = null;
        this.f94815h = false;
        this.f94808a = str;
    }

    public d(String str, String str2, String str3) {
        this(str);
        this.f94809b = str2;
        this.f94810c = str3;
    }

    public d(String str, String str2, String str3, String str4, String str5, String str6) {
        this(str);
        this.f94809b = str2;
        this.f94810c = str3;
        this.f94812e = str4;
        this.f94813f = str5;
        this.f94814g = str6;
    }

    public d(String str, String str2, String str3, String str4, String str5, String str6, boolean z10, boolean z11) {
        this(str);
        this.f94809b = str2;
        this.f94811d = z10;
        this.f94810c = str3;
        this.f94815h = z11;
        this.f94812e = str4;
        this.f94813f = str5;
        this.f94814g = str6;
    }

    d(String str, d dVar) {
        this.f94809b = null;
        this.f94810c = null;
        this.f94811d = true;
        this.f94812e = null;
        this.f94813f = null;
        this.f94814g = null;
        this.f94815h = false;
        this.f94808a = str;
        this.f94809b = dVar.f94809b;
        this.f94811d = dVar.f94811d;
        this.f94810c = dVar.f94810c;
        this.f94815h = dVar.f94815h;
        this.f94812e = dVar.f94812e;
        this.f94814g = dVar.f94814g;
        this.f94813f = dVar.f94813f;
    }

    public d(d dVar) {
        this.f94809b = null;
        this.f94810c = null;
        this.f94811d = true;
        this.f94812e = null;
        this.f94813f = null;
        this.f94814g = null;
        this.f94815h = false;
        this.f94808a = dVar.f94808a;
        this.f94809b = dVar.f94809b;
        this.f94811d = dVar.f94811d;
        this.f94810c = dVar.f94810c;
        this.f94815h = dVar.f94815h;
        this.f94812e = dVar.f94812e;
        this.f94814g = dVar.f94814g;
        this.f94813f = dVar.f94813f;
    }

    public static DateFormatSymbols a(String str) {
        String[] s10 = s(str);
        DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(Locale.US);
        dateFormatSymbols.setShortMonths(s10);
        return dateFormatSymbols;
    }

    public static Collection<String> h() {
        return f94807t.keySet();
    }

    public static DateFormatSymbols k(String str) {
        Object obj = f94807t.get(str);
        if (obj != null) {
            if (obj instanceof Locale) {
                return new DateFormatSymbols((Locale) obj);
            }
            if (obj instanceof String) {
                return a((String) obj);
            }
        }
        return new DateFormatSymbols(Locale.US);
    }

    private static String[] s(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, a.f17691i);
        if (12 == stringTokenizer.countTokens()) {
            String[] strArr = new String[13];
            int i10 = 0;
            while (stringTokenizer.hasMoreTokens()) {
                strArr[i10] = stringTokenizer.nextToken();
                i10++;
            }
            strArr[i10] = "";
            return strArr;
        }
        throw new IllegalArgumentException("expecting a pipe-delimited string containing 12 tokens");
    }

    public String b() {
        return this.f94809b;
    }

    public String c() {
        return this.f94810c;
    }

    public String d() {
        return this.f94812e;
    }

    public String e() {
        return this.f94808a;
    }

    public String f() {
        return this.f94814g;
    }

    public String g() {
        return this.f94813f;
    }

    public boolean i() {
        return this.f94815h;
    }

    public boolean j() {
        return this.f94811d;
    }

    public void l(String str) {
        this.f94809b = str;
    }

    public void m(boolean z10) {
        this.f94811d = z10;
    }

    public void n(String str) {
        this.f94810c = str;
    }

    public void o(String str) {
        this.f94812e = str;
    }

    public void p(String str) {
        this.f94814g = str;
    }

    public void q(String str) {
        this.f94813f = str;
    }

    public void r(boolean z10) {
        this.f94815h = z10;
    }
}

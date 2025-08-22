package cp;

import java.security.spec.AlgorithmParameterSpec;

public class l implements AlgorithmParameterSpec {
    public static final l A = new l(40, 4, "SHAKE128");
    public static final l B = new l(40, 8, "SHAKE128");
    public static final l C = new l(60, 3, "SHAKE128");
    public static final l D = new l(60, 6, "SHAKE128");
    public static final l E = new l(60, 12, "SHAKE128");
    public static final l F = new l(20, 2, "SHAKE256");
    public static final l G = new l(20, 4, "SHAKE256");
    public static final l H = new l(40, 2, "SHAKE256");
    public static final l I = new l(40, 4, "SHAKE256");
    public static final l J = new l(40, 8, "SHAKE256");
    public static final l K = new l(60, 3, "SHAKE256");
    public static final l L = new l(60, 6, "SHAKE256");
    public static final l M = new l(60, 12, "SHAKE256");

    /* renamed from: d  reason: collision with root package name */
    public static final String f98682d = "SHA256";

    /* renamed from: e  reason: collision with root package name */
    public static final String f98683e = "SHA512";

    /* renamed from: f  reason: collision with root package name */
    public static final String f98684f = "SHAKE128";

    /* renamed from: g  reason: collision with root package name */
    public static final String f98685g = "SHAKE256";

    /* renamed from: h  reason: collision with root package name */
    public static final l f98686h = new l(20, 2, "SHA256");

    /* renamed from: i  reason: collision with root package name */
    public static final l f98687i = new l(20, 4, "SHA256");

    /* renamed from: j  reason: collision with root package name */
    public static final l f98688j = new l(40, 2, "SHA256");

    /* renamed from: k  reason: collision with root package name */
    public static final l f98689k = new l(40, 4, "SHA256");

    /* renamed from: l  reason: collision with root package name */
    public static final l f98690l = new l(40, 8, "SHA256");

    /* renamed from: m  reason: collision with root package name */
    public static final l f98691m = new l(60, 3, "SHA256");

    /* renamed from: n  reason: collision with root package name */
    public static final l f98692n = new l(60, 6, "SHA256");

    /* renamed from: o  reason: collision with root package name */
    public static final l f98693o = new l(60, 12, "SHA256");

    /* renamed from: p  reason: collision with root package name */
    public static final l f98694p = new l(20, 2, "SHA512");

    /* renamed from: q  reason: collision with root package name */
    public static final l f98695q = new l(20, 4, "SHA512");

    /* renamed from: r  reason: collision with root package name */
    public static final l f98696r = new l(40, 2, "SHA512");

    /* renamed from: s  reason: collision with root package name */
    public static final l f98697s = new l(40, 4, "SHA512");

    /* renamed from: t  reason: collision with root package name */
    public static final l f98698t = new l(40, 8, "SHA512");

    /* renamed from: u  reason: collision with root package name */
    public static final l f98699u = new l(60, 3, "SHA512");

    /* renamed from: v  reason: collision with root package name */
    public static final l f98700v = new l(60, 6, "SHA512");

    /* renamed from: w  reason: collision with root package name */
    public static final l f98701w = new l(60, 12, "SHA512");

    /* renamed from: x  reason: collision with root package name */
    public static final l f98702x = new l(20, 2, "SHAKE128");

    /* renamed from: y  reason: collision with root package name */
    public static final l f98703y = new l(20, 4, "SHAKE128");

    /* renamed from: z  reason: collision with root package name */
    public static final l f98704z = new l(40, 2, "SHAKE128");

    /* renamed from: a  reason: collision with root package name */
    private final int f98705a;

    /* renamed from: b  reason: collision with root package name */
    private final int f98706b;

    /* renamed from: c  reason: collision with root package name */
    private final String f98707c;

    public l(int i10, int i11, String str) {
        this.f98705a = i10;
        this.f98706b = i11;
        this.f98707c = str;
    }

    public int a() {
        return this.f98705a;
    }

    public int b() {
        return this.f98706b;
    }

    public String c() {
        return this.f98707c;
    }
}

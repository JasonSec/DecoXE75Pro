package cp;

import java.security.spec.AlgorithmParameterSpec;

public class m implements AlgorithmParameterSpec {

    /* renamed from: c  reason: collision with root package name */
    public static final String f98708c = "SHA256";

    /* renamed from: d  reason: collision with root package name */
    public static final String f98709d = "SHA512";

    /* renamed from: e  reason: collision with root package name */
    public static final String f98710e = "SHAKE128";

    /* renamed from: f  reason: collision with root package name */
    public static final String f98711f = "SHAKE256";

    /* renamed from: g  reason: collision with root package name */
    public static final m f98712g = new m(10, "SHA256");

    /* renamed from: h  reason: collision with root package name */
    public static final m f98713h = new m(16, "SHA256");

    /* renamed from: i  reason: collision with root package name */
    public static final m f98714i = new m(20, "SHA256");

    /* renamed from: j  reason: collision with root package name */
    public static final m f98715j = new m(10, "SHAKE128");

    /* renamed from: k  reason: collision with root package name */
    public static final m f98716k = new m(16, "SHAKE128");

    /* renamed from: l  reason: collision with root package name */
    public static final m f98717l = new m(20, "SHAKE128");

    /* renamed from: m  reason: collision with root package name */
    public static final m f98718m = new m(10, "SHA512");

    /* renamed from: n  reason: collision with root package name */
    public static final m f98719n = new m(16, "SHA512");

    /* renamed from: o  reason: collision with root package name */
    public static final m f98720o = new m(20, "SHA512");

    /* renamed from: p  reason: collision with root package name */
    public static final m f98721p = new m(10, "SHAKE256");

    /* renamed from: q  reason: collision with root package name */
    public static final m f98722q = new m(16, "SHAKE256");

    /* renamed from: r  reason: collision with root package name */
    public static final m f98723r = new m(20, "SHAKE256");

    /* renamed from: a  reason: collision with root package name */
    private final int f98724a;

    /* renamed from: b  reason: collision with root package name */
    private final String f98725b;

    public m(int i10, String str) {
        this.f98724a = i10;
        this.f98725b = str;
    }

    public int a() {
        return this.f98724a;
    }

    public String b() {
        return this.f98725b;
    }
}

package okhttp3;

import io.netty.handler.ssl.Ciphers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.xbill.DNS.WKSRecord;

public final class i {
    public static final i A = c("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
    public static final i A0 = c(Ciphers.TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA, 49161);
    public static final i B = c("TLS_KRB5_WITH_RC4_128_MD5", 36);
    public static final i B0 = c(Ciphers.TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA, 49162);
    public static final i C = c("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
    public static final i C0 = c("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);
    public static final i D = c("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
    public static final i D0 = c("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);
    public static final i E = c("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
    public static final i E0 = c("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);
    public static final i F = c("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
    public static final i F0 = c("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);
    public static final i G = c(Ciphers.TLS_RSA_WITH_AES_128_CBC_SHA, 47);
    public static final i G0 = c("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);
    public static final i H = c(Ciphers.TLS_DHE_DSS_WITH_AES_128_CBC_SHA, 50);
    public static final i H0 = c("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);
    public static final i I = c(Ciphers.TLS_DHE_RSA_WITH_AES_128_CBC_SHA, 51);
    public static final i I0 = c("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);
    public static final i J = c(Ciphers.TLS_DH_anon_WITH_AES_128_CBC_SHA, 52);
    public static final i J0 = c("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);
    public static final i K = c(Ciphers.TLS_RSA_WITH_AES_256_CBC_SHA, 53);
    public static final i K0 = c(Ciphers.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, 49171);
    public static final i L = c(Ciphers.TLS_DHE_DSS_WITH_AES_256_CBC_SHA, 56);
    public static final i L0 = c(Ciphers.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, 49172);
    public static final i M = c(Ciphers.TLS_DHE_RSA_WITH_AES_256_CBC_SHA, 57);
    public static final i M0 = c("TLS_ECDH_anon_WITH_NULL_SHA", 49173);
    public static final i N = c(Ciphers.TLS_DH_anon_WITH_AES_256_CBC_SHA, 58);
    public static final i N0 = c("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);
    public static final i O = c("TLS_RSA_WITH_NULL_SHA256", 59);
    public static final i O0 = c("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);
    public static final i P = c(Ciphers.TLS_RSA_WITH_AES_128_CBC_SHA256, 60);
    public static final i P0 = c(Ciphers.TLS_ECDH_anon_WITH_AES_128_CBC_SHA, 49176);
    public static final i Q = c(Ciphers.TLS_RSA_WITH_AES_256_CBC_SHA256, 61);
    public static final i Q0 = c(Ciphers.TLS_ECDH_anon_WITH_AES_256_CBC_SHA, 49177);
    public static final i R = c(Ciphers.TLS_DHE_DSS_WITH_AES_128_CBC_SHA256, 64);
    public static final i R0 = c(Ciphers.TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256, 49187);
    public static final i S = c("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
    public static final i S0 = c(Ciphers.TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384, 49188);
    public static final i T = c("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
    public static final i T0 = c("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);
    public static final i U = c("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
    public static final i U0 = c("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);
    public static final i V = c(Ciphers.TLS_DHE_RSA_WITH_AES_128_CBC_SHA256, 103);
    public static final i V0 = c(Ciphers.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256, 49191);
    public static final i W = c(Ciphers.TLS_DHE_DSS_WITH_AES_256_CBC_SHA256, 106);
    public static final i W0 = c(Ciphers.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384, 49192);
    public static final i X = c(Ciphers.TLS_DHE_RSA_WITH_AES_256_CBC_SHA256, 107);
    public static final i X0 = c("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);
    public static final i Y = c(Ciphers.TLS_DH_anon_WITH_AES_128_CBC_SHA256, 108);
    public static final i Y0 = c("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);
    public static final i Z = c(Ciphers.TLS_DH_anon_WITH_AES_256_CBC_SHA256, 109);
    public static final i Z0 = c(Ciphers.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, 49195);

    /* renamed from: a0  reason: collision with root package name */
    public static final i f93410a0 = c("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", WKSRecord.Service.CISCO_SYS);

    /* renamed from: a1  reason: collision with root package name */
    public static final i f93411a1 = c(Ciphers.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, 49196);

    /* renamed from: b  reason: collision with root package name */
    static final Comparator<String> f93412b = new a();

    /* renamed from: b0  reason: collision with root package name */
    public static final i f93413b0 = c("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", WKSRecord.Service.LOC_SRV);

    /* renamed from: b1  reason: collision with root package name */
    public static final i f93414b1 = c("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);

    /* renamed from: c  reason: collision with root package name */
    private static final Map<String, i> f93415c = new LinkedHashMap();

    /* renamed from: c0  reason: collision with root package name */
    public static final i f93416c0 = c("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", WKSRecord.Service.PROFILE);

    /* renamed from: c1  reason: collision with root package name */
    public static final i f93417c1 = c("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);

    /* renamed from: d  reason: collision with root package name */
    public static final i f93418d = c("SSL_RSA_WITH_NULL_MD5", 1);

    /* renamed from: d0  reason: collision with root package name */
    public static final i f93419d0 = c("TLS_PSK_WITH_RC4_128_SHA", WKSRecord.Service.NETBIOS_DGM);

    /* renamed from: d1  reason: collision with root package name */
    public static final i f93420d1 = c(Ciphers.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, 49199);

    /* renamed from: e  reason: collision with root package name */
    public static final i f93421e = c("SSL_RSA_WITH_NULL_SHA", 2);

    /* renamed from: e0  reason: collision with root package name */
    public static final i f93422e0 = c("TLS_PSK_WITH_3DES_EDE_CBC_SHA", WKSRecord.Service.NETBIOS_SSN);

    /* renamed from: e1  reason: collision with root package name */
    public static final i f93423e1 = c(Ciphers.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, 49200);

    /* renamed from: f  reason: collision with root package name */
    public static final i f93424f = c("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);

    /* renamed from: f0  reason: collision with root package name */
    public static final i f93425f0 = c(Ciphers.TLS_PSK_WITH_AES_128_CBC_SHA, 140);

    /* renamed from: f1  reason: collision with root package name */
    public static final i f93426f1 = c("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);

    /* renamed from: g  reason: collision with root package name */
    public static final i f93427g = c("SSL_RSA_WITH_RC4_128_MD5", 4);

    /* renamed from: g0  reason: collision with root package name */
    public static final i f93428g0 = c(Ciphers.TLS_PSK_WITH_AES_256_CBC_SHA, WKSRecord.Service.EMFIS_CNTL);

    /* renamed from: g1  reason: collision with root package name */
    public static final i f93429g1 = c("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);

    /* renamed from: h  reason: collision with root package name */
    public static final i f93430h = c("SSL_RSA_WITH_RC4_128_SHA", 5);

    /* renamed from: h0  reason: collision with root package name */
    public static final i f93431h0 = c("TLS_RSA_WITH_SEED_CBC_SHA", 150);

    /* renamed from: h1  reason: collision with root package name */
    public static final i f93432h1 = c(Ciphers.TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA, 49205);

    /* renamed from: i  reason: collision with root package name */
    public static final i f93433i = c("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);

    /* renamed from: i0  reason: collision with root package name */
    public static final i f93434i0 = c(Ciphers.TLS_RSA_WITH_AES_128_GCM_SHA256, 156);

    /* renamed from: i1  reason: collision with root package name */
    public static final i f93435i1 = c(Ciphers.TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA, 49206);

    /* renamed from: j  reason: collision with root package name */
    public static final i f93436j = c("SSL_RSA_WITH_DES_CBC_SHA", 9);

    /* renamed from: j0  reason: collision with root package name */
    public static final i f93437j0 = c(Ciphers.TLS_RSA_WITH_AES_256_GCM_SHA384, 157);

    /* renamed from: j1  reason: collision with root package name */
    public static final i f93438j1 = c(Ciphers.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, 52392);

    /* renamed from: k  reason: collision with root package name */
    public static final i f93439k = c("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);

    /* renamed from: k0  reason: collision with root package name */
    public static final i f93440k0 = c(Ciphers.TLS_DHE_RSA_WITH_AES_128_GCM_SHA256, 158);

    /* renamed from: k1  reason: collision with root package name */
    public static final i f93441k1 = c(Ciphers.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, 52393);

    /* renamed from: l  reason: collision with root package name */
    public static final i f93442l = c("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);

    /* renamed from: l0  reason: collision with root package name */
    public static final i f93443l0 = c(Ciphers.TLS_DHE_RSA_WITH_AES_256_GCM_SHA384, 159);

    /* renamed from: l1  reason: collision with root package name */
    public static final i f93444l1 = c(Ciphers.TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256, 52394);

    /* renamed from: m  reason: collision with root package name */
    public static final i f93445m = c("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);

    /* renamed from: m0  reason: collision with root package name */
    public static final i f93446m0 = c(Ciphers.TLS_DHE_DSS_WITH_AES_128_GCM_SHA256, tj.a.L);

    /* renamed from: m1  reason: collision with root package name */
    public static final i f93447m1 = c(Ciphers.TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256, 52396);

    /* renamed from: n  reason: collision with root package name */
    public static final i f93448n = c("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);

    /* renamed from: n0  reason: collision with root package name */
    public static final i f93449n0 = c(Ciphers.TLS_DHE_DSS_WITH_AES_256_GCM_SHA384, 163);

    /* renamed from: n1  reason: collision with root package name */
    public static final i f93450n1 = c(Ciphers.TLS_AES_128_GCM_SHA256, 4865);

    /* renamed from: o  reason: collision with root package name */
    public static final i f93451o = c("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);

    /* renamed from: o0  reason: collision with root package name */
    public static final i f93452o0 = c(Ciphers.TLS_DH_anon_WITH_AES_128_GCM_SHA256, 166);

    /* renamed from: o1  reason: collision with root package name */
    public static final i f93453o1 = c(Ciphers.TLS_AES_256_GCM_SHA384, 4866);

    /* renamed from: p  reason: collision with root package name */
    public static final i f93454p = c("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);

    /* renamed from: p0  reason: collision with root package name */
    public static final i f93455p0 = c(Ciphers.TLS_DH_anon_WITH_AES_256_GCM_SHA384, 167);

    /* renamed from: p1  reason: collision with root package name */
    public static final i f93456p1 = c(Ciphers.TLS_CHACHA20_POLY1305_SHA256, 4867);

    /* renamed from: q  reason: collision with root package name */
    public static final i f93457q = c("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);

    /* renamed from: q0  reason: collision with root package name */
    public static final i f93458q0 = c("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);

    /* renamed from: q1  reason: collision with root package name */
    public static final i f93459q1 = c("TLS_AES_128_CCM_SHA256", 4868);

    /* renamed from: r  reason: collision with root package name */
    public static final i f93460r = c("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);

    /* renamed from: r0  reason: collision with root package name */
    public static final i f93461r0 = c("TLS_FALLBACK_SCSV", 22016);

    /* renamed from: r1  reason: collision with root package name */
    public static final i f93462r1 = c("TLS_AES_256_CCM_8_SHA256", 4869);

    /* renamed from: s  reason: collision with root package name */
    public static final i f93463s = c("SSL_DH_anon_WITH_RC4_128_MD5", 24);

    /* renamed from: s0  reason: collision with root package name */
    public static final i f93464s0 = c("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);

    /* renamed from: t  reason: collision with root package name */
    public static final i f93465t = c("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);

    /* renamed from: t0  reason: collision with root package name */
    public static final i f93466t0 = c("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);

    /* renamed from: u  reason: collision with root package name */
    public static final i f93467u = c("SSL_DH_anon_WITH_DES_CBC_SHA", 26);

    /* renamed from: u0  reason: collision with root package name */
    public static final i f93468u0 = c("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);

    /* renamed from: v  reason: collision with root package name */
    public static final i f93469v = c("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);

    /* renamed from: v0  reason: collision with root package name */
    public static final i f93470v0 = c("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);

    /* renamed from: w  reason: collision with root package name */
    public static final i f93471w = c("TLS_KRB5_WITH_DES_CBC_SHA", 30);

    /* renamed from: w0  reason: collision with root package name */
    public static final i f93472w0 = c("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);

    /* renamed from: x  reason: collision with root package name */
    public static final i f93473x = c("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);

    /* renamed from: x0  reason: collision with root package name */
    public static final i f93474x0 = c("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);

    /* renamed from: y  reason: collision with root package name */
    public static final i f93475y = c("TLS_KRB5_WITH_RC4_128_SHA", 32);

    /* renamed from: y0  reason: collision with root package name */
    public static final i f93476y0 = c("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);

    /* renamed from: z  reason: collision with root package name */
    public static final i f93477z = c("TLS_KRB5_WITH_DES_CBC_MD5", 34);

    /* renamed from: z0  reason: collision with root package name */
    public static final i f93478z0 = c("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);

    /* renamed from: a  reason: collision with root package name */
    final String f93479a;

    class a implements Comparator<String> {
        a() {
        }

        /* renamed from: a */
        public int compare(String str, String str2) {
            int min = Math.min(str.length(), str2.length());
            for (int i10 = 4; i10 < min; i10++) {
                char charAt = str.charAt(i10);
                char charAt2 = str2.charAt(i10);
                if (charAt != charAt2) {
                    return charAt < charAt2 ? -1 : 1;
                }
            }
            int length = str.length();
            int length2 = str2.length();
            if (length != length2) {
                return length < length2 ? -1 : 1;
            }
            return 0;
        }
    }

    private i(String str) {
        str.getClass();
        this.f93479a = str;
    }

    public static synchronized i a(String str) {
        i iVar;
        synchronized (i.class) {
            Map<String, i> map = f93415c;
            iVar = map.get(str);
            if (iVar == null) {
                iVar = map.get(e(str));
                if (iVar == null) {
                    iVar = new i(str);
                }
                map.put(str, iVar);
            }
        }
        return iVar;
    }

    static List<i> b(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String a10 : strArr) {
            arrayList.add(a(a10));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private static i c(String str, int i10) {
        i iVar = new i(str);
        f93415c.put(str, iVar);
        return iVar;
    }

    private static String e(String str) {
        if (str.startsWith("TLS_")) {
            return "SSL_" + str.substring(4);
        } else if (!str.startsWith("SSL_")) {
            return str;
        } else {
            return "TLS_" + str.substring(4);
        }
    }

    public String d() {
        return this.f93479a;
    }

    public String toString() {
        return this.f93479a;
    }
}

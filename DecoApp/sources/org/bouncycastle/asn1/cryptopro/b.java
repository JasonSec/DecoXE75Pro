package org.bouncycastle.asn1.cryptopro;

import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.x9.l;
import org.bouncycastle.asn1.x9.n;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.math.ec.b0;
import org.bouncycastle.math.ec.d;
import org.bouncycastle.math.ec.e;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;
import vn.a;

public class b {

    /* renamed from: a  reason: collision with root package name */
    static final Hashtable f96049a;

    /* renamed from: b  reason: collision with root package name */
    static final Hashtable f96050b;

    /* renamed from: c  reason: collision with root package name */
    static final Hashtable f96051c;

    static {
        Hashtable hashtable = new Hashtable();
        f96049a = hashtable;
        Hashtable hashtable2 = new Hashtable();
        f96050b = hashtable2;
        Hashtable hashtable3 = new Hashtable();
        f96051c = hashtable3;
        BigInteger c10 = c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFD97");
        BigInteger c11 = c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF6C611070995AD10045841B09B761B893");
        BigInteger c12 = c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFD94");
        BigInteger c13 = c("A6");
        BigInteger bigInteger = d.f100195b;
        e b10 = b(new e.f(c10, c12, c13, c11, bigInteger));
        g0 g0Var = new g0(b10, a(b10, bigInteger, c("8D91E471E0989CDA27DF505A453F2B7635294F2DDF23E3B122ACC99C9E9F1E14")), c11, bigInteger);
        y yVar = a.f96046x;
        hashtable2.put(yVar, g0Var);
        BigInteger c14 = c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFD97");
        BigInteger c15 = c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF6C611070995AD10045841B09B761B893");
        BigInteger bigInteger2 = bigInteger;
        BigInteger bigInteger3 = bigInteger2;
        e b11 = b(new e.f(c14, c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFD94"), c("A6"), c15, bigInteger3));
        g0 g0Var2 = new g0(b11, a(b11, bigInteger2, c("8D91E471E0989CDA27DF505A453F2B7635294F2DDF23E3B122ACC99C9E9F1E14")), c15, bigInteger2);
        y yVar2 = a.A;
        hashtable2.put(yVar2, g0Var2);
        BigInteger c16 = c("8000000000000000000000000000000000000000000000000000000000000C99");
        BigInteger c17 = c("800000000000000000000000000000015F700CFFF1A624E5E497161BCC8A198F");
        e b12 = b(new e.f(c16, c("8000000000000000000000000000000000000000000000000000000000000C96"), c("3E1AF419A269A5F866A7D3C25C3DF80AE979259373FF2B182F49D4CE7E1BBC8B"), c17, bigInteger3));
        g0 g0Var3 = new g0(b12, a(b12, bigInteger2, c("3FA8124359F96680B83D1C3EB2C070E5C545C9858D03ECFB744BF8D717717EFC")), c17, bigInteger2);
        y yVar3 = a.f96047y;
        hashtable2.put(yVar3, g0Var3);
        BigInteger c18 = c("9B9F605F5A858107AB1EC85E6B41C8AACF846E86789051D37998F7B9022D759B");
        BigInteger c19 = c("9B9F605F5A858107AB1EC85E6B41C8AA582CA3511EDDFB74F02F3A6598980BB9");
        e b13 = b(new e.f(c18, c("9B9F605F5A858107AB1EC85E6B41C8AACF846E86789051D37998F7B9022D7598"), c("805A"), c19, bigInteger3));
        BigInteger bigInteger4 = d.f100194a;
        Hashtable hashtable4 = hashtable3;
        g0 g0Var4 = new g0(b13, a(b13, bigInteger4, c("41ECE55743711A8C3CBF3783CD08C0EE4D4DC440D4641A8F366E550DFDB3BB67")), c19, bigInteger2);
        y yVar4 = a.B;
        hashtable2.put(yVar4, g0Var4);
        BigInteger c20 = c("9B9F605F5A858107AB1EC85E6B41C8AACF846E86789051D37998F7B9022D759B");
        BigInteger c21 = c("9B9F605F5A858107AB1EC85E6B41C8AA582CA3511EDDFB74F02F3A6598980BB9");
        e b14 = b(new e.f(c20, c("9B9F605F5A858107AB1EC85E6B41C8AACF846E86789051D37998F7B9022D7598"), c("805A"), c21, bigInteger3));
        g0 g0Var5 = new g0(b14, a(b14, bigInteger4, c("41ECE55743711A8C3CBF3783CD08C0EE4D4DC440D4641A8F366E550DFDB3BB67")), c21, bigInteger2);
        y yVar5 = a.f96048z;
        hashtable2.put(yVar5, g0Var5);
        BigInteger c22 = c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFD97");
        BigInteger c23 = c("400000000000000000000000000000000FD8CDDFC87B6635C115AF556C360C67");
        BigInteger c24 = c("C2173F1513981673AF4892C23035A27CE25E2013BF95AA33B22C656F277E7335");
        BigInteger c25 = c("295F9BAE7428ED9CCC20E7C359A9D41A22FCCD9108E17BF7BA9337A6F8AE9513");
        BigInteger bigInteger5 = d.f100198e;
        e b15 = b(new e.f(c22, c24, c25, c23, bigInteger5));
        g0 g0Var6 = new g0(b15, a(b15, c("91E38443A5E82C0D880923425712B2BB658B9196932E02C78B2582FE742DAA28"), c("32879423AB1A0375895786C4BB46E9565FDE0B5344766740AF268ADB32322E5C")), c23, bigInteger5);
        y yVar6 = a.f98446o;
        hashtable2.put(yVar6, g0Var6);
        BigInteger c26 = c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFDC7");
        BigInteger c27 = c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF27E69532F48D89116FF22B8D4E0560609B4B38ABFAD2B85DCACDB1411F10B275");
        e b16 = b(new e.f(c26, c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFDC4"), c("E8C2505DEDFC86DDC1BD0B2B6667F1DA34B82574761CB0E879BD081CFD0B6265EE3CB090F30D27614CB4574010DA90DD862EF9D4EBEE4761503190785A71C760"), c27, bigInteger3));
        g0 g0Var7 = new g0(b16, a(b16, d.f100197d, c("7503CFE87A836AE3A61B8816E25450E6CE5E1C93ACF1ABC1778064FDCBEFA921DF1626BE4FD036E93D75E6A50E3A41E98028FE5FC235F5B889A589CB5215F2A4")), c27, bigInteger2);
        y yVar7 = a.f98448q;
        hashtable2.put(yVar7, g0Var7);
        BigInteger c28 = c("8000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000006F");
        BigInteger c29 = c("800000000000000000000000000000000000000000000000000000000000000149A1EC142565A545ACFDB77BD9D40CFA8B996712101BEA0EC6346C54374F25BD");
        e b17 = b(new e.f(c28, c("8000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000006C"), c("687D1B459DC841457E3E06CF6F5E2517B97C7D614AF138BCBF85DC806C4B289F3E965D2DB1416D217F8B276FAD1AB69C50F78BEE1FA3106EFB8CCBC7C5140116"), c29, bigInteger3));
        y yVar8 = yVar7;
        g0 g0Var8 = new g0(b17, a(b17, d.f100196c, c("1A8F7EDA389B094C2C071E3647A8940F3C123B697578C213BE6DD9E6C8EC7335DCB228FD1EDF4A39152CBCAAF8C0398828041055F94CEEEC7E21340780FE41BD")), c29, bigInteger2);
        y yVar9 = a.f98449r;
        hashtable2.put(yVar9, g0Var8);
        BigInteger c30 = c("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFDC7");
        BigInteger c31 = c("3FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFC98CDBA46506AB004C33A9FF5147502CC8EDA9E7A769A12694623CEF47F023ED");
        e b18 = b(new e.f(c30, c("DC9203E514A721875485A529D2C722FB187BC8980EB866644DE41C68E143064546E861C0E2C9EDD92ADE71F46FCF50FF2AD97F951FDA9F2A2EB6546F39689BD3"), c("B4C4EE28CEBC6C2C8AC12952CF37F16AC7EFB6A9F69F4B57FFDA2E4F0DE5ADE038CBC2FFF719D2C18DE0284B8BFEF3B52B8CC7A5F5BF0A3C8D2319A5312557E1"), c31, bigInteger5));
        g0 g0Var9 = new g0(b18, a(b18, c("E2E31EDFC23DE7BDEBE241CE593EF5DE2295B7A9CBAEF021D385F7074CEA043AA27272A7AE602BF2A7B9033DB9ED3610C6FB85487EAE97AAC5BC7928C1950148"), c("F5CE40D95B5EB899ABBCCFF5911CB8577939804D6527378B8C108C3D2090FF9BE18E2D33E3021ED2EF32D85822423B6304F726AA854BAE07D0396E9A9ADDC40F")), c31, bigInteger5);
        y yVar10 = a.f98450s;
        hashtable2.put(yVar10, g0Var9);
        hashtable.put("GostR3410-2001-CryptoPro-A", yVar);
        hashtable.put("GostR3410-2001-CryptoPro-B", yVar3);
        hashtable.put("GostR3410-2001-CryptoPro-C", yVar5);
        hashtable.put("GostR3410-2001-CryptoPro-XchA", yVar2);
        hashtable.put("GostR3410-2001-CryptoPro-XchB", yVar4);
        hashtable.put("Tc26-Gost-3410-12-256-paramSetA", yVar6);
        hashtable.put("Tc26-Gost-3410-12-512-paramSetA", yVar8);
        hashtable.put("Tc26-Gost-3410-12-512-paramSetB", yVar9);
        hashtable.put("Tc26-Gost-3410-12-512-paramSetC", yVar10);
        Hashtable hashtable5 = hashtable4;
        hashtable5.put(yVar, "GostR3410-2001-CryptoPro-A");
        hashtable5.put(yVar3, "GostR3410-2001-CryptoPro-B");
        hashtable5.put(yVar5, "GostR3410-2001-CryptoPro-C");
        hashtable5.put(yVar2, "GostR3410-2001-CryptoPro-XchA");
        hashtable5.put(yVar4, "GostR3410-2001-CryptoPro-XchB");
        hashtable5.put(yVar6, "Tc26-Gost-3410-12-256-paramSetA");
        hashtable5.put(yVar8, "Tc26-Gost-3410-12-512-paramSetA");
        hashtable5.put(yVar9, "Tc26-Gost-3410-12-512-paramSetB");
        hashtable5.put(yVar10, "Tc26-Gost-3410-12-512-paramSetC");
    }

    private static i a(e eVar, BigInteger bigInteger, BigInteger bigInteger2) {
        i h10 = eVar.h(bigInteger, bigInteger2);
        b0.c(h10);
        return h10;
    }

    private static e b(e eVar) {
        return eVar;
    }

    private static BigInteger c(String str) {
        return new BigInteger(1, h.d(str));
    }

    public static g0 d(String str) {
        y yVar = (y) f96049a.get(str);
        if (yVar == null) {
            return null;
        }
        return (g0) f96050b.get(yVar);
    }

    public static l e(String str) {
        y yVar = (y) f96049a.get(str);
        if (yVar == null) {
            return null;
        }
        return g(yVar);
    }

    public static g0 f(y yVar) {
        return (g0) f96050b.get(yVar);
    }

    public static l g(y yVar) {
        g0 g0Var = (g0) f96050b.get(yVar);
        if (g0Var == null) {
            return null;
        }
        return new l(g0Var.a(), new n(g0Var.b(), false), g0Var.e(), g0Var.c(), g0Var.f());
    }

    public static String h(y yVar) {
        return (String) f96051c.get(yVar);
    }

    public static Enumeration i() {
        return f96051c.elements();
    }

    public static y j(String str) {
        return (y) f96049a.get(str);
    }
}

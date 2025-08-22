package com.tplink.security.spake2p;

import com.tplink.security.spake2p.cipher.g;
import com.tplink.security.spake2p.cipher.l;
import java.io.PrintStream;
import java.math.BigInteger;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.util.encoders.h;

public class c {

    class a extends d {

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ l f57454h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ String f57455i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ String f57456j;

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ String f57457k;

        /* renamed from: com.tplink.security.spake2p.c$a$a  reason: collision with other inner class name */
        class C0460a extends e {
            C0460a(l lVar, String str, byte[] bArr, int i10) {
                super(lVar, str, bArr, i10);
            }

            public BigInteger f() {
                return new BigInteger(a.this.f57457k, 16);
            }

            public BigInteger g() {
                return new BigInteger(a.this.f57455i, 16);
            }

            public BigInteger h() {
                return new BigInteger(a.this.f57456j, 16);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(l lVar, String str, String str2, String str3, byte[] bArr, int i10, l lVar2, String str4, String str5, String str6) {
            super(lVar, str, str2, str3, bArr, i10);
            this.f57454h = lVar2;
            this.f57455i = str4;
            this.f57456j = str5;
            this.f57457k = str6;
        }

        /* access modifiers changed from: protected */
        public e p(String str, byte[] bArr, int i10) {
            return new C0460a(this.f57454h, str, bArr, i10);
        }
    }

    class b extends f {

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ l f57459h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ String f57460i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ String f57461j;

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ String f57462k;

        class a extends e {
            a(l lVar, String str, byte[] bArr, int i10) {
                super(lVar, str, bArr, i10);
            }

            public BigInteger f() {
                return new BigInteger(b.this.f57462k, 16);
            }

            public BigInteger g() {
                return new BigInteger(b.this.f57460i, 16);
            }

            public BigInteger h() {
                return new BigInteger(b.this.f57461j, 16);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(l lVar, String str, String str2, String str3, byte[] bArr, int i10, l lVar2, String str4, String str5, String str6) {
            super(lVar, str, str2, str3, bArr, i10);
            this.f57459h = lVar2;
            this.f57460i = str4;
            this.f57461j = str5;
            this.f57462k = str6;
        }

        /* access modifiers changed from: protected */
        public e p(String str, byte[] bArr, int i10) {
            return new a(this.f57459h, str, bArr, i10);
        }
    }

    private c() {
    }

    public static void a(String[] strArr) {
        c("SPAKE2+-P256-SHA256-HKDF-SHA256-HMAC-SHA256 Test Vectors", "bb8e1bbcf3c48f62c08db243652ae55d3e5586053fca77102994f23ad95491b3", "7e945f34d78785b8a3ef44d0df5a1a97d6b3b460409a345ca7830387a74b1dba", "d1232c8e8693d02368976c174e2088851b8365d0d79a9eee709c6a05a2fad539", "717a72348a182085109c8d3917d6c43d59b224dc6a7fc4f0483232fa6516d8b3", "926cc713504b9b4d76c9162ded04b5493e89109f6d89462cd33adc46fda27527", "9747bcc4f8fe9f63defee53ac9b07876d907d55047e6ff2def2e7529089d3e68", "0c5f8ccd1413423a54f6c1fb26ff01534a87f893779c6e68666d772bfd91f3e7");
        c("SPAKE2+-P256-SHA512-HKDF-SHA512-HMAC-SHA512 Test Vectors", "1cc5207d6e34b8f7828206fb64b86aa9c712bc952abf251bb9f5856b24d8c8cc", "4279649e62532b01dc27d2ed39100ba350518fb969672061a01edce752d0e672", "b586ab83f175c1a2b56b6a1b6a283523f88a9befcf11e22efb48e2ee1fe69a23", "ac1fb828f041782d452ea9cc00c3fa34a55fa8f7f98c04be45a3d607b092d441", "6b2469b56cf8ac3f94a8d0b533380ea6b3d0f46b3e12ee82550d49e129c2412728c9437a64ee5f80c8cdc5e8a30faa0a6deb8a5251346ba81bb6fc955b2304fc", "154174fc278a935e290b3352ba877e179fa9281c0a76928faea703c72d383b267511a5cf084cb07147efece94e3cfd91944e7baab856858fbebc087167b0f409", "11887659d9e002f34fa6cc270d33570f001b2a3fc0522b643c07327d09a4a9f47aab85813d13c585b53adf5ac9de5707114848f3dc31a4045f69a2cc1972b098");
        c("SPAKE2+-P384-SHA256-HKDF-SHA256-HMAC-SHA256 Test Vectors", "097a61cbb1cee72bb654be96d80f46e0e3531151003903b572fc193f233772c23c22228884a0d5447d0ab49a656ce1d2", "18772816140e6c3c3938a693c600b2191118a34c7956e1f1cd5b0d519b56ea5858060966cfaf27679c9182129949e74f", "2f1bdbeda162ff2beba0293d3cd3ae95f663c53663378c7e18ee8f56a4a48b00d31ce0ef43606548da485058f12e8e73", "bbcaf02404a16ed4fa73b183f703a8d969386f3d34f5e98b3a904e760512f11757f07dfcf87a2ada8fc6d028445bd53e", "7ae825e242a5a1f86ad7db172c2c12fcb458b6a2b1ddfc96b2b7cfd2eed5f7ab", "1581062167d6a3d14493447cd170d408f6fdc58e31225438db86214167426a7a", "99758e838ae1a856589689fb55b6befe4e2382e6ebbeca1a6232a68f9dc04c1a");
        c("SPAKE2+-P384-SHA512-HKDF-SHA512-HMAC-SHA512 Test Vectors", "b8d44a0982b88abe19b724d4bdafba8c90dc93130e0bf4f8062810992326da126fd01db53e40250ca33a3ff302044cb0", "2373e2071c3bb2a6d53ece57830d56f8080189816803c22375d6a4a514f9d161b64d0f05b97735b98b348f9b33cc2e30", "5a835d52714f30d2ef539268b89df9558628400063dfa0e41eb979066f4caf409bbf7aab3ddddea13f1b070a1827d3d4", "c883ee5b08cf7ba122038c279459ab1a730f85f2d624a02732d519faab56a498e773a8dec6c447ed02d5c00303a18bc4", "7f806ae56ea3e49a8b16ffee528086489418913641f529d50ff92aa456ad4648e522f9540b403bff6bd94ee1adc95c7d1b2666f7ba6f9c10748bc7bfb4181d27", "8daa262decb79cceda4421f4f8dacf22ec027c08e036f071beea563c8e00813a29807963ff9d7d6bbff48dd5bdcdd9ca9fd7ffc272b162258d981913f7253dcb", "31e0075a823b9269af5769d71ef3b2f5001cbfe044584fe8551124a217dad078415630bf3eda16b5a38341d418a6d72b3960f818a0926f0de88784b59d6a694b");
        c("SPAKE2+-P521-SHA512-HKDF-SHA512-HMAC-SHA512 Test Vectors", "009c79bcd7656716314fca5a6e2c5cda7ef86131399438e012a043051e863f60b5aeb3c101731e1505e721580f48535a9b0456b231b9266ae6fff49ee90d25f72f5f", "01632c15f51fcd916cd79e19075f8a69b72b0099922ad62ff8d540b469569f0aa027047aed2b3f242ea0ac4288b4e4db6a4e5946d8ad32b42192c5aa66d9ef8e1b33", "00b69e3bb15df82c9fa0057461334e2c66ab92fc9b8d3662eec81216ef5ddc4a43f19e90dedaa2d72502f69673a115984ffcf88e03a9364b07102114c5602cd93c69", "0056d01c5246fbde964c0493934b7ece89eafd943eb27d357880a2a22022499e249528c5707b1afe8794c8a1d60ceedaeed96dd0dd904ea075f096c9fec5da7de496", "f0f5c903dfa42fe367659656a26058cd984b76a8e91ae4d0fa4c13db149008e2ae57713fb230a627761174fefd263b9c10e9a4b6a3746cde59c5943040c17133", "a8f7ab43f3a800171d3a3fb26d742e1ed236c2d5804ecd328f220a7d245cd2e3bfb6c0526983bff9229c94f70fe64ba9bb5a4d0dc10afcda64a4c96d4c3d81ad", "d1c170e4e55efacb9db8abad286293ebd1dcf24f13973427b9632bbc323e42e447afca2aa7f74f2af3fb5f51684ec543db854b7002cde6799c330b032ba8820a");
        c("SPAKE2+-P256-SHA256-HKDF-SHA256-CMAC-AES-128 Test Vectors", "9aad90c603cf16cec4ee40d81acd7a865130b28cc6d0664ae2e0f406aa47ed61", "872be859cec1e78d191882bd9c2f032af018a25016813788fe8954bfffc58c8e", "9d39a3511a007a7d3fe6af5555cf60301bcda503f2bf6634b2caf9e4fd0743a1", "9c3219841626325c68d89c22fb6c55611e3136442daa8b9b784db7242afff3ed", "d340bc94a03feafd14491e316514ca5f", "2b42d0fe76bcf9ccc208d06d60082f96", "e832094adfc028bf288e49ab902fc208b7eeff084f259da7613c0479869d4fc9");
        c("SPAKE2+-P256-SHA512-HKDF-SHA512-CMAC-AES-128 Test Vectors", "56e0299ac95739b616a973276c1338e3651285345dde2f7faf74c25c0b50eb90", "462fe5b522a17d3d35b27323113bdd252de9cbfdd6f264b35721bf59a9a74f0b", "254dd22780eeb6af2464dd6a2bd026b46a34966d6933607f1be956314f74b0ea", "695beec24305fbd5660bc200228598e7c891fdf60a55df4bdd3a57debc38474a", "0dc514d262e37470eb43e058e0d615f4", "de076589efcd5d96c2ea6061d96772d9", "488a34663d6be5e02590bb8e9ad9ad3e0f580dec41e8b99ed4ae4b734da49287638cac4c9f17fe3c3ae18dda0d6d7f14c17e4640d5a2aaab959efa0cbea4e546");
        b();
    }

    private static void b() {
        d dVar = new d(new g("SPAKE2+-P256-SHA256-HKDF-SHA256-HMAC-SHA256 Test Vectors"), "client", "server", "xxxxxxxxxxxxx", "xxxxxxxxxxxxx".getBytes(), 10000);
        i k10 = dVar.k();
        f fVar = new f(new g("SPAKE2+-P256-SHA256-HKDF-SHA256-HMAC-SHA256 Test Vectors"), "client", "server", "xxxxxxxxxxxxx", "xxxxxxxxxxxxx".getBytes(), 10000);
        b h10 = dVar.h(fVar.k());
        b h11 = fVar.h(k10);
        PrintStream printStream = System.out;
        printStream.println("testVectors ConfirmP: " + h.j(h10.a()).equalsIgnoreCase(h.j(h11.a())));
        PrintStream printStream2 = System.out;
        printStream2.println("testVectors ConfirmV: " + h.j(h10.b()).equalsIgnoreCase(h.j(h11.b())));
        PrintStream printStream3 = System.out;
        printStream3.println("testVectors K_shared: " + h.j(h10.c()).equalsIgnoreCase(h.j(h11.c())));
    }

    private static void c(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        String str9 = str;
        g gVar = new g(str9);
        a aVar = new a(gVar, "client", "server", "xxxxxxxxxxxxx", "xxxxxxxxxxxxx".getBytes(), 10000, gVar, str2, str3, str4);
        g gVar2 = new g(str9);
        b h10 = aVar.h(new b(gVar2, "client", "server", "xxxxxxxxxxxxx", "xxxxxxxxxxxxx".getBytes(), 10000, gVar2, str2, str3, str5).k());
        PrintStream printStream = System.out;
        printStream.println(str9 + " ConfirmP: " + str6.equalsIgnoreCase(h.j(h10.a())));
        PrintStream printStream2 = System.out;
        printStream2.println(str9 + " ConfirmV: " + str7.equalsIgnoreCase(h.j(h10.b())));
        PrintStream printStream3 = System.out;
        printStream3.println(str9 + " K_shared: " + str8.equalsIgnoreCase(h.j(h10.c())));
    }
}

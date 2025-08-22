package com.tplink.security.spake2p.cipher;

public class g implements l {

    /* renamed from: f  reason: collision with root package name */
    private static final int f57490f = 6;

    /* renamed from: a  reason: collision with root package name */
    private final String f57491a;

    /* renamed from: b  reason: collision with root package name */
    private final a f57492b;

    /* renamed from: c  reason: collision with root package name */
    private final m f57493c;

    /* renamed from: d  reason: collision with root package name */
    private final n f57494d;

    /* renamed from: e  reason: collision with root package name */
    private final o f57495e;

    public g(String str) {
        a bVar;
        this.f57491a = str;
        String[] split = str.replace("SPAKE2+-", "").replace(" Test Vectors", "").split("-", 6);
        if (split.length >= 6) {
            String str2 = split[0];
            str2.hashCode();
            char c10 = 65535;
            switch (str2.hashCode()) {
                case -1580621118:
                    if (str2.equals("edwards25519")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 2433027:
                    if (str2.equals("P256")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 2434079:
                    if (str2.equals("P384")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 2435812:
                    if (str2.equals("P521")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 1759249024:
                    if (str2.equals("edwards448")) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    bVar = new b();
                    break;
                case 1:
                    bVar = new d();
                    break;
                case 2:
                    bVar = new e();
                    break;
                case 3:
                    bVar = new f();
                    break;
                case 4:
                    bVar = new c();
                    break;
                default:
                    throw new UnsupportedOperationException(split[0]);
            }
            this.f57492b = bVar;
            this.f57493c = new h(split[1]);
            this.f57494d = new i(split[2], split[3]);
            this.f57495e = new j(split[4], split[5]);
            return;
        }
        throw new IllegalArgumentException("Invalid format for context");
    }

    public m a() {
        return this.f57493c;
    }

    public o b() {
        return this.f57495e;
    }

    public a c() {
        return this.f57492b;
    }

    public n d() {
        return this.f57494d;
    }

    public byte[] getContext() {
        return this.f57491a.getBytes();
    }
}

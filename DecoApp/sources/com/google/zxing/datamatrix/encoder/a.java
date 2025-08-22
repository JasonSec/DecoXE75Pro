package com.google.zxing.datamatrix.encoder;

final class a implements g {
    a() {
    }

    private static char c(char c10, char c11) {
        if (j.g(c10) && j.g(c11)) {
            return (char) (((c10 - '0') * 10) + (c11 - '0') + 130);
        }
        throw new IllegalArgumentException("not digits: " + c10 + c11);
    }

    public void a(h hVar) {
        if (j.a(hVar.e(), hVar.f27099f) >= 2) {
            hVar.s(c(hVar.e().charAt(hVar.f27099f), hVar.e().charAt(hVar.f27099f + 1)));
            hVar.f27099f += 2;
            return;
        }
        char d10 = hVar.d();
        int o10 = j.o(hVar.e(), hVar.f27099f, b());
        if (o10 != b()) {
            if (o10 == 1) {
                hVar.s(230);
                hVar.p(1);
            } else if (o10 == 2) {
                hVar.s(239);
                hVar.p(2);
            } else if (o10 == 3) {
                hVar.s(238);
                hVar.p(3);
            } else if (o10 == 4) {
                hVar.s(240);
                hVar.p(4);
            } else if (o10 == 5) {
                hVar.s(231);
                hVar.p(5);
            } else {
                throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(o10)));
            }
        } else if (j.h(d10)) {
            hVar.s(235);
            hVar.s((char) ((d10 - 128) + 1));
            hVar.f27099f++;
        } else {
            hVar.s((char) (d10 + 1));
            hVar.f27099f++;
        }
    }

    public int b() {
        return 0;
    }
}

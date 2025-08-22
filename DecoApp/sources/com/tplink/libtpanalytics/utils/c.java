package com.tplink.libtpanalytics.utils;

import java.util.Date;
import qc.e;
import vc.b;

public class c {
    public static String a(long j10) {
        return "p" + ((int) (((Math.random() * 9.0d) + 1.0d) * 10000.0d)) + j10;
    }

    public static void b(b bVar, e eVar) {
        bVar.z(eVar.e().l());
        long time = new Date().getTime();
        bVar.A(time);
        bVar.t(a(time));
        String str = "";
        bVar.B(eVar.e().g() == null ? str : com.tplink.libtpanalytics.utils.encrypt.c.g(eVar.e().g().toLowerCase()));
        if (eVar.e().c() != null) {
            str = eVar.e().c();
        }
        bVar.o(str);
        bVar.x(eVar.e().k());
        bVar.v(eVar.e().h());
        bVar.p(eVar.e().e());
        bVar.q(2);
    }
}

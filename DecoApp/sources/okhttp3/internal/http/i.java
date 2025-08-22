package okhttp3.internal.http;

import java.net.Proxy;
import okhttp3.b0;
import okhttp3.v;

public final class i {
    private i() {
    }

    public static String a(b0 b0Var, Proxy.Type type) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b0Var.g());
        sb2.append(' ');
        boolean b10 = b(b0Var, type);
        v k10 = b0Var.k();
        if (b10) {
            sb2.append(k10);
        } else {
            sb2.append(c(k10));
        }
        sb2.append(" HTTP/1.1");
        return sb2.toString();
    }

    private static boolean b(b0 b0Var, Proxy.Type type) {
        return !b0Var.f() && type == Proxy.Type.HTTP;
    }

    public static String c(v vVar) {
        String h10 = vVar.h();
        String j10 = vVar.j();
        if (j10 == null) {
            return h10;
        }
        return h10 + '?' + j10;
    }
}

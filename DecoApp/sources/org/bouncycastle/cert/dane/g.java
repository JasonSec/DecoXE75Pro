package org.bouncycastle.cert.dane;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.operator.o;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.h;

public class g {

    /* renamed from: a  reason: collision with root package name */
    private final o f97940a;

    public g(o oVar) {
        this.f97940a = oVar;
    }

    public f a(String str) throws DANEException {
        byte[] m10 = Strings.m(str.substring(0, str.indexOf(64)));
        try {
            OutputStream outputStream = this.f97940a.getOutputStream();
            outputStream.write(m10);
            outputStream.close();
            byte[] c10 = this.f97940a.c();
            return new f(Strings.c(h.h(c10)) + "._smimecert." + str.substring(str.indexOf(64) + 1));
        } catch (IOException e10) {
            throw new DANEException("Unable to calculate digest string: " + e10.getMessage(), e10);
        }
    }
}

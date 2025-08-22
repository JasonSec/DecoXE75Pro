package org.bouncycastle.cms;

import dp.d;
import java.io.InputStream;
import java.io.OutputStream;
import org.bouncycastle.operator.r;
import org.bouncycastle.operator.s;
import org.bouncycastle.operator.y;

public class z1 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f22240a;

    public z1(s sVar) {
        this.f22240a = sVar;
    }

    public z1(y yVar) {
        this.f22240a = yVar;
    }

    public OutputStream a() {
        return ((r) this.f22240a).c();
    }

    public InputStream b(InputStream inputStream) {
        Object obj = this.f22240a;
        return obj instanceof s ? ((s) obj).b(inputStream) : new d(inputStream, ((y) this.f22240a).getOutputStream());
    }

    public byte[] c() {
        return ((y) this.f22240a).getMac();
    }

    public boolean d() {
        return this.f22240a instanceof r;
    }

    public boolean e() {
        return this.f22240a instanceof y;
    }
}

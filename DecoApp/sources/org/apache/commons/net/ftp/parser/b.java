package org.apache.commons.net.ftp.parser;

import java.text.ParseException;
import java.util.Calendar;
import org.apache.commons.net.ftp.a;
import org.apache.commons.net.ftp.d;

public abstract class b extends o implements a {

    /* renamed from: f  reason: collision with root package name */
    private final f f94930f = new g();

    public b(String str) {
        super(str);
    }

    public b(String str, int i10) {
        super(str, i10);
    }

    public void d(d dVar) {
        if (this.f94930f instanceof a) {
            d l10 = l();
            if (dVar != null) {
                if (dVar.b() == null) {
                    dVar.l(l10.b());
                }
                if (dVar.c() == null) {
                    dVar.n(l10.c());
                }
                ((a) this.f94930f).d(dVar);
                return;
            }
            ((a) this.f94930f).d(l10);
        }
    }

    /* access modifiers changed from: protected */
    public abstract d l();

    public Calendar m(String str) throws ParseException {
        return this.f94930f.a(str);
    }
}

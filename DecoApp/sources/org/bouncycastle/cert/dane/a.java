package org.bouncycastle.cert.dane;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.operator.o;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final e f97920a;

    /* renamed from: b  reason: collision with root package name */
    private final g f97921b;

    public a(e eVar, o oVar) {
        this.f97920a = eVar;
        this.f97921b = new g(oVar);
    }

    public List a(String str) throws DANEException {
        f a10 = this.f97921b.a(str);
        List<b> a11 = this.f97920a.a(a10.a()).a();
        ArrayList arrayList = new ArrayList(a11.size());
        for (b bVar : a11) {
            if (a10.h8(bVar)) {
                arrayList.add(bVar.a());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}

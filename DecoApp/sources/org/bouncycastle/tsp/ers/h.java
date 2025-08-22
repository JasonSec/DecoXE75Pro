package org.bouncycastle.tsp.ers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.operator.o;

public class h extends f {

    /* renamed from: b  reason: collision with root package name */
    protected List<g> f102322b;

    public h(List<g> list) {
        ArrayList arrayList = new ArrayList(list.size());
        this.f102322b = arrayList;
        arrayList.addAll(list);
    }

    public h(g gVar) {
        this.f102322b = Collections.singletonList(gVar);
    }

    public h(g... gVarArr) {
        ArrayList arrayList = new ArrayList(gVarArr.length);
        this.f102322b = arrayList;
        arrayList.addAll(Arrays.asList(gVarArr));
    }

    /* access modifiers changed from: protected */
    public byte[] b(o oVar) {
        List<byte[]> c10 = c(oVar);
        return c10.size() > 1 ? o.f(oVar, c10.iterator()) : c10.get(0);
    }

    public List<byte[]> c(o oVar) {
        return o.a(oVar, this.f102322b);
    }

    public int d() {
        return this.f102322b.size();
    }
}

package org.bouncycastle.mime;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kl.a;

public abstract class m {

    /* renamed from: a  reason: collision with root package name */
    protected final e f100461a;

    protected m(e eVar) {
        this.f100461a = eVar;
    }

    protected static List<String> c(Map<String, String> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (String next : map.keySet()) {
            arrayList.add(next + a.f87086c + map.get(next));
        }
        return arrayList;
    }

    public abstract OutputStream a() throws IOException;

    public e b() {
        return this.f100461a;
    }
}

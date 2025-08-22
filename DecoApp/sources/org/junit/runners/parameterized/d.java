package org.junit.runners.parameterized;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.runners.model.i;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private final String f103467a;

    /* renamed from: b  reason: collision with root package name */
    private final i f103468b;

    /* renamed from: c  reason: collision with root package name */
    private final List<Object> f103469c;

    public d(String str, i iVar, List<Object> list) {
        d(str, "The name is missing.");
        d(iVar, "The test class is missing.");
        d(list, "The parameters are missing.");
        this.f103467a = str;
        this.f103468b = iVar;
        this.f103469c = Collections.unmodifiableList(new ArrayList(list));
    }

    private static void d(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public String a() {
        return this.f103467a;
    }

    public List<Object> b() {
        return this.f103469c;
    }

    public i c() {
        return this.f103468b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f103467a.equals(dVar.f103467a) && this.f103469c.equals(dVar.f103469c) && this.f103468b.equals(dVar.f103468b);
    }

    public int hashCode() {
        return ((((this.f103467a.hashCode() + 14747) * 14747) + this.f103468b.hashCode()) * 14747) + this.f103469c.hashCode();
    }

    public String toString() {
        return this.f103468b.k() + " '" + this.f103467a + "' with parameters " + this.f103469c;
    }
}

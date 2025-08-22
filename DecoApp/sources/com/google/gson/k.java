package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import java.util.Set;

public final class k extends i {

    /* renamed from: a  reason: collision with root package name */
    private final LinkedTreeMap<String, i> f26251a = new LinkedTreeMap<>();

    public void Q(String str, i iVar) {
        LinkedTreeMap<String, i> linkedTreeMap = this.f26251a;
        if (iVar == null) {
            iVar = j.f26250a;
        }
        linkedTreeMap.put(str, iVar);
    }

    public void S(String str, Boolean bool) {
        Q(str, bool == null ? j.f26250a : new m(bool));
    }

    public void T(String str, Character ch2) {
        Q(str, ch2 == null ? j.f26250a : new m(ch2));
    }

    public void V(String str, Number number) {
        Q(str, number == null ? j.f26250a : new m(number));
    }

    public void W(String str, String str2) {
        Q(str, str2 == null ? j.f26250a : new m(str2));
    }

    /* renamed from: X */
    public k b() {
        k kVar = new k();
        for (Map.Entry next : this.f26251a.entrySet()) {
            kVar.Q((String) next.getKey(), ((i) next.getValue()).b());
        }
        return kVar;
    }

    public Set<Map.Entry<String, i>> Y() {
        return this.f26251a.entrySet();
    }

    public i Z(String str) {
        return this.f26251a.get(str);
    }

    public f a0(String str) {
        return (f) this.f26251a.get(str);
    }

    public k b0(String str) {
        return (k) this.f26251a.get(str);
    }

    public m c0(String str) {
        return (m) this.f26251a.get(str);
    }

    public boolean d0(String str) {
        return this.f26251a.containsKey(str);
    }

    public Set<String> e0() {
        return this.f26251a.keySet();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof k) && ((k) obj).f26251a.equals(this.f26251a));
    }

    public i f0(String str) {
        return this.f26251a.remove(str);
    }

    public int hashCode() {
        return this.f26251a.hashCode();
    }

    public int size() {
        return this.f26251a.size();
    }
}

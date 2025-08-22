package androidx.constraintlayout.core.state;

import java.util.HashMap;
import java.util.Set;

public class d {

    /* renamed from: b  reason: collision with root package name */
    private static final d f6411b = new d();

    /* renamed from: a  reason: collision with root package name */
    private HashMap<String, e> f6412a = new HashMap<>();

    public static d c() {
        return f6411b;
    }

    public String a(String str) {
        e eVar = this.f6412a.get(str);
        if (eVar != null) {
            return eVar.g();
        }
        return null;
    }

    public String b(String str) {
        e eVar = this.f6412a.get(str);
        if (eVar != null) {
            return eVar.h();
        }
        return null;
    }

    public long d(String str) {
        e eVar = this.f6412a.get(str);
        if (eVar != null) {
            return eVar.e();
        }
        return Long.MAX_VALUE;
    }

    public Set<String> e() {
        return this.f6412a.keySet();
    }

    public void f(String str, e eVar) {
        this.f6412a.put(str, eVar);
    }

    public void g(String str, int i10) {
        e eVar = this.f6412a.get(str);
        if (eVar != null) {
            eVar.b(i10);
        }
    }

    public void h(String str, int i10) {
        e eVar = this.f6412a.get(str);
        if (eVar != null) {
            eVar.c(i10);
        }
    }

    public void i(String str, e eVar) {
        this.f6412a.remove(str);
    }

    public void j(String str, String str2) {
        e eVar = this.f6412a.get(str);
        if (eVar != null) {
            eVar.f(str2);
        }
    }

    public void k(String str, int i10, int i11) {
        e eVar = this.f6412a.get(str);
        if (eVar != null) {
            eVar.d(i10, i11);
        }
    }

    public void l(String str, float f10) {
        e eVar = this.f6412a.get(str);
        if (eVar != null) {
            eVar.a(f10);
        }
    }
}

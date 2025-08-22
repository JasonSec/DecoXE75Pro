package eq;

import java.util.ArrayList;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<b> f98750a = new ArrayList<>();

    public synchronized void a(b bVar) {
        if (bVar == null) {
            throw new NullPointerException();
        } else if (!this.f98750a.contains(bVar)) {
            this.f98750a.add(bVar);
        }
    }

    public synchronized int b() {
        return this.f98750a.size();
    }

    public synchronized void c(b bVar) {
        this.f98750a.remove(bVar);
    }

    public synchronized void d() {
        this.f98750a.clear();
    }

    public void e() {
        f((Object) null);
    }

    public void f(Object obj) {
        b[] bVarArr;
        synchronized (this) {
            bVarArr = (b[]) this.f98750a.toArray(new b[0]);
        }
        for (int length = bVarArr.length - 1; length >= 0; length--) {
            bVarArr[length].a(this, obj);
        }
    }
}

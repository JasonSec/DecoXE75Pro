package pc;

public class a {

    /* renamed from: b  reason: collision with root package name */
    private static a f67762b;

    /* renamed from: a  reason: collision with root package name */
    private k f67763a;

    public static a a() {
        if (f67762b == null) {
            synchronized (a.class) {
                if (f67762b == null) {
                    f67762b = new a();
                }
            }
        }
        return f67762b;
    }

    public void b(String str) {
        k kVar = this.f67763a;
        if (kVar != null) {
            kVar.j(str);
        }
    }

    public void c(k kVar) {
        if (kVar != null) {
            this.f67763a = kVar;
        }
    }

    public void d() {
        if (this.f67763a != null) {
            this.f67763a = null;
        }
    }
}

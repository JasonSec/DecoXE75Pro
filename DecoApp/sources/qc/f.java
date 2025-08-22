package qc;

public class f {

    /* renamed from: b  reason: collision with root package name */
    private static f f67896b;

    /* renamed from: a  reason: collision with root package name */
    private int f67897a = 0;

    private f() {
    }

    public static f a() {
        if (f67896b == null) {
            synchronized (f.class) {
                if (f67896b == null) {
                    f67896b = new f();
                }
            }
        }
        return f67896b;
    }

    public int b() {
        return this.f67897a;
    }

    public void c() {
        this.f67897a = 0;
    }

    public void d() {
        this.f67897a = (int) (System.currentTimeMillis() / 1000);
    }
}

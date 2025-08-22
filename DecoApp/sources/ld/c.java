package ld;

@Deprecated
public class c<T> {

    /* renamed from: a  reason: collision with root package name */
    private int f67207a;

    /* renamed from: b  reason: collision with root package name */
    private String f67208b;

    /* renamed from: c  reason: collision with root package name */
    private T f67209c;

    public c(int i10, T t10) {
        this.f67207a = i10;
        this.f67209c = t10;
    }

    public c(int i10, String str, T t10) {
        this.f67207a = i10;
        this.f67208b = str;
        this.f67209c = t10;
    }

    public T a() {
        return this.f67209c;
    }

    public int b() {
        return this.f67207a;
    }

    public String c() {
        return this.f67208b;
    }

    public void d(T t10) {
        this.f67209c = t10;
    }

    public void e(int i10) {
        this.f67207a = i10;
    }

    public void f(String str) {
        this.f67208b = str;
    }
}

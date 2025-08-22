package yf;

public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private String f68355a;

    /* renamed from: b  reason: collision with root package name */
    private T f68356b;

    /* renamed from: c  reason: collision with root package name */
    private String f68357c;

    /* renamed from: d  reason: collision with root package name */
    private int f68358d;

    public a(String str, T t10) {
        this.f68358d = 0;
        this.f68355a = str;
        this.f68356b = t10;
    }

    public a(String str, T t10, int i10) {
        this.f68355a = str;
        this.f68356b = t10;
        this.f68358d = i10;
    }

    public a(String str, T t10, String str2) {
        this.f68358d = 0;
        this.f68355a = str;
        this.f68356b = t10;
        this.f68357c = str2;
    }

    public T a() {
        return this.f68356b;
    }

    public String b() {
        return this.f68355a;
    }

    public String c() {
        return this.f68357c;
    }

    public int d() {
        return this.f68358d;
    }

    public void e(T t10) {
        this.f68356b = t10;
    }

    public void f(String str) {
        this.f68355a = str;
    }

    public void g(String str) {
        this.f68357c = str;
    }

    public void h(int i10) {
        this.f68358d = i10;
    }
}

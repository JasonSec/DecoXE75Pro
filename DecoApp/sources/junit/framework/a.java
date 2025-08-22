package junit.framework;

public class a {

    /* renamed from: f  reason: collision with root package name */
    private static final String f92174f = "...";

    /* renamed from: g  reason: collision with root package name */
    private static final String f92175g = "]";

    /* renamed from: h  reason: collision with root package name */
    private static final String f92176h = "[";

    /* renamed from: a  reason: collision with root package name */
    private int f92177a;

    /* renamed from: b  reason: collision with root package name */
    private String f92178b;

    /* renamed from: c  reason: collision with root package name */
    private String f92179c;

    /* renamed from: d  reason: collision with root package name */
    private int f92180d;

    /* renamed from: e  reason: collision with root package name */
    private int f92181e;

    public a(int i10, String str, String str2) {
        this.f92177a = i10;
        this.f92178b = str;
        this.f92179c = str2;
    }

    private boolean a() {
        return this.f92178b.equals(this.f92179c);
    }

    private String c(String str) {
        String str2 = f92176h + str.substring(this.f92180d, (str.length() - this.f92181e) + 1) + f92175g;
        if (this.f92180d > 0) {
            str2 = d() + str2;
        }
        if (this.f92181e <= 0) {
            return str2;
        }
        return str2 + e();
    }

    private String d() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f92180d > this.f92177a ? f92174f : "");
        sb2.append(this.f92178b.substring(Math.max(0, this.f92180d - this.f92177a), this.f92180d));
        return sb2.toString();
    }

    private String e() {
        int min = Math.min((this.f92178b.length() - this.f92181e) + 1 + this.f92177a, this.f92178b.length());
        StringBuilder sb2 = new StringBuilder();
        String str = this.f92178b;
        sb2.append(str.substring((str.length() - this.f92181e) + 1, min));
        sb2.append((this.f92178b.length() - this.f92181e) + 1 < this.f92178b.length() - this.f92177a ? f92174f : "");
        return sb2.toString();
    }

    private void f() {
        this.f92180d = 0;
        int min = Math.min(this.f92178b.length(), this.f92179c.length());
        while (true) {
            int i10 = this.f92180d;
            if (i10 < min && this.f92178b.charAt(i10) == this.f92179c.charAt(this.f92180d)) {
                this.f92180d++;
            } else {
                return;
            }
        }
    }

    private void g() {
        int length = this.f92178b.length() - 1;
        int length2 = this.f92179c.length() - 1;
        while (true) {
            int i10 = this.f92180d;
            if (length2 < i10 || length < i10 || this.f92178b.charAt(length) != this.f92179c.charAt(length2)) {
                this.f92181e = this.f92178b.length() - length;
            } else {
                length2--;
                length--;
            }
        }
        this.f92181e = this.f92178b.length() - length;
    }

    public String b(String str) {
        String str2;
        String str3;
        if (this.f92178b == null || this.f92179c == null || a()) {
            str2 = this.f92178b;
            str3 = this.f92179c;
        } else {
            f();
            g();
            str2 = c(this.f92178b);
            str3 = c(this.f92179c);
        }
        return Assert.format(str, str2, str3);
    }
}

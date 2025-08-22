package ep;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f98739a;

    /* renamed from: b  reason: collision with root package name */
    private String f98740b;

    public a(String str, String str2) {
        this.f98739a = str;
        this.f98740b = str2;
    }

    private int a(String str) {
        if (str == null) {
            return 1;
        }
        return str.hashCode();
    }

    private boolean d(String str, String str2) {
        if (str == str2) {
            return true;
        }
        if (str == null || str2 == null) {
            return false;
        }
        return str.equals(str2);
    }

    public String b() {
        return this.f98739a;
    }

    public String c() {
        return this.f98740b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return aVar == this || (d(this.f98739a, aVar.f98739a) && d(this.f98740b, aVar.f98740b));
    }

    public int hashCode() {
        return a(this.f98739a) + (a(this.f98740b) * 31);
    }
}

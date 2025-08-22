package sb;

import com.amazon.identity.auth.device.datastore.a;
import java.util.Arrays;

public class d {

    /* renamed from: a  reason: collision with root package name */
    public String f51916a;

    /* renamed from: b  reason: collision with root package name */
    public String f51917b;

    /* renamed from: c  reason: collision with root package name */
    public Object[] f51918c;

    private d() {
    }

    public static d b(String str, String str2, Object[] objArr) {
        d dVar = new d();
        dVar.f51916a = str;
        dVar.f51917b = str2;
        dVar.f51918c = objArr;
        return dVar;
    }

    public String a() {
        return this.f51916a + a.f17691i + this.f51917b + a.f17691i + Arrays.toString(this.f51918c);
    }
}

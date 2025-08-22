package jcifs.dcerpc;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import jcifs.dcerpc.msrpc.t;
import jcifs.dcerpc.msrpc.u;
import jcifs.dcerpc.msrpc.v;
import jcifs.dcerpc.msrpc.w;

public class b {

    /* renamed from: h  reason: collision with root package name */
    private static final Map<String, String> f90679h;

    /* renamed from: a  reason: collision with root package name */
    private String f90680a;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, Object> f90681b = null;

    /* renamed from: c  reason: collision with root package name */
    private String f90682c;

    /* renamed from: d  reason: collision with root package name */
    private String f90683d = null;

    /* renamed from: e  reason: collision with root package name */
    private i f90684e = null;

    /* renamed from: f  reason: collision with root package name */
    private int f90685f;

    /* renamed from: g  reason: collision with root package name */
    private int f90686g;

    static {
        HashMap hashMap = new HashMap();
        f90679h = hashMap;
        hashMap.put("srvsvc", w.a());
        hashMap.put("lsarpc", t.a());
        hashMap.put("samr", v.a());
        hashMap.put("netdfs", u.a());
        hashMap.put("netlogon", "12345678-1234-abcd-ef00-01234567cffb:1.0");
        hashMap.put("wkssvc", "6BFFD098-A112-3610-9833-46C3F87E345A:1.0");
        hashMap.put("samr", "12345778-1234-ABCD-EF00-0123456789AC:1.0");
    }

    b(String str, String str2) {
        this.f90680a = str;
        this.f90682c = str2;
    }

    public static void a(String str, String str2) {
        f90679h.put(str, str2);
    }

    public String b() {
        return this.f90683d;
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return this.f90685f;
    }

    /* access modifiers changed from: package-private */
    public int d() {
        return this.f90686g;
    }

    /* access modifiers changed from: package-private */
    public Object e(String str) {
        if (str.equals("endpoint")) {
            return this.f90683d;
        }
        Map<String, Object> map = this.f90681b;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public Map<String, Object> f() {
        return this.f90681b;
    }

    public String g() {
        return this.f90680a;
    }

    public String h() {
        return this.f90682c;
    }

    /* access modifiers changed from: package-private */
    public i i() {
        return this.f90684e;
    }

    /* access modifiers changed from: package-private */
    public void j(String str, Object obj) throws DcerpcException {
        String str2;
        if (str.equals("endpoint")) {
            String obj2 = obj.toString();
            this.f90683d = obj2;
            String lowerCase = obj2.toLowerCase(Locale.ENGLISH);
            if (!lowerCase.startsWith("\\pipe\\") || (str2 = f90679h.get(lowerCase.substring(6))) == null) {
                throw new DcerpcException("Bad endpoint: " + this.f90683d);
            }
            int indexOf = str2.indexOf(58);
            int i10 = indexOf + 1;
            int indexOf2 = str2.indexOf(46, i10);
            this.f90684e = new i(str2.substring(0, indexOf));
            this.f90685f = Integer.parseInt(str2.substring(i10, indexOf2));
            this.f90686g = Integer.parseInt(str2.substring(indexOf2 + 1));
            return;
        }
        if (this.f90681b == null) {
            this.f90681b = new HashMap();
        }
        this.f90681b.put(str, obj);
    }

    public String toString() {
        String str = this.f90680a + ":" + this.f90682c + "[" + this.f90683d;
        Map<String, Object> map = this.f90681b;
        if (map != null) {
            for (Map.Entry next : map.entrySet()) {
                str = str + AppInfo.f17638o + ((String) next.getKey()) + "=" + next.getValue();
            }
        }
        return str + "]";
    }
}

package i5;

import android.text.TextUtils;
import com.tplink.apps.data.iot.client.model.network.WirelessEncryption;
import java.util.Iterator;
import java.util.List;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private String f33199a;

    /* renamed from: b  reason: collision with root package name */
    private String f33200b;
    @WirelessEncryption

    /* renamed from: c  reason: collision with root package name */
    private String f33201c;

    /* renamed from: d  reason: collision with root package name */
    private String f33202d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f33203e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f33204f;

    public b(String str, String str2, String str3, String str4, boolean z10, boolean z11) {
        this.f33199a = str;
        this.f33200b = str2;
        this.f33201c = str3;
        this.f33202d = str4;
        this.f33203e = z10;
        this.f33204f = z11;
    }

    public static boolean a(String str) {
        return "none".equals(str) || "wpa2+wpa".equals(str) || "wpa2".equals(str) || "wpa3+wpa2".equals(str) || "wpa3".equals(str);
    }

    private static boolean b(List<b> list, boolean z10, boolean z11, boolean z12, boolean z13) {
        Iterator<b> it2 = list.iterator();
        Boolean bool = null;
        while (true) {
            boolean z14 = true;
            if (!it2.hasNext()) {
                break;
            }
            b next = it2.next();
            if (next.f33203e) {
                boolean n10 = next.n(z10, z11, z12, z13);
                if (bool == null) {
                    bool = Boolean.valueOf(n10);
                } else {
                    if (!bool.booleanValue() || !n10) {
                        z14 = false;
                    }
                    bool = Boolean.valueOf(z14);
                }
            }
        }
        return bool != null && bool.booleanValue();
    }

    public static boolean g(List<b> list) {
        for (b next : list) {
            if ("NETWORK_MAIN".equals(next.f33202d)) {
                return next.f33203e && next.f33204f;
            }
        }
        return true;
    }

    public static boolean h(List<b> list) {
        for (b next : list) {
            if ("NETWORK_MAIN".equals(next.f33202d)) {
                return TextUtils.isEmpty(next.f33200b);
            }
        }
        return false;
    }

    public static boolean i(List<b> list) {
        for (b next : list) {
            if ("NETWORK_MAIN".equals(next.f33202d)) {
                return a(next.f33201c);
            }
        }
        return false;
    }

    public static boolean k(List<b> list, boolean z10) {
        for (b n10 : list) {
            if (n10.n(true, true, true, z10)) {
                return true;
            }
        }
        return false;
    }

    public static boolean l(List<b> list, boolean z10) {
        return o(list) ? !g(list) : b(list, false, true, true, z10);
    }

    public static boolean m(List<b> list, boolean z10) {
        for (b n10 : list) {
            if (n10.n(true, false, true, z10)) {
                return true;
            }
        }
        return false;
    }

    public static boolean o(List<b> list) {
        for (b next : list) {
            boolean equals = "NETWORK_MAIN".equals(next.f33202d);
            boolean z10 = next.f33203e;
            if (equals) {
                if (!z10) {
                    return false;
                }
            } else if (z10) {
                return false;
            }
        }
        return true;
    }

    public static boolean u(List<b> list, boolean z10) {
        return o(list) ? !i(list) : b(list, true, true, false, z10);
    }

    public static boolean v(List<b> list, boolean z10) {
        return o(list) ? !h(list) : b(list, true, false, true, z10);
    }

    public String c() {
        return this.f33201c;
    }

    public String d() {
        return this.f33202d;
    }

    public String e() {
        return this.f33200b;
    }

    public String f() {
        return this.f33199a;
    }

    public boolean j() {
        return this.f33204f;
    }

    public boolean n(boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = this.f33203e && z10 == this.f33204f && z11 == (TextUtils.isEmpty(this.f33200b) ^ true);
        return z13 ? z14 : z14 && z12 == a(this.f33201c);
    }

    public void p(boolean z10) {
        this.f33204f = z10;
    }

    public void q(String str) {
        this.f33201c = str;
    }

    public void r(String str) {
        this.f33202d = str;
    }

    public void s(String str) {
        this.f33200b = str;
    }

    public void t(String str) {
        this.f33199a = str;
    }
}

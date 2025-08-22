package jl;

import com.alibaba.android.arouter.utils.b;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public int f87025a;

    /* renamed from: b  reason: collision with root package name */
    public int f87026b;

    public e(int i10, int i11) {
        this.f87025a = i10;
        this.f87026b = i11;
    }

    public e(String str) {
        if (str.startsWith("HTTP/") && str.length() > 7) {
            int parseInt = Integer.parseInt(str.substring(str.indexOf(47) + 1, str.indexOf(47) + 2));
            int parseInt2 = Integer.parseInt(str.substring(str.indexOf(47) + 3, str.indexOf(47) + 4));
            this.f87025a = parseInt;
            this.f87026b = parseInt2;
        }
    }

    public String toString() {
        return "HTTP/" + this.f87025a + b.f17338h + this.f87026b;
    }
}

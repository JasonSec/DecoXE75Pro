package la;

import androidx.collection.a;
import com.tplink.tmp.business.v3.b;
import com.tplink.tmp.client.e;
import com.tplink.tmp.transport.ble.g;
import java.util.Map;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<String, e> f48666a = new a();

    /* renamed from: b  reason: collision with root package name */
    public static final String f48667b = "00008926-0000-1000-8000-00805f9b34fb";

    /* renamed from: c  reason: collision with root package name */
    public static final String f48668c = "00008882-0000-1000-8000-00805f9b34fb";

    /* renamed from: d  reason: collision with root package name */
    public static final String f48669d = "00008883-0000-1000-8000-00805f9b34fb";

    /* renamed from: e  reason: collision with root package name */
    public static final int f48670e = 200;

    private d() {
    }

    private static g a(String str) {
        return new g(str, "00008926-0000-1000-8000-00805f9b34fb", "00008882-0000-1000-8000-00805f9b34fb", "00008883-0000-1000-8000-00805f9b34fb", 200);
    }

    public static void b(String str) {
        if (str != null) {
            Map<String, e> map = f48666a;
            e eVar = map.get(str);
            if (eVar != null) {
                eVar.e();
            }
            map.remove(str);
        }
    }

    private static e c(String str) {
        e c10 = new e.b().e(b.b()).g(com.tplink.tmp.v1.d.b()).j(a(str)).i(bf.b.b()).c();
        f48666a.put(str, c10);
        return c10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
        r0 = f48666a.get(r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.tplink.tmp.client.e d(java.lang.String r1) {
        /*
            if (r1 == 0) goto L_0x000d
            java.util.Map<java.lang.String, com.tplink.tmp.client.e> r0 = f48666a
            java.lang.Object r0 = r0.get(r1)
            com.tplink.tmp.client.e r0 = (com.tplink.tmp.client.e) r0
            if (r0 == 0) goto L_0x000d
            return r0
        L_0x000d:
            com.tplink.tmp.client.e r1 = c(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: la.d.d(java.lang.String):com.tplink.tmp.client.e");
    }
}

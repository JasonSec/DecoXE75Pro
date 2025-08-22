package e5;

import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import g5.d;
import java.util.ArrayList;
import java.util.List;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private List<d> f33093a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private List<g5.a> f33094b = new ArrayList();

    public List<g5.a> a() {
        return this.f33094b;
    }

    public d b(EnumIotModuleType enumIotModuleType) {
        for (d next : this.f33093a) {
            if (next.d() == enumIotModuleType) {
                return next;
            }
        }
        return null;
    }

    public List<d> c() {
        return this.f33093a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000a, code lost:
        r0 = r0.c();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean d() {
        /*
            r2 = this;
            com.tplink.apps.data.iot.client.model.EnumIotModuleType r0 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.TAPO
            g5.d r0 = r2.b(r0)
            r1 = 0
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            g5.b r0 = r0.c()
            if (r0 != 0) goto L_0x0011
            return r1
        L_0x0011:
            boolean r0 = r0.e()
            if (r0 == 0) goto L_0x0019
            r0 = 1
            return r0
        L_0x0019:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.a.d():boolean");
    }

    public void e(List<g5.a> list) {
        this.f33094b = list;
    }

    public void f(List<d> list) {
        this.f33093a = list;
    }
}

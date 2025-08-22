package com.tplink.tpble;

import android.app.Application;
import android.bluetooth.BluetoothDevice;
import java.util.List;

public class z {

    /* renamed from: a  reason: collision with root package name */
    private t f58208a;

    private static class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final z f58209a = new z();

        private a() {
        }
    }

    public static z d() {
        return a.f58209a;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r1 = ((com.tplink.tpble.l) r1.get(0)).a();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ java.lang.String e(java.util.List r1) throws java.lang.Exception {
        /*
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L_0x001e
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            com.tplink.tpble.l r1 = (com.tplink.tpble.l) r1
            android.bluetooth.BluetoothDevice r1 = r1.a()
            if (r1 == 0) goto L_0x001e
            java.lang.String r0 = r1.getAddress()
            if (r0 == 0) goto L_0x001e
            java.lang.String r1 = r1.getAddress()
            return r1
        L_0x001e:
            java.lang.String r1 = ""
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpble.z.e(java.util.List):java.lang.String");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ l f(List list) throws Exception {
        return !list.isEmpty() ? (l) list.get(0) : new l(-1, (BluetoothDevice) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g() throws Exception {
        this.f58208a = null;
    }

    public io.reactivex.z<String> h(Application application, u uVar) {
        return j(application, uVar).map(new y());
    }

    public io.reactivex.z<l> i(Application application, u uVar) {
        return j(application, uVar).map(new w());
    }

    public io.reactivex.z<List<l>> j(Application application, u uVar) {
        k();
        t tVar = new t(application, uVar);
        this.f58208a = tVar;
        return tVar.A().doFinally(new x(this));
    }

    public void k() {
        t tVar = this.f58208a;
        if (tVar != null) {
            tVar.B();
            this.f58208a = null;
        }
    }
}

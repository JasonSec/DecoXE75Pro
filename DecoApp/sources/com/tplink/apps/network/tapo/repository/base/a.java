package com.tplink.apps.network.tapo.repository.base;

import androidx.annotation.NonNull;
import com.tplink.apps.network.tapo.TPIoTDeviceContext;
import java.util.HashMap;
import java.util.Map;

public class a implements f {

    /* renamed from: b  reason: collision with root package name */
    private static final b f44790b = new b();

    /* renamed from: a  reason: collision with root package name */
    private e f44791a = new e();

    static class b {

        /* renamed from: a  reason: collision with root package name */
        private Map<TPIoTDeviceContext, a> f44792a;

        private b() {
            this.f44792a = new HashMap();
        }

        /* access modifiers changed from: package-private */
        public void a(TPIoTDeviceContext tPIoTDeviceContext) {
            a remove;
            if (tPIoTDeviceContext != null && (remove = this.f44792a.remove(tPIoTDeviceContext)) != null) {
                remove.e();
            }
        }

        /* access modifiers changed from: package-private */
        public a b(TPIoTDeviceContext tPIoTDeviceContext) {
            a aVar = this.f44792a.get(tPIoTDeviceContext);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f44792a.put(tPIoTDeviceContext, aVar2);
            return aVar2;
        }
    }

    public static void c(TPIoTDeviceContext tPIoTDeviceContext) {
        f44790b.a(tPIoTDeviceContext);
    }

    public static a d(TPIoTDeviceContext tPIoTDeviceContext) {
        return f44790b.b(tPIoTDeviceContext);
    }

    /* access modifiers changed from: private */
    public void e() {
        this.f44791a.a();
    }

    @NonNull
    public e a() {
        return this.f44791a;
    }
}

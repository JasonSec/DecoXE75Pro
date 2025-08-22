package com.tplink.nbu.base;

import com.tplink.nbu.AbstractNbuCloudRepository;
import com.tplink.nbu.https.u;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Map<AbstractNbuCloudRepository, u> f57363a;

    private static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public static final a f57364a = new a();

        private b() {
        }
    }

    private a() {
        this.f57363a = new ConcurrentHashMap();
    }

    public static a a() {
        return b.f57364a;
    }

    public Map<AbstractNbuCloudRepository, u> b() {
        return this.f57363a;
    }

    public void c(AbstractNbuCloudRepository abstractNbuCloudRepository) {
        this.f57363a.remove(abstractNbuCloudRepository);
    }

    public void d(Map<AbstractNbuCloudRepository, u> map) {
        this.f57363a.putAll(map);
    }

    public void e(AbstractNbuCloudRepository abstractNbuCloudRepository, u uVar) {
        this.f57363a.put(abstractNbuCloudRepository, uVar);
    }
}

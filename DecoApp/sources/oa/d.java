package oa;

import android.app.Application;
import android.text.TextUtils;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class d implements a {

    /* renamed from: d  reason: collision with root package name */
    private static final Map<String, ExecutorService> f49496d = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    private List<ScheduledExecutorService> f49497a;

    /* renamed from: b  reason: collision with root package name */
    private final a f49498b;

    /* renamed from: c  reason: collision with root package name */
    private final b f49499c;

    public interface a {
        void a(Throwable th2);

        void b(DeviceContext deviceContext);
    }

    public d(a aVar, b bVar) {
        this.f49498b = aVar;
        this.f49499c = bVar;
    }

    private static ExecutorService c(String str) {
        td.a.c("Retrieving executor: " + str);
        Map<String, ExecutorService> map = f49496d;
        ExecutorService executorService = map.get(str);
        if (executorService == null) {
            return null;
        }
        if (!executorService.isShutdown() && !executorService.isTerminated()) {
            return executorService;
        }
        map.remove(str);
        return null;
    }

    public static ScheduledExecutorService e(String str) {
        if (!TextUtils.isEmpty(str)) {
            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) c(str);
            if (scheduledExecutorService != null) {
                return scheduledExecutorService;
            }
            ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
            Map<String, ExecutorService> map = f49496d;
            if (map.containsKey(str)) {
                ExecutorService executorService = map.get(str);
                if (!executorService.isShutdown() || !executorService.isTerminated()) {
                    throw new IllegalStateException("Executor service already exists");
                }
            }
            td.a.c("Registering executor: " + str);
            map.put(str, newSingleThreadScheduledExecutor);
            return newSingleThreadScheduledExecutor;
        }
        throw new IllegalArgumentException("key is required");
    }

    private void g(b bVar) {
        ScheduledExecutorService e10 = e("sdk.discovery.AdLprOMiGeqpeDJoypNdcPBVDjhybNpy");
        this.f49497a.add(e10);
        e10.scheduleWithFixedDelay(bVar, 0, 100, TimeUnit.MILLISECONDS);
    }

    public void a(DeviceContext deviceContext) {
        a aVar = this.f49498b;
        if (aVar != null) {
            aVar.b(deviceContext);
        }
    }

    public void b(Throwable th2) {
        a aVar = this.f49498b;
        if (aVar != null) {
            aVar.a(th2);
        }
    }

    public boolean d() {
        List<ScheduledExecutorService> list = this.f49497a;
        return list != null && !list.isEmpty();
    }

    public void f() {
        if (this.f49499c.l0() != null && !this.f49499c.l0().isEmpty()) {
            la.d.b(this.f49499c.l0());
        }
    }

    public void h(Application application) {
        if (this.f49497a == null) {
            this.f49497a = new ArrayList();
        }
        b W1 = this.f49499c.W1(application);
        c F2 = W1.F2();
        F2.f(this);
        W1.E0(F2);
        g(W1);
    }

    public void i(Application application, String str, String str2) {
        if (this.f49497a == null) {
            this.f49497a = new ArrayList();
        }
        this.f49499c.N2(str2);
        this.f49499c.J2(str);
        b W1 = this.f49499c.W1(application);
        c F2 = W1.F2();
        F2.f(this);
        W1.E0(F2);
        ScheduledExecutorService e10 = e("sdk.discovery.AdLprOMiGeqpeDJoypNdcPBVDjhybNpy");
        this.f49497a.add(e10);
        e10.execute(W1);
    }

    public void j() {
        List<ScheduledExecutorService> list = this.f49497a;
        if (list != null && !list.isEmpty()) {
            for (ScheduledExecutorService shutdownNow : this.f49497a) {
                shutdownNow.shutdownNow();
            }
            this.f49497a = null;
        }
    }
}

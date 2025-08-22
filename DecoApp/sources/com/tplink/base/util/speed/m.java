package com.tplink.base.util.speed;

import android.content.Context;
import android.location.Location;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.CoroutineLiveDataKt;
import com.tplink.base.entity.ping.PingResult;
import com.tplink.base.entity.speed.SpeedTestServer;
import com.tplink.base.lib.model.SpeedTestError;
import com.tplink.base.lib.model.SpeedTestMode;
import com.tplink.base.lib.model.UploadStorageType;
import com.tplink.base.util.c0;
import com.tplink.base.util.q;
import com.tplink.base.util.r;
import com.tplink.base.util.v;
import com.tplink.base.util.z;
import com.tplink.cloud.bean.tool.result.ConnectionIpInfoResult;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class m {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static final String f45448a = "m";

    /* renamed from: b  reason: collision with root package name */
    private static final String f45449b = "http://";

    /* renamed from: c  reason: collision with root package name */
    private static final String f45450c = "servers.xml";

    /* renamed from: d  reason: collision with root package name */
    private static final float f45451d = 1000.0f;

    /* renamed from: e  reason: collision with root package name */
    private static final float f45452e = 1000.0f;

    /* renamed from: f  reason: collision with root package name */
    private static final float f45453f = 30.0f;

    /* renamed from: g  reason: collision with root package name */
    private static final int f45454g = 30000;

    /* renamed from: h  reason: collision with root package name */
    private static final int f45455h = 25000000;

    /* renamed from: i  reason: collision with root package name */
    private static final int f45456i = 130;

    /* renamed from: j  reason: collision with root package name */
    private static final int f45457j = 500;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public static boolean f45458k = false;

    /* renamed from: l  reason: collision with root package name */
    private static Map<Long, List<Float>> f45459l = new ConcurrentHashMap();

    /* renamed from: m  reason: collision with root package name */
    private static Map<Long, List<Float>> f45460m = new ConcurrentHashMap();

    /* renamed from: n  reason: collision with root package name */
    private static Map<Long, Float> f45461n = new ConcurrentHashMap();

    /* renamed from: o  reason: collision with root package name */
    private static ExecutorService f45462o;

    /* renamed from: p  reason: collision with root package name */
    private static AtomicInteger f45463p = new AtomicInteger(0);
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public static AtomicInteger f45464q = new AtomicInteger(0);

    /* renamed from: r  reason: collision with root package name */
    private static AtomicInteger f45465r = new AtomicInteger(0);

    /* renamed from: s  reason: collision with root package name */
    private static AtomicInteger f45466s = new AtomicInteger(0);

    /* renamed from: t  reason: collision with root package name */
    private static AtomicInteger f45467t = new AtomicInteger(0);

    /* renamed from: u  reason: collision with root package name */
    private static AtomicBoolean f45468u = new AtomicBoolean(false);

    class a implements j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j f45469a;

        a(j jVar) {
            this.f45469a = jVar;
        }

        public void a(Set<SpeedTestServer> set) {
            this.f45469a.a(set);
        }
    }

    class b implements j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f45470a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f45471b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ h f45472c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ ConnectionIpInfoResult f45473d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ j f45474e;

        class a implements j {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Set f45475a;

            a(Set set) {
                this.f45475a = set;
            }

            public void a(Set<SpeedTestServer> set) {
                this.f45475a.addAll(set);
                String m10 = m.f45448a;
                td.a.l(m10, "get all servers:" + System.currentTimeMillis());
                Iterator it2 = this.f45475a.iterator();
                if (it2.hasNext()) {
                    b.this.f45472c.a((SpeedTestServer) it2.next());
                } else {
                    b.this.f45472c.a((SpeedTestServer) null);
                }
            }
        }

        /* renamed from: com.tplink.base.util.speed.m$b$b  reason: collision with other inner class name */
        class C0395b implements i {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Set f45477a;

            C0395b(Set set) {
                this.f45477a = set;
            }

            /* access modifiers changed from: private */
            public static /* synthetic */ int d(SpeedTestServer speedTestServer, SpeedTestServer speedTestServer2) {
                int sponsorWeight = speedTestServer2.getSponsorWeight() - speedTestServer.getSponsorWeight();
                if (sponsorWeight != 0) {
                    return sponsorWeight;
                }
                double doubleValue = speedTestServer.getDistance().doubleValue() - speedTestServer2.getDistance().doubleValue();
                return doubleValue == 0.0d ? speedTestServer.getId().compareTo(speedTestServer2.getId()) : doubleValue < 0.0d ? -1 : 1;
            }

            public void a(Set<SpeedTestServer> set) {
                for (SpeedTestServer next : set) {
                    Double distance = next.getDistance();
                    if (distance != null && distance.doubleValue() <= 30.0d) {
                        if (!TextUtils.isEmpty(b.this.f45473d.getRegion()) && b.this.f45473d.getRegion().equals(next.getCountry())) {
                            next.setSponsorWeight(next.getSponsorWeight() + 1);
                        }
                        if (!TextUtils.isEmpty(b.this.f45473d.getTelecomCarrier()) && !b.this.f45473d.getTelecomCarrier().equals("{}")) {
                            SpeedTestServer unused = m.X(next, b.this.f45473d.getTelecomCarrier());
                        }
                    }
                }
                TreeSet treeSet = new TreeSet(new n());
                treeSet.addAll(set);
                b.this.f45474e.a(treeSet);
                int min = Math.min(treeSet.size(), 5);
                HashSet hashSet = new HashSet();
                Iterator it2 = treeSet.iterator();
                while (it2.hasNext() && min > 0) {
                    hashSet.add((SpeedTestServer) it2.next());
                    min--;
                }
                b bVar = b.this;
                if (!m.y(hashSet, bVar.f45472c, treeSet, bVar.f45474e).get()) {
                    Iterator it3 = treeSet.iterator();
                    if (it3.hasNext()) {
                        td.a.l(m.f45448a, "get location nearest server:" + (System.currentTimeMillis() - b.this.f45470a));
                        b.this.f45472c.a((SpeedTestServer) it3.next());
                        return;
                    }
                    Iterator it4 = this.f45477a.iterator();
                    if (it4.hasNext()) {
                        td.a.l(m.f45448a, "get accessible first server with location:" + (System.currentTimeMillis() - b.this.f45470a));
                        b.this.f45472c.a((SpeedTestServer) it4.next());
                    }
                }
            }

            public void b(Exception exc) {
                Set<SpeedTestServer> F = m.F(this.f45477a);
                Iterator<SpeedTestServer> it2 = F.iterator();
                if (it2.hasNext()) {
                    SpeedTestServer next = it2.next();
                    if (next.getPingDelay().floatValue() != 1000.0f) {
                        String m10 = m.f45448a;
                        td.a.l(m10, "get least ping delay server:" + (System.currentTimeMillis() - b.this.f45470a));
                        b.this.f45472c.a(next);
                        b.this.f45474e.a(F);
                        return;
                    }
                }
                Iterator it3 = this.f45477a.iterator();
                if (it3.hasNext()) {
                    String m11 = m.f45448a;
                    td.a.l(m11, "get accessible first server without location:" + (System.currentTimeMillis() - b.this.f45470a));
                    b.this.f45472c.a((SpeedTestServer) it3.next());
                    b.this.f45474e.a(this.f45477a);
                }
            }
        }

        b(long j10, Context context, h hVar, ConnectionIpInfoResult connectionIpInfoResult, j jVar) {
            this.f45470a = j10;
            this.f45471b = context;
            this.f45472c = hVar;
            this.f45473d = connectionIpInfoResult;
            this.f45474e = jVar;
        }

        public void a(Set<SpeedTestServer> set) {
            String m10 = m.f45448a;
            td.a.l(m10, "get access servers:" + (System.currentTimeMillis() - this.f45470a));
            if (set.isEmpty()) {
                m.C(this.f45471b, new a(new HashSet()));
            }
            m.D(this.f45471b, this.f45473d, set, new C0395b(set));
        }
    }

    class c implements eb.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.tplink.base.lib.e f45479a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f45480b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f45481c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ o f45482d;

        c(com.tplink.base.lib.e eVar, String str, int i10, o oVar) {
            this.f45479a = eVar;
            this.f45480b = str;
            this.f45481c = i10;
            this.f45482d = oVar;
        }

        public void a(com.tplink.base.lib.d dVar) {
            String m10 = m.f45448a;
            td.a.l(m10, "thread -> " + Thread.currentThread().getId() + " download complete.");
            m.Y(this.f45479a, this.f45480b, dVar, this.f45481c, this.f45482d);
        }

        public void b(com.tplink.base.lib.d dVar) {
            m.Z(this.f45479a, dVar, this.f45482d);
        }
    }

    class d implements v.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CountDownLatch f45483a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SpeedTestServer f45484b;

        d(CountDownLatch countDownLatch, SpeedTestServer speedTestServer) {
            this.f45483a = countDownLatch;
            this.f45484b = speedTestServer;
        }

        public void a(PingResult pingResult) {
            if (m.f45458k) {
                v.m(this);
                while (this.f45483a.getCount() != 0) {
                    this.f45483a.countDown();
                }
            }
        }

        public void b(PingResult[] pingResultArr) {
            float f10 = 0.0f;
            int i10 = 0;
            for (PingResult rtt : pingResultArr) {
                Float rtt2 = rtt.getRtt();
                if (rtt2 != null && rtt2.floatValue() > 0.0f) {
                    f10 += rtt2.floatValue();
                    i10++;
                }
            }
            this.f45484b.setPingDelay(Float.valueOf((f10 == 0.0f || i10 == 0) ? 1000.0f : f10 / ((float) i10)));
            this.f45483a.countDown();
        }
    }

    class e implements eb.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.tplink.base.lib.e f45485a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ o f45486b;

        e(com.tplink.base.lib.e eVar, o oVar) {
            this.f45485a = eVar;
            this.f45486b = oVar;
        }

        public void a(com.tplink.base.lib.d dVar) {
        }

        public void b(SpeedTestError speedTestError, String str) {
            String m10 = m.f45448a;
            td.a.l(m10, str + speedTestError.name() + speedTestError.toString());
            td.a.g(m.f45448a, speedTestError.name());
            m.g0(this.f45485a);
            if (m.f45464q.decrementAndGet() == 0) {
                this.f45486b.onError(str);
            }
        }

        public void c(float f10, com.tplink.base.lib.d dVar) {
        }
    }

    class f implements eb.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.tplink.base.lib.e f45487a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f45488b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f45489c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ o f45490d;

        f(com.tplink.base.lib.e eVar, String str, int i10, o oVar) {
            this.f45487a = eVar;
            this.f45488b = str;
            this.f45489c = i10;
            this.f45490d = oVar;
        }

        public void a(com.tplink.base.lib.d dVar) {
            String m10 = m.f45448a;
            td.a.l(m10, "thread -> " + Thread.currentThread().getId() + " upload complete.");
            m.Y(this.f45487a, this.f45488b, dVar, this.f45489c, this.f45490d);
        }

        public void b(com.tplink.base.lib.d dVar) {
            m.Z(this.f45487a, dVar, this.f45490d);
        }
    }

    class g extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CountDownLatch f45491a;

        g(CountDownLatch countDownLatch) {
            this.f45491a = countDownLatch;
        }

        public void run() {
            if (this.f45491a != null) {
                while (this.f45491a.getCount() > 0) {
                    this.f45491a.countDown();
                }
            }
        }
    }

    public interface h {
        void a(SpeedTestServer speedTestServer);
    }

    public interface i {
        void a(Set<SpeedTestServer> set);

        void b(Exception exc);
    }

    public interface j {
        void a(Set<SpeedTestServer> set);
    }

    private static float A(SpeedTestMode speedTestMode) {
        float f10 = 0.0f;
        if (speedTestMode.equals(SpeedTestMode.UPLOAD)) {
            for (List next : f45459l.values()) {
                if (next != null) {
                    synchronized (next) {
                        if (!next.isEmpty()) {
                            f10 += ((Float) next.get(next.size() - 1)).floatValue();
                        }
                    }
                }
            }
        } else {
            for (List next2 : f45460m.values()) {
                if (next2 != null) {
                    synchronized (next2) {
                        if (!next2.isEmpty()) {
                            f10 += ((Float) next2.get(next2.size() - 1)).floatValue();
                        }
                    }
                }
            }
        }
        return new BigDecimal((double) f10).setScale(2, 4).floatValue();
    }

    private static String B(String str) {
        int indexOf = str.indexOf(58);
        return indexOf == -1 ? str : str.substring(0, indexOf);
    }

    public static void C(Context context, j jVar) {
        new Thread(new l(jVar, context)).start();
    }

    public static void D(Context context, ConnectionIpInfoResult connectionIpInfoResult, @NonNull Set<SpeedTestServer> set, @NonNull i iVar) {
        TreeSet treeSet = new TreeSet(new g());
        Location b10 = r.b(context);
        if (b10 != null) {
            c0(set, b10);
        } else if (connectionIpInfoResult == null || connectionIpInfoResult.getLatitude() == null || connectionIpInfoResult.getLongitude() == null) {
            iVar.b(new Exception("Request Lat and Lon Failed"));
            return;
        } else {
            d0(set, connectionIpInfoResult);
        }
        treeSet.addAll(set);
        iVar.a(treeSet);
    }

    public static void E(Context context, @NonNull Set<SpeedTestServer> set, @NonNull i iVar) {
        TreeSet treeSet = new TreeSet(new f());
        Location b10 = r.b(context);
        if (b10 == null || b10.getLatitude() == Double.MIN_VALUE || b10.getLongitude() == Double.MIN_VALUE) {
            iVar.b(new Exception("Request Lat and Lon Failed"));
            return;
        }
        try {
            c0(set, b10);
        } catch (Exception e10) {
            td.a.g(f45448a, e10.getMessage());
            iVar.b(e10);
        }
        treeSet.addAll(set);
        iVar.a(treeSet);
    }

    public static Set<SpeedTestServer> F(@NonNull Set<SpeedTestServer> set) {
        e0(set);
        TreeSet treeSet = new TreeSet(new h());
        try {
            treeSet.addAll(c0.b(set));
        } catch (IOException | ClassNotFoundException e10) {
            td.a.g(f45448a, e10.getMessage());
            e10.printStackTrace();
        }
        return treeSet;
    }

    private static String G(String str) {
        return str.replace("upload.php", "upload").replace("upload.aspx", "upload");
    }

    private static com.tplink.base.lib.e H(@NonNull o oVar, float f10) {
        com.tplink.base.lib.e eVar = new com.tplink.base.lib.e();
        eVar.F(com.tplink.base.lib.c.f45062h.longValue());
        eVar.D(30000);
        if (f10 > 0.0f) {
            eVar.E(Math.round(f10 * 130.0f));
            eVar.j(UploadStorageType.FILE_STORAGE);
        }
        eVar.w();
        eVar.d(new e(eVar, oVar));
        return eVar;
    }

    public static String I(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return sb2.toString().trim();
            }
            sb2.append(readLine);
        }
    }

    public static boolean J() {
        return f45468u.get();
    }

    private static boolean K(SpeedTestServer speedTestServer, String str) {
        if (str.contains("电信") || str.toLowerCase().contains("telecom")) {
            return speedTestServer.getSponsor().toLowerCase().contains("telecom") || speedTestServer.getHost().toLowerCase().contains("telecom");
        }
        if (str.contains("移动") || str.toLowerCase().contains("mobile")) {
            return speedTestServer.getSponsor().toLowerCase().contains("mobile") || speedTestServer.getHost().toLowerCase().contains("mobile");
        }
        if (str.contains("联通") || str.toLowerCase().contains("unicom")) {
            return speedTestServer.getSponsor().toLowerCase().contains("unicom") || speedTestServer.getHost().toLowerCase().contains("unicom");
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void L(int i10, o oVar, SpeedTestServer speedTestServer) {
        String str = f45448a;
        td.a.l(str, "selected Server -> " + speedTestServer.toString());
        if (!f45458k) {
            f0(speedTestServer.getUrl(), i10, oVar);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void M(Set set) {
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void N(SpeedTestServer speedTestServer, AtomicBoolean atomicBoolean, h hVar, Set set, j jVar, ExecutorService executorService, CountDownLatch countDownLatch) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(z(G(speedTestServer.getUrl()))).openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.connect();
            if (httpURLConnection.getResponseCode() == 200) {
                if (!atomicBoolean.get()) {
                    speedTestServer.setSponsorWeight(Integer.MAX_VALUE);
                    if (atomicBoolean.compareAndSet(false, true)) {
                        hVar.a(speedTestServer);
                    }
                    Iterator it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (speedTestServer.equals((SpeedTestServer) it2.next())) {
                            it2.remove();
                        }
                    }
                    set.add(speedTestServer);
                    jVar.a(set);
                }
                executorService.shutdownNow();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        countDownLatch.countDown();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void O(j jVar, Context context) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://www.speedtest.net/api/js/servers?engine=js").openConnection();
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.connect();
            if (httpURLConnection.getResponseCode() == 200) {
                InputStream inputStream = httpURLConnection.getInputStream();
                String I = I(inputStream);
                HashSet hashSet = new HashSet();
                hashSet.addAll(q.h(I, SpeedTestServer.class));
                jVar.a(hashSet);
                f45468u.set(true);
                inputStream.close();
                return;
            }
            f45468u.set(false);
            HashSet hashSet2 = new HashSet();
            hashSet2.addAll(a0(context));
            jVar.a(hashSet2);
        } catch (Exception e10) {
            e10.printStackTrace();
            HashSet hashSet3 = new HashSet();
            hashSet3.addAll(a0(context));
            jVar.a(hashSet3);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int P(SpeedTestServer speedTestServer, SpeedTestServer speedTestServer2) {
        return speedTestServer.getDistance().equals(speedTestServer2.getDistance()) ? speedTestServer.getId().compareTo(speedTestServer2.getId()) : speedTestServer.getDistance().compareTo(speedTestServer2.getDistance());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int Q(SpeedTestServer speedTestServer, SpeedTestServer speedTestServer2) {
        return speedTestServer.getDistance().equals(speedTestServer2.getDistance()) ? speedTestServer.getId().compareTo(speedTestServer2.getId()) : speedTestServer.getDistance().compareTo(speedTestServer2.getDistance());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int R(SpeedTestServer speedTestServer, SpeedTestServer speedTestServer2) {
        return speedTestServer.getPingDelay().equals(speedTestServer2.getPingDelay()) ? speedTestServer.getId().compareTo(speedTestServer2.getId()) : speedTestServer.getPingDelay().compareTo(speedTestServer2.getPingDelay());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void S(o oVar, float f10, String str, int i10) {
        f45464q.incrementAndGet();
        com.tplink.base.lib.e H = H(oVar, f10);
        H.O(str, ((i10 + 10) / 2) * 1000, 500, f45455h, new f(H, str, i10, oVar));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void T(Location location, SpeedTestServer speedTestServer, CountDownLatch countDownLatch) {
        Double a10 = r.a(location.getLatitude(), location.getLongitude(), speedTestServer.getLat().doubleValue(), speedTestServer.getLon().doubleValue());
        speedTestServer.setDistance(Double.valueOf(a10 == null ? 1000.0d : a10.doubleValue()));
        countDownLatch.countDown();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void U(ConnectionIpInfoResult connectionIpInfoResult, SpeedTestServer speedTestServer, CountDownLatch countDownLatch) {
        Double a10 = r.a(connectionIpInfoResult.getLatitude().doubleValue(), connectionIpInfoResult.getLongitude().doubleValue(), speedTestServer.getLat().doubleValue(), speedTestServer.getLon().doubleValue());
        speedTestServer.setDistance(Double.valueOf(a10 == null ? 1000.0d : a10.doubleValue()));
        countDownLatch.countDown();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void W(o oVar, String str, int i10) {
        f45464q.incrementAndGet();
        com.tplink.base.lib.e H = H(oVar, -1.0f);
        String G = G(str);
        H.H(z(G), (i10 / 2) * 1000, 500, new c(H, G, i10, oVar));
    }

    /* access modifiers changed from: private */
    public static SpeedTestServer X(SpeedTestServer speedTestServer, String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(speedTestServer.getSponsor())) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(Arrays.asList(speedTestServer.getSponsor().split("\\\\s+")));
            int i10 = 0;
            try {
                int i11 = 0;
                for (Map.Entry<String, List<Integer>> value : new com.tplink.base.util.a(arrayList).c(str).entrySet()) {
                    i11 += ((List) value.getValue()).size();
                }
                i10 = i11;
            } catch (Exception unused) {
            }
            speedTestServer.setSponsorWeight(i10 + speedTestServer.getSponsorWeight());
        }
        return speedTestServer;
    }

    /* access modifiers changed from: private */
    public static void Y(com.tplink.base.lib.e eVar, @NonNull String str, com.tplink.base.lib.d dVar, int i10, @NonNull o oVar) {
        if (f45462o.isShutdown()) {
            g0(eVar);
            return;
        }
        f45461n.clear();
        SpeedTestMode d10 = dVar.d();
        SpeedTestMode speedTestMode = SpeedTestMode.DOWNLOAD;
        if (d10.equals(speedTestMode)) {
            if (f45466s.incrementAndGet() >= f45464q.get()) {
                oVar.d();
                td.a.l(f45448a, "All download complete");
                f45464q.set(0);
                f45467t.set(0);
                g0(eVar);
                float A = A(speedTestMode);
                f45463p.set(2);
                for (int i11 = 0; i11 < f45463p.get(); i11++) {
                    f45462o.execute(new b(oVar, A, str, i10));
                }
            }
        } else if (d10.equals(SpeedTestMode.UPLOAD) && f45465r.incrementAndGet() >= f45464q.get()) {
            td.a.l(f45448a, "All upload complete");
            oVar.c();
            g0(eVar);
        }
    }

    /* access modifiers changed from: private */
    public static void Z(com.tplink.base.lib.e eVar, com.tplink.base.lib.d dVar, @NonNull o oVar) {
        if (dVar == null || f45462o.isShutdown()) {
            g0(eVar);
            return;
        }
        b0(dVar.h().divide(new BigDecimal(1048576.0d), 2, RoundingMode.HALF_UP).floatValue(), dVar.d(), oVar);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.util.Set<com.tplink.base.entity.speed.SpeedTestServer> a0(android.content.Context r12) {
        /*
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            android.content.res.AssetManager r12 = r12.getAssets()     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            java.lang.String r1 = "servers.xml"
            java.io.InputStream r12 = r12.open(r1)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            org.xmlpull.v1.XmlPullParser r1 = android.util.Xml.newPullParser()     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            java.lang.String r2 = "UTF-8"
            r1.setInput(r12, r2)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            int r12 = r1.getEventType()     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            r2 = 0
            r3 = r2
        L_0x001e:
            r4 = 1
            if (r12 == r4) goto L_0x0125
            java.lang.String r5 = "server"
            r6 = 3
            r7 = 2
            if (r12 == r7) goto L_0x003d
            if (r12 == r6) goto L_0x002b
            goto L_0x0104
        L_0x002b:
            java.lang.String r12 = r1.getName()     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            boolean r12 = r12.equals(r5)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            if (r12 == 0) goto L_0x0104
            if (r3 == 0) goto L_0x003a
            r0.add(r3)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
        L_0x003a:
            r3 = r2
            goto L_0x0104
        L_0x003d:
            java.lang.String r12 = r1.getName()     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            boolean r12 = r12.equals(r5)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            if (r12 == 0) goto L_0x0104
            com.tplink.base.entity.speed.SpeedTestServer r3 = new com.tplink.base.entity.speed.SpeedTestServer     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            r3.<init>()     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            int r12 = r1.getAttributeCount()     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            r5 = 0
            r8 = r5
        L_0x0052:
            if (r8 >= r12) goto L_0x0104
            java.lang.String r9 = r1.getAttributeName(r8)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            java.lang.String r10 = r1.getAttributeValue(r8)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            int r11 = r9.hashCode()     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            switch(r11) {
                case -1998892262: goto L_0x00c2;
                case 3168: goto L_0x00b8;
                case 3355: goto L_0x00ad;
                case 106911: goto L_0x00a3;
                case 107339: goto L_0x0099;
                case 116079: goto L_0x008f;
                case 3208616: goto L_0x0084;
                case 3373707: goto L_0x007a;
                case 3598499: goto L_0x0070;
                case 957831062: goto L_0x0065;
                default: goto L_0x0063;
            }     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
        L_0x0063:
            goto L_0x00cc
        L_0x0065:
            java.lang.String r11 = "country"
            boolean r9 = r9.equals(r11)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            if (r9 == 0) goto L_0x00cc
            r9 = 5
            goto L_0x00cd
        L_0x0070:
            java.lang.String r11 = "url2"
            boolean r9 = r9.equals(r11)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            if (r9 == 0) goto L_0x00cc
            r9 = r4
            goto L_0x00cd
        L_0x007a:
            java.lang.String r11 = "name"
            boolean r9 = r9.equals(r11)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            if (r9 == 0) goto L_0x00cc
            r9 = 4
            goto L_0x00cd
        L_0x0084:
            java.lang.String r11 = "host"
            boolean r9 = r9.equals(r11)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            if (r9 == 0) goto L_0x00cc
            r9 = 9
            goto L_0x00cd
        L_0x008f:
            java.lang.String r11 = "url"
            boolean r9 = r9.equals(r11)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            if (r9 == 0) goto L_0x00cc
            r9 = r5
            goto L_0x00cd
        L_0x0099:
            java.lang.String r11 = "lon"
            boolean r9 = r9.equals(r11)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            if (r9 == 0) goto L_0x00cc
            r9 = r6
            goto L_0x00cd
        L_0x00a3:
            java.lang.String r11 = "lat"
            boolean r9 = r9.equals(r11)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            if (r9 == 0) goto L_0x00cc
            r9 = r7
            goto L_0x00cd
        L_0x00ad:
            java.lang.String r11 = "id"
            boolean r9 = r9.equals(r11)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            if (r9 == 0) goto L_0x00cc
            r9 = 8
            goto L_0x00cd
        L_0x00b8:
            java.lang.String r11 = "cc"
            boolean r9 = r9.equals(r11)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            if (r9 == 0) goto L_0x00cc
            r9 = 6
            goto L_0x00cd
        L_0x00c2:
            java.lang.String r11 = "sponsor"
            boolean r9 = r9.equals(r11)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            if (r9 == 0) goto L_0x00cc
            r9 = 7
            goto L_0x00cd
        L_0x00cc:
            r9 = -1
        L_0x00cd:
            switch(r9) {
                case 0: goto L_0x00fd;
                case 1: goto L_0x00f9;
                case 2: goto L_0x00f1;
                case 3: goto L_0x00e9;
                case 4: goto L_0x00e5;
                case 5: goto L_0x00e1;
                case 6: goto L_0x00dd;
                case 7: goto L_0x00d9;
                case 8: goto L_0x00d5;
                case 9: goto L_0x00d1;
                default: goto L_0x00d0;
            }     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
        L_0x00d0:
            goto L_0x0100
        L_0x00d1:
            r3.setHost(r10)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            goto L_0x0100
        L_0x00d5:
            r3.setId(r10)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            goto L_0x0100
        L_0x00d9:
            r3.setSponsor(r10)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            goto L_0x0100
        L_0x00dd:
            r3.setCc(r10)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            goto L_0x0100
        L_0x00e1:
            r3.setCountry(r10)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            goto L_0x0100
        L_0x00e5:
            r3.setName(r10)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            goto L_0x0100
        L_0x00e9:
            java.lang.Double r9 = java.lang.Double.valueOf(r10)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            r3.setLon(r9)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            goto L_0x0100
        L_0x00f1:
            java.lang.Double r9 = java.lang.Double.valueOf(r10)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            r3.setLat(r9)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            goto L_0x0100
        L_0x00f9:
            r3.setUrl2(r10)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            goto L_0x0100
        L_0x00fd:
            r3.setUrl(r10)     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
        L_0x0100:
            int r8 = r8 + 1
            goto L_0x0052
        L_0x0104:
            int r12 = r1.next()     // Catch:{ XmlPullParserException -> 0x0118, IOException -> 0x010a }
            goto L_0x001e
        L_0x010a:
            r12 = move-exception
            java.lang.String r1 = f45448a
            java.lang.String r2 = r12.getMessage()
            td.a.g(r1, r2)
            r12.printStackTrace()
            goto L_0x0125
        L_0x0118:
            r12 = move-exception
            java.lang.String r1 = f45448a
            java.lang.String r2 = r12.getMessage()
            td.a.g(r1, r2)
            r12.printStackTrace()
        L_0x0125:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.speed.m.a0(android.content.Context):java.util.Set");
    }

    private static synchronized void b0(float f10, SpeedTestMode speedTestMode, o oVar) {
        synchronized (m.class) {
            f45461n.put(Long.valueOf(Thread.currentThread().getId()), Float.valueOf(f10));
            if (f45461n.size() >= f45464q.get()) {
                float f11 = 0.0f;
                for (Float floatValue : f45461n.values()) {
                    f11 += floatValue.floatValue();
                }
                if (speedTestMode == SpeedTestMode.DOWNLOAD) {
                    oVar.a(f11);
                } else {
                    oVar.b(f11);
                }
                f45461n.clear();
            }
        }
    }

    private static void c0(@NonNull Set<SpeedTestServer> set, Location location) {
        CountDownLatch countDownLatch = new CountDownLatch(set.size());
        ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
        for (SpeedTestServer kVar : set) {
            newCachedThreadPool.execute(new k(location, kVar, countDownLatch));
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e10) {
            td.a.g(f45448a, e10.getMessage());
            e10.printStackTrace();
        }
        newCachedThreadPool.shutdownNow();
    }

    private static void d0(@NonNull Set<SpeedTestServer> set, ConnectionIpInfoResult connectionIpInfoResult) {
        CountDownLatch countDownLatch = new CountDownLatch(set.size());
        ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
        for (SpeedTestServer jVar : set) {
            newCachedThreadPool.execute(new j(connectionIpInfoResult, jVar, countDownLatch));
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e10) {
            td.a.g(f45448a, e10.getMessage());
            e10.printStackTrace();
        }
        newCachedThreadPool.shutdownNow();
    }

    private static void e0(@NonNull Set<SpeedTestServer> set) {
        CountDownLatch countDownLatch = new CountDownLatch(set.size());
        u(countDownLatch, CoroutineLiveDataKt.f11872a);
        ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
        for (SpeedTestServer next : set) {
            next.setPingDelay(Float.valueOf(1000.0f));
            newCachedThreadPool.execute(new c(next, countDownLatch));
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e10) {
            td.a.g(f45448a, e10.getMessage());
            e10.printStackTrace();
        }
        newCachedThreadPool.shutdownNow();
    }

    public static void f0(String str, int i10, @NonNull o oVar) {
        f45458k = false;
        i0();
        f45462o = Executors.newCachedThreadPool();
        f45463p.set(20);
        f45464q.set(0);
        f45466s.set(0);
        f45465r.set(0);
        f45467t.set(0);
        f45459l.clear();
        f45460m.clear();
        f45461n.clear();
        for (int i11 = 0; i11 < f45463p.get(); i11++) {
            f45462o.execute(new i(oVar, str, i10));
        }
    }

    /* access modifiers changed from: private */
    public static void g0(com.tplink.base.lib.e eVar) {
        if (eVar != null) {
            eVar.w();
            eVar.f();
            eVar.m();
        }
    }

    public static void h0() {
        f45458k = true;
        i0();
    }

    public static void i0() {
        ExecutorService executorService = f45462o;
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }

    private static void u(CountDownLatch countDownLatch, long j10) {
        new Timer().schedule(new g(countDownLatch), j10);
    }

    public static void v(Context context, ConnectionIpInfoResult connectionIpInfoResult, int i10, int i11, o oVar) {
        f45458k = false;
        z.C(new bb.e(context, (String) null), cb.e.f35641g);
        x(context, connectionIpInfoResult, i10, new a(i11, oVar), new d());
    }

    public static void w(Context context, boolean z10, int i10, j jVar) {
        C(context, new a(jVar));
    }

    public static void x(Context context, ConnectionIpInfoResult connectionIpInfoResult, int i10, @NonNull h hVar, @NonNull j jVar) {
        f45468u.set(false);
        long currentTimeMillis = System.currentTimeMillis();
        String str = f45448a;
        td.a.l(str, "operator -> " + connectionIpInfoResult);
        w(context, false, i10, new b(currentTimeMillis, context, hVar, connectionIpInfoResult, jVar));
    }

    /* access modifiers changed from: private */
    public static AtomicBoolean y(Set<SpeedTestServer> set, @NonNull h hVar, Set<SpeedTestServer> set2, @NonNull j jVar) {
        CountDownLatch countDownLatch = new CountDownLatch(set.size());
        ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        for (SpeedTestServer eVar : set) {
            newCachedThreadPool.execute(new e(eVar, atomicBoolean, hVar, set2, jVar, newCachedThreadPool, countDownLatch));
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e10) {
            td.a.g(f45448a, e10.getMessage());
            e10.printStackTrace();
        }
        newCachedThreadPool.shutdownNow();
        return atomicBoolean;
    }

    private static String z(String str) {
        return str.replace("upload", "download?size=2147483647");
    }
}

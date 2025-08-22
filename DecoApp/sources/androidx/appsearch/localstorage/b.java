package androidx.appsearch.localstorage;

import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.appsearch.app.AppSearchSchema;
import androidx.appsearch.app.SearchSpec;
import androidx.appsearch.app.g;
import androidx.appsearch.app.i;
import androidx.appsearch.app.l;
import androidx.appsearch.app.u;
import androidx.appsearch.app.v;
import androidx.appsearch.exceptions.AppSearchException;
import androidx.appsearch.localstorage.converter.d;
import androidx.appsearch.localstorage.converter.e;
import androidx.appsearch.localstorage.converter.f;
import androidx.appsearch.localstorage.stats.InitializeStats;
import androidx.appsearch.localstorage.stats.RemoveStats;
import androidx.appsearch.localstorage.stats.SearchStats;
import androidx.appsearch.localstorage.stats.a;
import androidx.appsearch.localstorage.stats.d;
import androidx.core.util.m;
import androidx.core.util.r;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.google.android.icing.IcingSearchEngine;
import com.google.android.icing.proto.PersistType;
import com.google.android.icing.proto.PropertyConfigProto;
import com.google.android.icing.proto.ScoringSpecProto;
import com.google.android.icing.proto.StatusProto;
import com.google.android.icing.proto.UsageReport;
import com.google.android.icing.proto.b0;
import com.google.android.icing.proto.b2;
import com.google.android.icing.proto.d0;
import com.google.android.icing.proto.d2;
import com.google.android.icing.proto.f2;
import com.google.android.icing.proto.h0;
import com.google.android.icing.proto.k1;
import com.google.android.icing.proto.m0;
import com.google.android.icing.proto.n1;
import com.google.android.icing.proto.o;
import com.google.android.icing.proto.o2;
import com.google.android.icing.proto.p1;
import com.google.android.icing.proto.q;
import com.google.android.icing.proto.q0;
import com.google.android.icing.proto.q2;
import com.google.android.icing.proto.s1;
import com.google.android.icing.proto.t0;
import com.google.android.icing.proto.v;
import com.google.android.icing.proto.v2;
import com.google.android.icing.proto.w1;
import com.google.android.icing.proto.x;
import com.google.android.icing.proto.y0;
import com.google.android.icing.proto.z;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import k.c;

@WorkerThread
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class b implements Closeable {

    /* renamed from: l  reason: collision with root package name */
    private static final String f1969l = "AppSearchImpl";

    /* renamed from: m  reason: collision with root package name */
    private static final long f1970m = 0;
    @VisibleForTesting

    /* renamed from: n  reason: collision with root package name */
    static final int f1971n = 100;

    /* renamed from: a  reason: collision with root package name */
    private final ReadWriteLock f1972a;

    /* renamed from: b  reason: collision with root package name */
    private final c f1973b;

    /* renamed from: c  reason: collision with root package name */
    private final n f1974c;

    /* renamed from: d  reason: collision with root package name */
    private final i f1975d;
    @VisibleForTesting
    @GuardedBy("mReadWriteLock")

    /* renamed from: e  reason: collision with root package name */
    final IcingSearchEngine f1976e;
    @GuardedBy("mReadWriteLock")

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, Map<String, w1>> f1977f = new androidx.collection.a();
    @GuardedBy("mReadWriteLock")

    /* renamed from: g  reason: collision with root package name */
    private final Map<String, Set<String>> f1978g = new HashMap();
    @GuardedBy("mReadWriteLock")

    /* renamed from: h  reason: collision with root package name */
    private final Map<String, Integer> f1979h = new androidx.collection.a();
    @GuardedBy("mNextPageTokensLocked")

    /* renamed from: i  reason: collision with root package name */
    private final Map<String, Set<Long>> f1980i = new androidx.collection.a();
    @GuardedBy("mReadWriteLock")

    /* renamed from: j  reason: collision with root package name */
    private int f1981j;
    @GuardedBy("mReadWriteLock")

    /* renamed from: k  reason: collision with root package name */
    private boolean f1982k;

    @VisibleForTesting
    static class a {

        /* renamed from: a  reason: collision with root package name */
        final Set<String> f1983a = new androidx.collection.c();

        /* renamed from: b  reason: collision with root package name */
        final Map<String, w1> f1984b = new androidx.collection.a();

        a() {
        }
    }

    private b(@NonNull File file, @NonNull i iVar, @Nullable InitializeStats.a aVar, @NonNull n nVar) throws AppSearchException {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f1972a = reentrantReadWriteLock;
        c cVar = new c(f1969l);
        this.f1973b = cVar;
        this.f1981j = 0;
        this.f1982k = false;
        r.l(file);
        this.f1975d = (i) r.l(iVar);
        this.f1974c = (n) r.l(nVar);
        reentrantReadWriteLock.writeLock().lock();
        try {
            h0 h0Var = (h0) h0.K9().g9(file.getAbsolutePath()).c();
            cVar.c("Constructing IcingSearchEngine, request", h0Var);
            IcingSearchEngine icingSearchEngine = new IcingSearchEngine(h0Var);
            this.f1976e = icingSearchEngine;
            cVar.c("Constructing IcingSearchEngine, response", Integer.valueOf(m.c(icingSearchEngine)));
            cVar.b("icingSearchEngine.initialize, request");
            m0 y10 = icingSearchEngine.y();
            cVar.d("icingSearchEngine.initialize, response", y10.getStatus(), y10);
            if (aVar != null) {
                aVar.q(z2(y10.getStatus())).f(false);
                d.c(y10.K5(), aVar);
            }
            x(y10.getStatus());
            long elapsedRealtime = SystemClock.elapsedRealtime();
            s1 R = R();
            cVar.b("init:getAllNamespaces, request");
            v j10 = icingSearchEngine.j();
            cVar.d("init:getAllNamespaces, response", Integer.valueOf(j10.w0()), j10);
            o2 O = O();
            if (aVar != null) {
                aVar.q(z2(j10.getStatus())).k((int) (SystemClock.elapsedRealtime() - elapsedRealtime));
            }
            x(j10.getStatus());
            List<w1> x22 = R.x2();
            for (int i10 = 0; i10 < x22.size(); i10++) {
                w1 w1Var = x22.get(i10);
                h(this.f1977f, i.c.f(w1Var.getSchemaType()), w1Var);
            }
            List<String> S = j10.S();
            for (int i11 = 0; i11 < S.size(); i11++) {
                String str = S.get(i11);
                j(this.f1978g, i.c.f(str), str);
            }
            l1(O);
            if (aVar != null) {
                aVar.k((int) (SystemClock.elapsedRealtime() - elapsedRealtime));
            }
            this.f1973b.b("Init completed successfully");
        } catch (AppSearchException e10) {
            Log.e(f1969l, "Error initializing, resetting IcingSearchEngine.", e10);
            if (aVar != null) {
                aVar.q(e10.getResultCode());
            }
            W1(aVar);
        } catch (Throwable th2) {
            this.f1972a.writeLock().unlock();
            throw th2;
        }
        this.f1972a.writeLock().unlock();
    }

    @GuardedBy("mReadWriteLock")
    private androidx.appsearch.app.r A(@NonNull Set<String> set, @NonNull Set<String> set2, @NonNull String str, @NonNull SearchSpec searchSpec, @Nullable SearchStats.a aVar) throws AppSearchException {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        d2.b n92 = ((d2.b) e.d(searchSpec).O()).n9(str);
        if (!u2(n92, set, set2)) {
            if (aVar != null) {
                aVar.p((int) (SystemClock.elapsedRealtime() - elapsedRealtime));
            }
            return new androidx.appsearch.app.r(Bundle.EMPTY);
        }
        p1.b bVar = (p1.b) e.b(searchSpec).O();
        int k10 = searchSpec.k();
        int i10 = k10 & 1;
        if (i10 != 0 && (k10 & 2) != 0) {
            e(bVar, set, searchSpec.j());
        } else if (i10 != 0) {
            g(bVar, set, searchSpec.j());
        } else if ((k10 & 2) != 0) {
            c(bVar, set, searchSpec.j());
        }
        X1(bVar, set, set2);
        ScoringSpecProto c10 = e.c(searchSpec);
        d2 d2Var = (d2) n92.c();
        p1 p1Var = (p1) bVar.c();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (this.f1973b.a()) {
            c cVar = this.f1973b;
            String D2 = d2Var.D2();
            cVar.d("search, request", D2, d2Var + ", " + c10 + ", " + p1Var);
        }
        b2 I = this.f1976e.I(d2Var, c10, p1Var);
        this.f1973b.d("search, response", Integer.valueOf(I.O2()), I);
        if (aVar != null) {
            aVar.s(z2(I.getStatus())).p((int) (elapsedRealtime2 - elapsedRealtime));
            d.f(I.A2(), aVar);
        }
        x(I.getStatus());
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        androidx.appsearch.app.r o22 = o2(I, this.f1977f);
        if (aVar != null) {
            aVar.o((int) (SystemClock.elapsedRealtime() - elapsedRealtime3));
        }
        return o22;
    }

    @GuardedBy("mReadWriteLock")
    private int B(String str, String str2, int i10) throws AppSearchException {
        if (i10 <= this.f1975d.a()) {
            Integer num = this.f1979h.get(str);
            int i11 = 1;
            int intValue = num == null ? 1 : num.intValue() + 1;
            if (intValue > this.f1975d.b()) {
                l1(O());
                Integer num2 = this.f1979h.get(str);
                if (num2 != null) {
                    i11 = 1 + num2.intValue();
                }
            } else {
                i11 = intValue;
            }
            if (i11 <= this.f1975d.b()) {
                return i11;
            }
            throw new AppSearchException(5, "Package \"" + str + "\" exceeded limit of " + this.f1975d.b() + " documents. Some documents must be removed to index additional ones.");
        }
        throw new AppSearchException(5, "Document \"" + str2 + "\" for package \"" + str + "\" serialized to " + i10 + " bytes, which exceeds limit of " + this.f1975d.a() + " bytes");
    }

    @GuardedBy("mReadWriteLock")
    private Set<String> C(@NonNull String str, @NonNull SearchSpec searchSpec) {
        androidx.collection.c cVar = new androidx.collection.c();
        List<String> d10 = searchSpec.d();
        Map map = this.f1977f.get(str);
        if (map == null) {
            return cVar;
        }
        if (d10.isEmpty()) {
            cVar.addAll(map.keySet());
        } else {
            for (int i10 = 0; i10 < d10.size(); i10++) {
                String str2 = str + d10.get(i10);
                if (map.containsKey(str2)) {
                    cVar.add(str2);
                }
            }
        }
        return cVar;
    }

    @GuardedBy("mReadWriteLock")
    private void F2() {
        if (this.f1982k) {
            throw new IllegalStateException("Trying to use a closed AppSearchImpl instance.");
        }
    }

    private static void H1(Map<String, Map<String, w1>> map, String str, String str2) {
        Map map2 = map.get(str);
        if (map2 != null) {
            map2.remove(str2);
        }
    }

    @GuardedBy("mReadWriteLock")
    private void J2(@NonNull String str, int i10) {
        Integer num;
        if (i10 > 0 && (num = this.f1979h.get(str)) != null) {
            this.f1979h.put(str, Integer.valueOf(Math.max(num.intValue() - i10, 0)));
        }
    }

    @GuardedBy("mReadWriteLock")
    private void W1(@Nullable InitializeStats.a aVar) throws AppSearchException {
        this.f1973b.b("icingSearchEngine.reset, request");
        n1 F = this.f1976e.F();
        this.f1973b.d("icingSearchEngine.reset, response", F.getStatus(), F);
        this.f1981j = 0;
        this.f1977f.clear();
        this.f1978g.clear();
        this.f1979h.clear();
        synchronized (this.f1980i) {
            this.f1980i.clear();
        }
        if (aVar != null) {
            aVar.g(true).m(z2(F.getStatus()));
        }
        x(F.getStatus());
    }

    private void a(String str, long j10) {
        if (j10 != 0) {
            synchronized (this.f1980i) {
                Set set = this.f1980i.get(str);
                if (set == null) {
                    set = new androidx.collection.c();
                    this.f1980i.put(str, set);
                }
                set.add(Long.valueOf(j10));
            }
        }
    }

    @NonNull
    private static androidx.appsearch.app.v b0(@NonNull o2 o2Var, @NonNull Set<String> set) {
        v.a aVar;
        if (!o2Var.d5()) {
            aVar = new v.a();
        } else {
            long x82 = o2Var.x8();
            q l42 = o2Var.l4();
            int q02 = l42.q0() + l42.I();
            if (x82 == 0 || q02 == 0) {
                aVar = new v.a();
            } else {
                List<q0> R5 = l42.R5();
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                for (int i13 = 0; i13 < R5.size(); i13++) {
                    q0 q0Var = R5.get(i13);
                    if (set.contains(q0Var.U())) {
                        if (q0Var.q0() > 0) {
                            i12++;
                            i10 += q0Var.q0();
                        }
                        i11 += q0Var.I();
                    }
                }
                aVar = new v.a().d((long) (((((double) (i11 + i10)) * 1.0d) / ((double) q02)) * ((double) x82))).b(i10).c(i12);
            }
        }
        return aVar.a();
    }

    @GuardedBy("mReadWriteLock")
    private void c(@NonNull p1.b bVar, @NonNull Set<String> set, int i10) {
        androidx.collection.c<String> cVar = new androidx.collection.c<>(this.f1978g.keySet());
        cVar.retainAll(set);
        androidx.collection.a aVar = new androidx.collection.a();
        for (String str : cVar) {
            Set<String> set2 = this.f1978g.get(str);
            if (set2 != null) {
                for (String str2 : set2) {
                    try {
                        String g10 = i.c.g(str2);
                        List list = (List) aVar.get(g10);
                        if (list == null) {
                            list = new ArrayList();
                            aVar.put(g10, list);
                        }
                        list.add(str2);
                    } catch (AppSearchException unused) {
                        Log.e(f1969l, "Prefixed namespace " + str2 + " is malformed.");
                    }
                }
            }
        }
        for (List c92 : aVar.values()) {
            bVar.g9(p1.c.K9().c9(c92).h9(i10));
        }
    }

    @GuardedBy("mReadWriteLock")
    private void e(@NonNull p1.b bVar, @NonNull Set<String> set, int i10) {
        androidx.collection.c<String> cVar = new androidx.collection.c<>(this.f1978g.keySet());
        cVar.retainAll(set);
        androidx.collection.a aVar = new androidx.collection.a();
        for (String str : cVar) {
            Set<String> set2 = this.f1978g.get(str);
            if (set2 != null) {
                String c10 = i.c.c(i.c.e(str), "");
                for (String str2 : set2) {
                    try {
                        String str3 = c10 + i.c.g(str2);
                        List list = (List) aVar.get(str3);
                        if (list == null) {
                            list = new ArrayList();
                            aVar.put(str3, list);
                        }
                        list.add(str2);
                    } catch (AppSearchException unused) {
                        Log.e(f1969l, "Prefixed namespace " + str2 + " is malformed.");
                    }
                }
            }
        }
        for (List c92 : aVar.values()) {
            bVar.g9(p1.c.K9().c9(c92).h9(i10));
        }
    }

    @GuardedBy("mReadWriteLock")
    private void g(@NonNull p1.b bVar, @NonNull Set<String> set, int i10) {
        androidx.collection.c<String> cVar = new androidx.collection.c<>(this.f1978g.keySet());
        cVar.retainAll(set);
        androidx.collection.a aVar = new androidx.collection.a();
        for (String str : cVar) {
            Set set2 = this.f1978g.get(str);
            if (set2 != null) {
                String e10 = i.c.e(str);
                List list = (List) aVar.get(e10);
                if (list == null) {
                    list = new ArrayList();
                    aVar.put(e10, list);
                }
                list.addAll(set2);
            }
        }
        for (List c92 : aVar.values()) {
            bVar.g9(p1.c.K9().c9(c92).h9(i10));
        }
    }

    private static void h(Map<String, Map<String, w1>> map, String str, w1 w1Var) {
        Map map2 = map.get(str);
        if (map2 == null) {
            map2 = new androidx.collection.a();
            map.put(str, map2);
        }
        map2.put(w1Var.getSchemaType(), w1Var);
    }

    private static void j(Map<String, Set<String>> map, String str, String str2) {
        Set set = map.get(str);
        if (set == null) {
            set = new androidx.collection.c();
            map.put(str, set);
        }
        set.add(str2);
    }

    @VisibleForTesting
    static a j2(@NonNull String str, @NonNull s1.b bVar, @NonNull s1 s1Var) throws AppSearchException {
        HashMap hashMap = new HashMap();
        int i10 = 0;
        for (int i11 = 0; i11 < s1Var.k8(); i11++) {
            w1.b bVar2 = (w1.b) s1Var.w8(i11).O();
            String str2 = str + bVar2.getSchemaType();
            bVar2.n9(str2);
            for (int i12 = 0; i12 < bVar2.m1(); i12++) {
                PropertyConfigProto.b bVar3 = (PropertyConfigProto.b) bVar2.M0(i12).O();
                if (!bVar3.getSchemaType().isEmpty()) {
                    bVar3.q9(str + bVar3.getSchemaType());
                    bVar2.l9(i12, bVar3);
                }
            }
            hashMap.put(str2, (w1) bVar2.c());
        }
        a aVar = new a();
        aVar.f1984b.putAll(hashMap);
        while (i10 < bVar.k8()) {
            String schemaType = bVar.w8(i10).getSchemaType();
            w1 w1Var = (w1) hashMap.remove(schemaType);
            if (w1Var != null) {
                bVar.k9(i10, w1Var);
            } else if (str.equals(i.c.f(schemaType))) {
                bVar.i9(i10);
                i10--;
                aVar.f1983a.add(schemaType);
            }
            i10++;
        }
        bVar.c9(hashMap.values());
        return aVar;
    }

    private static void l(StatusProto statusProto, StatusProto.Code... codeArr) throws AppSearchException {
        int i10 = 0;
        while (i10 < codeArr.length) {
            if (codeArr[i10] != statusProto.V()) {
                i10++;
            } else {
                return;
            }
        }
        if (statusProto.V() == StatusProto.Code.WARNING_DATA_LOSS) {
            Log.w(f1969l, "Encountered WARNING_DATA_LOSS: " + statusProto.getMessage());
            return;
        }
        throw new AppSearchException(androidx.appsearch.localstorage.converter.b.a(statusProto.V()), statusProto.getMessage());
    }

    @GuardedBy("mReadWriteLock")
    private void l1(@NonNull o2 o2Var) {
        int i10;
        this.f1979h.clear();
        List<q0> R5 = o2Var.l4().R5();
        for (int i11 = 0; i11 < R5.size(); i11++) {
            q0 q0Var = R5.get(i11);
            String e10 = i.c.e(q0Var.U());
            Integer num = this.f1979h.get(e10);
            if (num == null) {
                i10 = q0Var.q0();
            } else {
                i10 = q0Var.q0() + num.intValue();
            }
            this.f1979h.put(e10, Integer.valueOf(i10));
        }
    }

    @VisibleForTesting
    @NonNull
    static androidx.appsearch.app.r o2(@NonNull b2 b2Var, @NonNull Map<String, Map<String, w1>> map) throws AppSearchException {
        ArrayList arrayList = new ArrayList(b2Var.O2());
        ArrayList arrayList2 = new ArrayList(b2Var.O2());
        b2.b bVar = (b2.b) b2Var.O();
        for (int i10 = 0; i10 < b2Var.O2(); i10++) {
            b2.e.a aVar = (b2.e.a) b2Var.E5(i10).O();
            o.b bVar2 = (o.b) aVar.C().O();
            String h10 = i.c.h(bVar2);
            arrayList.add(i.c.e(h10));
            arrayList2.add(i.c.d(h10));
            aVar.h9(bVar2);
            bVar.v9(i10, aVar);
        }
        return d.c(bVar, arrayList, arrayList2, map);
    }

    private void r(String str, long j10) throws AppSearchException {
        if (j10 != 0) {
            synchronized (this.f1980i) {
                Set set = this.f1980i.get(str);
                if (set == null || !set.contains(Long.valueOf(j10))) {
                    throw new AppSearchException(8, "Package \"" + str + "\" cannot use nextPageToken: " + j10);
                }
            }
        }
    }

    private static void x(StatusProto statusProto) throws AppSearchException {
        l(statusProto, StatusProto.Code.OK);
    }

    @NonNull
    public static b z(@NonNull File file, @NonNull i iVar, @Nullable InitializeStats.a aVar, @NonNull n nVar) throws AppSearchException {
        return new b(file, iVar, aVar, nVar);
    }

    private static int z2(@NonNull StatusProto statusProto) {
        return androidx.appsearch.localstorage.converter.b.a(statusProto.V());
    }

    @NonNull
    public g D(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull Map<String, List<String>> map) throws AppSearchException {
        this.f1972a.readLock().lock();
        try {
            F2();
            String c10 = i.c.c(str, str2);
            List<v2> a10 = androidx.appsearch.localstorage.converter.g.a(map);
            ArrayList arrayList = new ArrayList(a10.size());
            for (int i10 = 0; i10 < a10.size(); i10++) {
                v2 v2Var = a10.get(i10);
                String schemaType = v2Var.getSchemaType();
                if (!schemaType.equals("*")) {
                    schemaType = c10 + schemaType;
                }
                arrayList.add((v2) ((v2.b) v2Var.O()).i9(schemaType).c());
            }
            b0 b0Var = (b0) b0.P9().c9(arrayList).c();
            String str5 = i.c.c(str, str2) + str3;
            if (this.f1973b.a()) {
                this.f1973b.c("getDocument, request", str5 + ", " + str4 + AppInfo.f17638o + b0Var);
            }
            z h10 = this.f1976e.h(str5, str4, b0Var);
            this.f1973b.d("getDocument, response", h10.getStatus(), h10);
            x(h10.getStatus());
            o.b bVar = (o.b) h10.C().O();
            i.c.h(bVar);
            return androidx.appsearch.localstorage.converter.a.c((o) bVar.c(), c10, this.f1977f.get(c10));
        } finally {
            this.f1972a.readLock().unlock();
        }
    }

    public void D0(@Nullable a.C0018a aVar) throws AppSearchException {
        this.f1972a.writeLock().lock();
        try {
            this.f1973b.b("optimize, request");
            t0 A = this.f1976e.A();
            this.f1973b.d("optimize, response", A.getStatus(), A);
            if (aVar != null) {
                aVar.h(z2(A.getStatus()));
                d.d(A.q8(), aVar);
            }
            x(A.getStatus());
        } finally {
            this.f1972a.writeLock().unlock();
        }
    }

    public void E0(@NonNull PersistType.Code code) throws AppSearchException {
        this.f1972a.writeLock().lock();
        try {
            F2();
            this.f1973b.c("persistToDisk, request", code);
            y0 B = this.f1976e.B(code);
            this.f1973b.d("persistToDisk, response", B.getStatus(), B);
            x(B.getStatus());
        } finally {
            this.f1972a.writeLock().unlock();
        }
    }

    @NonNull
    public List<String> F(@NonNull String str, @NonNull String str2) throws AppSearchException {
        this.f1972a.readLock().lock();
        try {
            F2();
            this.f1973b.b("getAllNamespaces, request");
            com.google.android.icing.proto.v j10 = this.f1976e.j();
            this.f1973b.d("getAllNamespaces, response", Integer.valueOf(j10.w0()), j10);
            x(j10.getStatus());
            String c10 = i.c.c(str, str2);
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < j10.w0(); i10++) {
                String C0 = j10.C0(i10);
                if (C0.startsWith(c10)) {
                    arrayList.add(C0.substring(c10.length()));
                }
            }
            return arrayList;
        } finally {
            this.f1972a.readLock().unlock();
        }
    }

    @NonNull
    public androidx.appsearch.app.r I(@NonNull String str, long j10, @Nullable SearchStats.a aVar) throws AppSearchException {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f1972a.readLock().lock();
        try {
            F2();
            this.f1973b.c("getNextPage, request", Long.valueOf(j10));
            r(str, j10);
            b2 l10 = this.f1976e.l(j10);
            if (aVar != null) {
                aVar.s(z2(l10.getStatus()));
                d.f(l10.A2(), aVar);
            }
            this.f1973b.d("getNextPage, response", Integer.valueOf(l10.O2()), l10);
            x(l10.getStatus());
            if (j10 != 0 && l10.N6() == 0) {
                synchronized (this.f1980i) {
                    this.f1980i.get(str).remove(Long.valueOf(j10));
                }
            }
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            androidx.appsearch.app.r o22 = o2(l10, this.f1977f);
            if (aVar != null) {
                aVar.o((int) (SystemClock.elapsedRealtime() - elapsedRealtime2));
            }
            this.f1972a.readLock().unlock();
            if (aVar != null) {
                aVar.u((int) (SystemClock.elapsedRealtime() - elapsedRealtime));
            }
            return o22;
        } catch (Throwable th2) {
            this.f1972a.readLock().unlock();
            if (aVar != null) {
                aVar.u((int) (SystemClock.elapsedRealtime() - elapsedRealtime));
            }
            throw th2;
        }
    }

    public void L0(@NonNull Set<String> set) throws AppSearchException {
        this.f1972a.writeLock().lock();
        try {
            F2();
            Map<String, Set<String>> N = N();
            if (set.containsAll(N.keySet())) {
                this.f1972a.writeLock().unlock();
                return;
            }
            s1 R = R();
            s1.b P9 = s1.P9();
            for (int i10 = 0; i10 < R.k8(); i10++) {
                if (set.contains(i.c.e(R.w8(i10).getSchemaType()))) {
                    P9.g9(R.w8(i10));
                }
            }
            s1 s1Var = (s1) P9.c();
            this.f1973b.d("clearPackageData.setSchema, request", Integer.valueOf(s1Var.k8()), s1Var);
            f2 N2 = this.f1976e.N(s1Var, true);
            this.f1973b.d("clearPackageData.setSchema, response", N2.getStatus(), N2);
            x(N2.getStatus());
            for (Map.Entry next : N.entrySet()) {
                String str = (String) next.getKey();
                Set<String> set2 = (Set) next.getValue();
                if (!set.contains(str) && set2 != null) {
                    this.f1979h.remove(str);
                    synchronized (this.f1980i) {
                        this.f1980i.remove(str);
                    }
                    for (String c10 : set2) {
                        String c11 = i.c.c(str, c10);
                        this.f1977f.remove(c11);
                        this.f1978g.remove(c11);
                    }
                }
            }
            this.f1972a.writeLock().unlock();
        } catch (Throwable th2) {
            this.f1972a.writeLock().unlock();
            throw th2;
        }
    }

    public void L1(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, long j10, boolean z10) throws AppSearchException {
        this.f1972a.writeLock().lock();
        try {
            F2();
            UsageReport usageReport = (UsageReport) UsageReport.L9().g9(i.c.c(str, str2) + str3).i9(str4).k9(j10).l9(z10 ? UsageReport.UsageType.USAGE_TYPE2 : UsageReport.UsageType.USAGE_TYPE1).c();
            this.f1973b.d("reportUsage, request", usageReport.V3(), usageReport);
            k1 D = this.f1976e.D(usageReport);
            this.f1973b.d("reportUsage, response", D.getStatus(), D);
            x(D.getStatus());
        } finally {
            this.f1972a.writeLock().unlock();
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @GuardedBy("mReadWriteLock")
    public x M() {
        this.f1973b.b("getOptimizeInfo, request");
        x m10 = this.f1976e.m();
        this.f1973b.d("getOptimizeInfo, response", m10.getStatus(), m10);
        return m10;
    }

    @NonNull
    public Map<String, Set<String>> N() {
        this.f1972a.readLock().lock();
        try {
            androidx.collection.a aVar = new androidx.collection.a();
            for (String next : this.f1977f.keySet()) {
                String e10 = i.c.e(next);
                Set set = (Set) aVar.get(e10);
                if (set == null) {
                    set = new androidx.collection.c();
                    aVar.put(e10, set);
                }
                set.add(i.c.d(next));
            }
            return aVar;
        } finally {
            this.f1972a.readLock().unlock();
        }
    }

    @NonNull
    public o2 O() throws AppSearchException {
        this.f1972a.readLock().lock();
        try {
            F2();
            this.f1973b.b("getStorageInfo, request");
            q2 x10 = this.f1976e.x();
            this.f1973b.d("getStorageInfo, response", x10.getStatus(), x10);
            x(x10.getStatus());
            return x10.W0();
        } finally {
            this.f1972a.readLock().unlock();
        }
    }

    @NonNull
    public i P(@NonNull String str, @NonNull String str2) throws AppSearchException {
        this.f1972a.readLock().lock();
        try {
            F2();
            s1 R = R();
            String c10 = i.c.c(str, str2);
            i.a aVar = new i.a();
            for (int i10 = 0; i10 < R.k8(); i10++) {
                if (c10.equals(i.c.f(R.w8(i10).getSchemaType()))) {
                    w1.b bVar = (w1.b) R.w8(i10).O();
                    bVar.n9(bVar.getSchemaType().substring(c10.length()));
                    for (int i11 = 0; i11 < bVar.m1(); i11++) {
                        PropertyConfigProto.b bVar2 = (PropertyConfigProto.b) bVar.M0(i11).O();
                        if (!bVar2.getSchemaType().isEmpty()) {
                            bVar2.q9(bVar2.getSchemaType().substring(c10.length()));
                            bVar.l9(i11, bVar2);
                        }
                    }
                    AppSearchSchema d10 = androidx.appsearch.localstorage.converter.c.d(bVar);
                    aVar.d(R.w8(i10).getVersion());
                    aVar.a(d10);
                }
            }
            return aVar.b();
        } finally {
            this.f1972a.readLock().unlock();
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @GuardedBy("mReadWriteLock")
    public s1 R() throws AppSearchException {
        this.f1973b.b("getSchema, request");
        d0 q10 = this.f1976e.q();
        this.f1973b.d("getSchema, response", q10.getStatus(), q10);
        l(q10.getStatus(), StatusProto.Code.OK, StatusProto.Code.NOT_FOUND);
        return q10.getSchema();
    }

    @NonNull
    public androidx.appsearch.app.v U(@NonNull String str, @NonNull String str2) throws AppSearchException {
        v.a aVar;
        androidx.appsearch.app.v b02;
        this.f1972a.readLock().lock();
        try {
            F2();
            Set set = N().get(str);
            if (set == null) {
                aVar = new v.a();
            } else if (!set.contains(str2)) {
                aVar = new v.a();
            } else {
                Set set2 = this.f1978g.get(i.c.c(str, str2));
                if (set2 != null) {
                    if (!set2.isEmpty()) {
                        b02 = b0(O(), set2);
                        return b02;
                    }
                }
                aVar = new v.a();
            }
            b02 = aVar.a();
            return b02;
        } finally {
            this.f1972a.readLock().unlock();
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @GuardedBy("mReadWriteLock")
    public void X1(@NonNull p1.b bVar, @NonNull Set<String> set, @NonNull Set<String> set2) {
        androidx.collection.c<String> cVar = new androidx.collection.c<>(this.f1978g.keySet());
        cVar.retainAll(set);
        ArrayList arrayList = new ArrayList();
        for (String str : cVar) {
            for (v2 next : bVar.U0()) {
                String schemaType = next.getSchemaType();
                boolean equals = schemaType.equals("*");
                if (!equals) {
                    schemaType = str + schemaType;
                }
                if (equals || set2.contains(schemaType)) {
                    arrayList.add((v2) ((v2.b) next.O()).i9(schemaType).c());
                }
            }
        }
        bVar.q9().d9(arrayList);
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x00e3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a1(@androidx.annotation.NonNull java.lang.String r21, @androidx.annotation.NonNull java.lang.String r22, @androidx.annotation.NonNull androidx.appsearch.app.g r23, @androidx.annotation.Nullable androidx.appsearch.localstorage.c r24) throws androidx.appsearch.exceptions.AppSearchException {
        /*
            r20 = this;
            r1 = r20
            r0 = r21
            r2 = r24
            if (r2 == 0) goto L_0x0010
            androidx.appsearch.localstorage.stats.b$a r3 = new androidx.appsearch.localstorage.stats.b$a
            r4 = r22
            r3.<init>(r0, r4)
            goto L_0x0013
        L_0x0010:
            r4 = r22
            r3 = 0
        L_0x0013:
            long r5 = android.os.SystemClock.elapsedRealtime()
            java.util.concurrent.locks.ReadWriteLock r7 = r1.f1972a
            java.util.concurrent.locks.Lock r7 = r7.writeLock()
            r7.lock()
            r20.F2()     // Catch:{ all -> 0x00d5 }
            long r7 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x00d5 }
            com.google.android.icing.proto.o r9 = androidx.appsearch.localstorage.converter.a.b(r23)     // Catch:{ all -> 0x00d5 }
            com.google.android.icing.protobuf.GeneratedMessageLite$b r9 = r9.O()     // Catch:{ all -> 0x00d5 }
            com.google.android.icing.proto.o$b r9 = (com.google.android.icing.proto.o.b) r9     // Catch:{ all -> 0x00d5 }
            long r10 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x00d5 }
            long r12 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x00d5 }
            java.lang.String r4 = i.c.c(r21, r22)     // Catch:{ all -> 0x00d5 }
            i.c.a(r9, r4)     // Catch:{ all -> 0x00d5 }
            long r14 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x00d5 }
            com.google.android.icing.protobuf.GeneratedMessageLite r9 = r9.c()     // Catch:{ all -> 0x00d5 }
            com.google.android.icing.proto.o r9 = (com.google.android.icing.proto.o) r9     // Catch:{ all -> 0x00d5 }
            r16 = r5
            java.lang.String r5 = r9.getUri()     // Catch:{ all -> 0x00d3 }
            int r6 = r9.o0()     // Catch:{ all -> 0x00d3 }
            int r5 = r1.B(r0, r5, r6)     // Catch:{ all -> 0x00d3 }
            k.c r6 = r1.f1973b     // Catch:{ all -> 0x00d3 }
            java.lang.String r2 = "putDocument, request"
            r18 = r12
            java.lang.String r12 = r9.getUri()     // Catch:{ all -> 0x00cf }
            r6.d(r2, r12, r9)     // Catch:{ all -> 0x00cf }
            com.google.android.icing.IcingSearchEngine r2 = r1.f1976e     // Catch:{ all -> 0x00cf }
            com.google.android.icing.proto.g1 r2 = r2.C(r9)     // Catch:{ all -> 0x00cf }
            k.c r6 = r1.f1973b     // Catch:{ all -> 0x00cf }
            java.lang.String r12 = "putDocument, response"
            com.google.android.icing.proto.StatusProto r13 = r2.getStatus()     // Catch:{ all -> 0x00cf }
            r6.d(r12, r13, r2)     // Catch:{ all -> 0x00cf }
            java.util.Map<java.lang.String, java.util.Set<java.lang.String>> r6 = r1.f1978g     // Catch:{ all -> 0x00cf }
            java.lang.String r9 = r9.U()     // Catch:{ all -> 0x00cf }
            j(r6, r4, r9)     // Catch:{ all -> 0x00cf }
            java.util.Map<java.lang.String, java.lang.Integer> r4 = r1.f1979h     // Catch:{ all -> 0x00cf }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x00cf }
            r4.put(r0, r5)     // Catch:{ all -> 0x00cf }
            if (r3 == 0) goto L_0x00a9
            com.google.android.icing.proto.StatusProto r0 = r2.getStatus()     // Catch:{ all -> 0x00cf }
            int r0 = z2(r0)     // Catch:{ all -> 0x00cf }
            androidx.appsearch.localstorage.stats.b$a r0 = r3.j(r0)     // Catch:{ all -> 0x00cf }
            long r10 = r10 - r7
            int r4 = (int) r10     // Catch:{ all -> 0x00cf }
            androidx.appsearch.localstorage.stats.b$a r0 = r0.b(r4)     // Catch:{ all -> 0x00cf }
            long r14 = r14 - r18
            int r4 = (int) r14     // Catch:{ all -> 0x00cf }
            r0.i(r4)     // Catch:{ all -> 0x00cf }
            com.google.android.icing.proto.e1 r0 = r2.E7()     // Catch:{ all -> 0x00cf }
            androidx.appsearch.localstorage.d.e(r0, r3)     // Catch:{ all -> 0x00cf }
        L_0x00a9:
            com.google.android.icing.proto.StatusProto r0 = r2.getStatus()     // Catch:{ all -> 0x00cf }
            x(r0)     // Catch:{ all -> 0x00cf }
            java.util.concurrent.locks.ReadWriteLock r0 = r1.f1972a
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.unlock()
            r2 = r24
            if (r2 == 0) goto L_0x00ce
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r4 = r4 - r16
            int r0 = (int) r4
            r3.k(r0)
            androidx.appsearch.localstorage.stats.b r0 = r3.a()
            r2.a(r0)
        L_0x00ce:
            return
        L_0x00cf:
            r0 = move-exception
            r2 = r24
            goto L_0x00d8
        L_0x00d3:
            r0 = move-exception
            goto L_0x00d8
        L_0x00d5:
            r0 = move-exception
            r16 = r5
        L_0x00d8:
            java.util.concurrent.locks.ReadWriteLock r4 = r1.f1972a
            java.util.concurrent.locks.Lock r4 = r4.writeLock()
            r4.unlock()
            if (r2 == 0) goto L_0x00f4
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r4 = r4 - r16
            int r4 = (int) r4
            r3.k(r4)
            androidx.appsearch.localstorage.stats.b r3 = r3.a()
            r2.a(r3)
        L_0x00f4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appsearch.localstorage.b.a1(java.lang.String, java.lang.String, androidx.appsearch.app.g, androidx.appsearch.localstorage.c):void");
    }

    public void close() {
        this.f1972a.writeLock().lock();
        try {
            if (this.f1982k) {
                this.f1972a.writeLock().unlock();
                return;
            }
            E0(PersistType.Code.FULL);
            this.f1973b.b("icingSearchEngine.close, request");
            this.f1976e.close();
            this.f1973b.b("icingSearchEngine.close, response");
            this.f1982k = true;
            this.f1972a.writeLock().unlock();
        } catch (AppSearchException e10) {
            Log.w(f1969l, "Error when closing AppSearchImpl.", e10);
        } catch (Throwable th2) {
            this.f1972a.writeLock().unlock();
            throw th2;
        }
    }

    @NonNull
    public androidx.appsearch.app.v d0(@NonNull String str) throws AppSearchException {
        androidx.appsearch.app.v b02;
        v.a aVar;
        this.f1972a.readLock().lock();
        try {
            F2();
            Set<String> set = N().get(str);
            if (set == null) {
                aVar = new v.a();
            } else {
                androidx.collection.c cVar = new androidx.collection.c();
                for (String c10 : set) {
                    Set set2 = this.f1978g.get(i.c.c(str, c10));
                    if (set2 != null) {
                        cVar.addAll(set2);
                    }
                }
                if (cVar.isEmpty()) {
                    aVar = new v.a();
                } else {
                    b02 = b0(O(), cVar);
                    return b02;
                }
            }
            b02 = aVar.a();
            return b02;
        } finally {
            this.f1972a.readLock().unlock();
        }
    }

    @NonNull
    public androidx.appsearch.app.r g1(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull SearchSpec searchSpec, @Nullable c cVar) throws AppSearchException {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        SearchStats.a c10 = cVar != null ? new SearchStats.a(1, str).c(str2) : null;
        this.f1972a.readLock().lock();
        try {
            F2();
            List<String> c11 = searchSpec.c();
            if (c11.isEmpty() || c11.contains(str)) {
                androidx.appsearch.app.r A = A(Collections.singleton(i.c.c(str, str2)), C(i.c.c(str, str2), searchSpec), str3, searchSpec, c10);
                a(str, A.b());
                this.f1972a.readLock().unlock();
                if (cVar != null) {
                    c10.u((int) (SystemClock.elapsedRealtime() - elapsedRealtime));
                    cVar.c(c10.a());
                }
                return A;
            }
            if (cVar != null) {
                c10.s(8);
            }
            return new androidx.appsearch.app.r(Bundle.EMPTY);
        } finally {
            this.f1972a.readLock().unlock();
            if (cVar != null) {
                c10.u((int) (SystemClock.elapsedRealtime() - elapsedRealtime));
                cVar.c(c10.a());
            }
        }
    }

    @NonNull
    public androidx.appsearch.app.r l0(@NonNull String str, @NonNull SearchSpec searchSpec, @NonNull String str2, @Nullable j.a aVar, int i10, boolean z10, @Nullable c cVar) throws AppSearchException {
        String str3 = str2;
        c cVar2 = cVar;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        SearchStats.a aVar2 = cVar2 != null ? new SearchStats.a(2, str3) : null;
        this.f1972a.readLock().lock();
        try {
            F2();
            androidx.collection.c cVar3 = new androidx.collection.c(searchSpec.c());
            Set cVar4 = new androidx.collection.c();
            if (cVar3.isEmpty()) {
                cVar4 = this.f1978g.keySet();
            } else {
                for (String next : this.f1978g.keySet()) {
                    if (cVar3.contains(i.c.e(next))) {
                        cVar4.add(next);
                    }
                }
            }
            androidx.collection.c cVar5 = new androidx.collection.c();
            Iterator it2 = cVar4.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                String str4 = (String) it2.next();
                List<String> d10 = searchSpec.d();
                if (d10.isEmpty()) {
                    cVar5.addAll(this.f1977f.get(str4).keySet());
                } else {
                    for (int i11 = 0; i11 < d10.size(); i11++) {
                        cVar5.add(str4 + d10.get(i11));
                    }
                }
            }
            Iterator it3 = cVar5.iterator();
            while (it3.hasNext()) {
                String str5 = (String) it3.next();
                String e10 = i.c.e(str5);
                if (!(e10.equals(str3) ? true : aVar == null ? false : aVar.a(e10, i.c.d(str5), str5, i10, z10))) {
                    it3.remove();
                }
            }
            androidx.appsearch.app.r A = A(cVar4, cVar5, str, searchSpec, aVar2);
            a(str3, A.b());
            return A;
        } finally {
            this.f1972a.readLock().unlock();
            if (cVar2 != null) {
                aVar2.u((int) (SystemClock.elapsedRealtime() - elapsedRealtime));
                cVar2.c(aVar2.a());
            }
        }
    }

    public void m(int i10, @Nullable a.C0018a aVar) throws AppSearchException {
        this.f1972a.writeLock().lock();
        try {
            int i11 = this.f1981j + i10;
            this.f1981j = i11;
            if (i11 >= 100) {
                q(aVar);
            }
        } finally {
            this.f1972a.writeLock().unlock();
        }
    }

    public void q(@Nullable a.C0018a aVar) throws AppSearchException {
        this.f1972a.writeLock().lock();
        try {
            x M = M();
            x(M.getStatus());
            this.f1981j = 0;
            if (this.f1974c.a(M)) {
                D0(aVar);
            }
        } finally {
            this.f1972a.writeLock().unlock();
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @GuardedBy("mReadWriteLock")
    public boolean u2(@NonNull d2.b bVar, @NonNull Set<String> set, @NonNull Set<String> set2) {
        androidx.collection.c<String> cVar = new androidx.collection.c<>(this.f1978g.keySet());
        cVar.retainAll(set);
        if (cVar.isEmpty() || set2.isEmpty()) {
            return false;
        }
        bVar.k9();
        bVar.d9(set2);
        List<String> Y6 = bVar.Y6();
        bVar.i9();
        for (String str : cVar) {
            Set set3 = this.f1978g.get(str);
            if (set3 != null) {
                if (Y6.isEmpty()) {
                    bVar.c9(set3);
                } else {
                    for (int i10 = 0; i10 < Y6.size(); i10++) {
                        String str2 = str + Y6.get(i10);
                        if (set3.contains(str2)) {
                            bVar.e9(str2);
                        }
                    }
                }
            }
        }
        return bVar.v3() != 0;
    }

    public void v1(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @Nullable RemoveStats.a aVar) throws AppSearchException {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f1972a.writeLock().lock();
        try {
            F2();
            String str5 = i.c.c(str, str2) + str3;
            if (this.f1973b.a()) {
                this.f1973b.c("removeById, request", str5 + ", " + str4);
            }
            com.google.android.icing.proto.i a10 = this.f1976e.a(str5, str4);
            this.f1973b.d("removeById, response", a10.getStatus(), a10);
            if (aVar != null) {
                aVar.e(z2(a10.getStatus()));
                d.b(a10.F(), aVar);
            }
            x(a10.getStatus());
            J2(str, 1);
        } finally {
            this.f1972a.writeLock().unlock();
            if (aVar != null) {
                aVar.f((int) (SystemClock.elapsedRealtime() - elapsedRealtime));
            }
        }
    }

    @NonNull
    public u w2(@NonNull String str, @NonNull String str2, @NonNull List<AppSearchSchema> list, @Nullable j.a aVar, @NonNull List<String> list2, @NonNull Map<String, List<l>> map, boolean z10, int i10, @Nullable d.a aVar2) throws AppSearchException {
        int i11;
        String c10;
        f2 N;
        this.f1972a.writeLock().lock();
        try {
            F2();
            s1.b bVar = (s1.b) R().O();
            s1.b P9 = s1.P9();
            i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                P9.g9(androidx.appsearch.localstorage.converter.c.h(list.get(i12), i10));
            }
            c10 = i.c.c(str, str2);
            a j22 = j2(c10, bVar, (s1) P9.c());
            s1 s1Var = (s1) bVar.c();
            this.f1973b.d("setSchema, request", Integer.valueOf(s1Var.k8()), s1Var);
            N = this.f1976e.N(s1Var, z10);
            this.f1973b.d("setSchema, response", N.getStatus(), N);
            if (aVar2 != null) {
                aVar2.h(z2(N.getStatus()));
                d.g(N, aVar2);
            }
            x(N.getStatus());
            for (w1 h10 : j22.f1984b.values()) {
                h(this.f1977f, c10, h10);
            }
            for (String H1 : j22.f1983a) {
                H1(this.f1977f, c10, H1);
            }
            if (aVar != null) {
                androidx.collection.c cVar = new androidx.collection.c(list2.size());
                while (i11 < list2.size()) {
                    cVar.add(c10 + list2.get(i11));
                    i11++;
                }
                androidx.collection.a aVar3 = new androidx.collection.a(map.size());
                for (Map.Entry next : map.entrySet()) {
                    aVar3.put(c10 + ((String) next.getKey()), (List) next.getValue());
                }
                aVar.b(str, str2, cVar, aVar3);
            }
        } catch (AppSearchException e10) {
            boolean z11 = N.getStatus().V() == StatusProto.Code.FAILED_PRECONDITION;
            if (N.X4() > 0 || N.f3() > 0) {
                i11 = 1;
            }
            if (!z11 || i11 == 0) {
                throw e10;
            }
        } catch (Throwable th2) {
            this.f1972a.writeLock().unlock();
            throw th2;
        }
        u a10 = f.a(N, c10);
        this.f1972a.writeLock().unlock();
        return a10;
    }

    public void x0(@NonNull String str, long j10) throws AppSearchException {
        this.f1972a.readLock().lock();
        try {
            F2();
            this.f1973b.c("invalidateNextPageToken, request", Long.valueOf(j10));
            r(str, j10);
            this.f1976e.z(j10);
            synchronized (this.f1980i) {
                this.f1980i.get(str).remove(Long.valueOf(j10));
            }
            this.f1972a.readLock().unlock();
        } catch (Throwable th2) {
            this.f1972a.readLock().unlock();
            throw th2;
        }
    }

    public void x1(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull SearchSpec searchSpec, @Nullable RemoveStats.a aVar) throws AppSearchException {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f1972a.writeLock().lock();
        try {
            F2();
            List<String> c10 = searchSpec.c();
            if (c10.isEmpty() || c10.contains(str)) {
                d2.b n92 = ((d2.b) e.d(searchSpec).O()).n9(str3);
                String c11 = i.c.c(str, str2);
                if (!u2(n92, Collections.singleton(c11), C(c11, searchSpec))) {
                    this.f1972a.writeLock().unlock();
                    if (aVar != null) {
                        aVar.f((int) (SystemClock.elapsedRealtime() - elapsedRealtime));
                        return;
                    }
                    return;
                }
                d2 d2Var = (d2) n92.c();
                this.f1973b.c("removeByQuery, request", d2Var);
                com.google.android.icing.proto.c e10 = this.f1976e.e(d2Var);
                this.f1973b.d("removeByQuery, response", e10.getStatus(), e10);
                if (aVar != null) {
                    aVar.e(z2(e10.getStatus()));
                    d.a(e10.m8(), aVar);
                }
                l(e10.getStatus(), StatusProto.Code.OK, StatusProto.Code.NOT_FOUND);
                J2(str, e10.m8().Z0());
                this.f1972a.writeLock().unlock();
                if (aVar != null) {
                    aVar.f((int) (SystemClock.elapsedRealtime() - elapsedRealtime));
                }
            }
        } finally {
            this.f1972a.writeLock().unlock();
            if (aVar != null) {
                aVar.f((int) (SystemClock.elapsedRealtime() - elapsedRealtime));
            }
        }
    }

    public void y(@NonNull String str) throws AppSearchException {
        this.f1972a.writeLock().lock();
        try {
            F2();
            Set<String> keySet = N().keySet();
            if (keySet.contains(str)) {
                keySet.remove(str);
                L0(keySet);
            }
        } finally {
            this.f1972a.writeLock().unlock();
        }
    }
}

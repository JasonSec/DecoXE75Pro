package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.y1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

@RequiresApi(21)
public final class n2 {

    /* renamed from: c  reason: collision with root package name */
    private static final String f4304c = "UseCaseAttachState";

    /* renamed from: a  reason: collision with root package name */
    private final String f4305a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, b> f4306b = new LinkedHashMap();

    private interface a {
        boolean a(b bVar);
    }

    private static final class b {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final SessionConfig f4307a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final o2<?> f4308b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f4309c = false;

        /* renamed from: d  reason: collision with root package name */
        private boolean f4310d = false;

        b(@NonNull SessionConfig sessionConfig, @NonNull o2<?> o2Var) {
            this.f4307a = sessionConfig;
            this.f4308b = o2Var;
        }

        /* access modifiers changed from: package-private */
        public boolean a() {
            return this.f4310d;
        }

        /* access modifiers changed from: package-private */
        public boolean b() {
            return this.f4309c;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public SessionConfig c() {
            return this.f4307a;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public o2<?> d() {
            return this.f4308b;
        }

        /* access modifiers changed from: package-private */
        public void e(boolean z10) {
            this.f4310d = z10;
        }

        /* access modifiers changed from: package-private */
        public void f(boolean z10) {
            this.f4309c = z10;
        }
    }

    public n2(@NonNull String str) {
        this.f4305a = str;
    }

    private b i(@NonNull String str, @NonNull SessionConfig sessionConfig, @NonNull o2<?> o2Var) {
        b bVar = this.f4306b.get(str);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(sessionConfig, o2Var);
        this.f4306b.put(str, bVar2);
        return bVar2;
    }

    private Collection<SessionConfig> j(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : this.f4306b.entrySet()) {
            if (aVar == null || aVar.a((b) next.getValue())) {
                arrayList.add(((b) next.getValue()).c());
            }
        }
        return arrayList;
    }

    private Collection<o2<?>> k(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : this.f4306b.entrySet()) {
            if (aVar == null || aVar.a((b) next.getValue())) {
                arrayList.add(((b) next.getValue()).d());
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean m(b bVar) {
        return bVar.a() && bVar.b();
    }

    @NonNull
    public SessionConfig.f d() {
        SessionConfig.f fVar = new SessionConfig.f();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : this.f4306b.entrySet()) {
            b bVar = (b) next.getValue();
            if (bVar.a() && bVar.b()) {
                fVar.a(bVar.c());
                arrayList.add((String) next.getKey());
            }
        }
        y1.a(f4304c, "Active and attached use case: " + arrayList + " for camera: " + this.f4305a);
        return fVar;
    }

    @NonNull
    public Collection<SessionConfig> e() {
        return Collections.unmodifiableCollection(j(new m2()));
    }

    @NonNull
    public SessionConfig.f f() {
        SessionConfig.f fVar = new SessionConfig.f();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : this.f4306b.entrySet()) {
            b bVar = (b) next.getValue();
            if (bVar.b()) {
                fVar.a(bVar.c());
                arrayList.add((String) next.getKey());
            }
        }
        y1.a(f4304c, "All use case: " + arrayList + " for camera: " + this.f4305a);
        return fVar;
    }

    @NonNull
    public Collection<SessionConfig> g() {
        return Collections.unmodifiableCollection(j(new k2()));
    }

    @NonNull
    public Collection<o2<?>> h() {
        return Collections.unmodifiableCollection(k(new l2()));
    }

    public boolean l(@NonNull String str) {
        if (!this.f4306b.containsKey(str)) {
            return false;
        }
        return this.f4306b.get(str).b();
    }

    public void p(@NonNull String str) {
        this.f4306b.remove(str);
    }

    public void q(@NonNull String str, @NonNull SessionConfig sessionConfig, @NonNull o2<?> o2Var) {
        i(str, sessionConfig, o2Var).e(true);
    }

    public void r(@NonNull String str, @NonNull SessionConfig sessionConfig, @NonNull o2<?> o2Var) {
        i(str, sessionConfig, o2Var).f(true);
    }

    public void s(@NonNull String str) {
        if (this.f4306b.containsKey(str)) {
            b bVar = this.f4306b.get(str);
            bVar.f(false);
            if (!bVar.a()) {
                this.f4306b.remove(str);
            }
        }
    }

    public void t(@NonNull String str) {
        if (this.f4306b.containsKey(str)) {
            b bVar = this.f4306b.get(str);
            bVar.e(false);
            if (!bVar.b()) {
                this.f4306b.remove(str);
            }
        }
    }

    public void u(@NonNull String str, @NonNull SessionConfig sessionConfig, @NonNull o2<?> o2Var) {
        if (this.f4306b.containsKey(str)) {
            b bVar = new b(sessionConfig, o2Var);
            b bVar2 = this.f4306b.get(str);
            bVar.f(bVar2.b());
            bVar.e(bVar2.a());
            this.f4306b.put(str, bVar);
        }
    }
}

package com.google.mlkit.vision.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.inject.Provider;
import com.google.mlkit.common.sdkinternal.ClientPriority;
import com.google.mlkit.common.sdkinternal.j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

@KeepForSdk
public class f {

    /* renamed from: a  reason: collision with root package name */
    private final Map f26702a = new HashMap();

    @KeepForSdk
    public interface a<DetectorT extends c, OptionsT extends b<DetectorT>> {
        @NonNull
        @KeepForSdk
        DetectorT a(@NonNull OptionsT optionst);
    }

    @KeepForSdk
    public interface b<DetectorT> {
    }

    @KeepForSdk
    public interface c {
    }

    @KeepForSdk
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private final Class f26703a;

        /* renamed from: b  reason: collision with root package name */
        private final Provider f26704b;
        @ClientPriority

        /* renamed from: c  reason: collision with root package name */
        private final int f26705c;

        @KeepForSdk
        public <DetectorT extends c, OptionsT extends b<DetectorT>> d(@NonNull Class<? extends OptionsT> cls, @NonNull Provider<? extends a<DetectorT, OptionsT>> provider) {
            this(cls, provider, 100);
        }

        @KeepForSdk
        public <DetectorT extends c, OptionsT extends b<DetectorT>> d(@NonNull Class<? extends OptionsT> cls, @NonNull Provider<? extends a<DetectorT, OptionsT>> provider, @ClientPriority int i10) {
            this.f26703a = cls;
            this.f26704b = provider;
            this.f26705c = i10;
        }

        /* access modifiers changed from: package-private */
        @ClientPriority
        public final int a() {
            return this.f26705c;
        }

        /* access modifiers changed from: package-private */
        public final Provider b() {
            return this.f26704b;
        }

        /* access modifiers changed from: package-private */
        public final Class c() {
            return this.f26703a;
        }
    }

    f(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            d dVar = (d) it2.next();
            Class c10 = dVar.c();
            if (!this.f26702a.containsKey(c10) || dVar.a() >= ((Integer) Preconditions.checkNotNull((Integer) hashMap.get(c10))).intValue()) {
                this.f26702a.put(c10, dVar.b());
                hashMap.put(c10, Integer.valueOf(dVar.a()));
            }
        }
    }

    @NonNull
    @KeepForSdk
    public static synchronized f b() {
        f fVar;
        synchronized (f.class) {
            fVar = (f) j.c().a(f.class);
        }
        return fVar;
    }

    @NonNull
    @KeepForSdk
    public <DetectorT extends c, OptionsT extends b<DetectorT>> DetectorT a(@NonNull OptionsT optionst) {
        return ((a) ((Provider) Preconditions.checkNotNull((Provider) this.f26702a.get(optionst.getClass()))).get()).a(optionst);
    }
}

package androidx.camera.core.impl;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.HashMap;
import java.util.Map;

@RequiresApi(21)
public final class x0 {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f4540a = new Object();
    @GuardedBy("LOCK")

    /* renamed from: b  reason: collision with root package name */
    private static final Map<Object, t> f4541b = new HashMap();

    private x0() {
    }

    public static void a(@NonNull Object obj, @NonNull t tVar) {
        synchronized (f4540a) {
            f4541b.put(obj, tVar);
        }
    }

    @NonNull
    public static t b(@NonNull Object obj) {
        t tVar;
        synchronized (f4540a) {
            tVar = f4541b.get(obj);
        }
        return tVar == null ? t.f4341a : tVar;
    }
}

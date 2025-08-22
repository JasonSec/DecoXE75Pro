package androidx.camera.view;

import android.content.Context;
import android.view.OrientationEventListener;
import androidx.annotation.CheckResult;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

@RequiresApi(21)
public final class v {

    /* renamed from: a  reason: collision with root package name */
    final Object f5337a = new Object();
    @VisibleForTesting
    @GuardedBy("mLock")
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    final OrientationEventListener f5338b;
    @GuardedBy("mLock")
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final Map<b, c> f5339c = new HashMap();
    @VisibleForTesting

    /* renamed from: d  reason: collision with root package name */
    boolean f5340d = false;

    class a extends OrientationEventListener {

        /* renamed from: c  reason: collision with root package name */
        private static final int f5341c = -1;

        /* renamed from: a  reason: collision with root package name */
        private int f5342a = -1;

        a(Context context) {
            super(context);
        }

        public void onOrientationChanged(int i10) {
            int b10;
            ArrayList<c> arrayList;
            if (i10 != -1 && this.f5342a != (b10 = v.b(i10))) {
                this.f5342a = b10;
                synchronized (v.this.f5337a) {
                    arrayList = new ArrayList<>(v.this.f5339c.values());
                }
                if (!arrayList.isEmpty()) {
                    for (c d10 : arrayList) {
                        d10.d(b10);
                    }
                }
            }
        }
    }

    public interface b {
        void a(int i10);
    }

    private static class c {

        /* renamed from: a  reason: collision with root package name */
        private final b f5344a;

        /* renamed from: b  reason: collision with root package name */
        private final Executor f5345b;

        /* renamed from: c  reason: collision with root package name */
        private final AtomicBoolean f5346c = new AtomicBoolean(true);

        c(b bVar, Executor executor) {
            this.f5344a = bVar;
            this.f5345b = executor;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void c(int i10) {
            if (this.f5346c.get()) {
                this.f5344a.a(i10);
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            this.f5346c.set(false);
        }

        /* access modifiers changed from: package-private */
        public void d(int i10) {
            this.f5345b.execute(new w(this, i10));
        }
    }

    public v(@NonNull Context context) {
        this.f5338b = new a(context);
    }

    @VisibleForTesting
    static int b(int i10) {
        if (i10 >= 315 || i10 < 45) {
            return 0;
        }
        if (i10 >= 225) {
            return 1;
        }
        return i10 >= 135 ? 2 : 3;
    }

    @CheckResult
    public boolean a(@NonNull Executor executor, @NonNull b bVar) {
        synchronized (this.f5337a) {
            if (!this.f5338b.canDetectOrientation() && !this.f5340d) {
                return false;
            }
            this.f5339c.put(bVar, new c(bVar, executor));
            this.f5338b.enable();
            return true;
        }
    }

    public void c(@NonNull b bVar) {
        synchronized (this.f5337a) {
            c cVar = this.f5339c.get(bVar);
            if (cVar != null) {
                cVar.b();
                this.f5339c.remove(bVar);
            }
            if (this.f5339c.isEmpty()) {
                this.f5338b.disable();
            }
        }
    }
}

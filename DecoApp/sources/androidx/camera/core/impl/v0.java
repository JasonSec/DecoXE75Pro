package androidx.camera.core.impl;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.utils.futures.c;
import androidx.camera.core.impl.utils.futures.f;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@RequiresApi(21)
public final class v0 {

    class a implements c<List<Surface>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f4537a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CallbackToFutureAdapter.a f4538b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ScheduledFuture f4539c;

        a(boolean z10, CallbackToFutureAdapter.a aVar, ScheduledFuture scheduledFuture) {
            this.f4537a = z10;
            this.f4538b = aVar;
            this.f4539c = scheduledFuture;
        }

        public void a(@NonNull Throwable th2) {
            this.f4538b.c(Collections.unmodifiableList(Collections.emptyList()));
            this.f4539c.cancel(true);
        }

        /* renamed from: b */
        public void onSuccess(@Nullable List<Surface> list) {
            ArrayList arrayList = new ArrayList(list);
            if (this.f4537a) {
                arrayList.removeAll(Collections.singleton((Object) null));
            }
            this.f4538b.c(arrayList);
            this.f4539c.cancel(true);
        }
    }

    private v0() {
    }

    public static void e(@NonNull List<DeferrableSurface> list) {
        for (DeferrableSurface d10 : list) {
            d10.d();
        }
    }

    public static void f(@NonNull List<DeferrableSurface> list) throws DeferrableSurface.SurfaceClosedException {
        if (!list.isEmpty()) {
            int i10 = 0;
            do {
                try {
                    list.get(i10).k();
                    i10++;
                } catch (DeferrableSurface.SurfaceClosedException e10) {
                    for (int i11 = i10 - 1; i11 >= 0; i11--) {
                        list.get(i11).d();
                    }
                    throw e10;
                }
            } while (i10 < list.size());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void g(e3.a aVar, CallbackToFutureAdapter.a aVar2, long j10) {
        if (!aVar.isDone()) {
            aVar2.f(new TimeoutException("Cannot complete surfaceList within " + j10));
            aVar.cancel(true);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Object j(List list, ScheduledExecutorService scheduledExecutorService, Executor executor, long j10, boolean z10, CallbackToFutureAdapter.a aVar) throws Exception {
        e3.a n10 = f.n(list);
        ScheduledFuture<?> schedule = scheduledExecutorService.schedule(new s0(executor, n10, aVar, j10), j10, TimeUnit.MILLISECONDS);
        aVar.a(new t0(n10), executor);
        f.b(n10, new a(z10, aVar, schedule), executor);
        return "surfaceList";
    }

    @NonNull
    public static e3.a<List<Surface>> k(@NonNull Collection<DeferrableSurface> collection, boolean z10, long j10, @NonNull Executor executor, @NonNull ScheduledExecutorService scheduledExecutorService) {
        ArrayList arrayList = new ArrayList();
        for (DeferrableSurface h10 : collection) {
            arrayList.add(f.j(h10.h()));
        }
        return CallbackToFutureAdapter.a(new u0(arrayList, scheduledExecutorService, executor, j10, z10));
    }

    public static boolean l(@NonNull List<DeferrableSurface> list) {
        try {
            f(list);
            return true;
        } catch (DeferrableSurface.SurfaceClosedException unused) {
            return false;
        }
    }
}

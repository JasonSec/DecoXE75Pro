package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.utils.futures.f;
import e3.a;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

@RequiresApi(21)
public final class o0<T> implements u1<T> {

    /* renamed from: b  reason: collision with root package name */
    private static final o0<Object> f4311b = new o0<>((Object) null);

    /* renamed from: c  reason: collision with root package name */
    private static final String f4312c = "ConstantObservable";

    /* renamed from: a  reason: collision with root package name */
    private final a<T> f4313a;

    private o0(@Nullable T t10) {
        this.f4313a = f.h(t10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e(u1.a aVar) {
        try {
            aVar.a(this.f4313a.get());
        } catch (InterruptedException | ExecutionException e10) {
            aVar.onError(e10);
        }
    }

    @NonNull
    public static <U> u1<U> f(@Nullable U u10) {
        return u10 == null ? f4311b : new o0(u10);
    }

    @NonNull
    public a<T> a() {
        return this.f4313a;
    }

    public void b(@NonNull Executor executor, @NonNull u1.a<? super T> aVar) {
        this.f4313a.addListener(new n0(this, aVar), executor);
    }

    public void c(@NonNull u1.a<? super T> aVar) {
    }
}

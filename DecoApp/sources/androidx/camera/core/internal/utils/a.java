package androidx.camera.core.internal.utils;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.internal.utils.b;
import java.util.ArrayDeque;

public class a<T> implements b<T> {

    /* renamed from: e  reason: collision with root package name */
    private static final String f4593e = "ZslRingBuffer";

    /* renamed from: a  reason: collision with root package name */
    private final int f4594a;
    @GuardedBy("mLock")

    /* renamed from: b  reason: collision with root package name */
    private final ArrayDeque<T> f4595b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f4596c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    final b.a<T> f4597d;

    public a(int i10) {
        this(i10, (b.a) null);
    }

    public a(int i10, @Nullable b.a<T> aVar) {
        this.f4596c = new Object();
        this.f4594a = i10;
        this.f4595b = new ArrayDeque<>(i10);
        this.f4597d = aVar;
    }

    public int a() {
        return this.f4594a;
    }

    @NonNull
    public T b() {
        T removeLast;
        synchronized (this.f4596c) {
            removeLast = this.f4595b.removeLast();
        }
        return removeLast;
    }

    public void c(@NonNull T t10) {
        Object b10;
        synchronized (this.f4596c) {
            b10 = this.f4595b.size() >= this.f4594a ? b() : null;
            this.f4595b.addFirst(t10);
        }
        b.a<T> aVar = this.f4597d;
        if (aVar != null && b10 != null) {
            aVar.a(b10);
        }
    }

    public boolean isEmpty() {
        boolean isEmpty;
        synchronized (this.f4596c) {
            isEmpty = this.f4595b.isEmpty();
        }
        return isEmpty;
    }
}

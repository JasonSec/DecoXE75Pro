package hp;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.ReentrantLock;
import org.greenrobot.greendao.internal.c;

public class b<T> implements a<Long, T> {

    /* renamed from: a  reason: collision with root package name */
    private final c<Reference<T>> f98758a = new c<>();

    /* renamed from: b  reason: collision with root package name */
    private final ReentrantLock f98759b = new ReentrantLock();

    public void a(Iterable<Long> iterable) {
        this.f98759b.lock();
        try {
            for (Long longValue : iterable) {
                this.f98758a.f(longValue.longValue());
            }
        } finally {
            this.f98759b.unlock();
        }
    }

    public void clear() {
        this.f98759b.lock();
        try {
            this.f98758a.a();
        } finally {
            this.f98759b.unlock();
        }
    }

    public void d(int i10) {
        this.f98758a.g(i10);
    }

    /* JADX INFO: finally extract failed */
    /* renamed from: f */
    public boolean e(Long l10, T t10) {
        this.f98759b.lock();
        try {
            if (get(l10) != t10 || t10 == null) {
                this.f98759b.unlock();
                return false;
            }
            remove(l10);
            this.f98759b.unlock();
            return true;
        } catch (Throwable th2) {
            this.f98759b.unlock();
            throw th2;
        }
    }

    /* renamed from: g */
    public T get(Long l10) {
        return h(l10.longValue());
    }

    public T h(long j10) {
        this.f98759b.lock();
        try {
            Reference c10 = this.f98758a.c(j10);
            if (c10 != null) {
                return c10.get();
            }
            return null;
        } finally {
            this.f98759b.unlock();
        }
    }

    public T i(long j10) {
        Reference c10 = this.f98758a.c(j10);
        if (c10 != null) {
            return c10.get();
        }
        return null;
    }

    /* renamed from: j */
    public T c(Long l10) {
        return i(l10.longValue());
    }

    /* renamed from: k */
    public void put(Long l10, T t10) {
        l(l10.longValue(), t10);
    }

    public void l(long j10, T t10) {
        this.f98759b.lock();
        try {
            this.f98758a.e(j10, new WeakReference(t10));
        } finally {
            this.f98759b.unlock();
        }
    }

    public void lock() {
        this.f98759b.lock();
    }

    public void m(long j10, T t10) {
        this.f98758a.e(j10, new WeakReference(t10));
    }

    /* renamed from: n */
    public void b(Long l10, T t10) {
        m(l10.longValue(), t10);
    }

    /* renamed from: o */
    public void remove(Long l10) {
        this.f98759b.lock();
        try {
            this.f98758a.f(l10.longValue());
        } finally {
            this.f98759b.unlock();
        }
    }

    public void unlock() {
        this.f98759b.unlock();
    }
}

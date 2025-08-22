package hp;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

public class c<K, T> implements a<K, T> {

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<K, Reference<T>> f98760a = new HashMap<>();

    /* renamed from: b  reason: collision with root package name */
    private final ReentrantLock f98761b = new ReentrantLock();

    public void a(Iterable<K> iterable) {
        this.f98761b.lock();
        try {
            for (K remove : iterable) {
                this.f98760a.remove(remove);
            }
        } finally {
            this.f98761b.unlock();
        }
    }

    public void b(K k10, T t10) {
        this.f98760a.put(k10, new WeakReference(t10));
    }

    public T c(K k10) {
        Reference reference = this.f98760a.get(k10);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    public void clear() {
        this.f98761b.lock();
        try {
            this.f98760a.clear();
        } finally {
            this.f98761b.unlock();
        }
    }

    public void d(int i10) {
    }

    /* JADX INFO: finally extract failed */
    public boolean e(K k10, T t10) {
        this.f98761b.lock();
        try {
            if (get(k10) != t10 || t10 == null) {
                this.f98761b.unlock();
                return false;
            }
            remove(k10);
            this.f98761b.unlock();
            return true;
        } catch (Throwable th2) {
            this.f98761b.unlock();
            throw th2;
        }
    }

    public T get(K k10) {
        this.f98761b.lock();
        try {
            Reference reference = this.f98760a.get(k10);
            if (reference != null) {
                return reference.get();
            }
            return null;
        } finally {
            this.f98761b.unlock();
        }
    }

    public void lock() {
        this.f98761b.lock();
    }

    public void put(K k10, T t10) {
        this.f98761b.lock();
        try {
            this.f98760a.put(k10, new WeakReference(t10));
        } finally {
            this.f98761b.unlock();
        }
    }

    public void remove(K k10) {
        this.f98761b.lock();
        try {
            this.f98760a.remove(k10);
        } finally {
            this.f98761b.unlock();
        }
    }

    public void unlock() {
        this.f98761b.unlock();
    }
}

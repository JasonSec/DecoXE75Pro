package io.netty.util.internal;

import io.netty.util.Recycler;

public abstract class ObjectPool<T> {

    public interface Handle<T> {
        void recycle(T t10);
    }

    public interface ObjectCreator<T> {
        T newObject(Handle<T> handle);
    }

    private static final class RecyclerObjectPool<T> extends ObjectPool<T> {
        private final Recycler<T> recycler;

        RecyclerObjectPool(final ObjectCreator<T> objectCreator) {
            this.recycler = new Recycler<T>() {
                /* access modifiers changed from: protected */
                public T newObject(Recycler.a<T> aVar) {
                    return objectCreator.newObject(aVar);
                }
            };
        }

        public T get() {
            return this.recycler.get();
        }
    }

    ObjectPool() {
    }

    public static <T> ObjectPool<T> newPool(ObjectCreator<T> objectCreator) {
        return new RecyclerObjectPool((ObjectCreator) ObjectUtil.checkNotNull(objectCreator, "creator"));
    }

    public abstract T get();
}

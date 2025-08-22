package io.netty.channel.pool;

import io.netty.channel.pool.ChannelPool;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.GlobalEventExecutor;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ReadOnlyIterator;
import java.io.Closeable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

public abstract class AbstractChannelPoolMap<K, P extends ChannelPool> implements ChannelPoolMap<K, P>, Iterable<Map.Entry<K, P>>, Closeable {
    private final ConcurrentMap<K, P> map = PlatformDependent.newConcurrentHashMap();

    private static Future<Void> poolCloseAsyncIfSupported(ChannelPool channelPool) {
        if (channelPool instanceof SimpleChannelPool) {
            return ((SimpleChannelPool) channelPool).closeAsync();
        }
        try {
            channelPool.close();
            return GlobalEventExecutor.INSTANCE.newSucceededFuture(null);
        } catch (Exception e10) {
            return GlobalEventExecutor.INSTANCE.newFailedFuture(e10);
        }
    }

    private Future<Boolean> removeAsyncIfSupported(K k10) {
        ChannelPool channelPool = (ChannelPool) this.map.remove(ObjectUtil.checkNotNull(k10, "key"));
        if (channelPool == null) {
            return GlobalEventExecutor.INSTANCE.newSucceededFuture(Boolean.FALSE);
        }
        final Promise newPromise = GlobalEventExecutor.INSTANCE.newPromise();
        poolCloseAsyncIfSupported(channelPool).addListener(new GenericFutureListener<Future<? super Void>>() {
            public void operationComplete(Future<? super Void> future) throws Exception {
                if (future.isSuccess()) {
                    newPromise.setSuccess(Boolean.TRUE);
                } else {
                    newPromise.setFailure(future.cause());
                }
            }
        });
        return newPromise;
    }

    public final void close() {
        for (K removeAsyncIfSupported : this.map.keySet()) {
            removeAsyncIfSupported(removeAsyncIfSupported).syncUninterruptibly();
        }
    }

    public final boolean contains(K k10) {
        return this.map.containsKey(ObjectUtil.checkNotNull(k10, "key"));
    }

    public final P get(K k10) {
        P p10 = (ChannelPool) this.map.get(ObjectUtil.checkNotNull(k10, "key"));
        if (p10 != null) {
            return p10;
        }
        P newPool = newPool(k10);
        P p11 = (ChannelPool) this.map.putIfAbsent(k10, newPool);
        if (p11 == null) {
            return newPool;
        }
        poolCloseAsyncIfSupported(newPool);
        return p11;
    }

    public final boolean isEmpty() {
        return this.map.isEmpty();
    }

    public final Iterator<Map.Entry<K, P>> iterator() {
        return new ReadOnlyIterator(this.map.entrySet().iterator());
    }

    /* access modifiers changed from: protected */
    public abstract P newPool(K k10);

    public final boolean remove(K k10) {
        ChannelPool channelPool = (ChannelPool) this.map.remove(ObjectUtil.checkNotNull(k10, "key"));
        if (channelPool == null) {
            return false;
        }
        poolCloseAsyncIfSupported(channelPool);
        return true;
    }

    public final int size() {
        return this.map.size();
    }
}

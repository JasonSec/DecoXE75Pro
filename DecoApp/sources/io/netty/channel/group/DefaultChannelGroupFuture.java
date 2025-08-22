package io.netty.channel.group;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.BlockingOperationException;
import io.netty.util.concurrent.DefaultPromise;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.ImmediateEventExecutor;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

final class DefaultChannelGroupFuture extends DefaultPromise<Void> implements ChannelGroupFuture {
    private final ChannelFutureListener childListener = new ChannelFutureListener() {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        public void operationComplete(ChannelFuture channelFuture) throws Exception {
            boolean z10;
            boolean isSuccess = channelFuture.isSuccess();
            synchronized (DefaultChannelGroupFuture.this) {
                if (isSuccess) {
                    DefaultChannelGroupFuture.access$008(DefaultChannelGroupFuture.this);
                } else {
                    DefaultChannelGroupFuture.access$108(DefaultChannelGroupFuture.this);
                }
                z10 = DefaultChannelGroupFuture.this.successCount + DefaultChannelGroupFuture.this.failureCount == DefaultChannelGroupFuture.this.futures.size();
            }
            if (!z10) {
                return;
            }
            if (DefaultChannelGroupFuture.this.failureCount > 0) {
                ArrayList arrayList = new ArrayList(DefaultChannelGroupFuture.this.failureCount);
                for (ChannelFuture channelFuture2 : DefaultChannelGroupFuture.this.futures.values()) {
                    if (!channelFuture2.isSuccess()) {
                        arrayList.add(new DefaultEntry(channelFuture2.channel(), channelFuture2.cause()));
                    }
                }
                DefaultChannelGroupFuture.this.setFailure0(new ChannelGroupException(arrayList));
                return;
            }
            DefaultChannelGroupFuture.this.setSuccess0();
        }
    };
    /* access modifiers changed from: private */
    public int failureCount;
    /* access modifiers changed from: private */
    public final Map<Channel, ChannelFuture> futures;
    private final ChannelGroup group;
    /* access modifiers changed from: private */
    public int successCount;

    private static final class DefaultEntry<K, V> implements Map.Entry<K, V> {
        private final K key;
        private final V value;

        DefaultEntry(K k10, V v10) {
            this.key = k10;
            this.value = v10;
        }

        public K getKey() {
            return this.key;
        }

        public V getValue() {
            return this.value;
        }

        public V setValue(V v10) {
            throw new UnsupportedOperationException("read-only");
        }
    }

    DefaultChannelGroupFuture(ChannelGroup channelGroup, Collection<ChannelFuture> collection, EventExecutor eventExecutor) {
        super(eventExecutor);
        this.group = (ChannelGroup) ObjectUtil.checkNotNull(channelGroup, "group");
        ObjectUtil.checkNotNull(collection, "futures");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ChannelFuture next : collection) {
            linkedHashMap.put(next.channel(), next);
        }
        Map<Channel, ChannelFuture> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        this.futures = unmodifiableMap;
        for (ChannelFuture addListener : unmodifiableMap.values()) {
            addListener.addListener(this.childListener);
        }
        if (this.futures.isEmpty()) {
            setSuccess0();
        }
    }

    DefaultChannelGroupFuture(ChannelGroup channelGroup, Map<Channel, ChannelFuture> map, EventExecutor eventExecutor) {
        super(eventExecutor);
        this.group = channelGroup;
        Map<Channel, ChannelFuture> unmodifiableMap = Collections.unmodifiableMap(map);
        this.futures = unmodifiableMap;
        for (ChannelFuture addListener : unmodifiableMap.values()) {
            addListener.addListener(this.childListener);
        }
        if (this.futures.isEmpty()) {
            setSuccess0();
        }
    }

    static /* synthetic */ int access$008(DefaultChannelGroupFuture defaultChannelGroupFuture) {
        int i10 = defaultChannelGroupFuture.successCount;
        defaultChannelGroupFuture.successCount = i10 + 1;
        return i10;
    }

    static /* synthetic */ int access$108(DefaultChannelGroupFuture defaultChannelGroupFuture) {
        int i10 = defaultChannelGroupFuture.failureCount;
        defaultChannelGroupFuture.failureCount = i10 + 1;
        return i10;
    }

    /* access modifiers changed from: private */
    public void setFailure0(ChannelGroupException channelGroupException) {
        super.setFailure(channelGroupException);
    }

    /* access modifiers changed from: private */
    public void setSuccess0() {
        super.setSuccess(null);
    }

    public DefaultChannelGroupFuture addListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        super.addListener((GenericFutureListener) genericFutureListener);
        return this;
    }

    public DefaultChannelGroupFuture addListeners(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr) {
        super.addListeners((GenericFutureListener[]) genericFutureListenerArr);
        return this;
    }

    public DefaultChannelGroupFuture await() throws InterruptedException {
        super.await();
        return this;
    }

    public DefaultChannelGroupFuture awaitUninterruptibly() {
        super.awaitUninterruptibly();
        return this;
    }

    public ChannelGroupException cause() {
        return (ChannelGroupException) super.cause();
    }

    /* access modifiers changed from: protected */
    public void checkDeadLock() {
        EventExecutor executor = executor();
        if (executor != null && executor != ImmediateEventExecutor.INSTANCE && executor.inEventLoop()) {
            throw new BlockingOperationException();
        }
    }

    public ChannelFuture find(Channel channel) {
        return this.futures.get(channel);
    }

    public ChannelGroup group() {
        return this.group;
    }

    public synchronized boolean isPartialFailure() {
        int i10;
        i10 = this.failureCount;
        return (i10 == 0 || i10 == this.futures.size()) ? false : true;
    }

    public synchronized boolean isPartialSuccess() {
        int i10;
        i10 = this.successCount;
        return (i10 == 0 || i10 == this.futures.size()) ? false : true;
    }

    public Iterator<ChannelFuture> iterator() {
        return this.futures.values().iterator();
    }

    public DefaultChannelGroupFuture removeListener(GenericFutureListener<? extends Future<? super Void>> genericFutureListener) {
        super.removeListener((GenericFutureListener) genericFutureListener);
        return this;
    }

    public DefaultChannelGroupFuture removeListeners(GenericFutureListener<? extends Future<? super Void>>... genericFutureListenerArr) {
        super.removeListeners((GenericFutureListener[]) genericFutureListenerArr);
        return this;
    }

    public DefaultChannelGroupFuture setFailure(Throwable th2) {
        throw new IllegalStateException();
    }

    public DefaultChannelGroupFuture setSuccess(Void voidR) {
        throw new IllegalStateException();
    }

    public DefaultChannelGroupFuture sync() throws InterruptedException {
        super.sync();
        return this;
    }

    public DefaultChannelGroupFuture syncUninterruptibly() {
        super.syncUninterruptibly();
        return this;
    }

    public boolean tryFailure(Throwable th2) {
        throw new IllegalStateException();
    }

    public boolean trySuccess(Void voidR) {
        throw new IllegalStateException();
    }
}

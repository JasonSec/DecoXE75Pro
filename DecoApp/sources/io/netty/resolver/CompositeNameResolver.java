package io.netty.resolver;

import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;
import io.netty.util.concurrent.a;
import io.netty.util.internal.ObjectUtil;
import java.util.Arrays;
import java.util.List;

public final class CompositeNameResolver<T> extends SimpleNameResolver<T> {
    private final NameResolver<T>[] resolvers;

    public CompositeNameResolver(EventExecutor eventExecutor, NameResolver<T>... nameResolverArr) {
        super(eventExecutor);
        ObjectUtil.checkNotNull(nameResolverArr, "resolvers");
        for (int i10 = 0; i10 < nameResolverArr.length; i10++) {
            NameResolver<T> nameResolver = nameResolverArr[i10];
            ObjectUtil.checkNotNull(nameResolver, "resolvers[" + i10 + ']');
        }
        if (nameResolverArr.length >= 2) {
            this.resolvers = (NameResolver[]) nameResolverArr.clone();
            return;
        }
        throw new IllegalArgumentException("resolvers: " + Arrays.asList(nameResolverArr) + " (expected: at least 2 resolvers)");
    }

    /* access modifiers changed from: private */
    public void doResolveAllRec(final String str, final Promise<List<T>> promise, final int i10, Throwable th2) throws Exception {
        NameResolver<T>[] nameResolverArr = this.resolvers;
        if (i10 >= nameResolverArr.length) {
            promise.setFailure(th2);
        } else {
            nameResolverArr[i10].resolveAll(str).addListener(new a<List<T>>() {
                public void operationComplete(Future<List<T>> future) throws Exception {
                    if (future.isSuccess()) {
                        promise.setSuccess(future.getNow());
                    } else {
                        CompositeNameResolver.this.doResolveAllRec(str, promise, i10 + 1, future.cause());
                    }
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void doResolveRec(final String str, final Promise<T> promise, final int i10, Throwable th2) throws Exception {
        NameResolver<T>[] nameResolverArr = this.resolvers;
        if (i10 >= nameResolverArr.length) {
            promise.setFailure(th2);
        } else {
            nameResolverArr[i10].resolve(str).addListener(new a<T>() {
                public void operationComplete(Future<T> future) throws Exception {
                    if (future.isSuccess()) {
                        promise.setSuccess(future.getNow());
                    } else {
                        CompositeNameResolver.this.doResolveRec(str, promise, i10 + 1, future.cause());
                    }
                }
            });
        }
    }

    /* access modifiers changed from: protected */
    public void doResolve(String str, Promise<T> promise) throws Exception {
        doResolveRec(str, promise, 0, (Throwable) null);
    }

    /* access modifiers changed from: protected */
    public void doResolveAll(String str, Promise<List<T>> promise) throws Exception {
        doResolveAllRec(str, promise, 0, (Throwable) null);
    }
}

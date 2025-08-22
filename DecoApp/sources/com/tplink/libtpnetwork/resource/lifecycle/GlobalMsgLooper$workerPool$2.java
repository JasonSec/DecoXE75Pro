package com.tplink.libtpnetwork.resource.lifecycle;

import com.tplink.libtpnetwork.resource.lifecycle.b;
import gm.a;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/tplink/libtpnetwork/resource/lifecycle/b$a;", "a", "()Ljava/util/concurrent/ConcurrentHashMap;"}, k = 3, mv = {1, 7, 1})
final class GlobalMsgLooper$workerPool$2 extends Lambda implements a<ConcurrentHashMap<String, b.a>> {

    /* renamed from: a  reason: collision with root package name */
    public static final GlobalMsgLooper$workerPool$2 f56981a = new GlobalMsgLooper$workerPool$2();

    GlobalMsgLooper$workerPool$2() {
        super(0);
    }

    @NotNull
    /* renamed from: a */
    public final ConcurrentHashMap<String, b.a> invoke() {
        return new ConcurrentHashMap<>();
    }
}

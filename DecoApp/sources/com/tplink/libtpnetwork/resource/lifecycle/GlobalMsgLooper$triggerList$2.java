package com.tplink.libtpnetwork.resource.lifecycle;

import gm.a;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/tplink/libtpnetwork/resource/lifecycle/b;", "a", "()Ljava/util/concurrent/ConcurrentLinkedQueue;"}, k = 3, mv = {1, 7, 1})
final class GlobalMsgLooper$triggerList$2 extends Lambda implements a<ConcurrentLinkedQueue<b>> {

    /* renamed from: a  reason: collision with root package name */
    public static final GlobalMsgLooper$triggerList$2 f56980a = new GlobalMsgLooper$triggerList$2();

    GlobalMsgLooper$triggerList$2() {
        super(0);
    }

    @NotNull
    /* renamed from: a */
    public final ConcurrentLinkedQueue<b> invoke() {
        return new ConcurrentLinkedQueue<>();
    }
}

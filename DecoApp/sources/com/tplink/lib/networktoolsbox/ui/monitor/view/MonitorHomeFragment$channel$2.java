package com.tplink.lib.networktoolsbox.ui.monitor.view;

import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/channels/Channel;", "", "a", "()Lkotlinx/coroutines/channels/Channel;"}, k = 3, mv = {1, 7, 1})
final class MonitorHomeFragment$channel$2 extends Lambda implements a<Channel<Integer>> {

    /* renamed from: a  reason: collision with root package name */
    public static final MonitorHomeFragment$channel$2 f54427a = new MonitorHomeFragment$channel$2();

    MonitorHomeFragment$channel$2() {
        super(0);
    }

    @NotNull
    /* renamed from: a */
    public final Channel<Integer> invoke() {
        return ChannelKt.Channel$default(0, (BufferOverflow) null, (l) null, 7, (Object) null);
    }
}

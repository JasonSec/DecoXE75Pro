package androidx.lifecycle;

import kotlinx.coroutines.channels.Channel;

public final /* synthetic */ class m implements g0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Channel f12009a;

    public /* synthetic */ m(Channel channel) {
        this.f12009a = channel;
    }

    public final void a(Object obj) {
        FlowLiveDataConversions$asFlow$1.b(this.f12009a, obj);
    }
}

package androidx.window.layout;

import androidx.core.util.d;
import kotlinx.coroutines.channels.Channel;

public final /* synthetic */ class s implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Channel f15461a;

    public /* synthetic */ s(Channel channel) {
        this.f15461a = channel;
    }

    public final void accept(Object obj) {
        WindowInfoTrackerImpl$windowLayoutInfo$1.b(this.f15461a, (u) obj);
    }
}

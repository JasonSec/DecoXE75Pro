package androidx.lifecycle;

import androidx.annotation.RequiresApi;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@RequiresApi(26)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Landroidx/lifecycle/d;", "", "Ljava/time/Duration;", "timeout", "", "a", "<init>", "()V", "lifecycle-livedata-ktx_release"}, k = 1, mv = {1, 6, 0})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f11960a = new d();

    private d() {
    }

    public final long a(@NotNull Duration duration) {
        f0.p(duration, RtspHeaders.Values.TIMEOUT);
        return duration.toMillis();
    }
}

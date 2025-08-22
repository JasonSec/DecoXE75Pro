package hb;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.netty.handler.codec.http.HttpHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import okhttp3.b0;
import okhttp3.g0;
import okhttp3.h0;
import okhttp3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lhb/e;", "", "", "url", "Lokhttp3/z;", "httpClient", "Lokhttp3/h0;", "listener", "Lokhttp3/g0;", "a", "<init>", "()V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e f47970a = new e();

    private e() {
    }

    @NotNull
    public final g0 a(@NotNull String str, @Nullable z zVar, @NotNull h0 h0Var) {
        f0.p(str, "url");
        f0.p(h0Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        g0 b10 = zVar != null ? zVar.b(new b0.a().q(str).a(HttpHeaders.Names.SEC_WEBSOCKET_PROTOCOL, "net.measurementlab.ndt.v7").b(), h0Var) : null;
        if (b10 != null) {
            return b10;
        }
        throw new Error("socket unable to be created");
    }
}

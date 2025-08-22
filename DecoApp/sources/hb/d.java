package hb;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\u000b"}, d2 = {"Lhb/d;", "", "Lokio/ByteString;", "data", "", "queueSize", "", "bytesEnqueued", "a", "<init>", "()V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f47969a = new d();

    private d() {
    }

    @NotNull
    public final ByteString a(@NotNull ByteString byteString, long j10, double d10) {
        f0.p(byteString, "data");
        double d11 = d10 - ((double) j10);
        if (byteString.size() * 2 >= 16777216 || ((double) byteString.size()) >= d11 / ((double) 16)) {
            return byteString;
        }
        ByteString of2 = ByteString.of(new byte[(byteString.size() * 2)]);
        f0.o(of2, "{\n            ByteString…he size of data\n        }");
        return of2;
    }
}

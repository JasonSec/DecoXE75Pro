package up;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000\u001a\u0011\u0010\u0006\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0004\u0018\u0001H\b¨\u0006\u0007"}, d2 = {"", "name", "Lup/c;", "a", "T", "Lup/d;", "b", "koin-core"}, k = 2, mv = {1, 4, 0})
public final class b {
    @NotNull
    public static final c a(@NotNull String str) {
        f0.q(str, "name");
        return new c(str);
    }

    private static final <T> d b() {
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return new d(n0.d(Object.class));
    }
}

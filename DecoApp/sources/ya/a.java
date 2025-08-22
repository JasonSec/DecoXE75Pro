package ya;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J'\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\t\u0010\f\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0019"}, d2 = {"Lya/a;", "", "", "a", "", "b", "c", "channelId", "channelNameRes", "channelDescriptionRes", "d", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "I", "h", "()I", "f", "<init>", "(Ljava/lang/String;II)V", "notification_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f53352a;

    /* renamed from: b  reason: collision with root package name */
    private final int f53353b;

    /* renamed from: c  reason: collision with root package name */
    private final int f53354c;

    public a(@NotNull String str, int i10, int i11) {
        f0.p(str, "channelId");
        this.f53352a = str;
        this.f53353b = i10;
        this.f53354c = i11;
    }

    public static /* synthetic */ a e(a aVar, String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = aVar.f53352a;
        }
        if ((i12 & 2) != 0) {
            i10 = aVar.f53353b;
        }
        if ((i12 & 4) != 0) {
            i11 = aVar.f53354c;
        }
        return aVar.d(str, i10, i11);
    }

    @NotNull
    public final String a() {
        return this.f53352a;
    }

    public final int b() {
        return this.f53353b;
    }

    public final int c() {
        return this.f53354c;
    }

    @NotNull
    public final a d(@NotNull String str, int i10, int i11) {
        f0.p(str, "channelId");
        return new a(str, i10, i11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f53352a, aVar.f53352a) && this.f53353b == aVar.f53353b && this.f53354c == aVar.f53354c;
    }

    public final int f() {
        return this.f53354c;
    }

    @NotNull
    public final String g() {
        return this.f53352a;
    }

    public final int h() {
        return this.f53353b;
    }

    public int hashCode() {
        return (((this.f53352a.hashCode() * 31) + Integer.hashCode(this.f53353b)) * 31) + Integer.hashCode(this.f53354c);
    }

    @NotNull
    public String toString() {
        return "NotificationChannelMetaData(channelId=" + this.f53352a + ", channelNameRes=" + this.f53353b + ", channelDescriptionRes=" + this.f53354c + ')';
    }
}

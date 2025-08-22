package androidx.window.embedding;

import android.app.Activity;
import androidx.window.core.ExperimentalWindowApi;
import io.netty.util.internal.StringUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\u0006\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0013\u0010\u0007\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Landroidx/window/embedding/t;", "", "Landroid/app/Activity;", "activity", "", "a", "other", "equals", "", "hashCode", "", "toString", "Landroidx/window/embedding/c;", "Landroidx/window/embedding/c;", "b", "()Landroidx/window/embedding/c;", "primaryActivityStack", "c", "secondaryActivityStack", "", "F", "d", "()F", "splitRatio", "<init>", "(Landroidx/window/embedding/c;Landroidx/window/embedding/c;F)V", "window_release"}, k = 1, mv = {1, 6, 0})
@ExperimentalWindowApi
public final class t {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c f15357a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final c f15358b;

    /* renamed from: c  reason: collision with root package name */
    private final float f15359c;

    public t(@NotNull c cVar, @NotNull c cVar2, float f10) {
        f0.p(cVar, "primaryActivityStack");
        f0.p(cVar2, "secondaryActivityStack");
        this.f15357a = cVar;
        this.f15358b = cVar2;
        this.f15359c = f10;
    }

    public final boolean a(@NotNull Activity activity) {
        f0.p(activity, "activity");
        return this.f15357a.a(activity) || this.f15358b.a(activity);
    }

    @NotNull
    public final c b() {
        return this.f15357a;
    }

    @NotNull
    public final c c() {
        return this.f15358b;
    }

    public final float d() {
        return this.f15359c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (!f0.g(this.f15357a, tVar.f15357a) || !f0.g(this.f15358b, tVar.f15358b)) {
            return false;
        }
        return (this.f15359c > tVar.f15359c ? 1 : (this.f15359c == tVar.f15359c ? 0 : -1)) == 0;
    }

    public int hashCode() {
        return (((this.f15357a.hashCode() * 31) + this.f15358b.hashCode()) * 31) + Float.hashCode(this.f15359c);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SplitInfo:{");
        sb2.append("primaryActivityStack=" + b() + StringUtil.COMMA);
        sb2.append("secondaryActivityStack=" + c() + StringUtil.COMMA);
        sb2.append("splitRatio=" + d() + '}');
        String sb3 = sb2.toString();
        f0.o(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }
}

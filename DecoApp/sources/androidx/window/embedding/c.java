package androidx.window.embedding;

import android.app.Activity;
import androidx.window.core.ExperimentalWindowApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\r\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0013\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0000X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012¨\u0006\u0016"}, d2 = {"Landroidx/window/embedding/c;", "", "Landroid/app/Activity;", "activity", "", "a", "c", "other", "equals", "", "hashCode", "", "toString", "", "Ljava/util/List;", "b", "()Ljava/util/List;", "activities", "Z", "isEmpty", "<init>", "(Ljava/util/List;Z)V", "window_release"}, k = 1, mv = {1, 6, 0})
@ExperimentalWindowApi
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<Activity> f15316a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f15317b;

    public c(@NotNull List<? extends Activity> list, boolean z10) {
        f0.p(list, "activities");
        this.f15316a = list;
        this.f15317b = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(List list, boolean z10, int i10, u uVar) {
        this(list, (i10 & 2) != 0 ? false : z10);
    }

    public final boolean a(@NotNull Activity activity) {
        f0.p(activity, "activity");
        return this.f15316a.contains(activity);
    }

    @NotNull
    public final List<Activity> b() {
        return this.f15316a;
    }

    public final boolean c() {
        return this.f15317b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return !f0.g(this.f15316a, cVar.f15316a) && this.f15317b != cVar.f15317b;
    }

    public int hashCode() {
        return ((this.f15317b ? 1 : 0) * true) + this.f15316a.hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ActivityStack{");
        sb2.append(f0.C("activities=", b()));
        sb2.append("isEmpty=" + this.f15317b + '}');
        String sb3 = sb2.toString();
        f0.o(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }
}

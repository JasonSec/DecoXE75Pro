package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.window.core.ExperimentalWindowApi;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0013\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016R\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u001a"}, d2 = {"Landroidx/window/embedding/a;", "", "Landroid/content/Intent;", "intent", "", "d", "Landroid/app/Activity;", "activity", "c", "other", "equals", "", "hashCode", "", "toString", "Landroid/content/ComponentName;", "a", "Landroid/content/ComponentName;", "()Landroid/content/ComponentName;", "componentName", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "intentAction", "<init>", "(Landroid/content/ComponentName;Ljava/lang/String;)V", "window_release"}, k = 1, mv = {1, 6, 0})
@ExperimentalWindowApi
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ComponentName f15312a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f15313b;

    public a(@NotNull ComponentName componentName, @Nullable String str) {
        f0.p(componentName, "componentName");
        this.f15312a = componentName;
        this.f15313b = str;
        String packageName = componentName.getPackageName();
        f0.o(packageName, "componentName.packageName");
        String className = componentName.getClassName();
        f0.o(className, "componentName.className");
        boolean z10 = true;
        if (packageName.length() > 0) {
            if (className.length() > 0) {
                if (!StringsKt__StringsKt.V2(packageName, "*", false, 2, (Object) null) || StringsKt__StringsKt.r3(packageName, "*", 0, false, 6, (Object) null) == packageName.length() - 1) {
                    if (StringsKt__StringsKt.V2(className, "*", false, 2, (Object) null) && StringsKt__StringsKt.r3(className, "*", 0, false, 6, (Object) null) != className.length() - 1) {
                        z10 = false;
                    }
                    if (!z10) {
                        throw new IllegalArgumentException("Wildcard in class name is only allowed at the end.".toString());
                    }
                    return;
                }
                throw new IllegalArgumentException("Wildcard in package name is only allowed at the end.".toString());
            }
            throw new IllegalArgumentException("Activity class name must not be empty.".toString());
        }
        throw new IllegalArgumentException("Package name must not be empty".toString());
    }

    @NotNull
    public final ComponentName a() {
        return this.f15312a;
    }

    @Nullable
    public final String b() {
        return this.f15313b;
    }

    public final boolean c(@NotNull Activity activity) {
        f0.p(activity, "activity");
        if (r.f15348a.a(activity, this.f15312a)) {
            String str = this.f15313b;
            if (str != null) {
                Intent intent = activity.getIntent();
                if (f0.g(str, intent == null ? null : intent.getAction())) {
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(@NotNull Intent intent) {
        f0.p(intent, "intent");
        if (!r.f15348a.b(intent.getComponent(), this.f15312a)) {
            return false;
        }
        String str = this.f15313b;
        return str == null || f0.g(str, intent.getAction());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f15312a, aVar.f15312a) && f0.g(this.f15313b, aVar.f15313b);
    }

    public int hashCode() {
        int hashCode = this.f15312a.hashCode() * 31;
        String str = this.f15313b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "ActivityFilter(componentName=" + this.f15312a + ", intentAction=" + this.f15313b + ')';
    }
}

package androidx.navigation;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\t\u0010\n\u001a\u00020\u0006HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0004¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\u00108\u0016X\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/navigation/a;", "Landroidx/navigation/y;", "", "other", "", "equals", "", "hashCode", "", "toString", "a", "actionId", "d", "I", "c", "()I", "Landroid/os/Bundle;", "b", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "arguments", "<init>", "(I)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
public final class a implements y {

    /* renamed from: a  reason: collision with root package name */
    private final int f12593a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Bundle f12594b = new Bundle();

    public a(int i10) {
        this.f12593a = i10;
    }

    public static /* synthetic */ a e(a aVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = aVar.c();
        }
        return aVar.d(i10);
    }

    public final int a() {
        return c();
    }

    @NotNull
    public Bundle b() {
        return this.f12594b;
    }

    public int c() {
        return this.f12593a;
    }

    @NotNull
    public final a d(int i10) {
        return new a(i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !f0.g(a.class, obj.getClass())) {
            return false;
        }
        return c() == ((a) obj).c();
    }

    public int hashCode() {
        return 31 + c();
    }

    @NotNull
    public String toString() {
        return "ActionOnlyNavDirections(actionId=" + c() + ')';
    }
}

package androidx.navigation;

import android.os.Bundle;
import androidx.annotation.IdRes;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0003\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/navigation/j;", "", "", "a", "I", "b", "()I", "destinationId", "Landroidx/navigation/h0;", "Landroidx/navigation/h0;", "c", "()Landroidx/navigation/h0;", "e", "(Landroidx/navigation/h0;)V", "navOptions", "Landroid/os/Bundle;", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "d", "(Landroid/os/Bundle;)V", "defaultArguments", "<init>", "(ILandroidx/navigation/h0;Landroid/os/Bundle;)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
public final class j {
    @IdRes

    /* renamed from: a  reason: collision with root package name */
    private final int f12674a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private h0 f12675b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Bundle f12676c;

    @JvmOverloads
    public j(@IdRes int i10) {
        this(i10, (h0) null, (Bundle) null, 6, (u) null);
    }

    @JvmOverloads
    public j(@IdRes int i10, @Nullable h0 h0Var) {
        this(i10, h0Var, (Bundle) null, 4, (u) null);
    }

    @JvmOverloads
    public j(@IdRes int i10, @Nullable h0 h0Var, @Nullable Bundle bundle) {
        this.f12674a = i10;
        this.f12675b = h0Var;
        this.f12676c = bundle;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i10, h0 h0Var, Bundle bundle, int i11, u uVar) {
        this(i10, (i11 & 2) != 0 ? null : h0Var, (i11 & 4) != 0 ? null : bundle);
    }

    @Nullable
    public final Bundle a() {
        return this.f12676c;
    }

    public final int b() {
        return this.f12674a;
    }

    @Nullable
    public final h0 c() {
        return this.f12675b;
    }

    public final void d(@Nullable Bundle bundle) {
        this.f12676c = bundle;
    }

    public final void e(@Nullable h0 h0Var) {
        this.f12675b = h0Var;
    }
}

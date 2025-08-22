package androidx.fragment.app;

import android.os.Bundle;
import androidx.annotation.IdRes;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\t\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\b\u001a-\u0010\n\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\b\u001a;\u0010\u000b\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\b¨\u0006\f"}, d2 = {"Landroidx/fragment/app/Fragment;", "F", "Landroidx/fragment/app/f0;", "", "containerViewId", "", "tag", "Landroid/os/Bundle;", "args", "a", "b", "e", "fragment-ktx_release"}, k = 2, mv = {1, 6, 0})
public final class g0 {
    public static final /* synthetic */ <F extends Fragment> f0 a(f0 f0Var, @IdRes int i10, String str, Bundle bundle) {
        f0.p(f0Var, "<this>");
        f0.y(4, "F");
        f0 i11 = f0Var.i(i10, Fragment.class, bundle, str);
        f0.o(i11, "add(containerViewId, F::class.java, args, tag)");
        return i11;
    }

    public static final /* synthetic */ <F extends Fragment> f0 b(f0 f0Var, String str, Bundle bundle) {
        f0.p(f0Var, "<this>");
        f0.p(str, "tag");
        f0.y(4, "F");
        f0 l10 = f0Var.l(Fragment.class, bundle, str);
        f0.o(l10, "add(F::class.java, args, tag)");
        return l10;
    }

    public static /* synthetic */ f0 c(f0 f0Var, int i10, String str, Bundle bundle, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            bundle = null;
        }
        f0.p(f0Var, "<this>");
        f0.y(4, "F");
        f0 i12 = f0Var.i(i10, Fragment.class, bundle, str);
        f0.o(i12, "add(containerViewId, F::class.java, args, tag)");
        return i12;
    }

    public static /* synthetic */ f0 d(f0 f0Var, String str, Bundle bundle, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bundle = null;
        }
        f0.p(f0Var, "<this>");
        f0.p(str, "tag");
        f0.y(4, "F");
        f0 l10 = f0Var.l(Fragment.class, bundle, str);
        f0.o(l10, "add(F::class.java, args, tag)");
        return l10;
    }

    public static final /* synthetic */ <F extends Fragment> f0 e(f0 f0Var, @IdRes int i10, String str, Bundle bundle) {
        f0.p(f0Var, "<this>");
        f0.y(4, "F");
        f0 F = f0Var.F(i10, Fragment.class, bundle, str);
        f0.o(F, "replace(containerViewId, F::class.java, args, tag)");
        return F;
    }

    public static /* synthetic */ f0 f(f0 f0Var, int i10, String str, Bundle bundle, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if ((i11 & 4) != 0) {
            bundle = null;
        }
        f0.p(f0Var, "<this>");
        f0.y(4, "F");
        f0 F = f0Var.F(i10, Fragment.class, bundle, str);
        f0.o(F, "replace(containerViewId, F::class.java, args, tag)");
        return F;
    }
}

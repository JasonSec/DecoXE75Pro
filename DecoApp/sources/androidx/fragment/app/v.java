package androidx.fragment.app;

import gm.l;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a3\u0010\b\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u001a3\u0010\t\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u001a=\u0010\u000b\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\bø\u0001\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\f"}, d2 = {"Landroidx/fragment/app/FragmentManager;", "", "allowStateLoss", "Lkotlin/Function1;", "Landroidx/fragment/app/f0;", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "body", "a", "c", "now", "e", "fragment-ktx_release"}, k = 2, mv = {1, 6, 0})
public final class v {
    public static final void a(@NotNull FragmentManager fragmentManager, boolean z10, @NotNull l<? super f0, d1> lVar) {
        f0.p(fragmentManager, "<this>");
        f0.p(lVar, "body");
        f0 u10 = fragmentManager.u();
        f0.o(u10, "beginTransaction()");
        lVar.invoke(u10);
        if (z10) {
            u10.r();
        } else {
            u10.q();
        }
    }

    public static /* synthetic */ void b(FragmentManager fragmentManager, boolean z10, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        f0.p(fragmentManager, "<this>");
        f0.p(lVar, "body");
        f0 u10 = fragmentManager.u();
        f0.o(u10, "beginTransaction()");
        lVar.invoke(u10);
        if (z10) {
            u10.r();
        } else {
            u10.q();
        }
    }

    public static final void c(@NotNull FragmentManager fragmentManager, boolean z10, @NotNull l<? super f0, d1> lVar) {
        f0.p(fragmentManager, "<this>");
        f0.p(lVar, "body");
        f0 u10 = fragmentManager.u();
        f0.o(u10, "beginTransaction()");
        lVar.invoke(u10);
        if (z10) {
            u10.t();
        } else {
            u10.s();
        }
    }

    public static /* synthetic */ void d(FragmentManager fragmentManager, boolean z10, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        f0.p(fragmentManager, "<this>");
        f0.p(lVar, "body");
        f0 u10 = fragmentManager.u();
        f0.o(u10, "beginTransaction()");
        lVar.invoke(u10);
        if (z10) {
            u10.t();
        } else {
            u10.s();
        }
    }

    @Deprecated(message = "Use commit { .. } or commitNow { .. } extensions")
    public static final void e(@NotNull FragmentManager fragmentManager, boolean z10, boolean z11, @NotNull l<? super f0, d1> lVar) {
        f0.p(fragmentManager, "<this>");
        f0.p(lVar, "body");
        f0 u10 = fragmentManager.u();
        f0.o(u10, "beginTransaction()");
        lVar.invoke(u10);
        if (z10) {
            if (z11) {
                u10.t();
            } else {
                u10.s();
            }
        } else if (z11) {
            u10.r();
        } else {
            u10.q();
        }
    }

    public static /* synthetic */ void f(FragmentManager fragmentManager, boolean z10, boolean z11, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        f0.p(fragmentManager, "<this>");
        f0.p(lVar, "body");
        f0 u10 = fragmentManager.u();
        f0.o(u10, "beginTransaction()");
        lVar.invoke(u10);
        if (z10) {
            if (z11) {
                u10.t();
            } else {
                u10.s();
            }
        } else if (z11) {
            u10.r();
        } else {
            u10.q();
        }
    }
}

package androidx.activity;

import androidx.lifecycle.x;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\n\u001a\u00020\u0006*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¨\u0006\u000b"}, d2 = {"Landroidx/activity/OnBackPressedDispatcher;", "Landroidx/lifecycle/x;", "owner", "", "enabled", "Lkotlin/Function1;", "Landroidx/activity/l;", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "onBackPressed", "a", "activity-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class p {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"androidx/activity/p$a", "Landroidx/activity/l;", "Lkotlin/d1;", "e", "activity-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends l {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ l<l, d1> f115d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(boolean z10, l<? super l, d1> lVar) {
            super(z10);
            this.f115d = lVar;
        }

        public void e() {
            this.f115d.invoke(this);
        }
    }

    @NotNull
    public static final l a(@NotNull OnBackPressedDispatcher onBackPressedDispatcher, @Nullable x xVar, boolean z10, @NotNull l<? super l, d1> lVar) {
        f0.p(onBackPressedDispatcher, "<this>");
        f0.p(lVar, "onBackPressed");
        a aVar = new a(z10, lVar);
        if (xVar != null) {
            onBackPressedDispatcher.c(xVar, aVar);
        } else {
            onBackPressedDispatcher.b(aVar);
        }
        return aVar;
    }

    public static /* synthetic */ l b(OnBackPressedDispatcher onBackPressedDispatcher, x xVar, boolean z10, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            xVar = null;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return a(onBackPressedDispatcher, xVar, z10, lVar);
    }
}

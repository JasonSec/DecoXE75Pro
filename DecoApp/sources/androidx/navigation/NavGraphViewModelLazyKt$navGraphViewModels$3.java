package androidx.navigation;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.p;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Ly0/a;", "invoke", "()Ly0/a;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
public final class NavGraphViewModelLazyKt$navGraphViewModels$3 extends Lambda implements a<y0.a> {
    final /* synthetic */ p<NavBackStackEntry> $backStackEntry$delegate;
    final /* synthetic */ a<y0.a> $extrasProducer;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavGraphViewModelLazyKt$navGraphViewModels$3(a<? extends y0.a> aVar, p<NavBackStackEntry> pVar) {
        super(0);
        this.$extrasProducer = aVar;
        this.$backStackEntry$delegate = pVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.invoke();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final y0.a invoke() {
        /*
            r1 = this;
            gm.a<y0.a> r0 = r1.$extrasProducer
            if (r0 == 0) goto L_0x000c
            java.lang.Object r0 = r0.invoke()
            y0.a r0 = (y0.a) r0
            if (r0 != 0) goto L_0x0016
        L_0x000c:
            kotlin.p<androidx.navigation.NavBackStackEntry> r0 = r1.$backStackEntry$delegate
            androidx.navigation.NavBackStackEntry r0 = androidx.navigation.NavGraphViewModelLazyKt.n(r0)
            y0.a r0 = r0.getDefaultViewModelCreationExtras()
        L_0x0016:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$3.invoke():y0.a");
    }
}

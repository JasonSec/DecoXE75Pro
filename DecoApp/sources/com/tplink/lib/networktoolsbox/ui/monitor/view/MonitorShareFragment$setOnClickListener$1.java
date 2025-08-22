package com.tplink.lib.networktoolsbox.ui.monitor.view;

import android.app.Activity;
import android.content.Context;
import com.alibaba.android.arouter.launcher.a;
import com.tplink.lib.networktoolsbox.common.router.RouterActivityPath;
import com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel;
import ec.a;
import gm.l;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.monitor.view.MonitorShareFragment$setOnClickListener$1", f = "MonitorShareFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MonitorShareFragment$setOnClickListener$1 extends SuspendLambda implements l<c<? super d1>, Object> {
    int label;
    final /* synthetic */ MonitorShareFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MonitorShareFragment$setOnClickListener$1(MonitorShareFragment monitorShareFragment, c<? super MonitorShareFragment$setOnClickListener$1> cVar) {
        super(1, cVar);
        this.this$0 = monitorShareFragment;
    }

    @NotNull
    public final c<d1> create(@NotNull c<?> cVar) {
        return new MonitorShareFragment$setOnClickListener$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@Nullable c<? super d1> cVar) {
        return ((MonitorShareFragment$setOnClickListener$1) create(cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            MonitorViewModel O0 = this.this$0.S0();
            Context requireContext = this.this$0.requireContext();
            f0.o(requireContext, "requireContext()");
            if (O0.locationPermissionGranted(requireContext)) {
                a.j().d("/wifi/Main").navigation((Activity) this.this$0.requireActivity(), 1000);
            } else {
                a.j().d(RouterActivityPath.Permission.PAGER_LOCATION_PERMISSION).withInt("from", 1).navigation();
            }
            sk.c.k().v(a.b.f65999e, "ActionEntry", a.c.F);
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

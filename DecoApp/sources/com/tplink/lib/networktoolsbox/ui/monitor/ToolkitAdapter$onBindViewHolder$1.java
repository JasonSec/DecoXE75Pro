package com.tplink.lib.networktoolsbox.ui.monitor;

import gm.l;
import java.util.List;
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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.monitor.ToolkitAdapter$onBindViewHolder$1", f = "ToolkitAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ToolkitAdapter$onBindViewHolder$1 extends SuspendLambda implements l<c<? super d1>, Object> {
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ ToolkitAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ToolkitAdapter$onBindViewHolder$1(ToolkitAdapter toolkitAdapter, int i10, c<? super ToolkitAdapter$onBindViewHolder$1> cVar) {
        super(1, cVar);
        this.this$0 = toolkitAdapter;
        this.$position = i10;
    }

    @NotNull
    public final c<d1> create(@NotNull c<?> cVar) {
        return new ToolkitAdapter$onBindViewHolder$1(this.this$0, this.$position, cVar);
    }

    @Nullable
    public final Object invoke(@Nullable c<? super d1> cVar) {
        return ((ToolkitAdapter$onBindViewHolder$1) create(cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            l e10 = this.this$0.f54397a;
            if (e10 != null) {
                List f10 = this.this$0.f54399c;
                if (f10 == null) {
                    f0.S("mList");
                    f10 = null;
                }
                e10.invoke(f10.get(this.$position));
            }
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

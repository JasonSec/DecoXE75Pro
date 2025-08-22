package com.tplink.lib.networktoolsbox.ui.speedTest;

import android.widget.ImageView;
import com.tplink.lib.networktoolsbox.ui.speedTest.SpeedTestHistoryListAdapter;
import com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestHistoryItem;
import gm.l;
import ic.h1;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.speedTest.SpeedTestHistoryListAdapter$onBindViewHolder$3", f = "SpeedTestHistoryListAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SpeedTestHistoryListAdapter$onBindViewHolder$3 extends SuspendLambda implements l<c<? super d1>, Object> {
    final /* synthetic */ h1 $binding;
    final /* synthetic */ Ref.FloatRef $currentTouchX;
    final /* synthetic */ Ref.FloatRef $currentTouchY;
    final /* synthetic */ SpeedTestHistoryItem $item;
    int label;
    final /* synthetic */ SpeedTestHistoryListAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestHistoryListAdapter$onBindViewHolder$3(SpeedTestHistoryListAdapter speedTestHistoryListAdapter, h1 h1Var, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, SpeedTestHistoryItem speedTestHistoryItem, c<? super SpeedTestHistoryListAdapter$onBindViewHolder$3> cVar) {
        super(1, cVar);
        this.this$0 = speedTestHistoryListAdapter;
        this.$binding = h1Var;
        this.$currentTouchX = floatRef;
        this.$currentTouchY = floatRef2;
        this.$item = speedTestHistoryItem;
    }

    @NotNull
    public final c<d1> create(@NotNull c<?> cVar) {
        return new SpeedTestHistoryListAdapter$onBindViewHolder$3(this.this$0, this.$binding, this.$currentTouchX, this.$currentTouchY, this.$item, cVar);
    }

    @Nullable
    public final Object invoke(@Nullable c<? super d1> cVar) {
        return ((SpeedTestHistoryListAdapter$onBindViewHolder$3) create(cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            SpeedTestHistoryListAdapter.a h10 = this.this$0.f54637c;
            if (h10 != null) {
                ImageView imageView = this.$binding.f66442e;
                f0.o(imageView, "binding.ivDelete");
                h10.a(imageView, this.$currentTouchX.element, this.$currentTouchY.element, this.$item);
            }
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

package com.tplink.lib.networktoolsbox.ui.speedTest.view;

import android.view.View;
import com.tplink.lib.networktoolsbox.ui.speedTest.model.SpeedTestHistoryItem;
import gm.a;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.speedTest.view.SpeedTestHistoryFragment$initView$2$1", f = "SpeedTestHistoryFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SpeedTestHistoryFragment$initView$2$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ SpeedTestHistoryItem $item;
    final /* synthetic */ float $touchX;
    final /* synthetic */ float $touchY;
    final /* synthetic */ View $view;
    int label;
    final /* synthetic */ SpeedTestHistoryFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SpeedTestHistoryFragment$initView$2$1(SpeedTestHistoryFragment speedTestHistoryFragment, View view, float f10, float f11, SpeedTestHistoryItem speedTestHistoryItem, c<? super SpeedTestHistoryFragment$initView$2$1> cVar) {
        super(2, cVar);
        this.this$0 = speedTestHistoryFragment;
        this.$view = view;
        this.$touchX = f10;
        this.$touchY = f11;
        this.$item = speedTestHistoryItem;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new SpeedTestHistoryFragment$initView$2$1(this.this$0, this.$view, this.$touchX, this.$touchY, this.$item, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((SpeedTestHistoryFragment$initView$2$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            final SpeedTestHistoryFragment speedTestHistoryFragment = this.this$0;
            View view = this.$view;
            float f10 = this.$touchX;
            float f11 = this.$touchY;
            final SpeedTestHistoryItem speedTestHistoryItem = this.$item;
            speedTestHistoryFragment.T2(view, f10, f11, new a<d1>() {
                public final void invoke() {
                    speedTestHistoryFragment.N2().deleteHistoryItem(speedTestHistoryItem);
                }
            });
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

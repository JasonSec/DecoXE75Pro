package com.tplink.lib.networktoolsbox.common.utils.extend;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt$scrollToTop$3$1", f = "Extension.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
final class ExtensionKt$scrollToTop$3$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ RecyclerView.LayoutManager $manager;
    final /* synthetic */ RecyclerView $this_scrollToTop;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ExtensionKt$scrollToTop$3$1(RecyclerView.LayoutManager layoutManager, RecyclerView recyclerView, c<? super ExtensionKt$scrollToTop$3$1> cVar) {
        super(2, cVar);
        this.$manager = layoutManager;
        this.$this_scrollToTop = recyclerView;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new ExtensionKt$scrollToTop$3$1(this.$manager, this.$this_scrollToTop, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((ExtensionKt$scrollToTop$3$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            this.label = 1;
            if (DelayKt.delay(10, this) == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ((StaggeredGridLayoutManager) this.$manager).smoothScrollToPosition(this.$this_scrollToTop, new RecyclerView.x(), 0);
        return d1.f92397a;
    }
}

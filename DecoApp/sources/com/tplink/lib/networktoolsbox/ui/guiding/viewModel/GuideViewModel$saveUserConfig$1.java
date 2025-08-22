package com.tplink.lib.networktoolsbox.ui.guiding.viewModel;

import android.app.Application;
import com.tplink.lib.networktoolsbox.common.repository.GuidingRepository;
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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.guiding.viewModel.GuideViewModel$saveUserConfig$1", f = "GuideViewModel.kt", i = {}, l = {230, 231}, m = "invokeSuspend", n = {}, s = {})
final class GuideViewModel$saveUserConfig$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    int label;
    final /* synthetic */ GuideViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GuideViewModel$saveUserConfig$1(GuideViewModel guideViewModel, c<? super GuideViewModel$saveUserConfig$1> cVar) {
        super(2, cVar);
        this.this$0 = guideViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new GuideViewModel$saveUserConfig$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((GuideViewModel$saveUserConfig$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            GuidingRepository access$getGuidingRepository$p = this.this$0.guidingRepository;
            Application context = this.this$0.getContext();
            this.label = 1;
            if (access$getGuidingRepository$p.saveUserConfig(context, this) == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else if (i10 == 2) {
            d0.n(obj);
            return d1.f92397a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        GuidingRepository access$getGuidingRepository$p2 = this.this$0.guidingRepository;
        Application context2 = this.this$0.getContext();
        this.label = 2;
        if (access$getGuidingRepository$p2.setGuidingFinish(context2, this) == h10) {
            return h10;
        }
        return d1.f92397a;
    }
}

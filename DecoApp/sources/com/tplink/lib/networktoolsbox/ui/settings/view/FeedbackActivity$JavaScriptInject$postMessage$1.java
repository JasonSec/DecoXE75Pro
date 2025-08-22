package com.tplink.lib.networktoolsbox.ui.settings.view;

import gm.l;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.settings.view.FeedbackActivity$JavaScriptInject$postMessage$1", f = "FeedbackActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class FeedbackActivity$JavaScriptInject$postMessage$1 extends SuspendLambda implements l<c<? super d1>, Object> {
    int label;
    final /* synthetic */ FeedbackActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FeedbackActivity$JavaScriptInject$postMessage$1(FeedbackActivity feedbackActivity, c<? super FeedbackActivity$JavaScriptInject$postMessage$1> cVar) {
        super(1, cVar);
        this.this$0 = feedbackActivity;
    }

    @NotNull
    public final c<d1> create(@NotNull c<?> cVar) {
        return new FeedbackActivity$JavaScriptInject$postMessage$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@Nullable c<? super d1> cVar) {
        return ((FeedbackActivity$JavaScriptInject$postMessage$1) create(cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            this.this$0.finish();
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

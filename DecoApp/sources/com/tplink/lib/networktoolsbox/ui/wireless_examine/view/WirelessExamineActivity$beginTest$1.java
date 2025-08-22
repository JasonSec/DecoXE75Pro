package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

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
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity$beginTest$1", f = "WirelessExamineActivity.kt", i = {}, l = {801}, m = "invokeSuspend", n = {}, s = {})
final class WirelessExamineActivity$beginTest$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    int label;
    final /* synthetic */ WirelessExamineActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineActivity$beginTest$1(WirelessExamineActivity wirelessExamineActivity, c<? super WirelessExamineActivity$beginTest$1> cVar) {
        super(2, cVar);
        this.this$0 = wirelessExamineActivity;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new WirelessExamineActivity$beginTest$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((WirelessExamineActivity$beginTest$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            this.label = 1;
            if (DelayKt.delay(300, this) == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.this$0.V3().startTest();
        this.this$0.V3().getBandWidthResultArray().addOnListChangedCallback(this.this$0.S3());
        this.this$0.V3().getDownloadResultArray().addOnListChangedCallback(this.this$0.T3());
        this.this$0.V3().getUploadResultArray().addOnListChangedCallback(this.this$0.W3());
        return d1.f92397a;
    }
}

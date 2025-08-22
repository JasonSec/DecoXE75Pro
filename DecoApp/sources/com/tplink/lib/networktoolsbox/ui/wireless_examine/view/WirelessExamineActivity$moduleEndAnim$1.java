package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.y;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class WirelessExamineActivity$moduleEndAnim$1 extends Lambda implements a<d1> {
    final /* synthetic */ a<d1> $endBlock;
    final /* synthetic */ View $item;
    final /* synthetic */ View[] $viewAnims;
    final /* synthetic */ WirelessExamineActivity this$0;

    @Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity$moduleEndAnim$1$1", f = "WirelessExamineActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.tplink.lib.networktoolsbox.ui.wireless_examine.view.WirelessExamineActivity$moduleEndAnim$1$1  reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements l<c<? super d1>, Object> {
        int label;

        @NotNull
        public final c<d1> create(@NotNull c<?> cVar) {
            return new AnonymousClass1(aVar, cVar);
        }

        @Nullable
        public final Object invoke(@Nullable c<? super d1> cVar) {
            return ((AnonymousClass1) create(cVar)).invokeSuspend(d1.f92397a);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = b.h();
            if (this.label == 0) {
                d0.n(obj);
                a<d1> aVar = aVar;
                if (aVar != null) {
                    aVar.invoke();
                }
                return d1.f92397a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WirelessExamineActivity$moduleEndAnim$1(View view, View[] viewArr, WirelessExamineActivity wirelessExamineActivity, a<d1> aVar) {
        super(0);
        this.$item = view;
        this.$viewAnims = viewArr;
        this.this$0 = wirelessExamineActivity;
        this.$endBlock = aVar;
    }

    public final void invoke() {
        this.$item.setVisibility(8);
        if (f0.g(ArraysKt___ArraysKt.bi(this.$viewAnims), this.$item)) {
            LifecycleCoroutineScope a10 = y.a(this.this$0);
            final a<d1> aVar = this.$endBlock;
            CoroutineLaunchExtensionKt.g(a10, 500, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1((c<? super AnonymousClass1>) null), 6, (Object) null);
        }
    }
}

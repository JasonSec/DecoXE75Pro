package com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl;

import android.content.Context;
import com.tplink.base.module.w;
import gm.p;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.a;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"", "it", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.wireless_examine.testControl.InterferenceTestControl$start$1", f = "InterferenceTestControl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class InterferenceTestControl$start$1 extends SuspendLambda implements p<Integer, c<? super d1>, Object> {
    int label;
    final /* synthetic */ InterferenceTestControl this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    InterferenceTestControl$start$1(InterferenceTestControl interferenceTestControl, c<? super InterferenceTestControl$start$1> cVar) {
        super(2, cVar);
        this.this$0 = interferenceTestControl;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new InterferenceTestControl$start$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(int i10, @Nullable c<? super d1> cVar) {
        return ((InterferenceTestControl$start$1) create(Integer.valueOf(i10), cVar)).invokeSuspend(d1.f92397a);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).intValue(), (c<? super d1>) (c) obj2);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            ArrayList r10 = this.this$0.f54926j;
            Object obj2 = this.this$0.f54922f.get();
            f0.m(obj2);
            Object obj3 = this.this$0.f54923g.get();
            f0.m(obj3);
            r10.add(a.f(((w) obj2).z((Context) obj3)));
            return d1.f92397a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

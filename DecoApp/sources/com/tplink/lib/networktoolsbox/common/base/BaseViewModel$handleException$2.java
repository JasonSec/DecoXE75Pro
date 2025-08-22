package com.tplink.lib.networktoolsbox.common.base;

import com.tplink.lib.networktoolsbox.common.model.GeneralResponse;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import gm.p;
import gm.q;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d1;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"T", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.common.base.BaseViewModel$handleException$2", f = "BaseViewModel.kt", i = {0, 1, 3}, l = {165, 165, 171, 169, 171, 171}, m = "invokeSuspend", n = {"$this$coroutineScope", "$this$coroutineScope", "$this$coroutineScope"}, s = {"L$0", "L$0", "L$0"})
final class BaseViewModel$handleException$2 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ p<CoroutineScope, c<? super GeneralResponse<T>>, Object> $block;
    final /* synthetic */ p<CoroutineScope, c<? super d1>, Object> $complete;
    final /* synthetic */ q<CoroutineScope, TpToolsErrMsg, c<? super d1>, Object> $error;
    final /* synthetic */ q<CoroutineScope, GeneralResponse<T>, c<? super d1>, Object> $success;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BaseViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BaseViewModel$handleException$2(q<? super CoroutineScope, ? super GeneralResponse<T>, ? super c<? super d1>, ? extends Object> qVar, p<? super CoroutineScope, ? super c<? super GeneralResponse<T>>, ? extends Object> pVar, q<? super CoroutineScope, ? super TpToolsErrMsg, ? super c<? super d1>, ? extends Object> qVar2, BaseViewModel baseViewModel, p<? super CoroutineScope, ? super c<? super d1>, ? extends Object> pVar2, c<? super BaseViewModel$handleException$2> cVar) {
        super(2, cVar);
        this.$success = qVar;
        this.$block = pVar;
        this.$error = qVar2;
        this.this$0 = baseViewModel;
        this.$complete = pVar2;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        BaseViewModel$handleException$2 baseViewModel$handleException$2 = new BaseViewModel$handleException$2(this.$success, this.$block, this.$error, this.this$0, this.$complete, cVar);
        baseViewModel$handleException$2.L$0 = obj;
        return baseViewModel$handleException$2;
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((BaseViewModel$handleException$2) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        r6.L$0 = r4;
        r6.L$1 = null;
        r6.L$2 = null;
        r6.label = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0071, code lost:
        if (r3.invoke(r1, r7, r6) != r0) goto L_0x0074;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0073, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0074, code lost:
        r1 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0075, code lost:
        r7 = r6.$complete;
        r6.L$0 = null;
        r6.label = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0080, code lost:
        if (r7.invoke(r1, r6) != r0) goto L_0x00b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0082, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00cc, code lost:
        throw r0;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.b.h()
            int r1 = r6.label
            r2 = 0
            switch(r1) {
                case 0: goto L_0x0047;
                case 1: goto L_0x0034;
                case 2: goto L_0x002c;
                case 3: goto L_0x0027;
                case 4: goto L_0x001b;
                case 5: goto L_0x0027;
                case 6: goto L_0x0012;
                default: goto L_0x000a;
            }
        L_0x000a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0012:
            java.lang.Object r0 = r6.L$0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlin.d0.n(r7)
            goto L_0x00cc
        L_0x001b:
            java.lang.Object r1 = r6.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.d0.n(r7)     // Catch:{ all -> 0x0024 }
            goto L_0x00a8
        L_0x0024:
            r7 = move-exception
            goto L_0x00b9
        L_0x0027:
            kotlin.d0.n(r7)
            goto L_0x00b6
        L_0x002c:
            java.lang.Object r1 = r6.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            kotlin.d0.n(r7)     // Catch:{ all -> 0x0083 }
            goto L_0x0075
        L_0x0034:
            java.lang.Object r1 = r6.L$2
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            java.lang.Object r3 = r6.L$1
            gm.q r3 = (gm.q) r3
            java.lang.Object r4 = r6.L$0
            kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
            kotlin.d0.n(r7)     // Catch:{ all -> 0x0044 }
            goto L_0x0064
        L_0x0044:
            r7 = move-exception
            r1 = r4
            goto L_0x0084
        L_0x0047:
            kotlin.d0.n(r7)
            java.lang.Object r7 = r6.L$0
            r1 = r7
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            gm.q<kotlinx.coroutines.CoroutineScope, com.tplink.lib.networktoolsbox.common.model.GeneralResponse<T>, kotlin.coroutines.c<? super kotlin.d1>, java.lang.Object> r3 = r6.$success     // Catch:{ all -> 0x0083 }
            gm.p<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.c<? super com.tplink.lib.networktoolsbox.common.model.GeneralResponse<T>>, java.lang.Object> r7 = r6.$block     // Catch:{ all -> 0x0083 }
            r6.L$0 = r1     // Catch:{ all -> 0x0083 }
            r6.L$1 = r3     // Catch:{ all -> 0x0083 }
            r6.L$2 = r1     // Catch:{ all -> 0x0083 }
            r4 = 1
            r6.label = r4     // Catch:{ all -> 0x0083 }
            java.lang.Object r7 = r7.invoke(r1, r6)     // Catch:{ all -> 0x0083 }
            if (r7 != r0) goto L_0x0063
            return r0
        L_0x0063:
            r4 = r1
        L_0x0064:
            r6.L$0 = r4     // Catch:{ all -> 0x0044 }
            r6.L$1 = r2     // Catch:{ all -> 0x0044 }
            r6.L$2 = r2     // Catch:{ all -> 0x0044 }
            r5 = 2
            r6.label = r5     // Catch:{ all -> 0x0044 }
            java.lang.Object r7 = r3.invoke(r1, r7, r6)     // Catch:{ all -> 0x0044 }
            if (r7 != r0) goto L_0x0074
            return r0
        L_0x0074:
            r1 = r4
        L_0x0075:
            gm.p<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.c<? super kotlin.d1>, java.lang.Object> r7 = r6.$complete
            r6.L$0 = r2
            r2 = 3
            r6.label = r2
            java.lang.Object r7 = r7.invoke(r1, r6)
            if (r7 != r0) goto L_0x00b6
            return r0
        L_0x0083:
            r7 = move-exception
        L_0x0084:
            java.lang.String r3 = "Launch Exception"
            java.lang.String r4 = r7.toString()     // Catch:{ all -> 0x0024 }
            td.a.g(r3, r4)     // Catch:{ all -> 0x0024 }
            r7.printStackTrace()     // Catch:{ all -> 0x0024 }
            gm.q<kotlinx.coroutines.CoroutineScope, com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg, kotlin.coroutines.c<? super kotlin.d1>, java.lang.Object> r3 = r6.$error     // Catch:{ all -> 0x0024 }
            com.tplink.lib.networktoolsbox.common.base.BaseViewModel r4 = r6.this$0     // Catch:{ all -> 0x0024 }
            com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg r7 = r4.detachError(r7)     // Catch:{ all -> 0x0024 }
            r6.L$0 = r1     // Catch:{ all -> 0x0024 }
            r6.L$1 = r2     // Catch:{ all -> 0x0024 }
            r6.L$2 = r2     // Catch:{ all -> 0x0024 }
            r4 = 4
            r6.label = r4     // Catch:{ all -> 0x0024 }
            java.lang.Object r7 = r3.invoke(r1, r7, r6)     // Catch:{ all -> 0x0024 }
            if (r7 != r0) goto L_0x00a8
            return r0
        L_0x00a8:
            gm.p<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.c<? super kotlin.d1>, java.lang.Object> r7 = r6.$complete
            r6.L$0 = r2
            r2 = 5
            r6.label = r2
            java.lang.Object r7 = r7.invoke(r1, r6)
            if (r7 != r0) goto L_0x00b6
            return r0
        L_0x00b6:
            kotlin.d1 r7 = kotlin.d1.f92397a
            return r7
        L_0x00b9:
            gm.p<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.c<? super kotlin.d1>, java.lang.Object> r3 = r6.$complete
            r6.L$0 = r7
            r6.L$1 = r2
            r6.L$2 = r2
            r2 = 6
            r6.label = r2
            java.lang.Object r1 = r3.invoke(r1, r6)
            if (r1 != r0) goto L_0x00cb
            return r0
        L_0x00cb:
            r0 = r7
        L_0x00cc:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.base.BaseViewModel$handleException$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

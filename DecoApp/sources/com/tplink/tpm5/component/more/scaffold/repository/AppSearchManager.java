package com.tplink.tpm5.component.more.scaffold.repository;

import android.content.Context;
import androidx.appsearch.app.c;
import gm.p;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 32\u00020\u0001:\u0001&B\u0017\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0013\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004J5\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\b\u001a\u00020\u0006H@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\t2\u0006\u0010\u000e\u001a\u00020\rH@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00122\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00122\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\rH@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0011J/\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\t2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0019J\u0019\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060 H@ø\u0001\u0000¢\u0006\u0004\b!\u0010\u0004J\u0013\u0010\"\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\"\u0010\u0004J\u0006\u0010#\u001a\u00020\u0006R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b*\u0010+\u0002\u0004\n\u0002\b\u0019¨\u00064"}, d2 = {"Lcom/tplink/tpm5/component/more/scaffold/repository/AppSearchManager;", "", "Lkotlin/d1;", "f", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "", "searchTypes", "networkId", "Landroidx/appsearch/app/a;", "Landroidx/appsearch/app/g;", "i", "(Ljava/util/Collection;Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplink/tpm5/component/more/scaffold/repository/bo/SearchModule;", "searchModule", "Ljava/lang/Void;", "e", "(Lcom/tplink/tpm5/component/more/scaffold/repository/bo/SearchModule;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "items", "g", "(Ljava/util/List;Lkotlin/coroutines/c;)Ljava/lang/Object;", "query", "Landroidx/appsearch/app/q;", "k", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "l", "module", "o", "namespace", "id", "n", "", "m", "h", "j", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "a", "Lkotlinx/coroutines/flow/MutableStateFlow;", "isInitialized", "Landroidx/appsearch/app/c;", "b", "Landroidx/appsearch/app/c;", "appSearchSession", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;)V", "c", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class AppSearchManager {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f64749c = new a((u) null);

    /* renamed from: d  reason: collision with root package name */
    private static final int f64750d = 2;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final String f64751e = "moreSearchDatabase";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final MutableStateFlow<Boolean> f64752a = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public c f64753b;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$1", f = "AppSearchManager.kt", i = {}, l = {38, 47, 51}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$1  reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements p<CoroutineScope, kotlin.coroutines.c<? super d1>, Object> {
        Object L$0;
        int label;
        final /* synthetic */ AppSearchManager this$0;

        {
            this.this$0 = r1;
        }

        @NotNull
        public final kotlin.coroutines.c<d1> create(@Nullable Object obj, @NotNull kotlin.coroutines.c<?> cVar) {
            return new AnonymousClass1(this.this$0, context, cVar);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable kotlin.coroutines.c<? super d1> cVar) {
            return ((AnonymousClass1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:25:0x00c0 A[Catch:{ all -> 0x0028 }, RETURN] */
        @org.jetbrains.annotations.Nullable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Class<com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule> r0 = com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule.class
                java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
                int r2 = r10.label
                java.lang.String r3 = "appSearchSession"
                r4 = 3
                r5 = 0
                r6 = 2
                r7 = 1
                if (r2 == 0) goto L_0x0033
                if (r2 == r7) goto L_0x002b
                if (r2 == r6) goto L_0x0023
                if (r2 == r4) goto L_0x001e
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L_0x001e:
                kotlin.d0.n(r11)     // Catch:{ all -> 0x0028 }
                goto L_0x00c1
            L_0x0023:
                kotlin.d0.n(r11)     // Catch:{ all -> 0x0028 }
                goto L_0x00ab
            L_0x0028:
                r11 = move-exception
                goto L_0x00c7
            L_0x002b:
                java.lang.Object r2 = r10.L$0
                com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r2 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager) r2
                kotlin.d0.n(r11)
                goto L_0x0059
            L_0x0033:
                kotlin.d0.n(r11)
                com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r2 = r10.this$0
                androidx.appsearch.localstorage.m$b$a r11 = new androidx.appsearch.localstorage.m$b$a
                android.content.Context r8 = r8
                java.lang.String r9 = "moreSearchDatabase"
                r11.<init>(r8, r9)
                androidx.appsearch.localstorage.m$b r11 = r11.a()
                e3.a r11 = androidx.appsearch.localstorage.m.e(r11)
                java.lang.String r8 = "createSearchSession(\n   …build()\n                )"
                kotlin.jvm.internal.f0.o(r11, r8)
                r10.L$0 = r2
                r10.label = r7
                java.lang.Object r11 = androidx.concurrent.futures.ListenableFutureKt.b(r11, r10)
                if (r11 != r1) goto L_0x0059
                return r1
            L_0x0059:
                java.lang.String r8 = "createSearchSession(\n   …                ).await()"
                kotlin.jvm.internal.f0.o(r11, r8)
                androidx.appsearch.app.c r11 = (androidx.appsearch.app.c) r11
                r2.f64753b = r11
                androidx.appsearch.app.t$a r11 = new androidx.appsearch.app.t$a     // Catch:{ all -> 0x0028 }
                r11.<init>()     // Catch:{ all -> 0x0028 }
                java.lang.Class[] r2 = new java.lang.Class[r7]     // Catch:{ all -> 0x0028 }
                r8 = 0
                r2[r8] = r0     // Catch:{ all -> 0x0028 }
                androidx.appsearch.app.t$a r11 = r11.b(r2)     // Catch:{ all -> 0x0028 }
                androidx.appsearch.app.t$a r11 = r11.n(r6)     // Catch:{ all -> 0x0028 }
                java.lang.String r0 = r0.getSimpleName()     // Catch:{ all -> 0x0028 }
                com.tplink.tpm5.component.more.scaffold.repository.a r2 = new com.tplink.tpm5.component.more.scaffold.repository.a     // Catch:{ all -> 0x0028 }
                r2.<init>()     // Catch:{ all -> 0x0028 }
                androidx.appsearch.app.t$a r11 = r11.j(r0, r2)     // Catch:{ all -> 0x0028 }
                androidx.appsearch.app.t r11 = r11.e()     // Catch:{ all -> 0x0028 }
                java.lang.String r0 = "Builder().addDocumentCla…                 .build()"
                kotlin.jvm.internal.f0.o(r11, r0)     // Catch:{ all -> 0x0028 }
                com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r0 = r10.this$0     // Catch:{ all -> 0x0028 }
                androidx.appsearch.app.c r0 = r0.f64753b     // Catch:{ all -> 0x0028 }
                if (r0 != 0) goto L_0x0097
                kotlin.jvm.internal.f0.S(r3)     // Catch:{ all -> 0x0028 }
                r0 = r5
            L_0x0097:
                e3.a r11 = r0.j1(r11)     // Catch:{ all -> 0x0028 }
                java.lang.String r0 = "appSearchSession.setSchema(setSchemaRequest)"
                kotlin.jvm.internal.f0.o(r11, r0)     // Catch:{ all -> 0x0028 }
                r10.L$0 = r5     // Catch:{ all -> 0x0028 }
                r10.label = r6     // Catch:{ all -> 0x0028 }
                java.lang.Object r11 = androidx.concurrent.futures.ListenableFutureKt.b(r11, r10)     // Catch:{ all -> 0x0028 }
                if (r11 != r1) goto L_0x00ab
                return r1
            L_0x00ab:
                com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r11 = r10.this$0     // Catch:{ all -> 0x0028 }
                kotlinx.coroutines.flow.MutableStateFlow r11 = r11.f64752a     // Catch:{ all -> 0x0028 }
                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.a.a(r7)     // Catch:{ all -> 0x0028 }
                r11.setValue(r0)     // Catch:{ all -> 0x0028 }
                r10.label = r4     // Catch:{ all -> 0x0028 }
                java.lang.Object r11 = kotlinx.coroutines.DelayKt.awaitCancellation(r10)     // Catch:{ all -> 0x0028 }
                if (r11 != r1) goto L_0x00c1
                return r1
            L_0x00c1:
                kotlin.KotlinNothingValueException r11 = new kotlin.KotlinNothingValueException     // Catch:{ all -> 0x0028 }
                r11.<init>()     // Catch:{ all -> 0x0028 }
                throw r11     // Catch:{ all -> 0x0028 }
            L_0x00c7:
                com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r0 = r10.this$0
                androidx.appsearch.app.c r0 = r0.f64753b
                if (r0 != 0) goto L_0x00d3
                kotlin.jvm.internal.f0.S(r3)
                goto L_0x00d4
            L_0x00d3:
                r5 = r0
            L_0x00d4:
                r5.close()
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/tpm5/component/more/scaffold/repository/AppSearchManager$a;", "", "", "DATABASE_NAME", "Ljava/lang/String;", "", "version", "I", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public AppSearchManager(@NotNull final Context context, @NotNull CoroutineScope coroutineScope) {
        f0.p(context, "context");
        f0.p(coroutineScope, "coroutineScope");
        Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(this, (kotlin.coroutines.c<? super AnonymousClass1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final Object f(kotlin.coroutines.c<? super d1> cVar) {
        if (this.f64752a.getValue().booleanValue()) {
            return d1.f92397a;
        }
        Object first = FlowKt.first(this.f64752a, new AppSearchManager$awaitInitialization$2((kotlin.coroutines.c<? super AppSearchManager$awaitInitialization$2>) null), cVar);
        return first == b.h() ? first : d1.f92397a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0088 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(@org.jetbrains.annotations.NotNull com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.c<? super androidx.appsearch.app.a<java.lang.String, java.lang.Void>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$addItem$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$addItem$1 r0 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$addItem$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$addItem$1 r0 = new com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$addItem$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0040
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.d0.n(r8)
            goto L_0x0089
        L_0x002c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0034:
            java.lang.Object r7 = r0.L$1
            com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule r7 = (com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule) r7
            java.lang.Object r2 = r0.L$0
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r2 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager) r2
            kotlin.d0.n(r8)
            goto L_0x0051
        L_0x0040:
            kotlin.d0.n(r8)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = r6.f(r0)
            if (r8 != r1) goto L_0x0050
            return r1
        L_0x0050:
            r2 = r6
        L_0x0051:
            androidx.appsearch.app.m$a r8 = new androidx.appsearch.app.m$a
            r8.<init>()
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r5 = 0
            r4[r5] = r7
            androidx.appsearch.app.m$a r7 = r8.b(r4)
            androidx.appsearch.app.m r7 = r7.e()
            java.lang.String r8 = "Builder().addDocuments(searchModule).build()"
            kotlin.jvm.internal.f0.o(r7, r8)
            androidx.appsearch.app.c r8 = r2.f64753b
            r2 = 0
            if (r8 != 0) goto L_0x0073
            java.lang.String r8 = "appSearchSession"
            kotlin.jvm.internal.f0.S(r8)
            r8 = r2
        L_0x0073:
            e3.a r7 = r8.n1(r7)
            java.lang.String r8 = "appSearchSession.put(request)"
            kotlin.jvm.internal.f0.o(r7, r8)
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r8 = androidx.concurrent.futures.ListenableFutureKt.b(r7, r0)
            if (r8 != r1) goto L_0x0089
            return r1
        L_0x0089:
            java.lang.String r7 = "appSearchSession.put(request).await()"
            kotlin.jvm.internal.f0.o(r8, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager.e(com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x008a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object g(@org.jetbrains.annotations.NotNull java.util.List<com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.c<? super androidx.appsearch.app.a<java.lang.String, java.lang.Void>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$batchAddItems$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$batchAddItems$1 r0 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$batchAddItems$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$batchAddItems$1 r0 = new com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$batchAddItems$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0040
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.d0.n(r7)
            goto L_0x008b
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0034:
            java.lang.Object r6 = r0.L$1
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r2 = r0.L$0
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r2 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager) r2
            kotlin.d0.n(r7)
            goto L_0x0051
        L_0x0040:
            kotlin.d0.n(r7)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r7 = r5.f(r0)
            if (r7 != r1) goto L_0x0050
            return r1
        L_0x0050:
            r2 = r5
        L_0x0051:
            java.util.ArrayList r7 = new java.util.ArrayList
            java.util.Collection r6 = (java.util.Collection) r6
            r7.<init>(r6)
            androidx.appsearch.app.m$a r6 = new androidx.appsearch.app.m$a
            r6.<init>()
            androidx.appsearch.app.m$a r6 = r6.a(r7)
            androidx.appsearch.app.m r6 = r6.e()
            java.lang.String r7 = "Builder().addDocuments(searchList).build()"
            kotlin.jvm.internal.f0.o(r6, r7)
            androidx.appsearch.app.c r7 = r2.f64753b
            r2 = 0
            if (r7 != 0) goto L_0x0075
            java.lang.String r7 = "appSearchSession"
            kotlin.jvm.internal.f0.S(r7)
            r7 = r2
        L_0x0075:
            e3.a r6 = r7.n1(r6)
            java.lang.String r7 = "appSearchSession.put(request)"
            kotlin.jvm.internal.f0.o(r6, r7)
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r7 = androidx.concurrent.futures.ListenableFutureKt.b(r6, r0)
            if (r7 != r1) goto L_0x008b
            return r1
        L_0x008b:
            java.lang.String r6 = "appSearchSession.put(request).await()"
            kotlin.jvm.internal.f0.o(r7, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager.g(java.util.List, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object h(@org.jetbrains.annotations.NotNull kotlin.coroutines.c<? super kotlin.d1> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$close$1
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$close$1 r0 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$close$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$close$1 r0 = new com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$close$1
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r0 = r0.L$0
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r0 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager) r0
            kotlin.d0.n(r5)
            goto L_0x0044
        L_0x002d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0035:
            kotlin.d0.n(r5)
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r4.f(r0)
            if (r5 != r1) goto L_0x0043
            return r1
        L_0x0043:
            r0 = r4
        L_0x0044:
            androidx.appsearch.app.c r5 = r0.f64753b
            if (r5 != 0) goto L_0x004e
            java.lang.String r5 = "appSearchSession"
            kotlin.jvm.internal.f0.S(r5)
            r5 = 0
        L_0x004e:
            r5.close()
            kotlin.d1 r5 = kotlin.d1.f92397a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager.h(kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v8, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x008c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object i(@org.jetbrains.annotations.NotNull java.util.Collection<java.lang.String> r6, @org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.c<? super androidx.appsearch.app.a<java.lang.String, androidx.appsearch.app.g>> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$getItem$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$getItem$1 r0 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$getItem$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$getItem$1 r0 = new com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$getItem$1
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0045
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.d0.n(r8)
            goto L_0x008d
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0034:
            java.lang.Object r6 = r0.L$2
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.L$1
            java.util.Collection r6 = (java.util.Collection) r6
            java.lang.Object r2 = r0.L$0
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r2 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager) r2
            kotlin.d0.n(r8)
            goto L_0x0058
        L_0x0045:
            kotlin.d0.n(r8)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r4
            java.lang.Object r8 = r5.f(r0)
            if (r8 != r1) goto L_0x0057
            return r1
        L_0x0057:
            r2 = r5
        L_0x0058:
            androidx.appsearch.app.h$a r8 = new androidx.appsearch.app.h$a
            r8.<init>(r7)
            androidx.appsearch.app.h$a r6 = r8.a(r6)
            androidx.appsearch.app.h r6 = r6.d()
            java.lang.String r7 = "Builder(networkId).addIds(searchTypes).build()"
            kotlin.jvm.internal.f0.o(r6, r7)
            androidx.appsearch.app.c r7 = r2.f64753b
            r8 = 0
            if (r7 != 0) goto L_0x0075
            java.lang.String r7 = "appSearchSession"
            kotlin.jvm.internal.f0.S(r7)
            r7 = r8
        L_0x0075:
            e3.a r6 = r7.X0(r6)
            java.lang.String r7 = "appSearchSession.getByDocumentId(request)"
            kotlin.jvm.internal.f0.o(r6, r7)
            r0.L$0 = r8
            r0.L$1 = r8
            r0.L$2 = r8
            r0.label = r3
            java.lang.Object r8 = androidx.concurrent.futures.ListenableFutureKt.b(r6, r0)
            if (r8 != r1) goto L_0x008d
            return r1
        L_0x008d:
            java.lang.String r6 = "appSearchSession.getByDocumentId(request).await()"
            kotlin.jvm.internal.f0.o(r8, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager.i(java.util.Collection, java.lang.String, kotlin.coroutines.c):java.lang.Object");
    }

    @NotNull
    public final String j() {
        String language = Locale.getDefault().getLanguage();
        f0.o(language, "getDefault().language");
        return language;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v11, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00b3 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object k(@org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull java.lang.String r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.c<? super java.util.List<androidx.appsearch.app.q>> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$queryItems$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$queryItems$1 r0 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$queryItems$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$queryItems$1 r0 = new com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$queryItems$1
            r0.<init>(r7, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0046
            if (r2 == r4) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            kotlin.d0.n(r10)
            goto L_0x00b4
        L_0x002d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0035:
            java.lang.Object r8 = r0.L$2
            r9 = r8
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r0.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r2 = r0.L$0
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r2 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager) r2
            kotlin.d0.n(r10)
            goto L_0x0059
        L_0x0046:
            kotlin.d0.n(r10)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r4
            java.lang.Object r10 = r7.f(r0)
            if (r10 != r1) goto L_0x0058
            return r1
        L_0x0058:
            r2 = r7
        L_0x0059:
            androidx.appsearch.app.SearchSpec$a r10 = new androidx.appsearch.app.SearchSpec$a
            r10.<init>()
            java.lang.String[] r5 = new java.lang.String[r4]
            r6 = 0
            r5[r6] = r9
            java.util.ArrayList r9 = kotlin.collections.CollectionsKt__CollectionsKt.s(r5)
            androidx.appsearch.app.SearchSpec$a r9 = r10.c(r9)
            androidx.appsearch.app.SearchSpec$a r9 = r9.n(r4)
            androidx.appsearch.app.SearchSpec$a r9 = r9.m(r4)
            r10 = 100
            androidx.appsearch.app.SearchSpec$a r9 = r9.o(r10)
            r10 = 20
            androidx.appsearch.app.SearchSpec$a r9 = r9.p(r3, r10)
            androidx.appsearch.app.SearchSpec r9 = r9.j()
            java.lang.String r10 = "Builder()\n            .a… 20)\n            .build()"
            kotlin.jvm.internal.f0.o(r9, r10)
            androidx.appsearch.app.c r10 = r2.f64753b
            r2 = 0
            if (r10 != 0) goto L_0x0093
            java.lang.String r10 = "appSearchSession"
            kotlin.jvm.internal.f0.S(r10)
            r10 = r2
        L_0x0093:
            androidx.appsearch.app.s r8 = r10.E(r8, r9)
            java.lang.String r9 = "appSearchSession.search(query, searchSpec)"
            kotlin.jvm.internal.f0.o(r8, r9)
            e3.a r8 = r8.g0()
            java.lang.String r9 = "searchResults.nextPage"
            kotlin.jvm.internal.f0.o(r8, r9)
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r10 = androidx.concurrent.futures.ListenableFutureKt.b(r8, r0)
            if (r10 != r1) goto L_0x00b4
            return r1
        L_0x00b4:
            java.lang.String r8 = "searchResults.nextPage.await()"
            kotlin.jvm.internal.f0.o(r10, r8)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager.k(java.lang.String, java.lang.String, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v11, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00b4 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object l(@org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.c<? super java.util.List<androidx.appsearch.app.q>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$queryLatestItems$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$queryLatestItems$1 r0 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$queryLatestItems$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$queryLatestItems$1 r0 = new com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$queryLatestItems$1
            r0.<init>(r6, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0046
            if (r2 == r4) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            kotlin.d0.n(r9)
            goto L_0x00b5
        L_0x002d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0035:
            java.lang.Object r7 = r0.L$2
            r8 = r7
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r2 = r0.L$0
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r2 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager) r2
            kotlin.d0.n(r9)
            goto L_0x0059
        L_0x0046:
            kotlin.d0.n(r9)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r4
            java.lang.Object r9 = r6.f(r0)
            if (r9 != r1) goto L_0x0058
            return r1
        L_0x0058:
            r2 = r6
        L_0x0059:
            androidx.appsearch.app.SearchSpec$a r9 = new androidx.appsearch.app.SearchSpec$a
            r9.<init>()
            java.lang.String[] r4 = new java.lang.String[r4]
            r5 = 0
            r4[r5] = r8
            java.util.ArrayList r8 = kotlin.collections.CollectionsKt__CollectionsKt.s(r4)
            androidx.appsearch.app.SearchSpec$a r8 = r9.c(r8)
            r9 = 5
            androidx.appsearch.app.SearchSpec$a r8 = r8.n(r9)
            androidx.appsearch.app.SearchSpec$a r8 = r8.m(r5)
            r9 = 100
            androidx.appsearch.app.SearchSpec$a r8 = r8.o(r9)
            r9 = 20
            androidx.appsearch.app.SearchSpec$a r8 = r8.p(r3, r9)
            androidx.appsearch.app.SearchSpec r8 = r8.j()
            java.lang.String r9 = "Builder()\n            .a… 20)\n            .build()"
            kotlin.jvm.internal.f0.o(r8, r9)
            androidx.appsearch.app.c r9 = r2.f64753b
            r2 = 0
            if (r9 != 0) goto L_0x0094
            java.lang.String r9 = "appSearchSession"
            kotlin.jvm.internal.f0.S(r9)
            r9 = r2
        L_0x0094:
            androidx.appsearch.app.s r7 = r9.E(r7, r8)
            java.lang.String r8 = "appSearchSession.search(query, searchSpec)"
            kotlin.jvm.internal.f0.o(r7, r8)
            e3.a r7 = r7.g0()
            java.lang.String r8 = "searchResults.nextPage"
            kotlin.jvm.internal.f0.o(r7, r8)
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r9 = androidx.concurrent.futures.ListenableFutureKt.b(r7, r0)
            if (r9 != r1) goto L_0x00b5
            return r1
        L_0x00b5:
            java.lang.String r7 = "searchResults.nextPage.await()"
            kotlin.jvm.internal.f0.o(r9, r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager.l(java.lang.String, java.lang.String, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0069 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m(@org.jetbrains.annotations.NotNull kotlin.coroutines.c<? super java.util.Set<java.lang.String>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$querySupportLocales$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$querySupportLocales$1 r0 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$querySupportLocales$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$querySupportLocales$1 r0 = new com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$querySupportLocales$1
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.d0.n(r6)
            goto L_0x006a
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0034:
            java.lang.Object r2 = r0.L$0
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r2 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager) r2
            kotlin.d0.n(r6)
            goto L_0x004b
        L_0x003c:
            kotlin.d0.n(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r5.f(r0)
            if (r6 != r1) goto L_0x004a
            return r1
        L_0x004a:
            r2 = r5
        L_0x004b:
            androidx.appsearch.app.c r6 = r2.f64753b
            r2 = 0
            if (r6 != 0) goto L_0x0056
            java.lang.String r6 = "appSearchSession"
            kotlin.jvm.internal.f0.S(r6)
            r6 = r2
        L_0x0056:
            e3.a r6 = r6.m2()
            java.lang.String r4 = "appSearchSession.namespaces"
            kotlin.jvm.internal.f0.o(r6, r4)
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r6 = androidx.concurrent.futures.ListenableFutureKt.b(r6, r0)
            if (r6 != r1) goto L_0x006a
            return r1
        L_0x006a:
            java.lang.String r0 = "appSearchSession.namespaces.await()"
            kotlin.jvm.internal.f0.o(r6, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager.m(kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v8, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0091 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object n(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.c<? super androidx.appsearch.app.a<java.lang.String, java.lang.Void>> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$removeItem$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$removeItem$1 r0 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$removeItem$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$removeItem$1 r0 = new com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$removeItem$1
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0045
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.d0.n(r8)
            goto L_0x0092
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0034:
            java.lang.Object r6 = r0.L$2
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r2 = r0.L$0
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r2 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager) r2
            kotlin.d0.n(r8)
            goto L_0x0058
        L_0x0045:
            kotlin.d0.n(r8)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r7
            r0.label = r4
            java.lang.Object r8 = r5.f(r0)
            if (r8 != r1) goto L_0x0057
            return r1
        L_0x0057:
            r2 = r5
        L_0x0058:
            androidx.appsearch.app.n$a r8 = new androidx.appsearch.app.n$a
            r8.<init>(r6)
            java.lang.String[] r6 = new java.lang.String[r4]
            r4 = 0
            r6[r4] = r7
            androidx.appsearch.app.n$a r6 = r8.b(r6)
            androidx.appsearch.app.n r6 = r6.c()
            java.lang.String r7 = "Builder(namespace).addIds(id).build()"
            kotlin.jvm.internal.f0.o(r6, r7)
            androidx.appsearch.app.c r7 = r2.f64753b
            r8 = 0
            if (r7 != 0) goto L_0x007a
            java.lang.String r7 = "appSearchSession"
            kotlin.jvm.internal.f0.S(r7)
            r7 = r8
        L_0x007a:
            e3.a r6 = r7.O2(r6)
            java.lang.String r7 = "appSearchSession.remove(request)"
            kotlin.jvm.internal.f0.o(r6, r7)
            r0.L$0 = r8
            r0.L$1 = r8
            r0.L$2 = r8
            r0.label = r3
            java.lang.Object r8 = androidx.concurrent.futures.ListenableFutureKt.b(r6, r0)
            if (r8 != r1) goto L_0x0092
            return r1
        L_0x0092:
            java.lang.String r6 = "appSearchSession.remove(request).await()"
            kotlin.jvm.internal.f0.o(r8, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager.n(java.lang.String, java.lang.String, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x008b A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o(@org.jetbrains.annotations.NotNull com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.c<? super kotlin.d1> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$reportUsage$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$reportUsage$1 r0 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$reportUsage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$reportUsage$1 r0 = new com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$reportUsage$1
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            java.lang.String r3 = "appSearchSession"
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x0047
            if (r2 == r5) goto L_0x003b
            if (r2 != r4) goto L_0x0033
            java.lang.Object r8 = r0.L$0
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r8 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager) r8
            kotlin.d0.n(r9)
            goto L_0x008d
        L_0x0033:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003b:
            java.lang.Object r8 = r0.L$1
            com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule r8 = (com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule) r8
            java.lang.Object r2 = r0.L$0
            com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r2 = (com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager) r2
            kotlin.d0.n(r9)
            goto L_0x0058
        L_0x0047:
            kotlin.d0.n(r9)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r5
            java.lang.Object r9 = r7.f(r0)
            if (r9 != r1) goto L_0x0057
            return r1
        L_0x0057:
            r2 = r7
        L_0x0058:
            androidx.appsearch.app.p$a r9 = new androidx.appsearch.app.p$a
            java.lang.String r5 = r8.getNamespace()
            java.lang.String r8 = r8.getId()
            r9.<init>(r5, r8)
            androidx.appsearch.app.p r8 = r9.a()
            java.lang.String r9 = "Builder(module.namespace….id)\n            .build()"
            kotlin.jvm.internal.f0.o(r8, r9)
            androidx.appsearch.app.c r9 = r2.f64753b
            if (r9 != 0) goto L_0x0076
            kotlin.jvm.internal.f0.S(r3)
            r9 = r6
        L_0x0076:
            e3.a r8 = r9.f2(r8)
            java.lang.String r9 = "appSearchSession.reportUsage(usageSpec)"
            kotlin.jvm.internal.f0.o(r8, r9)
            r0.L$0 = r2
            r0.L$1 = r6
            r0.label = r4
            java.lang.Object r8 = androidx.concurrent.futures.ListenableFutureKt.b(r8, r0)
            if (r8 != r1) goto L_0x008c
            return r1
        L_0x008c:
            r8 = r2
        L_0x008d:
            androidx.appsearch.app.c r8 = r8.f64753b
            if (r8 != 0) goto L_0x0095
            kotlin.jvm.internal.f0.S(r3)
            goto L_0x0096
        L_0x0095:
            r6 = r8
        L_0x0096:
            r6.Y0()
            kotlin.d1 r8 = kotlin.d1.f92397a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager.o(com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule, kotlin.coroutines.c):java.lang.Object");
    }
}

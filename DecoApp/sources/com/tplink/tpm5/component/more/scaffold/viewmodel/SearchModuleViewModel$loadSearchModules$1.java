package com.tplink.tpm5.component.more.scaffold.viewmodel;

import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel$loadSearchModules$1", f = "SearchModuleViewModel.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
final class SearchModuleViewModel$loadSearchModules$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    int label;
    final /* synthetic */ SearchModuleViewModel this$0;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel$loadSearchModules$1$1", f = "SearchModuleViewModel.kt", i = {0, 1, 1, 2, 2}, l = {98, 102, 117, 124, 130}, m = "invokeSuspend", n = {"networkId", "networkId", "cache", "networkId", "cache"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"})
    /* renamed from: com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel$loadSearchModules$1$1  reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
        Object L$0;
        Object L$1;
        int label;

        @NotNull
        public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
            return new AnonymousClass1(searchModuleViewModel, cVar);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
            return ((AnonymousClass1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:28:0x00c9  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x00e5  */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x014b A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x0154  */
        /* JADX WARNING: Removed duplicated region for block: B:64:0x01d5  */
        /* JADX WARNING: Removed duplicated region for block: B:66:0x01db  */
        /* JADX WARNING: Removed duplicated region for block: B:74:0x0203  */
        @org.jetbrains.annotations.Nullable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r28) {
            /*
                r27 = this;
                r0 = r27
                java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
                int r2 = r0.label
                r4 = 5
                r5 = 4
                r6 = 3
                r7 = 2
                java.lang.String r8 = "moduleList"
                r9 = 1
                r10 = 0
                if (r2 == 0) goto L_0x005b
                if (r2 == r9) goto L_0x0051
                if (r2 == r7) goto L_0x0041
                if (r2 == r6) goto L_0x0032
                if (r2 == r5) goto L_0x002b
                if (r2 != r4) goto L_0x0023
                kotlin.d0.n(r28)
                r2 = r28
                goto L_0x01fb
            L_0x0023:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L_0x002b:
                kotlin.d0.n(r28)
                r2 = r28
                goto L_0x01cd
            L_0x0032:
                java.lang.Object r2 = r0.L$1
                androidx.appsearch.app.a r2 = (androidx.appsearch.app.a) r2
                java.lang.Object r3 = r0.L$0
                java.lang.String r3 = (java.lang.String) r3
                kotlin.d0.n(r28)
                r4 = r28
                goto L_0x014c
            L_0x0041:
                java.lang.Object r2 = r0.L$1
                androidx.appsearch.app.a r2 = (androidx.appsearch.app.a) r2
                java.lang.Object r7 = r0.L$0
                java.lang.String r7 = (java.lang.String) r7
                kotlin.d0.n(r28)
                r3 = r7
                r7 = r28
                goto L_0x00c1
            L_0x0051:
                java.lang.Object r2 = r0.L$0
                java.lang.String r2 = (java.lang.String) r2
                kotlin.d0.n(r28)
                r3 = r28
                goto L_0x009d
            L_0x005b:
                kotlin.d0.n(r28)
                com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel r2 = r3
                com.tplink.libtpnetwork.mesh.context.c r2 = r2.f60585c
                java.lang.String r2 = r2.z()
                com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel r11 = r3
                com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r11 = r11.f64818h
                com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent[] r12 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.values()
                java.util.ArrayList r13 = new java.util.ArrayList
                int r14 = r12.length
                r13.<init>(r14)
                int r14 = r12.length
                r15 = 0
            L_0x007a:
                if (r15 >= r14) goto L_0x0088
                r16 = r12[r15]
                java.lang.String r3 = r16.getId()
                r13.add(r3)
                int r15 = r15 + 1
                goto L_0x007a
            L_0x0088:
                com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel r3 = r3
                com.tplink.libtpnetwork.mesh.context.c r3 = r3.f60585c
                java.lang.String r3 = r3.z()
                r0.L$0 = r2
                r0.label = r9
                java.lang.Object r3 = r11.i(r13, r3, r0)
                if (r3 != r1) goto L_0x009d
                return r1
            L_0x009d:
                androidx.appsearch.app.a r3 = (androidx.appsearch.app.a) r3
                java.util.Map r11 = r3.c()
                boolean r11 = r11.isEmpty()
                if (r11 == 0) goto L_0x00cc
                com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel r11 = r3
                com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r11 = r11.f64818h
                r0.L$0 = r2
                r0.L$1 = r3
                r0.label = r7
                java.lang.Object r7 = r11.m(r0)
                if (r7 != r1) goto L_0x00bc
                return r1
            L_0x00bc:
                r26 = r3
                r3 = r2
                r2 = r26
            L_0x00c1:
                java.util.Set r7 = (java.util.Set) r7
                boolean r7 = r7.contains(r3)
                if (r7 == 0) goto L_0x00d1
                kotlin.d1 r1 = kotlin.d1.f92397a
                return r1
            L_0x00cc:
                r26 = r3
                r3 = r2
                r2 = r26
            L_0x00d1:
                com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel r7 = r3
                java.util.ArrayList r11 = new java.util.ArrayList
                r11.<init>()
                r7.f64820j = r11
                com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent[] r7 = com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent.values()
                com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel r11 = r3
                int r12 = r7.length
                r13 = 0
            L_0x00e3:
                if (r13 >= r12) goto L_0x0139
                r14 = r7[r13]
                com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule r15 = new com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule
                com.tplink.tpm5.component.more.scaffold.bean.MoreFunctionComponent r16 = r14.getParentComponent()
                if (r16 == 0) goto L_0x00f6
                java.lang.String r16 = r16.getId()
                r19 = r16
                goto L_0x00f8
            L_0x00f6:
                r19 = r10
            L_0x00f8:
                java.lang.String r4 = r14.getId()
                java.lang.String r5 = "it.id"
                kotlin.jvm.internal.f0.o(r4, r5)
                int r21 = r14.ordinal()
                android.app.Application r5 = r11.getApplication()
                int r14 = r14.getDescriptionResource()
                java.lang.String r5 = r5.getString(r14)
                java.lang.String r14 = "getApplication<Applicati…g(it.descriptionResource)"
                kotlin.jvm.internal.f0.o(r5, r14)
                r23 = 0
                r24 = 32
                r25 = 0
                r17 = r15
                r18 = r3
                r20 = r4
                r22 = r5
                r17.<init>((java.lang.String) r18, (java.lang.String) r19, (java.lang.String) r20, (int) r21, (java.lang.String) r22, (boolean) r23, (int) r24, (kotlin.jvm.internal.u) r25)
                java.util.ArrayList r4 = r11.f64820j
                if (r4 != 0) goto L_0x0131
                kotlin.jvm.internal.f0.S(r8)
                r4 = r10
            L_0x0131:
                r4.add(r15)
                int r13 = r13 + 1
                r4 = 5
                r5 = 4
                goto L_0x00e3
            L_0x0139:
                com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel r4 = r3
                com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r4 = r4.f64818h
                r0.L$0 = r3
                r0.L$1 = r2
                r0.label = r6
                java.lang.Object r4 = r4.m(r0)
                if (r4 != r1) goto L_0x014c
                return r1
            L_0x014c:
                java.util.Set r4 = (java.util.Set) r4
                boolean r3 = r4.contains(r3)
                if (r3 == 0) goto L_0x01db
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                java.util.Map r2 = r2.d()
                java.util.Collection r2 = r2.values()
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.Iterator r2 = r2.iterator()
            L_0x0167:
                boolean r4 = r2.hasNext()
                if (r4 == 0) goto L_0x0188
                java.lang.Object r4 = r2.next()
                androidx.appsearch.app.g r4 = (androidx.appsearch.app.g) r4
                java.lang.Class<com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule> r5 = com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule.class
                java.lang.Object r4 = r4.D(r5)
                java.lang.String r5 = "it.toDocumentClass(SearchModule::class.java)"
                kotlin.jvm.internal.f0.o(r4, r5)
                com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule r4 = (com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule) r4
                java.lang.String r4 = r4.getModule()
                r3.add(r4)
                goto L_0x0167
            L_0x0188:
                com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel r2 = r3
                com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r2 = r2.f64818h
                com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel r4 = r3
                java.util.ArrayList r4 = r4.f64820j
                if (r4 != 0) goto L_0x019a
                kotlin.jvm.internal.f0.S(r8)
                r4 = r10
            L_0x019a:
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                java.util.Iterator r4 = r4.iterator()
            L_0x01a3:
                boolean r6 = r4.hasNext()
                if (r6 == 0) goto L_0x01bf
                java.lang.Object r6 = r4.next()
                r7 = r6
                com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule r7 = (com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule) r7
                java.lang.String r7 = r7.getModule()
                boolean r7 = r3.contains(r7)
                r7 = r7 ^ r9
                if (r7 == 0) goto L_0x01a3
                r5.add(r6)
                goto L_0x01a3
            L_0x01bf:
                r0.L$0 = r10
                r0.L$1 = r10
                r3 = 4
                r0.label = r3
                java.lang.Object r2 = r2.g(r5, r0)
                if (r2 != r1) goto L_0x01cd
                return r1
            L_0x01cd:
                androidx.appsearch.app.a r2 = (androidx.appsearch.app.a) r2
                boolean r1 = r2.e()
                if (r1 != 0) goto L_0x0206
                java.lang.String r1 = "Failed to add failures items"
            L_0x01d7:
                td.a.A(r1)
                goto L_0x0206
            L_0x01db:
                com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel r2 = r3
                com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager r2 = r2.f64818h
                com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel r3 = r3
                java.util.ArrayList r3 = r3.f64820j
                if (r3 != 0) goto L_0x01ed
                kotlin.jvm.internal.f0.S(r8)
                r3 = r10
            L_0x01ed:
                r0.L$0 = r10
                r0.L$1 = r10
                r4 = 5
                r0.label = r4
                java.lang.Object r2 = r2.g(r3, r0)
                if (r2 != r1) goto L_0x01fb
                return r1
            L_0x01fb:
                androidx.appsearch.app.a r2 = (androidx.appsearch.app.a) r2
                boolean r1 = r2.e()
                if (r1 != 0) goto L_0x0206
                java.lang.String r1 = "Failed to add all items"
                goto L_0x01d7
            L_0x0206:
                kotlin.d1 r1 = kotlin.d1.f92397a
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel$loadSearchModules$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SearchModuleViewModel$loadSearchModules$1(SearchModuleViewModel searchModuleViewModel, c<? super SearchModuleViewModel$loadSearchModules$1> cVar) {
        super(2, cVar);
        this.this$0 = searchModuleViewModel;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new SearchModuleViewModel$loadSearchModules$1(this.this$0, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((SearchModuleViewModel$loadSearchModules$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            CoroutineDispatcher e10 = this.this$0.f64815e;
            final SearchModuleViewModel searchModuleViewModel = this.this$0;
            AnonymousClass1 r12 = new AnonymousClass1((c<? super AnonymousClass1>) null);
            this.label = 1;
            if (BuildersKt.withContext(e10, r12, this) == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return d1.f92397a;
    }
}

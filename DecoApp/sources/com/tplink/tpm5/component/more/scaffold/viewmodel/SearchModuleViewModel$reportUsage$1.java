package com.tplink.tpm5.component.more.scaffold.viewmodel;

import com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager;
import com.tplink.tpm5.component.more.scaffold.repository.bo.SearchModule;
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
@DebugMetadata(c = "com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel$reportUsage$1", f = "SearchModuleViewModel.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
final class SearchModuleViewModel$reportUsage$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ SearchModule $module;
    int label;
    final /* synthetic */ SearchModuleViewModel this$0;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel$reportUsage$1$1", f = "SearchModuleViewModel.kt", i = {1}, l = {66, 69, 70}, m = "invokeSuspend", n = {"moduleResult"}, s = {"L$0"})
    /* renamed from: com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel$reportUsage$1$1  reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
        Object L$0;
        int label;

        @NotNull
        public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
            return new AnonymousClass1(searchModule, searchModuleViewModel, cVar);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
            return ((AnonymousClass1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            SearchModule searchModule;
            Object h10 = b.h();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        searchModule = (SearchModule) this.L$0;
                        d0.n(obj);
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                d0.n(obj);
                return d1.f92397a;
            }
            d0.n(obj);
            SearchModule searchModule2 = searchModule;
            if (searchModule2 != null) {
                if (searchModule2.isClick()) {
                    AppSearchManager d10 = searchModuleViewModel.f64818h;
                    SearchModule searchModule3 = searchModule;
                    this.label = 1;
                    if (d10.o(searchModule3, this) == h10) {
                        return h10;
                    }
                } else {
                    searchModule = SearchModule.copy$default(searchModule, (String) null, (String) null, 0, (String) null, (String) null, (String) null, (String) null, true, 127, (Object) null);
                    AppSearchManager d11 = searchModuleViewModel.f64818h;
                    this.L$0 = searchModule;
                    this.label = 2;
                    if (d11.o(searchModule, this) == h10) {
                        return h10;
                    }
                }
            }
            return d1.f92397a;
            AppSearchManager d12 = searchModuleViewModel.f64818h;
            this.L$0 = null;
            this.label = 3;
            if (d12.e(searchModule, this) == h10) {
                return h10;
            }
            return d1.f92397a;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SearchModuleViewModel$reportUsage$1(SearchModuleViewModel searchModuleViewModel, SearchModule searchModule, c<? super SearchModuleViewModel$reportUsage$1> cVar) {
        super(2, cVar);
        this.this$0 = searchModuleViewModel;
        this.$module = searchModule;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new SearchModuleViewModel$reportUsage$1(this.this$0, this.$module, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((SearchModuleViewModel$reportUsage$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            CoroutineDispatcher e10 = this.this$0.f64815e;
            final SearchModule searchModule = this.$module;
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

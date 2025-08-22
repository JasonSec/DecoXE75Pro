package com.tplink.tpm5.component.more.scaffold.viewmodel;

import com.tplink.tpm5.component.more.scaffold.bean.a;
import com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager;
import gm.p;
import java.util.List;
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
@DebugMetadata(c = "com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel$queryItems$1", f = "SearchModuleViewModel.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
final class SearchModuleViewModel$queryItems$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ String $query;
    int label;
    final /* synthetic */ SearchModuleViewModel this$0;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @DebugMetadata(c = "com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel$queryItems$1$1", f = "SearchModuleViewModel.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.tplink.tpm5.component.more.scaffold.viewmodel.SearchModuleViewModel$queryItems$1$1  reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
        int label;

        @NotNull
        public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
            return new AnonymousClass1(searchModuleViewModel, str, cVar);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
            return ((AnonymousClass1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object h10 = b.h();
            int i10 = this.label;
            if (i10 == 0) {
                d0.n(obj);
                AppSearchManager d10 = searchModuleViewModel.f64818h;
                String str = str;
                String z10 = searchModuleViewModel.f60585c.z();
                this.label = 1;
                obj = d10.k(str, z10, this);
                if (obj == h10) {
                    return h10;
                }
            } else if (i10 == 1) {
                d0.n(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            searchModuleViewModel.f64816f.n(new a(false, searchModuleViewModel.s((List) obj)));
            return d1.f92397a;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SearchModuleViewModel$queryItems$1(SearchModuleViewModel searchModuleViewModel, String str, c<? super SearchModuleViewModel$queryItems$1> cVar) {
        super(2, cVar);
        this.this$0 = searchModuleViewModel;
        this.$query = str;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new SearchModuleViewModel$queryItems$1(this.this$0, this.$query, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((SearchModuleViewModel$queryItems$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            CoroutineDispatcher e10 = this.this$0.f64815e;
            final SearchModuleViewModel searchModuleViewModel = this.this$0;
            final String str = this.$query;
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

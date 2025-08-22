package com.tplink.lib.networktoolsbox.ui.pingTest.viewModel;

import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import com.tplink.lib.networktoolsbox.ui.pingTest.model.PingTestHistoryItem;
import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.a;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.pingTest.viewModel.PingTestHistoryViewModel$deleteHistoryItem$1", f = "PingTestHistoryViewModel.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
final class PingTestHistoryViewModel$deleteHistoryItem$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ PingTestHistoryItem $item;
    int label;
    final /* synthetic */ PingTestHistoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PingTestHistoryViewModel$deleteHistoryItem$1(PingTestHistoryViewModel pingTestHistoryViewModel, PingTestHistoryItem pingTestHistoryItem, c<? super PingTestHistoryViewModel$deleteHistoryItem$1> cVar) {
        super(2, cVar);
        this.this$0 = pingTestHistoryViewModel;
        this.$item = pingTestHistoryItem;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new PingTestHistoryViewModel$deleteHistoryItem$1(this.this$0, this.$item, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((PingTestHistoryViewModel$deleteHistoryItem$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            DataBaseStorageRepository access$getDataBaseStorageRepository$p = this.this$0.dataBaseStorageRepository;
            long id2 = this.$item.getId();
            this.label = 1;
            obj = access$getDataBaseStorageRepository$p.deleteHistoryItem(id2, PingTestViewModel.PING_TEST_HISTORY_TYPE, this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((Boolean) obj).booleanValue()) {
            int indexOf = this.this$0.getOriginalHistoryList().indexOf(this.$item);
            PingTestHistoryItem pingTestHistoryItem = null;
            PingTestHistoryItem pingTestHistoryItem2 = indexOf == 0 ? null : this.this$0.getOriginalHistoryList().get(indexOf - 1);
            if (indexOf != this.this$0.getOriginalHistoryList().size() - 1) {
                pingTestHistoryItem = this.this$0.getOriginalHistoryList().get(indexOf + 1);
            }
            if (pingTestHistoryItem2 == null) {
                if (pingTestHistoryItem != null) {
                    pingTestHistoryItem.setShowYear(true);
                }
            } else if (pingTestHistoryItem != null) {
                pingTestHistoryItem.setShowYear(!f0.g(pingTestHistoryItem.getYear(), pingTestHistoryItem2.getYear()));
            }
            this.this$0.getOriginalHistoryList().remove(this.$item);
            if (this.this$0.getOriginalHistoryList().isEmpty()) {
                this.this$0.showEmptyView.q(a.a(true));
            }
            this.this$0.historyList.q(this.this$0.getOriginalHistoryList());
        }
        return d1.f92397a;
    }
}

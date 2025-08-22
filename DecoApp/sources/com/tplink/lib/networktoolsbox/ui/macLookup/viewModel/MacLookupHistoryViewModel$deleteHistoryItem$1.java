package com.tplink.lib.networktoolsbox.ui.macLookup.viewModel;

import androidx.collection.a;
import com.tplink.cloud.bean.tool.MacVendorBean;
import com.tplink.lib.networktoolsbox.common.repository.DataBaseStorageRepository;
import gm.p;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.lib.networktoolsbox.ui.macLookup.viewModel.MacLookupHistoryViewModel$deleteHistoryItem$1", f = "MacLookupHistoryViewModel.kt", i = {0}, l = {72}, m = "invokeSuspend", n = {"id"}, s = {"L$0"})
final class MacLookupHistoryViewModel$deleteHistoryItem$1 extends SuspendLambda implements p<CoroutineScope, c<? super d1>, Object> {
    final /* synthetic */ MacVendorBean $item;
    Object L$0;
    int label;
    final /* synthetic */ MacLookupHistoryViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MacLookupHistoryViewModel$deleteHistoryItem$1(MacLookupHistoryViewModel macLookupHistoryViewModel, MacVendorBean macVendorBean, c<? super MacLookupHistoryViewModel$deleteHistoryItem$1> cVar) {
        super(2, cVar);
        this.this$0 = macLookupHistoryViewModel;
        this.$item = macVendorBean;
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        return new MacLookupHistoryViewModel$deleteHistoryItem$1(this.this$0, this.$item, cVar);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable c<? super d1> cVar) {
        return ((MacLookupHistoryViewModel$deleteHistoryItem$1) create(coroutineScope, cVar)).invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Ref.LongRef longRef;
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            Ref.LongRef longRef2 = new Ref.LongRef();
            longRef2.element = -1;
            a access$getHistoryMap$p = this.this$0.historyMap;
            MacVendorBean macVendorBean = this.$item;
            for (Map.Entry entry : access$getHistoryMap$p.entrySet()) {
                if (f0.g(((MacVendorBean) entry.getValue()).getOui(), macVendorBean.getOui())) {
                    Object key = entry.getKey();
                    f0.o(key, "it.key");
                    longRef2.element = ((Number) key).longValue();
                }
            }
            if (longRef2.element >= 0) {
                DataBaseStorageRepository access$getDataBaseStorageRepo$p = this.this$0.dataBaseStorageRepo;
                long j10 = longRef2.element;
                this.L$0 = longRef2;
                this.label = 1;
                Object deleteHistoryItem = access$getDataBaseStorageRepo$p.deleteHistoryItem(j10, MacLookupViewModel.MAC_LOOKUP_HISTORY_TYPE, this);
                if (deleteHistoryItem == h10) {
                    return h10;
                }
                longRef = longRef2;
                obj = deleteHistoryItem;
            }
            return d1.f92397a;
        } else if (i10 == 1) {
            longRef = (Ref.LongRef) this.L$0;
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((Boolean) obj).booleanValue()) {
            this.this$0.originalHistoryList.remove(this.$item);
            this.this$0.historyMap.remove(kotlin.coroutines.jvm.internal.a.g(longRef.element));
            this.this$0.historyList.n(this.this$0.originalHistoryList);
        }
        return d1.f92397a;
    }
}

package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import com.tplink.design.blank.TPBlankView;
import com.tplink.lib.networktoolsbox.common.adapter.wifi_exam.ExamHistoryListAdapter;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u000520\u0010\u0004\u001a,\u0012\u0004\u0012\u00020\u0001 \u0003*\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u00020\u0000j\b\u0012\u0004\u0012\u00020\u0001`\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ljava/util/ArrayList;", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ExamineResult;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "it", "Lkotlin/d1;", "a", "(Ljava/util/ArrayList;)V"}, k = 3, mv = {1, 7, 1})
final class ExamHistoryListShareFragment$subscribeToViewModel$1 extends Lambda implements l<ArrayList<ExamineResult>, d1> {
    final /* synthetic */ ExamHistoryListShareFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ExamHistoryListShareFragment$subscribeToViewModel$1(ExamHistoryListShareFragment examHistoryListShareFragment) {
        super(1);
        this.this$0 = examHistoryListShareFragment;
    }

    public final void a(ArrayList<ExamineResult> arrayList) {
        ExamHistoryListAdapter J0 = this.this$0.f55059f;
        if (J0 == null) {
            f0.S("adapter");
            J0 = null;
        }
        f0.o(arrayList, "it");
        J0.n(arrayList);
        boolean isEmpty = arrayList.isEmpty();
        ExamHistoryListShareFragment.L0(this.this$0).f66384e.setEndOptionEnable(!isEmpty);
        int i10 = 8;
        ExamHistoryListShareFragment.L0(this.this$0).f66382c.setVisibility(isEmpty ? 8 : 0);
        TPBlankView tPBlankView = ExamHistoryListShareFragment.L0(this.this$0).f66383d;
        if (isEmpty) {
            i10 = 0;
        }
        tPBlankView.setVisibility(i10);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((ArrayList) obj);
        return d1.f92397a;
    }
}

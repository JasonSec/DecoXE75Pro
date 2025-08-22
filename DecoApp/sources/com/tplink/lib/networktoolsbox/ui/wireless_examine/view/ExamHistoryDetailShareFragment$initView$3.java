package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.wireless_examine.viewModel.WirelessExamineHistoryViewModel;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class ExamHistoryDetailShareFragment$initView$3 extends Lambda implements a<String> {
    final /* synthetic */ ExamHistoryDetailShareFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ExamHistoryDetailShareFragment$initView$3(ExamHistoryDetailShareFragment examHistoryDetailShareFragment) {
        super(0);
        this.this$0 = examHistoryDetailShareFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String str;
        String[] strArr = new String[1];
        WirelessExamineHistoryViewModel.HistoryWifiTestInfo f10 = this.this$0.a1().getHistoryWifiTestInfo().f();
        if (f10 != null && f10.getRating() == 1) {
            str = this.this$0.getString(c.r.tools_diagnostic_score, 1);
        } else {
            ExamHistoryDetailShareFragment examHistoryDetailShareFragment = this.this$0;
            int i10 = c.r.tools_diagnostic_scores;
            Object[] objArr = new Object[1];
            WirelessExamineHistoryViewModel.HistoryWifiTestInfo f11 = examHistoryDetailShareFragment.a1().getHistoryWifiTestInfo().f();
            objArr[0] = f11 != null ? Integer.valueOf(f11.getRating()) : null;
            str = examHistoryDetailShareFragment.getString(i10, objArr);
        }
        f0.o(str, "if (mViewModel.getHistor….rating\n                )");
        strArr[0] = str;
        return g.u(strArr, (Boolean) null, 2, (Object) null);
    }
}

package com.tplink.lib.networktoolsbox.ui.wireless_examine.view;

import com.tplink.lib.networktoolsbox.c;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class ExamHistoryDetailShareFragment$initView$1 extends Lambda implements a<String> {
    final /* synthetic */ ExamHistoryDetailShareFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ExamHistoryDetailShareFragment$initView$1(ExamHistoryDetailShareFragment examHistoryDetailShareFragment) {
        super(0);
        this.this$0 = examHistoryDetailShareFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        ExamHistoryDetailShareFragment examHistoryDetailShareFragment = this.this$0;
        return examHistoryDetailShareFragment.getString(c.r.tools_interference_percent, ExamHistoryDetailShareFragment.R0(examHistoryDetailShareFragment).f66332i.getText().toString());
    }
}

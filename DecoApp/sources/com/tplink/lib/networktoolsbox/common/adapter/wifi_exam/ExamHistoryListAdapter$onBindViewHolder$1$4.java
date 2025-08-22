package com.tplink.lib.networktoolsbox.common.adapter.wifi_exam;

import com.tplink.design.util.accessibility.g;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.adapter.wifi_exam.ExamHistoryListAdapter;
import com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class ExamHistoryListAdapter$onBindViewHolder$1$4 extends Lambda implements a<String> {
    final /* synthetic */ ExamHistoryListAdapter.b $it;
    final /* synthetic */ ExamineResult $item;
    final /* synthetic */ ExamHistoryListAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ExamHistoryListAdapter$onBindViewHolder$1$4(ExamHistoryListAdapter.b bVar, ExamineResult examineResult, ExamHistoryListAdapter examHistoryListAdapter) {
        super(0);
        this.$it = bVar;
        this.$item = examineResult;
        this.this$0 = examHistoryListAdapter;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String str;
        String[] strArr = new String[3];
        strArr[0] = this.$it.T().getText().toString();
        strArr[1] = this.$it.V().getText().toString();
        if (((int) this.$item.getExamineResult()) == 1) {
            str = this.this$0.f53908a.getString(c.r.tools_diagnostic_score, new Object[]{1});
        } else {
            str = this.this$0.f53908a.getString(c.r.tools_diagnostic_score, new Object[]{Integer.valueOf((int) this.$item.getExamineResult())});
        }
        f0.o(str, "if (item.examineResult.t…em.examineResult.toInt())");
        strArr[2] = str;
        return g.u(strArr, (Boolean) null, 2, (Object) null);
    }
}

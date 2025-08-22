package com.tplink.apps.feature.advanced.more.afc.view;

import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class AfcActivity$initView$5 extends Lambda implements a<String> {
    final /* synthetic */ AfcActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AfcActivity$initView$5(AfcActivity afcActivity) {
        super(0);
        this.this$0 = afcActivity;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        RecyclerView recyclerView = AfcActivity.G2(this.this$0).f33649l;
        f0.o(recyclerView, "viewBinding.rvDeviceList");
        if (!(recyclerView.getVisibility() == 0)) {
            return AfcActivity.G2(this.this$0).f33656s.getText().toString();
        }
        return g.u(new String[]{AfcActivity.G2(this.this$0).f33656s.getText().toString(), AfcActivity.G2(this.this$0).f33655r.getText().toString()}, (Boolean) null, 2, (Object) null);
    }
}

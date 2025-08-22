package com.tplink.apps.feature.qos.dpi.view;

import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/d1;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1})
final class DpiQosIntroductionFragment$subscribeViewModel$1 extends Lambda implements l<Boolean, d1> {
    final /* synthetic */ DpiQosIntroductionFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosIntroductionFragment$subscribeViewModel$1(DpiQosIntroductionFragment dpiQosIntroductionFragment) {
        super(1);
        this.this$0 = dpiQosIntroductionFragment;
    }

    public final void a(@Nullable Boolean bool) {
        if (f0.g(bool, Boolean.TRUE)) {
            DpiQosIntroductionFragment.A1(this.this$0).f48448b.O();
        } else if (f0.g(bool, Boolean.FALSE)) {
            DpiQosIntroductionFragment.A1(this.this$0).f48448b.O();
            this.this$0.x1();
        } else {
            DpiQosIntroductionFragment.A1(this.this$0).f48448b.setInProgress(true);
            TPIndeterminateProgressButton tPIndeterminateProgressButton = DpiQosIntroductionFragment.A1(this.this$0).f48448b;
            f0.o(tPIndeterminateProgressButton, "viewBinding.btnEnable");
            d g10 = g.g(tPIndeterminateProgressButton);
            final DpiQosIntroductionFragment dpiQosIntroductionFragment = this.this$0;
            g10.r(new a<String>() {
                @Nullable
                /* renamed from: a */
                public final String invoke() {
                    return dpiQosIntroductionFragment.getString(b.o.tpds_progress_button_default_label);
                }
            });
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Boolean) obj);
        return d1.f92397a;
    }
}

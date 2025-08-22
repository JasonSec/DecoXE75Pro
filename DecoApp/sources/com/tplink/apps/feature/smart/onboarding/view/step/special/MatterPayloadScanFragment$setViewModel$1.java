package com.tplink.apps.feature.smart.onboarding.view.step.special;

import android.text.TextUtils;
import com.tplink.apps.feature.smart.onboarding.bean.OcrAnalyzeResultBean;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/tplink/apps/feature/smart/onboarding/bean/OcrAnalyzeResultBean;", "ocrAnalyzeResult", "Lkotlin/d1;", "a", "(Lcom/tplink/apps/feature/smart/onboarding/bean/OcrAnalyzeResultBean;)V"}, k = 3, mv = {1, 7, 1})
final class MatterPayloadScanFragment$setViewModel$1 extends Lambda implements l<OcrAnalyzeResultBean, d1> {
    final /* synthetic */ MatterPayloadScanFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MatterPayloadScanFragment$setViewModel$1(MatterPayloadScanFragment matterPayloadScanFragment) {
        super(1);
        this.this$0 = matterPayloadScanFragment;
    }

    public final void a(@Nullable OcrAnalyzeResultBean ocrAnalyzeResultBean) {
        if (this.this$0.f41597q && ocrAnalyzeResultBean != null) {
            MatterPayloadScanFragment matterPayloadScanFragment = this.this$0;
            if (TextUtils.isEmpty(ocrAnalyzeResultBean.getRawText()) || !matterPayloadScanFragment.V1(ocrAnalyzeResultBean)) {
                matterPayloadScanFragment.s2();
                matterPayloadScanFragment.t2();
                matterPayloadScanFragment.m2();
                return;
            }
            matterPayloadScanFragment.s2();
            matterPayloadScanFragment.t2();
            matterPayloadScanFragment.b2(ocrAnalyzeResultBean);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((OcrAnalyzeResultBean) obj);
        return d1.f92397a;
    }
}

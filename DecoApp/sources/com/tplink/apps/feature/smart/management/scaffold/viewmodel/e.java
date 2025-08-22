package com.tplink.apps.feature.smart.management.scaffold.viewmodel;

import com.tplink.apps.feature.smart.management.client.bean.analysis.SmartAnalysisBean;
import ol.g;

public final /* synthetic */ class e implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartClientListCardViewModel f40680a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SmartAnalysisBean f40681b;

    public /* synthetic */ e(SmartClientListCardViewModel smartClientListCardViewModel, SmartAnalysisBean smartAnalysisBean) {
        this.f40680a = smartClientListCardViewModel;
        this.f40681b = smartAnalysisBean;
    }

    public final void accept(Object obj) {
        this.f40680a.I(this.f40681b, (Long) obj);
    }
}

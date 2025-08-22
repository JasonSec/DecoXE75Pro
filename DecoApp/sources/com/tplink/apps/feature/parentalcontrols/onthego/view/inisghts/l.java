package com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.picker.TPWheelView;
import java.util.List;

public final /* synthetic */ class l implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoInsightsActivity f37819a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPWheelView f37820b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f37821c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f37822d;

    public /* synthetic */ l(OnTheGoInsightsActivity onTheGoInsightsActivity, TPWheelView tPWheelView, List list, TPModalBottomSheet tPModalBottomSheet) {
        this.f37819a = onTheGoInsightsActivity;
        this.f37820b = tPWheelView;
        this.f37821c = list;
        this.f37822d = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f37819a.l4(this.f37820b, this.f37821c, this.f37822d, view);
    }
}

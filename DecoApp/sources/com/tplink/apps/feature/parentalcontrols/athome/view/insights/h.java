package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.picker.TPWheelView;
import java.util.List;

public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeInsightsActivity f36831a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPWheelView f36832b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f36833c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ List f36834d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f36835e;

    public /* synthetic */ h(AtHomeInsightsActivity atHomeInsightsActivity, TPWheelView tPWheelView, boolean z10, List list, TPModalBottomSheet tPModalBottomSheet) {
        this.f36831a = atHomeInsightsActivity;
        this.f36832b = tPWheelView;
        this.f36833c = z10;
        this.f36834d = list;
        this.f36835e = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f36831a.r3(this.f36832b, this.f36833c, this.f36834d, this.f36835e, view);
    }
}

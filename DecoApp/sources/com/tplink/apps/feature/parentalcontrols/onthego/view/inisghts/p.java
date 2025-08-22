package com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts;

import android.content.DialogInterface;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.picker.TPWheelView;
import java.util.List;

public final /* synthetic */ class p implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoInsightsActivity f37826a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPWheelView f37827b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f37828c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f37829d;

    public /* synthetic */ p(OnTheGoInsightsActivity onTheGoInsightsActivity, TPWheelView tPWheelView, List list, TPModalBottomSheet tPModalBottomSheet) {
        this.f37826a = onTheGoInsightsActivity;
        this.f37827b = tPWheelView;
        this.f37828c = list;
        this.f37829d = tPModalBottomSheet;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f37826a.k4(this.f37827b, this.f37828c, this.f37829d, dialogInterface, i10);
    }
}

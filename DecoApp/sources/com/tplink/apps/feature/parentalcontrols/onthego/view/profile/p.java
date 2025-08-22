package com.tplink.apps.feature.parentalcontrols.onthego.view.profile;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.picker.TPWheelView;
import java.util.List;

public final /* synthetic */ class p implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ KidProfileManageSheet f38025a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPWheelView f38026b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f38027c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f38028d;

    public /* synthetic */ p(KidProfileManageSheet kidProfileManageSheet, TPWheelView tPWheelView, List list, TPModalBottomSheet tPModalBottomSheet) {
        this.f38025a = kidProfileManageSheet;
        this.f38026b = tPWheelView;
        this.f38027c = list;
        this.f38028d = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f38025a.j4(this.f38026b, this.f38027c, this.f38028d, view);
    }
}

package com.tplink.apps.feature.parentalcontrols.onthego.view.profile;

import android.content.DialogInterface;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.picker.TPWheelView;
import java.util.List;

public final /* synthetic */ class g implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ KidProfileManageSheet f37994a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPWheelView f37995b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f37996c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f37997d;

    public /* synthetic */ g(KidProfileManageSheet kidProfileManageSheet, TPWheelView tPWheelView, List list, TPModalBottomSheet tPModalBottomSheet) {
        this.f37994a = kidProfileManageSheet;
        this.f37995b = tPWheelView;
        this.f37996c = list;
        this.f37997d = tPModalBottomSheet;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f37994a.i4(this.f37995b, this.f37996c, this.f37997d, dialogInterface, i10);
    }
}

package com.tplink.apps.feature.parentalcontrols.onthego.view;

import android.content.DialogInterface;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.picker.TPWheelView;
import java.util.List;

public final /* synthetic */ class f implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoProfileFragment f37743a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPWheelView f37744b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f37745c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ProfileSummaryBean f37746d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f37747e;

    public /* synthetic */ f(OnTheGoProfileFragment onTheGoProfileFragment, TPWheelView tPWheelView, List list, ProfileSummaryBean profileSummaryBean, TPModalBottomSheet tPModalBottomSheet) {
        this.f37743a = onTheGoProfileFragment;
        this.f37744b = tPWheelView;
        this.f37745c = list;
        this.f37746d = profileSummaryBean;
        this.f37747e = tPModalBottomSheet;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f37743a.l2(this.f37744b, this.f37745c, this.f37746d, this.f37747e, dialogInterface, i10);
    }
}

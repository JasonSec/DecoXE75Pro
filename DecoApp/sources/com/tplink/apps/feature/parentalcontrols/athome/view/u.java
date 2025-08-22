package com.tplink.apps.feature.parentalcontrols.athome.view;

import android.view.View;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.picker.TPWheelView;
import java.util.List;

public final /* synthetic */ class u implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeProfileFragment f37257a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPWheelView f37258b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f37259c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f37260d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ List f37261e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f37262f;

    public /* synthetic */ u(AtHomeProfileFragment atHomeProfileFragment, TPWheelView tPWheelView, a aVar, boolean z10, List list, TPModalBottomSheet tPModalBottomSheet) {
        this.f37257a = atHomeProfileFragment;
        this.f37258b = tPWheelView;
        this.f37259c = aVar;
        this.f37260d = z10;
        this.f37261e = list;
        this.f37262f = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f37257a.P2(this.f37258b, this.f37259c, this.f37260d, this.f37261e, this.f37262f, view);
    }
}

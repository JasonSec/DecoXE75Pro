package com.tplink.apps.feature.parentalcontrols.onthego.viewmodel;

import android.content.Context;
import com.google.android.gms.maps.model.LatLng;
import ol.a;

public final /* synthetic */ class v implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoProfileDetailViewModel f38177a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f38178b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ LatLng f38179c;

    public /* synthetic */ v(OnTheGoProfileDetailViewModel onTheGoProfileDetailViewModel, Context context, LatLng latLng) {
        this.f38177a = onTheGoProfileDetailViewModel;
        this.f38178b = context;
        this.f38179c = latLng;
    }

    public final void run() {
        this.f38177a.r5(this.f38178b, this.f38179c);
    }
}

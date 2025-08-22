package com.tplink.apps.feature.parentalcontrols.athome.viewmodel;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import ol.a;

public final /* synthetic */ class v implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f37454a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Uri f37455b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ File f37456c;

    public /* synthetic */ v(Context context, Uri uri, File file) {
        this.f37454a = context;
        this.f37455b = uri;
        this.f37456c = file;
    }

    public final void run() {
        AtHomeProfileDetailViewModel.B3(this.f37454a, this.f37455b, this.f37456c);
    }
}

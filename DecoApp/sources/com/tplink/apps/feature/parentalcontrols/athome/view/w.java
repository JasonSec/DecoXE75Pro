package com.tplink.apps.feature.parentalcontrols.athome.view;

import android.content.DialogInterface;
import com.tplink.apps.data.parentalcontrols.athome.model.a;

public final /* synthetic */ class w implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeProfileFragment f37267a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f37268b;

    public /* synthetic */ w(AtHomeProfileFragment atHomeProfileFragment, a aVar) {
        this.f37267a = atHomeProfileFragment;
        this.f37268b = aVar;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f37267a.G2(this.f37268b, dialogInterface, i10);
    }
}

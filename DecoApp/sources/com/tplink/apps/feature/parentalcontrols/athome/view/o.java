package com.tplink.apps.feature.parentalcontrols.athome.view;

import android.view.View;
import androidx.appcompat.app.c;
import com.tplink.apps.data.parentalcontrols.athome.model.a;

public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeProfileFragment f36971a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f36972b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f36973c;

    public /* synthetic */ o(AtHomeProfileFragment atHomeProfileFragment, c cVar, a aVar) {
        this.f36971a = atHomeProfileFragment;
        this.f36972b = cVar;
        this.f36973c = aVar;
    }

    public final void onClick(View view) {
        this.f36971a.L2(this.f36972b, this.f36973c, view);
    }
}

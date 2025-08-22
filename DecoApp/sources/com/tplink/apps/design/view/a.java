package com.tplink.apps.design.view;

import android.content.DialogInterface;
import com.tplink.apps.design.view.CommonWebActivity;

public final /* synthetic */ class a implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CommonWebActivity.c f29615a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f29616b;

    public /* synthetic */ a(CommonWebActivity.c cVar, String str) {
        this.f29615a = cVar;
        this.f29616b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f29615a.b(this.f29616b, dialogInterface, i10);
    }
}

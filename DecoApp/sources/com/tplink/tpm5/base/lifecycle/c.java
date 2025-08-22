package com.tplink.tpm5.base.lifecycle;

import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import com.tplink.tpm5.base.lifecycle.e;
import gm.a;

public final /* synthetic */ class c implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f21634a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Fragment f21635b;

    public /* synthetic */ c(a aVar, Fragment fragment) {
        this.f21634a = aVar;
        this.f21635b = fragment;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        e.a.n(this.f21634a, this.f21635b, dialogInterface, i10);
    }
}

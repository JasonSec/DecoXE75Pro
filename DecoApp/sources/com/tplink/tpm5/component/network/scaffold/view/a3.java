package com.tplink.tpm5.component.network.scaffold.view;

import android.content.DialogInterface;
import java.util.List;

public final /* synthetic */ class a3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NetworkScaffoldFragment f74831a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f74832b;

    public /* synthetic */ a3(NetworkScaffoldFragment networkScaffoldFragment, List list) {
        this.f74831a = networkScaffoldFragment;
        this.f74832b = list;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f74831a.p4(this.f74832b, dialogInterface, i10);
    }
}

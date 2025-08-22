package com.tplink.tpm5.component.network.scaffold.view;

import android.content.DialogInterface;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;

public final /* synthetic */ class l1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NetworkScaffoldFragment f74923a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EnumOperationMode f74924b;

    public /* synthetic */ l1(NetworkScaffoldFragment networkScaffoldFragment, EnumOperationMode enumOperationMode) {
        this.f74923a = networkScaffoldFragment;
        this.f74924b = enumOperationMode;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f74923a.c5(this.f74924b, dialogInterface, i10);
    }
}

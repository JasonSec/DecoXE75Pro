package com.tplink.tpm5.component.quicksetup.view.ap.step.telephonysetup;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean;

public final /* synthetic */ class f implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshTelephonySetupFragment f77237a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PhoneNumberBean f77238b;

    public /* synthetic */ f(MeshTelephonySetupFragment meshTelephonySetupFragment, PhoneNumberBean phoneNumberBean) {
        this.f77237a = meshTelephonySetupFragment;
        this.f77238b = phoneNumberBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f77237a.R1(this.f77238b, dialogInterface, i10);
    }
}

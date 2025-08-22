package com.tplink.tpm5.component.more.voip.telephonebook.view;

import android.content.DialogInterface;

public final /* synthetic */ class l implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ContactFragment f68949a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CharSequence[] f68950b;

    public /* synthetic */ l(ContactFragment contactFragment, CharSequence[] charSequenceArr) {
        this.f68949a = contactFragment;
        this.f68950b = charSequenceArr;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f68949a.j4(this.f68950b, dialogInterface, i10);
    }
}

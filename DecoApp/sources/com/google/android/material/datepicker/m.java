package com.google.android.material.datepicker;

import android.view.View;
import com.google.android.material.internal.CheckableImageButton;

public final /* synthetic */ class m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CheckableImageButton f23754a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialDatePicker f23755b;

    public /* synthetic */ m(CheckableImageButton checkableImageButton, MaterialDatePicker materialDatePicker) {
        this.f23754a = checkableImageButton;
        this.f23755b = materialDatePicker;
    }

    public final void onClick(View view) {
        p.n(this.f23754a, this.f23755b, view);
    }
}

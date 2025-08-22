package com.google.android.material.datepicker;

import android.view.View;
import com.google.android.material.internal.CheckableImageButton;

public final /* synthetic */ class v implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CheckableImageButton f23772a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialDatePicker f23773b;

    public /* synthetic */ v(CheckableImageButton checkableImageButton, MaterialDatePicker materialDatePicker) {
        this.f23772a = checkableImageButton;
        this.f23773b = materialDatePicker;
    }

    public final void onClick(View view) {
        w.n(this.f23772a, this.f23773b, view);
    }
}

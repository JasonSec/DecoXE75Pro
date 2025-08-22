package com.tplink.design.picker;

import android.view.View;
import com.google.android.material.timepicker.MaterialTimePicker;

public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MaterialTimePicker f46537a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f46538b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TPListTimePickerView f46539c;

    public /* synthetic */ d(MaterialTimePicker materialTimePicker, String str, TPListTimePickerView tPListTimePickerView) {
        this.f46537a = materialTimePicker;
        this.f46538b = str;
        this.f46539c = tPListTimePickerView;
    }

    public final void onClick(View view) {
        TPListTimePickerView.L(this.f46537a, this.f46538b, this.f46539c, view);
    }
}

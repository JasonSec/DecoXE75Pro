package com.google.android.material.datepicker;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import com.google.android.material.resources.b;
import com.google.android.material.shape.MaterialShapeDrawable;
import v2.a;
import x2.c;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP, RestrictTo.Scope.TESTS})
public class i extends DatePickerDialog {
    @AttrRes

    /* renamed from: c  reason: collision with root package name */
    private static final int f23750c = 16843612;
    @StyleRes

    /* renamed from: d  reason: collision with root package name */
    private static final int f23751d = a.n.MaterialAlertDialog_MaterialComponents_Picker_Date_Spinner;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Drawable f23752a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Rect f23753b;

    public i(@NonNull Context context) {
        this(context, 0);
    }

    public i(@NonNull Context context, int i10) {
        this(context, i10, (DatePickerDialog.OnDateSetListener) null, -1, -1, -1);
    }

    public i(@NonNull Context context, int i10, @Nullable DatePickerDialog.OnDateSetListener onDateSetListener, int i11, int i12, int i13) {
        super(context, i10, onDateSetListener, i11, i12, i13);
        Context context2 = getContext();
        int g10 = b.g(getContext(), a.c.colorSurface, getClass().getCanonicalName());
        int i14 = f23751d;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(context2, (AttributeSet) null, f23750c, i14);
        materialShapeDrawable.o0(ColorStateList.valueOf(g10));
        Rect a10 = c.a(context2, f23750c, i14);
        this.f23753b = a10;
        this.f23752a = c.b(materialShapeDrawable, a10);
    }

    public i(@NonNull Context context, @Nullable DatePickerDialog.OnDateSetListener onDateSetListener, int i10, int i11, int i12) {
        this(context, 0, onDateSetListener, i10, i11, i12);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(this.f23752a);
        getWindow().getDecorView().setOnTouchListener(new x2.a(this, this.f23753b));
    }
}

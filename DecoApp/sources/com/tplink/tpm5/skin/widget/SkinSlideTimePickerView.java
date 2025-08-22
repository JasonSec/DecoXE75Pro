package com.tplink.tpm5.skin.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.athome.widget.SlideTimePickerView;
import com.tplink.tpm5.d;
import skin.support.content.res.e;
import skin.support.widget.h;

public class SkinSlideTimePickerView extends SlideTimePickerView implements h {
    private int P;

    public SkinSlideTimePickerView(Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinSlideTimePickerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinSlideTimePickerView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.P = 0;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, d.t.SlideTimePickerView, i10, 0);
        this.P = obtainStyledAttributes.getResourceId(9, 0);
        obtainStyledAttributes.recycle();
        applySkin();
    }

    public void applySkin() {
        if (this.P != 0) {
            setSelectedAreaColor(e.e(getContext(), this.P));
        }
    }
}

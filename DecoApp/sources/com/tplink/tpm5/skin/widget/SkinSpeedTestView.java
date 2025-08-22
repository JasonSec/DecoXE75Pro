package com.tplink.tpm5.skin.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.component.more.speedtest.view.SpeedTestView;
import skin.support.widget.a;
import skin.support.widget.h;

public class SkinSpeedTestView extends SpeedTestView implements h {
    private final a M5;

    public SkinSpeedTestView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinSpeedTestView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinSpeedTestView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public SkinSpeedTestView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        a aVar = new a(this);
        this.M5 = aVar;
        aVar.e(attributeSet, i10, i11);
    }

    public void applySkin() {
        a aVar = this.M5;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.M5;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        a aVar = this.M5;
        if (aVar != null) {
            aVar.f(i10);
        }
    }

    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        super.setBackgroundTintList(colorStateList);
        a aVar = this.M5;
        if (aVar != null) {
            aVar.h(colorStateList);
        }
    }
}

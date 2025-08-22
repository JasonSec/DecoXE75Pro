package com.tplink.tpm5.skin.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.component.network.device.view.DeviceDetailTopologyView;
import com.tplink.tpm5.d;
import ik.b;
import skin.support.widget.h;

public class SkinDeviceDetailTopologyView extends DeviceDetailTopologyView implements h {
    private final int Kd;
    private final int Ld;
    private final int Md;
    private final int Nd;
    private final int Od;
    private final int Pd;

    public SkinDeviceDetailTopologyView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinDeviceDetailTopologyView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinDeviceDetailTopologyView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.t.TopologyView);
        this.Kd = obtainStyledAttributes.getResourceId(5, 0);
        this.Ld = obtainStyledAttributes.getResourceId(1, 0);
        this.Md = obtainStyledAttributes.getResourceId(6, 0);
        this.Nd = obtainStyledAttributes.getResourceId(4, 0);
        this.Od = obtainStyledAttributes.getResourceId(9, 0);
        this.Pd = obtainStyledAttributes.getResourceId(3, 0);
        obtainStyledAttributes.recycle();
        applySkin();
    }

    public void applySkin() {
        n();
        if (this.Kd != 0) {
            setNetworkOnlineColor(b.c(getContext(), this.Kd));
        }
        if (this.Ld != 0) {
            setDeviceOnlineColor(b.c(getContext(), this.Ld));
        }
        if (this.Md != 0) {
            setNumNoZeroColor(b.c(getContext(), this.Md));
        }
        if (this.Nd != 0) {
            setLineOnlineColorBg(b.c(getContext(), this.Nd));
        }
        if (this.Od != 0) {
            setRippleColor(b.c(getContext(), this.Od));
        }
        if (this.Pd != 0) {
            setOnlineColorAlpha(b.c(getContext(), this.Pd));
        }
    }
}

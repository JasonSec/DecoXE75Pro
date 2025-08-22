package com.tplink.tpm5.skin.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.component.network.device.view.DeviceTopologyView;
import com.tplink.tpm5.d;
import ik.b;
import skin.support.widget.h;

public class SkinDeviceTopologyView extends DeviceTopologyView implements h {
    private final int G5;
    private final int G6;
    private final int M5;
    private final int P7;
    private final int P9;
    private final int S7;

    public SkinDeviceTopologyView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SkinDeviceTopologyView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SkinDeviceTopologyView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.t.TopologyView);
        this.G5 = obtainStyledAttributes.getResourceId(5, 0);
        this.M5 = obtainStyledAttributes.getResourceId(1, 0);
        this.G6 = obtainStyledAttributes.getResourceId(6, 0);
        this.P7 = obtainStyledAttributes.getResourceId(4, 0);
        this.S7 = obtainStyledAttributes.getResourceId(9, 0);
        this.P9 = obtainStyledAttributes.getResourceId(3, 0);
        obtainStyledAttributes.recycle();
        applySkin();
    }

    public void applySkin() {
        b();
        if (this.G5 != 0) {
            setNetworkOnlineColor(b.c(getContext(), this.G5));
        }
        if (this.M5 != 0) {
            setDeviceOnlineColor(b.c(getContext(), this.M5));
        }
        if (this.G6 != 0) {
            setNumNoZeroColor(b.c(getContext(), this.G6));
        }
        if (this.P7 != 0) {
            setLineOnlineColorBg(b.c(getContext(), this.P7));
        }
        if (this.S7 != 0) {
            setRippleColor(b.c(getContext(), this.S7));
        }
        if (this.P9 != 0) {
            setOnlineColorAlpha(b.c(getContext(), this.P9));
        }
    }
}

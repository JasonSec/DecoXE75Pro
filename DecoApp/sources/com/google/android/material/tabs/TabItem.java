package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.e1;
import v2.a;

public class TabItem extends View {

    /* renamed from: a  reason: collision with root package name */
    public final CharSequence f25043a;

    /* renamed from: b  reason: collision with root package name */
    public final Drawable f25044b;

    /* renamed from: c  reason: collision with root package name */
    public final int f25045c;

    public TabItem(Context context) {
        this(context, (AttributeSet) null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e1 F = e1.F(context, attributeSet, a.o.TabItem);
        this.f25043a = F.x(a.o.TabItem_android_text);
        this.f25044b = F.h(a.o.TabItem_android_icon);
        this.f25045c = F.u(a.o.TabItem_android_layout, 0);
        F.I();
    }
}

package com.tplink.lib.networktoolsbox.common.base;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public class t extends RecyclerView.l {

    /* renamed from: a  reason: collision with root package name */
    private int f54017a;

    /* renamed from: b  reason: collision with root package name */
    private int f54018b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f54019c;

    public t(int i10, int i11, boolean z10) {
        this.f54017a = i10;
        this.f54018b = i11;
        this.f54019c = z10;
    }

    public void e(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i10 = this.f54017a;
        int i11 = childAdapterPosition % i10;
        if (this.f54019c) {
            int i12 = this.f54018b;
            rect.left = i12 - ((i11 * i12) / i10);
            rect.right = ((i11 + 1) * i12) / i10;
            if (childAdapterPosition < i10) {
                rect.top = i12;
            }
            rect.bottom = i12;
            return;
        }
        int i13 = this.f54018b;
        rect.left = (i11 * i13) / i10;
        rect.right = i13 - (((i11 + 1) * i13) / i10);
        if (childAdapterPosition >= i10) {
            rect.top = i13;
        }
    }
}

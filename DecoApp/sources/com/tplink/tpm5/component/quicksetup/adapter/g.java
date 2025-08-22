package com.tplink.tpm5.component.quicksetup.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libtputility.platform.a;
import com.tplink.tpm5.R;

public class g extends RecyclerView.l {

    /* renamed from: a  reason: collision with root package name */
    private Paint f76351a = new Paint();

    /* renamed from: b  reason: collision with root package name */
    private Bitmap f76352b;

    /* renamed from: c  reason: collision with root package name */
    private int f76353c;

    /* renamed from: d  reason: collision with root package name */
    private int f76354d;

    /* renamed from: e  reason: collision with root package name */
    private int f76355e;

    public g(Context context) {
        this.f76353c = BitmapFactory.decodeResource(context.getResources(), R.mipmap.device_introduce_default).getHeight();
        Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), R.mipmap.ic_arrow_end_small_bold);
        this.f76352b = decodeResource;
        this.f76354d = decodeResource.getWidth();
        this.f76355e = this.f76352b.getHeight();
    }

    public void i(@NonNull Canvas canvas, RecyclerView recyclerView, @NonNull RecyclerView.x xVar) {
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
            int left = a.o(recyclerView.getContext()) ? childAt.getLeft() : childAt.getRight() - this.f76354d;
            float top = (float) ((childAt.getTop() + (this.f76353c / 2)) - (this.f76355e / 2));
            if (childAdapterPosition != childCount - 1) {
                canvas.drawBitmap(this.f76352b, (float) left, top, this.f76351a);
            }
        }
    }
}

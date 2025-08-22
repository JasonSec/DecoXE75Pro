package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;

class a0 extends LinearLayoutManager {

    /* renamed from: a  reason: collision with root package name */
    private static final float f23722a = 100.0f;

    class a extends r {
        a(Context context) {
            super(context);
        }

        /* access modifiers changed from: protected */
        public float w(DisplayMetrics displayMetrics) {
            return a0.f23722a / ((float) displayMetrics.densityDpi);
        }
    }

    a0(Context context, int i10, boolean z10) {
        super(context, i10, z10);
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.x xVar, int i10) {
        a aVar = new a(recyclerView.getContext());
        aVar.q(i10);
        startSmoothScroll(aVar);
    }
}

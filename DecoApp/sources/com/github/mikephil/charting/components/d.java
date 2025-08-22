package com.github.mikephil.charting.components;

import android.graphics.Canvas;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.utils.g;

public interface d {
    void a(Canvas canvas, float f10, float f11);

    g b(float f10, float f11);

    void c(Entry entry, com.github.mikephil.charting.highlight.d dVar);

    g getOffset();
}

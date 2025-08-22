package com.github.mikephil.charting.listener;

import android.view.MotionEvent;
import com.github.mikephil.charting.listener.ChartTouchListener;

public interface b {
    void a(MotionEvent motionEvent, ChartTouchListener.ChartGesture chartGesture);

    void b(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11);

    void c(MotionEvent motionEvent);

    void d(MotionEvent motionEvent, float f10, float f11);

    void e(MotionEvent motionEvent, ChartTouchListener.ChartGesture chartGesture);

    void f(MotionEvent motionEvent, float f10, float f11);

    void g(MotionEvent motionEvent);

    void h(MotionEvent motionEvent);
}

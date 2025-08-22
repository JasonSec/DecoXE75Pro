package com.google.android.flexbox;

import android.view.View;
import java.util.List;

interface a {

    /* renamed from: h0  reason: collision with root package name */
    public static final int f21549h0 = -1;

    void addView(View view);

    void addView(View view, int i10);

    void b(View view, int i10, int i11, b bVar);

    int c(int i10, int i11, int i12);

    View d(int i10);

    int e(int i10, int i11, int i12);

    int f(View view);

    void g(b bVar);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<b> getFlexLines();

    List<b> getFlexLinesInternal();

    int getFlexWrap();

    int getJustifyContent();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    View h(int i10);

    void i(int i10, View view);

    int j(View view, int i10, int i11);

    boolean k();

    void removeAllViews();

    void removeViewAt(int i10);

    void setAlignContent(int i10);

    void setAlignItems(int i10);

    void setFlexDirection(int i10);

    void setFlexLines(List<b> list);

    void setFlexWrap(int i10);

    void setJustifyContent(int i10);

    void setMaxLine(int i10);
}

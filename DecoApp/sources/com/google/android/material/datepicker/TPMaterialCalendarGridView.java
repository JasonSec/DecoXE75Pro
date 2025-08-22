package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import com.google.android.material.internal.j0;
import java.util.Calendar;
import java.util.Iterator;
import v2.a;

@Deprecated
public class TPMaterialCalendarGridView extends GridView {
    private final Calendar dayCompute;
    private final boolean nestedScrollable;

    class a extends androidx.core.view.a {
        a() {
        }

        public void C(View view, @NonNull f0 f0Var) {
            super.C(view, f0Var);
            f0Var.b1((Object) null);
        }
    }

    public TPMaterialCalendarGridView(Context context) {
        this(context, (AttributeSet) null);
    }

    public TPMaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPMaterialCalendarGridView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.dayCompute = c0.v();
        if (MaterialDatePicker.isFullscreen(getContext())) {
            setNextFocusLeftId(a.h.cancel_button);
            setNextFocusRightId(a.h.confirm_button);
        }
        this.nestedScrollable = MaterialDatePicker.isNestedScrollable(getContext());
        ViewCompat.B1(this, new a());
    }

    private void gainFocus(int i10, Rect rect) {
        int firstPositionInMonth;
        if (i10 == 33) {
            firstPositionInMonth = getAdapter().lastPositionInMonth();
        } else if (i10 == 130) {
            firstPositionInMonth = getAdapter().firstPositionInMonth();
        } else {
            super.onFocusChanged(true, i10, rect);
            return;
        }
        setSelection(firstPositionInMonth);
    }

    private View getChildAtPosition(int i10) {
        return getChildAt(i10 - getFirstVisiblePosition());
    }

    private static int horizontalMidPoint(@NonNull View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    private static boolean skipMonth(@Nullable Long l10, @Nullable Long l11, @Nullable Long l12, @Nullable Long l13) {
        return l10 == null || l11 == null || l12 == null || l13 == null || l12.longValue() > l11.longValue() || l13.longValue() < l10.longValue();
    }

    @NonNull
    public TPMonthAdapter getAdapter() {
        return (TPMonthAdapter) super.getAdapter();
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"RestrictedApi"})
    public final void onDraw(@NonNull Canvas canvas) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        TPMaterialCalendarGridView tPMaterialCalendarGridView = this;
        super.onDraw(canvas);
        TPMonthAdapter adapter = getAdapter();
        DateSelector<?> dateSelector = adapter.dateSelector;
        a aVar = adapter.calendarStyle;
        int max = Math.max(adapter.firstPositionInMonth(), getFirstVisiblePosition());
        int min = Math.min(adapter.lastPositionInMonth(), getLastVisiblePosition());
        Long item = adapter.getItem(max);
        Long item2 = adapter.getItem(min);
        Iterator<n<Long, Long>> it2 = dateSelector.H1().iterator();
        while (it2.hasNext()) {
            n next = it2.next();
            F f10 = next.f9452a;
            if (f10 == null) {
                tPMaterialCalendarGridView = this;
            } else if (next.f9453b != null) {
                long longValue = ((Long) f10).longValue();
                long longValue2 = ((Long) next.f9453b).longValue();
                if (!skipMonth(item, item2, Long.valueOf(longValue), Long.valueOf(longValue2))) {
                    boolean q10 = j0.q(this);
                    if (longValue < item.longValue()) {
                        if (adapter.isFirstInRow(max)) {
                            i17 = 0;
                        } else {
                            View childAtPosition = tPMaterialCalendarGridView.getChildAtPosition(max - 1);
                            i17 = !q10 ? childAtPosition.getRight() : childAtPosition.getLeft();
                        }
                        i10 = i17;
                        i11 = max;
                    } else {
                        tPMaterialCalendarGridView.dayCompute.setTimeInMillis(longValue);
                        i11 = adapter.dayToPosition(tPMaterialCalendarGridView.dayCompute.get(5));
                        i10 = horizontalMidPoint(tPMaterialCalendarGridView.getChildAtPosition(i11));
                    }
                    if (longValue2 > item2.longValue()) {
                        if (adapter.isLastInRow(min)) {
                            i16 = getWidth();
                        } else {
                            View childAtPosition2 = tPMaterialCalendarGridView.getChildAtPosition(min);
                            i16 = !q10 ? childAtPosition2.getRight() : childAtPosition2.getLeft();
                        }
                        i12 = i16;
                        i13 = min;
                    } else {
                        tPMaterialCalendarGridView.dayCompute.setTimeInMillis(longValue2);
                        i13 = adapter.dayToPosition(tPMaterialCalendarGridView.dayCompute.get(5));
                        i12 = horizontalMidPoint(tPMaterialCalendarGridView.getChildAtPosition(i13));
                    }
                    int itemId = (int) adapter.getItemId(i11);
                    int i18 = max;
                    int i19 = min;
                    int itemId2 = (int) adapter.getItemId(i13);
                    while (itemId <= itemId2) {
                        int numColumns = getNumColumns() * itemId;
                        int numColumns2 = (numColumns + getNumColumns()) - 1;
                        View childAtPosition3 = tPMaterialCalendarGridView.getChildAtPosition(numColumns);
                        int top = childAtPosition3.getTop() + aVar.f23714a.getTopInset();
                        TPMonthAdapter tPMonthAdapter = adapter;
                        int bottom = childAtPosition3.getBottom() - aVar.f23714a.getBottomInset();
                        if (!q10) {
                            i15 = numColumns > i11 ? 0 : i10;
                            i14 = i13 > numColumns2 ? getWidth() : i12;
                        } else {
                            int i20 = i13 > numColumns2 ? 0 : i12;
                            i14 = numColumns > i11 ? getWidth() : i10;
                            i15 = i20;
                        }
                        canvas.drawRect((float) i15, (float) top, (float) i14, (float) bottom, aVar.f23721h);
                        itemId++;
                        tPMaterialCalendarGridView = this;
                        it2 = it2;
                        adapter = tPMonthAdapter;
                    }
                    tPMaterialCalendarGridView = this;
                    max = i18;
                    min = i19;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onFocusChanged(boolean z10, int i10, Rect rect) {
        if (z10) {
            gainFocus(i10, rect);
        } else {
            super.onFocusChanged(false, i10, rect);
        }
    }

    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (!super.onKeyDown(i10, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().firstPositionInMonth()) {
            return true;
        }
        if (19 != i10) {
            return false;
        }
        setSelection(getAdapter().firstPositionInMonth());
        return true;
    }

    public void onMeasure(int i10, int i11) {
        if (this.nestedScrollable) {
            super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
            getLayoutParams().height = getMeasuredHeight();
            return;
        }
        super.onMeasure(i10, i11);
    }

    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof j) {
            super.setAdapter(listAdapter);
        } else {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", new Object[]{TPMaterialCalendarGridView.class.getCanonicalName(), j.class.getCanonicalName()}));
        }
    }

    public void setSelection(int i10) {
        if (i10 < getAdapter().firstPositionInMonth()) {
            i10 = getAdapter().firstPositionInMonth();
        }
        super.setSelection(i10);
    }
}

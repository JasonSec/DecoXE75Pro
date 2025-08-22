package com.google.android.material.datepicker;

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

final class MaterialCalendarGridView extends GridView {

    /* renamed from: a  reason: collision with root package name */
    private final Calendar f23648a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f23649b;

    class a extends androidx.core.view.a {
        a() {
        }

        public void C(View view, @NonNull f0 f0Var) {
            super.C(view, f0Var);
            f0Var.b1((Object) null);
        }
    }

    public MaterialCalendarGridView(Context context) {
        this(context, (AttributeSet) null);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f23648a = c0.v();
        if (MaterialDatePicker.isFullscreen(getContext())) {
            setNextFocusLeftId(a.h.cancel_button);
            setNextFocusRightId(a.h.confirm_button);
        }
        this.f23649b = MaterialDatePicker.isNestedScrollable(getContext());
        ViewCompat.B1(this, new a());
    }

    private void a(int i10, Rect rect) {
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

    private View c(int i10) {
        return getChildAt(i10 - getFirstVisiblePosition());
    }

    private static int d(@NonNull View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    private static boolean e(@Nullable Long l10, @Nullable Long l11, @Nullable Long l12, @Nullable Long l13) {
        return l10 == null || l11 == null || l12 == null || l13 == null || l12.longValue() > l11.longValue() || l13.longValue() < l10.longValue();
    }

    @NonNull
    /* renamed from: b */
    public j getAdapter() {
        return (j) super.getAdapter();
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    /* access modifiers changed from: protected */
    public final void onDraw(@NonNull Canvas canvas) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        j b10 = getAdapter();
        DateSelector<?> dateSelector = b10.dateSelector;
        a aVar = b10.calendarStyle;
        int max = Math.max(b10.firstPositionInMonth(), getFirstVisiblePosition());
        int min = Math.min(b10.lastPositionInMonth(), getLastVisiblePosition());
        Long item = b10.getItem(max);
        Long item2 = b10.getItem(min);
        Iterator<n<Long, Long>> it2 = dateSelector.H1().iterator();
        while (it2.hasNext()) {
            n next = it2.next();
            F f10 = next.f9452a;
            if (f10 == null) {
                materialCalendarGridView = this;
            } else if (next.f9453b != null) {
                long longValue = ((Long) f10).longValue();
                long longValue2 = ((Long) next.f9453b).longValue();
                if (!e(item, item2, Long.valueOf(longValue), Long.valueOf(longValue2))) {
                    boolean q10 = j0.q(this);
                    if (longValue < item.longValue()) {
                        if (b10.isFirstInRow(max)) {
                            i17 = 0;
                        } else {
                            View c10 = materialCalendarGridView.c(max - 1);
                            i17 = !q10 ? c10.getRight() : c10.getLeft();
                        }
                        i10 = i17;
                        i11 = max;
                    } else {
                        materialCalendarGridView.f23648a.setTimeInMillis(longValue);
                        i11 = b10.dayToPosition(materialCalendarGridView.f23648a.get(5));
                        i10 = d(materialCalendarGridView.c(i11));
                    }
                    if (longValue2 > item2.longValue()) {
                        if (b10.isLastInRow(min)) {
                            i16 = getWidth();
                        } else {
                            View c11 = materialCalendarGridView.c(min);
                            i16 = !q10 ? c11.getRight() : c11.getLeft();
                        }
                        i12 = i16;
                        i13 = min;
                    } else {
                        materialCalendarGridView.f23648a.setTimeInMillis(longValue2);
                        i13 = b10.dayToPosition(materialCalendarGridView.f23648a.get(5));
                        i12 = d(materialCalendarGridView.c(i13));
                    }
                    int itemId = (int) b10.getItemId(i11);
                    int i18 = max;
                    int i19 = min;
                    int itemId2 = (int) b10.getItemId(i13);
                    while (itemId <= itemId2) {
                        int numColumns = getNumColumns() * itemId;
                        int numColumns2 = (numColumns + getNumColumns()) - 1;
                        View c12 = materialCalendarGridView.c(numColumns);
                        int top = c12.getTop() + aVar.f23714a.getTopInset();
                        j jVar = b10;
                        int bottom = c12.getBottom() - aVar.f23714a.getBottomInset();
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
                        materialCalendarGridView = this;
                        it2 = it2;
                        b10 = jVar;
                    }
                    materialCalendarGridView = this;
                    max = i18;
                    min = i19;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onFocusChanged(boolean z10, int i10, Rect rect) {
        if (z10) {
            a(i10, rect);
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
        if (this.f23649b) {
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
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", new Object[]{MaterialCalendarGridView.class.getCanonicalName(), j.class.getCanonicalName()}));
        }
    }

    public void setSelection(int i10) {
        if (i10 < getAdapter().firstPositionInMonth()) {
            i10 = getAdapter().firstPositionInMonth();
        }
        super.setSelection(i10);
    }
}

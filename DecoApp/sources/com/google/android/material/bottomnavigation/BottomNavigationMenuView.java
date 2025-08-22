package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.f;
import androidx.core.view.ViewCompat;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
import java.util.ArrayList;
import java.util.List;
import v2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class BottomNavigationMenuView extends NavigationBarMenuView {
    private final int H;
    private final int I;
    private final int J;
    private final int K;
    private boolean L;
    private final List<Integer> M = new ArrayList();

    public BottomNavigationMenuView(@NonNull Context context) {
        super(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.H = resources.getDimensionPixelSize(a.f.design_bottom_navigation_item_max_width);
        this.I = resources.getDimensionPixelSize(a.f.design_bottom_navigation_item_min_width);
        this.J = resources.getDimensionPixelSize(a.f.design_bottom_navigation_active_item_max_width);
        this.K = resources.getDimensionPixelSize(a.f.design_bottom_navigation_active_item_min_width);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public NavigationBarItemView g(@NonNull Context context) {
        return new BottomNavigationItemView(context);
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                if (ViewCompat.Z(this) == 1) {
                    int i18 = i14 - i16;
                    childAt.layout(i18 - childAt.getMeasuredWidth(), 0, i18, i15);
                } else {
                    childAt.layout(i16, 0, childAt.getMeasuredWidth() + i16, i15);
                }
                i16 += childAt.getMeasuredWidth();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        f menu = getMenu();
        int size = View.MeasureSpec.getSize(i10);
        int size2 = menu.H().size();
        int childCount = getChildCount();
        this.M.clear();
        int size3 = View.MeasureSpec.getSize(i11);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
        int i14 = 1;
        if (!l(getLabelVisibilityMode(), size2) || !t()) {
            if (size2 != 0) {
                i14 = size2;
            }
            int min = Math.min(size / i14, this.J);
            int i15 = size - (size2 * min);
            for (int i16 = 0; i16 < childCount; i16++) {
                if (getChildAt(i16).getVisibility() == 8) {
                    i12 = 0;
                } else if (i15 > 0) {
                    i12 = min + 1;
                    i15--;
                } else {
                    i12 = min;
                }
                this.M.add(Integer.valueOf(i12));
            }
        } else {
            View childAt = getChildAt(getSelectedItemPosition());
            int i17 = this.K;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.J, Integer.MIN_VALUE), makeMeasureSpec);
                i17 = Math.max(i17, childAt.getMeasuredWidth());
            }
            int i18 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int min2 = Math.min(size - (this.I * i18), Math.min(i17, this.J));
            int i19 = size - min2;
            if (i18 != 0) {
                i14 = i18;
            }
            int min3 = Math.min(i19 / i14, this.H);
            int i20 = i19 - (i18 * min3);
            int i21 = 0;
            while (i21 < childCount) {
                if (getChildAt(i21).getVisibility() != 8) {
                    i13 = i21 == getSelectedItemPosition() ? min2 : min3;
                    if (i20 > 0) {
                        i13++;
                        i20--;
                    }
                } else {
                    i13 = 0;
                }
                this.M.add(Integer.valueOf(i13));
                i21++;
            }
        }
        int i22 = 0;
        for (int i23 = 0; i23 < childCount; i23++) {
            View childAt2 = getChildAt(i23);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.M.get(i23).intValue(), 1073741824), makeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                i22 += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(i22, size3);
    }

    public void setItemHorizontalTranslationEnabled(boolean z10) {
        this.L = z10;
    }

    public boolean t() {
        return this.L;
    }
}

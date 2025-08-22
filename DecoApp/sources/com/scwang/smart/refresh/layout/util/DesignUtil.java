package com.scwang.smart.refresh.layout.util;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b4.a;
import com.google.android.material.appbar.AppBarLayout;
import z3.e;

public class DesignUtil {
    public static void a(View view, e eVar, final a aVar) {
        try {
            if (view instanceof CoordinatorLayout) {
                eVar.k().U(false);
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    if (childAt instanceof AppBarLayout) {
                        ((AppBarLayout) childAt).e(new AppBarLayout.OnOffsetChangedListener() {
                            public void onOffsetChanged(AppBarLayout appBarLayout, int i10) {
                                a aVar = aVar;
                                boolean z10 = true;
                                boolean z11 = i10 >= 0;
                                if (appBarLayout.getTotalScrollRange() + i10 > 0) {
                                    z10 = false;
                                }
                                aVar.a(z11, z10);
                            }
                        });
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}

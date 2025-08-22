package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

class b0 {
    private b0() {
    }

    static int a(RecyclerView.x xVar, y yVar, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z10) {
        if (layoutManager.getChildCount() == 0 || xVar.d() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return Math.abs(layoutManager.getPosition(view) - layoutManager.getPosition(view2)) + 1;
        }
        return Math.min(yVar.o(), yVar.d(view2) - yVar.g(view));
    }

    static int b(RecyclerView.x xVar, y yVar, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z10, boolean z11) {
        if (layoutManager.getChildCount() == 0 || xVar.d() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z11 ? Math.max(0, (xVar.d() - Math.max(layoutManager.getPosition(view), layoutManager.getPosition(view2))) - 1) : Math.max(0, Math.min(layoutManager.getPosition(view), layoutManager.getPosition(view2)));
        if (!z10) {
            return max;
        }
        return Math.round((((float) max) * (((float) Math.abs(yVar.d(view2) - yVar.g(view))) / ((float) (Math.abs(layoutManager.getPosition(view) - layoutManager.getPosition(view2)) + 1)))) + ((float) (yVar.n() - yVar.g(view))));
    }

    static int c(RecyclerView.x xVar, y yVar, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z10) {
        if (layoutManager.getChildCount() == 0 || xVar.d() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return xVar.d();
        }
        return (int) ((((float) (yVar.d(view2) - yVar.g(view))) / ((float) (Math.abs(layoutManager.getPosition(view) - layoutManager.getPosition(view2)) + 1))) * ((float) xVar.d()));
    }
}

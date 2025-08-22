package androidx.lifecycle;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import w0.a;

public class c1 {
    private c1() {
    }

    @Nullable
    public static x a(@NonNull View view) {
        x xVar = (x) view.getTag(a.C0187a.view_tree_lifecycle_owner);
        if (xVar != null) {
            return xVar;
        }
        while (true) {
            ViewParent parent = view.getParent();
            if (xVar != null || !(parent instanceof View)) {
                return xVar;
            }
            view = (View) parent;
            xVar = (x) view.getTag(a.C0187a.view_tree_lifecycle_owner);
        }
        return xVar;
    }

    public static void b(@NonNull View view, @Nullable x xVar) {
        view.setTag(a.C0187a.view_tree_lifecycle_owner, xVar);
    }
}

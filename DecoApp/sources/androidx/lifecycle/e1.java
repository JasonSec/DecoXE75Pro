package androidx.lifecycle;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import y0.f;

public class e1 {
    private e1() {
    }

    @Nullable
    public static a1 a(@NonNull View view) {
        a1 a1Var = (a1) view.getTag(f.a.view_tree_view_model_store_owner);
        if (a1Var != null) {
            return a1Var;
        }
        while (true) {
            ViewParent parent = view.getParent();
            if (a1Var != null || !(parent instanceof View)) {
                return a1Var;
            }
            view = (View) parent;
            a1Var = (a1) view.getTag(f.a.view_tree_view_model_store_owner);
        }
        return a1Var;
    }

    public static void b(@NonNull View view, @Nullable a1 a1Var) {
        view.setTag(f.a.view_tree_view_model_store_owner, a1Var);
    }
}

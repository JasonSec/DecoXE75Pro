package ub;

import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

public class c extends RecyclerView.a0 {
    private final SparseArray<View> I = new SparseArray<>();

    public c(View view) {
        super(view);
    }

    public static c S(View view) {
        return new c(view);
    }

    public <T extends View> T T(int i10) {
        T t10 = (View) this.I.get(i10);
        if (t10 != null) {
            return t10;
        }
        T findViewById = this.f13134a.findViewById(i10);
        this.I.put(i10, findViewById);
        return findViewById;
    }

    public c U(int i10, int i11) {
        ((ImageView) T(i10)).setImageResource(i11);
        return this;
    }

    public c V(int i10, String str) {
        ((TextView) T(i10)).setText(str);
        return this;
    }
}

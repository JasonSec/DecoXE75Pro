package androidx.transition;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

class s0 extends z0 implements u0 {
    s0(Context context, ViewGroup viewGroup, View view) {
        super(context, viewGroup, view);
    }

    static s0 g(ViewGroup viewGroup) {
        return (s0) z0.e(viewGroup);
    }

    public void c(@NonNull View view) {
        this.f14778a.b(view);
    }

    public void d(@NonNull View view) {
        this.f14778a.h(view);
    }
}

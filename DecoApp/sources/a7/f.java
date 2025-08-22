package a7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.design.c;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f22375a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f22376b;

    private f(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField) {
        this.f22375a = constraintLayout;
        this.f22376b = tPTextField;
    }

    @NonNull
    public static f a(@NonNull View view) {
        int i10 = c.g.single_text_field;
        TPTextField tPTextField = (TPTextField) d.a(view, i10);
        if (tPTextField != null) {
            return new f((ConstraintLayout) view, tPTextField);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.h.mp_sheet_single_text_field, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f22375a;
    }
}

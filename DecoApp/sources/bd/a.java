package bd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import t1.c;
import yc.b;

public final class a implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53577a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f53578b;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView) {
        this.f53577a = constraintLayout;
        this.f53578b = textView;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i10 = b.h.rate_text;
        TextView textView = (TextView) view.findViewById(i10);
        if (textView != null) {
            return new a((ConstraintLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(b.k.iac_item_function_rate, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53577a;
    }
}

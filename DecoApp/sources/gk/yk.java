package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class yk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f86728a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86729b;

    private yk(@NonNull LinearLayout linearLayout, @NonNull TextView textView) {
        this.f86728a = linearLayout;
        this.f86729b = textView;
    }

    @NonNull
    public static yk a(@NonNull View view) {
        TextView textView = (TextView) d.a(view, R.id.description_tv);
        if (textView != null) {
            return new yk((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.description_tv)));
    }

    @NonNull
    public static yk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static yk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_onboarding_ocr_tips, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f86728a;
    }
}

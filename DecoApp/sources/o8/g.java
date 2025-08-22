package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.security.homeshield.c;
import t1.c;
import t1.d;

public final class g implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49336a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f49337b;

    private g(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView) {
        this.f49336a = constraintLayout;
        this.f49337b = textView;
    }

    @NonNull
    public static g a(@NonNull View view) {
        int i10 = c.C0341c.tip_text;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            return new g((ConstraintLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.item_antivirus_allow_list_tip_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49336a;
    }
}

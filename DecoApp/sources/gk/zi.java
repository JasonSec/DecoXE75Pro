package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class zi implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86911a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86912b;

    private zi(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView) {
        this.f86911a = constraintLayout;
        this.f86912b = textView;
    }

    @NonNull
    public static zi a(@NonNull View view) {
        TextView textView = (TextView) d.a(view, R.id.cpu_usage_tv);
        if (textView != null) {
            return new zi((ConstraintLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.cpu_usage_tv)));
    }

    @NonNull
    public static zi c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static zi d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_cpu_usage_mark_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86911a;
    }
}

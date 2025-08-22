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

public final class jh implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82968a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f82969b;

    private jh(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView) {
        this.f82968a = constraintLayout;
        this.f82969b = textView;
    }

    @NonNull
    public static jh a(@NonNull View view) {
        TextView textView = (TextView) d.a(view, R.id.speed_limit_title);
        if (textView != null) {
            return new jh((ConstraintLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.speed_limit_title)));
    }

    @NonNull
    public static jh c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static jh d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_speed_limit_client_title, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82968a;
    }
}

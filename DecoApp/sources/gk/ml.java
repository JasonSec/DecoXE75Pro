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

public final class ml implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83765a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f83766b;

    private ml(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView) {
        this.f83765a = constraintLayout;
        this.f83766b = textView;
    }

    @NonNull
    public static ml a(@NonNull View view) {
        TextView textView = (TextView) d.a(view, R.id.tab_tv);
        if (textView != null) {
            return new ml((ConstraintLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.tab_tv)));
    }

    @NonNull
    public static ml c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ml d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_vpn_protocol_tab, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83765a;
    }
}

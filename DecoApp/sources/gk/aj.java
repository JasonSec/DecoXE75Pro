package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class aj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80553a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f80554b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSearchBar f80555c;

    private aj(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPSearchBar tPSearchBar) {
        this.f80553a = constraintLayout;
        this.f80554b = textView;
        this.f80555c = tPSearchBar;
    }

    @NonNull
    public static aj a(@NonNull View view) {
        int i10 = R.id.collapsed_header_title;
        TextView textView = (TextView) d.a(view, R.id.collapsed_header_title);
        if (textView != null) {
            i10 = R.id.search_bar;
            TPSearchBar tPSearchBar = (TPSearchBar) d.a(view, R.id.search_bar);
            if (tPSearchBar != null) {
                return new aj((ConstraintLayout) view, textView, tPSearchBar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static aj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static aj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_dashboard_drop_down_collapsed, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80553a;
    }
}

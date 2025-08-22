package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class bj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FrameLayout f80787a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f80788b;

    private bj(@NonNull FrameLayout frameLayout, @NonNull RecyclerView recyclerView) {
        this.f80787a = frameLayout;
        this.f80788b = recyclerView;
    }

    @NonNull
    public static bj a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.expanded_list);
        if (recyclerView != null) {
            return new bj((FrameLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.expanded_list)));
    }

    @NonNull
    public static bj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_dashboard_drop_down_expanded, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public FrameLayout getRoot() {
        return this.f80787a;
    }
}

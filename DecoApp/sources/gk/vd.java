package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class vd implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f85955a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f85956b;

    private vd(@NonNull NestedScrollView nestedScrollView, @NonNull RecyclerView recyclerView) {
        this.f85955a = nestedScrollView;
        this.f85956b = recyclerView;
    }

    @NonNull
    public static vd a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.list);
        if (recyclerView != null) {
            return new vd((NestedScrollView) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.list)));
    }

    @NonNull
    public static vd c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static vd d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_speed_test_server_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f85955a;
    }
}

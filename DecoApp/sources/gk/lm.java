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

public final class lm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f83542a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f83543b;

    private lm(@NonNull NestedScrollView nestedScrollView, @NonNull RecyclerView recyclerView) {
        this.f83542a = nestedScrollView;
        this.f83543b = recyclerView;
    }

    @NonNull
    public static lm a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.auto_block_rv);
        if (recyclerView != null) {
            return new lm((NestedScrollView) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.auto_block_rv)));
    }

    @NonNull
    public static lm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static lm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_block_when_connected, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f83542a;
    }
}

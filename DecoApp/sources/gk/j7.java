package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class j7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82873a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f82874b;

    private j7(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView) {
        this.f82873a = constraintLayout;
        this.f82874b = recyclerView;
    }

    @NonNull
    public static j7 a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.internet_info_list_rv);
        if (recyclerView != null) {
            return new j7((ConstraintLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.internet_info_list_rv)));
    }

    @NonNull
    public static j7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_wan_common_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82873a;
    }
}

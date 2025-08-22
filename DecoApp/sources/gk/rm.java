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

public final class rm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85048a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f85049b;

    private rm(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView) {
        this.f85048a = constraintLayout;
        this.f85049b = recyclerView;
    }

    @NonNull
    public static rm a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.other_list_rv);
        if (recyclerView != null) {
            return new rm((ConstraintLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.other_list_rv)));
    }

    @NonNull
    public static rm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static rm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_camera_client_add, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85048a;
    }
}

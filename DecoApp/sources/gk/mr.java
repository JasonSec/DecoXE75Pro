package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class mr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f83798a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f83799b;

    private mr(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView) {
        this.f83798a = tPConstraintCardView;
        this.f83799b = recyclerView;
    }

    @NonNull
    public static mr a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.protocol_list);
        if (recyclerView != null) {
            return new mr((TPConstraintCardView) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.protocol_list)));
    }

    @NonNull
    public static mr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static mr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_port_forwarding_protocol, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f83798a;
    }
}

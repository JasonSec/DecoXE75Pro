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

public final class wh implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86179a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f86180b;

    private wh(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView) {
        this.f86179a = constraintLayout;
        this.f86180b = recyclerView;
    }

    @NonNull
    public static wh a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.same_usb_rv);
        if (recyclerView != null) {
            return new wh((ConstraintLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.same_usb_rv)));
    }

    @NonNull
    public static wh c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wh d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_time_machine_disk, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86179a;
    }
}

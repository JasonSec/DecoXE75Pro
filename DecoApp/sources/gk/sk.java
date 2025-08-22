package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class sk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f85306a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f85307b;

    private sk(@NonNull RelativeLayout relativeLayout, @NonNull RecyclerView recyclerView) {
        this.f85306a = relativeLayout;
        this.f85307b = recyclerView;
    }

    @NonNull
    public static sk a(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.automation_infinite_list);
        if (recyclerView != null) {
            return new sk((RelativeLayout) view, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.automation_infinite_list)));
    }

    @NonNull
    public static sk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static sk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_message_auto_infinite_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public RelativeLayout getRoot() {
        return this.f85306a;
    }
}

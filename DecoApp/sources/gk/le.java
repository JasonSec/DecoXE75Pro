package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;

public final class le implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPBlankView f83492a;

    private le(@NonNull TPBlankView tPBlankView) {
        this.f83492a = tPBlankView;
    }

    @NonNull
    public static le a(@NonNull View view) {
        if (view != null) {
            return new le((TPBlankView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static le c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static le d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_add_client_list_empty, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPBlankView getRoot() {
        return this.f83492a;
    }
}

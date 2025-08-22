package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.button.TPCountdownButton;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class mi implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPTwoLineItemView f83743a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPCountdownButton f83744b;

    private mi(@NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPCountdownButton tPCountdownButton) {
        this.f83743a = tPTwoLineItemView;
        this.f83744b = tPCountdownButton;
    }

    @NonNull
    public static mi a(@NonNull View view) {
        TPCountdownButton tPCountdownButton = (TPCountdownButton) d.a(view, R.id.wps_progress);
        if (tPCountdownButton != null) {
            return new mi((TPTwoLineItemView) view, tPCountdownButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.wps_progress)));
    }

    @NonNull
    public static mi c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static mi d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_wps_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPTwoLineItemView getRoot() {
        return this.f83743a;
    }
}

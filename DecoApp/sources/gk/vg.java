package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class vg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f85966a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f85967b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85968c;

    private vg(@NonNull LinearLayout linearLayout, @NonNull MaterialDivider materialDivider, @NonNull TextView textView) {
        this.f85966a = linearLayout;
        this.f85967b = materialDivider;
        this.f85968c = textView;
    }

    @NonNull
    public static vg a(@NonNull View view) {
        int i10 = R.id.radio_frequency_divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, R.id.radio_frequency_divider);
        if (materialDivider != null) {
            i10 = R.id.radio_frequency_tv;
            TextView textView = (TextView) d.a(view, R.id.radio_frequency_tv);
            if (textView != null) {
                return new vg((LinearLayout) view, materialDivider, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static vg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static vg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_radio_frequency, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f85966a;
    }
}

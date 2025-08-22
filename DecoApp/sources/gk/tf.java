package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class tf implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f85495a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f85496b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialDivider f85497c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85498d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85499e;

    private tf(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull MaterialDivider materialDivider, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f85495a = tPConstraintCardView;
        this.f85496b = textView;
        this.f85497c = materialDivider;
        this.f85498d = textView2;
        this.f85499e = textView3;
    }

    @NonNull
    public static tf a(@NonNull View view) {
        int i10 = R.id.down_value;
        TextView textView = (TextView) d.a(view, R.id.down_value);
        if (textView != null) {
            i10 = R.id.item_divider;
            MaterialDivider materialDivider = (MaterialDivider) d.a(view, R.id.item_divider);
            if (materialDivider != null) {
                i10 = R.id.title_tv;
                TextView textView2 = (TextView) d.a(view, R.id.title_tv);
                if (textView2 != null) {
                    i10 = R.id.up_value;
                    TextView textView3 = (TextView) d.a(view, R.id.up_value);
                    if (textView3 != null) {
                        return new tf((TPConstraintCardView) view, textView, materialDivider, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static tf c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static tf d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_layout_dsl_status_stream, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f85495a;
    }
}

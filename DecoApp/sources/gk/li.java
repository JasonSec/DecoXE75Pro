package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class li implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f83513a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f83514b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f83515c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83516d;

    private li(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.f83513a = tPConstraintCardView;
        this.f83514b = tPSingleLineItemView;
        this.f83515c = imageView;
        this.f83516d = textView;
    }

    @NonNull
    public static li a(@NonNull View view) {
        int i10 = R.id.item_working_mode;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.item_working_mode);
        if (tPSingleLineItemView != null) {
            i10 = R.id.item_working_mode_illustration;
            ImageView imageView = (ImageView) d.a(view, R.id.item_working_mode_illustration);
            if (imageView != null) {
                i10 = R.id.item_working_mode_tip;
                TextView textView = (TextView) d.a(view, R.id.item_working_mode_tip);
                if (textView != null) {
                    return new li((TPConstraintCardView) view, tPSingleLineItemView, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static li c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static li d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_working_mode, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f83513a;
    }
}

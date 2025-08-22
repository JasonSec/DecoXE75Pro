package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class bk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f80789a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f80790b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f80791c;

    private bk(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TPSingleLineItemView tPSingleLineItemView) {
        this.f80789a = tPConstraintCardView;
        this.f80790b = imageView;
        this.f80791c = tPSingleLineItemView;
    }

    @NonNull
    public static bk a(@NonNull View view) {
        int i10 = R.id.guide_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.guide_iv);
        if (imageView != null) {
            i10 = R.id.guide_tv;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.guide_tv);
            if (tPSingleLineItemView != null) {
                return new bk((TPConstraintCardView) view, imageView, tPSingleLineItemView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static bk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_item_poe_mounting_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f80789a;
    }
}

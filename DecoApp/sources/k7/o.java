package k7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;
import t1.d;

public final class o implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33755a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f33756b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f33757c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f33758d;

    private o(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TPSingleLineItemView tPSingleLineItemView) {
        this.f33755a = constraintLayout;
        this.f33756b = tPConstraintCardView;
        this.f33757c = imageView;
        this.f33758d = tPSingleLineItemView;
    }

    @NonNull
    public static o a(@NonNull View view) {
        int i10 = c.C0293c.device_type_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.C0293c.device_type_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.C0293c.device_type_sl;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
                if (tPSingleLineItemView != null) {
                    return new o((ConstraintLayout) view, tPConstraintCardView, imageView, tPSingleLineItemView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_ad_item_device_type, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33755a;
    }
}

package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class wf implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f86174a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f86175b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPLoadingIndicator f86176c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f86177d;

    private wf(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f86174a = tPConstraintCardView;
        this.f86175b = imageView;
        this.f86176c = tPLoadingIndicator;
        this.f86177d = tPTwoLineItemView;
    }

    @NonNull
    public static wf a(@NonNull View view) {
        int i10 = R.id.modify_icon;
        ImageView imageView = (ImageView) d.a(view, R.id.modify_icon);
        if (imageView != null) {
            i10 = R.id.modify_loading;
            TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, R.id.modify_loading);
            if (tPLoadingIndicator != null) {
                i10 = R.id.phone_info_view;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.phone_info_view);
                if (tPTwoLineItemView != null) {
                    return new wf((TPConstraintCardView) view, imageView, tPLoadingIndicator, tPTwoLineItemView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static wf c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wf d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_local_only_phone, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f86174a;
    }
}

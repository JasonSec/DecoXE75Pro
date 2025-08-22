package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class jg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f82960a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f82961b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82962c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f82963d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f82964e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final MaterialDivider f82965f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f82966g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f82967h;

    private jg(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ImageView imageView2, @NonNull MaterialDivider materialDivider, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f82960a = tPConstraintCardView;
        this.f82961b = imageView;
        this.f82962c = textView;
        this.f82963d = tPConstraintCardView2;
        this.f82964e = imageView2;
        this.f82965f = materialDivider;
        this.f82966g = textView2;
        this.f82967h = textView3;
    }

    @NonNull
    public static jg a(@NonNull View view) {
        int i10 = R.id.deco_logo;
        ImageView imageView = (ImageView) d.a(view, R.id.deco_logo);
        if (imageView != null) {
            i10 = R.id.network_ssid;
            TextView textView = (TextView) d.a(view, R.id.network_ssid);
            if (textView != null) {
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
                i10 = R.id.qrc_iv;
                ImageView imageView2 = (ImageView) d.a(view, R.id.qrc_iv);
                if (imageView2 != null) {
                    i10 = R.id.share_divider;
                    MaterialDivider materialDivider = (MaterialDivider) d.a(view, R.id.share_divider);
                    if (materialDivider != null) {
                        i10 = R.id.share_qrc_code_tip;
                        TextView textView2 = (TextView) d.a(view, R.id.share_qrc_code_tip);
                        if (textView2 != null) {
                            i10 = R.id.str_welcome_tv;
                            TextView textView3 = (TextView) d.a(view, R.id.str_welcome_tv);
                            if (textView3 != null) {
                                return new jg(tPConstraintCardView, imageView, textView, tPConstraintCardView, imageView2, materialDivider, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static jg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static jg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_network_share, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f82960a;
    }
}

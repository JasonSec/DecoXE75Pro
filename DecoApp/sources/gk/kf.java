package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class kf implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83212a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextView f83213b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f83214c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPLoadingIndicator f83215d;

    private kf(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextView tPTextView, @NonNull ImageView imageView, @NonNull TPLoadingIndicator tPLoadingIndicator) {
        this.f83212a = constraintLayout;
        this.f83213b = tPTextView;
        this.f83214c = imageView;
        this.f83215d = tPLoadingIndicator;
    }

    @NonNull
    public static kf a(@NonNull View view) {
        int i10 = R.id.client_sv;
        TPTextView tPTextView = (TPTextView) d.a(view, R.id.client_sv);
        if (tPTextView != null) {
            i10 = R.id.link_info_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.link_info_iv);
            if (imageView != null) {
                i10 = R.id.loading_iv;
                TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, R.id.loading_iv);
                if (tPLoadingIndicator != null) {
                    return new kf((ConstraintLayout) view, tPTextView, imageView, tPLoadingIndicator);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static kf c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static kf d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_device_section, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83212a;
    }
}

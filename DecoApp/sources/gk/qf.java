package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.radio.TPRadioButton;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class qf implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84736a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f84737b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f84738c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPRadioButton f84739d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f84740e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84741f;

    private qf(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull ImageView imageView, @NonNull TPRadioButton tPRadioButton, @NonNull ImageView imageView2, @NonNull TextView textView) {
        this.f84736a = constraintLayout;
        this.f84737b = materialDivider;
        this.f84738c = imageView;
        this.f84739d = tPRadioButton;
        this.f84740e = imageView2;
        this.f84741f = textView;
    }

    @NonNull
    public static qf a(@NonNull View view) {
        int i10 = R.id.divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, R.id.divider);
        if (materialDivider != null) {
            i10 = R.id.encrypted_view;
            ImageView imageView = (ImageView) d.a(view, R.id.encrypted_view);
            if (imageView != null) {
                i10 = R.id.radio_view;
                TPRadioButton tPRadioButton = (TPRadioButton) d.a(view, R.id.radio_view);
                if (tPRadioButton != null) {
                    i10 = R.id.signal_view;
                    ImageView imageView2 = (ImageView) d.a(view, R.id.signal_view);
                    if (imageView2 != null) {
                        i10 = R.id.title;
                        TextView textView = (TextView) d.a(view, R.id.title);
                        if (textView != null) {
                            return new qf((ConstraintLayout) view, materialDivider, imageView, tPRadioButton, imageView2, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static qf c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qf d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_hotspot_scan_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84736a;
    }
}

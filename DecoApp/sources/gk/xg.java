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
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class xg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86432a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f86433b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialDivider f86434c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f86435d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86436e;

    private xg(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull MaterialDivider materialDivider, @NonNull TPTextView tPTextView, @NonNull TextView textView) {
        this.f86432a = constraintLayout;
        this.f86433b = imageView;
        this.f86434c = materialDivider;
        this.f86435d = tPTextView;
        this.f86436e = textView;
    }

    @NonNull
    public static xg a(@NonNull View view) {
        int i10 = R.id.btn_more;
        ImageView imageView = (ImageView) d.a(view, R.id.btn_more);
        if (imageView != null) {
            i10 = R.id.divider;
            MaterialDivider materialDivider = (MaterialDivider) d.a(view, R.id.divider);
            if (materialDivider != null) {
                i10 = R.id.item_num;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.item_num);
                if (tPTextView != null) {
                    i10 = R.id.web_tv;
                    TextView textView = (TextView) d.a(view, R.id.web_tv);
                    if (textView != null) {
                        return new xg((ConstraintLayout) view, imageView, materialDivider, tPTextView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static xg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_report_tm_parental_control_web, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86432a;
    }
}

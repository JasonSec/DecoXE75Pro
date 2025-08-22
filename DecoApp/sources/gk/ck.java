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

public final class ck implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81072a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f81073b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialDivider f81074c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f81075d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81076e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81077f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f81078g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f81079h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f81080i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f81081j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f81082k;

    private ck(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull MaterialDivider materialDivider2, @NonNull TPTextView tPTextView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull ImageView imageView) {
        this.f81072a = constraintLayout;
        this.f81073b = materialDivider;
        this.f81074c = materialDivider2;
        this.f81075d = tPTextView;
        this.f81076e = textView;
        this.f81077f = textView2;
        this.f81078g = textView3;
        this.f81079h = textView4;
        this.f81080i = textView5;
        this.f81081j = textView6;
        this.f81082k = imageView;
    }

    @NonNull
    public static ck a(@NonNull View view) {
        int i10 = R.id.divider_left;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, R.id.divider_left);
        if (materialDivider != null) {
            i10 = R.id.divider_right;
            MaterialDivider materialDivider2 = (MaterialDivider) d.a(view, R.id.divider_right);
            if (materialDivider2 != null) {
                i10 = R.id.index_tv;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.index_tv);
                if (tPTextView != null) {
                    i10 = R.id.tip1_tv;
                    TextView textView = (TextView) d.a(view, R.id.tip1_tv);
                    if (textView != null) {
                        i10 = R.id.tip2_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.tip2_tv);
                        if (textView2 != null) {
                            i10 = R.id.tip3_tv;
                            TextView textView3 = (TextView) d.a(view, R.id.tip3_tv);
                            if (textView3 != null) {
                                i10 = R.id.tip4_tv;
                                TextView textView4 = (TextView) d.a(view, R.id.tip4_tv);
                                if (textView4 != null) {
                                    i10 = R.id.tip5_tv;
                                    TextView textView5 = (TextView) d.a(view, R.id.tip5_tv);
                                    if (textView5 != null) {
                                        i10 = R.id.tip6_tv;
                                        TextView textView6 = (TextView) d.a(view, R.id.tip6_tv);
                                        if (textView6 != null) {
                                            i10 = R.id.tip_iv;
                                            ImageView imageView = (ImageView) d.a(view, R.id.tip_iv);
                                            if (imageView != null) {
                                                return new ck((ConstraintLayout) view, materialDivider, materialDivider2, tPTextView, textView, textView2, textView3, textView4, textView5, textView6, imageView);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ck c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ck d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_item_poe_mounting_guide_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81072a;
    }
}

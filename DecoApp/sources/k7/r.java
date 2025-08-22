package k7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class r implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33766a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f33767b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialDivider f33768c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f33769d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f33770e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f33771f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f33772g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f33773h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f33774i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f33775j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ImageView f33776k;

    private r(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull MaterialDivider materialDivider2, @NonNull TPTextView tPTextView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull ImageView imageView) {
        this.f33766a = constraintLayout;
        this.f33767b = materialDivider;
        this.f33768c = materialDivider2;
        this.f33769d = tPTextView;
        this.f33770e = textView;
        this.f33771f = textView2;
        this.f33772g = textView3;
        this.f33773h = textView4;
        this.f33774i = textView5;
        this.f33775j = textView6;
        this.f33776k = imageView;
    }

    @NonNull
    public static r a(@NonNull View view) {
        int i10 = c.C0293c.divider_left;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
        if (materialDivider != null) {
            i10 = c.C0293c.divider_right;
            MaterialDivider materialDivider2 = (MaterialDivider) d.a(view, i10);
            if (materialDivider2 != null) {
                i10 = c.C0293c.index_tv;
                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                if (tPTextView != null) {
                    i10 = c.C0293c.tip1_tv;
                    TextView textView = (TextView) d.a(view, i10);
                    if (textView != null) {
                        i10 = c.C0293c.tip2_tv;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            i10 = c.C0293c.tip3_tv;
                            TextView textView3 = (TextView) d.a(view, i10);
                            if (textView3 != null) {
                                i10 = c.C0293c.tip4_tv;
                                TextView textView4 = (TextView) d.a(view, i10);
                                if (textView4 != null) {
                                    i10 = c.C0293c.tip5_tv;
                                    TextView textView5 = (TextView) d.a(view, i10);
                                    if (textView5 != null) {
                                        i10 = c.C0293c.tip6_tv;
                                        TextView textView6 = (TextView) d.a(view, i10);
                                        if (textView6 != null) {
                                            i10 = c.C0293c.tip_iv;
                                            ImageView imageView = (ImageView) d.a(view, i10);
                                            if (imageView != null) {
                                                return new r((ConstraintLayout) view, materialDivider, materialDivider2, tPTextView, textView, textView2, textView3, textView4, textView5, textView6, imageView);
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
    public static r c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_ad_layout_item_poe_mounting_guide_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33766a;
    }
}

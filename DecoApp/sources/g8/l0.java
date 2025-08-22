package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class l0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47389a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f47390b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialDivider f47391c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f47392d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f47393e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f47394f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f47395g;

    private l0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull MaterialDivider materialDivider, @NonNull ImageView imageView, @NonNull TPTextView tPTextView, @NonNull TPTextView tPTextView2, @NonNull TPTextView tPTextView3) {
        this.f47389a = constraintLayout;
        this.f47390b = textView;
        this.f47391c = materialDivider;
        this.f47392d = imageView;
        this.f47393e = tPTextView;
        this.f47394f = tPTextView2;
        this.f47395g = tPTextView3;
    }

    @NonNull
    public static l0 a(@NonNull View view) {
        int i10 = c.d.item_conten_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.d.item_divider;
            MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
            if (materialDivider != null) {
                i10 = c.d.item_end_iv;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.d.item_other_tv;
                    TPTextView tPTextView = (TPTextView) d.a(view, i10);
                    if (tPTextView != null) {
                        i10 = c.d.item_tag_tv;
                        TPTextView tPTextView2 = (TPTextView) d.a(view, i10);
                        if (tPTextView2 != null) {
                            i10 = c.d.item_title_tv;
                            TPTextView tPTextView3 = (TPTextView) d.a(view, i10);
                            if (tPTextView3 != null) {
                                return new l0((ConstraintLayout) view, textView, materialDivider, imageView, tPTextView, tPTextView2, tPTextView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.item_parent_control_websites, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47389a;
    }
}

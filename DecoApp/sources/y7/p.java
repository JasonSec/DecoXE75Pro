package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class p implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f35448a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f35449b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f35450c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f35451d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f35452e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPCheckbox f35453f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f35454g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f35455h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f35456i;

    private p(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TPTextView tPTextView, @NonNull TPCheckbox tPCheckbox, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f35448a = constraintLayout;
        this.f35449b = materialDivider;
        this.f35450c = imageView;
        this.f35451d = imageView2;
        this.f35452e = tPTextView;
        this.f35453f = tPCheckbox;
        this.f35454g = textView;
        this.f35455h = textView2;
        this.f35456i = textView3;
    }

    @NonNull
    public static p a(@NonNull View view) {
        int i10 = c.b.divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
        if (materialDivider != null) {
            i10 = c.b.img_online;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.b.img_type;
                ImageView imageView2 = (ImageView) d.a(view, i10);
                if (imageView2 != null) {
                    i10 = c.b.me_tag;
                    TPTextView tPTextView = (TPTextView) d.a(view, i10);
                    if (tPTextView != null) {
                        i10 = c.b.rb_checked;
                        TPCheckbox tPCheckbox = (TPCheckbox) d.a(view, i10);
                        if (tPCheckbox != null) {
                            i10 = c.b.tv_ip;
                            TextView textView = (TextView) d.a(view, i10);
                            if (textView != null) {
                                i10 = c.b.tv_mac;
                                TextView textView2 = (TextView) d.a(view, i10);
                                if (textView2 != null) {
                                    i10 = c.b.tv_name;
                                    TextView textView3 = (TextView) d.a(view, i10);
                                    if (textView3 != null) {
                                        return new p((ConstraintLayout) view, materialDivider, imageView, imageView2, tPTextView, tPCheckbox, textView, textView2, textView3);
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
    public static p c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_item_address_reservation_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f35448a;
    }
}

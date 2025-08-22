package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class i1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47328a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f47329b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f47330c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f47331d;

    private i1(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TPTextView tPTextView) {
        this.f47328a = linearLayout;
        this.f47329b = textView;
        this.f47330c = imageView;
        this.f47331d = tPTextView;
    }

    @NonNull
    public static i1 a(@NonNull View view) {
        int i10 = c.d.feature_upgrade_detail_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.d.feature_upgrade_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.d.feature_upgrade_tv;
                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                if (tPTextView != null) {
                    return new i1((LinearLayout) view, textView, imageView, tPTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.mp_hs_item_parent_control_feature_upgrade, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47328a;
    }
}

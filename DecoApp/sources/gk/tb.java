package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class tb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85478a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f85479b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f85480c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85481d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f85482e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f85483f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f85484g;

    private tb(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull TextView textView2, @NonNull g gVar) {
        this.f85478a = constraintLayout;
        this.f85479b = button;
        this.f85480c = imageView;
        this.f85481d = textView;
        this.f85482e = tPTextView;
        this.f85483f = textView2;
        this.f85484g = gVar;
    }

    @NonNull
    public static tb a(@NonNull View view) {
        int i10 = R.id.next_btn;
        Button button = (Button) d.a(view, R.id.next_btn);
        if (button != null) {
            i10 = R.id.poe_power_guide_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.poe_power_guide_iv);
            if (imageView != null) {
                i10 = R.id.poe_power_guide_tip;
                TextView textView = (TextView) d.a(view, R.id.poe_power_guide_tip);
                if (textView != null) {
                    i10 = R.id.poe_power_guide_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.poe_power_guide_title);
                    if (tPTextView != null) {
                        i10 = R.id.poe_power_guide_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.poe_power_guide_tv);
                        if (textView2 != null) {
                            i10 = R.id.toolbar;
                            View a10 = d.a(view, R.id.toolbar);
                            if (a10 != null) {
                                return new tb((ConstraintLayout) view, button, imageView, textView, tPTextView, textView2, g.a(a10));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static tb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static tb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_poe_power_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85478a;
    }
}

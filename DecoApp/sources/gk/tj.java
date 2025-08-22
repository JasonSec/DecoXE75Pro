package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class tj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85509a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f85510b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Barrier f85511c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85512d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85513e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f85514f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f85515g;

    private tj(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull Barrier barrier, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull TextView textView3) {
        this.f85509a = constraintLayout;
        this.f85510b = materialDivider;
        this.f85511c = barrier;
        this.f85512d = textView;
        this.f85513e = textView2;
        this.f85514f = imageView;
        this.f85515g = textView3;
    }

    @NonNull
    public static tj a(@NonNull View view) {
        int i10 = R.id.divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, R.id.divider);
        if (materialDivider != null) {
            i10 = R.id.fixed_wan_port_barrier;
            Barrier barrier = (Barrier) d.a(view, R.id.fixed_wan_port_barrier);
            if (barrier != null) {
                i10 = R.id.iptv_tv;
                TextView textView = (TextView) d.a(view, R.id.iptv_tv);
                if (textView != null) {
                    i10 = R.id.port_tv;
                    TextView textView2 = (TextView) d.a(view, R.id.port_tv);
                    if (textView2 != null) {
                        i10 = R.id.select_iv;
                        ImageView imageView = (ImageView) d.a(view, R.id.select_iv);
                        if (imageView != null) {
                            i10 = R.id.speed_tv;
                            TextView textView3 = (TextView) d.a(view, R.id.speed_tv);
                            if (textView3 != null) {
                                return new tj((ConstraintLayout) view, materialDivider, barrier, textView, textView2, imageView, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static tj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static tj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_fixed_wan_port_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85509a;
    }
}

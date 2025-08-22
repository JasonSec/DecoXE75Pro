package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class t6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85437a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85438b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85439c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f85440d;

    private t6(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPTextField tPTextField) {
        this.f85437a = constraintLayout;
        this.f85438b = tPConstraintCardView;
        this.f85439c = textView;
        this.f85440d = tPTextField;
    }

    @NonNull
    public static t6 a(@NonNull View view) {
        int i10 = R.id.content_card_btm;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.content_card_btm);
        if (tPConstraintCardView != null) {
            i10 = R.id.port_description_tv;
            TextView textView = (TextView) d.a(view, R.id.port_description_tv);
            if (textView != null) {
                i10 = R.id.port_mtv;
                TPTextField tPTextField = (TPTextField) d.a(view, R.id.port_mtv);
                if (tPTextField != null) {
                    return new t6((ConstraintLayout) view, tPConstraintCardView, textView, tPTextField);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_usb_setting_detail_more, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85437a;
    }
}

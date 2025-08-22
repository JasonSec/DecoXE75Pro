package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class m8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f83666a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f83667b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83668c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f83669d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83670e;

    private m8(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2) {
        this.f83666a = tPConstraintCardView;
        this.f83667b = tPConstraintCardView2;
        this.f83668c = textView;
        this.f83669d = imageView;
        this.f83670e = textView2;
    }

    @NonNull
    public static m8 a(@NonNull View view) {
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
        int i10 = R.id.help_tv;
        TextView textView = (TextView) d.a(view, R.id.help_tv);
        if (textView != null) {
            i10 = R.id.status_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.status_iv);
            if (imageView != null) {
                i10 = R.id.status_tv;
                TextView textView2 = (TextView) d.a(view, R.id.status_tv);
                if (textView2 != null) {
                    return new m8(tPConstraintCardView, tPConstraintCardView, textView, imageView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_bandwidth_switch_failed_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f83666a;
    }
}

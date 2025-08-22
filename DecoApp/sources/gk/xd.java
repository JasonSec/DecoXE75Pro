package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class xd implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86418a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86419b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f86420c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86421d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f86422e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f86423f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f86424g;

    private xd(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TPTextView tPTextView) {
        this.f86418a = constraintLayout;
        this.f86419b = button;
        this.f86420c = tPConstraintCardView;
        this.f86421d = textView;
        this.f86422e = imageView;
        this.f86423f = textView2;
        this.f86424g = tPTextView;
    }

    @NonNull
    public static xd a(@NonNull View view) {
        int i10 = R.id.change_mode_btn;
        Button button = (Button) d.a(view, R.id.change_mode_btn);
        if (button != null) {
            i10 = R.id.switch_ap_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.switch_ap_cv);
            if (tPConstraintCardView != null) {
                i10 = R.id.switch_ap_description;
                TextView textView = (TextView) d.a(view, R.id.switch_ap_description);
                if (textView != null) {
                    i10 = R.id.switch_ap_iv;
                    ImageView imageView = (ImageView) d.a(view, R.id.switch_ap_iv);
                    if (imageView != null) {
                        i10 = R.id.switch_ap_note;
                        TextView textView2 = (TextView) d.a(view, R.id.switch_ap_note);
                        if (textView2 != null) {
                            i10 = R.id.switch_ap_title;
                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.switch_ap_title);
                            if (tPTextView != null) {
                                return new xd((ConstraintLayout) view, button, tPConstraintCardView, textView, imageView, textView2, tPTextView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static xd c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xd d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_switch_ap, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86418a;
    }
}

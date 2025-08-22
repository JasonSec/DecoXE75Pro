package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import t1.c;
import t1.d;

public final class e implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52161a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPLoadingIndicator f52162b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52163c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPBlankView f52164d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f52165e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f52166f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f52167g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f52168h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f52169i;

    private e(@NonNull ConstraintLayout constraintLayout, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TextView textView, @NonNull TPBlankView tPBlankView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull Button button, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f52161a = constraintLayout;
        this.f52162b = tPLoadingIndicator;
        this.f52163c = textView;
        this.f52164d = tPBlankView;
        this.f52165e = tPConstraintCardView;
        this.f52166f = imageView;
        this.f52167g = button;
        this.f52168h = textView2;
        this.f52169i = textView3;
    }

    @NonNull
    public static e a(@NonNull View view) {
        int i10 = c.e.loading_indicator;
        TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, i10);
        if (tPLoadingIndicator != null) {
            i10 = c.e.manual_code_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.e.pairing_code_blank;
                TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
                if (tPBlankView != null) {
                    i10 = c.e.pairing_code_ccv;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                    if (tPConstraintCardView != null) {
                        i10 = c.e.qr_code_iv;
                        ImageView imageView = (ImageView) d.a(view, i10);
                        if (imageView != null) {
                            i10 = c.e.share_button_btn;
                            Button button = (Button) d.a(view, i10);
                            if (button != null) {
                                i10 = c.e.tips_one_tv;
                                TextView textView2 = (TextView) d.a(view, i10);
                                if (textView2 != null) {
                                    i10 = c.e.tips_two_tv;
                                    TextView textView3 = (TextView) d.a(view, i10);
                                    if (textView3 != null) {
                                        return new e((ConstraintLayout) view, tPLoadingIndicator, textView, tPBlankView, tPConstraintCardView, imageView, button, textView2, textView3);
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
    public static e c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_matter_pairing_code, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52161a;
    }
}

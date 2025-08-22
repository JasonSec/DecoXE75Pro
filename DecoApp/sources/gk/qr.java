package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class qr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f84833a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f84834b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPCheckbox f84835c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84836d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f84837e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84838f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f84839g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPCheckbox f84840h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f84841i;

    private qr(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPCheckbox tPCheckbox, @NonNull TextView textView, @NonNull Button button, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPCheckbox tPCheckbox2, @NonNull TextView textView3) {
        this.f84833a = nestedScrollView;
        this.f84834b = tPConstraintCardView;
        this.f84835c = tPCheckbox;
        this.f84836d = textView;
        this.f84837e = button;
        this.f84838f = textView2;
        this.f84839g = tPConstraintCardView2;
        this.f84840h = tPCheckbox2;
        this.f84841i = textView3;
    }

    @NonNull
    public static qr a(@NonNull View view) {
        int i10 = R.id.app_agreement_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.app_agreement_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.app_agreement_cb;
            TPCheckbox tPCheckbox = (TPCheckbox) d.a(view, R.id.app_agreement_cb);
            if (tPCheckbox != null) {
                i10 = R.id.app_agreement_tv;
                TextView textView = (TextView) d.a(view, R.id.app_agreement_tv);
                if (textView != null) {
                    i10 = R.id.btn_confirm;
                    Button button = (Button) d.a(view, R.id.btn_confirm);
                    if (button != null) {
                        i10 = R.id.title_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.title_tv);
                        if (textView2 != null) {
                            i10 = R.id.user_experience_card;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.user_experience_card);
                            if (tPConstraintCardView2 != null) {
                                i10 = R.id.user_experience_cb;
                                TPCheckbox tPCheckbox2 = (TPCheckbox) d.a(view, R.id.user_experience_cb);
                                if (tPCheckbox2 != null) {
                                    i10 = R.id.user_experience_tv;
                                    TextView textView3 = (TextView) d.a(view, R.id.user_experience_tv);
                                    if (textView3 != null) {
                                        return new qr((NestedScrollView) view, tPConstraintCardView, tPCheckbox, textView, button, textView2, tPConstraintCardView2, tPCheckbox2, textView3);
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
    public static qr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_privacy_agreement, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f84833a;
    }
}

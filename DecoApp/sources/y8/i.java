package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.button.TPUnderlineButton;
import t1.c;
import t1.d;

public final class i implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52942a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f52943b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52944c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52945d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52946e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52947f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f52948g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f52949h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f52950i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f52951j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPUnderlineButton f52952k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f52953l;

    private i(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView9) {
        this.f52942a = constraintLayout;
        this.f52943b = button;
        this.f52944c = textView;
        this.f52945d = textView2;
        this.f52946e = textView3;
        this.f52947f = textView4;
        this.f52948g = textView5;
        this.f52949h = textView6;
        this.f52950i = textView7;
        this.f52951j = textView8;
        this.f52952k = tPUnderlineButton;
        this.f52953l = textView9;
    }

    @NonNull
    public static i a(@NonNull View view) {
        int i10 = c.d.pse_agree_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.d.pse_content_1;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.d.pse_content_2;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.d.pse_content_3;
                    TextView textView3 = (TextView) d.a(view, i10);
                    if (textView3 != null) {
                        i10 = c.d.pse_content_4;
                        TextView textView4 = (TextView) d.a(view, i10);
                        if (textView4 != null) {
                            i10 = c.d.pse_content_5;
                            TextView textView5 = (TextView) d.a(view, i10);
                            if (textView5 != null) {
                                i10 = c.d.pse_content_6;
                                TextView textView6 = (TextView) d.a(view, i10);
                                if (textView6 != null) {
                                    i10 = c.d.pse_content_7;
                                    TextView textView7 = (TextView) d.a(view, i10);
                                    if (textView7 != null) {
                                        i10 = c.d.pse_describe_tv;
                                        TextView textView8 = (TextView) d.a(view, i10);
                                        if (textView8 != null) {
                                            i10 = c.d.pse_disagree_tv;
                                            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
                                            if (tPUnderlineButton != null) {
                                                i10 = c.d.pse_title_tv;
                                                TextView textView9 = (TextView) d.a(view, i10);
                                                if (textView9 != null) {
                                                    return new i((ConstraintLayout) view, button, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, tPUnderlineButton, textView9);
                                                }
                                            }
                                        }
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
    public static i c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_activity_pse_certification, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52942a;
    }
}

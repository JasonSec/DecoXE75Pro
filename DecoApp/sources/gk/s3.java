package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class s3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85180a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f85181b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85182c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final g f85183d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f85184e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f85185f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f85186g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f85187h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Button f85188i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f85189j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f85190k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f85191l;

    private s3(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull g gVar, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull Button button2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView5, @NonNull TextView textView6) {
        this.f85180a = constraintLayout;
        this.f85181b = textView;
        this.f85182c = textView2;
        this.f85183d = gVar;
        this.f85184e = button;
        this.f85185f = tPConstraintCardView;
        this.f85186g = textView3;
        this.f85187h = textView4;
        this.f85188i = button2;
        this.f85189j = tPConstraintCardView2;
        this.f85190k = textView5;
        this.f85191l = textView6;
    }

    @NonNull
    public static s3 a(@NonNull View view) {
        int i10 = R.id.lab_tip_tv;
        TextView textView = (TextView) d.a(view, R.id.lab_tip_tv);
        if (textView != null) {
            i10 = R.id.lab_title;
            TextView textView2 = (TextView) d.a(view, R.id.lab_title);
            if (textView2 != null) {
                i10 = R.id.toolbar;
                View a10 = d.a(view, R.id.toolbar);
                if (a10 != null) {
                    g a11 = g.a(a10);
                    i10 = R.id.vpn_client_guide_btn;
                    Button button = (Button) d.a(view, R.id.vpn_client_guide_btn);
                    if (button != null) {
                        i10 = R.id.vpn_client_guide_card;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.vpn_client_guide_card);
                        if (tPConstraintCardView != null) {
                            i10 = R.id.vpn_client_guide_tip_tv;
                            TextView textView3 = (TextView) d.a(view, R.id.vpn_client_guide_tip_tv);
                            if (textView3 != null) {
                                i10 = R.id.vpn_client_guide_title_tv;
                                TextView textView4 = (TextView) d.a(view, R.id.vpn_client_guide_title_tv);
                                if (textView4 != null) {
                                    i10 = R.id.wifi_assistant_guide_btn;
                                    Button button2 = (Button) d.a(view, R.id.wifi_assistant_guide_btn);
                                    if (button2 != null) {
                                        i10 = R.id.wifi_assistant_guide_card;
                                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.wifi_assistant_guide_card);
                                        if (tPConstraintCardView2 != null) {
                                            i10 = R.id.wifi_assistant_guide_tip_tv;
                                            TextView textView5 = (TextView) d.a(view, R.id.wifi_assistant_guide_tip_tv);
                                            if (textView5 != null) {
                                                i10 = R.id.wifi_assistant_guide_title_tv;
                                                TextView textView6 = (TextView) d.a(view, R.id.wifi_assistant_guide_title_tv);
                                                if (textView6 != null) {
                                                    return new s3((ConstraintLayout) view, textView, textView2, a11, button, tPConstraintCardView, textView3, textView4, button2, tPConstraintCardView2, textView5, textView6);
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
    public static s3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_laboratory_feature, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85180a;
    }
}

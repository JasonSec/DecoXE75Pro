package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class y6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86600a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f86601b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f86602c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f86603d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Group f86604e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f86605f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f86606g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f86607h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f86608i;

    private y6(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull Group group, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView) {
        this.f86600a = constraintLayout;
        this.f86601b = tPTwoLineItemView;
        this.f86602c = tPTwoLineItemView2;
        this.f86603d = tPTwoLineItemView3;
        this.f86604e = group;
        this.f86605f = tPTwoLineItemView4;
        this.f86606g = textView;
        this.f86607h = tPSingleLineItemView;
        this.f86608i = tPConstraintCardView;
    }

    @NonNull
    public static y6 a(@NonNull View view) {
        int i10 = R.id.no_answer_time;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.no_answer_time);
        if (tPTwoLineItemView != null) {
            i10 = R.id.remote_access;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.remote_access);
            if (tPTwoLineItemView2 != null) {
                i10 = R.id.voice_mail_duration_time;
                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.voice_mail_duration_time);
                if (tPTwoLineItemView3 != null) {
                    i10 = R.id.voice_mail_enable_group;
                    Group group = (Group) d.a(view, R.id.voice_mail_enable_group);
                    if (group != null) {
                        i10 = R.id.voice_mail_greeting;
                        TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view, R.id.voice_mail_greeting);
                        if (tPTwoLineItemView4 != null) {
                            i10 = R.id.voice_mail_isp_tv;
                            TextView textView = (TextView) d.a(view, R.id.voice_mail_isp_tv);
                            if (textView != null) {
                                i10 = R.id.voice_mail_sw;
                                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.voice_mail_sw);
                                if (tPSingleLineItemView != null) {
                                    i10 = R.id.voice_mail_sw_card;
                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.voice_mail_sw_card);
                                    if (tPConstraintCardView != null) {
                                        return new y6((ConstraintLayout) view, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, group, tPTwoLineItemView4, textView, tPSingleLineItemView, tPConstraintCardView);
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
    public static y6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_voice_mail_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86600a;
    }
}

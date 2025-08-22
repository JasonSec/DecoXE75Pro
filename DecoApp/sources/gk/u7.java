package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class u7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85644a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85645b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f85646c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85647d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85648e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f85649f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f85650g;

    private u7(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull g gVar) {
        this.f85644a = constraintLayout;
        this.f85645b = tPConstraintCardView;
        this.f85646c = tPSingleLineItemView;
        this.f85647d = textView;
        this.f85648e = textView2;
        this.f85649f = textView3;
        this.f85650g = gVar;
    }

    @NonNull
    public static u7 a(@NonNull View view) {
        int i10 = R.id.channel_limits_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.channel_limits_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.channel_limits_sw;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.channel_limits_sw);
            if (tPSingleLineItemView != null) {
                i10 = R.id.tips_1_tv;
                TextView textView = (TextView) d.a(view, R.id.tips_1_tv);
                if (textView != null) {
                    i10 = R.id.tips_2_tv;
                    TextView textView2 = (TextView) d.a(view, R.id.tips_2_tv);
                    if (textView2 != null) {
                        i10 = R.id.tips_3_tv;
                        TextView textView3 = (TextView) d.a(view, R.id.tips_3_tv);
                        if (textView3 != null) {
                            i10 = R.id.toolbar;
                            View a10 = d.a(view, R.id.toolbar);
                            if (a10 != null) {
                                return new u7((ConstraintLayout) view, tPConstraintCardView, tPSingleLineItemView, textView, textView2, textView3, g.a(a10));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static u7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_wireless_channel_limits_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85644a;
    }
}

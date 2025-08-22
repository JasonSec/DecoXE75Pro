package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPThreeLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class s6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85212a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85213b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f85214c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f85215d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85216e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f85217f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f85218g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f85219h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPThreeLineItemView f85220i;

    private s6(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTextField tPTextField, @NonNull TPThreeLineItemView tPThreeLineItemView) {
        this.f85212a = constraintLayout;
        this.f85213b = tPConstraintCardView;
        this.f85214c = tPConstraintCardView2;
        this.f85215d = tPTwoLineItemView;
        this.f85216e = textView;
        this.f85217f = textView2;
        this.f85218g = tPSingleLineItemView;
        this.f85219h = tPTextField;
        this.f85220i = tPThreeLineItemView;
    }

    @NonNull
    public static s6 a(@NonNull View view) {
        int i10 = R.id.content_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.content_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.content_card_btm;
            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.content_card_btm);
            if (tPConstraintCardView2 != null) {
                i10 = R.id.ftp_port_item;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.ftp_port_item);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.introduction_tip_tv;
                    TextView textView = (TextView) d.a(view, R.id.introduction_tip_tv);
                    if (textView != null) {
                        i10 = R.id.introduction_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.introduction_tv);
                        if (textView2 != null) {
                            i10 = R.id.media_sharing_item;
                            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.media_sharing_item);
                            if (tPSingleLineItemView != null) {
                                i10 = R.id.server_name_et;
                                TPTextField tPTextField = (TPTextField) d.a(view, R.id.server_name_et);
                                if (tPTextField != null) {
                                    i10 = R.id.two_line_sw;
                                    TPThreeLineItemView tPThreeLineItemView = (TPThreeLineItemView) d.a(view, R.id.two_line_sw);
                                    if (tPThreeLineItemView != null) {
                                        return new s6((ConstraintLayout) view, tPConstraintCardView, tPConstraintCardView2, tPTwoLineItemView, textView, textView2, tPSingleLineItemView, tPTextField, tPThreeLineItemView);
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
    public static s6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_usb_setting_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85212a;
    }
}

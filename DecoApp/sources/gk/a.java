package gk;

import a7.g;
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
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class a implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80372a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f80373b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f80374c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f80375d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f80376e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f80377f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f80378g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f80379h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f80380i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final g f80381j;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull ImageView imageView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TextView textView, @NonNull g gVar) {
        this.f80372a = constraintLayout;
        this.f80373b = button;
        this.f80374c = tPConstraintCardView;
        this.f80375d = tPTwoLineItemView;
        this.f80376e = imageView;
        this.f80377f = tPTwoLineItemView2;
        this.f80378g = tPTwoLineItemView3;
        this.f80379h = tPTwoLineItemView4;
        this.f80380i = textView;
        this.f80381j = gVar;
    }

    @NonNull
    public static a a(@NonNull View view) {
        int i10 = R.id.notice_btn;
        Button button = (Button) d.a(view, R.id.notice_btn);
        if (button != null) {
            i10 = R.id.notice_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.notice_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.notice_ip_tv;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.notice_ip_tv);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.notice_iv;
                    ImageView imageView = (ImageView) d.a(view, R.id.notice_iv);
                    if (imageView != null) {
                        i10 = R.id.notice_location_tv;
                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.notice_location_tv);
                        if (tPTwoLineItemView2 != null) {
                            i10 = R.id.notice_model_tv;
                            TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.notice_model_tv);
                            if (tPTwoLineItemView3 != null) {
                                i10 = R.id.notice_name_tv;
                                TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view, R.id.notice_name_tv);
                                if (tPTwoLineItemView4 != null) {
                                    i10 = R.id.notice_tv;
                                    TextView textView = (TextView) d.a(view, R.id.notice_tv);
                                    if (textView != null) {
                                        i10 = R.id.toolbar;
                                        View a10 = d.a(view, R.id.toolbar);
                                        if (a10 != null) {
                                            return new a((ConstraintLayout) view, button, tPConstraintCardView, tPTwoLineItemView, imageView, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4, textView, g.a(a10));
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
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_abnormal_login, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80372a;
    }
}

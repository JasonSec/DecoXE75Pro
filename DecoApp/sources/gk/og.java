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

public final class og implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f84198a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84199b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f84200c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84201d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84202e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84203f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f84204g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f84205h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f84206i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f84207j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f84208k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f84209l;

    private og(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull ImageView imageView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ImageView imageView2, @NonNull TextView textView7, @NonNull TextView textView8) {
        this.f84198a = tPConstraintCardView;
        this.f84199b = textView;
        this.f84200c = textView2;
        this.f84201d = textView3;
        this.f84202e = textView4;
        this.f84203f = textView5;
        this.f84204g = textView6;
        this.f84205h = imageView;
        this.f84206i = tPConstraintCardView2;
        this.f84207j = imageView2;
        this.f84208k = textView7;
        this.f84209l = textView8;
    }

    @NonNull
    public static og a(@NonNull View view) {
        int i10 = R.id.carrier_tv;
        TextView textView = (TextView) d.a(view, R.id.carrier_tv);
        if (textView != null) {
            i10 = R.id.carrier_value;
            TextView textView2 = (TextView) d.a(view, R.id.carrier_value);
            if (textView2 != null) {
                i10 = R.id.date_tv;
                TextView textView3 = (TextView) d.a(view, R.id.date_tv);
                if (textView3 != null) {
                    i10 = R.id.location_tv;
                    TextView textView4 = (TextView) d.a(view, R.id.location_tv);
                    if (textView4 != null) {
                        i10 = R.id.network_type;
                        TextView textView5 = (TextView) d.a(view, R.id.network_type);
                        if (textView5 != null) {
                            i10 = R.id.network_type_tv;
                            TextView textView6 = (TextView) d.a(view, R.id.network_type_tv);
                            if (textView6 != null) {
                                i10 = R.id.next_iv;
                                ImageView imageView = (ImageView) d.a(view, R.id.next_iv);
                                if (imageView != null) {
                                    i10 = R.id.signal_info_cv;
                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.signal_info_cv);
                                    if (tPConstraintCardView != null) {
                                        i10 = R.id.signal_strength_iv;
                                        ImageView imageView2 = (ImageView) d.a(view, R.id.signal_strength_iv);
                                        if (imageView2 != null) {
                                            i10 = R.id.signal_strength_tv;
                                            TextView textView7 = (TextView) d.a(view, R.id.signal_strength_tv);
                                            if (textView7 != null) {
                                                i10 = R.id.signal_strength_value;
                                                TextView textView8 = (TextView) d.a(view, R.id.signal_strength_value);
                                                if (textView8 != null) {
                                                    return new og((TPConstraintCardView) view, textView, textView2, textView3, textView4, textView5, textView6, imageView, tPConstraintCardView, imageView2, textView7, textView8);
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
    public static og c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static og d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_place_result, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f84198a;
    }
}

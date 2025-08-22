package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class w8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f86117a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f86118b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f86119c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86120d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86121e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f86122f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f86123g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f86124h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f86125i;

    private w8(@NonNull NestedScrollView nestedScrollView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ImageView imageView3, @NonNull TPConstraintCardView tPConstraintCardView) {
        this.f86117a = nestedScrollView;
        this.f86118b = imageView;
        this.f86119c = imageView2;
        this.f86120d = textView;
        this.f86121e = textView2;
        this.f86122f = textView3;
        this.f86123g = textView4;
        this.f86124h = imageView3;
        this.f86125i = tPConstraintCardView;
    }

    @NonNull
    public static w8 a(@NonNull View view) {
        int i10 = R.id.advanced_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.advanced_iv);
        if (imageView != null) {
            i10 = R.id.auto_connect_iv;
            ImageView imageView2 = (ImageView) d.a(view, R.id.auto_connect_iv);
            if (imageView2 != null) {
                i10 = R.id.first_pic_tv;
                TextView textView = (TextView) d.a(view, R.id.first_pic_tv);
                if (textView != null) {
                    i10 = R.id.second_pic_tv;
                    TextView textView2 = (TextView) d.a(view, R.id.second_pic_tv);
                    if (textView2 != null) {
                        i10 = R.id.third_pic_tv;
                        TextView textView3 = (TextView) d.a(view, R.id.third_pic_tv);
                        if (textView3 != null) {
                            i10 = R.id.turn_off_tip_tv;
                            TextView textView4 = (TextView) d.a(view, R.id.turn_off_tip_tv);
                            if (textView4 != null) {
                                i10 = R.id.turn_on_wifi_iv;
                                ImageView imageView3 = (ImageView) d.a(view, R.id.turn_on_wifi_iv);
                                if (imageView3 != null) {
                                    i10 = R.id.virtual_mac_tips_ccv;
                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.virtual_mac_tips_ccv);
                                    if (tPConstraintCardView != null) {
                                        return new w8((NestedScrollView) view, imageView, imageView2, textView, textView2, textView3, textView4, imageView3, tPConstraintCardView);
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
    public static w8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_client_white_list_virtual_mac_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f86117a;
    }
}

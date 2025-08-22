package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class b implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80606a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f80607b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80608c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f80609d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f80610e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f80611f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f80612g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f80613h;

    private b(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPSingleLineItemView tPSingleLineItemView4) {
        this.f80606a = constraintLayout;
        this.f80607b = textView;
        this.f80608c = textView2;
        this.f80609d = imageView;
        this.f80610e = tPSingleLineItemView;
        this.f80611f = tPSingleLineItemView2;
        this.f80612g = tPSingleLineItemView3;
        this.f80613h = tPSingleLineItemView4;
    }

    @NonNull
    public static b a(@NonNull View view) {
        int i10 = R.id.about_copyright_tv;
        TextView textView = (TextView) d.a(view, R.id.about_copyright_tv);
        if (textView != null) {
            i10 = R.id.app_version_tv;
            TextView textView2 = (TextView) d.a(view, R.id.app_version_tv);
            if (textView2 != null) {
                i10 = R.id.iv_deco;
                ImageView imageView = (ImageView) d.a(view, R.id.iv_deco);
                if (imageView != null) {
                    i10 = R.id.licenses_item;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.licenses_item);
                    if (tPSingleLineItemView != null) {
                        i10 = R.id.privacy_policy_item;
                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.privacy_policy_item);
                        if (tPSingleLineItemView2 != null) {
                            i10 = R.id.privacy_setting_item;
                            TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view, R.id.privacy_setting_item);
                            if (tPSingleLineItemView3 != null) {
                                i10 = R.id.terms_of_service_item;
                                TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view, R.id.terms_of_service_item);
                                if (tPSingleLineItemView4 != null) {
                                    return new b((ConstraintLayout) view, textView, textView2, imageView, tPSingleLineItemView, tPSingleLineItemView2, tPSingleLineItemView3, tPSingleLineItemView4);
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
    public static b c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_about, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80606a;
    }
}

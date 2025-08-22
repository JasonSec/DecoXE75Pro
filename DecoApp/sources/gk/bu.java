package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class bu implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f80846a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f80847b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80848c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f80849d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f80850e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f80851f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f80852g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f80853h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f80854i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f80855j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f80856k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Button f80857l;

    private bu(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView3, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView4, @NonNull ImageView imageView, @NonNull TextView textView5, @NonNull Button button2) {
        this.f80846a = nestedScrollView;
        this.f80847b = tPConstraintCardView;
        this.f80848c = textView;
        this.f80849d = textView2;
        this.f80850e = tPConstraintCardView2;
        this.f80851f = textView3;
        this.f80852g = button;
        this.f80853h = tPConstraintCardView3;
        this.f80854i = textView4;
        this.f80855j = imageView;
        this.f80856k = textView5;
        this.f80857l = button2;
    }

    @NonNull
    public static bu a(@NonNull View view) {
        int i10 = R.id.config_file_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.config_file_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.config_file_description;
            TextView textView = (TextView) d.a(view, R.id.config_file_description);
            if (textView != null) {
                i10 = R.id.config_file_detail;
                TextView textView2 = (TextView) d.a(view, R.id.config_file_detail);
                if (textView2 != null) {
                    i10 = R.id.config_file_detail_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.config_file_detail_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.config_file_title;
                        TextView textView3 = (TextView) d.a(view, R.id.config_file_title);
                        if (textView3 != null) {
                            i10 = R.id.export_config_btn;
                            Button button = (Button) d.a(view, R.id.export_config_btn);
                            if (button != null) {
                                i10 = R.id.qr_code_card;
                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, R.id.qr_code_card);
                                if (tPConstraintCardView3 != null) {
                                    i10 = R.id.qr_code_description;
                                    TextView textView4 = (TextView) d.a(view, R.id.qr_code_description);
                                    if (textView4 != null) {
                                        i10 = R.id.qr_code_iv;
                                        ImageView imageView = (ImageView) d.a(view, R.id.qr_code_iv);
                                        if (imageView != null) {
                                            i10 = R.id.qr_code_title;
                                            TextView textView5 = (TextView) d.a(view, R.id.qr_code_title);
                                            if (textView5 != null) {
                                                i10 = R.id.save_qr_code_btn;
                                                Button button2 = (Button) d.a(view, R.id.save_qr_code_btn);
                                                if (button2 != null) {
                                                    return new bu((NestedScrollView) view, tPConstraintCardView, textView, textView2, tPConstraintCardView2, textView3, button, tPConstraintCardView3, textView4, imageView, textView5, button2);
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
    public static bu c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static bu d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_wire_guard_account_config, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f80846a;
    }
}

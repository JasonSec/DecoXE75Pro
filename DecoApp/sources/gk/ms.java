package gk;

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
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ms implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83800a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f83801b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f83802c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f83803d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83804e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f83805f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f83806g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f83807h;

    private ms(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView2, @NonNull Button button, @NonNull Button button2, @NonNull TextView textView3) {
        this.f83800a = constraintLayout;
        this.f83801b = textView;
        this.f83802c = imageView;
        this.f83803d = tPConstraintCardView;
        this.f83804e = textView2;
        this.f83805f = button;
        this.f83806g = button2;
        this.f83807h = textView3;
    }

    @NonNull
    public static ms a(@NonNull View view) {
        int i10 = R.id.network_ssid;
        TextView textView = (TextView) d.a(view, R.id.network_ssid);
        if (textView != null) {
            i10 = R.id.qrc_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.qrc_iv);
            if (imageView != null) {
                i10 = R.id.share_network_cv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.share_network_cv);
                if (tPConstraintCardView != null) {
                    i10 = R.id.share_network_title;
                    TextView textView2 = (TextView) d.a(view, R.id.share_network_title);
                    if (textView2 != null) {
                        i10 = R.id.share_password_btn;
                        Button button = (Button) d.a(view, R.id.share_password_btn);
                        if (button != null) {
                            i10 = R.id.share_qr_code_btn;
                            Button button2 = (Button) d.a(view, R.id.share_qr_code_btn);
                            if (button2 != null) {
                                i10 = R.id.share_qrc_code_tip;
                                TextView textView3 = (TextView) d.a(view, R.id.share_qrc_code_tip);
                                if (textView3 != null) {
                                    return new ms((ConstraintLayout) view, textView, imageView, tPConstraintCardView, textView2, button, button2, textView3);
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
    public static ms c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ms d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_share_qrc, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83800a;
    }
}

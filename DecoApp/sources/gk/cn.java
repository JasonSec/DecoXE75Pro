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
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class cn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81094a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f81095b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f81096c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81097d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81098e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81099f;

    private cn(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f81094a = constraintLayout;
        this.f81095b = imageView;
        this.f81096c = button;
        this.f81097d = textView;
        this.f81098e = textView2;
        this.f81099f = textView3;
    }

    @NonNull
    public static cn a(@NonNull View view) {
        int i10 = R.id.auto_connect_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.auto_connect_iv);
        if (imageView != null) {
            i10 = R.id.next_btn;
            Button button = (Button) d.a(view, R.id.next_btn);
            if (button != null) {
                i10 = R.id.switch_tip1_tv;
                TextView textView = (TextView) d.a(view, R.id.switch_tip1_tv);
                if (textView != null) {
                    i10 = R.id.switch_tip2_tv;
                    TextView textView2 = (TextView) d.a(view, R.id.switch_tip2_tv);
                    if (textView2 != null) {
                        i10 = R.id.switch_title_tv;
                        TextView textView3 = (TextView) d.a(view, R.id.switch_title_tv);
                        if (textView3 != null) {
                            return new cn((ConstraintLayout) view, imageView, button, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static cn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static cn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_client_allow_list_mode_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81094a;
    }
}

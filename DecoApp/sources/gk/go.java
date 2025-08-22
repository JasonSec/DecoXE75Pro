package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class go implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82203a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f82204b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82205c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82206d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82207e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPUnderlineButton f82208f;

    private go(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPUnderlineButton tPUnderlineButton) {
        this.f82203a = constraintLayout;
        this.f82204b = button;
        this.f82205c = textView;
        this.f82206d = textView2;
        this.f82207e = textView3;
        this.f82208f = tPUnderlineButton;
    }

    @NonNull
    public static go a(@NonNull View view) {
        int i10 = R.id.delete_btn;
        Button button = (Button) d.a(view, R.id.delete_btn);
        if (button != null) {
            i10 = R.id.delete_description1_tv;
            TextView textView = (TextView) d.a(view, R.id.delete_description1_tv);
            if (textView != null) {
                i10 = R.id.delete_description2_tv;
                TextView textView2 = (TextView) d.a(view, R.id.delete_description2_tv);
                if (textView2 != null) {
                    i10 = R.id.delete_title_tv;
                    TextView textView3 = (TextView) d.a(view, R.id.delete_title_tv);
                    if (textView3 != null) {
                        i10 = R.id.replace_btn;
                        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.replace_btn);
                        if (tPUnderlineButton != null) {
                            return new go((ConstraintLayout) view, button, textView, textView2, textView3, tPUnderlineButton);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static go c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static go d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_delete_network_tip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82203a;
    }
}

package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class vq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86016a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86017b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f86018c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86019d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86020e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f86021f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f86022g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f86023h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f86024i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f86025j;

    private vq(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull Button button2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7) {
        this.f86016a = constraintLayout;
        this.f86017b = button;
        this.f86018c = button2;
        this.f86019d = textView;
        this.f86020e = textView2;
        this.f86021f = textView3;
        this.f86022g = textView4;
        this.f86023h = textView5;
        this.f86024i = textView6;
        this.f86025j = textView7;
    }

    @NonNull
    public static vq a(@NonNull View view) {
        int i10 = R.id.btn_bottom;
        Button button = (Button) d.a(view, R.id.btn_bottom);
        if (button != null) {
            i10 = R.id.btn_remind;
            Button button2 = (Button) d.a(view, R.id.btn_remind);
            if (button2 != null) {
                i10 = R.id.item_number_1;
                TextView textView = (TextView) d.a(view, R.id.item_number_1);
                if (textView != null) {
                    i10 = R.id.item_number_2;
                    TextView textView2 = (TextView) d.a(view, R.id.item_number_2);
                    if (textView2 != null) {
                        i10 = R.id.item_number_3;
                        TextView textView3 = (TextView) d.a(view, R.id.item_number_3);
                        if (textView3 != null) {
                            i10 = R.id.tip_1_tv;
                            TextView textView4 = (TextView) d.a(view, R.id.tip_1_tv);
                            if (textView4 != null) {
                                i10 = R.id.tip_2_tv;
                                TextView textView5 = (TextView) d.a(view, R.id.tip_2_tv);
                                if (textView5 != null) {
                                    i10 = R.id.tip_3_tv;
                                    TextView textView6 = (TextView) d.a(view, R.id.tip_3_tv);
                                    if (textView6 != null) {
                                        i10 = R.id.title_tv;
                                        TextView textView7 = (TextView) d.a(view, R.id.title_tv);
                                        if (textView7 != null) {
                                            return new vq((ConstraintLayout) view, button, button2, textView, textView2, textView3, textView4, textView5, textView6, textView7);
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
    public static vq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static vq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_node_connection_optimize_tip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86016a;
    }
}

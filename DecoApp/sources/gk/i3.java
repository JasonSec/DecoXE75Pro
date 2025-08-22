package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class i3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82551a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f82552b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f82553c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82554d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f82555e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f82556f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Button f82557g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f82558h;

    private i3(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull Button button2, @NonNull g gVar) {
        this.f82551a = constraintLayout;
        this.f82552b = button;
        this.f82553c = tPConstraintCardView;
        this.f82554d = textView;
        this.f82555e = tPTextField;
        this.f82556f = tPTextField2;
        this.f82557g = button2;
        this.f82558h = gVar;
    }

    @NonNull
    public static i3 a(@NonNull View view) {
        int i10 = R.id.delete_btn;
        Button button = (Button) d.a(view, R.id.delete_btn);
        if (button != null) {
            i10 = R.id.hotspot_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.hotspot_cv);
            if (tPConstraintCardView != null) {
                i10 = R.id.non_encrypted_tip;
                TextView textView = (TextView) d.a(view, R.id.non_encrypted_tip);
                if (textView != null) {
                    i10 = R.id.password_tf;
                    TPTextField tPTextField = (TPTextField) d.a(view, R.id.password_tf);
                    if (tPTextField != null) {
                        i10 = R.id.ssid_tf;
                        TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.ssid_tf);
                        if (tPTextField2 != null) {
                            i10 = R.id.test_connection_btn;
                            Button button2 = (Button) d.a(view, R.id.test_connection_btn);
                            if (button2 != null) {
                                i10 = R.id.toolbar;
                                View a10 = d.a(view, R.id.toolbar);
                                if (a10 != null) {
                                    return new i3((ConstraintLayout) view, button, tPConstraintCardView, textView, tPTextField, tPTextField2, button2, g.a(a10));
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
    public static i3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_internet_backup_hotpot_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82551a;
    }
}

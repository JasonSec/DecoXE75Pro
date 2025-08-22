package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.radio.TPRadioButton;
import com.tplink.design.text.TPTextField;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class l0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48535a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f48536b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPRadioButton f48537c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPRadioButton f48538d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RadioGroup f48539e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f48540f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f48541g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f48542h;

    private l0(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPRadioButton tPRadioButton, @NonNull TPRadioButton tPRadioButton2, @NonNull RadioGroup radioGroup, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextView tPTextView) {
        this.f48535a = constraintLayout;
        this.f48536b = button;
        this.f48537c = tPRadioButton;
        this.f48538d = tPRadioButton2;
        this.f48539e = radioGroup;
        this.f48540f = tPTextField;
        this.f48541g = tPTextField2;
        this.f48542h = tPTextView;
    }

    @NonNull
    public static l0 a(@NonNull View view) {
        int i10 = c.C0337c.btn_next;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.C0337c.rb_kbps;
            TPRadioButton tPRadioButton = (TPRadioButton) d.a(view, i10);
            if (tPRadioButton != null) {
                i10 = c.C0337c.rb_mbps;
                TPRadioButton tPRadioButton2 = (TPRadioButton) d.a(view, i10);
                if (tPRadioButton2 != null) {
                    i10 = c.C0337c.rg_unit;
                    RadioGroup radioGroup = (RadioGroup) d.a(view, i10);
                    if (radioGroup != null) {
                        i10 = c.C0337c.tf_download;
                        TPTextField tPTextField = (TPTextField) d.a(view, i10);
                        if (tPTextField != null) {
                            i10 = c.C0337c.tf_upload;
                            TPTextField tPTextField2 = (TPTextField) d.a(view, i10);
                            if (tPTextField2 != null) {
                                i10 = c.C0337c.total_bandwidth_title;
                                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                                if (tPTextView != null) {
                                    return new l0((ConstraintLayout) view, button, tPRadioButton, tPRadioButton2, radioGroup, tPTextField, tPTextField2, tPTextView);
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
    public static l0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_qos_dpi_fragment_total_bandwidth_support_change_unit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48535a;
    }
}

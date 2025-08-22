package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import t1.c;
import t1.d;

public final class k0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f51473a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f51474b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f51475c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f51476d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f51477e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f51478f;

    private k0(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPTextField tPTextField) {
        this.f51473a = linearLayout;
        this.f51474b = textView;
        this.f51475c = tPConstraintCardView;
        this.f51476d = textView2;
        this.f51477e = textView3;
        this.f51478f = tPTextField;
    }

    @NonNull
    public static k0 a(@NonNull View view) {
        int i10 = c.C0358c.notification_allow_btn;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.C0358c.notification_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
            if (tPConstraintCardView != null) {
                i10 = c.C0358c.notification_message_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.C0358c.notification_setting_tips_tv;
                    TextView textView3 = (TextView) d.a(view, i10);
                    if (textView3 != null) {
                        i10 = c.C0358c.notification_text_file;
                        TPTextField tPTextField = (TPTextField) d.a(view, i10);
                        if (tPTextField != null) {
                            return new k0((LinearLayout) view, textView, tPConstraintCardView, textView2, textView3, tPTextField);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_viewstub_smart_action_notification_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f51473a;
    }
}

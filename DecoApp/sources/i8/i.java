package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class i implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48055a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Group f48056b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f48057c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPIndeterminateProgressButton f48058d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPBlankView f48059e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final PAGView f48060f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f48061g;

    private i(@NonNull ConstraintLayout constraintLayout, @NonNull Group group, @NonNull Group group2, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPBlankView tPBlankView, @NonNull PAGView pAGView, @NonNull TextView textView) {
        this.f48055a = constraintLayout;
        this.f48056b = group;
        this.f48057c = group2;
        this.f48058d = tPIndeterminateProgressButton;
        this.f48059e = tPBlankView;
        this.f48060f = pAGView;
        this.f48061g = textView;
    }

    @NonNull
    public static i a(@NonNull View view) {
        int i10 = c.C0331c.error_group;
        Group group = (Group) d.a(view, i10);
        if (group != null) {
            i10 = c.C0331c.loading_group;
            Group group2 = (Group) d.a(view, i10);
            if (group2 != null) {
                i10 = c.C0331c.location_error_btn;
                TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, i10);
                if (tPIndeterminateProgressButton != null) {
                    i10 = c.C0331c.location_error_bv;
                    TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
                    if (tPBlankView != null) {
                        i10 = c.C0331c.location_pag;
                        PAGView pAGView = (PAGView) d.a(view, i10);
                        if (pAGView != null) {
                            i10 = c.C0331c.tip_tv;
                            TextView textView = (TextView) d.a(view, i10);
                            if (textView != null) {
                                return new i((ConstraintLayout) view, group, group2, tPIndeterminateProgressButton, tPBlankView, pAGView, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_kid_shield_location_get, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48055a;
    }
}

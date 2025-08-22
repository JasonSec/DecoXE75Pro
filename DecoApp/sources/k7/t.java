package k7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class t implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33780a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f33781b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f33782c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f33783d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f33784e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f33785f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f33786g;

    private t(@NonNull ConstraintLayout constraintLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPTextView tPTextView) {
        this.f33780a = constraintLayout;
        this.f33781b = tPUnderlineButton;
        this.f33782c = textView;
        this.f33783d = textView2;
        this.f33784e = textView3;
        this.f33785f = textView4;
        this.f33786g = tPTextView;
    }

    @NonNull
    public static t a(@NonNull View view) {
        int i10 = c.C0293c.tv_afc_work_link;
        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
        if (tPUnderlineButton != null) {
            i10 = c.C0293c.tv_afc_work_tip1;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0293c.tv_afc_work_tip2;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.C0293c.tv_afc_work_tip3;
                    TextView textView3 = (TextView) d.a(view, i10);
                    if (textView3 != null) {
                        i10 = c.C0293c.tv_afc_work_tip4;
                        TextView textView4 = (TextView) d.a(view, i10);
                        if (textView4 != null) {
                            i10 = c.C0293c.tv_afc_work_title;
                            TPTextView tPTextView = (TPTextView) d.a(view, i10);
                            if (tPTextView != null) {
                                return new t((ConstraintLayout) view, tPUnderlineButton, textView, textView2, textView3, textView4, tPTextView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_ad_sheet_afc_work, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33780a;
    }
}

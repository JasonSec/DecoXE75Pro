package q8;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class a implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51604a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f51605b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f51606c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final EditText f51607d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final EditText f51608e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final EditText f51609f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Group f51610g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f51611h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f51612i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ConstraintLayout f51613j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final g f51614k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f51615l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f51616m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextView f51617n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f51618o;

    private a(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull EditText editText, @NonNull EditText editText2, @NonNull EditText editText3, @NonNull Group group, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout2, @NonNull g gVar, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPTextView tPTextView, @NonNull TextView textView4) {
        this.f51604a = constraintLayout;
        this.f51605b = tPIndeterminateProgressButton;
        this.f51606c = tPUnderlineButton;
        this.f51607d = editText;
        this.f51608e = editText2;
        this.f51609f = editText3;
        this.f51610g = group;
        this.f51611h = recyclerView;
        this.f51612i = textView;
        this.f51613j = constraintLayout2;
        this.f51614k = gVar;
        this.f51615l = textView2;
        this.f51616m = textView3;
        this.f51617n = tPTextView;
        this.f51618o = textView4;
    }

    @NonNull
    public static a a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0342c.btn_lookup;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, i10);
        if (tPIndeterminateProgressButton != null) {
            i10 = c.C0342c.clear_text_btn;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, i10);
            if (tPUnderlineButton != null) {
                i10 = c.C0342c.et_mac_address_1;
                EditText editText = (EditText) d.a(view2, i10);
                if (editText != null) {
                    i10 = c.C0342c.et_mac_address_2;
                    EditText editText2 = (EditText) d.a(view2, i10);
                    if (editText2 != null) {
                        i10 = c.C0342c.et_mac_address_3;
                        EditText editText3 = (EditText) d.a(view2, i10);
                        if (editText3 != null) {
                            i10 = c.C0342c.history_group;
                            Group group = (Group) d.a(view2, i10);
                            if (group != null) {
                                i10 = c.C0342c.history_rv;
                                RecyclerView recyclerView = (RecyclerView) d.a(view2, i10);
                                if (recyclerView != null) {
                                    i10 = c.C0342c.recent_result_title;
                                    TextView textView = (TextView) d.a(view2, i10);
                                    if (textView != null) {
                                        ConstraintLayout constraintLayout = (ConstraintLayout) view2;
                                        i10 = c.C0342c.toolbar;
                                        View a10 = d.a(view2, i10);
                                        if (a10 != null) {
                                            g a11 = g.a(a10);
                                            i10 = c.C0342c.tv_enter_mac;
                                            TextView textView2 = (TextView) d.a(view2, i10);
                                            if (textView2 != null) {
                                                i10 = c.C0342c.tv_explanation;
                                                TextView textView3 = (TextView) d.a(view2, i10);
                                                if (textView3 != null) {
                                                    i10 = c.C0342c.tv_title;
                                                    TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                                    if (tPTextView != null) {
                                                        i10 = c.C0342c.tv_warning;
                                                        TextView textView4 = (TextView) d.a(view2, i10);
                                                        if (textView4 != null) {
                                                            return new a(constraintLayout, tPIndeterminateProgressButton, tPUnderlineButton, editText, editText2, editText3, group, recyclerView, textView, constraintLayout, a11, textView2, textView3, tPTextView, textView4);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_activity_mac_address_lookup, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51604a;
    }
}

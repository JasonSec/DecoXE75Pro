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

public final class d implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51642a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f51643b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPUnderlineButton f51644c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final EditText f51645d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final EditText f51646e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final EditText f51647f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final EditText f51648g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Group f51649h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f51650i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f51651j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final ConstraintLayout f51652k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final g f51653l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f51654m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f51655n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPUnderlineButton f51656o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTextView f51657p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f51658q;

    private d(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull EditText editText, @NonNull EditText editText2, @NonNull EditText editText3, @NonNull EditText editText4, @NonNull Group group, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout2, @NonNull g gVar, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPUnderlineButton tPUnderlineButton2, @NonNull TPTextView tPTextView, @NonNull TextView textView4) {
        this.f51642a = constraintLayout;
        this.f51643b = tPIndeterminateProgressButton;
        this.f51644c = tPUnderlineButton;
        this.f51645d = editText;
        this.f51646e = editText2;
        this.f51647f = editText3;
        this.f51648g = editText4;
        this.f51649h = group;
        this.f51650i = recyclerView;
        this.f51651j = textView;
        this.f51652k = constraintLayout2;
        this.f51653l = gVar;
        this.f51654m = textView2;
        this.f51655n = textView3;
        this.f51656o = tPUnderlineButton2;
        this.f51657p = tPTextView;
        this.f51658q = textView4;
    }

    @NonNull
    public static d a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0342c.btn_lookup;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) t1.d.a(view2, i10);
        if (tPIndeterminateProgressButton != null) {
            i10 = c.C0342c.clear_text_btn;
            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) t1.d.a(view2, i10);
            if (tPUnderlineButton != null) {
                i10 = c.C0342c.et_ip_address_1;
                EditText editText = (EditText) t1.d.a(view2, i10);
                if (editText != null) {
                    i10 = c.C0342c.et_ip_address_2;
                    EditText editText2 = (EditText) t1.d.a(view2, i10);
                    if (editText2 != null) {
                        i10 = c.C0342c.et_ip_address_3;
                        EditText editText3 = (EditText) t1.d.a(view2, i10);
                        if (editText3 != null) {
                            i10 = c.C0342c.et_ip_address_4;
                            EditText editText4 = (EditText) t1.d.a(view2, i10);
                            if (editText4 != null) {
                                i10 = c.C0342c.history_group;
                                Group group = (Group) t1.d.a(view2, i10);
                                if (group != null) {
                                    i10 = c.C0342c.history_rv;
                                    RecyclerView recyclerView = (RecyclerView) t1.d.a(view2, i10);
                                    if (recyclerView != null) {
                                        i10 = c.C0342c.recent_result_title;
                                        TextView textView = (TextView) t1.d.a(view2, i10);
                                        if (textView != null) {
                                            ConstraintLayout constraintLayout = (ConstraintLayout) view2;
                                            i10 = c.C0342c.toolbar;
                                            View a10 = t1.d.a(view2, i10);
                                            if (a10 != null) {
                                                g a11 = g.a(a10);
                                                i10 = c.C0342c.tv_enter_ip;
                                                TextView textView2 = (TextView) t1.d.a(view2, i10);
                                                if (textView2 != null) {
                                                    i10 = c.C0342c.tv_explanation;
                                                    TextView textView3 = (TextView) t1.d.a(view2, i10);
                                                    if (textView3 != null) {
                                                        i10 = c.C0342c.tv_lookup_current_ip;
                                                        TPUnderlineButton tPUnderlineButton2 = (TPUnderlineButton) t1.d.a(view2, i10);
                                                        if (tPUnderlineButton2 != null) {
                                                            i10 = c.C0342c.tv_title;
                                                            TPTextView tPTextView = (TPTextView) t1.d.a(view2, i10);
                                                            if (tPTextView != null) {
                                                                i10 = c.C0342c.tv_warning;
                                                                TextView textView4 = (TextView) t1.d.a(view2, i10);
                                                                if (textView4 != null) {
                                                                    return new d(constraintLayout, tPIndeterminateProgressButton, tPUnderlineButton, editText, editText2, editText3, editText4, group, recyclerView, textView, constraintLayout, a11, textView2, textView3, tPUnderlineButton2, tPTextView, textView4);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_activity_public_ip_lookup, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51642a;
    }
}

package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class o6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84093a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ek f84094b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f84095c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f84096d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Group f84097e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPUnderlineButton f84098f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f84099g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f84100h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f84101i;

    private o6(@NonNull ConstraintLayout constraintLayout, @NonNull ek ekVar, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull MaterialCardView materialCardView, @NonNull Group group, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f84093a = constraintLayout;
        this.f84094b = ekVar;
        this.f84095c = tPSingleLineItemView;
        this.f84096d = materialCardView;
        this.f84097e = group;
        this.f84098f = tPUnderlineButton;
        this.f84099g = recyclerView;
        this.f84100h = textView;
        this.f84101i = textView2;
    }

    @NonNull
    public static o6 a(@NonNull View view) {
        int i10 = R.id.manager_tip_layout;
        View a10 = d.a(view, R.id.manager_tip_layout);
        if (a10 != null) {
            ek a11 = ek.a(a10);
            i10 = R.id.time_machine_btn;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.time_machine_btn);
            if (tPSingleLineItemView != null) {
                i10 = R.id.time_machine_card;
                MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.time_machine_card);
                if (materialCardView != null) {
                    i10 = R.id.time_machine_group;
                    Group group = (Group) d.a(view, R.id.time_machine_group);
                    if (group != null) {
                        i10 = R.id.time_machine_how_to_use_btn;
                        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.time_machine_how_to_use_btn);
                        if (tPUnderlineButton != null) {
                            i10 = R.id.time_machine_recycler_view;
                            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.time_machine_recycler_view);
                            if (recyclerView != null) {
                                i10 = R.id.usb_backup_text;
                                TextView textView = (TextView) d.a(view, R.id.usb_backup_text);
                                if (textView != null) {
                                    i10 = R.id.usb_time_machine_tips_tv;
                                    TextView textView2 = (TextView) d.a(view, R.id.usb_time_machine_tips_tv);
                                    if (textView2 != null) {
                                        return new o6((ConstraintLayout) view, a11, tPSingleLineItemView, materialCardView, group, tPUnderlineButton, recyclerView, textView, textView2);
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
    public static o6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_time_machine, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84093a;
    }
}

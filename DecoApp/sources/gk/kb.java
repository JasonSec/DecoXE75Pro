package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class kb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83178a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final NestedScrollView f83179b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Barrier f83180c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f83181d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f83182e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f83183f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPUnderlineButton f83184g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final MaterialCardView f83185h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f83186i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Button f83187j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Button f83188k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageButton f83189l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f83190m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextView f83191n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ViewStub f83192o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f83193p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final g f83194q;

    private kb(@NonNull ConstraintLayout constraintLayout, @NonNull NestedScrollView nestedScrollView, @NonNull Barrier barrier, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull MaterialCardView materialCardView2, @NonNull RecyclerView recyclerView2, @NonNull Button button, @NonNull Button button2, @NonNull ImageButton imageButton, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull ViewStub viewStub, @NonNull TextView textView3, @NonNull g gVar) {
        this.f83178a = constraintLayout;
        this.f83179b = nestedScrollView;
        this.f83180c = barrier;
        this.f83181d = materialCardView;
        this.f83182e = recyclerView;
        this.f83183f = textView;
        this.f83184g = tPUnderlineButton;
        this.f83185h = materialCardView2;
        this.f83186i = recyclerView2;
        this.f83187j = button;
        this.f83188k = button2;
        this.f83189l = imageButton;
        this.f83190m = textView2;
        this.f83191n = tPTextView;
        this.f83192o = viewStub;
        this.f83193p = textView3;
        this.f83194q = gVar;
    }

    @NonNull
    public static kb a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.alias_group;
        NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.alias_group);
        if (nestedScrollView != null) {
            i10 = R.id.barrier;
            Barrier barrier = (Barrier) d.a(view2, R.id.barrier);
            if (barrier != null) {
                i10 = R.id.device_list_cv;
                MaterialCardView materialCardView = (MaterialCardView) d.a(view2, R.id.device_list_cv);
                if (materialCardView != null) {
                    i10 = R.id.device_list_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.device_list_rv);
                    if (recyclerView != null) {
                        i10 = R.id.device_mac_tv;
                        TextView textView = (TextView) d.a(view2, R.id.device_mac_tv);
                        if (textView != null) {
                            i10 = R.id.identify_deco_tv;
                            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.identify_deco_tv);
                            if (tPUnderlineButton != null) {
                                i10 = R.id.location_cv;
                                MaterialCardView materialCardView2 = (MaterialCardView) d.a(view2, R.id.location_cv);
                                if (materialCardView2 != null) {
                                    i10 = R.id.location_rv;
                                    RecyclerView recyclerView2 = (RecyclerView) d.a(view2, R.id.location_rv);
                                    if (recyclerView2 != null) {
                                        i10 = R.id.multi_next_btn;
                                        Button button = (Button) d.a(view2, R.id.multi_next_btn);
                                        if (button != null) {
                                            i10 = R.id.multi_search_btn;
                                            Button button2 = (Button) d.a(view2, R.id.multi_search_btn);
                                            if (button2 != null) {
                                                i10 = R.id.next_btn;
                                                ImageButton imageButton = (ImageButton) d.a(view2, R.id.next_btn);
                                                if (imageButton != null) {
                                                    i10 = R.id.place_content_tv;
                                                    TextView textView2 = (TextView) d.a(view2, R.id.place_content_tv);
                                                    if (textView2 != null) {
                                                        i10 = R.id.place_title_tv;
                                                        TPTextView tPTextView = (TPTextView) d.a(view2, R.id.place_title_tv);
                                                        if (tPTextView != null) {
                                                            i10 = R.id.single_device_stub;
                                                            ViewStub viewStub = (ViewStub) d.a(view2, R.id.single_device_stub);
                                                            if (viewStub != null) {
                                                                i10 = R.id.tips_tv;
                                                                TextView textView3 = (TextView) d.a(view2, R.id.tips_tv);
                                                                if (textView3 != null) {
                                                                    i10 = R.id.toolbar;
                                                                    View a10 = d.a(view2, R.id.toolbar);
                                                                    if (a10 != null) {
                                                                        return new kb((ConstraintLayout) view2, nestedScrollView, barrier, materialCardView, recyclerView, textView, tPUnderlineButton, materialCardView2, recyclerView2, button, button2, imageButton, textView2, tPTextView, viewStub, textView3, g.a(a10));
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static kb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static kb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_onboarding_alias_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83178a;
    }
}

package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class s implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f48590a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f48591b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f48592c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f48593d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48594e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f48595f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f48596g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f48597h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextView f48598i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final RecyclerView f48599j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPListSectionView f48600k;

    private s(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPListSectionView tPListSectionView, @NonNull RecyclerView recyclerView, @NonNull TPTextView tPTextView, @NonNull RecyclerView recyclerView2, @NonNull TPListSectionView tPListSectionView2) {
        this.f48590a = nestedScrollView;
        this.f48591b = textView;
        this.f48592c = imageView;
        this.f48593d = tPConstraintCardView;
        this.f48594e = textView2;
        this.f48595f = textView3;
        this.f48596g = tPListSectionView;
        this.f48597h = recyclerView;
        this.f48598i = tPTextView;
        this.f48599j = recyclerView2;
        this.f48600k = tPListSectionView2;
    }

    @NonNull
    public static s a(@NonNull View view) {
        int i10 = c.C0337c.content_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.C0337c.create_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.C0337c.create_scene_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView != null) {
                    i10 = c.C0337c.scene_create_content;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.C0337c.scene_create_title;
                        TextView textView3 = (TextView) d.a(view, i10);
                        if (textView3 != null) {
                            i10 = c.C0337c.selected_scene_count_subtitle;
                            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, i10);
                            if (tPListSectionView != null) {
                                i10 = c.C0337c.selected_scene_rv;
                                RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                                if (recyclerView != null) {
                                    i10 = c.C0337c.title_tv;
                                    TPTextView tPTextView = (TPTextView) d.a(view, i10);
                                    if (tPTextView != null) {
                                        i10 = c.C0337c.unselected_scene_rv;
                                        RecyclerView recyclerView2 = (RecyclerView) d.a(view, i10);
                                        if (recyclerView2 != null) {
                                            i10 = c.C0337c.unselected_scene_subtitle;
                                            TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view, i10);
                                            if (tPListSectionView2 != null) {
                                                return new s((NestedScrollView) view, textView, imageView, tPConstraintCardView, textView2, textView3, tPListSectionView, recyclerView, tPTextView, recyclerView2, tPListSectionView2);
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
    public static s c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_scene_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f48590a;
    }
}

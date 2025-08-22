package com.tplink.apps.feature.security.norton.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/a;", "Landroidx/recyclerview/widget/RecyclerView$l;", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$x;", "state", "Lkotlin/d1;", "e", "Landroid/content/res/Resources;", "res", "", "j", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "", "b", "F", "spacingInDP", "<init>", "(Landroid/content/Context;F)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class a extends RecyclerView.l {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f39828a;

    /* renamed from: b  reason: collision with root package name */
    private final float f39829b;

    public a(@NotNull Context context, float f10) {
        f0.p(context, "context");
        this.f39828a = context;
        this.f39829b = f10;
    }

    public void e(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.x xVar) {
        f0.p(rect, "outRect");
        f0.p(view, "view");
        f0.p(recyclerView, "parent");
        f0.p(xVar, "state");
        int applyDimension = ((int) TypedValue.applyDimension(1, this.f39829b, this.f39828a.getResources().getDisplayMetrics())) / 2;
        Resources resources = view.getResources();
        f0.o(resources, "view.resources");
        boolean j10 = j(resources);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view) % 2;
        if (!j10) {
            if (childAdapterPosition != 0) {
                if (childAdapterPosition != 1) {
                    return;
                }
            }
            rect.right = applyDimension;
            return;
        } else if (childAdapterPosition != 0) {
            if (childAdapterPosition != 1) {
                return;
            }
            rect.right = applyDimension;
            return;
        }
        rect.left = applyDimension;
    }

    public final boolean j(@NotNull Resources resources) {
        f0.p(resources, "res");
        return resources.getConfiguration().getLayoutDirection() == 1;
    }
}

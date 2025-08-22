package fd;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lfd/a;", "Landroidx/recyclerview/widget/RecyclerView$a0;", "Landroid/widget/ImageView;", "I", "Landroid/widget/ImageView;", "S", "()Landroid/widget/ImageView;", "T", "(Landroid/widget/ImageView;)V", "imageView", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class a extends RecyclerView.a0 {
    @NotNull
    private ImageView I;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(@NotNull View view) {
        super(view);
        f0.p(view, "view");
        this.I = (ImageView) view;
    }

    @NotNull
    public final ImageView S() {
        return this.I;
    }

    public final void T(@NotNull ImageView imageView) {
        f0.p(imageView, "<set-?>");
        this.I = imageView;
    }
}

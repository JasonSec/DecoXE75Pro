package hd;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\t\b\u0016¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u000eJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0016\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lhd/b;", "Lhd/a;", "Landroid/view/View;", "view", "", "position", "Lkotlin/d1;", "transformPage", "c", "F", "mMinScale", "<init>", "()V", "minScale", "(F)V", "d", "a", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class b extends a {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f66169d = new a((u) null);

    /* renamed from: e  reason: collision with root package name */
    private static final float f66170e = 0.85f;

    /* renamed from: c  reason: collision with root package name */
    private float f66171c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lhd/b$a;", "", "", "DEFAULT_MIN_SCALE", "F", "<init>", "()V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public b() {
        this.f66171c = f66170e;
    }

    public b(float f10) {
        this.f66171c = f10;
    }

    public void transformPage(@NotNull View view, float f10) {
        float f11;
        float f12;
        f0.p(view, "view");
        int width = view.getWidth();
        view.setPivotY((float) (view.getHeight() / 2));
        view.setPivotX((float) (width / 2));
        if (f10 < -1.0f) {
            view.setScaleX(this.f66171c);
            view.setScaleY(this.f66171c);
            view.setPivotX((float) width);
        } else if (f10 <= 1.0f) {
            if (f10 < 0.0f) {
                float f13 = (float) 1;
                float f14 = this.f66171c;
                float f15 = ((f13 + f10) * (f13 - f14)) + f14;
                view.setScaleX(f15);
                view.setScaleY(f15);
                f12 = (float) width;
                f11 = ((-f10) * 0.5f) + 0.5f;
            } else {
                float f16 = (float) 1;
                float f17 = f16 - f10;
                float f18 = this.f66171c;
                float f19 = ((f16 - f18) * f17) + f18;
                view.setScaleX(f19);
                view.setScaleY(f19);
                f12 = (float) width;
                f11 = f17 * 0.5f;
            }
            view.setPivotX(f12 * f11);
        } else {
            view.setPivotX(0.0f);
            view.setScaleX(this.f66171c);
            view.setScaleY(this.f66171c);
        }
    }
}

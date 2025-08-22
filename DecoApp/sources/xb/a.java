package xb;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.libpag.PAGFile;
import org.libpag.PAGView;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lxb/a;", "", "<init>", "()V", "a", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final C0427a f52693a = new C0427a((u) null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0016\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0010"}, d2 = {"Lxb/a$a;", "", "", "fileName", "Lorg/libpag/PAGView;", "pagView", "Landroid/content/Context;", "context", "Lkotlin/d1;", "b", "Lorg/libpag/PAGFile;", "pagFile", "c", "a", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: xb.a$a  reason: collision with other inner class name */
    public static final class C0427a {
        private C0427a() {
        }

        public /* synthetic */ C0427a(u uVar) {
            this();
        }

        public final void a(@NotNull PAGView pAGView) {
            f0.p(pAGView, "pagView");
            pAGView.stop();
            pAGView.freeCache();
        }

        public final void b(@NotNull String str, @NotNull PAGView pAGView, @NotNull Context context) {
            f0.p(str, "fileName");
            f0.p(pAGView, "pagView");
            f0.p(context, "context");
            PAGFile Load = PAGFile.Load(context.getAssets(), str);
            pAGView.setRepeatCount(Integer.MAX_VALUE);
            pAGView.setComposition(Load);
            pAGView.play();
        }

        public final void c(@NotNull PAGFile pAGFile, @NotNull PAGView pAGView) {
            f0.p(pAGFile, "pagFile");
            f0.p(pAGView, "pagView");
            pAGView.setRepeatCount(Integer.MAX_VALUE);
            pAGView.setComposition(pAGFile);
            pAGView.play();
        }
    }
}

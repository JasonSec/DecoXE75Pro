package g7;

import android.os.Handler;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0006B\u0011\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0006\u0010\u0006\u001a\u00020\u0004R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\tR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lg7/b;", "Landroid/os/Handler;", "Landroid/os/Message;", "msg", "Lkotlin/d1;", "handleMessage", "a", "Ljava/lang/ref/WeakReference;", "Lg7/b$a;", "Ljava/lang/ref/WeakReference;", "listener", "", "b", "Z", "flagStop", "<init>", "(Lg7/b$a;)V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public final class b extends Handler {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<a> f33146a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f33147b;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lg7/b$a;", "", "Landroid/os/Message;", "msg", "Lkotlin/d1;", "handleMessage", "extensions_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void handleMessage(@Nullable Message message);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public b(@org.jetbrains.annotations.Nullable g7.b.a r2) {
        /*
            r1 = this;
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            kotlin.jvm.internal.f0.m(r0)
            r1.<init>(r0)
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.f33146a = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g7.b.<init>(g7.b$a):void");
    }

    public final void a() {
        this.f33147b = true;
    }

    public void handleMessage(@NotNull Message message) {
        a aVar;
        f0.p(message, NotificationCompat.f8188s0);
        if (!this.f33147b && (aVar = this.f33146a.get()) != null) {
            aVar.handleMessage(message);
        }
    }
}

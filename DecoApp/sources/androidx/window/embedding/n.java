package androidx.window.embedding;

import android.annotation.SuppressLint;
import androidx.window.core.ExperimentalWindowApi;
import androidx.window.embedding.l;
import androidx.window.extensions.embedding.SplitInfo;
import java.util.List;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@ExperimentalWindowApi
@SuppressLint({"NewApi"})
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Landroidx/window/embedding/n;", "Ljava/util/function/Consumer;", "", "Landroidx/window/extensions/embedding/SplitInfo;", "splitInfoList", "Lkotlin/d1;", "a", "Landroidx/window/embedding/l$a;", "Landroidx/window/embedding/l$a;", "callback", "Landroidx/window/embedding/i;", "b", "Landroidx/window/embedding/i;", "adapter", "<init>", "(Landroidx/window/embedding/l$a;Landroidx/window/embedding/i;)V", "window_release"}, k = 1, mv = {1, 6, 0})
public final class n implements Consumer<List<? extends SplitInfo>> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final l.a f15330a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final i f15331b;

    public n(@NotNull l.a aVar, @NotNull i iVar) {
        f0.p(aVar, "callback");
        f0.p(iVar, "adapter");
        this.f15330a = aVar;
        this.f15331b = iVar;
    }

    /* renamed from: a */
    public void accept(@NotNull List<? extends SplitInfo> list) {
        f0.p(list, "splitInfoList");
        this.f15330a.a(this.f15331b.i(list));
    }
}

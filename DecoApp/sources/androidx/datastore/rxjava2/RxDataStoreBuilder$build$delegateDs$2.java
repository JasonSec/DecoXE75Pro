package androidx.datastore.rxjava2;

import android.content.Context;
import gm.a;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n"}, d2 = {"", "T", "Ljava/io/File;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
final class RxDataStoreBuilder$build$delegateDs$2 extends Lambda implements a<File> {
    final /* synthetic */ RxDataStoreBuilder<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RxDataStoreBuilder$build$delegateDs$2(RxDataStoreBuilder<T> rxDataStoreBuilder) {
        super(0);
        this.this$0 = rxDataStoreBuilder;
    }

    @NotNull
    /* renamed from: a */
    public final File invoke() {
        Context a10 = this.this$0.f10971b;
        f0.m(a10);
        String b10 = this.this$0.f10972c;
        f0.m(b10);
        return androidx.datastore.a.a(a10, b10);
    }
}

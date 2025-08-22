package androidx.datastore.preferences.rxjava2;

import gm.a;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"Ljava/io/File;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
final class RxPreferenceDataStoreBuilder$build$delegate$1 extends Lambda implements a<File> {
    final /* synthetic */ Callable<File> $produceFile;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RxPreferenceDataStoreBuilder$build$delegate$1(Callable<File> callable) {
        super(0);
        this.$produceFile = callable;
    }

    @NotNull
    /* renamed from: a */
    public final File invoke() {
        File call = this.$produceFile.call();
        f0.o(call, "produceFile.call()");
        return call;
    }
}

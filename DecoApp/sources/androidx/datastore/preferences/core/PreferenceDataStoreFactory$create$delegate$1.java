package androidx.datastore.preferences.core;

import gm.a;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\n"}, d2 = {"Ljava/io/File;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
final class PreferenceDataStoreFactory$create$delegate$1 extends Lambda implements a<File> {
    final /* synthetic */ a<File> $produceFile;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PreferenceDataStoreFactory$create$delegate$1(a<? extends File> aVar) {
        super(0);
        this.$produceFile = aVar;
    }

    @NotNull
    /* renamed from: a */
    public final File invoke() {
        File invoke = this.$produceFile.invoke();
        String Y = FilesKt__UtilsKt.Y(invoke);
        d dVar = d.f10431a;
        if (f0.g(Y, dVar.c())) {
            return invoke;
        }
        throw new IllegalStateException(("File extension for file: " + invoke + " does not match required extension for Preferences file: " + dVar.c()).toString());
    }
}

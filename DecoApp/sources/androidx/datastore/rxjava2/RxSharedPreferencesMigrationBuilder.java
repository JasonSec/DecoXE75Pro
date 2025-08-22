package androidx.datastore.rxjava2;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.datastore.core.c;
import androidx.datastore.migrations.SharedPreferencesMigration;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.Arrays;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0006\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B%\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011R\u001e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Landroidx/datastore/rxjava2/RxSharedPreferencesMigrationBuilder;", "T", "", "", "", "keys", "c", "([Ljava/lang/String;)Landroidx/datastore/rxjava2/RxSharedPreferencesMigrationBuilder;", "Landroidx/datastore/core/c;", "b", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Ljava/lang/String;", "sharedPreferencesName", "Landroidx/datastore/rxjava2/c;", "Landroidx/datastore/rxjava2/c;", "rxSharedPreferencesMigration", "", "d", "Ljava/util/Set;", "keysToMigrate", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroidx/datastore/rxjava2/c;)V", "datastore-rxjava2_release"}, k = 1, mv = {1, 5, 1})
@SuppressLint({"TopLevelBuilder"})
public final class RxSharedPreferencesMigrationBuilder<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f10986a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f10987b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final c<T> f10988c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Set<String> f10989d;

    public RxSharedPreferencesMigrationBuilder(@NotNull Context context, @NotNull String str, @NotNull c<T> cVar) {
        f0.p(context, "context");
        f0.p(str, "sharedPreferencesName");
        f0.p(cVar, "rxSharedPreferencesMigration");
        this.f10986a = context;
        this.f10987b = str;
        this.f10988c = cVar;
    }

    @NotNull
    public final c<T> b() {
        Set<String> set = this.f10989d;
        if (set == null) {
            return new SharedPreferencesMigration(this.f10986a, this.f10987b, (Set) null, new RxSharedPreferencesMigrationBuilder$build$1(this, (kotlin.coroutines.c<? super RxSharedPreferencesMigrationBuilder$build$1>) null), new RxSharedPreferencesMigrationBuilder$build$2(this, (kotlin.coroutines.c<? super RxSharedPreferencesMigrationBuilder$build$2>) null), 4, (u) null);
        }
        Context context = this.f10986a;
        String str = this.f10987b;
        f0.m(set);
        return new SharedPreferencesMigration(context, str, set, new RxSharedPreferencesMigrationBuilder$build$3(this, (kotlin.coroutines.c<? super RxSharedPreferencesMigrationBuilder$build$3>) null), new RxSharedPreferencesMigrationBuilder$build$4(this, (kotlin.coroutines.c<? super RxSharedPreferencesMigrationBuilder$build$4>) null));
    }

    @NotNull
    public final RxSharedPreferencesMigrationBuilder<T> c(@NotNull String... strArr) {
        f0.p(strArr, UserMetadata.KEYDATA_FILENAME);
        this.f10989d = f1.u(Arrays.copyOf(strArr, strArr.length));
        return this;
    }
}

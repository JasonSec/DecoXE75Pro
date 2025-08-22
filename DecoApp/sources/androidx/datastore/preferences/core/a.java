package androidx.datastore.preferences.core;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0002\n\u0006B\t\b\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H¦\u0002J&\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H¦\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00010\tH&J\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u0000¨\u0006\u0010"}, d2 = {"Landroidx/datastore/preferences/core/a;", "", "T", "Landroidx/datastore/preferences/core/a$a;", "key", "", "b", "c", "(Landroidx/datastore/preferences/core/a$a;)Ljava/lang/Object;", "", "a", "Landroidx/datastore/preferences/core/MutablePreferences;", "d", "e", "<init>", "()V", "datastore-preferences-core"}, k = 1, mv = {1, 5, 1})
public abstract class a {

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0003\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\fH\u0016R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0014"}, d2 = {"Landroidx/datastore/preferences/core/a$a;", "T", "", "value", "Landroidx/datastore/preferences/core/a$b;", "b", "(Ljava/lang/Object;)Landroidx/datastore/preferences/core/a$b;", "other", "", "equals", "", "hashCode", "", "toString", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "name", "<init>", "(Ljava/lang/String;)V", "datastore-preferences-core"}, k = 1, mv = {1, 5, 1})
    /* renamed from: androidx.datastore.preferences.core.a$a  reason: collision with other inner class name */
    public static final class C0089a<T> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f10428a;

        public C0089a(@NotNull String str) {
            f0.p(str, "name");
            this.f10428a = str;
        }

        @NotNull
        public final String a() {
            return this.f10428a;
        }

        @NotNull
        public final b<T> b(T t10) {
            return new b<>(this, t10);
        }

        public boolean equals(@Nullable Object obj) {
            if (obj instanceof C0089a) {
                return f0.g(this.f10428a, ((C0089a) obj).f10428a);
            }
            return false;
        }

        public int hashCode() {
            return this.f10428a.hashCode();
        }

        @NotNull
        public String toString() {
            return this.f10428a;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\b\u0000\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0000X\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u001a\u0010\u000b\u001a\u00028\u00008\u0000X\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000e"}, d2 = {"Landroidx/datastore/preferences/core/a$b;", "T", "", "Landroidx/datastore/preferences/core/a$a;", "a", "Landroidx/datastore/preferences/core/a$a;", "()Landroidx/datastore/preferences/core/a$a;", "key", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "value", "<init>", "(Landroidx/datastore/preferences/core/a$a;Ljava/lang/Object;)V", "datastore-preferences-core"}, k = 1, mv = {1, 5, 1})
    public static final class b<T> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final C0089a<T> f10429a;

        /* renamed from: b  reason: collision with root package name */
        private final T f10430b;

        public b(@NotNull C0089a<T> aVar, T t10) {
            f0.p(aVar, "key");
            this.f10429a = aVar;
            this.f10430b = t10;
        }

        @NotNull
        public final C0089a<T> a() {
            return this.f10429a;
        }

        public final T b() {
            return this.f10430b;
        }
    }

    @NotNull
    public abstract Map<C0089a<?>, Object> a();

    public abstract <T> boolean b(@NotNull C0089a<T> aVar);

    @Nullable
    public abstract <T> T c(@NotNull C0089a<T> aVar);

    @NotNull
    public final MutablePreferences d() {
        return new MutablePreferences(u0.J0(a()), false);
    }

    @NotNull
    public final a e() {
        return new MutablePreferences(u0.J0(a()), true);
    }
}

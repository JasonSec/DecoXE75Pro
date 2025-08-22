package androidx.window.layout;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0003\u000b\u0007R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/window/layout/l;", "Landroidx/window/layout/g;", "", "a", "()Z", "isSeparating", "Landroidx/window/layout/l$a;", "c", "()Landroidx/window/layout/l$a;", "occlusionType", "Landroidx/window/layout/l$b;", "b", "()Landroidx/window/layout/l$b;", "orientation", "Landroidx/window/layout/l$c;", "getState", "()Landroidx/window/layout/l$c;", "state", "window_release"}, k = 1, mv = {1, 6, 0})
public interface l extends g {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \t2\u00020\u0001:\u0001\u0004B\u0011\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\n"}, d2 = {"Landroidx/window/layout/l$a;", "", "", "toString", "a", "Ljava/lang/String;", "description", "<init>", "(Ljava/lang/String;)V", "b", "window_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final C0147a f15422b = new C0147a((u) null);
        @NotNull
        @JvmField

        /* renamed from: c  reason: collision with root package name */
        public static final a f15423c = new a("NONE");
        @NotNull
        @JvmField

        /* renamed from: d  reason: collision with root package name */
        public static final a f15424d = new a("FULL");
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f15425a;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Landroidx/window/layout/l$a$a;", "", "Landroidx/window/layout/l$a;", "FULL", "Landroidx/window/layout/l$a;", "NONE", "<init>", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
        /* renamed from: androidx.window.layout.l$a$a  reason: collision with other inner class name */
        public static final class C0147a {
            private C0147a() {
            }

            public /* synthetic */ C0147a(u uVar) {
                this();
            }
        }

        private a(String str) {
            this.f15425a = str;
        }

        @NotNull
        public String toString() {
            return this.f15425a;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \t2\u00020\u0001:\u0001\u0004B\u0011\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\n"}, d2 = {"Landroidx/window/layout/l$b;", "", "", "toString", "a", "Ljava/lang/String;", "description", "<init>", "(Ljava/lang/String;)V", "b", "window_release"}, k = 1, mv = {1, 6, 0})
    public static final class b {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final a f15426b = new a((u) null);
        @NotNull
        @JvmField

        /* renamed from: c  reason: collision with root package name */
        public static final b f15427c = new b("VERTICAL");
        @NotNull
        @JvmField

        /* renamed from: d  reason: collision with root package name */
        public static final b f15428d = new b("HORIZONTAL");
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f15429a;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Landroidx/window/layout/l$b$a;", "", "Landroidx/window/layout/l$b;", "HORIZONTAL", "Landroidx/window/layout/l$b;", "VERTICAL", "<init>", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(u uVar) {
                this();
            }
        }

        private b(String str) {
            this.f15429a = str;
        }

        @NotNull
        public String toString() {
            return this.f15429a;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \t2\u00020\u0001:\u0001\u0004B\u0011\b\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\n"}, d2 = {"Landroidx/window/layout/l$c;", "", "", "toString", "a", "Ljava/lang/String;", "description", "<init>", "(Ljava/lang/String;)V", "b", "window_release"}, k = 1, mv = {1, 6, 0})
    public static final class c {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final a f15430b = new a((u) null);
        @NotNull
        @JvmField

        /* renamed from: c  reason: collision with root package name */
        public static final c f15431c = new c("FLAT");
        @NotNull
        @JvmField

        /* renamed from: d  reason: collision with root package name */
        public static final c f15432d = new c("HALF_OPENED");
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f15433a;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Landroidx/window/layout/l$c$a;", "", "Landroidx/window/layout/l$c;", "FLAT", "Landroidx/window/layout/l$c;", "HALF_OPENED", "<init>", "()V", "window_release"}, k = 1, mv = {1, 6, 0})
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(u uVar) {
                this();
            }
        }

        private c(String str) {
            this.f15433a = str;
        }

        @NotNull
        public String toString() {
            return this.f15433a;
        }
    }

    boolean a();

    @NotNull
    b b();

    @NotNull
    a c();

    @NotNull
    c getState();
}

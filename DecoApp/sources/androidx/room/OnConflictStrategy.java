package androidx.room;

import java.lang.annotation.RetentionPolicy;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Landroidx/room/OnConflictStrategy;", "", "Companion", "a", "room-common"}, k = 1, mv = {1, 7, 1})
@Retention(AnnotationRetention.BINARY)
@java.lang.annotation.Retention(RetentionPolicy.CLASS)
public @interface OnConflictStrategy {
    public static final int ABORT = 3;
    @NotNull
    public static final a Companion = a.f13833a;
    public static final int FAIL = 4;
    public static final int IGNORE = 5;
    public static final int NONE = 0;
    public static final int REPLACE = 1;
    public static final int ROLLBACK = 2;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u001a\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\f\n\u0004\b\b\u0010\u0004\u0012\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u001a\u0010\u0010\u001a\u00020\u00028\u0006XT¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u0012\u0004\b\u000f\u0010\nR\u0014\u0010\u0012\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004¨\u0006\u0014"}, d2 = {"Landroidx/room/OnConflictStrategy$a;", "", "", "b", "I", "NONE", "c", "REPLACE", "d", "getROLLBACK$annotations", "()V", "ROLLBACK", "e", "ABORT", "f", "getFAIL$annotations", "FAIL", "g", "IGNORE", "<init>", "room-common"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f13833a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final int f13834b = 0;

        /* renamed from: c  reason: collision with root package name */
        public static final int f13835c = 1;

        /* renamed from: d  reason: collision with root package name */
        public static final int f13836d = 2;

        /* renamed from: e  reason: collision with root package name */
        public static final int f13837e = 3;

        /* renamed from: f  reason: collision with root package name */
        public static final int f13838f = 4;

        /* renamed from: g  reason: collision with root package name */
        public static final int f13839g = 5;

        private a() {
        }

        @Deprecated(message = "Use ABORT instead.")
        public static /* synthetic */ void a() {
        }

        @Deprecated(message = "Use ABORT instead.")
        public static /* synthetic */ void b() {
        }
    }
}

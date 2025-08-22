package androidx.room;

import androidx.annotation.RequiresApi;
import java.lang.annotation.ElementType;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;
import org.jetbrains.annotations.NotNull;

@Target(allowedTargets = {AnnotationTarget.FIELD, AnnotationTarget.FUNCTION})
@Retention(AnnotationRetention.BINARY)
@java.lang.annotation.Target({ElementType.FIELD, ElementType.METHOD})
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0003\u000e\u000f\u0010B2\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002R\u0011\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0011\u0010\u0006\u001a\u00020\u00058\u0007¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\t\u001a\u00020\b8\u0006¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00058\u0007¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00028\u0006¢\u0006\u0006\u001a\u0004\b\f\u0010\u0004¨\u0006\u0011"}, d2 = {"Landroidx/room/ColumnInfo;", "", "", "name", "()Ljava/lang/String;", "", "typeAffinity", "()I", "", "index", "()Z", "collate", "defaultValue", "Companion", "Collate", "a", "SQLiteTypeAffinity", "room-common"}, k = 1, mv = {1, 7, 1})
@java.lang.annotation.Retention(RetentionPolicy.CLASS)
public @interface ColumnInfo {
    public static final int BINARY = 2;
    public static final int BLOB = 5;
    @NotNull
    public static final a Companion = a.f13802a;
    @NotNull
    public static final String INHERIT_FIELD_NAME = "[field-name]";
    public static final int INTEGER = 3;
    @RequiresApi(21)
    public static final int LOCALIZED = 5;
    public static final int NOCASE = 3;
    public static final int REAL = 4;
    public static final int RTRIM = 4;
    public static final int TEXT = 2;
    public static final int UNDEFINED = 1;
    @RequiresApi(21)
    public static final int UNICODE = 6;
    public static final int UNSPECIFIED = 1;
    @NotNull
    public static final String VALUE_UNSPECIFIED = "[value-unspecified]";

    @RequiresApi(21)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/room/ColumnInfo$Collate;", "", "room-common"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @Retention(AnnotationRetention.BINARY)
    @java.lang.annotation.Retention(RetentionPolicy.CLASS)
    public @interface Collate {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/room/ColumnInfo$SQLiteTypeAffinity;", "", "room-common"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @Retention(AnnotationRetention.BINARY)
    @java.lang.annotation.Retention(RetentionPolicy.CLASS)
    public @interface SQLiteTypeAffinity {
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001c\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\r\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0014\u0010\u000f\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\bR\u0014\u0010\u0011\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\bR\u0014\u0010\u0013\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\bR\u0014\u0010\u0015\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0014\u0010\bR\u0014\u0010\u0017\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0016\u0010\bR\u0014\u0010\u0019\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0018\u0010\bR\u0014\u0010\u001b\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u001a\u0010\bR\u0014\u0010\u001d\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u001c\u0010\bR\u0014\u0010\u001f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001e\u0010\u0004¨\u0006\""}, d2 = {"Landroidx/room/ColumnInfo$a;", "", "", "b", "Ljava/lang/String;", "INHERIT_FIELD_NAME", "", "c", "I", "UNDEFINED", "d", "TEXT", "e", "INTEGER", "f", "REAL", "g", "BLOB", "h", "UNSPECIFIED", "i", "BINARY", "j", "NOCASE", "k", "RTRIM", "l", "LOCALIZED", "m", "UNICODE", "n", "VALUE_UNSPECIFIED", "<init>", "()V", "room-common"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f13802a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f13803b = "[field-name]";

        /* renamed from: c  reason: collision with root package name */
        public static final int f13804c = 1;

        /* renamed from: d  reason: collision with root package name */
        public static final int f13805d = 2;

        /* renamed from: e  reason: collision with root package name */
        public static final int f13806e = 3;

        /* renamed from: f  reason: collision with root package name */
        public static final int f13807f = 4;

        /* renamed from: g  reason: collision with root package name */
        public static final int f13808g = 5;

        /* renamed from: h  reason: collision with root package name */
        public static final int f13809h = 1;

        /* renamed from: i  reason: collision with root package name */
        public static final int f13810i = 2;

        /* renamed from: j  reason: collision with root package name */
        public static final int f13811j = 3;

        /* renamed from: k  reason: collision with root package name */
        public static final int f13812k = 4;
        @RequiresApi(21)

        /* renamed from: l  reason: collision with root package name */
        public static final int f13813l = 5;
        @RequiresApi(21)

        /* renamed from: m  reason: collision with root package name */
        public static final int f13814m = 6;
        @NotNull

        /* renamed from: n  reason: collision with root package name */
        public static final String f13815n = "[value-unspecified]";

        private a() {
        }
    }

    @Collate
    int collate() default 1;

    String defaultValue() default "[value-unspecified]";

    boolean index() default false;

    String name() default "[field-name]";

    @SQLiteTypeAffinity
    int typeAffinity() default 1;
}

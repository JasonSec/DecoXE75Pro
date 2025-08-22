package androidx.room;

import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\u0010"}, d2 = {"Landroidx/room/FtsOptions;", "", "", "b", "Ljava/lang/String;", "TOKENIZER_SIMPLE", "c", "TOKENIZER_PORTER", "d", "TOKENIZER_ICU", "e", "TOKENIZER_UNICODE61", "<init>", "()V", "MatchInfo", "Order", "room-common"}, k = 1, mv = {1, 7, 1})
public final class FtsOptions {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final FtsOptions f13822a = new FtsOptions();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f13823b = "simple";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final String f13824c = "porter";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final String f13825d = "icu";
    @RequiresApi(21)
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final String f13826e = "unicode61";

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/room/FtsOptions$MatchInfo;", "", "(Ljava/lang/String;I)V", "FTS3", "FTS4", "room-common"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum MatchInfo {
        FTS3,
        FTS4
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/room/FtsOptions$Order;", "", "(Ljava/lang/String;I)V", "ASC", "DESC", "room-common"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Order {
        ASC,
        DESC
    }

    private FtsOptions() {
    }
}

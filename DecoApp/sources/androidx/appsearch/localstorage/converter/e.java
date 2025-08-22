package androidx.appsearch.localstorage.converter;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appsearch.app.SearchSpec;
import androidx.core.util.r;
import com.google.android.icing.proto.ScoringSpecProto;
import com.google.android.icing.proto.TermMatchType;
import com.google.android.icing.proto.d2;
import com.google.android.icing.proto.p1;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class e {
    private e() {
    }

    private static ScoringSpecProto.RankingStrategy.Code a(int i10) {
        switch (i10) {
            case 0:
                return ScoringSpecProto.RankingStrategy.Code.NONE;
            case 1:
                return ScoringSpecProto.RankingStrategy.Code.DOCUMENT_SCORE;
            case 2:
                return ScoringSpecProto.RankingStrategy.Code.CREATION_TIMESTAMP;
            case 3:
                return ScoringSpecProto.RankingStrategy.Code.RELEVANCE_SCORE;
            case 4:
                return ScoringSpecProto.RankingStrategy.Code.USAGE_TYPE1_COUNT;
            case 5:
                return ScoringSpecProto.RankingStrategy.Code.USAGE_TYPE1_LAST_USED_TIMESTAMP;
            case 6:
                return ScoringSpecProto.RankingStrategy.Code.USAGE_TYPE2_COUNT;
            case 7:
                return ScoringSpecProto.RankingStrategy.Code.USAGE_TYPE2_LAST_USED_TIMESTAMP;
            default:
                throw new IllegalArgumentException("Invalid result ranking strategy: " + i10);
        }
    }

    @NonNull
    public static p1 b(@NonNull SearchSpec searchSpec) {
        r.l(searchSpec);
        return (p1) p1.ta().v9(searchSpec.i()).y9(p1.e.G9().h9(searchSpec.l()).g9(searchSpec.m()).f9(searchSpec.e())).d9(g.a(searchSpec.g())).c();
    }

    @NonNull
    public static ScoringSpecProto c(@NonNull SearchSpec searchSpec) {
        r.l(searchSpec);
        ScoringSpecProto.b D9 = ScoringSpecProto.D9();
        int f10 = searchSpec.f();
        ScoringSpecProto.Order.Code forNumber = ScoringSpecProto.Order.Code.forNumber(f10);
        if (forNumber != null) {
            D9.e9(forNumber).f9(a(searchSpec.h()));
            return (ScoringSpecProto) D9.c();
        }
        throw new IllegalArgumentException("Invalid result ranking order: " + f10);
    }

    @NonNull
    public static d2 d(@NonNull SearchSpec searchSpec) {
        r.l(searchSpec);
        d2.b c92 = d2.Y9().d9(searchSpec.d()).c9(searchSpec.b());
        int n10 = searchSpec.n();
        TermMatchType.Code forNumber = TermMatchType.Code.forNumber(n10);
        if (forNumber == null || forNumber.equals(TermMatchType.Code.UNKNOWN)) {
            throw new IllegalArgumentException("Invalid term match type: " + n10);
        }
        c92.q9(forNumber);
        return (d2) c92.c();
    }
}

package kotlin.text;

import androidx.exifinterface.media.ExifInterface;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.ranges.l;

@Metadata(d1 = {"\u0000<\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002\u001a-\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0014\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\b\u001a\u001e\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002\u001a\u0016\u0010\u000f\u001a\u0004\u0018\u00010\r*\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002\u001a\f\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0002\u001a\u0014\u0010\u0014\u001a\u00020\u0011*\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¨\u0006\u0015"}, d2 = {"", "Lkotlin/text/g;", "", "k", "", "T", "value", "", "g", "Ljava/util/regex/Matcher;", "from", "", "input", "Lkotlin/text/k;", "f", "h", "Ljava/util/regex/MatchResult;", "Lkotlin/ranges/l;", "i", "groupIndex", "j", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
public final class RegexKt {
    /* access modifiers changed from: private */
    public static final k f(Matcher matcher, int i10, CharSequence charSequence) {
        if (!matcher.find(i10)) {
            return null;
        }
        return new MatcherMatchResult(matcher, charSequence);
    }

    private static final /* synthetic */ <T extends Enum<T> & g> Set<T> g(int i10) {
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        EnumSet<E> allOf = EnumSet.allOf(Enum.class);
        f0.o(allOf, "fromInt$lambda$1");
        f0.w();
        boolean unused = z.N0(allOf, new RegexKt$fromInt$1$1(i10));
        Set<T> unmodifiableSet = Collections.unmodifiableSet(allOf);
        f0.o(unmodifiableSet, "unmodifiableSet(EnumSet.…mask == it.value }\n    })");
        return unmodifiableSet;
    }

    /* access modifiers changed from: private */
    public static final k h(Matcher matcher, CharSequence charSequence) {
        if (!matcher.matches()) {
            return null;
        }
        return new MatcherMatchResult(matcher, charSequence);
    }

    /* access modifiers changed from: private */
    public static final l i(MatchResult matchResult) {
        return u.n2(matchResult.start(), matchResult.end());
    }

    /* access modifiers changed from: private */
    public static final l j(MatchResult matchResult, int i10) {
        return u.n2(matchResult.start(i10), matchResult.end(i10));
    }

    /* access modifiers changed from: private */
    public static final int k(Iterable<? extends g> iterable) {
        int i10 = 0;
        for (g value : iterable) {
            i10 |= value.getValue();
        }
        return i10;
    }
}

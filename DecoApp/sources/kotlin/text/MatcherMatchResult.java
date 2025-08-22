package kotlin.text;

import com.tplink.tpm5.component.more.voip.voicemail.view.VoiceSettingInputFragment;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.collections.b;
import kotlin.jvm.internal.f0;
import kotlin.ranges.l;
import kotlin.text.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\"J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0016R\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001a\u0010\u0010\u001a\u00020\u000b8\u0016X\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158BX\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198VX\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u00128VX\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00120\u00118VX\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u001f¨\u0006#"}, d2 = {"Lkotlin/text/MatcherMatchResult;", "Lkotlin/text/k;", "next", "Ljava/util/regex/Matcher;", "a", "Ljava/util/regex/Matcher;", "matcher", "", "b", "Ljava/lang/CharSequence;", "input", "Lkotlin/text/i;", "c", "Lkotlin/text/i;", "d", "()Lkotlin/text/i;", "groups", "", "", "Ljava/util/List;", "groupValues_", "Ljava/util/regex/MatchResult;", "f", "()Ljava/util/regex/MatchResult;", "matchResult", "Lkotlin/ranges/l;", "()Lkotlin/ranges/l;", "range", "getValue", "()Ljava/lang/String;", "value", "()Ljava/util/List;", "groupValues", "<init>", "(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
final class MatcherMatchResult implements k {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Matcher f92849a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final CharSequence f92850b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final i f92851c = new MatcherMatchResult$groups$1(this);
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private List<String> f92852d;

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0011\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002R\u0014\u0010\b\u001a\u00020\u00038VX\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"kotlin/text/MatcherMatchResult$a", "Lkotlin/collections/b;", "", "", "index", "get", "b", "()I", "size", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1})
    public static final class a extends b<String> {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MatcherMatchResult f92853b;

        a(MatcherMatchResult matcherMatchResult) {
            this.f92853b = matcherMatchResult;
        }

        public int b() {
            return this.f92853b.f().groupCount() + 1;
        }

        public /* bridge */ boolean c(String str) {
            return super.contains(str);
        }

        public final /* bridge */ boolean contains(Object obj) {
            if (!(obj instanceof String)) {
                return false;
            }
            return c((String) obj);
        }

        public /* bridge */ int d(String str) {
            return super.indexOf(str);
        }

        public /* bridge */ int f(String str) {
            return super.lastIndexOf(str);
        }

        @NotNull
        public String get(int i10) {
            String group = this.f92853b.f().group(i10);
            return group == null ? "" : group;
        }

        public final /* bridge */ int indexOf(Object obj) {
            if (!(obj instanceof String)) {
                return -1;
            }
            return d((String) obj);
        }

        public final /* bridge */ int lastIndexOf(Object obj) {
            if (!(obj instanceof String)) {
                return -1;
            }
            return f((String) obj);
        }
    }

    public MatcherMatchResult(@NotNull Matcher matcher, @NotNull CharSequence charSequence) {
        f0.p(matcher, "matcher");
        f0.p(charSequence, VoiceSettingInputFragment.f69184y2);
        this.f92849a = matcher;
        this.f92850b = charSequence;
    }

    /* access modifiers changed from: private */
    public final MatchResult f() {
        return this.f92849a;
    }

    @NotNull
    public k.b a() {
        return k.a.a(this);
    }

    @NotNull
    public List<String> b() {
        if (this.f92852d == null) {
            this.f92852d = new a(this);
        }
        List<String> list = this.f92852d;
        f0.m(list);
        return list;
    }

    @NotNull
    public l c() {
        return RegexKt.i(f());
    }

    @NotNull
    public i d() {
        return this.f92851c;
    }

    @NotNull
    public String getValue() {
        String group = f().group();
        f0.o(group, "matchResult.group()");
        return group;
    }

    @Nullable
    public k next() {
        int end = f().end() + (f().end() == f().start() ? 1 : 0);
        if (end > this.f92850b.length()) {
            return null;
        }
        Matcher matcher = this.f92849a.pattern().matcher(this.f92850b);
        f0.o(matcher, "matcher.pattern().matcher(input)");
        return RegexKt.f(matcher, end, this.f92850b);
    }
}

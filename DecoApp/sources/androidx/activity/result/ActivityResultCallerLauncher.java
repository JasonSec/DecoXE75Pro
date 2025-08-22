package androidx.activity.result;

import androidx.core.app.i;
import b.a;
import com.tplink.tpm5.component.more.voip.voicemail.view.VoiceSettingInputFragment;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B1\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b\u0012\u0006\u0010\u001a\u001a\u00028\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0004H\u0016J\u0014\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00010\u000bH\u0016R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001a\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R'\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00010\u000b8FX\u0002¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u0014¨\u0006 "}, d2 = {"Landroidx/activity/result/ActivityResultCallerLauncher;", "I", "O", "Landroidx/activity/result/g;", "Lkotlin/d1;", "input", "Landroidx/core/app/i;", "options", "i", "(Lkotlin/d1;Landroidx/core/app/i;)V", "d", "Lb/a;", "a", "Landroidx/activity/result/g;", "g", "()Landroidx/activity/result/g;", "launcher", "b", "Lb/a;", "e", "()Lb/a;", "callerContract", "c", "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "callerInput", "Lkotlin/p;", "h", "resultContract", "<init>", "(Landroidx/activity/result/g;Lb/a;Ljava/lang/Object;)V", "activity-ktx_release"}, k = 1, mv = {1, 7, 1})
public final class ActivityResultCallerLauncher<I, O> extends g<d1> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g<I> f119a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a<I, O> f120b;

    /* renamed from: c  reason: collision with root package name */
    private final I f121c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f122d = r.a(new ActivityResultCallerLauncher$resultContract$2(this));

    public ActivityResultCallerLauncher(@NotNull g<I> gVar, @NotNull a<I, O> aVar, I i10) {
        f0.p(gVar, "launcher");
        f0.p(aVar, "callerContract");
        this.f119a = gVar;
        this.f120b = aVar;
        this.f121c = i10;
    }

    @NotNull
    public a<d1, O> a() {
        return h();
    }

    public void d() {
        this.f119a.d();
    }

    @NotNull
    public final a<I, O> e() {
        return this.f120b;
    }

    public final I f() {
        return this.f121c;
    }

    @NotNull
    public final g<I> g() {
        return this.f119a;
    }

    @NotNull
    public final a<d1, O> h() {
        return (a) this.f122d.getValue();
    }

    /* renamed from: i */
    public void c(@NotNull d1 d1Var, @Nullable i iVar) {
        f0.p(d1Var, VoiceSettingInputFragment.f69184y2);
        this.f119a.c(this.f121c, iVar);
    }
}

package androidx.activity.result;

import android.content.Context;
import android.content.Intent;
import com.tplink.tpm5.component.more.voip.voicemail.view.VoiceSettingInputFragment;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000b\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"I", "O", "androidx/activity/result/ActivityResultCallerLauncher$resultContract$2$a", "a", "()Landroidx/activity/result/ActivityResultCallerLauncher$resultContract$2$a;"}, k = 3, mv = {1, 7, 1})
final class ActivityResultCallerLauncher$resultContract$2 extends Lambda implements gm.a<a> {
    final /* synthetic */ ActivityResultCallerLauncher<I, O> this$0;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/activity/result/ActivityResultCallerLauncher$resultContract$2$a", "Lb/a;", "Lkotlin/d1;", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", "d", "(Landroid/content/Context;Lkotlin/d1;)Landroid/content/Intent;", "", "resultCode", "intent", "c", "(ILandroid/content/Intent;)Ljava/lang/Object;", "activity-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends b.a<d1, O> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ActivityResultCallerLauncher<I, O> f123a;

        a(ActivityResultCallerLauncher<I, O> activityResultCallerLauncher) {
            this.f123a = activityResultCallerLauncher;
        }

        public O c(int i10, @Nullable Intent intent) {
            return this.f123a.e().c(i10, intent);
        }

        @NotNull
        /* renamed from: d */
        public Intent a(@NotNull Context context, @NotNull d1 d1Var) {
            f0.p(context, "context");
            f0.p(d1Var, VoiceSettingInputFragment.f69184y2);
            return this.f123a.e().a(context, this.f123a.f());
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ActivityResultCallerLauncher$resultContract$2(ActivityResultCallerLauncher<I, O> activityResultCallerLauncher) {
        super(0);
        this.this$0 = activityResultCallerLauncher;
    }

    @NotNull
    /* renamed from: a */
    public final a invoke() {
        return new a(this.this$0);
    }
}

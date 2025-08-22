package com.tplink.lib.networktoolsbox.common.utils.extend;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Checkable;
import android.widget.EditText;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager.widget.ViewPager;
import com.google.gson.Gson;
import com.tplink.base.util.g;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GAAllowStatus;
import ec.a;
import gm.l;
import gm.p;
import gm.q;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.channels.ActorKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001e\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001\u001a\n\u0010\u0007\u001a\u00020\u0004*\u00020\u0006\u001a\n\u0010\t\u001a\u00020\u0004*\u00020\b\u001a\n\u0010\n\u001a\u00020\u0004*\u00020\b\u001a\n\u0010\f\u001a\u00020\u0004*\u00020\u000b\u001a^\u0010\u0014\u001a\u00020\u0004*\u00020\r2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e2\"\b\u0002\u0010\u0012\u001a\u001c\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e\u001a\u0014\u0010\u0018\u001a\u00020\u0017*\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0001\u001a\u0014\u0010\u001a\u001a\u00020\u0019*\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0001\u001a\u0014\u0010\u001b\u001a\u00020\u0001*\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0001\u001a\u0012\u0010\u001d\u001a\u00020\u0004*\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0001\u001a\u001a\u0010 \u001a\u00020\u0004*\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u001e\u001a\u0012\u0010\"\u001a\u00020\u0004*\u00020!2\u0006\u0010\u0016\u001a\u00020\u0001\u001a\n\u0010#\u001a\u00020\u0004*\u00020\u001c\u001aA\u0010(\u001a\u00020\u0004\"\b\b\u0000\u0010$*\u00020\b*\u00028\u00002\b\b\u0002\u0010&\u001a\u00020%2\u0014\b\u0004\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u000eH\bø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a-\u0010,\u001a\u00020\u0004\"\b\b\u0000\u0010$*\u00020\b*\u00028\u00002\u0006\u0010+\u001a\u00020*2\b\b\u0002\u0010&\u001a\u00020%¢\u0006\u0004\b,\u0010-\u001a2\u00100\u001a\u00020\u0004*\u00020\b2\u001c\u0010'\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040.\u0012\u0006\u0012\u0004\u0018\u00010/0\u000eø\u0001\u0001¢\u0006\u0004\b0\u00101\u001a\u0015\u00103\u001a\u00020\u0017*\u00020\u00112\u0006\u00102\u001a\u00020\u0001H\b\u001a\u0015\u00104\u001a\u00020\u0011*\u00020\u00112\u0006\u00102\u001a\u00020\u0001H\b\u001a\u001c\u0010$\u001a\u00020\u0004*\u0002052\u0006\u00106\u001a\u00020\b2\b\b\u0002\u00107\u001a\u00020\u0001\u001a\u0014\u00109\u001a\u00020\u0004*\u00020\u000b2\b\u00108\u001a\u0004\u0018\u00010\u0017\u001a\u0017\u0010:\u001a\u00020\u0004*\u00020\b2\b\b\u0002\u00107\u001a\u00020\u0001H\b\u001a\u0017\u0010;\u001a\u00020\u0004*\u00020\b2\b\b\u0002\u00107\u001a\u00020\u0001H\b\u001a,\u0010>\u001a\u00020\u0004*\u00020\b2\b\b\u0002\u00107\u001a\u00020%2\u0010\b\n\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010<H\bø\u0001\u0000\u001a,\u0010?\u001a\u00020\u0004*\u00020\b2\b\b\u0002\u00107\u001a\u00020%2\u0010\b\n\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010<H\bø\u0001\u0000\u001a,\u0010@\u001a\u00020\u0004*\u00020\b2\b\b\u0002\u00107\u001a\u00020%2\u0010\b\n\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010<H\bø\u0001\u0000\u001a,\u0010A\u001a\u00020\u0004*\u00020\b2\b\b\u0002\u00107\u001a\u00020%2\u0010\b\n\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010<H\bø\u0001\u0000\u001aA\u0010D\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00052\u0016\u0010C\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010/0B\"\u0004\u0018\u00010/2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000<H\bø\u0001\u0000¢\u0006\u0004\bD\u0010E\u001a9\u0010J\u001a\u00020I*\u00020\u001c2\u0012\u0010F\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170B\"\u00020\u00172\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u00040\u000e¢\u0006\u0004\bJ\u0010K\u001a9\u0010N\u001a\u00020M*\u00020L2\u0012\u0010F\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170B\"\u00020\u00172\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u00040\u000e¢\u0006\u0004\bN\u0010O\u001a\u000e\u0010R\u001a\u00020\u00042\u0006\u0010Q\u001a\u00020P\u001a\n\u0010T\u001a\u00020P*\u00020S\u001a\n\u0010U\u001a\u00020\u0001*\u00020S\u001a\n\u0010V\u001a\u00020P*\u00020S\"2\u0010\\\u001a\u00020%\"\b\b\u0000\u0010$*\u00020\b*\u00028\u00002\u0006\u0010W\u001a\u00020%8F@FX\u000e¢\u0006\f\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[\u0002\u000b\n\u0005\b20\u0001\n\u0002\b\u0019¨\u0006]"}, d2 = {"Landroidx/recyclerview/widget/RecyclerView;", "", "sizeOneLine", "threshold", "Lkotlin/d1;", "R", "Landroid/app/Activity;", "G", "Landroid/view/View;", "H", "Y", "Landroid/widget/EditText;", "n", "Landroidx/viewpager/widget/ViewPager;", "Lkotlin/Function1;", "stateChange", "Lkotlin/Function3;", "", "scrolled", "selected", "P", "Landroidx/lifecycle/b;", "id", "", "E", "Landroid/graphics/drawable/Drawable;", "C", "B", "Landroidx/fragment/app/Fragment;", "L", "Landroid/os/Bundle;", "bundle", "M", "Landroidx/fragment/app/DialogFragment;", "K", "N", "T", "", "time", "block", "Z", "(Landroid/view/View;JLgm/l;)V", "Landroid/view/View$OnClickListener;", "onClickListener", "a0", "(Landroid/view/View;Landroid/view/View$OnClickListener;J)V", "Lkotlin/coroutines/c;", "", "W", "(Landroid/view/View;Lgm/l;)V", "numOfDec", "e0", "g", "Landroidx/core/widget/NestedScrollView;", "view", "duration", "text", "A", "u", "o", "Lkotlin/Function0;", "endBlock", "y", "s", "w", "q", "", "args", "O", "([Ljava/lang/Object;Lgm/a;)Ljava/lang/Object;", "permissions", "Lcom/github/florent37/runtimepermission/c;", "acceptedblock", "Lcom/tplink/lib/networktoolsbox/common/utils/extend/i;", "i", "(Landroidx/fragment/app/Fragment;[Ljava/lang/String;Lgm/l;)Lcom/tplink/lib/networktoolsbox/common/utils/extend/i;", "Landroidx/fragment/app/FragmentActivity;", "Lcom/github/florent37/runtimepermission/kotlin/b;", "h", "(Landroidx/fragment/app/FragmentActivity;[Ljava/lang/String;Lgm/l;)Lcom/github/florent37/runtimepermission/kotlin/b;", "", "allow", "f0", "Landroid/content/Context;", "J", "F", "I", "value", "D", "(Landroid/view/View;)J", "V", "(Landroid/view/View;J)V", "lastClickTime", "libNetworkToolsBox_release"}, k = 2, mv = {1, 7, 1})
public final class ExtensionKt {

    /* renamed from: a  reason: collision with root package name */
    private static sb.c f54069a;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/lib/networktoolsbox/common/utils/extend/ExtensionKt$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lkotlin/d1;", "onAnimationStart", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ gm.a<d1> f54070a;

        public a(gm.a<d1> aVar) {
            this.f54070a = aVar;
        }

        public void onAnimationCancel(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            f0.p(animator, "animation");
            gm.a<d1> aVar = this.f54070a;
            if (aVar != null) {
                aVar.invoke();
            }
        }

        public void onAnimationRepeat(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }

        public void onAnimationStart(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/lib/networktoolsbox/common/utils/extend/ExtensionKt$b", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lkotlin/d1;", "onAnimationStart", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ gm.a<d1> f54073a;

        public b(gm.a<d1> aVar) {
            this.f54073a = aVar;
        }

        public void onAnimationCancel(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            f0.p(animator, "animation");
            gm.a<d1> aVar = this.f54073a;
            if (aVar != null) {
                aVar.invoke();
            }
        }

        public void onAnimationRepeat(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }

        public void onAnimationStart(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/lib/networktoolsbox/common/utils/extend/ExtensionKt$c", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lkotlin/d1;", "onAnimationStart", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ gm.a<d1> f54074a;

        public c(gm.a<d1> aVar) {
            this.f54074a = aVar;
        }

        public void onAnimationCancel(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            f0.p(animator, "animation");
            gm.a<d1> aVar = this.f54074a;
            if (aVar != null) {
                aVar.invoke();
            }
        }

        public void onAnimationRepeat(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }

        public void onAnimationStart(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/lib/networktoolsbox/common/utils/extend/ExtensionKt$d", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "Lkotlin/d1;", "onAnimationStart", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ gm.a<d1> f54075a;

        public d(gm.a<d1> aVar) {
            this.f54075a = aVar;
        }

        public void onAnimationCancel(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }

        public void onAnimationEnd(@NotNull Animator animator) {
            f0.p(animator, "animation");
            gm.a<d1> aVar = this.f54075a;
            if (aVar != null) {
                aVar.invoke();
            }
        }

        public void onAnimationRepeat(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }

        public void onAnimationStart(@NotNull Animator animator) {
            f0.p(animator, "animation");
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J \u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/lib/networktoolsbox/common/utils/extend/ExtensionKt$e", "Landroidx/viewpager/widget/ViewPager$i;", "", "state", "Lkotlin/d1;", "c", "position", "", "positionOffset", "positionOffsetPixels", "b", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements ViewPager.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l<Integer, d1> f54076a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ q<Integer, Float, Integer, d1> f54077b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ l<Integer, d1> f54078c;

        e(l<? super Integer, d1> lVar, q<? super Integer, ? super Float, ? super Integer, d1> qVar, l<? super Integer, d1> lVar2) {
            this.f54076a = lVar;
            this.f54077b = qVar;
            this.f54078c = lVar2;
        }

        public void a(int i10) {
            l<Integer, d1> lVar = this.f54078c;
            if (lVar != null) {
                lVar.invoke(Integer.valueOf(i10));
            }
        }

        public void b(int i10, float f10, int i11) {
            q<Integer, Float, Integer, d1> qVar = this.f54077b;
            if (qVar != null) {
                qVar.invoke(Integer.valueOf(i10), Float.valueOf(f10), Integer.valueOf(i11));
            }
        }

        public void c(int i10) {
            l<Integer, d1> lVar = this.f54076a;
            if (lVar != null) {
                lVar.invoke(Integer.valueOf(i10));
            }
        }
    }

    public static final void A(@NotNull EditText editText, @Nullable String str) {
        f0.p(editText, "<this>");
        editText.setText(str);
        Editable text = editText.getText();
        if (text != null) {
            editText.setSelection(text.length());
        }
    }

    public static final int B(@NotNull androidx.lifecycle.b bVar, @ColorRes int i10) {
        f0.p(bVar, "<this>");
        return bVar.getApplication().getColor(i10);
    }

    @NotNull
    public static final Drawable C(@NotNull androidx.lifecycle.b bVar, @DrawableRes int i10) {
        f0.p(bVar, "<this>");
        Drawable drawable = bVar.getApplication().getResources().getDrawable(i10);
        f0.o(drawable, "getApplication<Applicati…resources.getDrawable(id)");
        return drawable;
    }

    public static final <T extends View> long D(@NotNull T t10) {
        f0.p(t10, "<this>");
        Object tag = t10.getTag(1766613352);
        Long l10 = tag instanceof Long ? (Long) tag : null;
        if (l10 != null) {
            return l10.longValue();
        }
        return 0;
    }

    @NotNull
    public static final String E(@NotNull androidx.lifecycle.b bVar, @StringRes int i10) {
        f0.p(bVar, "<this>");
        String string = bVar.getApplication().getString(i10);
        f0.o(string, "getApplication<Application>().getString(id)");
        return string;
    }

    public static final int F(@NotNull Context context) {
        f0.p(context, "<this>");
        return context.getResources().getConfiguration().uiMode & 48;
    }

    public static final void G(@NotNull Activity activity) {
        f0.p(activity, "<this>");
        Object systemService = activity.getSystemService("input_method");
        IBinder iBinder = null;
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            View currentFocus = activity.getCurrentFocus();
            if (currentFocus != null) {
                iBinder = currentFocus.getWindowToken();
            }
            inputMethodManager.hideSoftInputFromWindow(iBinder, 0);
        }
    }

    public static final void H(@NotNull View view) {
        f0.p(view, "<this>");
        Object systemService = view.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static final boolean I(@NotNull Context context) {
        f0.p(context, "<this>");
        return F(context) == 32;
    }

    public static final boolean J(@NotNull Context context) {
        f0.p(context, "<this>");
        boolean z10 = (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        String property = System.getProperty("ro.build.characteristics", "default");
        Object systemService = context.getSystemService("window");
        f0.n(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return z10 || (property != null && u.K1(property, "tablet", true)) || Math.sqrt(Math.pow((double) (((float) displayMetrics.widthPixels) / displayMetrics.xdpi), 2.0d) + Math.pow((double) (((float) displayMetrics.heightPixels) / displayMetrics.ydpi), 2.0d)) >= 7.0d;
    }

    public static final void K(@NotNull DialogFragment dialogFragment, int i10) {
        NavDestination I;
        f0.p(dialogFragment, "<this>");
        NavController d10 = NavHostFragment.f12612f.d(dialogFragment);
        if (d10 != null && (I = d10.I()) != null && I.p(i10) != null) {
            d10.V(i10);
        }
    }

    public static final void L(@NotNull Fragment fragment, int i10) {
        NavDestination I;
        f0.p(fragment, "<this>");
        NavController d10 = NavHostFragment.f12612f.d(fragment);
        if (d10 != null && (I = d10.I()) != null && I.p(i10) != null) {
            d10.V(i10);
        }
    }

    public static final void M(@NotNull Fragment fragment, int i10, @NotNull Bundle bundle) {
        NavDestination I;
        f0.p(fragment, "<this>");
        f0.p(bundle, "bundle");
        NavController d10 = NavHostFragment.f12612f.d(fragment);
        if (d10 != null && (I = d10.I()) != null && I.p(i10) != null) {
            d10.W(i10, bundle);
        }
    }

    public static final void N(@NotNull Fragment fragment) {
        f0.p(fragment, "<this>");
        NavHostFragment.f12612f.d(fragment).s0();
    }

    @Nullable
    public static final <R> R O(@NotNull Object[] objArr, @NotNull gm.a<? extends R> aVar) {
        f0.p(objArr, "args");
        f0.p(aVar, "block");
        if (ArraysKt___ArraysKt.ub(objArr).size() == objArr.length) {
            return aVar.invoke();
        }
        return null;
    }

    public static final void P(@NotNull ViewPager viewPager, @Nullable l<? super Integer, d1> lVar, @Nullable q<? super Integer, ? super Float, ? super Integer, d1> qVar, @Nullable l<? super Integer, d1> lVar2) {
        f0.p(viewPager, "<this>");
        viewPager.c(new e(lVar, qVar, lVar2));
    }

    public static /* synthetic */ void Q(ViewPager viewPager, l lVar, q qVar, l lVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = null;
        }
        if ((i10 & 2) != 0) {
            qVar = null;
        }
        if ((i10 & 4) != 0) {
            lVar2 = null;
        }
        P(viewPager, lVar, qVar, lVar2);
    }

    public static final void R(@NotNull RecyclerView recyclerView, int i10, int i11) {
        GlobalScope globalScope;
        MainCoroutineDispatcher main;
        CoroutineStart coroutineStart;
        p extensionKt$scrollToTop$3$1;
        f0.p(recyclerView, "<this>");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            if (findFirstCompletelyVisibleItemPosition != 0) {
                linearLayoutManager.scrollToPositionWithOffset(Math.min(findFirstCompletelyVisibleItemPosition, i11), 0);
                globalScope = GlobalScope.INSTANCE;
                main = Dispatchers.getMain();
                coroutineStart = null;
                extensionKt$scrollToTop$3$1 = new ExtensionKt$scrollToTop$1$1(layoutManager, recyclerView, (kotlin.coroutines.c<? super ExtensionKt$scrollToTop$1$1>) null);
            } else {
                return;
            }
        } else if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            int findFirstCompletelyVisibleItemPosition2 = gridLayoutManager.findFirstCompletelyVisibleItemPosition();
            if (findFirstCompletelyVisibleItemPosition2 != 0) {
                gridLayoutManager.scrollToPositionWithOffset(Math.min(findFirstCompletelyVisibleItemPosition2, i11), 0);
                globalScope = GlobalScope.INSTANCE;
                main = Dispatchers.getMain();
                coroutineStart = null;
                extensionKt$scrollToTop$3$1 = new ExtensionKt$scrollToTop$2$1(layoutManager, recyclerView, (kotlin.coroutines.c<? super ExtensionKt$scrollToTop$2$1>) null);
            } else {
                return;
            }
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int[] iArr = new int[i10];
            staggeredGridLayoutManager.x(iArr);
            int i12 = iArr[0];
            if (i12 != 0) {
                staggeredGridLayoutManager.scrollToPositionWithOffset(Math.min(i12, i11), 0);
                globalScope = GlobalScope.INSTANCE;
                main = Dispatchers.getMain();
                coroutineStart = null;
                extensionKt$scrollToTop$3$1 = new ExtensionKt$scrollToTop$3$1(layoutManager, recyclerView, (kotlin.coroutines.c<? super ExtensionKt$scrollToTop$3$1>) null);
            } else {
                return;
            }
        } else {
            return;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(globalScope, main, coroutineStart, extensionKt$scrollToTop$3$1, 2, (Object) null);
    }

    public static /* synthetic */ void S(RecyclerView recyclerView, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 2;
        }
        if ((i12 & 2) != 0) {
            i11 = 10;
        }
        R(recyclerView, i10, i11);
    }

    public static final void T(@NotNull NestedScrollView nestedScrollView, @NotNull View view, int i10) {
        f0.p(nestedScrollView, "<this>");
        f0.p(view, "view");
        int c10 = g.c();
        int[] iArr = new int[2];
        nestedScrollView.getLocationOnScreen(iArr);
        int i11 = iArr[1];
        int bottom = nestedScrollView.getChildAt(0).getBottom();
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int i12 = iArr2[0];
        int top = view.getTop();
        int i13 = bottom - (c10 - i11);
        if (top <= i13) {
            nestedScrollView.Q(i12, top, i10);
        } else {
            nestedScrollView.Q(i12, i13 + 500, i10);
        }
    }

    public static /* synthetic */ void U(NestedScrollView nestedScrollView, View view, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 1000;
        }
        T(nestedScrollView, view, i10);
    }

    public static final <T extends View> void V(@NotNull T t10, long j10) {
        f0.p(t10, "<this>");
        t10.setTag(1766613352, Long.valueOf(j10));
    }

    public static final void W(@NotNull View view, @NotNull l<? super kotlin.coroutines.c<? super d1>, ? extends Object> lVar) {
        f0.p(view, "<this>");
        f0.p(lVar, "block");
        view.setOnClickListener(new c(ActorKt.actor$default(GlobalScope.INSTANCE, (CoroutineContext) null, 0, (CoroutineStart) null, (l) null, new ExtensionKt$setOnceClick$action$1(lVar, (kotlin.coroutines.c<? super ExtensionKt$setOnceClick$action$1>) null), 15, (Object) null)));
    }

    /* access modifiers changed from: private */
    public static final void X(SendChannel sendChannel, View view) {
        if (f54069a == null) {
            f54069a = new sb.c();
        }
        if (!f54069a.b(sb.d.b("com/tplink/lib/networktoolsbox/common/utils/extend/ExtensionKt", "setOnceClick$lambda$10", new Object[]{view}))) {
            f0.p(sendChannel, "$action");
            ChannelResult.m45isSuccessimpl(sendChannel.m57trySendJP2dKIU(d1.f92397a));
        }
    }

    public static final void Y(@NotNull View view) {
        f0.p(view, "<this>");
        Object systemService = view.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(view, 2);
        }
    }

    public static final <T extends View> void Z(@NotNull T t10, long j10, @NotNull l<? super T, d1> lVar) {
        f0.p(t10, "<this>");
        f0.p(lVar, "block");
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - D(t10) > j10 || (t10 instanceof Checkable)) {
            V(t10, currentTimeMillis);
            lVar.invoke(t10);
        }
    }

    public static final <T extends View> void a0(@NotNull T t10, @NotNull View.OnClickListener onClickListener, long j10) {
        f0.p(t10, "<this>");
        f0.p(onClickListener, "onClickListener");
        t10.setOnClickListener(new b(t10, j10, onClickListener));
    }

    public static /* synthetic */ void b0(View view, long j10, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 800;
        }
        f0.p(view, "<this>");
        f0.p(lVar, "block");
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - D(view) > j10 || (view instanceof Checkable)) {
            V(view, currentTimeMillis);
            lVar.invoke(view);
        }
    }

    public static /* synthetic */ void c0(View view, View.OnClickListener onClickListener, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 800;
        }
        a0(view, onClickListener, j10);
    }

    /* access modifiers changed from: private */
    public static final void d0(View view, long j10, View.OnClickListener onClickListener, View view2) {
        if (f54069a == null) {
            f54069a = new sb.c();
        }
        if (!f54069a.b(sb.d.b("com/tplink/lib/networktoolsbox/common/utils/extend/ExtensionKt", "singleClick$lambda$9", new Object[]{view2}))) {
            f0.p(view, "$this_singleClick");
            f0.p(onClickListener, "$onClickListener");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - D(view) > j10 || (view instanceof Checkable)) {
                V(view, currentTimeMillis);
                onClickListener.onClick(view);
            }
        }
    }

    @NotNull
    public static final String e0(float f10, int i10) {
        return i10 < 0 ? String.valueOf(f10) : String.valueOf(new BigDecimal((double) f10).setScale(i10, 4).floatValue());
    }

    public static final void f0(boolean z10) {
        if (!NetworkToolsBox.Companion.d()) {
            sk.c.k().v(a.b.f66012r, a.C0487a.f65970m0, new Gson().z(new GAAllowStatus(z10)));
        }
    }

    public static final float g(float f10, int i10) {
        return new BigDecimal((double) f10).setScale(i10, 4).floatValue();
    }

    @NotNull
    public static final com.github.florent37.runtimepermission.kotlin.b h(@NotNull FragmentActivity fragmentActivity, @NotNull String[] strArr, @NotNull l<? super com.github.florent37.runtimepermission.c, d1> lVar) {
        f0.p(fragmentActivity, "<this>");
        f0.p(strArr, "permissions");
        f0.p(lVar, "acceptedblock");
        com.github.florent37.runtimepermission.e k10 = com.github.florent37.runtimepermission.e.h(fragmentActivity, new String[0]).r(ArraysKt___ArraysKt.kz(strArr)).k(new d(lVar));
        f0.o(k10, "askPermission(this)\n    …onAccepted(acceptedblock)");
        com.github.florent37.runtimepermission.kotlin.b bVar = new com.github.florent37.runtimepermission.kotlin.b(k10);
        bVar.a().k(new e());
        bVar.b(ExtensionKt$askPermission$4.f54072a);
        return bVar;
    }

    @NotNull
    public static final i i(@NotNull Fragment fragment, @NotNull String[] strArr, @NotNull l<? super com.github.florent37.runtimepermission.c, d1> lVar) {
        f0.p(fragment, "<this>");
        f0.p(strArr, "permissions");
        f0.p(lVar, "acceptedblock");
        i iVar = new i(com.github.florent37.runtimepermission.e.h(fragment.getActivity(), new String[0]).r(ArraysKt___ArraysKt.kz(strArr)).k(new f(lVar)));
        com.github.florent37.runtimepermission.e b10 = iVar.b();
        if (b10 != null) {
            b10.k(new g());
        }
        iVar.c(ExtensionKt$askPermission$2.f54071a);
        return iVar;
    }

    /* access modifiers changed from: private */
    public static final void j(l lVar, com.github.florent37.runtimepermission.c cVar) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(cVar);
    }

    /* access modifiers changed from: private */
    public static final void k(com.github.florent37.runtimepermission.c cVar) {
        f0(cVar.i());
    }

    /* access modifiers changed from: private */
    public static final void l(l lVar, com.github.florent37.runtimepermission.c cVar) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(cVar);
    }

    /* access modifiers changed from: private */
    public static final void m(com.github.florent37.runtimepermission.c cVar) {
        f0(cVar.i());
    }

    public static final void n(@NotNull EditText editText) {
        f0.p(editText, "<this>");
        editText.setText("");
    }

    public static final void o(@NotNull View view, int i10) {
        f0.p(view, "<this>");
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{0.0f, 0.3f, 1.0f});
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleX", new float[]{0.0f, 0.3f, 1.0f});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleY", new float[]{0.0f, 0.3f, 1.0f});
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3);
        animatorSet.start();
    }

    public static /* synthetic */ void p(View view, int i10, int i11, Object obj) {
        f0.p(view, "<this>");
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{0.0f, 0.3f, 1.0f});
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleX", new float[]{0.0f, 0.3f, 1.0f});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleY", new float[]{0.0f, 0.3f, 1.0f});
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3);
        animatorSet.start();
    }

    public static final void q(@NotNull View view, long j10, @Nullable gm.a<d1> aVar) {
        f0.p(view, "<this>");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{1.0f, 1.0f});
        ViewParent parent = view.getParent();
        f0.n(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "translationY", new float[]{(float) ((ViewGroup) parent).getHeight(), 0.0f});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleX", new float[]{1.2f, 1.1f, 1.0f});
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, "scaleY", new float[]{1.2f, 1.1f, 1.0f});
        animatorSet.setDuration(j10);
        animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3).with(ofFloat4);
        animatorSet.start();
        animatorSet.addListener(new a(aVar));
    }

    public static /* synthetic */ void r(View view, long j10, gm.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 500;
        }
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        f0.p(view, "<this>");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{1.0f, 1.0f});
        ViewParent parent = view.getParent();
        f0.n(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "translationY", new float[]{(float) ((ViewGroup) parent).getHeight(), 0.0f});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleX", new float[]{1.2f, 1.1f, 1.0f});
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, "scaleY", new float[]{1.2f, 1.1f, 1.0f});
        animatorSet.setDuration(j10);
        animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3).with(ofFloat4);
        animatorSet.start();
        animatorSet.addListener(new a(aVar));
    }

    public static final void s(@NotNull View view, long j10, @Nullable gm.a<d1> aVar) {
        f0.p(view, "<this>");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "translationX", new float[]{view.getX(), 0.0f});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleX", new float[]{0.0f, 0.3f, 1.0f});
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, "scaleY", new float[]{0.0f, 0.3f, 1.0f});
        animatorSet.setDuration(j10);
        animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3).with(ofFloat4);
        animatorSet.start();
        animatorSet.addListener(new b(aVar));
    }

    public static /* synthetic */ void t(View view, long j10, gm.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 500;
        }
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        f0.p(view, "<this>");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "translationX", new float[]{view.getX(), 0.0f});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleX", new float[]{0.0f, 0.3f, 1.0f});
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, "scaleY", new float[]{0.0f, 0.3f, 1.0f});
        animatorSet.setDuration(j10);
        animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3).with(ofFloat4);
        animatorSet.start();
        animatorSet.addListener(new b(aVar));
    }

    public static final void u(@NotNull View view, int i10) {
        f0.p(view, "<this>");
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{1.0f, 0.3f, 0.0f});
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleX", new float[]{1.0f, 0.3f, 0.0f});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleY", new float[]{1.0f, 0.3f, 0.0f});
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3);
        animatorSet.start();
    }

    public static /* synthetic */ void v(View view, int i10, int i11, Object obj) {
        f0.p(view, "<this>");
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{1.0f, 0.3f, 0.0f});
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleX", new float[]{1.0f, 0.3f, 0.0f});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleY", new float[]{1.0f, 0.3f, 0.0f});
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3);
        animatorSet.start();
    }

    public static final void w(@NotNull View view, long j10, @Nullable gm.a<d1> aVar) {
        f0.p(view, "<this>");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{1.0f, 1.0f});
        ViewParent parent = view.getParent();
        f0.n(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "translationY", new float[]{0.0f, (float) ((ViewGroup) parent).getHeight()});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleX", new float[]{1.0f, 1.1f, 1.2f});
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, "scaleY", new float[]{1.0f, 1.1f, 1.2f});
        animatorSet.setDuration(j10);
        animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3).with(ofFloat4);
        animatorSet.start();
        animatorSet.addListener(new c(aVar));
    }

    public static /* synthetic */ void x(View view, long j10, gm.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 500;
        }
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        f0.p(view, "<this>");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{1.0f, 1.0f});
        ViewParent parent = view.getParent();
        f0.n(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "translationY", new float[]{0.0f, (float) ((ViewGroup) parent).getHeight()});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleX", new float[]{1.0f, 1.1f, 1.2f});
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, "scaleY", new float[]{1.0f, 1.1f, 1.2f});
        animatorSet.setDuration(j10);
        animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3).with(ofFloat4);
        animatorSet.start();
        animatorSet.addListener(new c(aVar));
    }

    public static final void y(@NotNull View view, long j10, @Nullable gm.a<d1> aVar) {
        f0.p(view, "<this>");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{1.0f, 0.0f});
        ViewParent parent = view.getParent();
        f0.n(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "translationX", new float[]{0.0f, (float) ((ViewGroup) parent).getWidth()});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleX", new float[]{1.0f, 0.3f, 0.0f});
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, "scaleY", new float[]{1.0f, 0.3f, 0.0f});
        animatorSet.setDuration(j10);
        animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3).with(ofFloat4);
        animatorSet.start();
        animatorSet.addListener(new d(aVar));
    }

    public static /* synthetic */ void z(View view, long j10, gm.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 500;
        }
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        f0.p(view, "<this>");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{1.0f, 0.0f});
        ViewParent parent = view.getParent();
        f0.n(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "translationX", new float[]{0.0f, (float) ((ViewGroup) parent).getWidth()});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(view, "scaleX", new float[]{1.0f, 0.3f, 0.0f});
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(view, "scaleY", new float[]{1.0f, 0.3f, 0.0f});
        animatorSet.setDuration(j10);
        animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3).with(ofFloat4);
        animatorSet.start();
        animatorSet.addListener(new d(aVar));
    }
}

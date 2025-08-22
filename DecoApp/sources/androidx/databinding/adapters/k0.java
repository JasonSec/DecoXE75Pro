package androidx.databinding.adapters;

import android.animation.LayoutTransition;
import android.annotation.TargetApi;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;

@BindingMethods({@BindingMethod(attribute = "android:alwaysDrawnWithCache", method = "setAlwaysDrawnWithCacheEnabled", type = ViewGroup.class), @BindingMethod(attribute = "android:animationCache", method = "setAnimationCacheEnabled", type = ViewGroup.class), @BindingMethod(attribute = "android:splitMotionEvents", method = "setMotionEventSplittingEnabled", type = ViewGroup.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class k0 {

    class a implements ViewGroup.OnHierarchyChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f10285a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g f10286b;

        a(f fVar, g gVar) {
            this.f10285a = fVar;
            this.f10286b = gVar;
        }

        public void onChildViewAdded(View view, View view2) {
            f fVar = this.f10285a;
            if (fVar != null) {
                fVar.onChildViewAdded(view, view2);
            }
        }

        public void onChildViewRemoved(View view, View view2) {
            g gVar = this.f10286b;
            if (gVar != null) {
                gVar.onChildViewRemoved(view, view2);
            }
        }
    }

    class b implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f10287a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f10288b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ d f10289c;

        b(e eVar, c cVar, d dVar) {
            this.f10287a = eVar;
            this.f10288b = cVar;
            this.f10289c = dVar;
        }

        public void onAnimationEnd(Animation animation) {
            c cVar = this.f10288b;
            if (cVar != null) {
                cVar.onAnimationEnd(animation);
            }
        }

        public void onAnimationRepeat(Animation animation) {
            d dVar = this.f10289c;
            if (dVar != null) {
                dVar.onAnimationRepeat(animation);
            }
        }

        public void onAnimationStart(Animation animation) {
            e eVar = this.f10287a;
            if (eVar != null) {
                eVar.onAnimationStart(animation);
            }
        }
    }

    public interface c {
        void onAnimationEnd(Animation animation);
    }

    public interface d {
        void onAnimationRepeat(Animation animation);
    }

    public interface e {
        void onAnimationStart(Animation animation);
    }

    public interface f {
        void onChildViewAdded(View view, View view2);
    }

    public interface g {
        void onChildViewRemoved(View view, View view2);
    }

    @TargetApi(11)
    @BindingAdapter({"android:animateLayoutChanges"})
    public static void a(ViewGroup viewGroup, boolean z10) {
        viewGroup.setLayoutTransition(z10 ? new LayoutTransition() : null);
    }

    @BindingAdapter(requireAll = false, value = {"android:onAnimationStart", "android:onAnimationEnd", "android:onAnimationRepeat"})
    public static void b(ViewGroup viewGroup, e eVar, c cVar, d dVar) {
        if (eVar == null && cVar == null && dVar == null) {
            viewGroup.setLayoutAnimationListener((Animation.AnimationListener) null);
        } else {
            viewGroup.setLayoutAnimationListener(new b(eVar, cVar, dVar));
        }
    }

    @BindingAdapter(requireAll = false, value = {"android:onChildViewAdded", "android:onChildViewRemoved"})
    public static void c(ViewGroup viewGroup, f fVar, g gVar) {
        if (fVar == null && gVar == null) {
            viewGroup.setOnHierarchyChangeListener((ViewGroup.OnHierarchyChangeListener) null);
        } else {
            viewGroup.setOnHierarchyChangeListener(new a(fVar, gVar));
        }
    }
}

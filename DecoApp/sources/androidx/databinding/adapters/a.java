package androidx.databinding.adapters;

import android.widget.AbsListView;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;

@BindingMethods({@BindingMethod(attribute = "android:listSelector", method = "setSelector", type = AbsListView.class), @BindingMethod(attribute = "android:scrollingCache", method = "setScrollingCacheEnabled", type = AbsListView.class), @BindingMethod(attribute = "android:smoothScrollbar", method = "setSmoothScrollbarEnabled", type = AbsListView.class), @BindingMethod(attribute = "android:onMovedToScrapHeap", method = "setRecyclerListener", type = AbsListView.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class a {

    /* renamed from: androidx.databinding.adapters.a$a  reason: collision with other inner class name */
    class C0085a implements AbsListView.OnScrollListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f10254a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f10255b;

        C0085a(c cVar, b bVar) {
            this.f10254a = cVar;
            this.f10255b = bVar;
        }

        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
            b bVar = this.f10255b;
            if (bVar != null) {
                bVar.onScroll(absListView, i10, i11, i12);
            }
        }

        public void onScrollStateChanged(AbsListView absListView, int i10) {
            c cVar = this.f10254a;
            if (cVar != null) {
                cVar.onScrollStateChanged(absListView, i10);
            }
        }
    }

    public interface b {
        void onScroll(AbsListView absListView, int i10, int i11, int i12);
    }

    public interface c {
        void onScrollStateChanged(AbsListView absListView, int i10);
    }

    @BindingAdapter(requireAll = false, value = {"android:onScroll", "android:onScrollStateChanged"})
    public static void a(AbsListView absListView, b bVar, c cVar) {
        absListView.setOnScrollListener(new C0085a(cVar, bVar));
    }
}

package androidx.databinding.adapters;

import android.annotation.TargetApi;
import android.widget.SearchView;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.BindingMethod;
import androidx.databinding.BindingMethods;

@BindingMethods({@BindingMethod(attribute = "android:onQueryTextFocusChange", method = "setOnQueryTextFocusChangeListener", type = SearchView.class), @BindingMethod(attribute = "android:onSearchClick", method = "setOnSearchClickListener", type = SearchView.class), @BindingMethod(attribute = "android:onClose", method = "setOnCloseListener", type = SearchView.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class x {

    class a implements SearchView.OnQueryTextListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f10309a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f10310b;

        a(d dVar, c cVar) {
            this.f10309a = dVar;
            this.f10310b = cVar;
        }

        public boolean onQueryTextChange(String str) {
            c cVar = this.f10310b;
            if (cVar != null) {
                return cVar.onQueryTextChange(str);
            }
            return false;
        }

        public boolean onQueryTextSubmit(String str) {
            d dVar = this.f10309a;
            if (dVar != null) {
                return dVar.onQueryTextSubmit(str);
            }
            return false;
        }
    }

    class b implements SearchView.OnSuggestionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f10311a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f10312b;

        b(f fVar, e eVar) {
            this.f10311a = fVar;
            this.f10312b = eVar;
        }

        public boolean onSuggestionClick(int i10) {
            e eVar = this.f10312b;
            if (eVar != null) {
                return eVar.onSuggestionClick(i10);
            }
            return false;
        }

        public boolean onSuggestionSelect(int i10) {
            f fVar = this.f10311a;
            if (fVar != null) {
                return fVar.onSuggestionSelect(i10);
            }
            return false;
        }
    }

    @TargetApi(11)
    public interface c {
        boolean onQueryTextChange(String str);
    }

    @TargetApi(11)
    public interface d {
        boolean onQueryTextSubmit(String str);
    }

    @TargetApi(11)
    public interface e {
        boolean onSuggestionClick(int i10);
    }

    @TargetApi(11)
    public interface f {
        boolean onSuggestionSelect(int i10);
    }

    @BindingAdapter(requireAll = false, value = {"android:onQueryTextSubmit", "android:onQueryTextChange"})
    public static void a(SearchView searchView, d dVar, c cVar) {
        if (dVar == null && cVar == null) {
            searchView.setOnQueryTextListener((SearchView.OnQueryTextListener) null);
        } else {
            searchView.setOnQueryTextListener(new a(dVar, cVar));
        }
    }

    @BindingAdapter(requireAll = false, value = {"android:onSuggestionSelect", "android:onSuggestionClick"})
    public static void b(SearchView searchView, f fVar, e eVar) {
        if (fVar == null && eVar == null) {
            searchView.setOnSuggestionListener((SearchView.OnSuggestionListener) null);
        } else {
            searchView.setOnSuggestionListener(new b(fVar, eVar));
        }
    }
}

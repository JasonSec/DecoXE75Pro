package androidx.databinding.adapters;

import android.widget.SeekBar;
import androidx.annotation.RestrictTo;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingMethod;
import androidx.databinding.InverseBindingMethods;
import androidx.databinding.h;

@InverseBindingMethods({@InverseBindingMethod(attribute = "android:progress", type = SeekBar.class)})
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class y {

    class a implements SeekBar.OnSeekBarChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f10313a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ h f10314b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f10315c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ d f10316d;

        a(b bVar, h hVar, c cVar, d dVar) {
            this.f10313a = bVar;
            this.f10314b = hVar;
            this.f10315c = cVar;
            this.f10316d = dVar;
        }

        public void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            b bVar = this.f10313a;
            if (bVar != null) {
                bVar.onProgressChanged(seekBar, i10, z10);
            }
            h hVar = this.f10314b;
            if (hVar != null) {
                hVar.a();
            }
        }

        public void onStartTrackingTouch(SeekBar seekBar) {
            c cVar = this.f10315c;
            if (cVar != null) {
                cVar.onStartTrackingTouch(seekBar);
            }
        }

        public void onStopTrackingTouch(SeekBar seekBar) {
            d dVar = this.f10316d;
            if (dVar != null) {
                dVar.onStopTrackingTouch(seekBar);
            }
        }
    }

    public interface b {
        void onProgressChanged(SeekBar seekBar, int i10, boolean z10);
    }

    public interface c {
        void onStartTrackingTouch(SeekBar seekBar);
    }

    public interface d {
        void onStopTrackingTouch(SeekBar seekBar);
    }

    @BindingAdapter(requireAll = false, value = {"android:onStartTrackingTouch", "android:onStopTrackingTouch", "android:onProgressChanged", "android:progressAttrChanged"})
    public static void a(SeekBar seekBar, c cVar, d dVar, b bVar, h hVar) {
        if (cVar == null && dVar == null && bVar == null && hVar == null) {
            seekBar.setOnSeekBarChangeListener((SeekBar.OnSeekBarChangeListener) null);
        } else {
            seekBar.setOnSeekBarChangeListener(new a(bVar, hVar, cVar, dVar));
        }
    }

    @BindingAdapter({"android:progress"})
    public static void b(SeekBar seekBar, int i10) {
        if (i10 != seekBar.getProgress()) {
            seekBar.setProgress(i10);
        }
    }
}

package androidx.appcompat.app;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.ActionBar;

class q implements AdapterView.OnItemSelectedListener {

    /* renamed from: a  reason: collision with root package name */
    private final ActionBar.c f427a;

    public q(ActionBar.c cVar) {
        this.f427a = cVar;
    }

    public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        ActionBar.c cVar = this.f427a;
        if (cVar != null) {
            cVar.a(i10, j10);
        }
    }

    public void onNothingSelected(AdapterView<?> adapterView) {
    }
}

package androidx.viewpager2.adapter;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;

public final class a extends RecyclerView.a0 {
    private a(@NonNull FrameLayout frameLayout) {
        super(frameLayout);
    }

    @NonNull
    static a S(@NonNull ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(ViewCompat.D());
        frameLayout.setSaveEnabled(false);
        return new a(frameLayout);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public FrameLayout T() {
        return (FrameLayout) this.f13134a;
    }
}

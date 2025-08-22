package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class ListFragment extends Fragment {

    /* renamed from: l  reason: collision with root package name */
    static final int f11591l = 16711681;

    /* renamed from: m  reason: collision with root package name */
    static final int f11592m = 16711682;

    /* renamed from: n  reason: collision with root package name */
    static final int f11593n = 16711683;

    /* renamed from: a  reason: collision with root package name */
    private final Handler f11594a = new Handler();

    /* renamed from: b  reason: collision with root package name */
    private final Runnable f11595b = new a();

    /* renamed from: c  reason: collision with root package name */
    private final AdapterView.OnItemClickListener f11596c = new b();

    /* renamed from: d  reason: collision with root package name */
    ListAdapter f11597d;

    /* renamed from: e  reason: collision with root package name */
    ListView f11598e;

    /* renamed from: f  reason: collision with root package name */
    View f11599f;

    /* renamed from: g  reason: collision with root package name */
    TextView f11600g;

    /* renamed from: h  reason: collision with root package name */
    View f11601h;

    /* renamed from: i  reason: collision with root package name */
    View f11602i;

    /* renamed from: j  reason: collision with root package name */
    CharSequence f11603j;

    /* renamed from: k  reason: collision with root package name */
    boolean f11604k;

    class a implements Runnable {
        a() {
        }

        public void run() {
            ListView listView = ListFragment.this.f11598e;
            listView.focusableViewAvailable(listView);
        }
    }

    class b implements AdapterView.OnItemClickListener {
        b() {
        }

        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            ListFragment.this.t0((ListView) adapterView, view, i10, j10);
        }
    }

    private void o0() {
        if (this.f11598e == null) {
            View view = getView();
            if (view != null) {
                if (view instanceof ListView) {
                    this.f11598e = (ListView) view;
                } else {
                    TextView textView = (TextView) view.findViewById(f11591l);
                    this.f11600g = textView;
                    if (textView == null) {
                        this.f11599f = view.findViewById(16908292);
                    } else {
                        textView.setVisibility(8);
                    }
                    this.f11601h = view.findViewById(f11592m);
                    this.f11602i = view.findViewById(f11593n);
                    View findViewById = view.findViewById(16908298);
                    if (findViewById instanceof ListView) {
                        ListView listView = (ListView) findViewById;
                        this.f11598e = listView;
                        View view2 = this.f11599f;
                        if (view2 == null) {
                            CharSequence charSequence = this.f11603j;
                            if (charSequence != null) {
                                this.f11600g.setText(charSequence);
                                listView = this.f11598e;
                                view2 = this.f11600g;
                            }
                        }
                        listView.setEmptyView(view2);
                    } else if (findViewById == null) {
                        throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
                    } else {
                        throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                    }
                }
                this.f11604k = true;
                this.f11598e.setOnItemClickListener(this.f11596c);
                ListAdapter listAdapter = this.f11597d;
                if (listAdapter != null) {
                    this.f11597d = null;
                    w0(listAdapter);
                } else if (this.f11601h != null) {
                    y0(false, false);
                }
                this.f11594a.post(this.f11595b);
                return;
            }
            throw new IllegalStateException("Content view not yet created");
        }
    }

    private void y0(boolean z10, boolean z11) {
        o0();
        View view = this.f11601h;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        } else if (this.f11604k != z10) {
            this.f11604k = z10;
            if (z10) {
                if (z11) {
                    view.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432577));
                    this.f11602i.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432576));
                } else {
                    view.clearAnimation();
                    this.f11602i.clearAnimation();
                }
                this.f11601h.setVisibility(8);
                this.f11602i.setVisibility(0);
                return;
            }
            if (z11) {
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432576));
                this.f11602i.startAnimation(AnimationUtils.loadAnimation(getContext(), 17432577));
            } else {
                view.clearAnimation();
                this.f11602i.clearAnimation();
            }
            this.f11601h.setVisibility(0);
            this.f11602i.setVisibility(8);
        }
    }

    public void A0(int i10) {
        o0();
        this.f11598e.setSelection(i10);
    }

    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Context requireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(requireContext);
        LinearLayout linearLayout = new LinearLayout(requireContext);
        linearLayout.setId(f11592m);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(requireContext, (AttributeSet) null, 16842874), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(requireContext);
        frameLayout2.setId(f11593n);
        TextView textView = new TextView(requireContext);
        textView.setId(f11591l);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(requireContext);
        listView.setId(16908298);
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    public void onDestroyView() {
        this.f11594a.removeCallbacks(this.f11595b);
        this.f11598e = null;
        this.f11604k = false;
        this.f11602i = null;
        this.f11601h = null;
        this.f11599f = null;
        this.f11600g = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        o0();
    }

    @Nullable
    public ListAdapter p0() {
        return this.f11597d;
    }

    @NonNull
    public ListView q0() {
        o0();
        return this.f11598e;
    }

    public long r0() {
        o0();
        return this.f11598e.getSelectedItemId();
    }

    public int s0() {
        o0();
        return this.f11598e.getSelectedItemPosition();
    }

    public void t0(@NonNull ListView listView, @NonNull View view, int i10, long j10) {
    }

    @NonNull
    public final ListAdapter u0() {
        ListAdapter p02 = p0();
        if (p02 != null) {
            return p02;
        }
        throw new IllegalStateException("ListFragment " + this + " does not have a ListAdapter.");
    }

    public void v0(@Nullable CharSequence charSequence) {
        o0();
        TextView textView = this.f11600g;
        if (textView != null) {
            textView.setText(charSequence);
            if (this.f11603j == null) {
                this.f11598e.setEmptyView(this.f11600g);
            }
            this.f11603j = charSequence;
            return;
        }
        throw new IllegalStateException("Can't be used with a custom content view");
    }

    public void w0(@Nullable ListAdapter listAdapter) {
        boolean z10 = false;
        boolean z11 = this.f11597d != null;
        this.f11597d = listAdapter;
        ListView listView = this.f11598e;
        if (listView != null) {
            listView.setAdapter(listAdapter);
            if (!this.f11604k && !z11) {
                if (requireView().getWindowToken() != null) {
                    z10 = true;
                }
                y0(true, z10);
            }
        }
    }

    public void x0(boolean z10) {
        y0(z10, true);
    }

    public void z0(boolean z10) {
        y0(z10, false);
    }
}

package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import d.a;
import java.lang.ref.WeakReference;

class AlertController {
    NestedScrollView A;
    private int B = 0;
    private Drawable C;
    private ImageView D;
    private TextView E;
    private TextView F;
    private View G;
    ListAdapter H;
    int I = -1;
    private int J;
    private int K;
    int L;
    int M;
    int N;
    int O;
    private boolean P;
    private int Q = 0;
    Handler R;
    private final View.OnClickListener S = new a();

    /* renamed from: a  reason: collision with root package name */
    private final Context f186a;

    /* renamed from: b  reason: collision with root package name */
    final k f187b;

    /* renamed from: c  reason: collision with root package name */
    private final Window f188c;

    /* renamed from: d  reason: collision with root package name */
    private final int f189d;

    /* renamed from: e  reason: collision with root package name */
    private CharSequence f190e;

    /* renamed from: f  reason: collision with root package name */
    private CharSequence f191f;

    /* renamed from: g  reason: collision with root package name */
    ListView f192g;

    /* renamed from: h  reason: collision with root package name */
    private View f193h;

    /* renamed from: i  reason: collision with root package name */
    private int f194i;

    /* renamed from: j  reason: collision with root package name */
    private int f195j;

    /* renamed from: k  reason: collision with root package name */
    private int f196k;

    /* renamed from: l  reason: collision with root package name */
    private int f197l;

    /* renamed from: m  reason: collision with root package name */
    private int f198m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f199n = false;

    /* renamed from: o  reason: collision with root package name */
    Button f200o;

    /* renamed from: p  reason: collision with root package name */
    private CharSequence f201p;

    /* renamed from: q  reason: collision with root package name */
    Message f202q;

    /* renamed from: r  reason: collision with root package name */
    private Drawable f203r;

    /* renamed from: s  reason: collision with root package name */
    Button f204s;

    /* renamed from: t  reason: collision with root package name */
    private CharSequence f205t;

    /* renamed from: u  reason: collision with root package name */
    Message f206u;

    /* renamed from: v  reason: collision with root package name */
    private Drawable f207v;

    /* renamed from: w  reason: collision with root package name */
    Button f208w;

    /* renamed from: x  reason: collision with root package name */
    private CharSequence f209x;

    /* renamed from: y  reason: collision with root package name */
    Message f210y;

    /* renamed from: z  reason: collision with root package name */
    private Drawable f211z;

    public static class RecycleListView extends ListView {

        /* renamed from: a  reason: collision with root package name */
        private final int f212a;

        /* renamed from: b  reason: collision with root package name */
        private final int f213b;

        public RecycleListView(Context context) {
            this(context, (AttributeSet) null);
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.m.RecycleListView);
            this.f213b = obtainStyledAttributes.getDimensionPixelOffset(a.m.RecycleListView_paddingBottomNoButtons, -1);
            this.f212a = obtainStyledAttributes.getDimensionPixelOffset(a.m.RecycleListView_paddingTopNoTitle, -1);
        }

        public void setHasDecor(boolean z10, boolean z11) {
            if (!z11 || !z10) {
                setPadding(getPaddingLeft(), z10 ? getPaddingTop() : this.f212a, getPaddingRight(), z11 ? getPaddingBottom() : this.f213b);
            }
        }
    }

    class a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f215b;

        a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:17:0x003e, code lost:
            r5 = r1.f210y;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onClick(android.view.View r5) {
            /*
                r4 = this;
                sb.c r0 = r4.f215b
                if (r0 != 0) goto L_0x000b
                sb.c r0 = new sb.c
                r0.<init>()
                r4.f215b = r0
            L_0x000b:
                r0 = 1
                java.lang.Object[] r1 = new java.lang.Object[r0]
                r2 = 0
                r1[r2] = r5
                java.lang.String r2 = "androidx/appcompat/app/AlertController$1"
                java.lang.String r3 = "onClick"
                sb.d r1 = sb.d.b(r2, r3, r1)
                sb.c r2 = r4.f215b
                boolean r1 = r2.b(r1)
                if (r1 == 0) goto L_0x0022
                return
            L_0x0022:
                androidx.appcompat.app.AlertController r1 = androidx.appcompat.app.AlertController.this
                android.widget.Button r2 = r1.f200o
                if (r5 != r2) goto L_0x0031
                android.os.Message r2 = r1.f202q
                if (r2 == 0) goto L_0x0031
            L_0x002c:
                android.os.Message r5 = android.os.Message.obtain(r2)
                goto L_0x0048
            L_0x0031:
                android.widget.Button r2 = r1.f204s
                if (r5 != r2) goto L_0x003a
                android.os.Message r2 = r1.f206u
                if (r2 == 0) goto L_0x003a
                goto L_0x002c
            L_0x003a:
                android.widget.Button r2 = r1.f208w
                if (r5 != r2) goto L_0x0047
                android.os.Message r5 = r1.f210y
                if (r5 == 0) goto L_0x0047
                android.os.Message r5 = android.os.Message.obtain(r5)
                goto L_0x0048
            L_0x0047:
                r5 = 0
            L_0x0048:
                if (r5 == 0) goto L_0x004d
                r5.sendToTarget()
            L_0x004d:
                androidx.appcompat.app.AlertController r5 = androidx.appcompat.app.AlertController.this
                android.os.Handler r1 = r5.R
                androidx.appcompat.app.k r5 = r5.f187b
                android.os.Message r5 = r1.obtainMessage(r0, r5)
                r5.sendToTarget()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AlertController.a.onClick(android.view.View):void");
        }
    }

    class b implements NestedScrollView.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f216a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f217b;

        b(View view, View view2) {
            this.f216a = view;
            this.f217b = view2;
        }

        public void a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
            AlertController.g(nestedScrollView, this.f216a, this.f217b);
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f219a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f220b;

        c(View view, View view2) {
            this.f219a = view;
            this.f220b = view2;
        }

        public void run() {
            AlertController.g(AlertController.this.A, this.f219a, this.f220b);
        }
    }

    class d implements AbsListView.OnScrollListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f222a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f223b;

        d(View view, View view2) {
            this.f222a = view;
            this.f223b = view2;
        }

        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
            AlertController.g(absListView, this.f222a, this.f223b);
        }

        public void onScrollStateChanged(AbsListView absListView, int i10) {
        }
    }

    class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f225a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f226b;

        e(View view, View view2) {
            this.f225a = view;
            this.f226b = view2;
        }

        public void run() {
            AlertController.g(AlertController.this.f192g, this.f225a, this.f226b);
        }
    }

    public static class f {
        public int A;
        public int B;
        public int C;
        public int D;
        public boolean E = false;
        public boolean[] F;
        public boolean G;
        public boolean H;
        public int I = -1;
        public DialogInterface.OnMultiChoiceClickListener J;
        public Cursor K;
        public String L;
        public String M;
        public boolean N;
        public AdapterView.OnItemSelectedListener O;
        public e P;
        public boolean Q = true;

        /* renamed from: a  reason: collision with root package name */
        public final Context f228a;

        /* renamed from: b  reason: collision with root package name */
        public final LayoutInflater f229b;

        /* renamed from: c  reason: collision with root package name */
        public int f230c = 0;

        /* renamed from: d  reason: collision with root package name */
        public Drawable f231d;

        /* renamed from: e  reason: collision with root package name */
        public int f232e = 0;

        /* renamed from: f  reason: collision with root package name */
        public CharSequence f233f;

        /* renamed from: g  reason: collision with root package name */
        public View f234g;

        /* renamed from: h  reason: collision with root package name */
        public CharSequence f235h;

        /* renamed from: i  reason: collision with root package name */
        public CharSequence f236i;

        /* renamed from: j  reason: collision with root package name */
        public Drawable f237j;

        /* renamed from: k  reason: collision with root package name */
        public DialogInterface.OnClickListener f238k;

        /* renamed from: l  reason: collision with root package name */
        public CharSequence f239l;

        /* renamed from: m  reason: collision with root package name */
        public Drawable f240m;

        /* renamed from: n  reason: collision with root package name */
        public DialogInterface.OnClickListener f241n;

        /* renamed from: o  reason: collision with root package name */
        public CharSequence f242o;

        /* renamed from: p  reason: collision with root package name */
        public Drawable f243p;

        /* renamed from: q  reason: collision with root package name */
        public DialogInterface.OnClickListener f244q;

        /* renamed from: r  reason: collision with root package name */
        public boolean f245r;

        /* renamed from: s  reason: collision with root package name */
        public DialogInterface.OnCancelListener f246s;

        /* renamed from: t  reason: collision with root package name */
        public DialogInterface.OnDismissListener f247t;

        /* renamed from: u  reason: collision with root package name */
        public DialogInterface.OnKeyListener f248u;

        /* renamed from: v  reason: collision with root package name */
        public CharSequence[] f249v;

        /* renamed from: w  reason: collision with root package name */
        public ListAdapter f250w;

        /* renamed from: x  reason: collision with root package name */
        public DialogInterface.OnClickListener f251x;

        /* renamed from: y  reason: collision with root package name */
        public int f252y;

        /* renamed from: z  reason: collision with root package name */
        public View f253z;

        class a extends ArrayAdapter<CharSequence> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ RecycleListView f254a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(Context context, int i10, int i11, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i10, i11, charSequenceArr);
                this.f254a = recycleListView;
            }

            public View getView(int i10, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i10, view, viewGroup);
                boolean[] zArr = f.this.F;
                if (zArr != null && zArr[i10]) {
                    this.f254a.setItemChecked(i10, true);
                }
                return view2;
            }
        }

        class b extends CursorAdapter {

            /* renamed from: a  reason: collision with root package name */
            private final int f256a;

            /* renamed from: b  reason: collision with root package name */
            private final int f257b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ RecycleListView f258c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ AlertController f259d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(Context context, Cursor cursor, boolean z10, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z10);
                this.f258c = recycleListView;
                this.f259d = alertController;
                Cursor cursor2 = getCursor();
                this.f256a = cursor2.getColumnIndexOrThrow(f.this.L);
                this.f257b = cursor2.getColumnIndexOrThrow(f.this.M);
            }

            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(16908308)).setText(cursor.getString(this.f256a));
                RecycleListView recycleListView = this.f258c;
                int position = cursor.getPosition();
                boolean z10 = true;
                if (cursor.getInt(this.f257b) != 1) {
                    z10 = false;
                }
                recycleListView.setItemChecked(position, z10);
            }

            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return f.this.f229b.inflate(this.f259d.M, viewGroup, false);
            }
        }

        class c implements AdapterView.OnItemClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ AlertController f261a;

            c(AlertController alertController) {
                this.f261a = alertController;
            }

            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                f.this.f251x.onClick(this.f261a.f187b, i10);
                if (!f.this.H) {
                    this.f261a.f187b.dismiss();
                }
            }
        }

        class d implements AdapterView.OnItemClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ RecycleListView f263a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ AlertController f264b;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f263a = recycleListView;
                this.f264b = alertController;
            }

            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                boolean[] zArr = f.this.F;
                if (zArr != null) {
                    zArr[i10] = this.f263a.isItemChecked(i10);
                }
                f.this.J.onClick(this.f264b.f187b, i10, this.f263a.isItemChecked(i10));
            }
        }

        public interface e {
            void a(ListView listView);
        }

        public f(Context context) {
            this.f228a = context;
            this.f245r = true;
            this.f229b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        /* JADX WARNING: type inference failed for: r9v0, types: [android.widget.ListAdapter] */
        /* JADX WARNING: type inference failed for: r9v3 */
        /* JADX WARNING: type inference failed for: r9v4 */
        /* JADX WARNING: type inference failed for: r2v5, types: [android.widget.SimpleCursorAdapter] */
        /* JADX WARNING: type inference failed for: r1v24, types: [androidx.appcompat.app.AlertController$f$b] */
        /* JADX WARNING: type inference failed for: r1v25, types: [androidx.appcompat.app.AlertController$f$a] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:28:0x0093  */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x009a  */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x009e  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void b(androidx.appcompat.app.AlertController r11) {
            /*
                r10 = this;
                android.view.LayoutInflater r0 = r10.f229b
                int r1 = r11.L
                r2 = 0
                android.view.View r0 = r0.inflate(r1, r2)
                androidx.appcompat.app.AlertController$RecycleListView r0 = (androidx.appcompat.app.AlertController.RecycleListView) r0
                boolean r1 = r10.G
                r8 = 1
                if (r1 == 0) goto L_0x0035
                android.database.Cursor r1 = r10.K
                if (r1 != 0) goto L_0x0026
                androidx.appcompat.app.AlertController$f$a r9 = new androidx.appcompat.app.AlertController$f$a
                android.content.Context r3 = r10.f228a
                int r4 = r11.M
                r5 = 16908308(0x1020014, float:2.3877285E-38)
                java.lang.CharSequence[] r6 = r10.f249v
                r1 = r9
                r2 = r10
                r7 = r0
                r1.<init>(r3, r4, r5, r6, r7)
                goto L_0x006b
            L_0x0026:
                androidx.appcompat.app.AlertController$f$b r9 = new androidx.appcompat.app.AlertController$f$b
                android.content.Context r3 = r10.f228a
                android.database.Cursor r4 = r10.K
                r5 = 0
                r1 = r9
                r2 = r10
                r6 = r0
                r7 = r11
                r1.<init>(r3, r4, r5, r6, r7)
                goto L_0x006b
            L_0x0035:
                boolean r1 = r10.H
                if (r1 == 0) goto L_0x003c
                int r1 = r11.N
                goto L_0x003e
            L_0x003c:
                int r1 = r11.O
            L_0x003e:
                r4 = r1
                android.database.Cursor r1 = r10.K
                r2 = 16908308(0x1020014, float:2.3877285E-38)
                if (r1 == 0) goto L_0x005d
                android.widget.SimpleCursorAdapter r9 = new android.widget.SimpleCursorAdapter
                android.content.Context r3 = r10.f228a
                android.database.Cursor r5 = r10.K
                java.lang.String[] r6 = new java.lang.String[r8]
                java.lang.String r1 = r10.L
                r7 = 0
                r6[r7] = r1
                int[] r1 = new int[r8]
                r1[r7] = r2
                r2 = r9
                r7 = r1
                r2.<init>(r3, r4, r5, r6, r7)
                goto L_0x006b
            L_0x005d:
                android.widget.ListAdapter r9 = r10.f250w
                if (r9 == 0) goto L_0x0062
                goto L_0x006b
            L_0x0062:
                androidx.appcompat.app.AlertController$h r9 = new androidx.appcompat.app.AlertController$h
                android.content.Context r1 = r10.f228a
                java.lang.CharSequence[] r3 = r10.f249v
                r9.<init>(r1, r4, r2, r3)
            L_0x006b:
                androidx.appcompat.app.AlertController$f$e r1 = r10.P
                if (r1 == 0) goto L_0x0072
                r1.a(r0)
            L_0x0072:
                r11.H = r9
                int r1 = r10.I
                r11.I = r1
                android.content.DialogInterface$OnClickListener r1 = r10.f251x
                if (r1 == 0) goto L_0x0085
                androidx.appcompat.app.AlertController$f$c r1 = new androidx.appcompat.app.AlertController$f$c
                r1.<init>(r11)
            L_0x0081:
                r0.setOnItemClickListener(r1)
                goto L_0x008f
            L_0x0085:
                android.content.DialogInterface$OnMultiChoiceClickListener r1 = r10.J
                if (r1 == 0) goto L_0x008f
                androidx.appcompat.app.AlertController$f$d r1 = new androidx.appcompat.app.AlertController$f$d
                r1.<init>(r0, r11)
                goto L_0x0081
            L_0x008f:
                android.widget.AdapterView$OnItemSelectedListener r1 = r10.O
                if (r1 == 0) goto L_0x0096
                r0.setOnItemSelectedListener(r1)
            L_0x0096:
                boolean r1 = r10.H
                if (r1 == 0) goto L_0x009e
                r0.setChoiceMode(r8)
                goto L_0x00a6
            L_0x009e:
                boolean r1 = r10.G
                if (r1 == 0) goto L_0x00a6
                r1 = 2
                r0.setChoiceMode(r1)
            L_0x00a6:
                r11.f192g = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AlertController.f.b(androidx.appcompat.app.AlertController):void");
        }

        public void a(AlertController alertController) {
            View view = this.f234g;
            if (view != null) {
                alertController.n(view);
            } else {
                CharSequence charSequence = this.f233f;
                if (charSequence != null) {
                    alertController.s(charSequence);
                }
                Drawable drawable = this.f231d;
                if (drawable != null) {
                    alertController.p(drawable);
                }
                int i10 = this.f230c;
                if (i10 != 0) {
                    alertController.o(i10);
                }
                int i11 = this.f232e;
                if (i11 != 0) {
                    alertController.o(alertController.d(i11));
                }
            }
            CharSequence charSequence2 = this.f235h;
            if (charSequence2 != null) {
                alertController.q(charSequence2);
            }
            CharSequence charSequence3 = this.f236i;
            if (!(charSequence3 == null && this.f237j == null)) {
                alertController.l(-1, charSequence3, this.f238k, (Message) null, this.f237j);
            }
            CharSequence charSequence4 = this.f239l;
            if (!(charSequence4 == null && this.f240m == null)) {
                alertController.l(-2, charSequence4, this.f241n, (Message) null, this.f240m);
            }
            CharSequence charSequence5 = this.f242o;
            if (!(charSequence5 == null && this.f243p == null)) {
                alertController.l(-3, charSequence5, this.f244q, (Message) null, this.f243p);
            }
            if (!(this.f249v == null && this.K == null && this.f250w == null)) {
                b(alertController);
            }
            View view2 = this.f253z;
            if (view2 == null) {
                int i12 = this.f252y;
                if (i12 != 0) {
                    alertController.t(i12);
                }
            } else if (this.E) {
                alertController.v(view2, this.A, this.B, this.C, this.D);
            } else {
                alertController.u(view2);
            }
        }
    }

    private static final class g extends Handler {

        /* renamed from: b  reason: collision with root package name */
        private static final int f266b = 1;

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<DialogInterface> f267a;

        public g(DialogInterface dialogInterface) {
            this.f267a = new WeakReference<>(dialogInterface);
        }

        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f267a.get(), message.what);
            } else if (i10 == 1) {
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    private static class h extends ArrayAdapter<CharSequence> {
        public h(Context context, int i10, int i11, CharSequence[] charSequenceArr) {
            super(context, i10, i11, charSequenceArr);
        }

        public long getItemId(int i10) {
            return (long) i10;
        }

        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, k kVar, Window window) {
        this.f186a = context;
        this.f187b = kVar;
        this.f188c = window;
        this.R = new g(kVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, a.m.AlertDialog, a.b.alertDialogStyle, 0);
        this.J = obtainStyledAttributes.getResourceId(a.m.AlertDialog_android_layout, 0);
        this.K = obtainStyledAttributes.getResourceId(a.m.AlertDialog_buttonPanelSideLayout, 0);
        this.L = obtainStyledAttributes.getResourceId(a.m.AlertDialog_listLayout, 0);
        this.M = obtainStyledAttributes.getResourceId(a.m.AlertDialog_multiChoiceItemLayout, 0);
        this.N = obtainStyledAttributes.getResourceId(a.m.AlertDialog_singleChoiceItemLayout, 0);
        this.O = obtainStyledAttributes.getResourceId(a.m.AlertDialog_listItemLayout, 0);
        this.P = obtainStyledAttributes.getBoolean(a.m.AlertDialog_showTitle, true);
        this.f189d = obtainStyledAttributes.getDimensionPixelSize(a.m.AlertDialog_buttonIconDimen, 0);
        obtainStyledAttributes.recycle();
        kVar.k(1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0092, code lost:
        if (r1 != null) goto L_0x009f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x009d, code lost:
        if (r1 != null) goto L_0x009f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void A() {
        /*
            r8 = this;
            android.view.Window r0 = r8.f188c
            int r1 = d.a.g.parentPanel
            android.view.View r0 = r0.findViewById(r1)
            int r1 = d.a.g.topPanel
            android.view.View r2 = r0.findViewById(r1)
            int r3 = d.a.g.contentPanel
            android.view.View r4 = r0.findViewById(r3)
            int r5 = d.a.g.buttonPanel
            android.view.View r6 = r0.findViewById(r5)
            int r7 = d.a.g.customPanel
            android.view.View r0 = r0.findViewById(r7)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r8.y(r0)
            android.view.View r1 = r0.findViewById(r1)
            android.view.View r3 = r0.findViewById(r3)
            android.view.View r5 = r0.findViewById(r5)
            android.view.ViewGroup r1 = r8.j(r1, r2)
            android.view.ViewGroup r2 = r8.j(r3, r4)
            android.view.ViewGroup r3 = r8.j(r5, r6)
            r8.x(r2)
            r8.w(r3)
            r8.z(r1)
            int r0 = r0.getVisibility()
            r4 = 8
            r5 = 1
            r6 = 0
            if (r0 == r4) goto L_0x0052
            r0 = r5
            goto L_0x0053
        L_0x0052:
            r0 = r6
        L_0x0053:
            if (r1 == 0) goto L_0x005d
            int r7 = r1.getVisibility()
            if (r7 == r4) goto L_0x005d
            r7 = r5
            goto L_0x005e
        L_0x005d:
            r7 = r6
        L_0x005e:
            if (r3 == 0) goto L_0x0068
            int r3 = r3.getVisibility()
            if (r3 == r4) goto L_0x0068
            r3 = r5
            goto L_0x0069
        L_0x0068:
            r3 = r6
        L_0x0069:
            if (r3 != 0) goto L_0x0078
            if (r2 == 0) goto L_0x0078
            int r4 = d.a.g.textSpacerNoButtons
            android.view.View r4 = r2.findViewById(r4)
            if (r4 == 0) goto L_0x0078
            r4.setVisibility(r6)
        L_0x0078:
            if (r7 == 0) goto L_0x0095
            androidx.core.widget.NestedScrollView r4 = r8.A
            if (r4 == 0) goto L_0x0081
            r4.setClipToPadding(r5)
        L_0x0081:
            java.lang.CharSequence r4 = r8.f191f
            if (r4 != 0) goto L_0x008c
            android.widget.ListView r4 = r8.f192g
            if (r4 == 0) goto L_0x008a
            goto L_0x008c
        L_0x008a:
            r1 = 0
            goto L_0x0092
        L_0x008c:
            int r4 = d.a.g.titleDividerNoCustom
            android.view.View r1 = r1.findViewById(r4)
        L_0x0092:
            if (r1 == 0) goto L_0x00a2
            goto L_0x009f
        L_0x0095:
            if (r2 == 0) goto L_0x00a2
            int r1 = d.a.g.textSpacerNoTitle
            android.view.View r1 = r2.findViewById(r1)
            if (r1 == 0) goto L_0x00a2
        L_0x009f:
            r1.setVisibility(r6)
        L_0x00a2:
            android.widget.ListView r1 = r8.f192g
            boolean r4 = r1 instanceof androidx.appcompat.app.AlertController.RecycleListView
            if (r4 == 0) goto L_0x00ad
            androidx.appcompat.app.AlertController$RecycleListView r1 = (androidx.appcompat.app.AlertController.RecycleListView) r1
            r1.setHasDecor(r7, r3)
        L_0x00ad:
            if (r0 != 0) goto L_0x00c1
            android.widget.ListView r0 = r8.f192g
            if (r0 == 0) goto L_0x00b4
            goto L_0x00b6
        L_0x00b4:
            androidx.core.widget.NestedScrollView r0 = r8.A
        L_0x00b6:
            if (r0 == 0) goto L_0x00c1
            if (r3 == 0) goto L_0x00bb
            r6 = 2
        L_0x00bb:
            r1 = r7 | r6
            r3 = 3
            r8.r(r2, r0, r1, r3)
        L_0x00c1:
            android.widget.ListView r0 = r8.f192g
            if (r0 == 0) goto L_0x00d7
            android.widget.ListAdapter r1 = r8.H
            if (r1 == 0) goto L_0x00d7
            r0.setAdapter(r1)
            int r1 = r8.I
            r2 = -1
            if (r1 <= r2) goto L_0x00d7
            r0.setItemChecked(r1, r5)
            r0.setSelection(r1)
        L_0x00d7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.AlertController.A():void");
    }

    private static boolean B(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(a.b.alertDialogCenterButtons, typedValue, true);
        return typedValue.data != 0;
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    static void g(View view, View view2, View view3) {
        int i10 = 0;
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            if (!view.canScrollVertically(1)) {
                i10 = 4;
            }
            view3.setVisibility(i10);
        }
    }

    @Nullable
    private ViewGroup j(@Nullable View view, @Nullable View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    private int k() {
        int i10 = this.K;
        return i10 == 0 ? this.J : this.Q == 1 ? i10 : this.J;
    }

    private void r(ViewGroup viewGroup, View view, int i10, int i11) {
        View findViewById = this.f188c.findViewById(a.g.scrollIndicatorUp);
        View findViewById2 = this.f188c.findViewById(a.g.scrollIndicatorDown);
        ViewCompat.p2(view, i10, i11);
        if (findViewById != null) {
            viewGroup.removeView(findViewById);
        }
        if (findViewById2 != null) {
            viewGroup.removeView(findViewById2);
        }
    }

    private void w(ViewGroup viewGroup) {
        boolean z10;
        Button button;
        Button button2 = (Button) viewGroup.findViewById(16908313);
        this.f200o = button2;
        button2.setOnClickListener(this.S);
        boolean z11 = true;
        if (!TextUtils.isEmpty(this.f201p) || this.f203r != null) {
            this.f200o.setText(this.f201p);
            Drawable drawable = this.f203r;
            if (drawable != null) {
                int i10 = this.f189d;
                drawable.setBounds(0, 0, i10, i10);
                this.f200o.setCompoundDrawables(this.f203r, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            this.f200o.setVisibility(0);
            z10 = true;
        } else {
            this.f200o.setVisibility(8);
            z10 = false;
        }
        Button button3 = (Button) viewGroup.findViewById(16908314);
        this.f204s = button3;
        button3.setOnClickListener(this.S);
        if (!TextUtils.isEmpty(this.f205t) || this.f207v != null) {
            this.f204s.setText(this.f205t);
            Drawable drawable2 = this.f207v;
            if (drawable2 != null) {
                int i11 = this.f189d;
                drawable2.setBounds(0, 0, i11, i11);
                this.f204s.setCompoundDrawables(this.f207v, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            this.f204s.setVisibility(0);
            z10 |= true;
        } else {
            this.f204s.setVisibility(8);
        }
        Button button4 = (Button) viewGroup.findViewById(16908315);
        this.f208w = button4;
        button4.setOnClickListener(this.S);
        if (!TextUtils.isEmpty(this.f209x) || this.f211z != null) {
            this.f208w.setText(this.f209x);
            Drawable drawable3 = this.f211z;
            if (drawable3 != null) {
                int i12 = this.f189d;
                drawable3.setBounds(0, 0, i12, i12);
                this.f208w.setCompoundDrawables(this.f211z, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            this.f208w.setVisibility(0);
            z10 |= true;
        } else {
            this.f208w.setVisibility(8);
        }
        if (B(this.f186a)) {
            if (z10) {
                button = this.f200o;
            } else if (z10) {
                button = this.f204s;
            } else if (z10) {
                button = this.f208w;
            }
            b(button);
        }
        if (!z10) {
            z11 = false;
        }
        if (!z11) {
            viewGroup.setVisibility(8);
        }
    }

    private void x(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f188c.findViewById(a.g.scrollView);
        this.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(16908299);
        this.F = textView;
        if (textView != null) {
            CharSequence charSequence = this.f191f;
            if (charSequence != null) {
                textView.setText(charSequence);
                return;
            }
            textView.setVisibility(8);
            this.A.removeView(this.F);
            if (this.f192g != null) {
                ViewGroup viewGroup2 = (ViewGroup) this.A.getParent();
                int indexOfChild = viewGroup2.indexOfChild(this.A);
                viewGroup2.removeViewAt(indexOfChild);
                viewGroup2.addView(this.f192g, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
                return;
            }
            viewGroup.setVisibility(8);
        }
    }

    private void y(ViewGroup viewGroup) {
        View view = this.f193h;
        boolean z10 = false;
        if (view == null) {
            view = this.f194i != 0 ? LayoutInflater.from(this.f186a).inflate(this.f194i, viewGroup, false) : null;
        }
        if (view != null) {
            z10 = true;
        }
        if (!z10 || !a(view)) {
            this.f188c.setFlags(131072, 131072);
        }
        if (z10) {
            FrameLayout frameLayout = (FrameLayout) this.f188c.findViewById(a.g.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (this.f199n) {
                frameLayout.setPadding(this.f195j, this.f196k, this.f197l, this.f198m);
            }
            if (this.f192g != null) {
                ((LinearLayoutCompat.a) viewGroup.getLayoutParams()).weight = 0.0f;
                return;
            }
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void z(ViewGroup viewGroup) {
        View view;
        if (this.G != null) {
            viewGroup.addView(this.G, 0, new ViewGroup.LayoutParams(-1, -2));
            view = this.f188c.findViewById(a.g.title_template);
        } else {
            this.D = (ImageView) this.f188c.findViewById(16908294);
            if (!(!TextUtils.isEmpty(this.f190e)) || !this.P) {
                this.f188c.findViewById(a.g.title_template).setVisibility(8);
                this.D.setVisibility(8);
                view = viewGroup;
            } else {
                TextView textView = (TextView) this.f188c.findViewById(a.g.alertTitle);
                this.E = textView;
                textView.setText(this.f190e);
                int i10 = this.B;
                if (i10 != 0) {
                    this.D.setImageResource(i10);
                    return;
                }
                Drawable drawable = this.C;
                if (drawable != null) {
                    this.D.setImageDrawable(drawable);
                    return;
                }
                this.E.setPadding(this.D.getPaddingLeft(), this.D.getPaddingTop(), this.D.getPaddingRight(), this.D.getPaddingBottom());
                this.D.setVisibility(8);
                return;
            }
        }
        view.setVisibility(8);
    }

    public Button c(int i10) {
        if (i10 == -3) {
            return this.f208w;
        }
        if (i10 == -2) {
            return this.f204s;
        }
        if (i10 != -1) {
            return null;
        }
        return this.f200o;
    }

    public int d(int i10) {
        TypedValue typedValue = new TypedValue();
        this.f186a.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView e() {
        return this.f192g;
    }

    public void f() {
        this.f187b.setContentView(k());
        A();
    }

    public boolean h(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.k(keyEvent);
    }

    public boolean i(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.A;
        return nestedScrollView != null && nestedScrollView.k(keyEvent);
    }

    public void l(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.R.obtainMessage(i10, onClickListener);
        }
        if (i10 == -3) {
            this.f209x = charSequence;
            this.f210y = message;
            this.f211z = drawable;
        } else if (i10 == -2) {
            this.f205t = charSequence;
            this.f206u = message;
            this.f207v = drawable;
        } else if (i10 == -1) {
            this.f201p = charSequence;
            this.f202q = message;
            this.f203r = drawable;
        } else {
            throw new IllegalArgumentException("Button does not exist");
        }
    }

    public void m(int i10) {
        this.Q = i10;
    }

    public void n(View view) {
        this.G = view;
    }

    public void o(int i10) {
        this.C = null;
        this.B = i10;
        ImageView imageView = this.D;
        if (imageView == null) {
            return;
        }
        if (i10 != 0) {
            imageView.setVisibility(0);
            this.D.setImageResource(this.B);
            return;
        }
        imageView.setVisibility(8);
    }

    public void p(Drawable drawable) {
        this.C = drawable;
        this.B = 0;
        ImageView imageView = this.D;
        if (imageView == null) {
            return;
        }
        if (drawable != null) {
            imageView.setVisibility(0);
            this.D.setImageDrawable(drawable);
            return;
        }
        imageView.setVisibility(8);
    }

    public void q(CharSequence charSequence) {
        this.f191f = charSequence;
        TextView textView = this.F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void s(CharSequence charSequence) {
        this.f190e = charSequence;
        TextView textView = this.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void t(int i10) {
        this.f193h = null;
        this.f194i = i10;
        this.f199n = false;
    }

    public void u(View view) {
        this.f193h = view;
        this.f194i = 0;
        this.f199n = false;
    }

    public void v(View view, int i10, int i11, int i12, int i13) {
        this.f193h = view;
        this.f194i = 0;
        this.f199n = true;
        this.f195j = i10;
        this.f196k = i11;
        this.f197l = i12;
        this.f198m = i13;
    }
}

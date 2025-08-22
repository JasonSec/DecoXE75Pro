package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.annotation.AnyThread;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.text.n;
import java.util.Arrays;

@RequiresApi(19)
@AnyThread
@RestrictTo({RestrictTo.Scope.LIBRARY})
final class h {

    /* renamed from: f  reason: collision with root package name */
    private static final int f11326f = 1;

    /* renamed from: g  reason: collision with root package name */
    private static final int f11327g = 2;

    /* renamed from: h  reason: collision with root package name */
    private static final int f11328h = 3;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final EmojiCompat.i f11329a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final n f11330b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private EmojiCompat.d f11331c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f11332d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final int[] f11333e;

    @RequiresApi(19)
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private static final int f11334a = -1;

        private a() {
        }

        static int a(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    i10--;
                    if (i10 < 0) {
                        return z10 ? -1 : 0;
                    }
                    char charAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isHighSurrogate(charAt)) {
                            return -1;
                        }
                        i11--;
                    } else if (!Character.isSurrogate(charAt)) {
                        i11--;
                    } else if (Character.isHighSurrogate(charAt)) {
                        return -1;
                    } else {
                        z10 = true;
                    }
                }
                return i10;
            }
        }

        static int b(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    if (r7 < length) {
                        char charAt = charSequence.charAt(r7);
                        if (z10) {
                            if (!Character.isLowSurrogate(charAt)) {
                                return -1;
                            }
                            i11--;
                            i10 = r7 + 1;
                        } else if (!Character.isSurrogate(charAt)) {
                            i11--;
                            r7++;
                        } else if (Character.isLowSurrogate(charAt)) {
                            return -1;
                        } else {
                            r7++;
                            z10 = true;
                        }
                    } else if (z10) {
                        return -1;
                    } else {
                        return length;
                    }
                }
                return r7;
            }
        }
    }

    static final class b {

        /* renamed from: i  reason: collision with root package name */
        private static final int f11335i = 1;

        /* renamed from: j  reason: collision with root package name */
        private static final int f11336j = 2;

        /* renamed from: a  reason: collision with root package name */
        private int f11337a = 1;

        /* renamed from: b  reason: collision with root package name */
        private final n.a f11338b;

        /* renamed from: c  reason: collision with root package name */
        private n.a f11339c;

        /* renamed from: d  reason: collision with root package name */
        private n.a f11340d;

        /* renamed from: e  reason: collision with root package name */
        private int f11341e;

        /* renamed from: f  reason: collision with root package name */
        private int f11342f;

        /* renamed from: g  reason: collision with root package name */
        private final boolean f11343g;

        /* renamed from: h  reason: collision with root package name */
        private final int[] f11344h;

        b(n.a aVar, boolean z10, int[] iArr) {
            this.f11338b = aVar;
            this.f11339c = aVar;
            this.f11343g = z10;
            this.f11344h = iArr;
        }

        private static boolean d(int i10) {
            return i10 == 65039;
        }

        private static boolean f(int i10) {
            return i10 == 65038;
        }

        private int g() {
            this.f11337a = 1;
            this.f11339c = this.f11338b;
            this.f11342f = 0;
            return 1;
        }

        private boolean h() {
            if (this.f11339c.b().l() || d(this.f11341e)) {
                return true;
            }
            if (this.f11343g) {
                if (this.f11344h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f11344h, this.f11339c.b().b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        /* access modifiers changed from: package-private */
        public int a(int i10) {
            n.a a10 = this.f11339c.a(i10);
            int i11 = 2;
            if (this.f11337a == 2) {
                if (a10 != null) {
                    this.f11339c = a10;
                    this.f11342f++;
                } else if (!f(i10)) {
                    if (!d(i10)) {
                        if (this.f11339c.b() != null) {
                            i11 = 3;
                            if (this.f11342f != 1 || h()) {
                                this.f11340d = this.f11339c;
                                g();
                            }
                        }
                    }
                }
                this.f11341e = i10;
                return i11;
            } else if (a10 != null) {
                this.f11337a = 2;
                this.f11339c = a10;
                this.f11342f = 1;
                this.f11341e = i10;
                return i11;
            }
            i11 = g();
            this.f11341e = i10;
            return i11;
        }

        /* access modifiers changed from: package-private */
        public EmojiMetadata b() {
            return this.f11339c.b();
        }

        /* access modifiers changed from: package-private */
        public EmojiMetadata c() {
            return this.f11340d.b();
        }

        /* access modifiers changed from: package-private */
        public boolean e() {
            return this.f11337a == 2 && this.f11339c.b() != null && (this.f11342f > 1 || h());
        }
    }

    h(@NonNull n nVar, @NonNull EmojiCompat.i iVar, @NonNull EmojiCompat.d dVar, boolean z10, @Nullable int[] iArr) {
        this.f11329a = iVar;
        this.f11330b = nVar;
        this.f11331c = dVar;
        this.f11332d = z10;
        this.f11333e = iArr;
    }

    private void a(@NonNull Spannable spannable, EmojiMetadata emojiMetadata, int i10, int i11) {
        spannable.setSpan(this.f11329a.a(emojiMetadata), i10, i11, 33);
    }

    private static boolean b(@NonNull Editable editable, @NonNull KeyEvent keyEvent, boolean z10) {
        i[] iVarArr;
        if (i(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!h(selectionStart, selectionEnd) && (iVarArr = (i[]) editable.getSpans(selectionStart, selectionEnd, i.class)) != null && iVarArr.length > 0) {
            int length = iVarArr.length;
            int i10 = 0;
            while (i10 < length) {
                i iVar = iVarArr[i10];
                int spanStart = editable.getSpanStart(iVar);
                int spanEnd = editable.getSpanEnd(iVar);
                if ((!z10 || spanStart != selectionStart) && ((z10 || spanEnd != selectionStart) && (selectionStart <= spanStart || selectionStart >= spanEnd))) {
                    i10++;
                } else {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    static boolean e(@NonNull InputConnection inputConnection, @NonNull Editable editable, @IntRange(from = 0) int i10, @IntRange(from = 0) int i11, boolean z10) {
        int i12;
        int i13;
        if (editable != null && inputConnection != null && i10 >= 0 && i11 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (h(selectionStart, selectionEnd)) {
                return false;
            }
            if (z10) {
                i13 = a.a(editable, selectionStart, Math.max(i10, 0));
                i12 = a.b(editable, selectionEnd, Math.max(i11, 0));
                if (i13 == -1 || i12 == -1) {
                    return false;
                }
            } else {
                i13 = Math.max(selectionStart - i10, 0);
                i12 = Math.min(selectionEnd + i11, editable.length());
            }
            i[] iVarArr = (i[]) editable.getSpans(i13, i12, i.class);
            if (iVarArr != null && iVarArr.length > 0) {
                for (i iVar : iVarArr) {
                    int spanStart = editable.getSpanStart(iVar);
                    int spanEnd = editable.getSpanEnd(iVar);
                    i13 = Math.min(spanStart, i13);
                    i12 = Math.max(spanEnd, i12);
                }
                int max = Math.max(i13, 0);
                int min = Math.min(i12, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(max, min);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    static boolean f(@NonNull Editable editable, int i10, @NonNull KeyEvent keyEvent) {
        if (!(i10 != 67 ? i10 != 112 ? false : b(editable, keyEvent, true) : b(editable, keyEvent, false))) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    private boolean g(CharSequence charSequence, int i10, int i11, EmojiMetadata emojiMetadata) {
        if (emojiMetadata.e() == 0) {
            emojiMetadata.n(this.f11331c.a(charSequence, i10, i11, emojiMetadata.i()));
        }
        return emojiMetadata.e() == 2;
    }

    private static boolean h(int i10, int i11) {
        return i10 == -1 || i11 == -1 || i10 != i11;
    }

    private static boolean i(@NonNull KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    /* access modifiers changed from: package-private */
    public int c(@NonNull CharSequence charSequence) {
        return d(charSequence, this.f11330b.h());
    }

    /* access modifiers changed from: package-private */
    public int d(@NonNull CharSequence charSequence, int i10) {
        b bVar = new b(this.f11330b.i(), this.f11332d, this.f11333e);
        int length = charSequence.length();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < length) {
            int codePointAt = Character.codePointAt(charSequence, i11);
            int a10 = bVar.a(codePointAt);
            EmojiMetadata b10 = bVar.b();
            if (a10 == 1) {
                i11 += Character.charCount(codePointAt);
                i13 = 0;
            } else if (a10 == 2) {
                i11 += Character.charCount(codePointAt);
            } else if (a10 == 3) {
                b10 = bVar.c();
                if (b10.d() <= i10) {
                    i12++;
                }
            }
            if (b10 != null && b10.d() <= i10) {
                i13++;
            }
        }
        if (i12 != 0) {
            return 2;
        }
        if (!bVar.e() || bVar.b().d() > i10) {
            return i13 == 0 ? 0 : 2;
        }
        return 1;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0046 A[Catch:{ all -> 0x0129 }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0062 A[Catch:{ all -> 0x0129 }] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0122  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.CharSequence j(@androidx.annotation.NonNull java.lang.CharSequence r11, @androidx.annotation.IntRange(from = 0) int r12, @androidx.annotation.IntRange(from = 0) int r13, @androidx.annotation.IntRange(from = 0) int r14, boolean r15) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof androidx.emoji2.text.o
            if (r0 == 0) goto L_0x000a
            r1 = r11
            androidx.emoji2.text.o r1 = (androidx.emoji2.text.o) r1
            r1.a()
        L_0x000a:
            java.lang.Class<androidx.emoji2.text.i> r1 = androidx.emoji2.text.i.class
            if (r0 != 0) goto L_0x002c
            boolean r2 = r11 instanceof android.text.Spannable     // Catch:{ all -> 0x0129 }
            if (r2 == 0) goto L_0x0013
            goto L_0x002c
        L_0x0013:
            boolean r2 = r11 instanceof android.text.Spanned     // Catch:{ all -> 0x0129 }
            if (r2 == 0) goto L_0x002a
            r2 = r11
            android.text.Spanned r2 = (android.text.Spanned) r2     // Catch:{ all -> 0x0129 }
            int r3 = r12 + -1
            int r4 = r13 + 1
            int r2 = r2.nextSpanTransition(r3, r4, r1)     // Catch:{ all -> 0x0129 }
            if (r2 > r13) goto L_0x002a
            androidx.emoji2.text.q r2 = new androidx.emoji2.text.q     // Catch:{ all -> 0x0129 }
            r2.<init>((java.lang.CharSequence) r11)     // Catch:{ all -> 0x0129 }
            goto L_0x0034
        L_0x002a:
            r2 = 0
            goto L_0x0034
        L_0x002c:
            androidx.emoji2.text.q r2 = new androidx.emoji2.text.q     // Catch:{ all -> 0x0129 }
            r3 = r11
            android.text.Spannable r3 = (android.text.Spannable) r3     // Catch:{ all -> 0x0129 }
            r2.<init>((android.text.Spannable) r3)     // Catch:{ all -> 0x0129 }
        L_0x0034:
            r3 = 0
            if (r2 == 0) goto L_0x0060
            java.lang.Object[] r4 = r2.getSpans(r12, r13, r1)     // Catch:{ all -> 0x0129 }
            androidx.emoji2.text.i[] r4 = (androidx.emoji2.text.i[]) r4     // Catch:{ all -> 0x0129 }
            if (r4 == 0) goto L_0x0060
            int r5 = r4.length     // Catch:{ all -> 0x0129 }
            if (r5 <= 0) goto L_0x0060
            int r5 = r4.length     // Catch:{ all -> 0x0129 }
            r6 = r3
        L_0x0044:
            if (r6 >= r5) goto L_0x0060
            r7 = r4[r6]     // Catch:{ all -> 0x0129 }
            int r8 = r2.getSpanStart(r7)     // Catch:{ all -> 0x0129 }
            int r9 = r2.getSpanEnd(r7)     // Catch:{ all -> 0x0129 }
            if (r8 == r13) goto L_0x0055
            r2.removeSpan(r7)     // Catch:{ all -> 0x0129 }
        L_0x0055:
            int r12 = java.lang.Math.min(r8, r12)     // Catch:{ all -> 0x0129 }
            int r13 = java.lang.Math.max(r9, r13)     // Catch:{ all -> 0x0129 }
            int r6 = r6 + 1
            goto L_0x0044
        L_0x0060:
            if (r12 == r13) goto L_0x0120
            int r4 = r11.length()     // Catch:{ all -> 0x0129 }
            if (r12 < r4) goto L_0x006a
            goto L_0x0120
        L_0x006a:
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r14 == r4) goto L_0x007d
            if (r2 == 0) goto L_0x007d
            int r4 = r2.length()     // Catch:{ all -> 0x0129 }
            java.lang.Object[] r1 = r2.getSpans(r3, r4, r1)     // Catch:{ all -> 0x0129 }
            androidx.emoji2.text.i[] r1 = (androidx.emoji2.text.i[]) r1     // Catch:{ all -> 0x0129 }
            int r1 = r1.length     // Catch:{ all -> 0x0129 }
            int r14 = r14 - r1
        L_0x007d:
            androidx.emoji2.text.h$b r1 = new androidx.emoji2.text.h$b     // Catch:{ all -> 0x0129 }
            androidx.emoji2.text.n r4 = r10.f11330b     // Catch:{ all -> 0x0129 }
            androidx.emoji2.text.n$a r4 = r4.i()     // Catch:{ all -> 0x0129 }
            boolean r5 = r10.f11332d     // Catch:{ all -> 0x0129 }
            int[] r6 = r10.f11333e     // Catch:{ all -> 0x0129 }
            r1.<init>(r4, r5, r6)     // Catch:{ all -> 0x0129 }
            int r4 = java.lang.Character.codePointAt(r11, r12)     // Catch:{ all -> 0x0129 }
            r5 = r4
            r4 = r3
            r3 = r2
        L_0x0093:
            r2 = r12
        L_0x0094:
            if (r12 >= r13) goto L_0x00e6
            if (r4 >= r14) goto L_0x00e6
            int r6 = r1.a(r5)     // Catch:{ all -> 0x0129 }
            r7 = 1
            if (r6 == r7) goto L_0x00d4
            r7 = 2
            if (r6 == r7) goto L_0x00c8
            r7 = 3
            if (r6 == r7) goto L_0x00a6
            goto L_0x0094
        L_0x00a6:
            if (r15 != 0) goto L_0x00b2
            androidx.emoji2.text.EmojiMetadata r6 = r1.c()     // Catch:{ all -> 0x0129 }
            boolean r6 = r10.g(r11, r2, r12, r6)     // Catch:{ all -> 0x0129 }
            if (r6 != 0) goto L_0x0093
        L_0x00b2:
            if (r3 != 0) goto L_0x00be
            androidx.emoji2.text.q r3 = new androidx.emoji2.text.q     // Catch:{ all -> 0x0129 }
            android.text.SpannableString r6 = new android.text.SpannableString     // Catch:{ all -> 0x0129 }
            r6.<init>(r11)     // Catch:{ all -> 0x0129 }
            r3.<init>((android.text.Spannable) r6)     // Catch:{ all -> 0x0129 }
        L_0x00be:
            androidx.emoji2.text.EmojiMetadata r6 = r1.c()     // Catch:{ all -> 0x0129 }
            r10.a(r3, r6, r2, r12)     // Catch:{ all -> 0x0129 }
            int r4 = r4 + 1
            goto L_0x0093
        L_0x00c8:
            int r6 = java.lang.Character.charCount(r5)     // Catch:{ all -> 0x0129 }
            int r12 = r12 + r6
            if (r12 >= r13) goto L_0x0094
            int r5 = java.lang.Character.codePointAt(r11, r12)     // Catch:{ all -> 0x0129 }
            goto L_0x0094
        L_0x00d4:
            int r12 = java.lang.Character.codePointAt(r11, r2)     // Catch:{ all -> 0x0129 }
            int r12 = java.lang.Character.charCount(r12)     // Catch:{ all -> 0x0129 }
            int r2 = r2 + r12
            if (r2 >= r13) goto L_0x00e4
            int r12 = java.lang.Character.codePointAt(r11, r2)     // Catch:{ all -> 0x0129 }
            r5 = r12
        L_0x00e4:
            r12 = r2
            goto L_0x0094
        L_0x00e6:
            boolean r13 = r1.e()     // Catch:{ all -> 0x0129 }
            if (r13 == 0) goto L_0x0109
            if (r4 >= r14) goto L_0x0109
            if (r15 != 0) goto L_0x00fa
            androidx.emoji2.text.EmojiMetadata r13 = r1.b()     // Catch:{ all -> 0x0129 }
            boolean r13 = r10.g(r11, r2, r12, r13)     // Catch:{ all -> 0x0129 }
            if (r13 != 0) goto L_0x0109
        L_0x00fa:
            if (r3 != 0) goto L_0x0102
            androidx.emoji2.text.q r13 = new androidx.emoji2.text.q     // Catch:{ all -> 0x0129 }
            r13.<init>((java.lang.CharSequence) r11)     // Catch:{ all -> 0x0129 }
            r3 = r13
        L_0x0102:
            androidx.emoji2.text.EmojiMetadata r13 = r1.b()     // Catch:{ all -> 0x0129 }
            r10.a(r3, r13, r2, r12)     // Catch:{ all -> 0x0129 }
        L_0x0109:
            if (r3 == 0) goto L_0x0117
            android.text.Spannable r12 = r3.b()     // Catch:{ all -> 0x0129 }
            if (r0 == 0) goto L_0x0116
            androidx.emoji2.text.o r11 = (androidx.emoji2.text.o) r11
            r11.d()
        L_0x0116:
            return r12
        L_0x0117:
            if (r0 == 0) goto L_0x011f
            r12 = r11
            androidx.emoji2.text.o r12 = (androidx.emoji2.text.o) r12
            r12.d()
        L_0x011f:
            return r11
        L_0x0120:
            if (r0 == 0) goto L_0x0128
            r12 = r11
            androidx.emoji2.text.o r12 = (androidx.emoji2.text.o) r12
            r12.d()
        L_0x0128:
            return r11
        L_0x0129:
            r12 = move-exception
            if (r0 == 0) goto L_0x0131
            androidx.emoji2.text.o r11 = (androidx.emoji2.text.o) r11
            r11.d()
        L_0x0131:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.emoji2.text.h.j(java.lang.CharSequence, int, int, int, boolean):java.lang.CharSequence");
    }
}

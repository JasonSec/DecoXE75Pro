package com.caverock.androidsvg;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.drawable.PictureDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.caverock.androidsvg.f;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;

public class SVGImageView extends ImageView {

    /* renamed from: c  reason: collision with root package name */
    private static Method f20109c;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public SVG f20110a = null;

    /* renamed from: b  reason: collision with root package name */
    private g f20111b = new g();

    private class b extends AsyncTask<Integer, Integer, SVG> {

        /* renamed from: a  reason: collision with root package name */
        private Context f20112a;

        /* renamed from: b  reason: collision with root package name */
        private int f20113b;

        b(Context context, int i10) {
            this.f20112a = context;
            this.f20113b = i10;
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public SVG doInBackground(Integer... numArr) {
            try {
                return SVG.v(this.f20112a, this.f20113b);
            } catch (SVGParseException e10) {
                Log.e("SVGImageView", String.format("Error loading resource 0x%x: %s", new Object[]{Integer.valueOf(this.f20113b), e10.getMessage()}));
                return null;
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: b */
        public void onPostExecute(SVG svg) {
            SVG unused = SVGImageView.this.f20110a = svg;
            SVGImageView.this.c();
        }
    }

    private class c extends AsyncTask<InputStream, Integer, SVG> {
        private c() {
        }

        /* access modifiers changed from: protected */
        /* renamed from: a */
        public SVG doInBackground(InputStream... inputStreamArr) {
            try {
                SVG u10 = SVG.u(inputStreamArr[0]);
                try {
                    inputStreamArr[0].close();
                } catch (IOException unused) {
                }
                return u10;
            } catch (SVGParseException e10) {
                Log.e("SVGImageView", "Parse error loading URI: " + e10.getMessage());
                try {
                    inputStreamArr[0].close();
                    return null;
                } catch (IOException unused2) {
                    return null;
                }
            } catch (Throwable th2) {
                try {
                    inputStreamArr[0].close();
                } catch (IOException unused3) {
                }
                throw th2;
            }
        }

        /* access modifiers changed from: protected */
        /* renamed from: b */
        public void onPostExecute(SVG svg) {
            SVG unused = SVGImageView.this.f20110a = svg;
            SVGImageView.this.c();
        }
    }

    static {
        Class<View> cls = View.class;
        try {
            f20109c = cls.getMethod("setLayerType", new Class[]{Integer.TYPE, Paint.class});
        } catch (NoSuchMethodException unused) {
        }
    }

    public SVGImageView(Context context) {
        super(context);
    }

    public SVGImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        d(attributeSet, 0);
    }

    public SVGImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        d(attributeSet, i10);
    }

    /* access modifiers changed from: private */
    public void c() {
        SVG svg = this.f20110a;
        if (svg != null) {
            Picture L = svg.L(this.f20111b);
            g();
            setImageDrawable(new PictureDrawable(L));
        }
    }

    private void d(AttributeSet attributeSet, int i10) {
        if (!isInEditMode()) {
            TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, f.b.SVGImageView, i10, 0);
            try {
                String string = obtainStyledAttributes.getString(f.b.SVGImageView_css);
                if (string != null) {
                    this.f20111b.b(string);
                }
                int resourceId = obtainStyledAttributes.getResourceId(f.b.SVGImageView_svg, -1);
                if (resourceId != -1) {
                    setImageResource(resourceId);
                    return;
                }
                String string2 = obtainStyledAttributes.getString(f.b.SVGImageView_svg);
                if (string2 != null) {
                    if (f(Uri.parse(string2))) {
                        obtainStyledAttributes.recycle();
                        return;
                    } else if (e(string2)) {
                        obtainStyledAttributes.recycle();
                        return;
                    } else {
                        setFromString(string2);
                    }
                }
                obtainStyledAttributes.recycle();
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
    }

    private boolean e(String str) {
        try {
            InputStream open = getContext().getAssets().open(str);
            new c().execute(new InputStream[]{open});
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    private boolean f(Uri uri) {
        try {
            InputStream openInputStream = getContext().getContentResolver().openInputStream(uri);
            new c().execute(new InputStream[]{openInputStream});
            return true;
        } catch (FileNotFoundException unused) {
            return false;
        }
    }

    private void g() {
        if (f20109c != null) {
            try {
                int i10 = View.class.getField("LAYER_TYPE_SOFTWARE").getInt(new View(getContext()));
                f20109c.invoke(this, new Object[]{Integer.valueOf(i10), null});
            } catch (Exception e10) {
                Log.w("SVGImageView", "Unexpected failure calling setLayerType", e10);
            }
        }
    }

    private void setFromString(String str) {
        try {
            this.f20110a = SVG.x(str);
            c();
        } catch (SVGParseException unused) {
            Log.e("SVGImageView", "Could not find SVG at: " + str);
        }
    }

    public void setCSS(String str) {
        this.f20111b.b(str);
        c();
    }

    public void setImageAsset(String str) {
        if (!e(str)) {
            Log.e("SVGImageView", "File not found: " + str);
        }
    }

    public void setImageResource(int i10) {
        new b(getContext(), i10).execute(new Integer[0]);
    }

    public void setImageURI(Uri uri) {
        if (!f(uri)) {
            Log.e("SVGImageView", "File not found: " + uri);
        }
    }

    public void setSVG(SVG svg) {
        if (svg != null) {
            this.f20110a = svg;
            c();
            return;
        }
        throw new IllegalArgumentException("Null value passed to setSVG()");
    }

    public void setSVG(SVG svg, String str) {
        if (svg != null) {
            this.f20110a = svg;
            this.f20111b.b(str);
            c();
            return;
        }
        throw new IllegalArgumentException("Null value passed to setSVG()");
    }
}

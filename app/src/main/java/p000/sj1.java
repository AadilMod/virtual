package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class sj1 extends Drawable implements dg2 {

    /* JADX INFO: renamed from: K */
    public static final Paint f11985K;

    /* JADX INFO: renamed from: L */
    public static final rj1[] f11986L;

    /* JADX INFO: renamed from: A */
    public PorterDuffColorFilter f11987A;

    /* JADX INFO: renamed from: B */
    public final RectF f11988B;

    /* JADX INFO: renamed from: C */
    public final boolean f11989C;

    /* JADX INFO: renamed from: D */
    public boolean f11990D;

    /* JADX INFO: renamed from: E */
    public sf2 f11991E;

    /* JADX INFO: renamed from: F */
    public xi2 f11992F;

    /* JADX INFO: renamed from: G */
    public final wi2[] f11993G;

    /* JADX INFO: renamed from: H */
    public float[] f11994H;

    /* JADX INFO: renamed from: I */
    public float[] f11995I;

    /* JADX INFO: renamed from: J */
    public ij1 f11996J;

    /* JADX INFO: renamed from: a */
    public final C0777qv f11997a;

    /* JADX INFO: renamed from: b */
    public qj1 f11998b;

    /* JADX INFO: renamed from: c */
    public final bg2[] f11999c;

    /* JADX INFO: renamed from: d */
    public final bg2[] f12000d;

    /* JADX INFO: renamed from: e */
    public final BitSet f12001e;

    /* JADX INFO: renamed from: f */
    public boolean f12002f;

    /* JADX INFO: renamed from: m */
    public boolean f12003m;

    /* JADX INFO: renamed from: n */
    public final Matrix f12004n;

    /* JADX INFO: renamed from: o */
    public final Path f12005o;

    /* JADX INFO: renamed from: p */
    public final Path f12006p;

    /* JADX INFO: renamed from: q */
    public final RectF f12007q;

    /* JADX INFO: renamed from: r */
    public final RectF f12008r;

    /* JADX INFO: renamed from: s */
    public final Region f12009s;

    /* JADX INFO: renamed from: t */
    public final Region f12010t;

    /* JADX INFO: renamed from: u */
    public final Paint f12011u;

    /* JADX INFO: renamed from: v */
    public final Paint f12012v;

    /* JADX INFO: renamed from: w */
    public final qf2 f12013w;

    /* JADX INFO: renamed from: x */
    public final my0 f12014x;

    /* JADX INFO: renamed from: y */
    public final uf2 f12015y;

    /* JADX INFO: renamed from: z */
    public PorterDuffColorFilter f12016z;

    static {
        Paint paint = new Paint(1);
        f11985K = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        f11986L = new rj1[4];
        int i = 0;
        while (true) {
            rj1[] rj1VarArr = f11986L;
            if (i >= rj1VarArr.length) {
                return;
            }
            rj1VarArr[i] = new rj1(i);
            i++;
        }
    }

    public sj1(qj1 qj1Var) {
        this.f11997a = new C0777qv(this, 25);
        this.f11999c = new bg2[4];
        this.f12000d = new bg2[4];
        this.f12001e = new BitSet(8);
        this.f12004n = new Matrix();
        this.f12005o = new Path();
        this.f12006p = new Path();
        this.f12007q = new RectF();
        this.f12008r = new RectF();
        this.f12009s = new Region();
        this.f12010t = new Region();
        Paint paint = new Paint(1);
        this.f12011u = paint;
        Paint paint2 = new Paint(1);
        this.f12012v = paint2;
        this.f12013w = new qf2();
        this.f12015y = uf2.m7689b();
        this.f11988B = new RectF();
        this.f11989C = true;
        this.f11990D = true;
        this.f11993G = new wi2[4];
        this.f11998b = qj1Var;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m7311r();
        m7309p(getState());
        this.f12014x = new my0(this, 22);
    }

    /* JADX INFO: renamed from: a */
    public final void m7295a(RectF rectF, Path path) {
        this.f12015y.m7690a(this.f11998b.f11003a.mo6988c(), this.f11994H, this.f11998b.f11011i, rectF, this.f12014x, path);
        if (this.f11998b.f11010h != 1.0f) {
            Matrix matrix = this.f12004n;
            matrix.reset();
            float f = this.f11998b.f11010h;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f11988B, true);
    }

    /* JADX INFO: renamed from: b */
    public final float m7296b(RectF rectF, sf2 sf2Var, float[] fArr) {
        if (fArr == null) {
            if (sf2Var.m7275h(rectF)) {
                return sf2Var.f11949e.mo4631a(rectF);
            }
            return -1.0f;
        }
        if (this.f11990D) {
            return fArr[0];
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: c */
    public final void m7297c(Canvas canvas) {
        if (this.f12001e.cardinality() > 0) {
            Log.w("sj1", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i = this.f11998b.f11017o;
        Path path = this.f12005o;
        qf2 qf2Var = this.f12013w;
        if (i != 0) {
            canvas.drawPath(path, qf2Var.f10893a);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            bg2 bg2Var = this.f11999c[i2];
            int i3 = this.f11998b.f11016n;
            Matrix matrix = bg2.f1286b;
            bg2Var.mo1044a(matrix, qf2Var, i3, canvas);
            this.f12000d[i2].mo1044a(matrix, qf2Var, this.f11998b.f11016n, canvas);
        }
        if (this.f11989C) {
            int iSin = (int) (Math.sin(Math.toRadians(0.0d)) * ((double) this.f11998b.f11017o));
            int iCos = (int) (Math.cos(Math.toRadians(0.0d)) * ((double) this.f11998b.f11017o));
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(path, f11985K);
            canvas.translate(iSin, iCos);
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo6628d(Canvas canvas) {
        sf2 sf2Var = this.f11991E;
        float[] fArr = this.f11995I;
        RectF rectFM7298e = m7298e();
        RectF rectF = this.f12008r;
        rectF.set(rectFM7298e);
        float fM7300g = m7300g();
        rectF.inset(fM7300g, fM7300g);
        float fM7296b = m7296b(rectF, sf2Var, fArr);
        Paint paint = this.f12012v;
        if (fM7296b < 0.0f) {
            canvas.drawPath(this.f12006p, paint);
        } else {
            float f = fM7296b * this.f11998b.f11011i;
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f;
        PorterDuffColorFilter porterDuffColorFilter = this.f12016z;
        Paint paint = this.f12011u;
        paint.setColorFilter(porterDuffColorFilter);
        int alpha = paint.getAlpha();
        int i = this.f11998b.f11013k;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.f11987A;
        Paint paint2 = this.f12012v;
        paint2.setColorFilter(porterDuffColorFilter2);
        paint2.setStrokeWidth(this.f11998b.f11012j);
        int alpha2 = paint2.getAlpha();
        int i2 = this.f11998b.f11013k;
        paint2.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        boolean z = m7301h() || !m7304k();
        Paint.Style style = this.f11998b.f11018p;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            boolean z2 = this.f12002f;
            Path path = this.f12005o;
            if (z2) {
                if (z) {
                    m7295a(m7298e(), path);
                }
                this.f12002f = false;
            }
            if (m7301h()) {
                canvas.save();
                canvas.translate((int) (((double) this.f11998b.f11017o) * Math.sin(Math.toRadians(0.0d))), (int) (Math.cos(Math.toRadians(0.0d)) * ((double) this.f11998b.f11017o)));
                if (this.f11989C) {
                    Rect bounds = getBounds();
                    RectF rectF = this.f11988B;
                    int iWidth = (int) (rectF.width() - bounds.width());
                    int iHeight = (int) (rectF.height() - bounds.height());
                    if (iWidth < 0 || iHeight < 0) {
                        throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path. extra width: " + iWidth + " extra height: " + iHeight + " path bounds: " + rectF);
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f11998b.f11016n * 2) + ((int) rectF.width()) + iWidth, (this.f11998b.f11016n * 2) + ((int) rectF.height()) + iHeight, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                    int i3 = bounds.left;
                    f = 0.0f;
                    int i4 = this.f11998b.f11016n;
                    float f2 = (i3 - i4) - iWidth;
                    float f3 = (bounds.top - i4) - iHeight;
                    canvas2.translate(-f2, -f3);
                    m7297c(canvas2);
                    canvas.drawBitmap(bitmapCreateBitmap, f2, f3, (Paint) null);
                    bitmapCreateBitmap.recycle();
                    canvas.restore();
                } else {
                    m7297c(canvas);
                    canvas.restore();
                    f = 0.0f;
                }
            } else {
                f = 0.0f;
            }
            sf2 sf2VarMo6988c = this.f11998b.f11003a.mo6988c();
            float[] fArr = this.f11994H;
            RectF rectFM7298e = m7298e();
            float fM7296b = m7296b(rectFM7298e, sf2VarMo6988c, fArr);
            if (fM7296b >= f) {
                float f4 = fM7296b * this.f11998b.f11011i;
                canvas.drawRoundRect(rectFM7298e, f4, f4, paint);
            } else {
                canvas.drawPath(path, paint);
            }
        } else {
            f = 0.0f;
        }
        if (m7302i()) {
            if (this.f12003m) {
                sf2 sf2VarM7299f = m7299f();
                C1019xd c1019xdM7276i = sf2VarM7299f.m7276i();
                InterfaceC1002wx interfaceC1002wx = sf2VarM7299f.f11949e;
                C0777qv c0777qv = this.f11997a;
                c1019xdM7276i.f14353f = c0777qv.m6870z(interfaceC1002wx);
                c1019xdM7276i.f14354g = c0777qv.m6870z(sf2VarM7299f.f11950f);
                c1019xdM7276i.f14356i = c0777qv.m6870z(sf2VarM7299f.f11952h);
                c1019xdM7276i.f14355h = c0777qv.m6870z(sf2VarM7299f.f11951g);
                this.f11991E = c1019xdM7276i.m8534d();
                float[] fArr2 = this.f11994H;
                if (fArr2 != null) {
                    if (this.f11995I == null) {
                        this.f11995I = new float[fArr2.length];
                    }
                    float fM7300g = m7300g();
                    int i5 = 0;
                    while (true) {
                        float[] fArr3 = this.f11994H;
                        if (i5 >= fArr3.length) {
                            break;
                        }
                        this.f11995I[i5] = Math.max(f, fArr3[i5] - fM7300g);
                        i5++;
                    }
                } else {
                    this.f11995I = null;
                }
                if (z) {
                    sf2 sf2Var = this.f11991E;
                    float[] fArr4 = this.f11995I;
                    float f5 = this.f11998b.f11011i;
                    RectF rectFM7298e2 = m7298e();
                    RectF rectF2 = this.f12008r;
                    rectF2.set(rectFM7298e2);
                    float fM7300g2 = m7300g();
                    rectF2.inset(fM7300g2, fM7300g2);
                    this.f12015y.m7690a(sf2Var, fArr4, f5, rectF2, null, this.f12006p);
                }
                this.f12003m = false;
            }
            mo6628d(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    /* JADX INFO: renamed from: e */
    public final RectF m7298e() {
        Rect bounds = getBounds();
        RectF rectF = this.f12007q;
        rectF.set(bounds);
        return rectF;
    }

    /* JADX INFO: renamed from: f */
    public final sf2 m7299f() {
        return this.f11998b.f11003a.mo6988c();
    }

    /* JADX INFO: renamed from: g */
    public final float m7300g() {
        if (m7302i()) {
            return this.f12012v.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f11998b.f11013k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f11998b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        this.f11998b.getClass();
        RectF rectFM7298e = m7298e();
        if (rectFM7298e.isEmpty()) {
            return;
        }
        float fM7296b = m7296b(rectFM7298e, this.f11998b.f11003a.mo6988c(), this.f11994H);
        if (fM7296b >= 0.0f) {
            outline.setRoundRect(getBounds(), fM7296b * this.f11998b.f11011i);
            return;
        }
        boolean z = this.f12002f;
        Path path = this.f12005o;
        if (z) {
            m7295a(rectFM7298e, path);
            this.f12002f = false;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            oc0.m5845a(outline, path);
            return;
        }
        if (i >= 29) {
            try {
                nc0.m5604a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            nc0.m5604a(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f11998b.f11009g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f12009s;
        region.set(bounds);
        RectF rectFM7298e = m7298e();
        Path path = this.f12005o;
        m7295a(rectFM7298e, path);
        Region region2 = this.f12010t;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7301h() {
        qj1 qj1Var = this.f11998b;
        qj1Var.getClass();
        return qj1Var.f11016n > 0 && !m7304k() && !this.f12005o.isConvex() && Build.VERSION.SDK_INT < 29;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m7302i() {
        Paint.Style style = this.f11998b.f11018p;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f12012v.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f12002f = true;
        this.f12003m = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f11998b.f11007e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.f11998b.getClass();
        ColorStateList colorStateList2 = this.f11998b.f11006d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f11998b.f11005c;
        return (colorStateList3 != null && colorStateList3.isStateful()) || this.f11998b.f11003a.mo6989d();
    }

    /* JADX INFO: renamed from: j */
    public final void m7303j(Context context) {
        this.f11998b.f11004b = new ce0(context);
        m7312s();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m7304k() {
        if (this.f11998b.f11003a.mo6987b(getState()).m7275h(m7298e())) {
            return this.f11994H == null || this.f11990D;
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final void m7305l(xi2 xi2Var) {
        if (this.f11992F == xi2Var) {
            return;
        }
        this.f11992F = xi2Var;
        int i = 0;
        while (true) {
            wi2[] wi2VarArr = this.f11993G;
            if (i >= wi2VarArr.length) {
                m7310q(getState(), true);
                invalidateSelf();
                return;
            }
            if (wi2VarArr[i] == null) {
                wi2VarArr[i] = new wi2(this, f11986L[i]);
            }
            wi2 wi2Var = wi2VarArr[i];
            xi2 xi2Var2 = new xi2();
            xi2Var2.m8560a((float) xi2Var.f14433b);
            double d = xi2Var.f14432a;
            xi2Var2.m8561b((float) (d * d));
            wi2Var.f13924k = xi2Var2;
            i++;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m7306m(float f) {
        qj1 qj1Var = this.f11998b;
        if (qj1Var.f11015m != f) {
            qj1Var.f11015m = f;
            m7312s();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f11998b = new qj1(this.f11998b);
        return this;
    }

    /* JADX INFO: renamed from: n */
    public final void m7307n(ColorStateList colorStateList) {
        qj1 qj1Var = this.f11998b;
        if (qj1Var.f11005c != colorStateList) {
            qj1Var.f11005c = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m7308o(rf2 rf2Var) {
        if (rf2Var instanceof sf2) {
            setShapeAppearanceModel((sf2) rf2Var);
            return;
        }
        tj2 tj2Var = (tj2) rf2Var;
        qj1 qj1Var = this.f11998b;
        if (qj1Var.f11003a != tj2Var) {
            qj1Var.f11003a = tj2Var;
            m7310q(getState(), true);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f12002f = true;
        this.f12003m = true;
        super.onBoundsChange(rect);
        if (!this.f11998b.f11003a.mo6989d() || rect.isEmpty()) {
            return;
        }
        int[] state = getState();
        boolean z = false;
        for (wi2 wi2Var : this.f11993G) {
            if (wi2Var != null && wi2Var.f13919f) {
                z = true;
                break;
            }
        }
        m7310q(state, true ^ z);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.f11998b.f11003a.mo6989d()) {
            m7310q(iArr, false);
        }
        boolean z = m7309p(iArr) || m7311r();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m7309p(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f11998b.f11005c == null || color2 == (colorForState2 = this.f11998b.f11005c.getColorForState(iArr, (color2 = (paint2 = this.f12011u).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.f11998b.f11006d == null || color == (colorForState = this.f11998b.f11006d.getColorForState(iArr, (color = (paint = this.f12012v).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX INFO: renamed from: q */
    public final void m7310q(int[] iArr, boolean z) {
        boolean z2;
        InterfaceC1002wx interfaceC1002wx;
        RectF rectFM7298e = m7298e();
        if (!this.f11998b.f11003a.mo6989d() || rectFM7298e.isEmpty()) {
            return;
        }
        int i = 0;
        boolean z3 = z | (this.f11992F == null);
        if (this.f11994H == null) {
            this.f11994H = new float[4];
        }
        sf2 sf2VarMo6987b = this.f11998b.f11003a.mo6987b(iArr);
        float[] fArr = this.f11994H;
        if (fArr.length > 1) {
            float f = fArr[0];
            int i2 = 1;
            while (true) {
                if (i2 < fArr.length) {
                    if (fArr[i2] == f) {
                        i2++;
                    }
                } else if (sf2VarMo6987b.m7275h(m7298e())) {
                    z2 = true;
                }
                z2 = false;
            }
        } else if (sf2VarMo6987b.m7275h(m7298e())) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f11990D = z2;
        if (!z2) {
            this.f12002f = true;
            this.f12003m = true;
        }
        while (i < 4) {
            this.f12015y.getClass();
            if (i == 1) {
                interfaceC1002wx = sf2VarMo6987b.f11951g;
            } else if (i != 2) {
                interfaceC1002wx = i != 3 ? sf2VarMo6987b.f11950f : sf2VarMo6987b.f11949e;
            } else {
                interfaceC1002wx = sf2VarMo6987b.f11952h;
            }
            float fMo4631a = interfaceC1002wx.mo4631a(rectFM7298e);
            if (z3) {
                this.f11994H[i] = fMo4631a;
            }
            wi2[] wi2VarArr = this.f11993G;
            wi2 wi2Var = wi2VarArr[i];
            if (wi2Var != null) {
                wi2Var.m8273a(fMo4631a);
                if (z3) {
                    wi2VarArr[i].m8275d();
                }
            }
            i++;
        }
        if (z3) {
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: r */
    public final boolean m7311r() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f12016z;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f11987A;
        qj1 qj1Var = this.f11998b;
        ColorStateList colorStateList = qj1Var.f11007e;
        PorterDuff.Mode mode = qj1Var.f11008f;
        if (colorStateList == null || mode == null) {
            int color = this.f12011u.getColor();
            qj1 qj1Var2 = this.f11998b;
            float f = qj1Var2.f11015m + 0.0f + qj1Var2.f11014l;
            ce0 ce0Var = qj1Var2.f11004b;
            int iM1380a = ce0Var != null ? ce0Var.m1380a(color, f) : color;
            porterDuffColorFilter = iM1380a != color ? new PorterDuffColorFilter(iM1380a, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int colorForState = colorStateList.getColorForState(getState(), 0);
            qj1 qj1Var3 = this.f11998b;
            float f2 = qj1Var3.f11015m + 0.0f + qj1Var3.f11014l;
            ce0 ce0Var2 = qj1Var3.f11004b;
            if (ce0Var2 != null) {
                colorForState = ce0Var2.m1380a(colorForState, f2);
            }
            porterDuffColorFilter = new PorterDuffColorFilter(colorForState, mode);
        }
        this.f12016z = porterDuffColorFilter;
        this.f11998b.getClass();
        this.f11987A = null;
        this.f11998b.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.f12016z) && Objects.equals(porterDuffColorFilter3, this.f11987A)) ? false : true;
    }

    /* JADX INFO: renamed from: s */
    public final void m7312s() {
        qj1 qj1Var = this.f11998b;
        float f = qj1Var.f11015m + 0.0f;
        qj1Var.f11016n = (int) Math.ceil(0.75f * f);
        this.f11998b.f11017o = (int) Math.ceil(f * 0.25f);
        m7311r();
        if (m7301h() || !m7304k()) {
            invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        qj1 qj1Var = this.f11998b;
        if (qj1Var.f11013k != i) {
            qj1Var.f11013k = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f11998b.getClass();
        super.invalidateSelf();
    }

    @Override // p000.dg2
    public final void setShapeAppearanceModel(sf2 sf2Var) {
        this.f11998b.f11003a = sf2Var;
        this.f11994H = null;
        this.f11995I = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f11998b.f11007e = colorStateList;
        m7311r();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        qj1 qj1Var = this.f11998b;
        if (qj1Var.f11008f != mode) {
            qj1Var.f11008f = mode;
            m7311r();
            super.invalidateSelf();
        }
    }

    public sj1(sf2 sf2Var) {
        this(new qj1(sf2Var));
    }

    public sj1(rf2 rf2Var) {
        this(new qj1(rf2Var));
    }

    public sj1() {
        this(new sf2());
    }
}

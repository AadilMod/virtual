package p000;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class yx2 {

    /* JADX INFO: renamed from: p */
    public static final Matrix f15153p = new Matrix();

    /* JADX INFO: renamed from: a */
    public final Path f15154a;

    /* JADX INFO: renamed from: b */
    public final Path f15155b;

    /* JADX INFO: renamed from: c */
    public final Matrix f15156c;

    /* JADX INFO: renamed from: d */
    public Paint f15157d;

    /* JADX INFO: renamed from: e */
    public Paint f15158e;

    /* JADX INFO: renamed from: f */
    public PathMeasure f15159f;

    /* JADX INFO: renamed from: g */
    public final vx2 f15160g;

    /* JADX INFO: renamed from: h */
    public float f15161h;

    /* JADX INFO: renamed from: i */
    public float f15162i;

    /* JADX INFO: renamed from: j */
    public float f15163j;

    /* JADX INFO: renamed from: k */
    public float f15164k;

    /* JADX INFO: renamed from: l */
    public int f15165l;

    /* JADX INFO: renamed from: m */
    public String f15166m;

    /* JADX INFO: renamed from: n */
    public Boolean f15167n;

    /* JADX INFO: renamed from: o */
    public final C0942va f15168o;

    public yx2(yx2 yx2Var) {
        this.f15156c = new Matrix();
        this.f15161h = 0.0f;
        this.f15162i = 0.0f;
        this.f15163j = 0.0f;
        this.f15164k = 0.0f;
        this.f15165l = 255;
        this.f15166m = null;
        this.f15167n = null;
        C0942va c0942va = new C0942va(0);
        this.f15168o = c0942va;
        this.f15160g = new vx2(yx2Var.f15160g, c0942va);
        this.f15154a = new Path(yx2Var.f15154a);
        this.f15155b = new Path(yx2Var.f15155b);
        this.f15161h = yx2Var.f15161h;
        this.f15162i = yx2Var.f15162i;
        this.f15163j = yx2Var.f15163j;
        this.f15164k = yx2Var.f15164k;
        this.f15165l = yx2Var.f15165l;
        this.f15166m = yx2Var.f15166m;
        String str = yx2Var.f15166m;
        if (str != null) {
            c0942va.put(str, this);
        }
        this.f15167n = yx2Var.f15167n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m8985a(vx2 vx2Var, Matrix matrix, Canvas canvas, int i, int i2) {
        int i3;
        float f;
        int i4;
        Matrix matrix2 = vx2Var.f13638a;
        ArrayList arrayList = vx2Var.f13639b;
        matrix2.set(matrix);
        Matrix matrix3 = vx2Var.f13638a;
        matrix3.preConcat(vx2Var.f13647j);
        canvas.save();
        char c = 0;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            wx2 wx2Var = (wx2) arrayList.get(i5);
            if (wx2Var instanceof vx2) {
                m8985a((vx2) wx2Var, matrix3, canvas, i, i2);
            } else {
                if (wx2Var instanceof xx2) {
                    xx2 xx2Var = (xx2) wx2Var;
                    float f2 = i / this.f15163j;
                    float f3 = i2 / this.f15164k;
                    float fMin = Math.min(f2, f3);
                    Matrix matrix4 = this.f15156c;
                    matrix4.set(matrix3);
                    matrix4.postScale(f2, f3);
                    float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                    matrix3.mapVectors(fArr);
                    float fHypot = (float) Math.hypot(fArr[c], fArr[1]);
                    boolean z = c;
                    i3 = i5;
                    float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                    float f4 = (fArr[z ? 1 : 0] * fArr[3]) - (fArr[1] * fArr[2]);
                    float fMax = Math.max(fHypot, fHypot2);
                    float fAbs = fMax > 0.0f ? Math.abs(f4) / fMax : 0.0f;
                    if (fAbs != 0.0f) {
                        Path path = this.f15154a;
                        path.reset();
                        jw1[] jw1VarArr = xx2Var.f14620a;
                        if (jw1VarArr != null) {
                            jw1.m4603b(jw1VarArr, path);
                        }
                        Path path2 = this.f15155b;
                        path2.reset();
                        if (xx2Var instanceof tx2) {
                            path2.setFillType(xx2Var.f14622c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            path2.addPath(path, matrix4);
                            canvas.clipPath(path2);
                        } else {
                            ux2 ux2Var = (ux2) xx2Var;
                            float f5 = ux2Var.f13035i;
                            if (f5 != 0.0f || ux2Var.f13036j != 1.0f) {
                                float f6 = ux2Var.f13037k;
                                float f7 = (f5 + f6) % 1.0f;
                                float f8 = (ux2Var.f13036j + f6) % 1.0f;
                                if (this.f15159f == null) {
                                    this.f15159f = new PathMeasure();
                                }
                                this.f15159f.setPath(path, z);
                                float length = this.f15159f.getLength();
                                float f9 = f7 * length;
                                float f10 = f8 * length;
                                path.reset();
                                PathMeasure pathMeasure = this.f15159f;
                                if (f9 > f10) {
                                    pathMeasure.getSegment(f9, length, path, true);
                                    f = 0.0f;
                                    this.f15159f.getSegment(0.0f, f10, path, true);
                                } else {
                                    f = 0.0f;
                                    pathMeasure.getSegment(f9, f10, path, true);
                                }
                                path.rLineTo(f, f);
                            }
                            path2.addPath(path, matrix4);
                            d10 d10Var = ux2Var.f13032f;
                            float f11 = 255.0f;
                            if (((Shader) d10Var.f2810c) == null && d10Var.f2809b == 0) {
                                f11 = 255.0f;
                                i4 = 16777215;
                            } else {
                                if (this.f15158e == null) {
                                    i4 = 16777215;
                                    Paint paint = new Paint(1);
                                    this.f15158e = paint;
                                    paint.setStyle(Paint.Style.FILL);
                                } else {
                                    i4 = 16777215;
                                }
                                Paint paint2 = this.f15158e;
                                Shader shader = (Shader) d10Var.f2810c;
                                if (shader != null) {
                                    shader.setLocalMatrix(matrix4);
                                    paint2.setShader(shader);
                                    paint2.setAlpha(Math.round(ux2Var.f13034h * 255.0f));
                                } else {
                                    paint2.setShader(null);
                                    paint2.setAlpha(255);
                                    int i6 = d10Var.f2809b;
                                    float f12 = ux2Var.f13034h;
                                    PorterDuff.Mode mode = by2.f1491p;
                                    paint2.setColor((i6 & i4) | (((int) (Color.alpha(i6) * f12)) << 24));
                                }
                                paint2.setColorFilter(null);
                                path2.setFillType(ux2Var.f14622c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                canvas.drawPath(path2, paint2);
                            }
                            d10 d10Var2 = ux2Var.f13030d;
                            if (((Shader) d10Var2.f2810c) != null || d10Var2.f2809b != 0) {
                                if (this.f15157d == null) {
                                    Paint paint3 = new Paint(1);
                                    this.f15157d = paint3;
                                    paint3.setStyle(Paint.Style.STROKE);
                                }
                                Paint paint4 = this.f15157d;
                                Paint.Join join = ux2Var.f13039m;
                                if (join != null) {
                                    paint4.setStrokeJoin(join);
                                }
                                Paint.Cap cap = ux2Var.f13038l;
                                if (cap != null) {
                                    paint4.setStrokeCap(cap);
                                }
                                paint4.setStrokeMiter(ux2Var.f13040n);
                                Shader shader2 = (Shader) d10Var2.f2810c;
                                if (shader2 != null) {
                                    shader2.setLocalMatrix(matrix4);
                                    paint4.setShader(shader2);
                                    paint4.setAlpha(Math.round(ux2Var.f13033g * f11));
                                } else {
                                    paint4.setShader(null);
                                    paint4.setAlpha(255);
                                    int i7 = d10Var2.f2809b;
                                    float f13 = ux2Var.f13033g;
                                    PorterDuff.Mode mode2 = by2.f1491p;
                                    paint4.setColor((i7 & i4) | (((int) (Color.alpha(i7) * f13)) << 24));
                                }
                                paint4.setColorFilter(null);
                                paint4.setStrokeWidth(ux2Var.f13031e * fMin * fAbs);
                                canvas.drawPath(path2, paint4);
                            }
                        }
                    }
                }
                i5 = i3 + 1;
                c = 0;
            }
            i3 = i5;
            i5 = i3 + 1;
            c = 0;
        }
        canvas.restore();
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f15165l;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public void setRootAlpha(int i) {
        this.f15165l = i;
    }

    public yx2() {
        this.f15156c = new Matrix();
        this.f15161h = 0.0f;
        this.f15162i = 0.0f;
        this.f15163j = 0.0f;
        this.f15164k = 0.0f;
        this.f15165l = 255;
        this.f15166m = null;
        this.f15167n = null;
        this.f15168o = new C0942va(0);
        this.f15160g = new vx2();
        this.f15154a = new Path();
        this.f15155b = new Path();
    }
}

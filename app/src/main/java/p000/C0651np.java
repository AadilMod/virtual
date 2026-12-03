package p000;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: renamed from: np */
/* JADX INFO: loaded from: classes.dex */
public final class C0651np {

    /* JADX INFO: renamed from: a */
    public final RectF f8610a = new RectF();

    /* JADX INFO: renamed from: b */
    public final Paint f8611b;

    /* JADX INFO: renamed from: c */
    public final Paint f8612c;

    /* JADX INFO: renamed from: d */
    public final Paint f8613d;

    /* JADX INFO: renamed from: e */
    public float f8614e;

    /* JADX INFO: renamed from: f */
    public float f8615f;

    /* JADX INFO: renamed from: g */
    public float f8616g;

    /* JADX INFO: renamed from: h */
    public float f8617h;

    /* JADX INFO: renamed from: i */
    public int[] f8618i;

    /* JADX INFO: renamed from: j */
    public int f8619j;

    /* JADX INFO: renamed from: k */
    public float f8620k;

    /* JADX INFO: renamed from: l */
    public float f8621l;

    /* JADX INFO: renamed from: m */
    public float f8622m;

    /* JADX INFO: renamed from: n */
    public boolean f8623n;

    /* JADX INFO: renamed from: o */
    public Path f8624o;

    /* JADX INFO: renamed from: p */
    public float f8625p;

    /* JADX INFO: renamed from: q */
    public float f8626q;

    /* JADX INFO: renamed from: r */
    public int f8627r;

    /* JADX INFO: renamed from: s */
    public int f8628s;

    /* JADX INFO: renamed from: t */
    public int f8629t;

    /* JADX INFO: renamed from: u */
    public int f8630u;

    public C0651np() {
        Paint paint = new Paint();
        this.f8611b = paint;
        Paint paint2 = new Paint();
        this.f8612c = paint2;
        Paint paint3 = new Paint();
        this.f8613d = paint3;
        this.f8614e = 0.0f;
        this.f8615f = 0.0f;
        this.f8616g = 0.0f;
        this.f8617h = 5.0f;
        this.f8625p = 1.0f;
        this.f8629t = 255;
        paint.setStrokeCap(Paint.Cap.SQUARE);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        paint3.setColor(0);
    }

    /* JADX INFO: renamed from: a */
    public final void m5665a(int i) {
        this.f8619j = i;
        this.f8630u = this.f8618i[i];
    }
}

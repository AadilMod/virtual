package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public abstract class uc0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC1059yg f12736a;

    /* JADX INFO: renamed from: b */
    public final Path f12737b;

    /* JADX INFO: renamed from: c */
    public final Path f12738c;

    /* JADX INFO: renamed from: d */
    public final PathMeasure f12739d;

    /* JADX INFO: renamed from: e */
    public final Matrix f12740e;

    public uc0(AbstractC1059yg abstractC1059yg) {
        Path path = new Path();
        this.f12737b = path;
        this.f12738c = new Path();
        this.f12739d = new PathMeasure(path, false);
        this.f12736a = abstractC1059yg;
        this.f12740e = new Matrix();
    }

    /* JADX INFO: renamed from: h */
    public static float m7682h(float[] fArr) {
        return (float) Math.toDegrees(Math.atan2(fArr[1], fArr[0]));
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo3438a(Canvas canvas, Rect rect, float f, boolean z, boolean z2);

    /* JADX INFO: renamed from: b */
    public abstract void mo3439b(Canvas canvas, Paint paint, int i, int i2);

    /* JADX INFO: renamed from: c */
    public abstract void mo3440c(Canvas canvas, Paint paint, sc0 sc0Var, int i);

    /* JADX INFO: renamed from: d */
    public abstract void mo3441d(Canvas canvas, Paint paint, float f, float f2, int i, int i2, int i3);

    /* JADX INFO: renamed from: e */
    public abstract int mo3442e();

    /* JADX INFO: renamed from: f */
    public abstract int mo3443f();

    /* JADX INFO: renamed from: g */
    public abstract void mo3444g();
}

package p000;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Toast;
import java.io.File;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class qo0 extends View {

    /* JADX INFO: renamed from: a */
    public final Activity f11069a;

    /* JADX INFO: renamed from: b */
    public final File f11070b;

    /* JADX INFO: renamed from: c */
    public final float f11071c;

    /* JADX INFO: renamed from: d */
    public final int f11072d;

    /* JADX INFO: renamed from: e */
    public final int f11073e;

    /* JADX INFO: renamed from: f */
    public final int f11074f;

    /* JADX INFO: renamed from: m */
    public final int f11075m;

    /* JADX INFO: renamed from: n */
    public final Paint f11076n;

    /* JADX INFO: renamed from: o */
    public final Path f11077o;

    /* JADX INFO: renamed from: p */
    public final float f11078p;

    /* JADX INFO: renamed from: q */
    public float f11079q;

    /* JADX INFO: renamed from: r */
    public float f11080r;

    /* JADX INFO: renamed from: s */
    public int f11081s;

    /* JADX INFO: renamed from: t */
    public int f11082t;

    /* JADX INFO: renamed from: u */
    public boolean f11083u;

    /* JADX INFO: renamed from: v */
    public boolean f11084v;

    /* JADX INFO: renamed from: w */
    public boolean f11085w;

    /* JADX INFO: renamed from: x */
    public final RunnableC0479j1 f11086x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo0(Activity activity, File file) {
        super(activity);
        file.getClass();
        this.f11069a = activity;
        this.f11070b = file;
        float f = getResources().getDisplayMetrics().density;
        this.f11071c = f;
        int i = (int) (46.0f * f);
        this.f11072d = i;
        float f2 = 8.0f * f;
        int i2 = (int) f2;
        this.f11073e = i2;
        this.f11074f = i;
        this.f11075m = (i * 2) + i2;
        this.f11076n = new Paint(1);
        this.f11077o = new Path();
        this.f11078p = f2;
        this.f11086x = new RunnableC0479j1(this, 13);
    }

    /* JADX INFO: renamed from: a */
    public final void m6831a(Canvas canvas, float f, int i, Path path) {
        float f2 = this.f11072d;
        float f3 = f2 / 2.0f;
        float f4 = f + f3;
        Paint.Style style = Paint.Style.FILL;
        Paint paint = this.f11076n;
        paint.setStyle(style);
        paint.setColor(-218103809);
        float f5 = this.f11071c;
        canvas.drawCircle(f3, f4, f3 - f5, paint);
        paint.setStyle(Paint.Style.STROKE);
        float f6 = f5 * 2.0f;
        paint.setStrokeWidth(f6);
        paint.setColor(i);
        canvas.drawCircle(f3, f4, f3 - f6, paint);
        if (path == null) {
            return;
        }
        float f7 = 0.56f * f2;
        Matrix matrix = new Matrix();
        float f8 = f7 / 24.0f;
        matrix.setScale(f8, f8);
        float f9 = (f2 - f7) / 2.0f;
        matrix.postTranslate(f9, f + f9);
        Path path2 = this.f11077o;
        path2.reset();
        path.transform(matrix, path2);
        paint.setStyle(style);
        paint.setColor(i);
        canvas.drawPath(path2, paint);
    }

    /* JADX INFO: renamed from: b */
    public final WindowManager.LayoutParams m6832b() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels - this.f11074f;
        if (i < 0) {
            i = 0;
        }
        int i2 = displayMetrics.heightPixels - this.f11075m;
        int i3 = i2 >= 0 ? i2 : 0;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(this.f11074f, this.f11075m, 2, 808, -3);
        layoutParams.gravity = 8388659;
        int i4 = ro0.f11618b;
        if (i4 == Integer.MIN_VALUE) {
            i4 = i - ((int) (8.0f * this.f11071c));
        }
        layoutParams.x = gf2.m3355d(i4, i);
        int i5 = ro0.f11619c;
        if (i5 == Integer.MIN_VALUE) {
            i5 = (int) (displayMetrics.heightPixels * 0.3f);
        }
        layoutParams.y = gf2.m3355d(i5, i3);
        layoutParams.setTitle("AadilLogButton");
        return layoutParams;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        postDelayed(this.f11086x, 600L);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f11086x);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        File file = C0661nz.f8742a;
        m6831a(canvas, 0.0f, C0661nz.m5703A(this.f11070b) ? -1754827 : -15378218, (Path) ro0.f11623g.m4182a());
        m6831a(canvas, this.f11072d + this.f11073e, this.f11085w ? -1754827 : -15378218, (Path) ro0.f11624h.m4182a());
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i = this.f11072d;
        float f = this.f11078p;
        final Activity activity = this.f11069a;
        motionEvent.getClass();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        final int i2 = 0;
        if (layoutParams2 == null) {
            return false;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int actionMasked = motionEvent.getActionMasked();
        final int i3 = 1;
        if (actionMasked == 0) {
            this.f11084v = true;
            this.f11079q = motionEvent.getRawX();
            this.f11080r = motionEvent.getRawY();
            this.f11081s = layoutParams2.x;
            this.f11082t = layoutParams2.y;
            this.f11083u = false;
            return true;
        }
        if (actionMasked == 1) {
            this.f11084v = false;
            if (!this.f11083u) {
                if (motionEvent.getY() < i) {
                    File file = C0661nz.f8742a;
                    File file2 = this.f11070b;
                    boolean zM5703A = C0661nz.m5703A(file2);
                    new Thread(new RunnableC1077yy(1, this, !zM5703A)).start();
                    Toast.makeText(activity, !zM5703A ? "Logging ON: ".concat(C0661nz.m5741r(C0661nz.m5744u(file2))) : "Logging OFF", 0).show();
                    postDelayed(new Runnable(this) { // from class: oo0

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ qo0 f9887b;

                        {
                            this.f9887b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i4 = i2;
                            qo0 qo0Var = this.f9887b;
                            switch (i4) {
                                case 0:
                                    qo0Var.invalidate();
                                    break;
                                default:
                                    qo0Var.invalidate();
                                    break;
                            }
                        }
                    }, 150L);
                    postDelayed(new Runnable(this) { // from class: oo0

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ qo0 f9887b;

                        {
                            this.f9887b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i4 = i3;
                            qo0 qo0Var = this.f9887b;
                            switch (i4) {
                                case 0:
                                    qo0Var.invalidate();
                                    break;
                                default:
                                    qo0Var.invalidate();
                                    break;
                            }
                        }
                    }, 600L);
                    return true;
                }
                if (motionEvent.getY() > (this.f11073e / 2) + i && !this.f11085w) {
                    this.f11085w = true;
                    invalidate();
                    Toast.makeText(activity, "Clearing logs...", 0).show();
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    new Thread(new Runnable() { // from class: no0
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z;
                            qo0 qo0Var = this.f8602a;
                            long j = jCurrentTimeMillis;
                            Activity activity2 = activity;
                            try {
                                File file3 = C0661nz.f8742a;
                                C0661nz.m5731h(qo0Var.f11070b);
                                z = true;
                            } catch (Throwable unused) {
                                z = false;
                            }
                            long jCurrentTimeMillis2 = 700 - (System.currentTimeMillis() - j);
                            if (jCurrentTimeMillis2 < 0) {
                                jCurrentTimeMillis2 = 0;
                            }
                            qo0Var.postDelayed(new po0(qo0Var, activity2, z), jCurrentTimeMillis2);
                        }
                    }).start();
                }
            }
        } else if (actionMasked == 2) {
            float rawX = motionEvent.getRawX() - this.f11079q;
            float rawY = motionEvent.getRawY() - this.f11080r;
            if (!this.f11083u && (Math.abs(rawX) > f || Math.abs(rawY) > f)) {
                this.f11083u = true;
            }
            if (this.f11083u) {
                int i4 = (int) (this.f11081s + rawX);
                int i5 = displayMetrics.widthPixels - this.f11074f;
                if (i5 < 0) {
                    i5 = 0;
                }
                layoutParams2.x = gf2.m3355d(i4, i5);
                int i6 = (int) (this.f11082t + rawY);
                int i7 = displayMetrics.heightPixels - this.f11075m;
                int iM3355d = gf2.m3355d(i6, i7 >= 0 ? i7 : 0);
                layoutParams2.y = iM3355d;
                WeakHashMap weakHashMap = ro0.f11617a;
                ro0.f11618b = layoutParams2.x;
                ro0.f11619c = iM3355d;
                try {
                    activity.getWindowManager().updateViewLayout(this, layoutParams2);
                    return true;
                } catch (Throwable unused) {
                }
            }
        } else if (actionMasked == 3) {
            this.f11084v = false;
            return true;
        }
        return true;
    }
}

package p000;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ae1 implements View.OnTouchListener {

    /* JADX INFO: renamed from: x */
    public static final int f208x = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: a */
    public final C0639nd f209a;

    /* JADX INFO: renamed from: b */
    public final AccelerateInterpolator f210b;

    /* JADX INFO: renamed from: c */
    public final yc0 f211c;

    /* JADX INFO: renamed from: d */
    public RunnableC0479j1 f212d;

    /* JADX INFO: renamed from: e */
    public final float[] f213e;

    /* JADX INFO: renamed from: f */
    public final float[] f214f;

    /* JADX INFO: renamed from: m */
    public final int f215m;

    /* JADX INFO: renamed from: n */
    public final int f216n;

    /* JADX INFO: renamed from: o */
    public final float[] f217o;

    /* JADX INFO: renamed from: p */
    public final float[] f218p;

    /* JADX INFO: renamed from: q */
    public final float[] f219q;

    /* JADX INFO: renamed from: r */
    public boolean f220r;

    /* JADX INFO: renamed from: s */
    public boolean f221s;

    /* JADX INFO: renamed from: t */
    public boolean f222t;

    /* JADX INFO: renamed from: u */
    public boolean f223u;

    /* JADX INFO: renamed from: v */
    public boolean f224v;

    /* JADX INFO: renamed from: w */
    public final yc0 f225w;

    public ae1(yc0 yc0Var) {
        C0639nd c0639nd = new C0639nd();
        c0639nd.f8383e = Long.MIN_VALUE;
        c0639nd.f8385g = -1L;
        c0639nd.f8384f = 0L;
        this.f209a = c0639nd;
        this.f210b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f213e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f214f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f217o = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f218p = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f219q = fArr5;
        this.f211c = yc0Var;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        this.f215m = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f216n = f208x;
        c0639nd.f8379a = 500;
        c0639nd.f8380b = 500;
        this.f225w = yc0Var;
    }

    /* JADX INFO: renamed from: b */
    public static float m170b(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    /* JADX INFO: renamed from: a */
    public final float m171a(int i, float f, float f2, float f3) {
        float fM170b;
        float interpolation;
        float fM170b2 = m170b(this.f213e[i] * f2, 0.0f, this.f214f[i]);
        float fM172c = m172c(f2 - f, fM170b2) - m172c(f, fM170b2);
        AccelerateInterpolator accelerateInterpolator = this.f210b;
        if (fM172c >= 0.0f) {
            if (fM172c > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fM172c);
            } else {
                fM170b = 0.0f;
            }
            if (fM170b == 0.0f) {
                return 0.0f;
            }
            float f4 = this.f217o[i];
            float f5 = this.f218p[i];
            float f6 = this.f219q[i];
            float f7 = f4 * f3;
            return fM170b > 0.0f ? m170b(fM170b * f7, f5, f6) : -m170b((-fM170b) * f7, f5, f6);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fM172c);
        fM170b = m170b(interpolation, -1.0f, 1.0f);
        if (fM170b == 0.0f) {
            return 0.0f;
        }
        float f8 = this.f217o[i];
        float f9 = this.f218p[i];
        float f10 = this.f219q[i];
        float f11 = f8 * f3;
        if (fM170b > 0.0f) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final float m172c(float f, float f2) {
        if (f2 != 0.0f) {
            int i = this.f215m;
            if (i == 0 || i == 1) {
                if (f < f2) {
                    if (f >= 0.0f) {
                        return 1.0f - (f / f2);
                    }
                    if (this.f223u && i == 1) {
                        return 1.0f;
                    }
                }
            } else if (i == 2 && f < 0.0f) {
                return f / (-f2);
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public final void m173d() {
        int i = 0;
        if (this.f221s) {
            this.f223u = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        C0639nd c0639nd = this.f209a;
        int i2 = (int) (jCurrentAnimationTimeMillis - c0639nd.f8383e);
        int i3 = c0639nd.f8380b;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        c0639nd.f8387i = i;
        c0639nd.f8386h = c0639nd.m5605a(jCurrentAnimationTimeMillis);
        c0639nd.f8385g = jCurrentAnimationTimeMillis;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m174e() {
        yc0 yc0Var;
        int count;
        C0639nd c0639nd = this.f209a;
        float f = c0639nd.f8382d;
        int iAbs = (int) (f / Math.abs(f));
        Math.abs(c0639nd.f8381c);
        if (iAbs != 0 && (count = (yc0Var = this.f225w).getCount()) != 0) {
            int childCount = yc0Var.getChildCount();
            int firstVisiblePosition = yc0Var.getFirstVisiblePosition();
            int i = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && yc0Var.getChildAt(0).getTop() >= 0)) : !(i >= count && yc0Var.getChildAt(childCount - 1).getBottom() <= yc0Var.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0014, code lost:
    
        if (r0 != 3) goto L29;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        if (this.f224v) {
            int actionMasked = motionEvent.getActionMasked();
            int i2 = 3;
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                    }
                }
                m173d();
                return false;
            }
            this.f222t = true;
            this.f220r = false;
            float x = motionEvent.getX();
            float width = view.getWidth();
            yc0 yc0Var = this.f211c;
            float fM171a = m171a(0, x, width, yc0Var.getWidth());
            float fM171a2 = m171a(1, motionEvent.getY(), view.getHeight(), yc0Var.getHeight());
            C0639nd c0639nd = this.f209a;
            c0639nd.f8381c = fM171a;
            c0639nd.f8382d = fM171a2;
            if (!this.f223u && m174e()) {
                if (this.f212d == null) {
                    this.f212d = new RunnableC0479j1(this, i2);
                }
                this.f223u = true;
                this.f221s = true;
                if (this.f220r || (i = this.f216n) <= 0) {
                    this.f212d.run();
                } else {
                    RunnableC0479j1 runnableC0479j1 = this.f212d;
                    long j = i;
                    WeakHashMap weakHashMap = fz2.f4305a;
                    yc0Var.postOnAnimationDelayed(runnableC0479j1, j);
                }
                this.f220r = true;
            }
        }
        return false;
    }
}

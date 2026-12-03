package p000;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class px0 {

    /* JADX INFO: renamed from: a */
    public final lj2 f10541a;

    /* JADX INFO: renamed from: b */
    public final Handler f10542b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f10543c;

    /* JADX INFO: renamed from: d */
    public final z72 f10544d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC0533ki f10545e;

    /* JADX INFO: renamed from: f */
    public boolean f10546f;

    /* JADX INFO: renamed from: g */
    public boolean f10547g;

    /* JADX INFO: renamed from: h */
    public t72 f10548h;

    /* JADX INFO: renamed from: i */
    public nx0 f10549i;

    /* JADX INFO: renamed from: j */
    public boolean f10550j;

    /* JADX INFO: renamed from: k */
    public nx0 f10551k;

    /* JADX INFO: renamed from: l */
    public Bitmap f10552l;

    /* JADX INFO: renamed from: m */
    public nx0 f10553m;

    /* JADX INFO: renamed from: n */
    public int f10554n;

    /* JADX INFO: renamed from: o */
    public int f10555o;

    /* JADX INFO: renamed from: p */
    public int f10556p;

    public px0(ComponentCallbacks2C0115a componentCallbacks2C0115a, lj2 lj2Var, int i, int i2, Bitmap bitmap) {
        InterfaceC0533ki interfaceC0533ki = componentCallbacks2C0115a.f1832a;
        ey0 ey0Var = componentCallbacks2C0115a.f1834c;
        Context baseContext = ey0Var.getBaseContext();
        z72 z72VarM110e = ComponentCallbacks2C0115a.m1490b(baseContext).m110e(baseContext);
        Context baseContext2 = ey0Var.getBaseContext();
        t72 t72VarM7452x = ComponentCallbacks2C0115a.m1490b(baseContext2).m110e(baseContext2).m9080l(Bitmap.class).mo7449a(z72.f15286q).mo7449a(((c82) ((c82) ((c82) new c82().m9167d(t90.f12307b)).m9184v()).m9178p()).m9171i(i, i2));
        this.f10543c = new ArrayList();
        this.f10544d = z72VarM110e;
        Handler handler = new Handler(Looper.getMainLooper(), new ox0(this, 0));
        this.f10545e = interfaceC0533ki;
        this.f10542b = handler;
        this.f10548h = t72VarM7452x;
        this.f10541a = lj2Var;
        m6601c(hu2.f5232b, bitmap);
    }

    /* JADX INFO: renamed from: a */
    public final void m6599a() {
        int i;
        int i2;
        if (!this.f10546f || this.f10547g) {
            return;
        }
        nx0 nx0Var = this.f10553m;
        if (nx0Var != null) {
            this.f10553m = null;
            m6600b(nx0Var);
            return;
        }
        this.f10547g = true;
        lj2 lj2Var = this.f10541a;
        qx0 qx0Var = lj2Var.f7300l;
        int i3 = qx0Var.f11260c;
        if (i3 <= 0 || (i2 = lj2Var.f7299k) < 0) {
            i = 0;
        } else {
            i = (i2 < 0 || i2 >= i3) ? -1 : ((mx0) qx0Var.f11262e.get(i2)).f8094i;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) i);
        int i4 = (lj2Var.f7299k + 1) % lj2Var.f7300l.f11260c;
        lj2Var.f7299k = i4;
        this.f10551k = new nx0(this.f10542b, i4, jUptimeMillis);
        t72 t72VarM7448E = this.f10548h.mo7449a((c82) new c82().m9177o(new xs1(Double.valueOf(Math.random())))).m7448E(lj2Var);
        t72VarM7448E.m7445B(this.f10551k, t72VarM7448E);
    }

    /* JADX INFO: renamed from: b */
    public final void m6600b(nx0 nx0Var) {
        this.f10547g = false;
        boolean z = this.f10550j;
        Handler handler = this.f10542b;
        if (z) {
            handler.obtainMessage(2, nx0Var).sendToTarget();
            return;
        }
        if (!this.f10546f) {
            this.f10553m = nx0Var;
            return;
        }
        if (nx0Var.f8720m != null) {
            Bitmap bitmap = this.f10552l;
            if (bitmap != null) {
                this.f10545e.mo4707k(bitmap);
                this.f10552l = null;
            }
            nx0 nx0Var2 = this.f10549i;
            this.f10549i = nx0Var;
            ArrayList arrayList = this.f10543c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                jx0 jx0Var = (jx0) arrayList.get(size);
                Object callback = jx0Var.getCallback();
                while (callback instanceof Drawable) {
                    callback = ((Drawable) callback).getCallback();
                }
                if (callback == null) {
                    jx0Var.stop();
                    jx0Var.invalidateSelf();
                } else {
                    jx0Var.invalidateSelf();
                    px0 px0Var = (px0) jx0Var.f6438a.f15251b;
                    nx0 nx0Var3 = px0Var.f10549i;
                    if ((nx0Var3 != null ? nx0Var3.f8718e : -1) == px0Var.f10541a.f7300l.f11260c - 1) {
                        jx0Var.f6443f++;
                    }
                    int i = jx0Var.f6444m;
                    if (i != -1 && jx0Var.f6443f >= i) {
                        jx0Var.stop();
                    }
                }
            }
            if (nx0Var2 != null) {
                handler.obtainMessage(2, nx0Var2).sendToTarget();
            }
        }
        m6599a();
    }

    /* JADX INFO: renamed from: c */
    public final void m6601c(hs2 hs2Var, Bitmap bitmap) {
        f40.m2929f(hs2Var, "Argument must not be null");
        f40.m2929f(bitmap, "Argument must not be null");
        this.f10552l = bitmap;
        this.f10548h = this.f10548h.mo7449a(new c82().m9181s(hs2Var, true));
        this.f10554n = iw2.m4264n(bitmap);
        this.f10555o = bitmap.getWidth();
        this.f10556p = bitmap.getHeight();
    }
}

package p000;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a51 extends rc0 {

    /* JADX INFO: renamed from: t */
    public final uc0 f59t;

    /* JADX INFO: renamed from: u */
    public AbstractC0746q1 f60u;

    /* JADX INFO: renamed from: v */
    public by2 f61v;

    public a51(Context context, AbstractC1059yg abstractC1059yg, uc0 uc0Var, AbstractC0746q1 abstractC0746q1) {
        super(context, abstractC1059yg);
        this.f59t = uc0Var;
        this.f60u = abstractC0746q1;
        abstractC0746q1.f10621a = this;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x011c  */
    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        by2 by2Var;
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(this.f11459r)) {
            C0338f6 c0338f6 = this.f11450c;
            AbstractC1059yg abstractC1059yg = this.f11449b;
            if (c0338f6 != null && Settings.Global.getFloat(this.f11448a.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f && (by2Var = this.f61v) != null) {
                by2Var.setBounds(getBounds());
                this.f61v.setTint(abstractC1059yg.f14951e[0]);
                this.f61v.draw(canvas);
                return;
            }
            canvas.save();
            Rect bounds = getBounds();
            float fM6945b = m6945b();
            ObjectAnimator objectAnimator = this.f11451d;
            boolean z = objectAnimator != null && objectAnimator.isRunning();
            ObjectAnimator objectAnimator2 = this.f11452e;
            boolean z2 = objectAnimator2 != null && objectAnimator2.isRunning();
            uc0 uc0Var = this.f59t;
            uc0Var.f12736a.mo1377d();
            uc0Var.mo3438a(canvas, bounds, fM6945b, z, z2);
            int i2 = abstractC1059yg.f14955i;
            int i3 = this.f11458q;
            boolean z3 = (abstractC1059yg instanceof cd1) || ((abstractC1059yg instanceof C0733pp) && ((C0733pp) abstractC1059yg).f10432u);
            boolean z4 = z3 && i2 == 0 && !abstractC1059yg.m8855b(false);
            Paint paint = this.f11457p;
            if (!z4) {
                if (z3) {
                    sc0 sc0Var = (sc0) ((ArrayList) this.f60u.f10622b).get(0);
                    ArrayList arrayList = (ArrayList) this.f60u.f10622b;
                    sc0 sc0Var2 = (sc0) arrayList.get(arrayList.size() - 1);
                    uc0 uc0Var2 = this.f59t;
                    if (uc0Var2 instanceof sc1) {
                        i = i2;
                        uc0Var2.mo3441d(canvas, paint, 0.0f, sc0Var.f11898a, abstractC1059yg.f14952f, i3, i);
                        this.f59t.mo3441d(canvas, paint, sc0Var2.f11899b, 1.0f, abstractC1059yg.f14952f, i3, i);
                    } else {
                        i = i2;
                        canvas.save();
                        canvas.rotate(sc0Var2.f11904g);
                        this.f59t.mo3441d(canvas, paint, sc0Var2.f11899b, sc0Var.f11898a + 1.0f, abstractC1059yg.f14952f, i3, i);
                        canvas.restore();
                    }
                }
                for (int i4 = 0; i4 < ((ArrayList) this.f60u.f10622b).size(); i4++) {
                    sc0 sc0Var3 = (sc0) ((ArrayList) this.f60u.f10622b).get(i4);
                    sc0Var3.f11903f = m6946c();
                    this.f59t.mo3440c(canvas, paint, sc0Var3, this.f11458q);
                    if (i4 <= 0 && !z4 && z3) {
                        this.f59t.mo3441d(canvas, paint, ((sc0) ((ArrayList) this.f60u.f10622b).get(i4 - 1)).f11899b, sc0Var3.f11898a, abstractC1059yg.f14952f, i3, i);
                    }
                }
                canvas.restore();
            }
            this.f59t.mo3441d(canvas, paint, 0.0f, 1.0f, abstractC1059yg.f14952f, i3, 0);
            i = i2;
            while (i4 < ((ArrayList) this.f60u.f10622b).size()) {
                sc0 sc0Var4 = (sc0) ((ArrayList) this.f60u.f10622b).get(i4);
                sc0Var4.f11903f = m6946c();
                this.f59t.mo3440c(canvas, paint, sc0Var4, this.f11458q);
                if (i4 <= 0) {
                }
            }
            canvas.restore();
        }
    }

    @Override // p000.rc0
    /* JADX INFO: renamed from: e */
    public final boolean mo91e(boolean z, boolean z2, boolean z3) {
        by2 by2Var;
        boolean zMo91e = super.mo91e(z, z2, z3);
        if (this.f11450c != null && Settings.Global.getFloat(this.f11448a.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f && (by2Var = this.f61v) != null) {
            return by2Var.setVisible(z, z2);
        }
        if (!isRunning()) {
            this.f60u.mo4183c();
        }
        if (z && z3) {
            this.f60u.mo4187p();
        }
        return zMo91e;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f59t.mo3442e();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f59t.mo3443f();
    }
}

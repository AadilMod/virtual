package p000;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class kx0 implements j82, r51 {

    /* JADX INFO: renamed from: a */
    public final Drawable f6988a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f6989b;

    public kx0(Drawable drawable, int i) {
        this.f6989b = i;
        f40.m2929f(drawable, "Argument must not be null");
        this.f6988a = drawable;
    }

    @Override // p000.r51
    /* JADX INFO: renamed from: a */
    public void mo4899a() {
        int i = this.f6989b;
        Drawable drawable = this.f6988a;
        switch (i) {
            case 0:
                ((px0) ((jx0) drawable).f6438a.f15251b).f10552l.prepareToDraw();
                break;
            default:
                if (drawable instanceof BitmapDrawable) {
                    ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
                } else if (drawable instanceof jx0) {
                    ((px0) ((jx0) drawable).f6438a.f15251b).f10552l.prepareToDraw();
                }
                break;
        }
    }

    @Override // p000.j82
    /* JADX INFO: renamed from: b */
    public final int mo3707b() {
        int i = this.f6989b;
        Drawable drawable = this.f6988a;
        switch (i) {
            case 0:
                px0 px0Var = (px0) ((jx0) drawable).f6438a.f15251b;
                lj2 lj2Var = px0Var.f10541a;
                return (lj2Var.f7298j.length * 4) + lj2Var.f7292d.limit() + lj2Var.f7297i.length + px0Var.f10554n;
            default:
                return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
        }
    }

    @Override // p000.j82
    /* JADX INFO: renamed from: c */
    public final Class mo3708c() {
        switch (this.f6989b) {
            case 0:
                return jx0.class;
            default:
                return this.f6988a.getClass();
        }
    }

    @Override // p000.j82
    /* JADX INFO: renamed from: e */
    public final void mo3710e() {
        cw1 cw1Var;
        cw1 cw1Var2;
        cw1 cw1Var3;
        switch (this.f6989b) {
            case 0:
                jx0 jx0Var = (jx0) this.f6988a;
                jx0Var.stop();
                jx0Var.f6441d = true;
                px0 px0Var = (px0) jx0Var.f6438a.f15251b;
                z72 z72Var = px0Var.f10544d;
                px0Var.f10543c.clear();
                Bitmap bitmap = px0Var.f10552l;
                if (bitmap != null) {
                    px0Var.f10545e.mo4707k(bitmap);
                    px0Var.f10552l = null;
                }
                px0Var.f10546f = false;
                nx0 nx0Var = px0Var.f10549i;
                if (nx0Var != null) {
                    z72Var.m9081m(nx0Var);
                    px0Var.f10549i = null;
                }
                nx0 nx0Var2 = px0Var.f10551k;
                if (nx0Var2 != null) {
                    z72Var.m9081m(nx0Var2);
                    px0Var.f10551k = null;
                }
                nx0 nx0Var3 = px0Var.f10553m;
                if (nx0Var3 != null) {
                    z72Var.m9081m(nx0Var3);
                    px0Var.f10553m = null;
                }
                lj2 lj2Var = px0Var.f10541a;
                te0 te0Var = lj2Var.f7291c;
                lj2Var.f7300l = null;
                byte[] bArr = lj2Var.f7297i;
                if (bArr != null && (cw1Var3 = (cw1) te0Var.f12360c) != null) {
                    cw1Var3.m2053y(bArr);
                }
                int[] iArr = lj2Var.f7298j;
                if (iArr != null && (cw1Var2 = (cw1) te0Var.f12360c) != null) {
                    cw1Var2.m2053y(iArr);
                }
                Bitmap bitmap2 = lj2Var.f7301m;
                if (bitmap2 != null) {
                    ((InterfaceC0533ki) te0Var.f12359b).mo4707k(bitmap2);
                }
                lj2Var.f7301m = null;
                lj2Var.f7292d = null;
                lj2Var.f7307s = null;
                byte[] bArr2 = lj2Var.f7293e;
                if (bArr2 != null && (cw1Var = (cw1) te0Var.f12360c) != null) {
                    cw1Var.m2053y(bArr2);
                }
                px0Var.f10550j = true;
                break;
        }
    }

    @Override // p000.j82
    public final Object get() {
        Drawable drawable = this.f6988a;
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable : constantState.newDrawable();
    }

    /* JADX INFO: renamed from: d */
    private final void m4898d() {
    }
}

package p000;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: renamed from: li */
/* JADX INFO: loaded from: classes.dex */
public final class C0570li implements j82, r51 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7274a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f7275b;

    /* JADX INFO: renamed from: c */
    public final Object f7276c;

    public C0570li(InterfaceC0533ki interfaceC0533ki, Bitmap bitmap) {
        f40.m2929f(bitmap, "Bitmap must not be null");
        this.f7275b = bitmap;
        f40.m2929f(interfaceC0533ki, "BitmapPool must not be null");
        this.f7276c = interfaceC0533ki;
    }

    /* JADX INFO: renamed from: d */
    public static C0570li m5055d(InterfaceC0533ki interfaceC0533ki, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new C0570li(interfaceC0533ki, bitmap);
    }

    @Override // p000.r51
    /* JADX INFO: renamed from: a */
    public final void mo4899a() {
        switch (this.f7274a) {
            case 0:
                ((Bitmap) this.f7275b).prepareToDraw();
                break;
            default:
                j82 j82Var = (j82) this.f7276c;
                if (j82Var instanceof r51) {
                    ((r51) j82Var).mo4899a();
                }
                break;
        }
    }

    @Override // p000.j82
    /* JADX INFO: renamed from: b */
    public final int mo3707b() {
        switch (this.f7274a) {
            case 0:
                return iw2.m4264n((Bitmap) this.f7275b);
            default:
                return ((j82) this.f7276c).mo3707b();
        }
    }

    @Override // p000.j82
    /* JADX INFO: renamed from: c */
    public final Class mo3708c() {
        switch (this.f7274a) {
            case 0:
                return Bitmap.class;
            default:
                return BitmapDrawable.class;
        }
    }

    @Override // p000.j82
    /* JADX INFO: renamed from: e */
    public final void mo3710e() {
        switch (this.f7274a) {
            case 0:
                ((InterfaceC0533ki) this.f7276c).mo4707k((Bitmap) this.f7275b);
                break;
            default:
                ((j82) this.f7276c).mo3710e();
                break;
        }
    }

    @Override // p000.j82
    public final Object get() {
        switch (this.f7274a) {
            case 0:
                return (Bitmap) this.f7275b;
            default:
                return new BitmapDrawable((Resources) this.f7275b, (Bitmap) ((j82) this.f7276c).get());
        }
    }

    public C0570li(Resources resources, j82 j82Var) {
        f40.m2929f(resources, "Argument must not be null");
        this.f7275b = resources;
        f40.m2929f(j82Var, "Argument must not be null");
        this.f7276c = j82Var;
    }
}

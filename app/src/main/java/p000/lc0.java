package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class lc0 implements hs2 {

    /* JADX INFO: renamed from: b */
    public final hs2 f7177b;

    /* JADX INFO: renamed from: c */
    public final boolean f7178c;

    public lc0(hs2 hs2Var, boolean z) {
        this.f7177b = hs2Var;
        this.f7178c = z;
    }

    @Override // p000.hs2
    /* JADX INFO: renamed from: a */
    public final j82 mo3121a(Context context, j82 j82Var, int i, int i2) {
        InterfaceC0533ki interfaceC0533ki = ComponentCallbacks2C0115a.m1489a(context).f1832a;
        Drawable drawable = (Drawable) j82Var.get();
        C0570li c0570liM5165j = lt2.m5165j(interfaceC0533ki, drawable, i, i2);
        if (c0570liM5165j == null) {
            if (!this.f7178c) {
                return j82Var;
            }
            pt1.m6579m(drawable, " to a Bitmap", "Unable to convert ");
            return null;
        }
        j82 j82VarMo3121a = this.f7177b.mo3121a(context, c0570liM5165j, i, i2);
        if (!j82VarMo3121a.equals(c0570liM5165j)) {
            return new C0570li(context.getResources(), j82VarMo3121a);
        }
        j82VarMo3121a.mo3710e();
        return j82Var;
    }

    @Override // p000.na1
    /* JADX INFO: renamed from: b */
    public final void mo1286b(MessageDigest messageDigest) {
        this.f7177b.mo1286b(messageDigest);
    }

    @Override // p000.na1
    public final boolean equals(Object obj) {
        if (obj instanceof lc0) {
            return this.f7177b.equals(((lc0) obj).f7177b);
        }
        return false;
    }

    @Override // p000.na1
    public final int hashCode() {
        return this.f7177b.hashCode();
    }
}

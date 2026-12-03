package p000;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C0115a;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class lx0 implements hs2 {

    /* JADX INFO: renamed from: b */
    public final hs2 f7549b;

    public lx0(hs2 hs2Var) {
        f40.m2929f(hs2Var, "Argument must not be null");
        this.f7549b = hs2Var;
    }

    @Override // p000.hs2
    /* JADX INFO: renamed from: a */
    public final j82 mo3121a(Context context, j82 j82Var, int i, int i2) {
        jx0 jx0Var = (jx0) j82Var.get();
        C0570li c0570li = new C0570li(ComponentCallbacks2C0115a.m1489a(context).f1832a, ((px0) jx0Var.f6438a.f15251b).f10552l);
        hs2 hs2Var = this.f7549b;
        j82 j82VarMo3121a = hs2Var.mo3121a(context, c0570li, i, i2);
        if (c0570li != j82VarMo3121a) {
            c0570li.mo3710e();
        }
        ((px0) jx0Var.f6438a.f15251b).m6601c(hs2Var, (Bitmap) j82VarMo3121a.get());
        return j82Var;
    }

    @Override // p000.na1
    /* JADX INFO: renamed from: b */
    public final void mo1286b(MessageDigest messageDigest) {
        this.f7549b.mo1286b(messageDigest);
    }

    @Override // p000.na1
    public final boolean equals(Object obj) {
        if (obj instanceof lx0) {
            return this.f7549b.equals(((lx0) obj).f7549b);
        }
        return false;
    }

    @Override // p000.na1
    public final int hashCode() {
        return this.f7549b.hashCode();
    }
}

package p000;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class th2 implements ly1 {

    /* JADX INFO: renamed from: a */
    public final mg1 f12390a;

    /* JADX INFO: renamed from: b */
    public int f12391b;

    /* JADX INFO: renamed from: c */
    public Bitmap.Config f12392c;

    public th2(mg1 mg1Var) {
        this.f12390a = mg1Var;
    }

    @Override // p000.ly1
    /* JADX INFO: renamed from: a */
    public final void mo5040a() {
        this.f12390a.m5865l(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof th2) {
            th2 th2Var = (th2) obj;
            if (this.f12391b == th2Var.f12391b && iw2.m4255d(this.f12392c, th2Var.f12392c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f12391b * 31;
        Bitmap.Config config = this.f12392c;
        return i + (config != null ? config.hashCode() : 0);
    }

    public final String toString() {
        return uh2.m7713c(this.f12391b, this.f12392c);
    }
}

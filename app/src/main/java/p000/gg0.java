package p000;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class gg0 implements na1 {

    /* JADX INFO: renamed from: b */
    public final Object f4492b;

    /* JADX INFO: renamed from: c */
    public final int f4493c;

    /* JADX INFO: renamed from: d */
    public final int f4494d;

    /* JADX INFO: renamed from: e */
    public final Class f4495e;

    /* JADX INFO: renamed from: f */
    public final Class f4496f;

    /* JADX INFO: renamed from: g */
    public final na1 f4497g;

    /* JADX INFO: renamed from: h */
    public final Map f4498h;

    /* JADX INFO: renamed from: i */
    public final xu1 f4499i;

    /* JADX INFO: renamed from: j */
    public int f4500j;

    public gg0(Object obj, na1 na1Var, int i, int i2, Map map, Class cls, Class cls2, xu1 xu1Var) {
        f40.m2929f(obj, "Argument must not be null");
        this.f4492b = obj;
        this.f4497g = na1Var;
        this.f4493c = i;
        this.f4494d = i2;
        f40.m2929f(map, "Argument must not be null");
        this.f4498h = map;
        f40.m2929f(cls, "Resource class must not be null");
        this.f4495e = cls;
        f40.m2929f(cls2, "Transcode class must not be null");
        this.f4496f = cls2;
        f40.m2929f(xu1Var, "Argument must not be null");
        this.f4499i = xu1Var;
    }

    @Override // p000.na1
    /* JADX INFO: renamed from: b */
    public final void mo1286b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.na1
    public final boolean equals(Object obj) {
        if (obj instanceof gg0) {
            gg0 gg0Var = (gg0) obj;
            if (this.f4492b.equals(gg0Var.f4492b) && this.f4497g.equals(gg0Var.f4497g) && this.f4494d == gg0Var.f4494d && this.f4493c == gg0Var.f4493c && this.f4498h.equals(gg0Var.f4498h) && this.f4495e.equals(gg0Var.f4495e) && this.f4496f.equals(gg0Var.f4496f) && this.f4499i.equals(gg0Var.f4499i)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.na1
    public final int hashCode() {
        if (this.f4500j == 0) {
            int iHashCode = this.f4492b.hashCode();
            this.f4500j = iHashCode;
            int iHashCode2 = ((((this.f4497g.hashCode() + (iHashCode * 31)) * 31) + this.f4493c) * 31) + this.f4494d;
            this.f4500j = iHashCode2;
            int iHashCode3 = this.f4498h.hashCode() + (iHashCode2 * 31);
            this.f4500j = iHashCode3;
            int iHashCode4 = this.f4495e.hashCode() + (iHashCode3 * 31);
            this.f4500j = iHashCode4;
            int iHashCode5 = this.f4496f.hashCode() + (iHashCode4 * 31);
            this.f4500j = iHashCode5;
            this.f4500j = this.f4499i.f14589b.hashCode() + (iHashCode5 * 31);
        }
        return this.f4500j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.f4492b + ", width=" + this.f4493c + ", height=" + this.f4494d + ", resourceClass=" + this.f4495e + ", transcodeClass=" + this.f4496f + ", signature=" + this.f4497g + ", hashCode=" + this.f4500j + ", transformations=" + this.f4498h + ", options=" + this.f4499i + '}';
    }
}

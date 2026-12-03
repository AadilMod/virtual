package p000;

/* JADX INFO: loaded from: classes.dex */
public final class nw0 implements Cloneable {

    /* JADX INFO: renamed from: a */
    public di1 f8715a;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final nw0 clone() {
        try {
            return (nw0) super.clone();
        } catch (CloneNotSupportedException e) {
            qm0.m6797h(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5697b(Object obj) {
        if (obj instanceof nw0) {
            return iw2.m4255d(this.f8715a, ((nw0) obj).f8715a);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final int m5698c() {
        di1 di1Var = this.f8715a;
        if (di1Var != null) {
            return di1Var.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof nw0) && m5697b(obj);
    }

    public final int hashCode() {
        return m5698c();
    }
}

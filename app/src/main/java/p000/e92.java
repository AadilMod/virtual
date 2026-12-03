package p000;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class e92 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Throwable f3394a;

    public e92(Throwable th) {
        th.getClass();
        this.f3394a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e92) {
            return mb1.m5298b(this.f3394a, ((e92) obj).f3394a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3394a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f3394a + ')';
    }
}

package p000;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class hs1 implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Throwable f5204a;

    public hs1(Throwable th) {
        this.f5204a = th;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hs1)) {
            return false;
        }
        Object obj2 = ((hs1) obj).f5204a;
        Throwable th = this.f5204a;
        if (th != obj2) {
            return th != null && th.equals(obj2);
        }
        return true;
    }

    public final int hashCode() {
        return this.f5204a.hashCode();
    }

    public final String toString() {
        return "NotificationLite.Error[" + this.f5204a + "]";
    }
}

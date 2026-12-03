package p000;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: cb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0100cb implements gs2 {

    /* JADX INFO: renamed from: a */
    public final List f1637a;

    public AbstractC0100cb(x61 x61Var) {
        this.f1637a = Collections.unmodifiableList(x61Var);
    }

    @Override // p000.gs2
    /* JADX INFO: renamed from: a */
    public final gx2 mo1032a(gx2 gx2Var, gx2 gx2Var2) {
        return mo139d(gx2Var);
    }

    @Override // p000.gs2
    /* JADX INFO: renamed from: b */
    public final gx2 mo1033b(gx2 gx2Var, fr2 fr2Var) {
        return mo139d(gx2Var);
    }

    @Override // p000.gs2
    /* JADX INFO: renamed from: c */
    public final gx2 mo1034c(gx2 gx2Var) {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public abstract gx2 mo139d(gx2 gx2Var);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f1637a.equals(((AbstractC0100cb) obj).f1637a);
    }

    public final int hashCode() {
        return this.f1637a.hashCode() + (getClass().hashCode() * 31);
    }
}

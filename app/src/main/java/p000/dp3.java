package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class dp3 {

    /* JADX INFO: renamed from: a */
    public final Class f3131a;

    /* JADX INFO: renamed from: b */
    public final Class f3132b;

    public /* synthetic */ dp3(Class cls, Class cls2) {
        this.f3131a = cls;
        this.f3132b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dp3)) {
            return false;
        }
        dp3 dp3Var = (dp3) obj;
        return dp3Var.f3131a.equals(this.f3131a) && dp3Var.f3132b.equals(this.f3132b);
    }

    public final int hashCode() {
        return Objects.hash(this.f3131a, this.f3132b);
    }

    public final String toString() {
        return li2.m5068i(this.f3131a.getSimpleName(), " with primitive type: ", this.f3132b.getSimpleName());
    }
}

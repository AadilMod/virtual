package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class zo3 {

    /* JADX INFO: renamed from: a */
    public final Class f15685a;

    /* JADX INFO: renamed from: b */
    public final Class f15686b;

    public /* synthetic */ zo3(Class cls, Class cls2) {
        this.f15685a = cls;
        this.f15686b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zo3)) {
            return false;
        }
        zo3 zo3Var = (zo3) obj;
        return zo3Var.f15685a.equals(this.f15685a) && zo3Var.f15686b.equals(this.f15686b);
    }

    public final int hashCode() {
        return Objects.hash(this.f15685a, this.f15686b);
    }

    public final String toString() {
        return li2.m5068i(this.f15685a.getSimpleName(), " with primitive type: ", this.f15686b.getSimpleName());
    }
}

package p000;

/* JADX INFO: loaded from: classes.dex */
public final class d22 {

    /* JADX INFO: renamed from: a */
    public final Class f2833a;

    /* JADX INFO: renamed from: b */
    public final Class f2834b;

    public d22(Class cls, Class cls2) {
        this.f2833a = cls;
        this.f2834b = cls2;
    }

    /* JADX INFO: renamed from: a */
    public static d22 m2178a(Class cls) {
        return new d22(c22.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d22.class != obj.getClass()) {
            return false;
        }
        d22 d22Var = (d22) obj;
        if (this.f2834b.equals(d22Var.f2834b)) {
            return this.f2833a.equals(d22Var.f2833a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2833a.hashCode() + (this.f2834b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.f2834b;
        Class cls2 = this.f2833a;
        if (cls2 == c22.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}

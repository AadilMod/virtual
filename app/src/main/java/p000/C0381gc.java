package p000;

/* JADX INFO: renamed from: gc */
/* JADX INFO: loaded from: classes.dex */
public final class C0381gc implements t02 {

    /* JADX INFO: renamed from: a */
    public final int f4433a;

    public C0381gc(int i) {
        this.f4433a = i;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return t02.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t02)) {
            return false;
        }
        t02 t02Var = (t02) obj;
        return this.f4433a == t02Var.tag() && s02.f11759a.equals(t02Var.intEncoding());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f4433a ^ 14552422) + (s02.f11759a.hashCode() ^ 2041407134);
    }

    @Override // p000.t02
    public final s02 intEncoding() {
        return s02.f11759a;
    }

    @Override // p000.t02
    public final int tag() {
        return this.f4433a;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f4433a + "intEncoding=" + s02.f11759a + ')';
    }
}

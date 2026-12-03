package p000;

/* JADX INFO: loaded from: classes.dex */
public final class sy0 implements r90 {

    /* JADX INFO: renamed from: a */
    public final w01 f12162a;

    public sy0(w01 w01Var) {
        if (w01Var != null) {
            this.f12162a = w01Var;
        } else {
            C0933v1.m7865l("Http2Error cannot be null for GOAWAY");
            throw null;
        }
    }

    @Override // p000.r90
    /* JADX INFO: renamed from: a */
    public final String mo1046a() {
        return "GOAWAY " + this.f12162a.name();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && sy0.class == obj.getClass() && this.f12162a == ((sy0) obj).f12162a;
    }

    public final int hashCode() {
        return this.f12162a.hashCode();
    }
}

package p000;

/* JADX INFO: loaded from: classes.dex */
public final class t20 {

    /* JADX INFO: renamed from: a */
    public final i51 f12207a;

    /* JADX INFO: renamed from: b */
    public final y30 f12208b;

    public t20(y30 y30Var, i51 i51Var) {
        this.f12207a = i51Var;
        this.f12208b = y30Var;
    }

    /* JADX INFO: renamed from: a */
    public final t20 m7407a(String str) {
        return new t20(this.f12208b.m8723b(str), i51.m3971d(this.f12207a.f5391a.mo1771h(new iw1(str))));
    }

    /* JADX INFO: renamed from: b */
    public final Object m7408b() {
        return this.f12207a.f5391a.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final Object m7409c(Class cls) {
        return f10.m2876b(this.f12207a.f5391a.getValue(), cls);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataSnapshot { key = ");
        iw1 iw1Var = this.f12208b.f14709b;
        sb.append(iw1Var.isEmpty() ? null : iw1Var.m4225u().f15063a);
        sb.append(", value = ");
        sb.append(this.f12207a.f5391a.mo1777n(true));
        sb.append(" }");
        return sb.toString();
    }
}

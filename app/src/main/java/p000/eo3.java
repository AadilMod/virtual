package p000;

/* JADX INFO: loaded from: classes.dex */
public final class eo3 extends hg3 {

    /* JADX INFO: renamed from: a */
    public final String f3598a;

    /* JADX INFO: renamed from: b */
    public final pg3 f3599b;

    public eo3(String str, pg3 pg3Var) {
        this.f3598a = str;
        this.f3599b = pg3Var;
    }

    @Override // p000.hg3
    /* JADX INFO: renamed from: a */
    public final boolean mo1412a() {
        return this.f3599b != pg3.f10319e;
    }

    public final String toString() {
        return li2.m5069j("(typeUrl=", this.f3598a, ", outputPrefixType=", this.f3599b.f10322a, ")");
    }
}

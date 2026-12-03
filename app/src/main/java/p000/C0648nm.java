package p000;

import com.google.firebase.inappmessaging.model.MessageType;

/* JADX INFO: renamed from: nm */
/* JADX INFO: loaded from: classes.dex */
public final class C0648nm extends l41 {

    /* JADX INFO: renamed from: c */
    public final up2 f8527c;

    /* JADX INFO: renamed from: d */
    public final up2 f8528d;

    /* JADX INFO: renamed from: e */
    public final String f8529e;

    /* JADX INFO: renamed from: f */
    public final C1045y2 f8530f;

    /* JADX INFO: renamed from: g */
    public final C1045y2 f8531g;

    /* JADX INFO: renamed from: h */
    public final n31 f8532h;

    /* JADX INFO: renamed from: i */
    public final n31 f8533i;

    public C0648nm(C1027xl c1027xl, up2 up2Var, up2 up2Var2, n31 n31Var, n31 n31Var2, String str, C1045y2 c1045y2, C1045y2 c1045y3) {
        super(c1027xl, MessageType.CARD);
        this.f8527c = up2Var;
        this.f8528d = up2Var2;
        this.f8532h = n31Var;
        this.f8533i = n31Var2;
        this.f8529e = str;
        this.f8530f = c1045y2;
        this.f8531g = c1045y3;
    }

    @Override // p000.l41
    /* JADX INFO: renamed from: a */
    public final n31 mo589a() {
        return this.f8532h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0648nm)) {
            return false;
        }
        C0648nm c0648nm = (C0648nm) obj;
        n31 n31Var = c0648nm.f8533i;
        n31 n31Var2 = c0648nm.f8532h;
        C1045y2 c1045y2 = c0648nm.f8531g;
        up2 up2Var = c0648nm.f8528d;
        if (hashCode() != c0648nm.hashCode()) {
            return false;
        }
        up2 up2Var2 = this.f8528d;
        if ((up2Var2 == null && up2Var != null) || (up2Var2 != null && !up2Var2.equals(up2Var))) {
            return false;
        }
        C1045y2 c1045y3 = this.f8531g;
        if ((c1045y3 == null && c1045y2 != null) || (c1045y3 != null && !c1045y3.equals(c1045y2))) {
            return false;
        }
        n31 n31Var3 = this.f8532h;
        if ((n31Var3 == null && n31Var2 != null) || (n31Var3 != null && !n31Var3.equals(n31Var2))) {
            return false;
        }
        n31 n31Var4 = this.f8533i;
        return (n31Var4 != null || n31Var == null) && (n31Var4 == null || n31Var4.equals(n31Var)) && this.f8527c.equals(c0648nm.f8527c) && this.f8530f.equals(c0648nm.f8530f) && this.f8529e.equals(c0648nm.f8529e);
    }

    public final int hashCode() {
        up2 up2Var = this.f8528d;
        int iHashCode = up2Var != null ? up2Var.hashCode() : 0;
        C1045y2 c1045y2 = this.f8531g;
        int iHashCode2 = c1045y2 != null ? c1045y2.hashCode() : 0;
        n31 n31Var = this.f8532h;
        int iHashCode3 = n31Var != null ? n31Var.f8173a.hashCode() : 0;
        n31 n31Var2 = this.f8533i;
        return this.f8530f.hashCode() + this.f8529e.hashCode() + this.f8527c.hashCode() + iHashCode + iHashCode2 + iHashCode3 + (n31Var2 != null ? n31Var2.f8173a.hashCode() : 0);
    }
}

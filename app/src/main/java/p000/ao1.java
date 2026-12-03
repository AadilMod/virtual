package p000;

import com.google.firebase.inappmessaging.model.MessageType;

/* JADX INFO: loaded from: classes.dex */
public final class ao1 extends l41 {

    /* JADX INFO: renamed from: c */
    public final up2 f894c;

    /* JADX INFO: renamed from: d */
    public final up2 f895d;

    /* JADX INFO: renamed from: e */
    public final n31 f896e;

    /* JADX INFO: renamed from: f */
    public final C1045y2 f897f;

    /* JADX INFO: renamed from: g */
    public final String f898g;

    public ao1(C1027xl c1027xl, up2 up2Var, up2 up2Var2, n31 n31Var, C1045y2 c1045y2, String str) {
        super(c1027xl, MessageType.MODAL);
        this.f894c = up2Var;
        this.f895d = up2Var2;
        this.f896e = n31Var;
        this.f897f = c1045y2;
        this.f898g = str;
    }

    @Override // p000.l41
    /* JADX INFO: renamed from: a */
    public final n31 mo589a() {
        return this.f896e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ao1)) {
            return false;
        }
        ao1 ao1Var = (ao1) obj;
        n31 n31Var = ao1Var.f896e;
        C1045y2 c1045y2 = ao1Var.f897f;
        up2 up2Var = ao1Var.f895d;
        if (hashCode() != ao1Var.hashCode()) {
            return false;
        }
        up2 up2Var2 = this.f895d;
        if ((up2Var2 == null && up2Var != null) || (up2Var2 != null && !up2Var2.equals(up2Var))) {
            return false;
        }
        C1045y2 c1045y3 = this.f897f;
        if ((c1045y3 == null && c1045y2 != null) || (c1045y3 != null && !c1045y3.equals(c1045y2))) {
            return false;
        }
        n31 n31Var2 = this.f896e;
        return (n31Var2 != null || n31Var == null) && (n31Var2 == null || n31Var2.equals(n31Var)) && this.f894c.equals(ao1Var.f894c) && this.f898g.equals(ao1Var.f898g);
    }

    public final int hashCode() {
        up2 up2Var = this.f895d;
        int iHashCode = up2Var != null ? up2Var.hashCode() : 0;
        C1045y2 c1045y2 = this.f897f;
        int iHashCode2 = c1045y2 != null ? c1045y2.hashCode() : 0;
        n31 n31Var = this.f896e;
        return this.f898g.hashCode() + this.f894c.hashCode() + iHashCode + iHashCode2 + (n31Var != null ? n31Var.f8173a.hashCode() : 0);
    }
}

package p000;

import com.google.firebase.inappmessaging.model.MessageType;

/* JADX INFO: renamed from: eg */
/* JADX INFO: loaded from: classes.dex */
public final class C0311eg extends l41 {

    /* JADX INFO: renamed from: c */
    public final up2 f3484c;

    /* JADX INFO: renamed from: d */
    public final up2 f3485d;

    /* JADX INFO: renamed from: e */
    public final n31 f3486e;

    /* JADX INFO: renamed from: f */
    public final C1045y2 f3487f;

    /* JADX INFO: renamed from: g */
    public final String f3488g;

    public C0311eg(C1027xl c1027xl, up2 up2Var, up2 up2Var2, n31 n31Var, C1045y2 c1045y2, String str) {
        super(c1027xl, MessageType.BANNER);
        this.f3484c = up2Var;
        this.f3485d = up2Var2;
        this.f3486e = n31Var;
        this.f3487f = c1045y2;
        this.f3488g = str;
    }

    @Override // p000.l41
    /* JADX INFO: renamed from: a */
    public final n31 mo589a() {
        return this.f3486e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0311eg)) {
            return false;
        }
        C0311eg c0311eg = (C0311eg) obj;
        C1045y2 c1045y2 = c0311eg.f3487f;
        n31 n31Var = c0311eg.f3486e;
        up2 up2Var = c0311eg.f3485d;
        if (hashCode() != c0311eg.hashCode()) {
            return false;
        }
        up2 up2Var2 = this.f3485d;
        if ((up2Var2 == null && up2Var != null) || (up2Var2 != null && !up2Var2.equals(up2Var))) {
            return false;
        }
        n31 n31Var2 = this.f3486e;
        if ((n31Var2 == null && n31Var != null) || (n31Var2 != null && !n31Var2.equals(n31Var))) {
            return false;
        }
        C1045y2 c1045y3 = this.f3487f;
        return (c1045y3 != null || c1045y2 == null) && (c1045y3 == null || c1045y3.equals(c1045y2)) && this.f3484c.equals(c0311eg.f3484c) && this.f3488g.equals(c0311eg.f3488g);
    }

    public final int hashCode() {
        up2 up2Var = this.f3485d;
        int iHashCode = up2Var != null ? up2Var.hashCode() : 0;
        n31 n31Var = this.f3486e;
        int iHashCode2 = n31Var != null ? n31Var.f8173a.hashCode() : 0;
        C1045y2 c1045y2 = this.f3487f;
        return this.f3488g.hashCode() + this.f3484c.hashCode() + iHashCode + iHashCode2 + (c1045y2 != null ? c1045y2.hashCode() : 0);
    }
}

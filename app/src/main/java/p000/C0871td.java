package p000;

/* JADX INFO: renamed from: td */
/* JADX INFO: loaded from: classes.dex */
public final class C0871td extends AbstractC0249cr {

    /* JADX INFO: renamed from: a */
    public final C0759qd f12346a;

    public C0871td(C0759qd c0759qd) {
        this.f12346a = c0759qd;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0249cr)) {
            return false;
        }
        AbstractC0249cr abstractC0249cr = (AbstractC0249cr) obj;
        Object obj2 = EnumC0080br.f1388a;
        if (obj2.equals(obj2)) {
            return this.f12346a.equals(((C0871td) abstractC0249cr).f12346a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12346a.hashCode() ^ ((EnumC0080br.f1388a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ClientInfo{clientType=" + EnumC0080br.f1388a + ", androidClientInfo=" + this.f12346a + "}";
    }
}

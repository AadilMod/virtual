package p000;

/* JADX INFO: loaded from: classes.dex */
public final class bf0 implements y41 {

    /* JADX INFO: renamed from: a */
    public final boolean f1261a;

    public bf0(boolean z) {
        this.f1261a = z;
    }

    @Override // p000.y41
    /* JADX INFO: renamed from: b */
    public final ur1 mo1031b() {
        return null;
    }

    @Override // p000.y41
    public final boolean isActive() {
        return this.f1261a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f1261a ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}

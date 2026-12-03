package p000;

/* JADX INFO: renamed from: xl */
/* JADX INFO: loaded from: classes.dex */
public final class C1027xl {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14481a;

    /* JADX INFO: renamed from: b */
    public final String f14482b;

    /* JADX INFO: renamed from: c */
    public final String f14483c;

    /* JADX INFO: renamed from: d */
    public final boolean f14484d;

    public /* synthetic */ C1027xl(int i, String str, String str2, boolean z) {
        this.f14481a = i;
        this.f14482b = str;
        this.f14483c = str2;
        this.f14484d = z;
    }

    public String toString() {
        switch (this.f14481a) {
            case 1:
                StringBuilder sb = new StringBuilder("http");
                sb.append(this.f14484d ? "s" : "");
                sb.append("://");
                sb.append(this.f14482b);
                return sb.toString();
            default:
                return super.toString();
        }
    }
}

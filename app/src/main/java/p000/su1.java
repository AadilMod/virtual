package p000;

/* JADX INFO: loaded from: classes.dex */
public final class su1 {

    /* JADX INFO: renamed from: d */
    public static final su1 f12112d = new su1(1, null, false);

    /* JADX INFO: renamed from: e */
    public static final su1 f12113e = new su1(2, null, false);

    /* JADX INFO: renamed from: a */
    public final int f12114a;

    /* JADX INFO: renamed from: b */
    public final p22 f12115b;

    /* JADX INFO: renamed from: c */
    public final boolean f12116c;

    public su1(int i, p22 p22Var, boolean z) {
        this.f12114a = i;
        this.f12115b = p22Var;
        this.f12116c = z;
        mb1.m5311s(!z || i == 2);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("OperationSource{source=");
        int i = this.f12114a;
        if (i != 1) {
            str = i != 2 ? "null" : "Server";
        } else {
            str = "User";
        }
        sb.append(str);
        sb.append(", queryParams=");
        sb.append(this.f12115b);
        sb.append(", tagged=");
        sb.append(this.f12116c);
        sb.append('}');
        return sb.toString();
    }
}

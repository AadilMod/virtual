package p000;

/* JADX INFO: loaded from: classes.dex */
public final class l31 {

    /* JADX INFO: renamed from: c */
    public static final zy1 f7046c = new zy1("|S||P|");

    /* JADX INFO: renamed from: d */
    public static final zy1 f7047d = new zy1("|S|id");

    /* JADX INFO: renamed from: e */
    public static final String[] f7048e = {"*", "FCM", "GCM", ""};

    /* JADX INFO: renamed from: a */
    public final y81 f7049a;

    /* JADX INFO: renamed from: b */
    public final String f7050b;

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    public l31(hm0 hm0Var) {
        hm0Var.m3763b();
        this.f7049a = new y81(hm0Var.f5066a, "com.google.android.gms.appid");
        hm0Var.m3763b();
        vn0 vn0Var = hm0Var.f5068c;
        String str = vn0Var.f13462e;
        if (str == null) {
            hm0Var.m3763b();
            str = vn0Var.f13459b;
            if (str.startsWith("1:") || str.startsWith("2:")) {
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length != 4) {
                    str = null;
                } else {
                    str = strArrSplit[1];
                    if (str.isEmpty()) {
                        str = null;
                    }
                }
            }
        }
        this.f7050b = str;
    }
}

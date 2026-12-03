package p000;

/* JADX INFO: loaded from: classes.dex */
public final class t90 {

    /* JADX INFO: renamed from: b */
    public static final t90 f12307b = new t90(0);

    /* JADX INFO: renamed from: c */
    public static final t90 f12308c = new t90(1);

    /* JADX INFO: renamed from: d */
    public static final t90 f12309d = new t90(2);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12310a;

    public /* synthetic */ t90(int i) {
        this.f12310a = i;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7464a(int i) {
        switch (this.f12310a) {
            case 0:
                return false;
            case 1:
                return (i == 3 || i == 5) ? false : true;
            default:
                return i == 2;
        }
    }
}

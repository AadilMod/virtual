package p000;

/* JADX INFO: renamed from: dk */
/* JADX INFO: loaded from: classes.dex */
public final class C0279dk {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3023a;

    /* JADX INFO: renamed from: a */
    public final int m2272a(Object obj) {
        switch (this.f3023a) {
            case 0:
                return ((byte[]) obj).length;
            default:
                return ((int[]) obj).length;
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m2273b() {
        switch (this.f3023a) {
            case 0:
                return 1;
            default:
                return 4;
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m2274c() {
        switch (this.f3023a) {
            case 0:
                return "ByteArrayPool";
            default:
                return "IntegerArrayPool";
        }
    }
}

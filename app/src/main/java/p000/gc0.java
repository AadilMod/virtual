package p000;

/* JADX INFO: loaded from: classes.dex */
public final class gc0 {

    /* JADX INFO: renamed from: b */
    public static final gc0 f4434b = new gc0(2);

    /* JADX INFO: renamed from: c */
    public static final gc0 f4435c = new gc0(0);

    /* JADX INFO: renamed from: d */
    public static final gc0 f4436d;

    /* JADX INFO: renamed from: e */
    public static final gc0 f4437e;

    /* JADX INFO: renamed from: f */
    public static final gc0 f4438f;

    /* JADX INFO: renamed from: g */
    public static final uu1 f4439g;

    /* JADX INFO: renamed from: h */
    public static final boolean f4440h;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4441a;

    static {
        gc0 gc0Var = new gc0(1);
        f4436d = gc0Var;
        f4437e = new gc0(3);
        f4438f = gc0Var;
        f4439g = uu1.m7813a(gc0Var, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
        f4440h = true;
    }

    public /* synthetic */ gc0(int i) {
        this.f4441a = i;
    }

    /* JADX INFO: renamed from: a */
    public final int m3331a(int i, int i2, int i3, int i4) {
        switch (this.f4441a) {
            case 0:
                if (m3332b(i, i2, i3, i4) == 1.0f) {
                    return 2;
                }
                return f4434b.m3331a(i, i2, i3, i4);
            case 1:
                return 2;
            case 2:
                return f4440h ? 2 : 1;
            default:
                return 2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final float m3332b(int i, int i2, int i3, int i4) {
        switch (this.f4441a) {
            case 0:
                return Math.min(1.0f, f4434b.m3332b(i, i2, i3, i4));
            case 1:
                return Math.max(i3 / i, i4 / i2);
            case 2:
                if (f4440h) {
                    return Math.min(i3 / i, i4 / i2);
                }
                int iMax = Math.max(i2 / i4, i / i3);
                if (iMax == 0) {
                    return 1.0f;
                }
                return 1.0f / Integer.highestOneBit(iMax);
            default:
                return 1.0f;
        }
    }
}

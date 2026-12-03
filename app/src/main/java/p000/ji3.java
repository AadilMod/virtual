package p000;

/* JADX INFO: loaded from: classes.dex */
public final class ji3 {

    /* JADX INFO: renamed from: c */
    public static final ji3 f6200c;

    /* JADX INFO: renamed from: d */
    public static final ji3 f6201d;

    /* JADX INFO: renamed from: e */
    public static final ji3 f6202e;

    /* JADX INFO: renamed from: f */
    public static final ji3 f6203f;

    /* JADX INFO: renamed from: g */
    public static final ji3 f6204g;

    /* JADX INFO: renamed from: h */
    public static final ji3 f6205h;

    /* JADX INFO: renamed from: i */
    public static final ji3 f6206i;

    /* JADX INFO: renamed from: j */
    public static final ji3 f6207j;

    /* JADX INFO: renamed from: k */
    public static final ji3 f6208k;

    /* JADX INFO: renamed from: l */
    public static final ji3 f6209l;

    /* JADX INFO: renamed from: m */
    public static final ji3 f6210m;

    /* JADX INFO: renamed from: n */
    public static final ji3 f6211n;

    /* JADX INFO: renamed from: o */
    public static final ji3 f6212o;

    /* JADX INFO: renamed from: p */
    public static final ji3 f6213p;

    /* JADX INFO: renamed from: q */
    public static final ji3 f6214q;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6215a;

    /* JADX INFO: renamed from: b */
    public final String f6216b;

    static {
        int i = 0;
        f6200c = new ji3("TINK", i);
        f6201d = new ji3("CRUNCHY", i);
        f6202e = new ji3("NO_PREFIX", i);
        int i2 = 1;
        f6203f = new ji3("TINK", i2);
        f6204g = new ji3("CRUNCHY", i2);
        f6205h = new ji3("NO_PREFIX", i2);
        int i3 = 2;
        f6206i = new ji3("TINK", i3);
        f6207j = new ji3("NO_PREFIX", i3);
        int i4 = 3;
        f6208k = new ji3("TINK", i4);
        f6209l = new ji3("CRUNCHY", i4);
        f6210m = new ji3("NO_PREFIX", i4);
        int i5 = 4;
        f6211n = new ji3("TINK", i5);
        f6212o = new ji3("CRUNCHY", i5);
        f6213p = new ji3("LEGACY", i5);
        f6214q = new ji3("NO_PREFIX", i5);
    }

    public /* synthetic */ ji3(String str, int i) {
        this.f6215a = i;
        this.f6216b = str;
    }

    public final String toString() {
        int i = this.f6215a;
        String str = this.f6216b;
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                return str;
            default:
                return "<" + str + '>';
        }
    }
}

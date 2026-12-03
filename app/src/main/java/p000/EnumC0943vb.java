package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: vb */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0943vb {

    /* JADX INFO: renamed from: a */
    public static final EnumC0943vb f13252a;

    /* JADX INFO: renamed from: b */
    public static final EnumC0943vb f13253b;

    /* JADX INFO: renamed from: c */
    public static final EnumC0943vb f13254c;

    /* JADX INFO: renamed from: d */
    public static final EnumC0943vb f13255d;

    /* JADX INFO: renamed from: e */
    public static final EnumC0943vb f13256e;

    /* JADX INFO: renamed from: f */
    public static final EnumC0943vb f13257f;

    /* JADX INFO: renamed from: m */
    public static final EnumC0943vb f13258m;

    /* JADX INFO: renamed from: n */
    public static final EnumC0943vb f13259n;

    /* JADX INFO: renamed from: o */
    public static final EnumC0943vb f13260o;

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ EnumC0943vb[] f13261p;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0943vb EF0;

    static {
        EnumC0943vb enumC0943vb = new EnumC0943vb("ALL", 0);
        EnumC0943vb enumC0943vb2 = new EnumC0943vb("LISTEN_STREAM_IDLE", 1);
        f13252a = enumC0943vb2;
        EnumC0943vb enumC0943vb3 = new EnumC0943vb("LISTEN_STREAM_CONNECTION_BACKOFF", 2);
        f13253b = enumC0943vb3;
        EnumC0943vb enumC0943vb4 = new EnumC0943vb("WRITE_STREAM_IDLE", 3);
        f13254c = enumC0943vb4;
        EnumC0943vb enumC0943vb5 = new EnumC0943vb("WRITE_STREAM_CONNECTION_BACKOFF", 4);
        f13255d = enumC0943vb5;
        EnumC0943vb enumC0943vb6 = new EnumC0943vb("HEALTH_CHECK_TIMEOUT", 5);
        f13256e = enumC0943vb6;
        EnumC0943vb enumC0943vb7 = new EnumC0943vb("ONLINE_STATE_TIMEOUT", 6);
        f13257f = enumC0943vb7;
        EnumC0943vb enumC0943vb8 = new EnumC0943vb("GARBAGE_COLLECTION", 7);
        f13258m = enumC0943vb8;
        EnumC0943vb enumC0943vb9 = new EnumC0943vb("RETRY_TRANSACTION", 8);
        EnumC0943vb enumC0943vb10 = new EnumC0943vb("CONNECTIVITY_ATTEMPT_TIMER", 9);
        f13259n = enumC0943vb10;
        EnumC0943vb enumC0943vb11 = new EnumC0943vb("INDEX_BACKFILL", 10);
        f13260o = enumC0943vb11;
        f13261p = new EnumC0943vb[]{enumC0943vb, enumC0943vb2, enumC0943vb3, enumC0943vb4, enumC0943vb5, enumC0943vb6, enumC0943vb7, enumC0943vb8, enumC0943vb9, enumC0943vb10, enumC0943vb11};
    }

    public static EnumC0943vb valueOf(String str) {
        return (EnumC0943vb) Enum.valueOf(EnumC0943vb.class, str);
    }

    public static EnumC0943vb[] values() {
        return (EnumC0943vb[]) f13261p.clone();
    }
}

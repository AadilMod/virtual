package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ff0 implements v22 {

    /* JADX INFO: renamed from: a */
    public static final ff0 f3909a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ ff0[] f3910b;

    static {
        ff0 ff0Var = new ff0("INSTANCE", 0);
        f3909a = ff0Var;
        f3910b = new ff0[]{ff0Var, new ff0("NEVER", 1)};
    }

    public static ff0 valueOf(String str) {
        return (ff0) Enum.valueOf(ff0.class, str);
    }

    public static ff0[] values() {
        return (ff0[]) f3910b.clone();
    }

    @Override // p000.dh2
    public final boolean isEmpty() {
        return true;
    }

    @Override // p000.dh2
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p000.dh2
    public final Object poll() {
        return null;
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
    }

    @Override // p000.dh2
    public final void clear() {
    }
}

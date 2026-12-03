package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class kq0 implements InterfaceC1112zw {

    /* JADX INFO: renamed from: a */
    public static final kq0 f6903a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ kq0[] f6904b;

    static {
        kq0 kq0Var = new kq0("INSTANCE", 0);
        f6903a = kq0Var;
        f6904b = new kq0[]{kq0Var};
    }

    public static kq0 valueOf(String str) {
        return (kq0) Enum.valueOf(kq0.class, str);
    }

    public static kq0[] values() {
        return (kq0[]) f6904b.clone();
    }

    @Override // p000.InterfaceC1112zw
    public final void accept(Object obj) {
        ((lm2) obj).mo2348d(Long.MAX_VALUE);
    }
}

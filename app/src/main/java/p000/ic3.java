package p000;

/* JADX INFO: loaded from: classes.dex */
public abstract class ic3 {

    /* JADX INFO: renamed from: a */
    public static final C0942va f5476a = new C0942va(0);

    /* JADX INFO: renamed from: b */
    public static final C0942va f5477b = new C0942va(0);

    /* JADX INFO: renamed from: a */
    public static void m4007a(String str) {
        C0942va c0942va = f5476a;
        synchronized (c0942va) {
            if (c0942va.get(str) != null) {
                throw new ClassCastException();
            }
        }
        throw new IllegalStateException("Tried to get the emulator widget endpoint, but no emulator endpoint overrides found.");
    }

    /* JADX INFO: renamed from: b */
    public static String m4008b(String str) {
        C0942va c0942va = f5476a;
        synchronized (c0942va) {
            if (c0942va.get(str) != null) {
                throw new ClassCastException();
            }
        }
        return "https://".concat("www.googleapis.com/identitytoolkit/v3/relyingparty");
    }
}

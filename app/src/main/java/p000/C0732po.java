package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: renamed from: po */
/* JADX INFO: loaded from: classes.dex */
public final class C0732po {
    public static final C0732po INSTANCE = new C0732po();
    private static final List<C0695oo> messages = new ArrayList();
    private static volatile String sessionId;

    static {
        String string = UUID.randomUUID().toString();
        string.getClass();
        sessionId = al2.m273b0(24, il2.m4151E(string, false, "-", ""));
    }

    /* JADX INFO: renamed from: a */
    public static List m6527a() {
        return messages;
    }

    /* JADX INFO: renamed from: b */
    public static String m6528b() {
        return sessionId;
    }

    /* JADX INFO: renamed from: c */
    public static void m6529c() {
        messages.clear();
        String string = UUID.randomUUID().toString();
        string.getClass();
        sessionId = al2.m273b0(24, il2.m4151E(string, false, "-", ""));
    }
}

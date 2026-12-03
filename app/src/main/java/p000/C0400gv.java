package p000;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: gv */
/* JADX INFO: loaded from: classes.dex */
public final class C0400gv {

    /* JADX INFO: renamed from: b */
    public static final C0400gv f4697b = new C0400gv(new w11(13), po2.f10419b);

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f4698a = new ConcurrentHashMap();

    public C0400gv(InterfaceC0959vr... interfaceC0959vrArr) {
        for (InterfaceC0959vr interfaceC0959vr : interfaceC0959vrArr) {
            this.f4698a.put(interfaceC0959vr.mo6549o(), interfaceC0959vr);
        }
    }
}

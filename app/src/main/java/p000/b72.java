package p000;

import android.database.Cursor;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b72 implements InterfaceC1075yw {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1183a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1184b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1185c;

    public /* synthetic */ b72(int i, Object obj, Object obj2) {
        this.f1183a = i;
        this.f1184b = obj;
        this.f1185c = obj2;
    }

    @Override // p000.InterfaceC1075yw
    public final void accept(Object obj) {
        int i = this.f1183a;
        Object obj2 = this.f1185c;
        Object obj3 = this.f1184b;
        switch (i) {
            case 0:
                ((C0980wb) obj2).m8222c(new bo0(12, (na0) obj3, (EnumC0048aw) obj));
                return;
            default:
                hb2 hb2Var = (hb2) obj3;
                HashMap map = (HashMap) obj2;
                Cursor cursor = (Cursor) obj;
                try {
                    int i2 = cursor.getInt(0);
                    String string = cursor.getString(1);
                    C0777qv c0777qv = hb2Var.f4902b;
                    d51 d51VarM2188u = d51.m2188u(cursor.getBlob(2));
                    c0777qv.getClass();
                    hb2Var.m3680h(new C0273de(i2, string, C0777qv.m6857A(d51VarM2188u), map.containsKey(Integer.valueOf(i2)) ? (C0346fe) map.get(Integer.valueOf(i2)) : C0273de.f2953e));
                    return;
                } catch (f81 e) {
                    iw2.m4262l("Failed to decode index: " + e, new Object[0]);
                    throw null;
                }
        }
    }
}

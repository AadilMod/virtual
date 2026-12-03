package p000;

import com.aadil.virtual.helper.NativeBridge;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class qk0 {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f11029c = 0;

    /* JADX INFO: renamed from: a */
    public final wh2 f11030a = wh2.m8263g();

    /* JADX INFO: renamed from: b */
    public boolean f11031b;

    static {
        new qk0(0);
    }

    public qk0(int i) {
        m6778a();
        m6778a();
    }

    /* JADX INFO: renamed from: b */
    public static void m6777b(C0397gs c0397gs, o33 o33Var, int i, Object obj) {
        if (o33Var == o33.f8832d) {
            c0397gs.m3478B(i, 3);
            ((AbstractC0820s0) obj).mo5194b(c0397gs);
            c0397gs.m3478B(i, 4);
        }
        c0397gs.m3478B(i, o33Var.f8836b);
        switch (o33Var.ordinal()) {
            case 0:
                c0397gs.m3498u(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c0397gs.m3496s(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                c0397gs.m3482F(((Long) obj).longValue());
                break;
            case 3:
                c0397gs.m3482F(((Long) obj).longValue());
                break;
            case 4:
                c0397gs.m3500w(((Integer) obj).intValue());
                break;
            case 5:
                c0397gs.m3498u(((Long) obj).longValue());
                break;
            case 6:
                c0397gs.m3496s(((Integer) obj).intValue());
                break;
            case 7:
                c0397gs.m3490m(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof C0022al)) {
                    c0397gs.m3477A((String) obj);
                } else {
                    c0397gs.m3494q((C0022al) obj);
                }
                break;
            case 9:
                ((AbstractC0820s0) obj).mo5194b(c0397gs);
                break;
            case 10:
                AbstractC0820s0 abstractC0820s0 = (AbstractC0820s0) obj;
                c0397gs.m3480D(((lw0) abstractC0820s0).mo5193a(null));
                abstractC0820s0.mo5194b(c0397gs);
                break;
            case 11:
                if (!(obj instanceof C0022al)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c0397gs.m3480D(length);
                    c0397gs.m3491n(bArr, 0, length);
                } else {
                    c0397gs.m3494q((C0022al) obj);
                }
                break;
            case 12:
                c0397gs.m3480D(((Integer) obj).intValue());
                break;
            case 13:
                c0397gs.m3500w(((Integer) obj).intValue());
                break;
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                c0397gs.m3496s(((Integer) obj).intValue());
                break;
            case 15:
                c0397gs.m3498u(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                c0397gs.m3480D((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                long jLongValue = ((Long) obj).longValue();
                c0397gs.m3482F((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m6778a() {
        if (this.f11031b) {
            return;
        }
        wh2 wh2Var = this.f11030a;
        int size = wh2Var.f13891a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry entryM8266d = wh2Var.m8266d(i);
            if (entryM8266d.getValue() instanceof lw0) {
                lw0 lw0Var = (lw0) entryM8266d.getValue();
                lw0Var.getClass();
                v02 v02Var = v02.f13073c;
                v02Var.getClass();
                v02Var.m7854a(lw0Var.getClass()).mo4820b(lw0Var);
                lw0Var.m5196h();
            }
        }
        if (!wh2Var.f13893c) {
            if (wh2Var.f13891a.size() > 0) {
                wh2Var.m8266d(0).getKey().getClass();
                qm0.m6792b();
                return;
            } else {
                Iterator it = wh2Var.m8267e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    qm0.m6792b();
                    return;
                }
            }
        }
        if (!wh2Var.f13893c) {
            wh2Var.f13892b = wh2Var.f13892b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(wh2Var.f13892b);
            wh2Var.f13895e = wh2Var.f13895e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(wh2Var.f13895e);
            wh2Var.f13893c = true;
        }
        this.f11031b = true;
    }

    public final Object clone() {
        qk0 qk0Var = new qk0();
        wh2 wh2Var = this.f11030a;
        if (wh2Var.f13891a.size() > 0) {
            Map.Entry entryM8266d = wh2Var.m8266d(0);
            if (entryM8266d.getKey() != null) {
                qm0.m6792b();
                return null;
            }
            entryM8266d.getValue();
            throw null;
        }
        Iterator it = wh2Var.m8267e().iterator();
        if (!it.hasNext()) {
            return qk0Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            qm0.m6792b();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qk0) {
            return this.f11030a.equals(((qk0) obj).f11030a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11030a.hashCode();
    }

    public qk0() {
    }
}

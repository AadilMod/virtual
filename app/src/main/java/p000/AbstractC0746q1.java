package p000;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import javax.crypto.AEADBadTagException;

/* JADX INFO: renamed from: q1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0746q1 implements fo1 {

    /* JADX INFO: renamed from: a */
    public Object f10621a;

    /* JADX INFO: renamed from: b */
    public Object f10622b;

    public AbstractC0746q1(int i) {
        this.f10622b = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            ((ArrayList) this.f10622b).add(new sc0());
        }
    }

    /* JADX INFO: renamed from: h */
    public static float m6618h(int i, int i2, int i3) {
        return e20.m2535b((i - i2) / i3, 0.0f, 1.0f);
    }

    /* JADX INFO: renamed from: w */
    public static byte[] m6619w(byte[] bArr, ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining % 16;
        int i2 = i == 0 ? iRemaining : (iRemaining + 16) - i;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i2 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.position(0);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(i2);
        byteBufferOrder.putLong(0L);
        byteBufferOrder.putLong(iRemaining);
        return byteBufferOrder.array();
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo4183c();

    /* JADX INFO: renamed from: d */
    public void m6620d() {
        C0337f5 c0337f5 = (C0337f5) this.f10621a;
        if (c0337f5 != null) {
            try {
                ((LayoutInflaterFactory2C0752q7) this.f10622b).f10779q.unregisterReceiver(c0337f5);
            } catch (IllegalArgumentException unused) {
            }
            this.f10621a = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m6621e() {
        ui2 ui2Var = (ui2) this.f10621a;
        C0537km c0537km = (C0537km) this.f10622b;
        LinkedHashSet linkedHashSet = ui2Var.f12816e;
        if (linkedHashSet.remove(c0537km) && linkedHashSet.isEmpty()) {
            ui2Var.m7727b();
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract IntentFilter mo5563f();

    /* JADX INFO: renamed from: g */
    public abstract int mo5564g();

    /* JADX INFO: renamed from: i */
    public MenuItem m6622i(MenuItem menuItem) {
        if (!(menuItem instanceof bn2)) {
            return menuItem;
        }
        bn2 bn2Var = (bn2) menuItem;
        if (((ah2) this.f10622b) == null) {
            this.f10622b = new ah2(0);
        }
        MenuItem menuItem2 = (MenuItem) ((ah2) this.f10622b).get(bn2Var);
        if (menuItem2 != null) {
            return menuItem2;
        }
        ll1 ll1Var = new ll1((Context) this.f10621a, bn2Var);
        ((ah2) this.f10622b).put(bn2Var, ll1Var);
        return ll1Var;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo4184j();

    /* JADX INFO: renamed from: k */
    public boolean m6623k() {
        ui2 ui2Var = (ui2) this.f10621a;
        View view = ui2Var.f12814c.f5168N;
        view.getClass();
        int i = 4;
        if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
            int visibility = view.getVisibility();
            if (visibility == 0) {
                i = 2;
            } else if (visibility != 4) {
                if (visibility != 8) {
                    pt1.m6581o(hl0.m3740e(visibility, "Unknown visibility "));
                    return false;
                }
                i = 3;
            }
        }
        int i2 = ui2Var.f12812a;
        if (i != i2) {
            return (i == 2 || i2 == 2) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo5565l();

    /* JADX INFO: renamed from: m */
    public abstract void mo4185m(C0985wg c0985wg);

    /* JADX INFO: renamed from: n */
    public abstract void mo4186n();

    /* JADX INFO: renamed from: o */
    public void m6624o() {
        m6620d();
        IntentFilter intentFilterMo5563f = mo5563f();
        if (intentFilterMo5563f.countActions() == 0) {
            return;
        }
        if (((C0337f5) this.f10621a) == null) {
            this.f10621a = new C0337f5(this, 1);
        }
        ((LayoutInflaterFactory2C0752q7) this.f10622b).f10779q.registerReceiver((C0337f5) this.f10621a, intentFilterMo5563f);
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo4187p();

    /* JADX INFO: renamed from: q */
    public abstract void mo4188q();

    /* JADX INFO: renamed from: r */
    public abstract AbstractC0081bs mo1100r(byte[] bArr, int i);

    @Override // p000.fo1
    /* JADX INFO: renamed from: s */
    public eo1 mo169s(if2 if2Var) {
        Context context = (Context) this.f10621a;
        Class cls = (Class) this.f10622b;
        return new y12(context, if2Var.m4066j(File.class, cls), if2Var.m4066j(Uri.class, cls), cls);
    }

    /* JADX INFO: renamed from: t */
    public String m6625t(String str, String str2) {
        return ((String) this.f10621a) + str + "?key=" + str2;
    }

    /* JADX INFO: renamed from: u */
    public void m6626u(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) {
        if (byteBuffer.remaining() < bArr2.length + 16) {
            pt1.m6581o("Given ByteBuffer output is too small");
            return;
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f10621a;
        abstractC0081bs.getClass();
        if (byteBuffer.remaining() < bArr2.length) {
            pt1.m6581o("Given ByteBuffer output is too small");
            return;
        }
        abstractC0081bs.m1164C(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
        int iPosition2 = byteBuffer.position();
        byteBuffer.position(iPosition);
        byteBuffer.limit(iPosition2);
        ByteBuffer byteBufferM1163B = ((AbstractC0081bs) this.f10622b).m1163B(bArr, 0);
        byte[] bArr3 = new byte[32];
        byteBufferM1163B.get(bArr3);
        byte[] bArrM5289G = mb1.m5289G(bArr3, m6619w(new byte[0], byteBuffer));
        byteBuffer.limit(iLimit);
        byteBuffer.position(iPosition2);
        byteBuffer.put(bArrM5289G);
    }

    /* JADX INFO: renamed from: v */
    public byte[] m6627v(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < 16) {
            xv2.m8669l("ciphertext too short");
            return null;
        }
        int iPosition = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            byte[] bArr4 = new byte[32];
            ((AbstractC0081bs) this.f10622b).m1163B(bArr, 0).get(bArr4);
            if (!MessageDigest.isEqual(mb1.m5289G(bArr4, m6619w(bArr2, byteBuffer)), bArr3)) {
                throw new GeneralSecurityException("invalid MAC");
            }
            byteBuffer.position(iPosition);
            AbstractC0081bs abstractC0081bs = (AbstractC0081bs) this.f10621a;
            abstractC0081bs.getClass();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
            abstractC0081bs.m1164C(bArr, byteBufferAllocate, byteBuffer);
            return byteBufferAllocate.array();
        } catch (GeneralSecurityException e) {
            throw new AEADBadTagException(e.toString());
        }
    }

    public AbstractC0746q1(String str, Bundle bundle) {
        bundle.getClass();
        this.f10621a = str;
        this.f10622b = bundle;
    }

    public AbstractC0746q1(Context context) {
        this.f10621a = context;
    }

    public /* synthetic */ AbstractC0746q1(Object obj, Object obj2) {
        this.f10621a = obj;
        this.f10622b = obj2;
    }

    public AbstractC0746q1(LayoutInflaterFactory2C0752q7 layoutInflaterFactory2C0752q7) {
        this.f10622b = layoutInflaterFactory2C0752q7;
    }
}

package p000;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class xe3 extends a73 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC0679og f14368a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe3(AbstractC0679og abstractC0679og, Looper looper) {
        super(looper, 2);
        this.f14368a = abstractC0679og;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        e83 e83Var;
        AbstractC0679og abstractC0679og = this.f14368a;
        int i = abstractC0679og.f9014w.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (e83Var = (e83) message.obj) != null) {
                synchronized (e83Var) {
                    e83Var.f3380a = null;
                }
                AbstractC0679og abstractC0679og2 = e83Var.f3382c;
                synchronized (abstractC0679og2.f9002k) {
                    abstractC0679og2.f9002k.remove(e83Var);
                }
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !abstractC0679og.m5871n()) {
            e83 e83Var2 = (e83) message.obj;
            if (e83Var2 != null) {
                synchronized (e83Var2) {
                    e83Var2.f3380a = null;
                }
                AbstractC0679og abstractC0679og3 = e83Var2.f3382c;
                synchronized (abstractC0679og3.f9002k) {
                    abstractC0679og3.f9002k.remove(e83Var2);
                }
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            abstractC0679og.f9011t = new C0926uv(message.arg2, null, null);
            if (!abstractC0679og.f9012u && !TextUtils.isEmpty(abstractC0679og.mo1506j()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(abstractC0679og.mo1506j());
                    if (!abstractC0679og.f9012u) {
                        abstractC0679og.m5873q(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            C0926uv c0926uv = abstractC0679og.f9011t;
            if (c0926uv == null) {
                c0926uv = new C0926uv(8, null, null);
            }
            abstractC0679og.f9000i.mo5621l(c0926uv);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 5) {
            C0926uv c0926uv2 = abstractC0679og.f9011t;
            if (c0926uv2 == null) {
                c0926uv2 = new C0926uv(8, null, null);
            }
            abstractC0679og.f9000i.mo5621l(c0926uv2);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            abstractC0679og.f9000i.mo5621l(new C0926uv(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null));
            System.currentTimeMillis();
            return;
        }
        if (i4 == 6) {
            abstractC0679og.m5873q(5, null);
            s82 s82Var = abstractC0679og.f9005n;
            if (s82Var != null) {
                ((yy0) s82Var.f11874a).onConnectionSuspended(message.arg2);
            }
            System.currentTimeMillis();
            abstractC0679og.m5872p(5, 1, null);
            return;
        }
        if (i4 == 2 && !abstractC0679og.m5870m()) {
            e83 e83Var3 = (e83) message.obj;
            if (e83Var3 != null) {
                synchronized (e83Var3) {
                    e83Var3.f3380a = null;
                }
                AbstractC0679og abstractC0679og4 = e83Var3.f3382c;
                synchronized (abstractC0679og4.f9002k) {
                    abstractC0679og4.f9002k.remove(e83Var3);
                }
                return;
            }
            return;
        }
        int i5 = message.what;
        if (i5 != 2 && i5 != 1 && i5 != 7) {
            StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 34);
            sb.append("Don't know how to handle message: ");
            sb.append(i5);
            Log.wtf("GmsClient", sb.toString(), new Exception());
            return;
        }
        e83 e83Var4 = (e83) message.obj;
        synchronized (e83Var4) {
            try {
                bool = e83Var4.f3380a;
                if (e83Var4.f3381b) {
                    String string = e83Var4.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 47);
                    sb2.append("Callback proxy ");
                    sb2.append(string);
                    sb2.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb2.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            AbstractC0679og abstractC0679og5 = e83Var4.f3385f;
            int i6 = e83Var4.f3383d;
            if (i6 != 0) {
                abstractC0679og5.m5873q(1, null);
                Bundle bundle = e83Var4.f3384e;
                e83Var4.mo2615b(new C0926uv(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!e83Var4.mo2614a()) {
                abstractC0679og5.m5873q(1, null);
                e83Var4.mo2615b(new C0926uv(8, null, null));
            }
        }
        synchronized (e83Var4) {
            e83Var4.f3381b = true;
        }
        synchronized (e83Var4) {
            e83Var4.f3380a = null;
        }
        AbstractC0679og abstractC0679og6 = e83Var4.f3382c;
        synchronized (abstractC0679og6.f9002k) {
            abstractC0679og6.f9002k.remove(e83Var4);
        }
    }
}

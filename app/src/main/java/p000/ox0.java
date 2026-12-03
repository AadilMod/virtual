package p000;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class ox0 implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10013a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f10014b;

    public /* synthetic */ ox0(Object obj, int i) {
        this.f10013a = i;
        this.f10014b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        ComponentName componentName = null;
        switch (this.f10013a) {
            case 0:
                px0 px0Var = (px0) this.f10014b;
                int i = message.what;
                if (i == 1) {
                    px0Var.m6600b((nx0) message.obj);
                    return true;
                }
                if (i == 2) {
                    px0Var.f10544d.m9081m((nx0) message.obj);
                }
                return false;
            case 1:
                if (message.what != 0) {
                    return false;
                }
                if2 if2Var = (if2) this.f10014b;
                di2 di2Var = (di2) message.obj;
                synchronized (if2Var.f5506b) {
                    if (((di2) if2Var.f5508d) == di2Var || ((di2) if2Var.f5509e) == di2Var) {
                        if2Var.m4079r(di2Var, 2);
                    }
                    break;
                }
                return true;
            case 2:
                int i2 = message.arg1;
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    new StringBuilder(String.valueOf(i2).length() + 30);
                }
                um3 um3Var = (um3) this.f10014b;
                synchronized (um3Var) {
                    try {
                        SparseArray sparseArray = um3Var.f12891e;
                        wn3 wn3Var = (wn3) sparseArray.get(i2);
                        if (wn3Var != null) {
                            sparseArray.remove(i2);
                            um3Var.m7777d();
                            Bundle data = message.getData();
                            if (!data.getBoolean("unsupported", false)) {
                                switch (wn3Var.f13989e) {
                                    case 0:
                                        if (!data.getBoolean("ack", false)) {
                                            wn3Var.m8295c(new tm0("Invalid response to one way request", null));
                                        } else {
                                            wn3Var.m8294b(null);
                                        }
                                        break;
                                    default:
                                        Bundle bundle = data.getBundle("data");
                                        if (bundle == null) {
                                            bundle = Bundle.EMPTY;
                                        }
                                        wn3Var.m8294b(bundle);
                                        break;
                                }
                            } else {
                                wn3Var.m8295c(new tm0("Not supported by GmsCore", null));
                            }
                        } else {
                            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 39);
                            sb.append("Received response for unknown request: ");
                            sb.append(i2);
                            Log.w("MessengerIpcClient", sb.toString());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return true;
            default:
                int i3 = message.what;
                if (i3 == 0) {
                    jn3 jn3Var = (jn3) this.f10014b;
                    synchronized (jn3Var.f6285a) {
                        try {
                            gm3 gm3Var = (gm3) message.obj;
                            nm3 nm3Var = (nm3) jn3Var.f6285a.get(gm3Var);
                            if (nm3Var != null && nm3Var.f8537a.isEmpty()) {
                                if (nm3Var.f8539c) {
                                    gm3 gm3Var2 = nm3Var.f8541e;
                                    jn3 jn3Var2 = nm3Var.f8543g;
                                    jn3Var2.f6287c.removeMessages(1, gm3Var2);
                                    jn3Var2.f6288d.m6864G(jn3Var2.f6286b, nm3Var);
                                    nm3Var.f8539c = false;
                                    nm3Var.f8538b = 2;
                                }
                                jn3Var.f6285a.remove(gm3Var);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return true;
                }
                if (i3 != 1) {
                    return false;
                }
                jn3 jn3Var3 = (jn3) this.f10014b;
                synchronized (jn3Var3.f6285a) {
                    try {
                        gm3 gm3Var3 = (gm3) message.obj;
                        nm3 nm3Var2 = (nm3) jn3Var3.f6285a.get(gm3Var3);
                        if (nm3Var2 != null && nm3Var2.f8538b == 3) {
                            String strValueOf = String.valueOf(gm3Var3);
                            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 47);
                            sb2.append("Timeout waiting for ServiceConnection callback ");
                            sb2.append(strValueOf);
                            Log.e("GmsClientSupervisor", sb2.toString(), new Exception());
                            ComponentName componentName2 = nm3Var2.f8542f;
                            if (componentName2 == null) {
                                gm3Var3.getClass();
                            } else {
                                componentName = componentName2;
                            }
                            if (componentName == null) {
                                String str = gm3Var3.f4575b;
                                do0.m2306i(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            nm3Var2.onServiceDisconnected(componentName);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return true;
        }
    }
}

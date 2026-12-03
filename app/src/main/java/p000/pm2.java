package p000;

import android.util.Log;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.common.api.internal.zacm;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuth;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class pm2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10387a;

    /* JADX INFO: renamed from: b */
    public final Object f10388b;

    public pm2(q53 q53Var, ug1 ug1Var) {
        this.f10387a = 9;
        Objects.requireNonNull(q53Var);
        this.f10388b = ug1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0711p3 c0711p3;
        int i = 0;
        switch (this.f10387a) {
            case 0:
                qm2 qm2Var = (qm2) this.f10388b;
                qm2Var.m6820Z();
                qm2Var.f11052h0.postDelayed(this, 1000L);
                return;
            case 1:
                CheckableImageButton checkableImageButton = ((TextInputLayout) this.f10388b).f2214c.f15448m;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                return;
            case 2:
                ActionMenuView actionMenuView = ((Toolbar) this.f10388b).f569a;
                if (actionMenuView == null || (c0711p3 = actionMenuView.f531z) == null) {
                    return;
                }
                c0711p3.m6401n();
                return;
            case 3:
                ((iz2) this.f10388b).m4312m(0);
                return;
            case 4:
                j13 j13Var = (j13) this.f10388b;
                try {
                    try {
                        Socket socketM4336d = j13Var.m4336d();
                        synchronized (j13Var) {
                            j13Var.f5940b = socketM4336d;
                            if (j13Var.f5939a == 5) {
                                try {
                                    j13Var.f5940b.close();
                                    j13Var.f5940b = null;
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                            } else {
                                DataInputStream dataInputStream = new DataInputStream(socketM4336d.getInputStream());
                                OutputStream outputStream = socketM4336d.getOutputStream();
                                outputStream.write(j13Var.f5946h.m7215z());
                                byte[] bArr = new byte[1000];
                                ArrayList arrayList = new ArrayList();
                                boolean z = false;
                                int i2 = 0;
                                while (!z) {
                                    int i3 = dataInputStream.read();
                                    if (i3 == -1) {
                                        throw new k13("Connection closed before handshake was complete");
                                    }
                                    byte b = (byte) i3;
                                    bArr[i2] = b;
                                    int i4 = i2 + 1;
                                    if (b == 10 && bArr[i2 - 1] == 13) {
                                        String str = new String(bArr, j13.f5936m);
                                        if (str.trim().equals("")) {
                                            z = true;
                                        } else {
                                            arrayList.add(str.trim());
                                        }
                                        bArr = new byte[1000];
                                        i2 = 0;
                                    } else {
                                        if (i4 == 1000) {
                                            throw new k13("Unexpected long line in handshake: " + new String(bArr, j13.f5936m));
                                        }
                                        i2 = i4;
                                    }
                                }
                                s31 s31Var = j13Var.f5946h;
                                String str2 = (String) arrayList.get(0);
                                s31Var.getClass();
                                s31.m7173Z(str2);
                                arrayList.remove(0);
                                HashMap map = new HashMap();
                                int size = arrayList.size();
                                int i5 = 0;
                                while (i5 < size) {
                                    Object obj = arrayList.get(i5);
                                    i5++;
                                    String[] strArrSplit = ((String) obj).split(": ", 2);
                                    String str3 = strArrSplit[0];
                                    Locale locale = Locale.US;
                                    map.put(str3.toLowerCase(locale), strArrSplit[1].toLowerCase(locale));
                                }
                                j13Var.f5946h.getClass();
                                s31.m7172Y(map);
                                m13 m13Var = j13Var.f5945g;
                                m13Var.getClass();
                                m13Var.f7589f = Channels.newChannel(outputStream);
                                j13Var.f5944f.f7023a = dataInputStream;
                                j13Var.f5939a = 3;
                                j13Var.f5945g.f7590g.start();
                                sy2 sy2Var = j13Var.f5941c;
                                ((p13) sy2Var.f12165c).f10082i.execute(new o13(sy2Var, i));
                                j13Var.f5944f.m4948c();
                            }
                            j13Var.m4333a();
                            return;
                        }
                    } catch (Throwable th) {
                        j13Var.m4333a();
                        throw th;
                    }
                } catch (k13 e2) {
                    j13Var.f5941c.m7387m(e2);
                    break;
                } catch (Throwable th2) {
                    j13Var.f5941c.m7387m(new k13("error while connecting: " + th2.getMessage(), th2));
                    break;
                }
                break;
            case 5:
                m13 m13Var2 = (m13) this.f10388b;
                while (!m13Var2.f7586c && !Thread.interrupted()) {
                    try {
                        m13Var2.f7589f.write((ByteBuffer) m13Var2.f7584a.take());
                    } catch (IOException e3) {
                        k13 k13Var = new k13("IO Exception", e3);
                        j13 j13Var2 = m13Var2.f7588e;
                        j13Var2.f5941c.m7387m(k13Var);
                        if (j13Var2.f5939a == 3) {
                            j13Var2.m4333a();
                        }
                        j13Var2.m4334b();
                        return;
                    } catch (InterruptedException unused) {
                        return;
                    }
                }
                while (i < m13Var2.f7584a.size()) {
                    m13Var2.f7589f.write((ByteBuffer) m13Var2.f7584a.take());
                    i++;
                    break;
                }
                return;
            case 6:
                ((v53) this.f10388b).m7906a();
                return;
            case 7:
                v53 v53Var = (v53) ((b02) this.f10388b).f1076a;
                v53Var.f13169b.mo4492a(v53Var.f13169b.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 8:
                ((pn1) ((zacm) this.f10388b).zaf()).m6514c(new C0926uv(4, null, null));
                return;
            case 9:
                throw null;
            case 10:
                d13 d13Var = (d13) this.f10388b;
                synchronized (d13Var.f2819a) {
                    try {
                        if (d13Var.m2155b()) {
                            Log.e("WakeLock", String.valueOf(d13Var.f2828j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                            d13Var.m2157d();
                            if (d13Var.m2155b()) {
                                d13Var.f2821c = 1;
                                d13Var.m2158e();
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 11:
                if (((TaskCompletionSource) this.f10388b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            default:
                FirebaseAuth firebaseAuth = (FirebaseAuth) this.f10388b;
                Iterator it = firebaseAuth.f2394c.iterator();
                while (it.hasNext()) {
                    ((nv0) it.next()).m5695a(firebaseAuth);
                }
                return;
        }
    }

    public /* synthetic */ pm2(Object obj, int i) {
        this.f10387a = i;
        this.f10388b = obj;
    }
}

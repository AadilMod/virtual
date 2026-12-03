package p000;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w40 implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13708a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ x40 f13709b;

    public /* synthetic */ w40(x40 x40Var, int i) {
        this.f13708a = i;
        this.f13709b = x40Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String string;
        switch (this.f13708a) {
            case 0:
                x40 x40Var = this.f13709b;
                synchronized (x40Var) {
                    try {
                        a21 a21Var = (a21) x40Var.f14229a.get();
                        ArrayList arrayListM46a = a21Var.m46a();
                        synchronized (a21Var) {
                            a21Var.f26a.m8757a(new C0488ja(a21Var));
                        }
                        JSONArray jSONArray = new JSONArray();
                        for (int i = 0; i < arrayListM46a.size(); i++) {
                            C0420he c0420he = (C0420he) arrayListM46a.get(i);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("agent", c0420he.f4942a);
                            jSONObject.put("dates", new JSONArray((Collection) c0420he.f4943b));
                            jSONArray.put(jSONObject);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("heartbeats", jSONArray);
                        jSONObject2.put("version", "2");
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                        try {
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                            try {
                                gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                                gZIPOutputStream.close();
                                base64OutputStream.close();
                                string = byteArrayOutputStream.toString("UTF-8");
                            } catch (Throwable th) {
                                try {
                                    gZIPOutputStream.close();
                                    break;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            try {
                                base64OutputStream.close();
                                break;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                return string;
            default:
                x40 x40Var2 = this.f13709b;
                synchronized (x40Var2) {
                    a21 a21Var2 = (a21) x40Var2.f14229a.get();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strM969a = ((b60) x40Var2.f14231c.get()).m969a();
                    synchronized (a21Var2) {
                        String strM43b = a21.m43b(jCurrentTimeMillis);
                        strM969a.getClass();
                        a21Var2.f26a.m8757a(new C0613mo(a21Var2, strM43b, strM969a, new zy1(strM969a)));
                    }
                }
                return null;
        }
    }
}

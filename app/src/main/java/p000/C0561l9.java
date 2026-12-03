package p000;

import android.app.Activity;
import android.content.Context;
import android.widget.EditText;
import com.aadil.virtual.helper.BootActivity;
import com.aadil.virtual.helper.RemoteLib;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.platform.Platform;

/* JADX INFO: renamed from: l9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0561l9 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7143a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7144b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7145c;

    public /* synthetic */ C0561l9(tt0 tt0Var, i01 i01Var, String str) {
        this.f7143a = 8;
        this.f7144b = tt0Var;
        this.f7145c = i01Var;
    }

    @Override // p000.tt0
    public final Object invoke() {
        Object objM5437W;
        wz0 wz0Var;
        long jM6163a;
        Integer numM3756z;
        int i = 8;
        int i2 = 0;
        Http2Stream[] http2StreamArr = null;
        http2StreamArr = null;
        int i3 = 1;
        switch (this.f7143a) {
            case 0:
                C0598m9.m5269a((String) this.f7144b, (C0782r) this.f7145c);
                return fu2.f4218a;
            case 1:
                Context context = (Context) this.f7144b;
                BootActivity bootActivity = (BootActivity) this.f7145c;
                int i4 = BootActivity.f1811d;
                bootActivity.runOnUiThread(new RunnableC0563lb(bootActivity, RemoteLib.INSTANCE.sync(context, new C1024xi(bootActivity, i3)), context, i3));
                return fu2.f4218a;
            case 2:
                ((vt0) this.f7144b).invoke(((w52) this.f7145c).f13714a);
                return fu2.f4218a;
            case 3:
                String str = (String) this.f7144b;
                s80 s80Var = (s80) this.f7145c;
                try {
                    File[] fileArrListFiles = new File(str).listFiles();
                    if (fileArrListFiles == null) {
                        fileArrListFiles = new File[0];
                    }
                    ArrayList arrayList = new ArrayList();
                    int length = fileArrListFiles.length;
                    while (i2 < length) {
                        File file = fileArrListFiles[i2];
                        if (file.isFile()) {
                            String name = file.getName();
                            name.getClass();
                            if (il2.m4148B(name, ".so", true)) {
                                arrayList.add(file);
                            }
                        }
                        i2++;
                    }
                    objM5437W = AbstractC0617ms.m5437W(arrayList, new kj2(i));
                    break;
                } catch (Throwable unused) {
                    objM5437W = hf0.f4949a;
                }
                ks0 ks0VarM3852m = s80Var.m3852m();
                if (ks0VarM3852m != null) {
                    ks0VarM3852m.runOnUiThread(new RunnableC0563lb(s80Var, objM5437W, str, 9));
                }
                return fu2.f4218a;
            case 4:
                s80 s80Var2 = (s80) this.f7144b;
                String str2 = ((s70) this.f7145c).f11852a;
                s80Var2.f11867i0 = str2;
                EditText editText = s80Var2.f11866h0;
                if (editText != null) {
                    editText.setText(str2);
                }
                return fu2.f4218a;
            case 5:
                s80 s80Var3 = (s80) this.f7144b;
                File file2 = (File) this.f7145c;
                String name2 = file2.getName();
                name2.getClass();
                s80Var3.f11867i0 = name2;
                EditText editText2 = s80Var3.f11866h0;
                if (editText2 != null) {
                    editText2.setText(file2.getName());
                }
                return fu2.f4218a;
            case 6:
                Context context2 = (Context) this.f7144b;
                s80 s80Var4 = (s80) this.f7145c;
                context2.getClass();
                List listM4230B = iw2.m4230B(context2);
                ks0 ks0VarM3852m2 = s80Var4.m3852m();
                if (ks0VarM3852m2 != null) {
                    ks0VarM3852m2.runOnUiThread(new RunnableC0563lb(s80Var4, listM4230B, context2, i));
                }
                return fu2.f4218a;
            case 7:
                i01 i01Var = (i01) this.f7144b;
                bx2 bx2Var = (bx2) this.f7145c;
                dx2 dx2Var = dx2.f3223a;
                Context context3 = i01Var.f5309f0;
                if (context3 == null) {
                    mb1.m5284A("appCtx");
                    throw null;
                }
                cx2 cx2VarM2421e = dx2.m2421e(dx2Var, context3, bx2Var);
                i01Var.m3931j0(cx2VarM2421e != null ? li2.m5066g("Slot ", cx2VarM2421e.f2749a, " created") : "Could not create a new slot");
                i01Var.m3928g0(true);
                return fu2.f4218a;
            case 8:
                tt0 tt0Var = (tt0) this.f7144b;
                i01 i01Var2 = (i01) this.f7145c;
                int i5 = 5;
                try {
                    tt0Var.invoke();
                    wz0Var = new wz0(i5, i01Var2);
                } catch (Throwable th) {
                    try {
                        File file3 = C0661nz.f8742a;
                        Context context4 = i01Var2.f5309f0;
                        if (context4 == null) {
                            mb1.m5284A("appCtx");
                            throw null;
                        }
                        C0661nz.m5742s(context4, "GOOGLE SERVICES", "Action failed", th);
                        i01Var2.m3931j0("Failed (" + th.getClass().getSimpleName() + "). " + i01Var2.m3922a0());
                        wz0Var = new wz0(i5, i01Var2);
                    } catch (Throwable th2) {
                        i01Var2.m3932k0(new wz0(i5, i01Var2));
                        throw th2;
                    }
                }
                i01Var2.m3932k0(wz0Var);
                return fu2.f4218a;
            case 9:
                Http2Connection http2Connection = (Http2Connection) this.f7144b;
                Http2Stream http2Stream = (Http2Stream) this.f7145c;
                try {
                    http2Connection.f9682a.mo6067b(http2Stream);
                    break;
                } catch (IOException e) {
                    Platform platform = Platform.f9792a;
                    Platform.f9792a.mo6179k(4, "Http2Connection.Listener failure for " + http2Connection.f9684c, e);
                    try {
                        http2Stream.m6146e(ErrorCode.PROTOCOL_ERROR, e);
                        break;
                    } catch (IOException unused2) {
                    }
                }
                return fu2.f4218a;
            case 10:
                Http2Connection.ReaderRunnable readerRunnable = (Http2Connection.ReaderRunnable) this.f7144b;
                Settings settings = (Settings) this.f7145c;
                w52 w52Var = new w52();
                Http2Connection http2Connection2 = Http2Connection.this;
                synchronized (http2Connection2.f9679C) {
                    try {
                        synchronized (http2Connection2) {
                            try {
                                Settings settings2 = http2Connection2.f9699x;
                                Settings settings3 = new Settings();
                                settings2.getClass();
                                for (int i6 = 0; i6 < 10; i6++) {
                                    if (((1 << i6) & settings2.f9765a) != 0) {
                                        settings3.m6164b(i6, settings2.f9766b[i6]);
                                    }
                                }
                                for (int i7 = 0; i7 < 10; i7++) {
                                    if (((1 << i7) & settings.f9765a) != 0) {
                                        settings3.m6164b(i7, settings.f9766b[i7]);
                                    }
                                }
                                w52Var.f13714a = settings3;
                                jM6163a = ((long) settings3.m6163a()) - ((long) settings2.m6163a());
                                if (jM6163a != 0 && !http2Connection2.f9683b.isEmpty()) {
                                    http2StreamArr = (Http2Stream[]) http2Connection2.f9683b.values().toArray(new Http2Stream[0]);
                                }
                                Settings settings4 = (Settings) w52Var.f13714a;
                                settings4.getClass();
                                http2Connection2.f9699x = settings4;
                                TaskQueue.m6018b(http2Connection2.f9691p, http2Connection2.f9684c + " onSettings", new C0561l9(11, http2Connection2, w52Var), 6);
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                        try {
                            http2Connection2.f9679C.m6157f((Settings) w52Var.f13714a);
                        } catch (IOException e2) {
                            ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
                            http2Connection2.m6129f(errorCode, errorCode, e2);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                if (http2StreamArr != null) {
                    int length2 = http2StreamArr.length;
                    while (i2 < length2) {
                        Http2Stream http2Stream2 = http2StreamArr[i2];
                        synchronized (http2Stream2) {
                            http2Stream2.f9732e += jM6163a;
                            if (jM6163a > 0) {
                                http2Stream2.notifyAll();
                            }
                            break;
                        }
                        i2++;
                    }
                }
                return fu2.f4218a;
            case 11:
                Http2Connection http2Connection3 = (Http2Connection) this.f7144b;
                http2Connection3.f9682a.mo6066a(http2Connection3, (Settings) ((w52) this.f7145c).f13714a);
                return fu2.f4218a;
            case 12:
                do0.m2317y((Activity) this.f7145c, (String) this.f7144b);
                return fu2.f4218a;
            default:
                Context context5 = (Context) this.f7145c;
                String str3 = (String) this.f7144b;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    File file4 = new File(context5.getFilesDir(), "dev");
                    file4.mkdirs();
                    File file5 = new File(file4, "seccomp.cfg");
                    File file6 = file5.isFile() ? file5 : null;
                    if (file6 != null) {
                        ArrayList arrayListM8884Y = yl0.m8884Y(file6);
                        int size = arrayListM8884Y.size();
                        int i8 = 0;
                        while (i8 < size) {
                            Object obj = arrayListM8884Y.get(i8);
                            i8++;
                            String str4 = (String) obj;
                            int iM257L = al2.m257L(str4, '=', 0, 6);
                            if (iM257L > 0 && (numM3756z = hl2.m3756z(al2.m275d0(str4.substring(iM257L + 1)).toString())) != null) {
                                linkedHashMap.put(al2.m275d0(str4.substring(0, iM257L)).toString(), Integer.valueOf(numM3756z.intValue()));
                            }
                        }
                    }
                } catch (Throwable unused3) {
                }
                linkedHashMap.put(str3, 2);
                File file7 = new File(context5.getFilesDir(), "dev");
                file7.mkdirs();
                return Boolean.valueOf(zx0.m9283E(new File(file7, "seccomp.cfg"), AbstractC0617ms.m5431Q(linkedHashMap.entrySet(), "\n", null, null, new lw1(4), 30)));
        }
    }

    public /* synthetic */ C0561l9(int i, Object obj, Object obj2) {
        this.f7143a = i;
        this.f7144b = obj;
        this.f7145c = obj2;
    }

    public /* synthetic */ C0561l9(int i, Context context, String str) {
        this.f7143a = i;
        this.f7145c = context;
        this.f7144b = str;
    }
}

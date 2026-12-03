package p000;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.Editable;
import android.widget.EditText;
import android.widget.RadioButton;
import com.aadil.virtual.helper.EngineBoot;
import com.google.android.material.textfield.TextInputEditText;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: renamed from: vy */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0966vy implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13649a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13650b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f13651c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f13652d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f13653e;

    public /* synthetic */ C0966vy(mu0 mu0Var, Context context, String str, vt0 vt0Var, int i) {
        this.f13649a = i;
        this.f13651c = mu0Var;
        this.f13650b = context;
        this.f13652d = str;
        this.f13653e = vt0Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:53:0x0191  */
    /* JADX WARN: Code duplicated, block: B:56:0x019a  */
    /* JADX WARN: Code duplicated, block: B:57:0x019c  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f4 A[SYNTHETIC] */
    @Override // p000.tt0
    public final Object invoke() {
        final String strM5067h;
        String string;
        DialogInterfaceC0787r4 dialogInterfaceC0787r4;
        ks0 ks0VarM3840Q;
        String str;
        Iterator it;
        Object next;
        s70 s70Var;
        Uri uriFromFile;
        final String strM5067h2;
        String string2 = "";
        final int i = 0;
        final int i2 = 1;
        switch (this.f13649a) {
            case 0:
                TextInputEditText textInputEditText = (TextInputEditText) this.f13651c;
                oj1 oj1Var = (oj1) this.f13652d;
                Context context = (Context) this.f13650b;
                C0257cz c0257cz = (C0257cz) this.f13653e;
                Editable text = textInputEditText.getText();
                String string3 = text != null ? text.toString() : null;
                new Thread(new RunnableC1040xy(context, string3 != null ? string3 : "", oj1Var.isChecked(), c0257cz)).start();
                break;
            case 1:
                vt0 vt0Var = (vt0) this.f13651c;
                Context context2 = (Context) this.f13650b;
                final String str2 = (String) this.f13652d;
                final vt0 vt0Var2 = (vt0) this.f13653e;
                try {
                    context2.getClass();
                    strM5067h = (String) vt0Var.invoke(context2);
                } catch (Throwable th) {
                    strM5067h = li2.m5067h("Error: ", th.getMessage());
                }
                w70.f13731a.post(new Runnable() { // from class: u70
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3 = i;
                        String str3 = strM5067h;
                        vt0 vt0Var3 = vt0Var2;
                        String str4 = str2;
                        switch (i3) {
                            case 0:
                                e80.INSTANCE.getClass();
                                e80.m2611h(str4, false);
                                vt0Var3.invoke(str3);
                                break;
                            default:
                                h61.INSTANCE.getClass();
                                h61.m3638l(str4, false);
                                vt0Var3.invoke(str3);
                                break;
                        }
                    }
                });
                break;
            case 2:
                r70 r70Var = r70.f11389c;
                C0640ne c0640ne = (C0640ne) this.f13651c;
                s80 s80Var = (s80) this.f13652d;
                d80 d80Var = (d80) this.f13650b;
                w52 w52Var = (w52) this.f13653e;
                r70 r70Var2 = ((RadioButton) c0640ne.f8401f).isChecked() ? r70Var : ((RadioButton) c0640ne.f8403h).isChecked() ? r70.f11388b : r70.f11387a;
                String str3 = s80Var.f11867i0;
                if (r70Var2 != r70Var) {
                    string = al2.m275d0(((EditText) c0640ne.f8396a).getText().toString()).toString();
                    e80 e80Var = e80.INSTANCE;
                    Context contextM3841R = s80Var.m3841R();
                    String strM2196b = d80Var.m2196b();
                    e80Var.getClass();
                    strM2196b.getClass();
                    str3.getClass();
                    string.getClass();
                    contextM3841R.getApplicationContext().getSharedPreferences("dev_apps", 0).edit().putString("mode_".concat(strM2196b), r70Var2.name()).putString("path_".concat(strM2196b), str3).putString("act_".concat(strM2196b), string).apply();
                    zx0.m9305x(s80Var.m3841R(), d80Var.m2196b());
                    dialogInterfaceC0787r4 = (DialogInterfaceC0787r4) w52Var.f13714a;
                    if (dialogInterfaceC0787r4 != null) {
                        dialogInterfaceC0787r4.dismiss();
                    }
                    ks0VarM3840Q = s80Var.m3840Q();
                    if (r70Var2 == r70Var) {
                        str = string2;
                    } else {
                        str = null;
                    }
                    if (!AbstractC0694on.f9876p) {
                        AbstractC0694on.f9876p = true;
                        Context applicationContext = ks0VarM3840Q.getApplicationContext();
                        s31 s31Var = new s31(ks0VarM3840Q, d80Var.m2195a());
                        s31Var.m7193U("Checking server", "Please wait a moment", "cloud");
                        hv0.f5238a.m3891e(ks0VarM3840Q, s31Var, new y70(applicationContext, ks0VarM3840Q, s31Var, d80Var, r70Var2, str, string, 1), new C0294e(7));
                    }
                } else if (str3.length() == 0) {
                    s80Var.m7228d0("Choose your library");
                } else {
                    String strM2196b2 = d80Var.m2196b();
                    Context contextM3841R2 = s80Var.m3841R();
                    e80.INSTANCE.getClass();
                    strM2196b2.getClass();
                    String string4 = contextM3841R2.getApplicationContext().getSharedPreferences("dev_apps", 0).getString("dir_".concat(strM2196b2), "");
                    string2 = string4 != null ? string4 : "";
                    if (Build.VERSION.SDK_INT < 30 || !Environment.isExternalStorageManager() || string2.length() <= 0) {
                        it = iw2.m4230B(contextM3841R2).iterator();
                        do {
                            if (it.hasNext()) {
                                next = it.next();
                            } else {
                                next = null;
                            }
                            s70Var = (s70) next;
                            if (s70Var != null) {
                                uriFromFile = s70Var.f11853b;
                            } else {
                                uriFromFile = null;
                            }
                        } while (!((s70) next).f11852a.equals(str3));
                        s70Var = (s70) next;
                        if (s70Var != null) {
                            uriFromFile = s70Var.f11853b;
                        } else {
                            uriFromFile = null;
                        }
                    } else {
                        File file = new File(string2, str3);
                        if (file.isFile()) {
                            uriFromFile = Uri.fromFile(file);
                        } else {
                            it = iw2.m4230B(contextM3841R2).iterator();
                            do {
                                if (it.hasNext()) {
                                    next = it.next();
                                } else {
                                    next = null;
                                }
                                s70Var = (s70) next;
                                if (s70Var != null) {
                                    uriFromFile = s70Var.f11853b;
                                } else {
                                    uriFromFile = null;
                                }
                            } while (!((s70) next).f11852a.equals(str3));
                            s70Var = (s70) next;
                            if (s70Var != null) {
                                uriFromFile = s70Var.f11853b;
                            } else {
                                uriFromFile = null;
                            }
                        }
                    }
                    if (uriFromFile == null) {
                        ae0.m158j(s80Var.m3840Q(), "error_outline", "Library not found", "There is no file with this name in your library folder anymore. Choose it again.", str3, null, null, "Close", null, null, null, 16224);
                    } else {
                        string2 = uriFromFile.toString();
                        string2.getClass();
                        string = al2.m275d0(((EditText) c0640ne.f8396a).getText().toString()).toString();
                        e80 e80Var2 = e80.INSTANCE;
                        Context contextM3841R3 = s80Var.m3841R();
                        String strM2196b3 = d80Var.m2196b();
                        e80Var2.getClass();
                        strM2196b3.getClass();
                        str3.getClass();
                        string.getClass();
                        contextM3841R3.getApplicationContext().getSharedPreferences("dev_apps", 0).edit().putString("mode_".concat(strM2196b3), r70Var2.name()).putString("path_".concat(strM2196b3), str3).putString("act_".concat(strM2196b3), string).apply();
                        zx0.m9305x(s80Var.m3841R(), d80Var.m2196b());
                        dialogInterfaceC0787r4 = (DialogInterfaceC0787r4) w52Var.f13714a;
                        if (dialogInterfaceC0787r4 != null) {
                            dialogInterfaceC0787r4.dismiss();
                        }
                        ks0VarM3840Q = s80Var.m3840Q();
                        if (r70Var2 == r70Var) {
                            str = string2;
                        } else {
                            str = null;
                        }
                        if (!AbstractC0694on.f9876p) {
                            AbstractC0694on.f9876p = true;
                            Context applicationContext2 = ks0VarM3840Q.getApplicationContext();
                            s31 s31Var2 = new s31(ks0VarM3840Q, d80Var.m2195a());
                            s31Var2.m7193U("Checking server", "Please wait a moment", "cloud");
                            hv0.f5238a.m3891e(ks0VarM3840Q, s31Var2, new y70(applicationContext2, ks0VarM3840Q, s31Var2, d80Var, r70Var2, str, string, 1), new C0294e(7));
                        }
                    }
                }
                break;
            default:
                ju0 ju0Var = (ju0) this.f13651c;
                Context context3 = (Context) this.f13650b;
                final String str4 = (String) this.f13652d;
                final vt0 vt0Var3 = (vt0) this.f13653e;
                try {
                    context3.getClass();
                    dx2 dx2Var = dx2.f3223a;
                    strM5067h2 = (String) ju0Var.invoke(context3, Integer.valueOf(dx2.m2418b(context3)));
                } catch (Throwable th2) {
                    strM5067h2 = li2.m5067h("Error: ", EngineBoot.INSTANCE.explain(th2));
                }
                zv0.f15748a.post(new Runnable() { // from class: u70
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3 = i2;
                        String str5 = strM5067h2;
                        vt0 vt0Var4 = vt0Var3;
                        String str6 = str4;
                        switch (i3) {
                            case 0:
                                e80.INSTANCE.getClass();
                                e80.m2611h(str6, false);
                                vt0Var4.invoke(str5);
                                break;
                            default:
                                h61.INSTANCE.getClass();
                                h61.m3638l(str6, false);
                                vt0Var4.invoke(str5);
                                break;
                        }
                    }
                });
                break;
        }
        return fu2.f4218a;
    }

    public /* synthetic */ C0966vy(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f13649a = i;
        this.f13651c = obj;
        this.f13652d = obj2;
        this.f13650b = obj3;
        this.f13653e = obj4;
    }
}

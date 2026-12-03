package p000;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i80 implements tt0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5416a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ s80 f5417b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ d80 f5418c;

    public /* synthetic */ i80(s80 s80Var, d80 d80Var, int i) {
        this.f5416a = i;
        this.f5417b = s80Var;
        this.f5418c = d80Var;
    }

    @Override // p000.tt0
    public final Object invoke() {
        int i = this.f5416a;
        final int i2 = 0;
        final int i3 = 2;
        final s80 s80Var = this.f5417b;
        fu2 fu2Var = fu2.f4218a;
        final d80 d80Var = this.f5418c;
        switch (i) {
            case 0:
                String strM3742g = hl0.m3742g("Uninstall ", d80Var.m2195a(), "?");
                s80 s80Var2 = this.f5417b;
                s80Var2.m7224X("delete", strM3742g, "The app and its data will be removed from the developer space.", "Uninstall", new i80(s80Var2, d80Var, 3));
                break;
            case 1:
                String strM3742g2 = hl0.m3742g("Reinstall ", d80Var.m2195a(), "?");
                s80 s80Var3 = this.f5417b;
                s80Var3.m7224X("refresh", strM3742g2, "The app is cloned again from the copy on your device. Its data is wiped.", "Reinstall", new i80(s80Var3, d80Var, 5));
                break;
            case 2:
                String strM3742g3 = hl0.m3742g("Clear data of ", d80Var.m2195a(), "?");
                s80 s80Var4 = this.f5417b;
                s80Var4.m7224X("cleaning_services", strM3742g3, "Progress and settings stored in the developer space are deleted.", "Clear data", new i80(s80Var4, d80Var, 4));
                break;
            case 3:
                Handler handler = w70.f13731a;
                w70.m8148c(s80Var.m3841R(), d80Var.m2196b(), new vt0() { // from class: l80
                    @Override // p000.vt0
                    public final Object invoke(Object obj) {
                        int i4 = i2;
                        fu2 fu2Var2 = fu2.f4218a;
                        d80 d80Var2 = d80Var;
                        s80 s80Var5 = s80Var;
                        String str = (String) obj;
                        switch (i4) {
                            case 0:
                                String strM7226Z = s80Var5.m7226Z("uninstall", d80Var2.m2196b(), str);
                                if (strM7226Z == null) {
                                    strM7226Z = d80Var2.m2195a() + " uninstalled";
                                }
                                s80Var5.m7228d0(strM7226Z);
                                break;
                            case 1:
                                String strM7226Z2 = s80Var5.m7226Z("clear data", d80Var2.m2196b(), str);
                                if (strM7226Z2 == null) {
                                    strM7226Z2 = "Data cleared";
                                }
                                s80Var5.m7228d0(strM7226Z2);
                                break;
                            default:
                                String strM7226Z3 = s80Var5.m7226Z("reinstall", d80Var2.m2196b(), str);
                                if (strM7226Z3 == null) {
                                    strM7226Z3 = d80Var2.m2195a() + " reinstalled";
                                }
                                s80Var5.m7228d0(strM7226Z3);
                                break;
                        }
                        return fu2Var2;
                    }
                }, new vt0() { // from class: t70
                    @Override // p000.vt0
                    public final Object invoke(Object obj) {
                        int i4 = i3;
                        d80 d80Var2 = d80Var;
                        Context context = (Context) obj;
                        switch (i4) {
                            case 0:
                                context.getClass();
                                int iM2441h = dx2.f3223a.m2441h(context);
                                try {
                                    dx2.m2431p(iM2441h, d80Var2.m2196b());
                                    break;
                                } catch (Throwable unused) {
                                }
                                dx2 dx2Var = dx2.f3223a;
                                dx2.m2440y(iM2441h, d80Var2.m2196b());
                                Handler handler2 = w70.f13731a;
                                return w70.m8146a(context, new v70(d80Var2.m2196b(), d80Var2.m2195a()), iM2441h);
                            case 1:
                                context.getClass();
                                dx2 dx2Var2 = dx2.f3223a;
                                if (dx2.m2420d(dx2Var2.m2441h(context), d80Var2.m2196b())) {
                                    return null;
                                }
                                return "Could not clear data";
                            default:
                                context.getClass();
                                if (!dx2.m2440y(dx2.f3223a.m2441h(context), d80Var2.m2196b())) {
                                    return li2.m5067h("Could not uninstall ", d80Var2.m2195a());
                                }
                                e80.INSTANCE.m2613e(context, d80Var2.m2196b());
                                return null;
                        }
                    }
                });
                break;
            case 4:
                Handler handler2 = w70.f13731a;
                final int i4 = 1;
                w70.m8148c(s80Var.m3841R(), d80Var.m2196b(), new vt0() { // from class: l80
                    @Override // p000.vt0
                    public final Object invoke(Object obj) {
                        int i5 = i4;
                        fu2 fu2Var2 = fu2.f4218a;
                        d80 d80Var2 = d80Var;
                        s80 s80Var5 = s80Var;
                        String str = (String) obj;
                        switch (i5) {
                            case 0:
                                String strM7226Z = s80Var5.m7226Z("uninstall", d80Var2.m2196b(), str);
                                if (strM7226Z == null) {
                                    strM7226Z = d80Var2.m2195a() + " uninstalled";
                                }
                                s80Var5.m7228d0(strM7226Z);
                                break;
                            case 1:
                                String strM7226Z2 = s80Var5.m7226Z("clear data", d80Var2.m2196b(), str);
                                if (strM7226Z2 == null) {
                                    strM7226Z2 = "Data cleared";
                                }
                                s80Var5.m7228d0(strM7226Z2);
                                break;
                            default:
                                String strM7226Z3 = s80Var5.m7226Z("reinstall", d80Var2.m2196b(), str);
                                if (strM7226Z3 == null) {
                                    strM7226Z3 = d80Var2.m2195a() + " reinstalled";
                                }
                                s80Var5.m7228d0(strM7226Z3);
                                break;
                        }
                        return fu2Var2;
                    }
                }, new vt0() { // from class: t70
                    @Override // p000.vt0
                    public final Object invoke(Object obj) {
                        int i5 = i4;
                        d80 d80Var2 = d80Var;
                        Context context = (Context) obj;
                        switch (i5) {
                            case 0:
                                context.getClass();
                                int iM2441h = dx2.f3223a.m2441h(context);
                                try {
                                    dx2.m2431p(iM2441h, d80Var2.m2196b());
                                    break;
                                } catch (Throwable unused) {
                                }
                                dx2 dx2Var = dx2.f3223a;
                                dx2.m2440y(iM2441h, d80Var2.m2196b());
                                Handler handler3 = w70.f13731a;
                                return w70.m8146a(context, new v70(d80Var2.m2196b(), d80Var2.m2195a()), iM2441h);
                            case 1:
                                context.getClass();
                                dx2 dx2Var2 = dx2.f3223a;
                                if (dx2.m2420d(dx2Var2.m2441h(context), d80Var2.m2196b())) {
                                    return null;
                                }
                                return "Could not clear data";
                            default:
                                context.getClass();
                                if (!dx2.m2440y(dx2.f3223a.m2441h(context), d80Var2.m2196b())) {
                                    return li2.m5067h("Could not uninstall ", d80Var2.m2195a());
                                }
                                e80.INSTANCE.m2613e(context, d80Var2.m2196b());
                                return null;
                        }
                    }
                });
                break;
            default:
                Handler handler3 = w70.f13731a;
                w70.m8148c(s80Var.m3841R(), d80Var.m2196b(), new vt0() { // from class: l80
                    @Override // p000.vt0
                    public final Object invoke(Object obj) {
                        int i5 = i3;
                        fu2 fu2Var2 = fu2.f4218a;
                        d80 d80Var2 = d80Var;
                        s80 s80Var5 = s80Var;
                        String str = (String) obj;
                        switch (i5) {
                            case 0:
                                String strM7226Z = s80Var5.m7226Z("uninstall", d80Var2.m2196b(), str);
                                if (strM7226Z == null) {
                                    strM7226Z = d80Var2.m2195a() + " uninstalled";
                                }
                                s80Var5.m7228d0(strM7226Z);
                                break;
                            case 1:
                                String strM7226Z2 = s80Var5.m7226Z("clear data", d80Var2.m2196b(), str);
                                if (strM7226Z2 == null) {
                                    strM7226Z2 = "Data cleared";
                                }
                                s80Var5.m7228d0(strM7226Z2);
                                break;
                            default:
                                String strM7226Z3 = s80Var5.m7226Z("reinstall", d80Var2.m2196b(), str);
                                if (strM7226Z3 == null) {
                                    strM7226Z3 = d80Var2.m2195a() + " reinstalled";
                                }
                                s80Var5.m7228d0(strM7226Z3);
                                break;
                        }
                        return fu2Var2;
                    }
                }, new vt0() { // from class: t70
                    @Override // p000.vt0
                    public final Object invoke(Object obj) {
                        int i5 = i2;
                        d80 d80Var2 = d80Var;
                        Context context = (Context) obj;
                        switch (i5) {
                            case 0:
                                context.getClass();
                                int iM2441h = dx2.f3223a.m2441h(context);
                                try {
                                    dx2.m2431p(iM2441h, d80Var2.m2196b());
                                    break;
                                } catch (Throwable unused) {
                                }
                                dx2 dx2Var = dx2.f3223a;
                                dx2.m2440y(iM2441h, d80Var2.m2196b());
                                Handler handler4 = w70.f13731a;
                                return w70.m8146a(context, new v70(d80Var2.m2196b(), d80Var2.m2195a()), iM2441h);
                            case 1:
                                context.getClass();
                                dx2 dx2Var2 = dx2.f3223a;
                                if (dx2.m2420d(dx2Var2.m2441h(context), d80Var2.m2196b())) {
                                    return null;
                                }
                                return "Could not clear data";
                            default:
                                context.getClass();
                                if (!dx2.m2440y(dx2.f3223a.m2441h(context), d80Var2.m2196b())) {
                                    return li2.m5067h("Could not uninstall ", d80Var2.m2195a());
                                }
                                e80.INSTANCE.m2613e(context, d80Var2.m2196b());
                                return null;
                        }
                    }
                });
                break;
        }
        return fu2Var;
    }
}

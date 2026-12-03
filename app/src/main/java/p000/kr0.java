package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class kr0 {

    /* JADX INFO: renamed from: a */
    public static final qg1 f6909a = new qg1(16);

    /* JADX INFO: renamed from: b */
    public static final ThreadPoolExecutor f6910b;

    /* JADX INFO: renamed from: c */
    public static final Object f6911c;

    /* JADX INFO: renamed from: d */
    public static final ah2 f6912d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0972w3(2));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f6910b = threadPoolExecutor;
        f6911c = new Object();
        f6912d = new ah2(0);
    }

    /* JADX INFO: renamed from: a */
    public static String m4853a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((er0) list.get(i2)).f3635g);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static jr0 m4854b(String str, Context context, List list, int i) {
        int i2;
        Typeface typefaceMo3371i;
        qg1 qg1Var = f6909a;
        v41.m7884c("getFontSync");
        try {
            Typeface typeface = (Typeface) qg1Var.m6754f(str);
            if (typeface != null) {
                jr0 jr0Var = new jr0(typeface);
                Trace.endSection();
                return jr0Var;
            }
            try {
                ug1 ug1VarM2355a = dr0.m2355a(context, list);
                List list2 = (List) ug1VarM2355a.f12786c;
                int i3 = ug1VarM2355a.f12785b;
                if (i3 == 0) {
                    pr0[] pr0VarArr = (pr0[]) list2.get(0);
                    if (pr0VarArr == null || pr0VarArr.length == 0) {
                        i2 = 1;
                    } else {
                        int length = pr0VarArr.length;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= length) {
                                i2 = 0;
                                break;
                            }
                            int i5 = pr0VarArr[i4].f10457f;
                            if (i5 != 0) {
                                if (i5 >= 0) {
                                    i2 = i5;
                                    break;
                                }
                                i2 = -3;
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        i2 = -3;
                        break;
                    }
                    i2 = -2;
                }
                if (i2 != 0) {
                    jr0 jr0Var2 = new jr0(i2);
                    Trace.endSection();
                    return jr0Var2;
                }
                if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                    pr0[] pr0VarArr2 = (pr0[]) list2.get(0);
                    gf2 gf2Var = mt2.f8033a;
                    v41.m7884c("TypefaceCompat.createFromFontInfo");
                    try {
                        typefaceMo3371i = mt2.f8033a.mo3371i(context, pr0VarArr2, i);
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    gf2 gf2Var2 = mt2.f8033a;
                    v41.m7884c("TypefaceCompat.createFromFontInfoWithFallback");
                    try {
                        typefaceMo3371i = mt2.f8033a.mo3372j(context, list2, i);
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                if (typefaceMo3371i == null) {
                    jr0 jr0Var3 = new jr0(-3);
                    Trace.endSection();
                    return jr0Var3;
                }
                qg1Var.m6758j(str, typefaceMo3371i);
                jr0 jr0Var4 = new jr0(typefaceMo3371i);
                Trace.endSection();
                return jr0Var4;
            } catch (PackageManager.NameNotFoundException unused) {
                jr0 jr0Var5 = new jr0(-1);
                Trace.endSection();
                return jr0Var5;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }
}

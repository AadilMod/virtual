package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public abstract class mt2 {

    /* JADX INFO: renamed from: a */
    public static final gf2 f8033a;

    /* JADX INFO: renamed from: b */
    public static final qg1 f8034b;

    /* JADX INFO: renamed from: c */
    public static Paint f8035c;

    static {
        v41.m7884c("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            f8033a = new st2(15);
        } else if (i >= 29) {
            f8033a = new rt2(15);
        } else if (i >= 28) {
            f8033a = new qt2();
        } else if (i >= 26) {
            f8033a = new pt2();
        } else {
            Method method = ot2.f9960s;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                f8033a = new ot2(15);
            } else {
                f8033a = new nt2(15);
            }
        }
        f8034b = new qg1(16);
        f8035c = null;
        Trace.endSection();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static Typeface m5460a(Context context, lr0 lr0Var, Resources resources, int i, String str, int i2, int i3, ye3 ye3Var, boolean z) {
        Typeface typefaceMo3370h;
        Typeface typefaceBuild;
        FontFamily fontFamilyBuild;
        int i4 = 14;
        int i5 = -3;
        if (lr0Var instanceof or0) {
            or0 or0Var = (or0) lr0Var;
            String str2 = or0Var.f9920d;
            typefaceMo3370h = null;
            int i6 = 1;
            boolean z2 = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (TextUtils.isEmpty(str2) || (typefaceBuild = m5462c(str2)) == null) {
                ArrayList arrayList = or0Var.f9917a;
                if (arrayList.size() != 1) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        int i7 = 0;
                        while (true) {
                            if (i7 >= arrayList.size()) {
                                Typeface.CustomFallbackBuilder customFallbackBuilderM4922c = null;
                                int i8 = 0;
                                while (true) {
                                    if (i8 < arrayList.size()) {
                                        er0 er0Var = (er0) arrayList.get(i8);
                                        if (i8 == arrayList.size() - 1 && TextUtils.isEmpty(er0Var.f3634f)) {
                                            customFallbackBuilderM4922c.setSystemFallback(er0Var.f3633e);
                                        } else {
                                            String str3 = er0Var.f3633e;
                                            String str4 = er0Var.f3634f;
                                            Font fontM5463d = m5463d(m5462c(str3));
                                            if (fontM5463d == null) {
                                                Log.w("TypefaceCompat", "Unable identify the primary font for " + er0Var.f3633e + ". Falling back to provider font.");
                                            } else {
                                                if (TextUtils.isEmpty(str4)) {
                                                    fontFamilyBuild = l12.m4943x(fontM5463d).build();
                                                } else {
                                                    try {
                                                        l12.m4930k();
                                                        l12.m4944y();
                                                        fontFamilyBuild = l12.m4927h(AbstractC0977w8.m8177h(fontM5463d).setFontVariationSettings(str4).build()).build();
                                                    } catch (IOException unused) {
                                                        Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                                    }
                                                }
                                                if (customFallbackBuilderM4922c == null) {
                                                    customFallbackBuilderM4922c = l12.m4922c(fontFamilyBuild);
                                                } else {
                                                    customFallbackBuilderM4922c.addCustomFallback(fontFamilyBuild);
                                                }
                                                i8++;
                                            }
                                        }
                                    }
                                    typefaceBuild = customFallbackBuilderM4922c.build();
                                    break;
                                }
                            }
                            if (m5462c(((er0) arrayList.get(i7)).f3633e) != null) {
                                i7++;
                            }
                            typefaceBuild = null;
                            break;
                        }
                    }
                    typefaceBuild = null;
                    break;
                }
                typefaceBuild = m5462c(((er0) arrayList.get(0)).f3633e);
            }
            if (typefaceBuild != null) {
                if (ye3Var != null) {
                    new Handler(Looper.getMainLooper()).post(new bo0(i4, ye3Var, typefaceBuild));
                }
                f8034b.m6758j(m5461b(resources, i, str, i2, i3), typefaceBuild);
                return typefaceBuild;
            }
            Object[] objArr3 = !z ? ye3Var != null : or0Var.f9919c != 0;
            int i9 = z ? or0Var.f9918b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            s82 s82Var = new s82();
            s82Var.f11874a = ye3Var;
            ArrayList arrayList2 = or0Var.f9917a;
            ExecutorC0674ob executorC0674ob = new ExecutorC0674ob(handler, 2);
            C0097c8 c0097c8 = new C0097c8(17, s82Var, executorC0674ob);
            int i10 = 8;
            if (objArr3 != true) {
                String strM4853a = kr0.m4853a(i3, arrayList2);
                Typeface typeface = (Typeface) kr0.f6909a.m6754f(strM4853a);
                if (typeface != null) {
                    executorC0674ob.execute(new RunnableC0592m3(i10, s82Var, typeface, objArr2 == true ? 1 : 0));
                    typefaceMo3370h = typeface;
                } else {
                    ir0 ir0Var = new ir0(c0097c8, objArr == true ? 1 : 0);
                    synchronized (kr0.f6911c) {
                        try {
                            ah2 ah2Var = kr0.f6912d;
                            ArrayList arrayList3 = (ArrayList) ah2Var.get(strM4853a);
                            if (arrayList3 != null) {
                                arrayList3.add(ir0Var);
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(ir0Var);
                                ah2Var.put(strM4853a, arrayList4);
                                hr0 hr0Var = new hr0(strM4853a, context, arrayList2, i3, 1);
                                ThreadPoolExecutor threadPoolExecutor = kr0.f6910b;
                                ir0 ir0Var2 = new ir0(strM4853a, i6);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                RunnableC0624mz runnableC0624mz = new RunnableC0624mz();
                                runnableC0624mz.f8107b = hr0Var;
                                runnableC0624mz.f8108c = ir0Var2;
                                runnableC0624mz.f8109d = handler2;
                                threadPoolExecutor.execute(runnableC0624mz);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } else {
                if (arrayList2.size() > 1) {
                    pt1.m6581o("Fallbacks with blocking fetches are not supported for performance reasons");
                    return null;
                }
                er0 er0Var2 = (er0) arrayList2.get(0);
                qg1 qg1Var = kr0.f6909a;
                ArrayList arrayList5 = new ArrayList(1);
                Object obj = new Object[]{er0Var2}[0];
                Objects.requireNonNull(obj);
                arrayList5.add(obj);
                String strM4853a2 = kr0.m4853a(i3, Collections.unmodifiableList(arrayList5));
                Typeface typeface2 = (Typeface) kr0.f6909a.m6754f(strM4853a2);
                if (typeface2 != null) {
                    executorC0674ob.execute(new RunnableC0592m3(i10, s82Var, typeface2, z2));
                    typefaceMo3370h = typeface2;
                } else if (i9 == -1) {
                    Object[] objArr4 = {er0Var2};
                    ArrayList arrayList6 = new ArrayList(1);
                    Object obj2 = objArr4[0];
                    Objects.requireNonNull(obj2);
                    arrayList6.add(obj2);
                    jr0 jr0VarM4854b = kr0.m4854b(strM4853a2, context, Collections.unmodifiableList(arrayList6), i3);
                    c0097c8.m1342s(jr0VarM4854b);
                    typefaceMo3370h = jr0VarM4854b.f6377a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    jr0 jr0Var = (jr0) kr0.f6910b.submit(new hr0(strM4853a2, context, er0Var2, i3, 0)).get(i9, TimeUnit.MILLISECONDS);
                                    c0097c8.m1342s(jr0Var);
                                    typefaceMo3370h = jr0Var.f6377a;
                                } catch (TimeoutException unused2) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (InterruptedException e) {
                                throw e;
                            }
                        } catch (ExecutionException e2) {
                            throw new RuntimeException(e2);
                        }
                    } catch (InterruptedException unused3) {
                        ((ExecutorC0674ob) c0097c8.f1600c).execute(new RunnableC0627n1(i5, (s82) c0097c8.f1599b, i6));
                    }
                }
            }
        } else {
            typefaceMo3370h = f8033a.mo3370h(context, (mr0) lr0Var, resources, i3);
            if (ye3Var != null) {
                if (typefaceMo3370h != null) {
                    new Handler(Looper.getMainLooper()).post(new bo0(i4, ye3Var, typefaceMo3370h));
                } else {
                    ye3Var.m8850a(-3);
                }
            }
        }
        if (typefaceMo3370h != null) {
            f8034b.m6758j(m5461b(resources, i, str, i2, i3), typefaceMo3370h);
        }
        return typefaceMo3370h;
    }

    /* JADX INFO: renamed from: b */
    public static String m5461b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m5462c(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static Font m5463d(Typeface typeface) {
        if (f8035c == null) {
            f8035c = new Paint();
        }
        f8035c.setTextSize(10.0f);
        f8035c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, f8035c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}

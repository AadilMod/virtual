package p000;

import android.R;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.nio.channels.FileLock;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class zx0 {

    /* JADX INFO: renamed from: b */
    public static final ii3 f15759b;

    /* JADX INFO: renamed from: c */
    public static final ii3 f15760c;

    /* JADX INFO: renamed from: d */
    public static final ii3 f15761d;

    /* JADX INFO: renamed from: a */
    public static final C0806rn f15758a = new C0806rn();

    /* JADX INFO: renamed from: e */
    public static final Object f15762e = new Object();

    /* JADX INFO: renamed from: f */
    public static final so3 f15763f = new so3(vj3.class, new eh1(26));

    /* JADX INFO: renamed from: g */
    public static final qo3 f15764g = new qo3("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", new vh1(26));

    /* JADX INFO: renamed from: h */
    public static final ao3 f15765h = new ao3(tj3.class, new di1(26));

    /* JADX INFO: renamed from: i */
    public static final yn3 f15766i = new yn3("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", new sg1(27));

    static {
        int i = 5;
        f15759b = new ii3("io.grpc.Grpc.TRANSPORT_ATTR_REMOTE_ADDR", i);
        f15760c = new ii3("io.grpc.Grpc.TRANSPORT_ATTR_LOCAL_ADDR", i);
        f15761d = new ii3("io.grpc.Grpc.TRANSPORT_ATTR_SSL_SESSION", i);
    }

    /* JADX INFO: renamed from: A */
    public static void m9279A(TextView textView, int i) {
        if (i < 0) {
            pt1.m6578l();
            return;
        }
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            textView.setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    /* JADX INFO: renamed from: B */
    public static int m9280B(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: C */
    public static ActionMode.Callback m9281C(ActionMode.Callback callback) {
        return (!(callback instanceof gq2) || Build.VERSION.SDK_INT < 26) ? callback : ((gq2) callback).f4658a;
    }

    /* JADX INFO: renamed from: D */
    public static ActionMode.Callback m9282D(ActionMode.Callback callback, TextView textView) {
        int i = Build.VERSION.SDK_INT;
        return (i < 26 || i > 27 || (callback instanceof gq2) || callback == null) ? callback : new gq2(callback, textView);
    }

    /* JADX INFO: renamed from: E */
    public static boolean m9283E(File file, String str) {
        File file2 = new File(file.getParentFile(), file.getName() + ".tmp");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                byte[] bytes = str.getBytes(AbstractC0077bo.f1357a);
                bytes.getClass();
                fileOutputStream.write(bytes);
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                if (file2.renameTo(file)) {
                    return true;
                }
                file2.delete();
                File file3 = C0661nz.f8742a;
                String str2 = "Seccomp config: replacing " + file.getName() + " failed, old file kept";
                File file4 = C0661nz.f8742a;
                if (file4 == null) {
                    return false;
                }
                C0661nz.m5721S(file4, "ENGINE", str2, null);
                return false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ho3.m3799c(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                file2.delete();
            } catch (Throwable unused) {
            }
            File file5 = C0661nz.f8742a;
            String strM3742g = hl0.m3742g("Seccomp config: writing ", file.getName(), " failed, old file kept");
            File file6 = C0661nz.f8742a;
            if (file6 != null) {
                C0661nz.m5721S(file6, "ENGINE", strM3742g, th3);
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public static String m9284F(String str) throws ib3 {
        if (str.isEmpty()) {
            return null;
        }
        try {
            gf3 gf3Var = new gf3();
            gf3Var.m3376a(str);
            if (TextUtils.isEmpty(gf3Var.f4485b)) {
                throw new ib3("No error message: ".concat(str));
            }
            return gf3Var.f4485b;
        } catch (Exception e) {
            throw new ib3("Json conversion failed! ".concat(String.valueOf(e.getMessage())), e);
        }
    }

    /* JADX INFO: renamed from: G */
    public static boolean m9285G(Collection collection, Comparator comparator) {
        Object objComparator;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            objComparator = ((SortedSet) collection).comparator();
            if (objComparator == null) {
                objComparator = dh3.f3000b;
            }
        } else {
            if (!(collection instanceof ah3)) {
                return false;
            }
            objComparator = ((ah3) collection).f278f;
        }
        return comparator.equals(objComparator);
    }

    /* JADX INFO: renamed from: H */
    public static vj3 m9286H(t93 t93Var, pg3 pg3Var) throws GeneralSecurityException {
        mg3 mg3Var;
        ii3 ii3Var = ii3.f5594r;
        mg3 mg3Var2 = mg3.f7785v;
        mg3 mg3Var3 = mg3.f7784u;
        mg3 mg3Var4 = mg3.f7783t;
        mg3 mg3Var5 = mg3.f7781r;
        mg3 mg3Var6 = mg3.f7782s;
        mg3 mg3Var7 = mg3.f7780q;
        w83 w83VarM8486u = x83.m8486u();
        w83VarM8486u.m8194d(t93Var.m7470u().m8492z());
        w83VarM8486u.m8195e(t93Var.m7470u().m8491y());
        w83VarM8486u.m8196f(5);
        hg3 hg3VarM8693w = xx0.m8693w(((x83) w83VarM8486u.m5853b()).m1023e(), do0.f3088n);
        if (hg3VarM8693w instanceof si3) {
            mg3Var = mg3Var7;
        } else if (hg3VarM8693w instanceof hj3) {
            mg3Var = mg3Var6;
        } else if (hg3VarM8693w instanceof pk3) {
            mg3Var = mg3Var5;
        } else if (hg3VarM8693w instanceof ki3) {
            mg3Var = mg3Var4;
        } else if (hg3VarM8693w instanceof pi3) {
            mg3Var = mg3Var3;
        } else {
            if (!(hg3VarM8693w instanceof cj3)) {
                throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(hg3VarM8693w.toString()));
            }
            mg3Var = mg3Var2;
        }
        if (pg3Var.equals(pg3.f10317c)) {
            ii3Var = ii3.f5593q;
        } else if (pg3Var != pg3.f10319e) {
            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(pg3Var)));
        }
        String strM7471y = t93Var.m7471y();
        di3 di3Var = (di3) hg3VarM8693w;
        if (strM7471y == null) {
            xv2.m8669l("kekUri must be set");
            return null;
        }
        if (di3Var == null) {
            xv2.m8669l("dekParametersForNewKeys must be set");
            return null;
        }
        if (di3Var.mo1412a()) {
            xv2.m8669l("dekParametersForNewKeys must not have ID Requirements");
            return null;
        }
        if ((mg3Var == mg3Var7 && (di3Var instanceof si3)) || ((mg3Var == mg3Var6 && (di3Var instanceof hj3)) || ((mg3Var == mg3Var5 && (di3Var instanceof pk3)) || ((mg3Var == mg3Var4 && (di3Var instanceof ki3)) || ((mg3Var == mg3Var3 && (di3Var instanceof pi3)) || (mg3Var == mg3Var2 && (di3Var instanceof cj3))))))) {
            return new vj3(ii3Var, strM7471y, mg3Var, di3Var);
        }
        throw new GeneralSecurityException("Cannot use parsing strategy " + mg3Var.f7790b + " when new keys are picked according to " + String.valueOf(di3Var) + '.');
    }

    /* JADX INFO: renamed from: I */
    public static t93 m9287I(vj3 vj3Var) throws GeneralSecurityException {
        byte[] bArrM8696z = xx0.m8696z(vj3Var.f13401d, do0.f3088n);
        try {
            md3 md3Var = md3.f7734a;
            int i = dd3.f2952a;
            x83 x83VarM8489x = x83.m8489x(bArrM8696z, md3.f7734a);
            s93 s93VarM7466v = t93.m7466v();
            String str = vj3Var.f13399b;
            s93VarM7466v.m5854c();
            t93.m7465A((t93) s93VarM7466v.f8956b, str);
            s93VarM7466v.m5854c();
            t93.m7469z((t93) s93VarM7466v.f8956b, x83VarM8489x);
            return (t93) s93VarM7466v.m5853b();
        } catch (vd3 e) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Bundle m9288a(wv1... wv1VarArr) {
        Bundle bundle = new Bundle(wv1VarArr.length);
        for (wv1 wv1Var : wv1VarArr) {
            String str = (String) wv1Var.f14111a;
            Object obj = wv1Var.f14112b;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        pt1.m6581o(li2.m5069j("Illegal value array type ", componentType.getCanonicalName(), " for key \"", str, "\""));
                        return null;
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    pt1.m6581o(li2.m5069j("Illegal value type ", obj.getClass().getCanonicalName(), " for key \"", str, "\""));
                    return null;
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: e */
    public static void m9289e(Object obj) {
        if (obj != null) {
            return;
        }
        C0933v1.m7865l("Cannot return null from a non-@Nullable component method");
    }

    /* JADX INFO: renamed from: f */
    public static void m9290f(Object obj) {
        if (obj != null) {
            return;
        }
        C0933v1.m7865l("Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: g */
    public static View m9291g(View view, int i) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewFindViewById = viewGroup.getChildAt(i2).findViewById(i);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static ColorStateList m9292h(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !AbstractC0003a2.m34r(drawable)) {
            return null;
        }
        return AbstractC0003a2.m20d(drawable).getColorStateList();
    }

    /* JADX INFO: renamed from: j */
    public static float m9293j(int i, String[] strArr) {
        float f = Float.parseFloat(strArr[i]);
        if (f >= 0.0f && f <= 1.0f) {
            return f;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f);
    }

    /* JADX INFO: renamed from: k */
    public static final Object m9294k(mp1 mp1Var, zy1 zy1Var, Serializable serializable) {
        mp1Var.getClass();
        zy1Var.getClass();
        Object objCopyOf = mp1Var.f7965a.get(zy1Var);
        if (objCopyOf instanceof byte[]) {
            byte[] bArr = (byte[]) objCopyOf;
            objCopyOf = Arrays.copyOf(bArr, bArr.length);
        }
        return objCopyOf == null ? serializable : objCopyOf;
    }

    /* JADX INFO: renamed from: l */
    public static final ee2 m9295l(Object obj) {
        if (obj != dy0.f3232a) {
            return (ee2) obj;
        }
        C0933v1.m7860g("Does not contain segment");
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static qy1 m9296m(C0098c9 c0098c9) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return new qy1(AbstractC0940v8.m7933m(c0098c9));
        }
        TextPaint textPaint = new TextPaint(c0098c9.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = c0098c9.getBreakStrategy();
        int hyphenationFrequency = c0098c9.getHyphenationFrequency();
        if (c0098c9.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i < 28 || (c0098c9.getInputType() & 15) != 3) {
            boolean z = c0098c9.getLayoutDirection() == 1;
            switch (c0098c9.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case 6:
                    break;
                case 7:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(AbstractC0940v8.m7923c(DecimalFormatSymbols.getInstance(c0098c9.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new qy1(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m9297n(Object obj) {
        return obj == dy0.f3232a;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m9298o(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    /* JADX INFO: renamed from: p */
    public static Object m9299p(Context context, tt0 tt0Var) {
        Object objInvoke;
        RandomAccessFile randomAccessFile;
        synchronized (f15762e) {
            objInvoke = null;
            try {
                try {
                    try {
                        File file = new File(context.getFilesDir(), "dev");
                        file.mkdirs();
                        randomAccessFile = new RandomAccessFile(new File(file, "seccomp.cfg.lock"), "rw");
                        try {
                            FileLock fileLockLock = randomAccessFile.getChannel().lock();
                            try {
                                objInvoke = tt0Var.invoke();
                                if (fileLockLock != null) {
                                    try {
                                        fileLockLock.release();
                                    } catch (Throwable unused) {
                                    }
                                }
                                randomAccessFile.close();
                            } catch (Throwable th) {
                                if (fileLockLock != null) {
                                    try {
                                        fileLockLock.release();
                                    } catch (Throwable unused2) {
                                    }
                                }
                                try {
                                    randomAccessFile.close();
                                    throw th;
                                } catch (Throwable unused3) {
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            File file2 = C0661nz.f8742a;
                            File file3 = C0661nz.f8742a;
                            if (file3 != null) {
                                C0661nz.m5721S(file3, "ENGINE", "Seccomp config: could not lock the file, nothing written", th);
                            }
                            if (randomAccessFile != null) {
                                randomAccessFile.close();
                            }
                            return objInvoke;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        randomAccessFile = null;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            } catch (Throwable unused4) {
            }
        }
        return objInvoke;
    }

    /* JADX INFO: renamed from: q */
    public static void m9300q() {
        Log.isLoggable("FIAM.Headless", 3);
    }

    /* JADX INFO: renamed from: r */
    public static void m9301r() {
        Log.isLoggable("FIAM.Headless", 4);
    }

    /* JADX INFO: renamed from: s */
    public static void m9302s(String str) {
        Log.w("FIAM.Headless", str);
    }

    /* JADX INFO: renamed from: v */
    public static int m9303v(Context context, int i, int i2) {
        TypedValue typedValueM6905p = r43.m6905p(context.getTheme(), i);
        return (typedValueM6905p == null || typedValueM6905p.type != 16) ? i2 : typedValueM6905p.data;
    }

    /* JADX INFO: renamed from: w */
    public static TimeInterpolator m9304w(Context context, int i, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            pt1.m6581o("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
            return null;
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!m9298o(strValueOf, "cubic-bezier") && !m9298o(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (!m9298o(strValueOf, "cubic-bezier")) {
            if (m9298o(strValueOf, "path")) {
                return new PathInterpolator(ye3.m8839g(strValueOf.substring(5, strValueOf.length() - 1)));
            }
            pt1.m6581o("Invalid motion easing type: ".concat(strValueOf));
            return null;
        }
        String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
        if (strArrSplit.length == 4) {
            return new PathInterpolator(m9293j(0, strArrSplit), m9293j(1, strArrSplit), m9293j(2, strArrSplit), m9293j(3, strArrSplit));
        }
        qm0.m6793c(strArrSplit.length, "Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: ");
        return null;
    }

    /* JADX INFO: renamed from: x */
    public static void m9305x(Context context, String str) {
        context.getClass();
        str.getClass();
        Boolean bool = (Boolean) m9299p(context, new C0561l9(13, context, str));
        if (bool != null ? bool.booleanValue() : false) {
            return;
        }
        File file = C0661nz.f8742a;
        String strM3742g = hl0.m3742g("Seccomp config: mode 2 for ", str, " was NOT saved");
        File file2 = C0661nz.f8742a;
        if (file2 == null) {
            return;
        }
        C0661nz.m5721S(file2, "ENGINE", strM3742g, null);
    }

    /* JADX INFO: renamed from: y */
    public static void m9306y(TextView textView, int i) {
        if (i < 0) {
            pt1.m6578l();
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            AbstractC0940v8.m7936p(textView, i);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), i + i2, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m9307z(TextView textView, int i) {
        if (i < 0) {
            pt1.m6578l();
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i2);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo831b(AbstractFutureC0296e1 abstractFutureC0296e1, C0002a1 c0002a1);

    /* JADX INFO: renamed from: c */
    public abstract boolean mo832c(AbstractFutureC0296e1 abstractFutureC0296e1, Object obj, Object obj2);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo833d(AbstractFutureC0296e1 abstractFutureC0296e1, C0260d1 c0260d1, C0260d1 c0260d2);

    /* JADX INFO: renamed from: i */
    public abstract void mo5756i(cg2 cg2Var, float f, float f2);

    /* JADX INFO: renamed from: t */
    public abstract void mo834t(C0260d1 c0260d1, C0260d1 c0260d2);

    /* JADX INFO: renamed from: u */
    public abstract void mo835u(C0260d1 c0260d1, Thread thread);
}

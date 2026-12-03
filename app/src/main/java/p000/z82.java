package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class z82 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f15309a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    public static final WeakHashMap f15310b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c */
    public static final Object f15311c = new Object();

    /* JADX WARN: Code duplicated, block: B:39:0x00c8  */
    /* JADX INFO: renamed from: a */
    public static Typeface m9085a(Context context, int i, TypedValue typedValue, int i2, ye3 ye3Var, boolean z, boolean z2) throws Throwable {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceM5460a = null;
        if (string.startsWith("res/")) {
            int i3 = typedValue.assetCookie;
            qg1 qg1Var = mt2.f8034b;
            Typeface typeface = (Typeface) qg1Var.m6754f(mt2.m5461b(resources, i, string, i3, i2));
            int i4 = 14;
            if (typeface != null) {
                if (ye3Var != null) {
                    new Handler(Looper.getMainLooper()).post(new bo0(i4, ye3Var, typeface));
                }
                typefaceM5460a = typeface;
            } else if (!z2) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        lr0 lr0VarM8974o = yx0.m8974o(resources.getXml(i), resources);
                        if (lr0VarM8974o == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (ye3Var != null) {
                                ye3Var.m8850a(-3);
                            }
                        } else {
                            typefaceM5460a = mt2.m5460a(context, lr0VarM8974o, resources, i, string, typedValue.assetCookie, i2, ye3Var, z);
                        }
                    } else {
                        int i5 = typedValue.assetCookie;
                        Typeface typefaceMo3373k = mt2.f8033a.mo3373k(context, resources, i, string, i2);
                        if (typefaceMo3373k != null) {
                            qg1Var.m6758j(mt2.m5461b(resources, i, string, i5, i2), typefaceMo3373k);
                        }
                        if (ye3Var != null) {
                            if (typefaceMo3373k != null) {
                                new Handler(Looper.getMainLooper()).post(new bo0(i4, ye3Var, typefaceMo3373k));
                            } else {
                                ye3Var.m8850a(-3);
                            }
                        }
                        typefaceM5460a = typefaceMo3373k;
                    }
                } catch (IOException e) {
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e);
                    if (ye3Var != null) {
                        ye3Var.m8850a(-3);
                    }
                } catch (XmlPullParserException e2) {
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e2);
                    if (ye3Var != null) {
                        ye3Var.m8850a(-3);
                    }
                }
            }
        } else if (ye3Var != null) {
            ye3Var.m8850a(-3);
        }
        if (typefaceM5460a != null || ye3Var != null || z2) {
            return typefaceM5460a;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }
}

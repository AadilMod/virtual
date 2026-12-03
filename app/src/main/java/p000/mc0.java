package p000;

import android.graphics.drawable.Drawable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class mc0 {

    /* JADX INFO: renamed from: a */
    public static final boolean f7715a;

    /* JADX INFO: renamed from: b */
    public static final Method f7716b;

    /* JADX INFO: renamed from: c */
    public static final Field f7717c;

    /* JADX INFO: renamed from: d */
    public static final Field f7718d;

    /* JADX INFO: renamed from: e */
    public static final Field f7719e;

    /* JADX INFO: renamed from: f */
    public static final Field f7720f;

    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    static {
        Method method;
        Field field;
        Field field2;
        Field field3;
        Field field4;
        boolean z;
        try {
            Class<?> cls = Class.forName("android.graphics.Insets");
            method = Drawable.class.getMethod("getOpticalInsets", null);
            try {
                field = cls.getField("left");
                try {
                    field2 = cls.getField("top");
                    try {
                        field3 = cls.getField("right");
                        try {
                            field4 = cls.getField("bottom");
                            z = true;
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                            field4 = null;
                            z = false;
                        }
                    } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                        field3 = null;
                    }
                } catch (ClassNotFoundException unused3) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z = false;
                    if (z) {
                        f7716b = method;
                        f7717c = field;
                        f7718d = field2;
                        f7719e = field3;
                        f7720f = field4;
                        f7715a = true;
                        return;
                    }
                    f7716b = null;
                    f7717c = null;
                    f7718d = null;
                    f7719e = null;
                    f7720f = null;
                    f7715a = false;
                } catch (NoSuchFieldException unused4) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z = false;
                    if (z) {
                        f7716b = method;
                        f7717c = field;
                        f7718d = field2;
                        f7719e = field3;
                        f7720f = field4;
                        f7715a = true;
                        return;
                    }
                    f7716b = null;
                    f7717c = null;
                    f7718d = null;
                    f7719e = null;
                    f7720f = null;
                    f7715a = false;
                } catch (NoSuchMethodException unused5) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z = false;
                    if (z) {
                        f7716b = method;
                        f7717c = field;
                        f7718d = field2;
                        f7719e = field3;
                        f7720f = field4;
                        f7715a = true;
                        return;
                    }
                    f7716b = null;
                    f7717c = null;
                    f7718d = null;
                    f7719e = null;
                    f7720f = null;
                    f7715a = false;
                }
            } catch (ClassNotFoundException unused6) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z = false;
                if (z) {
                    f7716b = method;
                    f7717c = field;
                    f7718d = field2;
                    f7719e = field3;
                    f7720f = field4;
                    f7715a = true;
                    return;
                }
                f7716b = null;
                f7717c = null;
                f7718d = null;
                f7719e = null;
                f7720f = null;
                f7715a = false;
            } catch (NoSuchFieldException unused7) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z = false;
                if (z) {
                    f7716b = method;
                    f7717c = field;
                    f7718d = field2;
                    f7719e = field3;
                    f7720f = field4;
                    f7715a = true;
                    return;
                }
                f7716b = null;
                f7717c = null;
                f7718d = null;
                f7719e = null;
                f7720f = null;
                f7715a = false;
            } catch (NoSuchMethodException unused8) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z = false;
                if (z) {
                    f7716b = method;
                    f7717c = field;
                    f7718d = field2;
                    f7719e = field3;
                    f7720f = field4;
                    f7715a = true;
                    return;
                }
                f7716b = null;
                f7717c = null;
                f7718d = null;
                f7719e = null;
                f7720f = null;
                f7715a = false;
            }
        } catch (ClassNotFoundException unused9) {
            method = null;
            field = null;
        } catch (NoSuchFieldException unused10) {
            method = null;
            field = null;
        } catch (NoSuchMethodException unused11) {
            method = null;
            field = null;
        }
        if (z) {
            f7716b = method;
            f7717c = field;
            f7718d = field2;
            f7719e = field3;
            f7720f = field4;
            f7715a = true;
            return;
        }
        f7716b = null;
        f7717c = null;
        f7718d = null;
        f7719e = null;
        f7720f = null;
        f7715a = false;
    }
}

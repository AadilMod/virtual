package p000;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ri2 extends SpannableStringBuilder {

    /* JADX INFO: renamed from: a */
    public final Class f11556a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f11557b;

    public ri2(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f11557b = new ArrayList();
        by0.m1241f(cls, "watcherClass cannot be null");
        this.f11556a = cls;
    }

    /* JADX INFO: renamed from: a */
    public final void m7007a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f11557b;
            if (i >= arrayList.size()) {
                return;
            }
            ((qi2) arrayList.get(i)).f10993b.incrementAndGet();
            i++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m7008b() {
        m7011e();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f11557b;
            if (i >= arrayList.size()) {
                return;
            }
            ((qi2) arrayList.get(i)).onTextChanged(this, 0, length(), length());
            i++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final qi2 m7009c(Object obj) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f11557b;
            if (i >= arrayList.size()) {
                return null;
            }
            qi2 qi2Var = (qi2) arrayList.get(i);
            if (qi2Var.f10992a == obj) {
                return qi2Var;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m7010d(Object obj) {
        if (obj != null) {
            return this.f11556a == obj.getClass();
        }
        return false;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable delete(int i, int i2) {
        super.delete(i, i2);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final void m7011e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f11557b;
            if (i >= arrayList.size()) {
                return;
            }
            ((qi2) arrayList.get(i)).f10993b.decrementAndGet();
            i++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(Object obj) {
        qi2 qi2VarM7009c;
        if (m7010d(obj) && (qi2VarM7009c = m7009c(obj)) != null) {
            obj = qi2VarM7009c;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(Object obj) {
        qi2 qi2VarM7009c;
        if (m7010d(obj) && (qi2VarM7009c = m7009c(obj)) != null) {
            obj = qi2VarM7009c;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(Object obj) {
        qi2 qi2VarM7009c;
        if (m7010d(obj) && (qi2VarM7009c = m7009c(obj)) != null) {
            obj = qi2VarM7009c;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        if (this.f11556a != cls) {
            return super.getSpans(i, i2, cls);
        }
        qi2[] qi2VarArr = (qi2[]) super.getSpans(i, i2, qi2.class);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, qi2VarArr.length);
        for (int i3 = 0; i3 < qi2VarArr.length; i3++) {
            objArr[i3] = qi2VarArr[i3].f10992a;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        if (cls == null || this.f11556a == cls) {
            cls = qi2.class;
        }
        return super.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(Object obj) {
        qi2 qi2VarM7009c;
        if (m7010d(obj)) {
            qi2VarM7009c = m7009c(obj);
            if (qi2VarM7009c != null) {
                obj = qi2VarM7009c;
            }
        } else {
            qi2VarM7009c = null;
        }
        super.removeSpan(obj);
        if (qi2VarM7009c != null) {
            this.f11557b.remove(qi2VarM7009c);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i, int i2, CharSequence charSequence) {
        m7007a();
        super.replace(i, i2, charSequence);
        m7011e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        if (m7010d(obj)) {
            qi2 qi2Var = new qi2(obj);
            this.f11557b.add(qi2Var);
            obj = qi2Var;
        }
        super.setSpan(obj, i, i2, i3);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return new ri2(this.f11556a, this, i, i2);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder delete(int i, int i2) {
        super.delete(i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i, CharSequence charSequence, int i2, int i3) {
        super.insert(i, charSequence, i2, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i, CharSequence charSequence, int i2, int i3) {
        super.insert(i, charSequence, i2, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        replace(i, i2, charSequence, i3, i4);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i, int i2, CharSequence charSequence) {
        replace(i, i2, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i) {
        super.append(charSequence, obj, i);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        m7007a();
        super.replace(i, i2, charSequence, i3, i4);
        m7011e();
        return this;
    }

    public ri2(Class cls, ri2 ri2Var, int i, int i2) {
        super(ri2Var, i, i2);
        this.f11557b = new ArrayList();
        by0.m1241f(cls, "watcherClass cannot be null");
        this.f11556a = cls;
    }
}

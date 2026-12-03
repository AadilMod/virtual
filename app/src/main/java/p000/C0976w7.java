package p000;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: renamed from: w7 */
/* JADX INFO: loaded from: classes.dex */
public class C0976w7 extends EditText {

    /* JADX INFO: renamed from: a */
    public final C0482j4 f13724a;

    /* JADX INFO: renamed from: b */
    public final C1051y8 f13725b;

    /* JADX INFO: renamed from: c */
    public final C0097c8 f13726c;

    /* JADX INFO: renamed from: d */
    public final hq2 f13727d;

    /* JADX INFO: renamed from: e */
    public final C0097c8 f13728e;

    /* JADX INFO: renamed from: f */
    public C0939v7 f13729f;

    /* JADX INFO: renamed from: m */
    public C1014x8 f13730m;

    public C0976w7(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        iq2.m4192a(this, getContext());
        C0482j4 c0482j4 = new C0482j4(this);
        this.f13724a = c0482j4;
        c0482j4.m4355m(attributeSet, i);
        C1051y8 c1051y8 = new C1051y8(this);
        this.f13725b = c1051y8;
        c1051y8.m8749h(attributeSet, i);
        c1051y8.m8745b();
        C0097c8 c0097c8 = new C0097c8(12, false);
        c0097c8.f1599b = this;
        this.f13726c = c0097c8;
        this.f13727d = new hq2();
        C0097c8 c0097c9 = new C0097c8((EditText) this, 11);
        this.f13728e = c0097c9;
        c0097c9.mo1337n(attributeSet, i);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerM1334k = c0097c9.m1334k(keyListener);
        if (keyListenerM1334k == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerM1334k);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }

    private C0939v7 getSuperCaller() {
        if (this.f13729f == null) {
            this.f13729f = new C0939v7(this);
        }
        return this.f13729f;
    }

    /* JADX INFO: renamed from: b */
    public final C0365fx m8145b(C0365fx c0365fx) {
        this.f13727d.getClass();
        return hq2.m3824a(this, c0365fx);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0482j4 c0482j4 = this.f13724a;
        if (c0482j4 != null) {
            c0482j4.m4343a();
        }
        C1051y8 c1051y8 = this.f13725b;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return zx0.m9281C(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public String getFontVariationSettings() {
        return getFontVariationSettingsManager().f14277e;
    }

    public C1014x8 getFontVariationSettingsManager() {
        if (this.f13730m == null) {
            this.f13730m = new C1014x8(this, new C1086z6(this, 1));
        }
        return this.f13730m;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0482j4 c0482j4 = this.f13724a;
        if (c0482j4 != null) {
            return c0482j4.m4352j();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0482j4 c0482j4 = this.f13724a;
        if (c0482j4 != null) {
            return c0482j4.m4353k();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f13725b.m8747f();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f13725b.m8748g();
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C0097c8 c0097c8;
        if (Build.VERSION.SDK_INT >= 28 || (c0097c8 = this.f13726c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) c0097c8.f1600c;
        return textClassifier == null ? AbstractC0595m6.m5237e((TextView) c0097c8.f1599b) : textClassifier;
    }

    @Override // android.widget.TextView
    public Typeface getTypeface() {
        return Build.VERSION.SDK_INT >= 26 ? getFontVariationSettingsManager().f14275c : super.getTypeface();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058 A[PHI: r1
      0x0058: PHI (r1v9 java.lang.String[]) = (r1v4 java.lang.String[]), (r1v10 java.lang.String[]) binds: [B:30:0x006b, B:22:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i;
        String[] strArrM3207g;
        String[] stringArray;
        InputConnection u51Var;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f13725b.getClass();
        C1051y8.m8743j(editorInfo, inputConnectionOnCreateInputConnection, this);
        mb1.m5313u(editorInfo, inputConnectionOnCreateInputConnection, this);
        if (inputConnectionOnCreateInputConnection != null && (i = Build.VERSION.SDK_INT) <= 30 && (strArrM3207g = fz2.m3207g(this)) != null) {
            if (i >= 25) {
                editorInfo.contentMimeTypes = strArrM3207g;
            } else {
                if (editorInfo.extras == null) {
                    editorInfo.extras = new Bundle();
                }
                editorInfo.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArrM3207g);
                editorInfo.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArrM3207g);
            }
            C1084z4 c1084z4 = new C1084z4(this, 24);
            if (i >= 25) {
                u51Var = new t51(inputConnectionOnCreateInputConnection, c1084z4);
            } else {
                String[] strArr = ye3.f14924c;
                if (i >= 25) {
                    stringArray = editorInfo.contentMimeTypes;
                    if (stringArray != null) {
                        strArr = stringArray;
                    }
                } else {
                    Bundle bundle = editorInfo.extras;
                    if (bundle != null) {
                        stringArray = bundle.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                        if (stringArray == null) {
                            stringArray = editorInfo.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                        }
                        if (stringArray != null) {
                            strArr = stringArray;
                        }
                    }
                }
                if (strArr.length != 0) {
                    u51Var = new u51(inputConnectionOnCreateInputConnection, c1084z4);
                }
            }
            inputConnectionOnCreateInputConnection = u51Var;
        }
        return this.f13728e.m1338o(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        InterfaceC0255cx w73Var;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && fz2.m3207g(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                toString();
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                activity.requestDragAndDropPermissions(dragEvent);
                int offsetForPosition = getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
                beginBatchEdit();
                try {
                    Selection.setSelection((Spannable) getText(), offsetForPosition);
                    ClipData clipData = dragEvent.getClipData();
                    if (Build.VERSION.SDK_INT >= 31) {
                        w73Var = new w73(clipData, 3);
                    } else {
                        C0291dx c0291dx = new C0291dx();
                        c0291dx.f3213b = clipData;
                        c0291dx.f3214c = 3;
                        w73Var = c0291dx;
                    }
                    fz2.m3209i(this, w73Var.build());
                    return true;
                } finally {
                    endBatchEdit();
                }
            }
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        InterfaceC0255cx w73Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || fz2.m3207g(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i2 >= 31) {
                w73Var = new w73(primaryClip, 1);
            } else {
                C0291dx c0291dx = new C0291dx();
                c0291dx.f3213b = primaryClip;
                c0291dx.f3214c = 1;
                w73Var = c0291dx;
            }
            w73Var.mo2057l(i == 16908322 ? 0 : 1);
            fz2.m3209i(this, w73Var.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0482j4 c0482j4 = this.f13724a;
        if (c0482j4 != null) {
            c0482j4.m4357o();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0482j4 c0482j4 = this.f13724a;
        if (c0482j4 != null) {
            c0482j4.m4358p(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1051y8 c1051y8 = this.f13725b;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1051y8 c1051y8 = this.f13725b;
        if (c1051y8 != null) {
            c1051y8.m8745b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(zx0.m9282D(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.f13728e.m1324B(z);
    }

    @Override // android.widget.TextView
    public final boolean setFontVariationSettings(String str) {
        return getFontVariationSettingsManager().m8482a(str);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f13728e.m1334k(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0482j4 c0482j4 = this.f13724a;
        if (c0482j4 != null) {
            c0482j4.m4366x(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0482j4 c0482j4 = this.f13724a;
        if (c0482j4 != null) {
            c0482j4.m4367y(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1051y8 c1051y8 = this.f13725b;
        c1051y8.m8754n(colorStateList);
        c1051y8.m8745b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1051y8 c1051y8 = this.f13725b;
        c1051y8.m8755o(mode);
        c1051y8.m8745b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1051y8 c1051y8 = this.f13725b;
        if (c1051y8 != null) {
            c1051y8.m8750i(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C0097c8 c0097c8;
        if (Build.VERSION.SDK_INT >= 28 || (c0097c8 = this.f13726c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c0097c8.f1600c = textClassifier;
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        if (Build.VERSION.SDK_INT < 26) {
            super.setTypeface(typeface);
            return;
        }
        C1014x8 fontVariationSettingsManager = getFontVariationSettingsManager();
        fontVariationSettingsManager.f14275c = typeface;
        fontVariationSettingsManager.f14276d = typeface;
        fontVariationSettingsManager.f14274b.accept(typeface);
    }
}

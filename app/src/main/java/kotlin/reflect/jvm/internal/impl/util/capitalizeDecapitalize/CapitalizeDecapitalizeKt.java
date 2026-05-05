package kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize;

import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: capitalizeDecapitalize.kt */
/* JADX INFO: loaded from: classes15.dex */
public final class CapitalizeDecapitalizeKt {
    public static final String decapitalizeSmartForCompiler(String $this$decapitalizeSmartForCompiler, boolean asciiOnly) {
        Object element$iv;
        Intrinsics.checkNotNullParameter($this$decapitalizeSmartForCompiler, "<this>");
        if (($this$decapitalizeSmartForCompiler.length() == 0) || !isUpperCaseCharAt($this$decapitalizeSmartForCompiler, 0, asciiOnly)) {
            return $this$decapitalizeSmartForCompiler;
        }
        if ($this$decapitalizeSmartForCompiler.length() == 1 || !isUpperCaseCharAt($this$decapitalizeSmartForCompiler, 1, asciiOnly)) {
            if (asciiOnly) {
                return decapitalizeAsciiOnly($this$decapitalizeSmartForCompiler);
            }
            if (!($this$decapitalizeSmartForCompiler.length() > 0)) {
                return $this$decapitalizeSmartForCompiler;
            }
            char p0 = $this$decapitalizeSmartForCompiler.charAt(0);
            char p02 = Character.toLowerCase(p0);
            String strSubstring = $this$decapitalizeSmartForCompiler.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            return p02 + strSubstring;
        }
        Iterable $this$firstOrNull$iv = StringsKt.getIndices($this$decapitalizeSmartForCompiler);
        Iterator<Integer> it = $this$firstOrNull$iv.iterator();
        while (true) {
            if (it.hasNext()) {
                element$iv = it.next();
                int it2 = ((Number) element$iv).intValue();
                if (!isUpperCaseCharAt($this$decapitalizeSmartForCompiler, it2, asciiOnly)) {
                    break;
                }
            } else {
                element$iv = null;
                break;
            }
        }
        Integer num = (Integer) element$iv;
        if (num == null) {
            return toLowerCase($this$decapitalizeSmartForCompiler, asciiOnly);
        }
        int secondWordStart = num.intValue() - 1;
        String strSubstring2 = $this$decapitalizeSmartForCompiler.substring(0, secondWordStart);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        String lowerCase = toLowerCase(strSubstring2, asciiOnly);
        String strSubstring3 = $this$decapitalizeSmartForCompiler.substring(secondWordStart);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String).substring(startIndex)");
        return Intrinsics.stringPlus(lowerCase, strSubstring3);
    }

    private static final boolean isUpperCaseCharAt(String $this$isUpperCaseCharAt, int index, boolean asciiOnly) {
        char c = $this$isUpperCaseCharAt.charAt(index);
        return asciiOnly ? 'A' <= c && c < '[' : Character.isUpperCase(c);
    }

    private static final String toLowerCase(String string, boolean asciiOnly) {
        if (asciiOnly) {
            return toLowerCaseAsciiOnly(string);
        }
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return lowerCase;
    }

    public static final String capitalizeAsciiOnly(String $this$capitalizeAsciiOnly) {
        Intrinsics.checkNotNullParameter($this$capitalizeAsciiOnly, "<this>");
        boolean z = false;
        if ($this$capitalizeAsciiOnly.length() == 0) {
            return $this$capitalizeAsciiOnly;
        }
        char c = $this$capitalizeAsciiOnly.charAt(0);
        if ('a' <= c && c < '{') {
            z = true;
        }
        if (z) {
            char upperCase = Character.toUpperCase(c);
            String strSubstring = $this$capitalizeAsciiOnly.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            return upperCase + strSubstring;
        }
        return $this$capitalizeAsciiOnly;
    }

    public static final String decapitalizeAsciiOnly(String $this$decapitalizeAsciiOnly) {
        Intrinsics.checkNotNullParameter($this$decapitalizeAsciiOnly, "<this>");
        boolean z = false;
        if ($this$decapitalizeAsciiOnly.length() == 0) {
            return $this$decapitalizeAsciiOnly;
        }
        char c = $this$decapitalizeAsciiOnly.charAt(0);
        if ('A' <= c && c < '[') {
            z = true;
        }
        if (z) {
            char lowerCase = Character.toLowerCase(c);
            String strSubstring = $this$decapitalizeAsciiOnly.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            return lowerCase + strSubstring;
        }
        return $this$decapitalizeAsciiOnly;
    }

    public static final String toLowerCaseAsciiOnly(String $this$toLowerCaseAsciiOnly) {
        Intrinsics.checkNotNullParameter($this$toLowerCaseAsciiOnly, "<this>");
        StringBuilder builder = new StringBuilder($this$toLowerCaseAsciiOnly.length());
        int length = $this$toLowerCaseAsciiOnly.length();
        int i = 0;
        while (i < length) {
            char c = $this$toLowerCaseAsciiOnly.charAt(i);
            i++;
            builder.append('A' <= c && c < '[' ? Character.toLowerCase(c) : c);
        }
        String string = builder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }
}

Prompt: ```Identify noteworthy code smell in com.banking.utility.InputUtility.java```

Response:

Here are the noteworthy code smells in InputUtility.java:
1. Null Pointer Bug — Line 96-97
email == "" ||
email == null ||

The null check is after the empty-string check. If email is null, email == "" throws a NullPointerException before the null check ever runs. The null check must come first.

2. == for String comparison — Line 96
email == ""

Uses reference equality (==) instead of .equals() or .isEmpty(). This will fail for any non-interned string (which is nearly all strings from scanner.nextLine()).

3. Phone digit validation is dead code — Lines 150-160
try {
    int _ = (int)letter;
} catch (Exception e) {

Casting a char to int never throws an exception. This entire try/catch block is useless — it will always succeed, so non-digit characters (letters, symbols) will silently pass through. Should use Character.isDigit(letter) or a range check (letter >= '0' && letter <= '9').

4. Floating-point decimal check — Line 46
if ((amt * 100) % 1 != 0.0)

Floating-point arithmetic can produce precision errors (e.g., 19.99 * 100 may yield 1998.99999...). Should use BigDecimal or Math.round(amt * 100) / 100.0 for monetary validation.

5. Primitive wrapper misuse — Lines 33, 107, 108
Boolean isValid = false;   // line 33
Boolean foundAtSign = false; // line 107
Boolean hasDot = false;      // line 108

Uses Boolean wrapper instead of primitive boolean. Adds unnecessary object allocation.

6. Static Scanner field — Line 6
private static Scanner scanner = new Scanner(System.in);

A static Scanner on System.in makes unit testing difficult (can't inject mocks) and risks resource leaks if the scanner is ever closed.

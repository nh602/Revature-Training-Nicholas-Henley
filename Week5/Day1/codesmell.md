# Code Smells Fixed in BankingOperations

Prompt to identify code smells.
```
Identify code smells such as repeat code, magic numbers, and swallowed exceptions. Compile a sorted list of 3 or more code smells and provide me them in descending order of severity. 
```

Prompt to correct code smells
```
Suggest a way to correct the magic number and swallowed exceptions in the identified code locations.
```

I then approved the changes since they were specific and focused on what I asked.

## 1. Magic Number

The agent was able to identify a MYSQL error code magic number that was unclear before adding context. We replaced it with a final variable that describes the error code so it's more clear in line what we're checking for.

**Before**
```java
if (e.getErrorCode() == 3819) {   // MySQL ER_CHECK_CONSTRAINT_VIOLATED
```

**After**
```java
private static final int MYSQL_CHECK_CONSTRAINT_VIOLATED = 3819;
...
if (e.getErrorCode() == MYSQL_CHECK_CONSTRAINT_VIOLATED) {
```

A bare `3819` doesn't tell the reader what it means, so it needed a comment. Replacing it with a named constant makes the check self-documenting and gives the value one place to change.

## 2. Swallowed Exception

Many of my exceptions were being swallowed like below because I hadn't truly handled the states that the Try-catch was triggered on. Now we replaced many instances throughout with context-specific error messages thrown so that the calling class can handle them.

**Before**
```java
} catch (SQLException e) {
    e.printStackTrace();   // caller thinks the deposit succeeded
}
```

**After**
```java
} catch (SQLException e) {
    throw new IllegalStateException("Deposit failed", e);
}
```

`printStackTrace()` hid database failures: methods like `deposit` and `deleteAccount` returned normally, so callers assumed success. Rethrowing the error with the original cause attached makes failures visible. It also matches how `withdraw` already behaved. The same fix was applied to `createAccount`, `deleteAccount`, `updateAccount` and `getAccountDetails`.

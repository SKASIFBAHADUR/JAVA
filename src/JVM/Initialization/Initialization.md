# JVM Initialization Phase

## 1. What Happens During Initialization?

During the **Initialization phase**, the JVM performs the following operations:

- Static variables that were not initialized during the preparation phase (i.e., non-constant static variables) are assigned their actual values.
- Static initialization blocks are executed.

These operations happen when the JVM determines that a class needs to be initialized, typically because of an active use of the class.

## 2. Order of Execution

The initialization process follows this order:

1. Static variable assignments are performed in the order they appear in the class.
2. Static initialization blocks are executed in the order they appear in the class.
3. The superclass is initialized before the subclass.

**Note:** Static variable assignments and static blocks are executed in their textual order within the class. They are not two completely separate execution stages.

## 3. When Does a Class Get Initialized?

A class is initialized when one of the following events occurs:

1. **Creating an instance:** You create an object using the `new` keyword.
2. **Accessing a static field:** You access a static field declared in the class, provided it is not a compile-time constant.
3. **Invoking a static method:** You invoke a static method declared in the class.
4. **Using `Class.forName()`:** You call `Class.forName("ClassName")` using its default initialization behavior.
5. **Initializing a subclass:** When a subclass is initialized, its superclass is initialized first.

**Important:** Not every static field access triggers class initialization. Accessing a compile-time constant does not trigger initialization.